package com.ss.android.ugc.aweme.framework.services.dyext.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class SpiExtLogger {
    public static final SpiExtLogger INSTANCE = new SpiExtLogger();

    public final boolean isLocalTest() {
        return false;
    }

    public final void d(String label, String string, boolean z) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(string, "string");
        if (!isLocalTest() && z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(label);
            sb.append("] ");
            sb.append(string);
            ALog.d("spi-ext", StringBuilderCache.release(sb));
        }
    }

    public final void e(String label, String string, boolean z) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(string, "string");
        if (!isLocalTest() && z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(label);
            sb.append("] ");
            sb.append(string);
            ALog.e("spi-ext", StringBuilderCache.release(sb));
        }
    }

    public final void i(String label, String string, boolean z) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(string, "string");
        if (!isLocalTest() && z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(label);
            sb.append("] ");
            sb.append(string);
            ALog.i("spi-ext", StringBuilderCache.release(sb));
        }
    }

    public final void v(String label, String string, boolean z) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(string, "string");
        if (!isLocalTest() && z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(label);
            sb.append("] ");
            sb.append(string);
            ALog.v("spi-ext", StringBuilderCache.release(sb));
        }
    }

    public final void w(String label, String string, boolean z) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(string, "string");
        if (!isLocalTest() && z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(label);
            sb.append("] ");
            sb.append(string);
            ALog.w("spi-ext", StringBuilderCache.release(sb));
        }
    }
}
