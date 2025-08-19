package com.ss.android.ugc.aweme.interaction.barrage.widget;

import X.AbstractC1347500l3p;
import X.C09BC;
import X.C0XNL;
import X.C1318760kJT;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.widget.MarqueeView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class VideoMusicTitleLayout extends AbstractC1347500l3p implements Observer<C09BC> {
    public MarqueeView n;
    public boolean o;

    @Override // X.AbstractC1347520l3r
    public int getLayout() {
        return R.layout.__res_0x7f0d1086;
    }

    public final void LJ() {
        if (!this.o) {
            return;
        }
        this.o = false;
        MarqueeView marqueeView = this.n;
        if (marqueeView != null) {
            marqueeView.LIZ();
        }
    }

    @Override // X.AbstractC1347520l3r
    public final void LIZIZ() {
        this.n = (MarqueeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rux);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rtp);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rsx);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rur);
    }

    @Override // X.AbstractC1347520l3r
    public final void LIZJ(C1318760kJT dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        dataCenter.al1("stopPlayAnimation", this, false);
        dataCenter.al1("startPlayAnimation", this, false);
        dataCenter.al1("pausePlayAnimation", this, false);
    }

    @Override // X.AbstractC1347500l3p, X.AbstractC1347520l3r, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.w.VideoMusicTitleLayout", "com_ss_android_ugc_aweme_interaction_barrage_widget_VideoMusicTitleLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C09BC c09bc = (C09BC) obj;
        if (c09bc != null) {
            String str = c09bc.LIZ;
            int iHashCode = str.hashCode();
            if (iHashCode != -2058685350) {
                if (iHashCode != -1661876786) {
                    if (iHashCode == 307897710 && str.equals("startPlayAnimation") && !this.o) {
                        this.o = true;
                        MarqueeView marqueeView = this.n;
                        if (marqueeView != null) {
                            marqueeView.LIZIZ();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!str.equals("stopPlayAnimation") || !this.o) {
                    return;
                }
                this.o = false;
                MarqueeView marqueeView2 = this.n;
                if (marqueeView2 == null) {
                    return;
                }
                marqueeView2.LIZJ();
                return;
            }
            if (!str.equals("pausePlayAnimation")) {
                return;
            }
            LJ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoMusicTitleLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
