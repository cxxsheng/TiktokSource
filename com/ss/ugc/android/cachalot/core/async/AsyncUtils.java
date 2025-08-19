package com.ss.ugc.android.cachalot.core.async;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class AsyncUtils {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new AsyncUtils();
    }

    @JvmStatic
    public static final boolean LIZIZ(RecyclerView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object tag = view.getTag(2147483393);
        if (tag == null || !(tag instanceof Boolean)) {
            return false;
        }
        return ((Boolean) tag).booleanValue();
    }

    @JvmStatic
    public static final void attachRvPrefetchTraceRecorder(RecyclerView view, RvPrefetchTraceRecorder recorder) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        view.setTag(2147483397, recorder);
    }

    @JvmStatic
    public static final void LIZ(RecyclerView view, long j, long j2) {
        Object tag;
        RvPrefetchTraceRecorder rvPrefetchTraceRecorder;
        Intrinsics.checkNotNullParameter(view, "view");
        if (j2 > 1 && (tag = view.getTag(2147483397)) != null && (tag instanceof RvPrefetchTraceRecorder) && (rvPrefetchTraceRecorder = (RvPrefetchTraceRecorder) tag) != null) {
            rvPrefetchTraceRecorder.recordPrefetchTrace(j, j2);
        }
    }
}
