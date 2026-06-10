import re
import os

def parse_log(file_path):
    cpu_vals = []
    mem_vals = []
    with open(file_path, 'r', encoding='utf-8') as f:
        lines = f.readlines()
    for line in lines:
        line = line.strip()
        # 匹配CPU
        cpu_match = re.match(r'CPU:\s*(\d+\.\d+)%', line)
        if cpu_match:
            cpu_vals.append(float(cpu_match.group(1)))
        # 匹配内存
        mem_match = re.match(r'Memory:\s*(\d+)\s*MB', line)
        if mem_match:
            mem_vals.append(int(mem_match.group(1)))
    if not cpu_vals or not mem_vals:
        print(f"{file_path} 数据不足")
        return
    # 计算指标
    print(f"===== {os.path.basename(file_path)} =====")
    print(f"CPU 最大值: {max(cpu_vals):.2f}%")
    print(f"CPU 最小值: {min(cpu_vals):.2f}%")
    print(f"CPU 平均值: {sum(cpu_vals)/len(cpu_vals):.2f}%")
    print(f"内存 最大值: {max(mem_vals)} MB")
    print(f"内存 最小值: {min(mem_vals)} MB")
    print(f"内存 平均值: {sum(mem_vals)/len(mem_vals):.1f} MB\n")

if __name__ == "__main__":
    log_files = ["cold_start.txt", "chapter_list.txt", "reader_page.txt"]
    for f in log_files:
        parse_log(f)