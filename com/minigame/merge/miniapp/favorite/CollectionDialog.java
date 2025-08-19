package com.minigame.merge.miniapp.favorite;

import X.C0JBN;
import X.C482310Ip0;
import X.C491870JAo;
import Y.ACListenerS48S0100000_11;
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
public final class CollectionDialog extends RetrieveGameDialog {
    public static final C491870JAo Companion = new C491870JAo();
    public final String START_TYPE_COLLECT_TYPE;
    public BdpAppContext bdpContext;
    public C0JBN clickEvent;
    public int exitType;

    @Override // com.minigame.merge.miniapp.exit.popup.RetrieveGameDialog
    public String getConfigName() {
        return "add_favorite";
    }

    public final BdpAppContext getBdpContext() {
        return this.bdpContext;
    }

    public final C0JBN getClickEvent() {
        return this.clickEvent;
    }

    public final int getExitType() {
        return this.exitType;
    }

    public final String getSTART_TYPE_COLLECT_TYPE() {
        return this.START_TYPE_COLLECT_TYPE;
    }

    public final void setExitType(int i) {
        this.exitType = i;
    }

    public final void setBdpContext(BdpAppContext bdpAppContext) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "<set-?>");
        this.bdpContext = bdpAppContext;
    }

    public final void setClickEvent(C0JBN c0jbn) {
        Intrinsics.checkNotNullParameter(c0jbn, "<set-?>");
        this.clickEvent = c0jbn;
    }

    @Override // com.minigame.merge.miniapp.exit.popup.RetrieveGameDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        onAncestorCreated(view, bundle);
        View mImage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qt__res_0x7f0a6f88);
        String picUrl = getPicUrl();
        if (picUrl != null) {
            Intrinsics.checkNotNullExpressionValue(mImage, "mImage");
            setPicture((ImageView) mImage, picUrl);
        }
        bindLottieBg(view);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qwv);
        String lottieUrl = getLottieUrl();
        if (lottieUrl != null && lottieAnimationView != null) {
            lottieAnimationView.setAnimationFromUrl(lottieUrl);
            lottieAnimationView.playAnimation();
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qub);
        if (textView != null) {
            textView.setText(getTitle());
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qt__res_0x7f0a6f85);
        if (textView2 != null) {
            textView2.setText(getDesc());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qt9), new ACListenerS48S0100000_11(this, 11));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qt_), new ACListenerS48S0100000_11(this, 12));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qt__res_0x7f0a6f87), new ACListenerS48S0100000_11(this, 13));
        C482310Ip0.LJJIJ(this.bdpContext, this.START_TYPE_COLLECT_TYPE);
    }

    @Override // com.minigame.merge.miniapp.exit.popup.RetrieveGameDialog, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (Intrinsics.areEqual(HostAppInfoUtil.getHostInfo().getAppId(), "1967")) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d248f, viewGroup, false);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d248e, viewGroup, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionDialog(C0JBN clickEvent, BdpAppContext bdpContext, int i, String str) {
        super(bdpContext, i, str, false);
        Intrinsics.checkNotNullParameter(clickEvent, "clickEvent");
        Intrinsics.checkNotNullParameter(bdpContext, "bdpContext");
        this.clickEvent = clickEvent;
        this.bdpContext = bdpContext;
        this.exitType = i;
        this.START_TYPE_COLLECT_TYPE = "collect_result";
    }
}
