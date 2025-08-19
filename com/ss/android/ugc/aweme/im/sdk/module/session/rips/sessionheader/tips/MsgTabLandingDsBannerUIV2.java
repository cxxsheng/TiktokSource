package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips;

import X.C555440Ljf;
import X.C963960b5D;
import X.InterfaceC1728110uxi;
import Y.ACListenerS42S0100000_4;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MsgTabLandingDsBannerUIV2 extends AbsMsgTabLandingDsBannerUI {
    public TextView landingDsCancel;
    public TextView landingDsConfirm;
    public View landingDsContainer;
    public TextView landingDsDescTv;
    public RemoteImageView landingDsIcon;
    public TextView landingDsTv;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1cd4;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.AbsMsgTabLandingDsBannerUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgTabLandingDsBannerUIV2(InterfaceC1728110uxi ripsContext) {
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
        this.landingDsContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n67);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n6__res_0x7f0a5eb3);
        this.landingDsTv = textView;
        if (textView != null) {
            textView.setText(C963960b5D.LIZ.LIZJ());
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n6__res_0x7f0a5eb0);
        this.landingDsDescTv = textView2;
        if (textView2 != null) {
            textView2.setText(C963960b5D.LIZ.LIZ());
        }
        this.landingDsIcon = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n6__res_0x7f0a5eb2);
        this.landingDsCancel = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n68);
        this.landingDsConfirm = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n69);
        RemoteImageView remoteImageView = this.landingDsIcon;
        if (remoteImageView != null) {
            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
            c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
            c555440Ljf.LIZ("cause_MsgTabLandingDsBannerUIV2");
            String strLIZIZ = C963960b5D.LIZ.LIZIZ();
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LIZLLL = strLIZIZ;
            ImFrescoHelper.loadFresco(frescoLoadParams);
        }
        TextView textView3 = this.landingDsCancel;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS42S0100000_4(this, 373));
        }
        TextView textView4 = this.landingDsConfirm;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS42S0100000_4(this, 374));
        }
    }
}
