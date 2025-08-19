package com.tt.miniapp.video.feature.supplier.impl;

import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.tt.miniapp.component.nativeview.video.InsertVideoPlayerApiHandler;
import com.tt.miniapp.video.feature.FeatureContext;
import com.tt.miniapp.video.feature.supplier.IFeatureSupplier;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class FirstVideoFeatureSupplier implements IFeatureSupplier<String> {
    public final BdpAppContext appContext;

    @Override // com.tt.miniapp.video.feature.supplier.IFeatureSupplier
    public String getKey() {
        return "first_video";
    }

    public FirstVideoFeatureSupplier(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    @Override // com.tt.miniapp.video.feature.supplier.IFeatureSupplier
    public String get(FeatureContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = InsertVideoPlayerApiHandler.Companion.getFirstVideoIdMap().get(Integer.valueOf(((MiniAppStatusService) this.appContext.getService(MiniAppStatusService.class)).getCurrentWebViewId()));
        if (!TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(str) && Intrinsics.areEqual(str, context.getVideoId())) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
        return ProfileManager.VERSION;
    }
}
