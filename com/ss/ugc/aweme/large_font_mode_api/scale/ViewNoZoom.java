package com.ss.ugc.aweme.large_font_mode_api.scale;

import X.InterfaceC955550are;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ViewNoZoom {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new ViewNoZoom();
    }

    @JvmStatic
    public static final View noZoom(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Lazy lazy = ViewZoomApiKt.LIZ;
        ((InterfaceC955550are) ViewZoomApiKt.LIZ.getValue()).LIZ(view);
        return view;
    }

    public static ViewGroup noZoomAll$default(ViewGroup view, NoZoomStrategy noZoomStrategy, int i, Object obj) {
        if ((i & 2) != 0) {
            noZoomStrategy = NoZoomStrategy.NO_VIEW_ZOOM;
        }
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(noZoomStrategy, "noZoomStrategy");
        ViewZoomApiKt.LIZIZ(view, noZoomStrategy);
        return view;
    }
}
