package com.bytedance.libcore.perfcollector.osproxy;

import X.C403530FlE;
import X.InterfaceC446080HUl;
import android.os.SystemClock;
import android.util.LruCache;
import java.io.FileDescriptor;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class IoMonitor {
    public static final LruCache<Integer, C403530FlE> LIZ = new LruCache<>(64);
    public static final CopyOnWriteArrayList<InterfaceC446080HUl> LIZIZ = new CopyOnWriteArrayList<>();
    public static long LIZJ = 8;
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(78));

    public static void LIZ(FileDescriptor fileDescriptor) {
        C403530FlE c403530FlERemove;
        Intrinsics.checkNotNullParameter(fileDescriptor, "fileDescriptor");
        Lazy lazy = LIZLLL;
        if (lazy.getValue() == null) {
            return;
        }
        Field field = (Field) lazy.getValue();
        Intrinsics.checkNotNull(field);
        Object obj = field.get(fileDescriptor);
        if (obj != null) {
            int iIntValue = ((Integer) obj).intValue();
            if (iIntValue > 0 && (c403530FlERemove = LIZ.remove(Integer.valueOf(iIntValue))) != null) {
                float fElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - c403530FlERemove.LIZIZ) / 1000000.0f;
                if (fElapsedRealtimeNanos >= LIZJ) {
                    Iterator<InterfaceC446080HUl> it = LIZIZ.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ(fElapsedRealtimeNanos, c403530FlERemove.LIZ);
                    }
                    return;
                }
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
    }

    public static void LIZIZ(FileDescriptor fileDescriptor, String filePath) {
        Intrinsics.checkNotNullParameter(fileDescriptor, "fileDescriptor");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Lazy lazy = LIZLLL;
        if (lazy.getValue() == null) {
            return;
        }
        Field field = (Field) lazy.getValue();
        Intrinsics.checkNotNull(field);
        Object obj = field.get(fileDescriptor);
        if (obj != null) {
            int iIntValue = ((Integer) obj).intValue();
            if (iIntValue <= 0) {
                return;
            }
            LIZ.put(Integer.valueOf(iIntValue), new C403530FlE(filePath, SystemClock.elapsedRealtimeNanos()));
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
    }
}
