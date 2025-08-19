package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips;

import X.InterfaceC1728110uxi;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class TabPushBannerUI extends BasicPushBannerUI {
    public float barHeight;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerUI
    public float getBarHeight() {
        return this.barHeight;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public BasicPushBannerLogic provideLogic() {
        return new TabPushBannerLogic(getInjectionAware());
    }

    public void setBarHeight(float f) {
        this.barHeight = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabPushBannerUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.barHeight = 44.0f;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
    }
}
