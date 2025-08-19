package com.ss.android.ugc.aweme.qrcode.view;

import X.C0XNL;
import X.C831770WdI;
import X.C834310WhO;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ScanLineView extends AppCompatImageView implements ByteXGenericLifecycleObserver {
    public LifecycleOwner a;
    public long b;
    public float c;
    public float d;
    public final C834310WhO e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        LJ();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        AnimatorSet animatorSet;
        C834310WhO c834310WhO = this.e;
        if (c834310WhO != null && (animatorSet = c834310WhO.LIZ) != null) {
            animatorSet.cancel();
        }
    }

    public final void LJ() {
        AnimatorSet animatorSet = this.e.LIZ;
        if (animatorSet == null || !animatorSet.isRunning()) {
            C834310WhO c834310WhO = this.e;
            long j = this.b;
            float f = this.c;
            float f2 = this.d;
            if (c834310WhO.LIZ == null) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                c834310WhO.LIZ = animatorSet2;
                AnimatorSet.Builder builderPlay = animatorSet2.play(C834310WhO.LIZ(j, this));
                if (builderPlay != null) {
                    builderPlay.with(C834310WhO.LIZIZ(this, j, f, f2));
                }
            }
            AnimatorSet animatorSet3 = c834310WhO.LIZ;
            if (animatorSet3 != null) {
                animatorSet3.start();
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.v.ScanLineView", "com_ss_android_ugc_aweme_qrcode_view_ScanLineView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScanLineView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanLineView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = 2000L;
        this.e = new C834310WhO();
    }

    public final void LIZJ(LifecycleOwner lifecycleOwner, float f, float f2) {
        Object objCreateFailure;
        Lifecycle lifecycle;
        this.a = lifecycleOwner;
        this.b = 2000L;
        this.c = f;
        this.d = f2;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        try {
            objCreateFailure = C831770WdI.LIZ(getContext());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.qr.ut.qrc3", "gscalin1bitsaf", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Bitmap bitmap = (Bitmap) objCreateFailure;
        if (bitmap != null) {
            setImageBitmap(bitmap);
        }
    }
}
