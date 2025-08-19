package com.bytedance.minigame.merge.app.minigame.live.module.living.view;

import X.C0XNL;
import X.C496360JRv;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ScrollView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class GLiveBottomGradualScrollView extends ScrollView {
    public final float mFadeEdgeStrength;

    public boolean com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveBottomGradualScrollView__dispatchTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveBottomGradualScrollView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveBottomGradualScrollView_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_dispatchScrollViewTouchEvent(this, motionEvent);
    }

    @Override // android.widget.ScrollView, android.view.View
    public float getTopFadingEdgeStrength() {
        return 0.0f;
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveBottomGradualScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // android.widget.ScrollView, android.view.View
    public float getBottomFadingEdgeStrength() {
        return this.mFadeEdgeStrength;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GLiveBottomGradualScrollView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        getContext();
        this.mFadeEdgeStrength = C496360JRv.LIZIZ(10.0f);
    }

    public static boolean com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveBottomGradualScrollView_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_dispatchScrollViewTouchEvent(GLiveBottomGradualScrollView gLiveBottomGradualScrollView, MotionEvent motionEvent) {
        if (JatoBoostLancet.isEnable("dispatchScrollViewTouchEvent")) {
            PlayerJatoHelper.onViewScroll();
        }
        return gLiveBottomGradualScrollView.com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveBottomGradualScrollView__dispatchTouchEvent$___twin___(motionEvent);
    }

    public static boolean com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveBottomGradualScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(GLiveBottomGradualScrollView gLiveBottomGradualScrollView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(gLiveBottomGradualScrollView.com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveBottomGradualScrollView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, gLiveBottomGradualScrollView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.mod.liv114.v.GLiveBottomGradualScrollView", "com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveBottomGradualScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GLiveBottomGradualScrollView(Context context, AttributeSet attr) {
        super(context, attr);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        getContext();
        this.mFadeEdgeStrength = C496360JRv.LIZIZ(10.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GLiveBottomGradualScrollView(Context context, AttributeSet attr, int i) {
        super(context, attr, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        getContext();
        this.mFadeEdgeStrength = C496360JRv.LIZIZ(10.0f);
    }
}
