package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips;

import X.C963960b5D;
import X.InterfaceC1728110uxi;
import Y.ACListenerS42S0100000_4;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MsgTabLandingDsBannerUIV1 extends AbsMsgTabLandingDsBannerUI {
    public ImageView landingDsArrow;
    public View landingDsContainer;
    public TextView landingDsTv;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1cd3;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.AbsMsgTabLandingDsBannerUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgTabLandingDsBannerUIV1(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.AbsMsgTabLandingDsBannerUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        init(myView);
    }

    private final void init(View view) {
        int i;
        Resources resources;
        int i2;
        this.landingDsContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n67);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n7a);
        this.landingDsTv = textView;
        if (textView != null) {
            textView.setText(C963960b5D.LIZ.LIZJ());
        }
        TextView textView2 = this.landingDsTv;
        if (textView2 != null) {
            if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                resources = view.getResources();
                i2 = R.color.__res_0x7f060ee7;
            } else {
                resources = view.getResources();
                i2 = R.color.__res_0x7f0601f4;
            }
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i2));
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n66);
        this.landingDsArrow = imageView;
        if (imageView != null) {
            if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                i = R.drawable.__res_0x7f084181;
            } else {
                i = R.drawable.__res_0x7f084180;
            }
            imageView.setImageResource(i);
        }
        View view2 = this.landingDsContainer;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS42S0100000_4(this, 372));
        }
    }
}
