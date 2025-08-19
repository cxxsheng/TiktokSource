package com.ss.android.ugc.aweme.dsp.guide.ui;

import X.C0XNL;
import X.C1033520ctP;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.guide.collect.IMusicDiversionBannerView;
import com.ss.android.ugc.aweme.music.model.CollectDiversion;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MusicDiversionLabelBanner extends FrameLayout implements IMusicDiversionBannerView {
    public final DmtTextView a;
    public final DmtTextView b;
    public final LinearLayout c;

    @Override // com.ss.android.ugc.aweme.guide.collect.IMusicDiversionBannerView
    public final void bindData(C1033520ctP musicDiversionBannerViewInfo) {
        Intrinsics.checkNotNullParameter(musicDiversionBannerViewInfo, "musicDiversionBannerViewInfo");
    }

    @Override // com.ss.android.ugc.aweme.guide.collect.IMusicDiversionBannerView
    public final void bindDiversionClick(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, listener);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.gu.ui.MusicDiversionLabelBanner", "com_ss_android_ugc_aweme_dsp_guide_ui_MusicDiversionLabelBanner_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicDiversionLabelBanner(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d265f, this, true), R.id._2er_res_0x7f0ab8c8);
        this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2eq_res_0x7f0ab8c7);
        this.c = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p_h_res_0x7f0a6c45);
    }

    @Override // com.ss.android.ugc.aweme.guide.collect.IMusicDiversionBannerView
    public final void bindData(CollectDiversion diversionData, C1033520ctP musicDiversionBannerViewInfo) {
        Intrinsics.checkNotNullParameter(diversionData, "diversionData");
        Intrinsics.checkNotNullParameter(musicDiversionBannerViewInfo, "musicDiversionBannerViewInfo");
        DmtTextView dmtTextView = this.a;
        if (dmtTextView != null && diversionData.getDiversionCount() > 0) {
            dmtTextView.setText(musicDiversionBannerViewInfo.LIZIZ);
            dmtTextView.setContentDescription(dmtTextView.getText());
        }
        DmtTextView dmtTextView2 = this.b;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(musicDiversionBannerViewInfo.LIZ);
            dmtTextView2.setContentDescription(dmtTextView2.getText());
        }
    }
}
