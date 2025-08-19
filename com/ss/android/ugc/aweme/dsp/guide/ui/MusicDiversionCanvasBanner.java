package com.ss.android.ugc.aweme.dsp.guide.ui;

import X.C0XNL;
import X.C1033520ctP;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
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
public final class MusicDiversionCanvasBanner extends FrameLayout implements IMusicDiversionBannerView {
    public final DmtTextView a;
    public final DmtTextView b;
    public final DmtTextView c;

    @Override // com.ss.android.ugc.aweme.guide.collect.IMusicDiversionBannerView
    public final void bindDiversionClick(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        DmtTextView dmtTextView = this.c;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.guide.collect.IMusicDiversionBannerView
    public final void bindData(C1033520ctP musicDiversionBannerViewInfo) {
        Intrinsics.checkNotNullParameter(musicDiversionBannerViewInfo, "musicDiversionBannerViewInfo");
        DmtTextView dmtTextView = this.a;
        if (dmtTextView != null) {
            dmtTextView.setText(musicDiversionBannerViewInfo.LIZIZ);
            dmtTextView.setContentDescription(dmtTextView.getText());
        }
        setContent(musicDiversionBannerViewInfo);
    }

    private final void setContent(C1033520ctP c1033520ctP) {
        DmtTextView dmtTextView = this.b;
        if (dmtTextView != null) {
            dmtTextView.setText(c1033520ctP.LIZJ);
            dmtTextView.setContentDescription(dmtTextView.getText());
        }
        DmtTextView dmtTextView2 = this.c;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(c1033520ctP.LIZ);
            dmtTextView2.setContentDescription(dmtTextView2.getText());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.gu.ui.MusicDiversionCanvasBanner", "com_ss_android_ugc_aweme_dsp_guide_ui_MusicDiversionCanvasBanner_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicDiversionCanvasBanner(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d265e, this, true);
        this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2eo_res_0x7f0ab8c5);
        this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2ep_res_0x7f0ab8c6);
        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2en_res_0x7f0ab8c4);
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
        setContent(musicDiversionBannerViewInfo);
    }
}
