package com.ss.android.ugc.aweme.face2face.ui;

import X.C0XNL;
import X.C1361140lPp;
import X.C1361530lQS;
import X.C679360Qe3;
import X.InterfaceC1361150lPq;
import Y.AConsumerS116S0100000_29;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.face2face.event.Face2FaceAdvertisementActivityInfo;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.widget.RoundCornerFrameLayout;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class F2fGroupCreateItemView extends RoundCornerFrameLayout implements InterfaceC1361150lPq {
    public Disposable c;
    public final Lazy d;
    public final Lazy e;

    @Override // X.InterfaceC1361150lPq
    public final void LIZIZ(C1361530lQS c1361530lQS, int i) {
    }

    private final C1361140lPp getF2fViewModel() {
        return (C1361140lPp) this.e.getValue();
    }

    private final TextView getTvDesc() {
        return (TextView) this.d.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Disposable disposableSubscribe;
        PublishSubject<Face2FaceAdvertisementActivityInfo> publishSubject;
        Observable<Face2FaceAdvertisementActivityInfo> observableObserveOn;
        super.onAttachedToWindow();
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        C1361140lPp f2fViewModel = getF2fViewModel();
        if (f2fViewModel != null && (publishSubject = f2fViewModel.e) != null && (observableObserveOn = publishSubject.observeOn(AndroidSchedulers.mainThread())) != null) {
            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 304), 51), new AConsumerS116S0100000_29((Function1) AFLambdaS356S0000000_4.get$arr$(268), 51));
        } else {
            disposableSubscribe = null;
        }
        this.c = disposableSubscribe;
    }

    public final void LIZJ(String str) {
        boolean z;
        TextView tvDesc = getTvDesc();
        if (tvDesc != null) {
            tvDesc.setText(str);
        }
        TextView tvDesc2 = getTvDesc();
        if (tvDesc2 != null) {
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            ViewExtentionKt.LIZIZ(tvDesc2, !z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2fGroupCreateItemView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS860S0100000_29(this, 268));
        this.e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new ALambdaS860S0100000_29(context, 267));
        View.inflate(context, R.layout.__res_0x7f0d12f6, this);
        Face2FaceAdvertisementActivityInfo face2FaceAdvertisementActivityInfo = C679360Qe3.LIZ;
        LIZJ(face2FaceAdvertisementActivityInfo != null ? face2FaceAdvertisementActivityInfo.LJJZZIII() : null);
    }

    @Override // com.ss.android.ugc.aweme.widget.RoundCornerFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fac1.ui.F2fGroupCreateItemView", "com_ss_android_ugc_aweme_face2face_ui_F2fGroupCreateItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
