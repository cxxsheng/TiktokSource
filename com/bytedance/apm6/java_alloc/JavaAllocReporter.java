package com.bytedance.apm6.java_alloc;

import X.C1262140iq9;
import X.InterfaceC1262170iqC;
import com.bytedance.apm6.java_alloc.JavaAllocReporter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes21.dex */
public final class JavaAllocReporter {
    public final C1262140iq9 LIZ = new InterfaceC1262170iqC() { // from class: X.0iq9
        public final C1262150iqA LIZ = new C1262150iqA();
        public C1262160iqB LIZIZ;
        public long LIZJ;
        public long LIZLLL;
        public String LJ;

        @Override // X.InterfaceC1262170iqC
        public final void LIZ(String str, long j, long j2, int i, C1262160iqB c1262160iqB, long j3, long j4) {
            this.LIZIZ = c1262160iqB;
            this.LIZJ = j3;
            this.LIZLLL = j4;
            this.LJ = str;
            if (C1284350jPy.LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("report totalObjectsCount: ");
                sb.append(j);
                sb.append(", totalBytes: ");
                sb.append(j2);
                sb.append(", recordCount: ");
                sb.append(i);
                C1284320jPv.LIZ("JavaAllocReporter", StringBuilderCache.release(sb));
            }
        }

        @Override // X.InterfaceC1262170iqC
        public final void LIZIZ(String str, int i, int i2, long j, int i3, long j2, C1262190iqE c1262190iqE, int i4) {
            String str2;
            c1262190iqE.LIZ(this.LIZ);
            if (((ArrayList) this.LIZ.LIZ).size() > 0) {
                StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) ((ArrayList) this.LIZ.LIZ).toArray(new StackTraceElement[0]);
                if (i4 == 1) {
                    str2 = "HighFrequency";
                } else {
                    str2 = "LargeObject";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("java_alloc(");
                sb.append(str2);
                sb.append(") class: ");
                sb.append(str);
                JavaAllocReporter.AllocThrowable allocThrowable = new JavaAllocReporter.AllocThrowable(StringBuilderCache.release(sb), stackTraceElementArr);
                if (C1284350jPy.LIZ()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("report class: ");
                    sb2.append(str);
                    sb2.append(", java_alloc count: ");
                    sb2.append(i);
                    sb2.append(", bytes: ");
                    sb2.append(i2);
                    sb2.append(", cost_time: ");
                    sb2.append(j);
                    sb2.append(", gc_cost: ");
                    sb2.append(j2);
                    sb2.append(", trace: ");
                    sb2.append(this.LIZ.LIZIZ.toString());
                    C1284320jPv.LIZ("JavaAllocReporter", StringBuilderCache.release(sb2));
                }
                HashMap map = new HashMap();
                map.put("java_alloc_count", String.valueOf(i));
                map.put("java_alloc_size", String.valueOf(i2));
                map.put("java_alloc_sample", String.valueOf(this.LIZIZ.LIZIZ));
                map.put("java_alloc_count_threshold", String.valueOf(this.LIZIZ.LIZLLL));
                map.put("java_alloc_size_threshold", String.valueOf(this.LIZIZ.LJ));
                map.put("java_alloc_duration", String.valueOf(this.LIZLLL - this.LIZJ));
                map.put("java_alloc_scene", this.LJ);
                map.put("java_alloc_gc_count", String.valueOf(i3));
                map.put("java_alloc_cost_time", String.valueOf(j));
                map.put("java_alloc_gc_cost", String.valueOf(j2));
                EnsureManager.ensureNotReachHere(allocThrowable, "java_alloc", map);
            }
            C1262150iqA c1262150iqA = this.LIZ;
            ((ArrayList) c1262150iqA.LIZ).clear();
            c1262150iqA.LIZIZ.setLength(0);
        }
    };

    public static final class AllocThrowable extends Throwable {
        public final StackTraceElement[] elements;
        public final String msg;

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }

        @Override // java.lang.Throwable
        public StackTraceElement[] getStackTrace() {
            return this.elements;
        }

        @Override // java.lang.Throwable
        public String toString() {
            return this.msg;
        }

        public AllocThrowable(String str, StackTraceElement[] stackTraceElementArr) {
            this.msg = str;
            this.elements = stackTraceElementArr;
        }
    }

    public static void LIZ(char[] cArr, int i, byte[] bArr) {
        int i2 = 0;
        if (i > cArr.length) {
            int length = i - cArr.length;
            while (i2 < cArr.length) {
                cArr[i2] = (char) (bArr[i2 + length] & 255);
                i2++;
            }
            return;
        }
        while (i2 < i) {
            cArr[i2] = (char) (bArr[i2] & 255);
            i2++;
        }
    }
}
