package com.tt.miniapp.preload;

import com.bytedance.bdp.appbase.location.contextservice.LocationService;
import com.tt.miniapp.base.MiniAppContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PreloadFlavor {
    public static final PreloadFlavor INSTANCE = new PreloadFlavor();

    @JvmStatic
    public static final void preloadClass(MiniAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        ((LocationService) appContext.getService(LocationService.class)).preload();
    }
}
