package com.bytedance.jarvis.experience.metric.alloc;

import X.InterfaceC1262210iqG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.experience.metric.SoLoader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class JavaAllocDetailMetrics {
    public static volatile JavaAllocDetailMetrics LIZLLL;
    public InterfaceC1262210iqG LIZIZ;
    public final AtomicInteger LIZ = new AtomicInteger(0);
    public int LIZJ = 0;

    private native ByteBuffer getAllocData(int i, int i2);

    private native long getAllocMetricsFunc();

    private native void ignoreCurrentThread(boolean z);

    private native void nativeStart();

    private native void nativeStop();

    private native void releaseAllocData(long j);

    private native void setMetricsType(int i);

    public static JavaAllocDetailMetrics LIZIZ() {
        if (LIZLLL == null) {
            synchronized (JavaAllocDetailMetrics.class) {
                if (LIZLLL == null) {
                    LIZLLL = new JavaAllocDetailMetrics();
                }
            }
        }
        return LIZLLL;
    }

    public final JSONObject LIZ() {
        ignoreCurrentThread(true);
        try {
            ByteBuffer allocData = getAllocData(1, 0);
            if (allocData != null) {
                allocData.order(ByteOrder.nativeOrder());
                long j = allocData.getLong();
                try {
                    try {
                        return LIZJ(allocData);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ja.exp2.met5.alloc.JavaAllocDetailMetrics", "getCurrentData", "org/json/JSONException", ProfileManager.VERSION);
                        releaseAllocData(j);
                    }
                } finally {
                    releaseAllocData(j);
                }
            }
            ignoreCurrentThread(false);
            return null;
        } finally {
            ignoreCurrentThread(false);
        }
    }

    public final void LJ() {
        if (this.LIZ.get() != 0 && this.LIZ.getAndDecrement() == 1) {
            long allocMetricsFunc = getAllocMetricsFunc();
            if (allocMetricsFunc != 0) {
                if (this.LIZJ != 0) {
                    nativeStop();
                    this.LIZJ = 0;
                }
                InterfaceC1262210iqG interfaceC1262210iqG = this.LIZIZ;
                if (interfaceC1262210iqG != null) {
                    interfaceC1262210iqG.LIZ(allocMetricsFunc);
                }
            }
        }
    }

    public final boolean LIZLLL(int i) {
        if (!SoLoader.hasInitialized() || (i & 15) == 0) {
            return false;
        }
        int i2 = this.LIZJ;
        if (i2 != i) {
            int i3 = i | i2;
            this.LIZJ = i3;
            setMetricsType(i3);
        }
        if (this.LIZ.getAndIncrement() != 0) {
            return true;
        }
        long allocMetricsFunc = getAllocMetricsFunc();
        if (allocMetricsFunc != 0) {
            nativeStart();
            InterfaceC1262210iqG interfaceC1262210iqG = this.LIZIZ;
            if (interfaceC1262210iqG != null && interfaceC1262210iqG.LIZIZ(allocMetricsFunc)) {
                return true;
            }
        }
        this.LIZ.decrementAndGet();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static JSONObject LIZJ(ByteBuffer byteBuffer) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        int i = byteBuffer.getInt();
        JSONObject jSONObject3 = null;
        if (i == 0) {
            return null;
        }
        JSONObject jSONObject4 = new JSONObject();
        if ((i & 1) != 0) {
            int i2 = byteBuffer.getInt();
            if (i2 == 0) {
                jSONObject2 = null;
            } else {
                jSONObject2 = new JSONObject();
                for (int i3 = 0; i3 < i2; i3++) {
                    JSONObject jSONObject5 = new JSONObject();
                    int i4 = byteBuffer.getInt();
                    jSONObject5.put("key", i4);
                    jSONObject5.put("size", byteBuffer.getLong());
                    jSONObject5.put("count", byteBuffer.getLong());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("level_");
                    sb.append(i4);
                    jSONObject2.put(StringBuilderCache.release(sb), jSONObject5);
                }
            }
            jSONObject4.put("alloc", jSONObject2);
        }
        if ((i & 2) != 0) {
            int i5 = byteBuffer.getInt();
            if (i5 == 0) {
                jSONObject = null;
            } else {
                jSONObject = new JSONObject();
                for (int i6 = 0; i6 < i5; i6++) {
                    JSONObject jSONObject6 = new JSONObject();
                    int i7 = byteBuffer.getInt();
                    jSONObject6.put("id", i7);
                    jSONObject6.put("size", byteBuffer.getLong());
                    jSONObject6.put("count", byteBuffer.getLong());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("thread_");
                    sb2.append(i7);
                    jSONObject.put(StringBuilderCache.release(sb2), jSONObject6);
                }
            }
            jSONObject4.put("thread", jSONObject);
        }
        if ((i & 4) != 0) {
            int i8 = byteBuffer.getInt();
            if (i8 != 0) {
                byte[] bArr = new byte[1024];
                jSONObject3 = new JSONObject();
                for (int i9 = 0; i9 < i8; i9++) {
                    JSONObject jSONObject7 = new JSONObject();
                    int i10 = byteBuffer.getInt();
                    if (i10 > 1024) {
                        byteBuffer.position((byteBuffer.position() + i10) - 1024);
                        byteBuffer.get(bArr, 0, 1024);
                        i10 = 1024;
                    } else {
                        byteBuffer.get(bArr, 0, i10);
                    }
                    String str = new String(bArr, 0, i10, StandardCharsets.US_ASCII);
                    jSONObject7.put("name", str);
                    jSONObject7.put("size", byteBuffer.getLong());
                    jSONObject7.put("count", byteBuffer.getLong());
                    jSONObject3.put(str, jSONObject7);
                }
            }
            jSONObject4.put("class", jSONObject3);
        }
        return jSONObject4;
    }
}
