package com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle;

import com.ss.android.ugc.aweme.editSticker.text.view.ColorSelectLayout;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle.NewTextScene$initDialogContent$4", f = "NewTextScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class NewTextScene$initDialogContent$4 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
    public /* synthetic */ int I$0;
    public int label;
    public final /* synthetic */ NewTextScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewTextScene$initDialogContent$4(NewTextScene newTextScene, Continuation<? super NewTextScene$initDialogContent$4> continuation) {
        super(2, continuation);
        this.this$0 = newTextScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NewTextScene$initDialogContent$4 newTextScene$initDialogContent$4 = new NewTextScene$initDialogContent$4(this.this$0, continuation);
        newTextScene$initDialogContent$4.I$0 = ((Number) obj).intValue();
        return newTextScene$initDialogContent$4;
    }

    public final Object invoke(int i, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Integer.valueOf(i), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Unit> continuation) {
        return invoke(num.intValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            int i = this.I$0;
            ColorSelectLayout colorSelectLayout = this.this$0.D;
            if (colorSelectLayout != null) {
                colorSelectLayout.setSelectColorView(i);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
