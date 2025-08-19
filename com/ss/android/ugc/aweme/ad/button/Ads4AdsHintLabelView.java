package com.ss.android.ugc.aweme.ad.button;

import X.C0XNL;
import X.C951880alj;
import X.InterfaceC951890alk;
import X.RunnableC952303h8;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.button.Ads4AdsHintLabelView;
import com.ss.android.ugc.aweme.feed.model.Ads4AdsData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class Ads4AdsHintLabelView extends DmtTextView implements InterfaceC951890alk {
    public AwemeRawAd a;
    public long b;
    public RunnableC952303h8 c;

    @Override // X.InterfaceC951890alk
    public final void LJIJ() {
        RunnableC952303h8 runnableC952303h8 = this.c;
        if (runnableC952303h8 != null) {
            TimonTransmit.android_view_View_removeCallbacks(this, runnableC952303h8);
        }
    }

    @Override // X.InterfaceC951890alk
    public final void hide() {
        setVisibility(8);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.03h8] */
    @Override // X.InterfaceC951890alk
    public final void LJJJJJL() {
        int showButtonSeconds;
        setVisibility(8);
        this.b = 0L;
        RunnableC952303h8 runnableC952303h8 = this.c;
        if (runnableC952303h8 != null) {
            TimonTransmit.android_view_View_removeCallbacks(this, runnableC952303h8);
        }
        if (this.c == null) {
            this.c = new Runnable() { // from class: X.03h8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Ads4AdsHintLabelView ads4AdsHintLabelView = this.a;
                    ads4AdsHintLabelView.setVisibility(0);
                    ads4AdsHintLabelView.setAlpha(0.0f);
                    ads4AdsHintLabelView.animate().alpha(1.0f).setDuration(300L).start();
                }
            };
        }
        AwemeRawAd awemeRawAd = this.a;
        if (awemeRawAd != null) {
            showButtonSeconds = awemeRawAd.getShowButtonSeconds();
        } else {
            showButtonSeconds = 0;
        }
        long j = this.b;
        long j2 = showButtonSeconds * 1000;
        if (j >= j2) {
            setVisibility(0);
            setAlpha(1.0f);
        } else {
            TimonTransmit.android_view_View_postDelayed(this, this.c, j2 - j);
        }
        this.b = 0L;
    }

    @Override // X.InterfaceC951890alk
    public final void LJJIZ(C951880alj adsViewParams) {
        Ads4AdsData ads4adsData;
        Intrinsics.checkNotNullParameter(adsViewParams, "adsViewParams");
        setVisibility(8);
        Ads4AdsData.Companion companion = Ads4AdsData.Companion;
        AwemeRawAd awemeRawAd = adsViewParams.LIZ;
        companion.getClass();
        String hintText = null;
        if (!Ads4AdsData.Companion.LIZIZ(awemeRawAd)) {
            this.a = null;
            return;
        }
        AwemeRawAd awemeRawAd2 = adsViewParams.LIZ;
        this.a = awemeRawAd2;
        if (awemeRawAd2 != null && (ads4adsData = awemeRawAd2.getAds4adsData()) != null) {
            hintText = ads4adsData.getHintText();
        }
        setText(hintText);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.but.Ads4AdsHintLabelView", "com_ss_android_ugc_aweme_ad_button_Ads4AdsHintLabelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ads4AdsHintLabelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
