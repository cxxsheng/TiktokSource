package com.minigame.merge.miniapp.revisit;

import X.C0JBO;
import X.C482310Ip0;
import Y.ACListenerS40S0100000_2;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.minigame.merge.miniapp.exit.popup.RetrieveGameDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class RevisitGuideDialog extends RetrieveGameDialog {
    public static final C0JBO Companion = new Object() { // from class: X.0JBO
    };
    public BdpAppContext bdpContext;
    public int exitType;

    @Override // com.minigame.merge.miniapp.exit.popup.RetrieveGameDialog
    public String getConfigName() {
        return "api_revisit";
    }

    public final BdpAppContext getBdpContext() {
        return this.bdpContext;
    }

    public final int getExitType() {
        return this.exitType;
    }

    public final void setExitType(int i) {
        this.exitType = i;
    }

    public final void setBdpContext(BdpAppContext bdpAppContext) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "<set-?>");
        this.bdpContext = bdpAppContext;
    }

    @Override // com.minigame.merge.miniapp.exit.popup.RetrieveGameDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        onAncestorCreated(view, bundle);
        ImageView mImage = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qw8);
        String picUrl = getPicUrl();
        if (picUrl != null) {
            Intrinsics.checkNotNullExpressionValue(mImage, "mImage");
            setPicture(mImage, picUrl);
        }
        bindLottieBg(view);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qw7);
        String lottieUrl = getLottieUrl();
        if (lottieUrl != null && lottieAnimationView != null) {
            lottieAnimationView.setAnimationFromUrl(lottieUrl);
            lottieAnimationView.playAnimation();
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qw9);
        if (textView != null) {
            textView.setText(getTitle());
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qw5);
        if (textView2 != null) {
            textView2.setText(getDesc());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qw4), new ACListenerS40S0100000_2(this, 1237));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qw6), new ACListenerS40S0100000_2(this, 1238));
        C482310Ip0.LJJIJ(this.bdpContext, "revisit_guide");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RevisitGuideDialog(BdpAppContext bdpContext, int i, String str) {
        super(bdpContext, i, str, false);
        Intrinsics.checkNotNullParameter(bdpContext, "bdpContext");
        this.bdpContext = bdpContext;
        this.exitType = i;
    }

    @Override // com.minigame.merge.miniapp.exit.popup.RetrieveGameDialog, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (Intrinsics.areEqual(HostAppInfoUtil.getHostInfo().getAppId(), "1967")) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d249d, viewGroup, false);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d249c, viewGroup, false);
    }
}
