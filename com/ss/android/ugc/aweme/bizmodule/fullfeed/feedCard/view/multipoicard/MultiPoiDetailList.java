package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.multipoicard;

import X.C08Q5;
import X.C0XNL;
import X.InterfaceC1010170cHk;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.experiment.NearbyMultiPoiCardUIExperiment;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.NearbyMultiPoiCardBgStyleHelper;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MultiPoiDetailList extends LinearLayout implements InterfaceC1010170cHk {
    public static final Long[] e = {680L, 520L, 560L};
    public static final Long[] f = {40L, 280L, 400L};
    public static final Float[] g = {Float.valueOf(90.0f), Float.valueOf(40.0f), Float.valueOf(30.0f)};
    public List<? extends SimplePoiInfoStruct> a;
    public C08Q5 b;
    public final List<MultiPoiDetailViewHolder> c;
    public final List<AnimatorSet> d;

    public final C08Q5 getMItemClickListener() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LIZIZ();
    }

    public final void LIZIZ() {
        for (AnimatorSet animatorSet : this.d) {
            if (animatorSet.isStarted()) {
                animatorSet.cancel();
            }
        }
    }

    public final void setMItemClickListener(C08Q5 c08q5) {
        this.b = c08q5;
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bi.fu.fee3.v.mul60.MultiPoiDetailList", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_multipoicard_MultiPoiDetailList_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiPoiDetailList(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = CollectionsKt__CollectionsKt.emptyList();
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "MultiPoiDetailList_<init>_mHandler");
        this.c = new ArrayList();
        this.d = new ArrayList();
        setOrientation(1);
    }

    @Override // X.InterfaceC1010170cHk
    public final void LIZ(int i, int i2) {
        float fDip2Px;
        int i3 = 0;
        for (Object obj : ViewKt.getChildren(this)) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = (View) obj;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (i == 0) {
                if (i3 != 0 || NearbyMultiPoiCardUIExperiment.LIZIZ()) {
                    fDip2Px = UIUtils.dip2Px(getContext(), 20.0f);
                } else {
                    Lazy lazy = NearbyMultiPoiCardBgStyleHelper.LIZ;
                    if (NearbyMultiPoiCardBgStyleHelper.LJIIIIZZ(Integer.valueOf(i2)) || NearbyMultiPoiCardBgStyleHelper.LJIIIZ(Integer.valueOf(i2))) {
                        fDip2Px = UIUtils.dip2Px(getContext(), 32.0f);
                    } else {
                        fDip2Px = UIUtils.dip2Px(getContext(), 24.0f);
                    }
                }
            } else if (i3 == 0) {
                Lazy lazy2 = NearbyMultiPoiCardBgStyleHelper.LIZ;
                if (NearbyMultiPoiCardBgStyleHelper.LJIIIIZZ(Integer.valueOf(i2))) {
                    fDip2Px = UIUtils.dip2Px(getContext(), 28.0f);
                } else if (NearbyMultiPoiCardBgStyleHelper.LJIIIZ(Integer.valueOf(i2))) {
                    fDip2Px = UIUtils.dip2Px(getContext(), 30.0f);
                } else {
                    fDip2Px = UIUtils.dip2Px(getContext(), 16.0f);
                }
            } else {
                fDip2Px = UIUtils.dip2Px(getContext(), 12.0f);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) fDip2Px;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
            i3 = i4;
        }
    }
}
