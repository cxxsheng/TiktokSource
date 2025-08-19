package com.bytedance.android.livesdk.widget.gesture;

import X.C0XNL;
import Y.ACallableS103S0200000_3;
import android.content.Context;
import android.media.AudioManager;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VolumeView extends IndicatorView {
    public final int[] i;
    public AudioManager j;
    public float k;
    public final Disposable l;

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    public float getMinValue() {
        return 0.0f;
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    public int[] getIconArray() {
        return this.i;
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    public float getMaxValue() {
        return this.k;
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    public float getSystemValue() {
        try {
            AudioManager audioManager = this.j;
            if (audioManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioManager");
                audioManager = null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.w.ges.vol2", "gsysva", "java/lang/Throwable", ProfileManager.VERSION);
            return 0.0f;
        }
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (!this.l.isDisposed()) {
            this.l.dispose();
        }
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.ges.vol2", "com_bytedance_android_livesdk_widget_gesture_VolumeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    public void setValue(float f) {
        int i = (int) f;
        try {
            AudioManager audioManager = this.j;
            if (audioManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioManager");
                audioManager = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_setStreamVolume(audioManager, 3, i, 8);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.w.ges.vol2", "seva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        float f2 = i;
        LJIIJ(f2);
        LJIIJJI(f2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0, 8);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = new int[]{R.drawable.__res_0x7f0872aa, R.drawable.__res_0x7f0872ab, R.drawable.__res_0x7f0872ac, R.drawable.__res_0x7f0872ad, R.drawable.__res_0x7f0872ae, R.drawable.__res_0x7f0872af, R.drawable.__res_0x7f0872b0, R.drawable.__res_0x7f0872b1};
        this.k = 255.0f;
        Disposable disposableSubscribe = Completable.fromCallable(new ACallableS103S0200000_3(context, this, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Action() { // from class: X.06je
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, RxUtil.LIZIZ);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.l = disposableSubscribe;
    }
}
