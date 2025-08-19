package com.bytedance.bdp.appbase.base.entity;

import com.bytedance.memoryx.StringBuilderCache;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class PerformanceEntity {
    public BatteryInfo batteryInfo;
    public CpuInfo cpuInfo;
    public FpsInfo fpsInfo;
    public GpuInfo gpuInfo;
    public MemoryInfo memoryInfo;
    public RouteRenderInfo routerRenderInfo;

    public static class RouteRenderInfo {
        public long completeRenderTime;
        public String pagePath;
        public long startRenderTime;

        public long renderTime() {
            return this.completeRenderTime - this.startRenderTime;
        }
    }

    public static class CpuInfo {
        public boolean LIZ;
        public double cpuRate;
        public long timestamp;

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CpuInfo{cpuRate=");
            sb.append(this.cpuRate);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public static class FpsInfo {
        public long LIZ;
        public boolean canGameUse;
        public int count;
        public JSONObject gameExtra;
        public long intervalMillis;
        public int predictedFps;

        public long fps() {
            if (this.LIZ == 0) {
                this.LIZ = Math.round(((this.count * 1.0d) * TimeUnit.SECONDS.toMillis(1L)) / this.intervalMillis);
            }
            return this.LIZ;
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FpsInfo{intervalMillis=");
            sb.append(this.intervalMillis);
            sb.append(", count=");
            sb.append(this.count);
            sb.append(", predictedFps=");
            sb.append(this.predictedFps);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public static class GpuInfo {
        public double gpuLoad;
        public double gpuUsage;

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GpuInfo{gpuUsage=");
            sb.append(this.gpuUsage);
            sb.append(", gpuLoad=");
            sb.append(this.gpuLoad);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public static class MemoryInfo {
        public long dalvikPss;
        public long javaHeapMaxSize;
        public long javaHeapUsedSize;
        public long nativePss;
        public long otherPss;
        public long timeStamp;
        public long totalPss;

        public float memoryUsedRate() {
            long j = this.javaHeapMaxSize;
            if (j <= 0) {
                return 0.0f;
            }
            float f = (this.javaHeapUsedSize * 1.0f) / j;
            if (Float.isNaN(f)) {
                return 0.0f;
            }
            return new BigDecimal(f).setScale(2, RoundingMode.HALF_UP).floatValue();
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MemoryInfo{javaHeapUsedSize=");
            sb.append(this.javaHeapUsedSize);
            sb.append(", javaHeapMaxSize=");
            sb.append(this.javaHeapMaxSize);
            sb.append(", dalvikPss=");
            sb.append(this.dalvikPss);
            sb.append(", nativePss=");
            sb.append(this.nativePss);
            sb.append(", otherPss=");
            sb.append(this.otherPss);
            sb.append(", totalPss=");
            sb.append(this.totalPss);
            sb.append("，usedRate=");
            sb.append(this.javaHeapUsedSize / this.javaHeapMaxSize);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PerformanceEntity{memoryInfo=");
        sb.append(this.memoryInfo);
        sb.append(", cpuInfo=");
        sb.append(this.cpuInfo);
        sb.append(", routerRenderInfo=");
        sb.append(this.routerRenderInfo);
        sb.append(", fpsInfo=");
        sb.append(this.fpsInfo);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static class BatteryInfo {
        public boolean batteryLow;
        public int batteryStatus;
        public double capacity;
        public long energy;
        public int health;
        public boolean present;
        public String technology;
        public int temperature;
        public int thermalStatus;
        public long timestamp;
        public int voltage;

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BatteryInfo{timestamp=");
            sb.append(this.timestamp);
            sb.append(", health=");
            sb.append(this.health);
            sb.append(", present=");
            sb.append(this.present);
            sb.append(", technology=");
            sb.append(this.technology);
            sb.append(", temperature=");
            sb.append(this.temperature);
            sb.append(", energy=");
            sb.append(this.energy);
            sb.append(", thermalStatus=");
            sb.append(this.thermalStatus);
            sb.append(", capacity=");
            sb.append(this.capacity);
            sb.append(", voltage=");
            sb.append(this.voltage);
            sb.append(", batteryStatus=");
            sb.append(this.batteryStatus);
            sb.append(", batteryLow=");
            sb.append(this.batteryLow);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }
}
