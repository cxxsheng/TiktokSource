package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import X.AbstractC19279010Nt;
import X.C0XNL;
import X.C101Q;
import X.C19278910Ns;
import X.C19279110Nu;
import X.C19279210Nv;
import X.C643102Wc;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SimplePairImageView extends FrameLayout {
    public final C19278910Ns a;
    public final SmartImageView b;
    public final SmartImageView c;
    public final RelativeLayout d;
    public final RelativeLayout e;
    public boolean f;

    public final void LIZIZ() {
        List listReversed = CollectionsKt___CollectionsKt.reversed(new C643102Wc(this));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        Iterator it = listReversed.iterator();
        while (it.hasNext()) {
            addView((View) it.next());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.be.gu.SimplePairImageView", "com_ss_android_ugc_aweme_im_sdk_notification_bean_guide_SimplePairImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(Function1<? super C19278910Ns, Unit> configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        configuration.invoke(this.a);
        C101Q c101q = this.a.LIZIZ;
        Pair<Integer, Integer> pair = (Pair) CollectionsKt___CollectionsKt.firstOrNull((List) c101q.LIZ);
        if (pair == null) {
            pair = c101q.LIZIZ;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(pair.getFirst().intValue(), pair.getSecond().intValue());
        C101Q c101q2 = this.a.LIZIZ;
        Pair<Integer, Integer> pair2 = (Pair) CollectionsKt___CollectionsKt.lastOrNull((List) c101q2.LIZ);
        if (pair2 == null) {
            pair2 = c101q2.LIZIZ;
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(pair2.getFirst().intValue(), pair2.getSecond().intValue());
        C19278910Ns c19278910Ns = this.a;
        C101Q c101q3 = c19278910Ns.LIZIZ;
        c101q3.getClass();
        Pair<Integer, Integer> pair3 = (Pair) CollectionsKt___CollectionsKt.firstOrNull((List) c101q3.LIZ);
        if (pair3 == null) {
            pair3 = c101q3.LIZIZ;
        }
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(pair3.getFirst().intValue(), pair3.getSecond().intValue());
        if (Intrinsics.areEqual(c19278910Ns.LIZ, C19279110Nu.LIZ)) {
            int i = layoutParams3.width;
            int i2 = c19278910Ns.LJ;
            layoutParams3.width = i + i2;
            layoutParams3.height += i2;
        }
        C19278910Ns c19278910Ns2 = this.a;
        C101Q c101q4 = c19278910Ns2.LIZIZ;
        c101q4.getClass();
        Pair<Integer, Integer> pair4 = (Pair) CollectionsKt___CollectionsKt.lastOrNull((List) c101q4.LIZ);
        if (pair4 == null) {
            pair4 = c101q4.LIZIZ;
        }
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(pair4.getFirst().intValue(), pair4.getSecond().intValue());
        AbstractC19279010Nt abstractC19279010Nt = c19278910Ns2.LIZ;
        C19279210Nv c19279210Nv = C19279210Nv.LIZ;
        if (Intrinsics.areEqual(abstractC19279010Nt, c19279210Nv)) {
            int i3 = layoutParams4.width;
            int i4 = c19278910Ns2.LJ;
            layoutParams4.width = i3 + i4;
            layoutParams4.height += i4;
        }
        SmartImageView smartImageView = this.b;
        if (smartImageView != null) {
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(layoutParams);
            layoutParams5.addRule(13);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams5);
        }
        SmartImageView smartImageView2 = this.c;
        if (smartImageView2 != null) {
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(layoutParams2);
            layoutParams6.addRule(13);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams6);
        }
        if (this.a.LIZIZ.LIZ.size() == 1) {
            RelativeLayout relativeLayout = this.e;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
        } else {
            C19278910Ns c19278910Ns3 = this.a;
            layoutParams4.leftMargin = c19278910Ns3.LIZJ;
            int iAbs = Math.abs(c19278910Ns3.LIZLLL);
            if (this.a.LIZLLL > 0) {
                layoutParams3.topMargin = iAbs;
            } else {
                layoutParams4.topMargin = iAbs;
            }
            RelativeLayout relativeLayout2 = this.e;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(0);
            }
        }
        RelativeLayout relativeLayout3 = this.d;
        if (relativeLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout3, layoutParams3);
        }
        RelativeLayout relativeLayout4 = this.e;
        if (relativeLayout4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout4, layoutParams4);
        }
        if (this.a.LIZIZ.LIZ.size() != 1) {
            if (Intrinsics.areEqual(this.a.LIZ, c19279210Nv)) {
                RelativeLayout relativeLayout5 = this.e;
                if (relativeLayout5 != null) {
                    relativeLayout5.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.im_simple_pair_view_container_bg));
                }
                if (this.f) {
                    LIZIZ();
                    this.f = false;
                    return;
                }
                return;
            }
            RelativeLayout relativeLayout6 = this.d;
            if (relativeLayout6 != null) {
                relativeLayout6.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.im_simple_pair_view_container_bg));
            }
            if (!this.f) {
                LIZIZ();
            }
            this.f = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimplePairImageView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C19278910Ns();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d1c57, this, true);
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mz4);
        this.c = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nht);
        this.d = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.izg);
        this.e = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i6m);
    }
}
