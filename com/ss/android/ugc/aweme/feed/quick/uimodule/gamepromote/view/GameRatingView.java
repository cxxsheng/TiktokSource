package com.ss.android.ugc.aweme.feed.quick.uimodule.gamepromote.view;

import X.C0XNL;
import X.C817760Vvn;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GameRatingView extends LinearLayout {
    public int a;
    public Function1<? super Integer, Unit> b;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.uim.gam27.v.GameRatingView", "com_ss_android_ugc_aweme_feed_quick_uimodule_gamepromote_view_GameRatingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameRatingView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.a = 5;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, new int[]{R.attr.__res_0x7f040cf0}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = typedArrayObtainStyledAttributes.getInteger(0, this.a);
        typedArrayObtainStyledAttributes.recycle();
        int i = this.a;
        for (int i2 = 0; i2 < i; i2++) {
            int iDip2Px = (int) UIUtils.dip2Px(getContext(), 32.0f);
            View view = new View(getContext());
            view.setBackground(C817760Vvn.LIZLLL(R.drawable.__res_0x7f0813ce));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(this, view, 1314));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iDip2Px, iDip2Px);
            layoutParams.rightMargin = (int) UIUtils.dip2Px(getContext(), 8.0f);
            Pair pair = TuplesKt.to(view, layoutParams);
            addView((View) pair.getFirst(), (ViewGroup.LayoutParams) pair.getSecond());
        }
    }
}
