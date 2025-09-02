import io
import numpy as np
import matplotlib.pyplot as plt

def plot(start=0, end=2*np.pi, num_points=100):
    """生成 sin 曲线的 PNG 图像字节流"""
    # 1. 生成数据
    x = np.linspace(start, end, num_points)
    y = np.sin(x)

    # 2. 绘制图形
    plt.figure(figsize=(8, 4))
    plt.plot(x, y, label='sin(x)', color='blue', linewidth=2)
    plt.title("Sin Function", fontsize=12)
    plt.xlabel("X", fontsize=10)
    plt.ylabel("Y", fontsize=10)
    plt.grid(alpha=0.3)
    plt.legend()

    # 3. 转换为 PNG 字节流
    buf = io.BytesIO()
    plt.savefig(buf, format='png', dpi=100, bbox_inches='tight')
    plt.close()  # 关闭图形释放内存
    return buf.getvalue()