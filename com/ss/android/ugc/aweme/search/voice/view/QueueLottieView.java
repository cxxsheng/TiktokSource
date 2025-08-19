package com.ss.android.ugc.aweme.search.voice.view;

import X.C0XNL;
import X.C1173640gXP;
import X.InterfaceC1173660gXR;
import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class QueueLottieView extends LottieAnimationView {
    public final LinkedList<Pair<String, Integer>> a;
    public String b;
    public boolean c;
    public final ArrayList<Animator.AnimatorListener> d;
    public final ArrayList<InterfaceC1173660gXR> e;

    public final ArrayList<Animator.AnimatorListener> getAnimatorListeners() {
        return this.d;
    }

    public final ArrayList<InterfaceC1173660gXR> getAssetListeners() {
        return this.e;
    }

    public final LinkedList<Pair<String, Integer>> getAssetQueue() {
        return this.a;
    }

    public final String getCurrentAsset() {
        return this.b;
    }

    public final boolean getCurrentAssetHasFinish() {
        return this.c;
    }

    public final void setCurrentAsset(String str) {
        this.b = str;
    }

    public final void setCurrentAssetHasFinish(boolean z) {
        this.c = z;
    }

    @Override // com.airbnb.lottie.LottieAnimationView
    public final void addAnimatorListener(Animator.AnimatorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.add(listener);
    }

    @Override // com.airbnb.lottie.LottieAnimationView, androidx.appcompat.widget.AppCompatImageView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.voi.v.QueueLottieView", "com_ss_android_ugc_aweme_search_voice_view_QueueLottieView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QueueLottieView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZJ(int i, String str) {
        this.b = str;
        this.c = false;
        setAnimation(str);
        setRepeatCount(i);
        playAnimation();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QueueLottieView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedList<>();
        this.d = new ArrayList<>();
        this.e = new ArrayList<>();
        super.addAnimatorListener(new C1173640gXP(this));
    }
}
