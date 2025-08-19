package com.tt.miniapphost.ad.banner;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.StatefulNativeComponent;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.option.ext.WebEventCallback;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class AdContainerComponent extends StatefulNativeComponent {
    public AdContainerView mAdContainerView;

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdContainerComponent(MiniAppContext miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onDestroy(WebEventCallback webEventCallback) {
        super.onDestroy(webEventCallback);
        AdContainerView adContainerView = this.mAdContainerView;
        Intrinsics.checkNotNull(adContainerView);
        adContainerView.removeView(webEventCallback);
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public void onPagePause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPagePause(owner);
        AdContainerView adContainerView = this.mAdContainerView;
        Intrinsics.checkNotNull(adContainerView);
        adContainerView.onViewPause();
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public void onPageResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPageResume(owner);
        AdContainerView adContainerView = this.mAdContainerView;
        Intrinsics.checkNotNull(adContainerView);
        adContainerView.onViewResume();
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
        AdContainerView adContainerView = this.mAdContainerView;
        Intrinsics.checkNotNull(adContainerView);
        adContainerView.updateView(updateProperties, webEventCallback);
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public View onCreateView(Context context, AbsoluteLayout container, ParamsProvider properties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(properties, "properties");
        boolean z = true;
        boolean z2 = false;
        try {
            if (properties.asJsonObj().optInt("bannerType", 0) != 1) {
                z = false;
            }
            z2 = z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ban.adc24", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BaseNativeComponent", e);
        }
        AdContainerView adContainerView = new AdContainerView(getComponentId(), container, this, z2);
        this.mAdContainerView = adContainerView;
        Intrinsics.checkNotNull(adContainerView);
        adContainerView.addView(properties, webEventCallback);
        AdContainerView adContainerView2 = this.mAdContainerView;
        Intrinsics.checkNotNull(adContainerView2);
        return adContainerView2;
    }
}
