package com.bytedance.ies.ugc.aweme.classroom.course.video.gesture;

import X.C842180Wu5;
import X.C842550Wug;
import android.media.AudioManager;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.PhysicalParametersControlPresenter$observer$2$4", f = "PhysicalParametersControlPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class PhysicalParametersControlPresenter$observer$2$4 extends SuspendLambda implements Function4<Float, Float, PhysicalParametersType, Continuation<? super Unit>, Object> {
    public /* synthetic */ float F$0;
    public /* synthetic */ float F$1;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PhysicalParametersControlPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhysicalParametersControlPresenter$observer$2$4(PhysicalParametersControlPresenter physicalParametersControlPresenter, Continuation<? super PhysicalParametersControlPresenter$observer$2$4> continuation) {
        super(4, continuation);
        this.this$0 = physicalParametersControlPresenter;
    }

    public final Object invoke(float f, float f2, PhysicalParametersType physicalParametersType, Continuation<? super Unit> continuation) {
        PhysicalParametersControlPresenter$observer$2$4 physicalParametersControlPresenter$observer$2$4 = new PhysicalParametersControlPresenter$observer$2$4(this.this$0, continuation);
        physicalParametersControlPresenter$observer$2$4.F$0 = f;
        physicalParametersControlPresenter$observer$2$4.F$1 = f2;
        physicalParametersControlPresenter$observer$2$4.L$0 = physicalParametersType;
        return physicalParametersControlPresenter$observer$2$4.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(Float f, Float f2, PhysicalParametersType physicalParametersType, Continuation<? super Unit> continuation) {
        return invoke(f.floatValue(), f2.floatValue(), physicalParametersType, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WindowManager.LayoutParams attributes;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            float f = this.F$0;
            float f2 = this.F$1;
            PhysicalParametersType physicalParametersType = (PhysicalParametersType) this.L$0;
            int i = C842550Wug.LIZ[physicalParametersType.ordinal()];
            int i2 = 1;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (C842180Wu5.LIZJ(this.this$0)) {
                            PhysicalParametersControlPresenter physicalParametersControlPresenter = this.this$0;
                            FragmentActivity activity = QPresenterKt.getActivity(physicalParametersControlPresenter);
                            physicalParametersControlPresenter.getClass();
                            Window window = activity.getWindow();
                            if (window != null && (attributes = window.getAttributes()) != null) {
                                attributes.screenBrightness = Math.min(1.0f, Math.max(f, 0.0f));
                                window.setAttributes(attributes);
                            }
                            this.this$0.F0(physicalParametersType);
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (f != 0.0f) {
                    if (f < 0.0f) {
                        i2 = -1;
                    }
                    AudioManager audioManager = (AudioManager) this.this$0.n.getValue();
                    if (audioManager != null) {
                        audioManager.adjustStreamVolume(3, i2, 0);
                    }
                    this.this$0.H0(physicalParametersType, r5.v0(), f2, false, true);
                }
            } else if (f2 > 0.0f && f < f2 && C842180Wu5.LIZJ(this.this$0)) {
                AudioManager audioManager2 = (AudioManager) this.this$0.n.getValue();
                if (audioManager2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_setStreamVolume(audioManager2, 3, (int) f, 0);
                }
                this.this$0.H0(physicalParametersType, f, f2, true, false);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
