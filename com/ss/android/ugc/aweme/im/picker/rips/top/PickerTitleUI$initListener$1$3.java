package com.ss.android.ugc.aweme.im.picker.rips.top;

import X.C0MQH;
import X.C0MQI;
import android.widget.TextView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.rips.top.PickerTitleUI$initListener$1$3", f = "PickerTitleUI.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PickerTitleUI$initListener$1$3 extends SuspendLambda implements Function2<C0MQI, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PickerTitleUI this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerTitleUI$initListener$1$3(PickerTitleUI pickerTitleUI, Continuation<? super PickerTitleUI$initListener$1$3> continuation) {
        super(2, continuation);
        this.this$0 = pickerTitleUI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PickerTitleUI$initListener$1$3 pickerTitleUI$initListener$1$3 = new PickerTitleUI$initListener$1$3(this.this$0, continuation);
        pickerTitleUI$initListener$1$3.L$0 = obj;
        return pickerTitleUI$initListener$1$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C0MQI c0mqi, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c0mqi, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C0MQI c0mqi = (C0MQI) this.L$0;
            Intrinsics.checkNotNull(c0mqi, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.picker.params.TitleRightButtonStyle");
            C0MQH c0mqh = (C0MQH) c0mqi;
            TextView textView = this.this$0.rightText;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightText");
                textView = null;
            }
            textView.setVisibility(0);
            TextView textView3 = this.this$0.rightText;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightText");
                textView3 = null;
            }
            textView3.setText(c0mqh.LIZ);
            TextView textView4 = this.this$0.rightText;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightText");
                textView4 = null;
            }
            textView4.setEnabled(c0mqh.LIZIZ);
            TextView textView5 = this.this$0.rightText;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightText");
            } else {
                textView2 = textView5;
            }
            if (c0mqh.LIZIZ) {
                f = 1.0f;
            } else {
                f = 0.34f;
            }
            textView2.setAlpha(f);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
