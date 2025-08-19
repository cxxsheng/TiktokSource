package com.bytedance.ies.ugc.aweme.classroom.course.video.speed;

import X.C842180Wu5;
import X.InterfaceC842820Wv7;
import X.InterfaceC843780Wwf;
import com.bytedance.dux.text.DuxTextView;
import java.util.HashMap;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.speed.FullScreenSpeedPanelPresenter$initComponent$1$2", f = "FullScreenSpeedPanelPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class FullScreenSpeedPanelPresenter$initComponent$1$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ FullScreenSpeedPanelPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenSpeedPanelPresenter$initComponent$1$2(FullScreenSpeedPanelPresenter fullScreenSpeedPanelPresenter, Continuation<? super FullScreenSpeedPanelPresenter$initComponent$1$2> continuation) {
        super(2, continuation);
        this.this$0 = fullScreenSpeedPanelPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FullScreenSpeedPanelPresenter$initComponent$1$2 fullScreenSpeedPanelPresenter$initComponent$1$2 = new FullScreenSpeedPanelPresenter$initComponent$1$2(this.this$0, continuation);
        fullScreenSpeedPanelPresenter$initComponent$1$2.Z$0 = ((Boolean) obj).booleanValue();
        return fullScreenSpeedPanelPresenter$initComponent$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float currentSpeed;
        boolean z;
        InterfaceC842820Wv7 videoStateInquirer;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z2 = this.Z$0;
            FullScreenSpeedPanelPresenter fullScreenSpeedPanelPresenter = this.this$0;
            if (fullScreenSpeedPanelPresenter.f7605m) {
                if (z2) {
                    fullScreenSpeedPanelPresenter.getClass();
                    InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(fullScreenSpeedPanelPresenter);
                    if (interfaceC843780WwfLIZIZ != null && (videoStateInquirer = interfaceC843780WwfLIZIZ.getVideoStateInquirer()) != null) {
                        currentSpeed = videoStateInquirer.getCurrentSpeed();
                    } else {
                        currentSpeed = 1.0f;
                    }
                    HashMap<Float, DuxTextView> mapE0 = fullScreenSpeedPanelPresenter.E0();
                    Set<Float> setKeySet = mapE0.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    for (Float f : setKeySet) {
                        DuxTextView duxTextView = mapE0.get(f);
                        if (duxTextView != null) {
                            if (f.floatValue() == currentSpeed) {
                                z = true;
                            } else {
                                z = false;
                            }
                            duxTextView.setSelected(z);
                        }
                    }
                    this.this$0.showWithAnimation();
                } else {
                    fullScreenSpeedPanelPresenter.w0();
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
