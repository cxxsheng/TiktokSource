package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.module;

import android.widget.TextView;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.PreviewVideoConfig;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.viewmodel.VideoSelectVM;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.module.EditSelectVideoModule$initObservers$2", f = "EditSelectVideoModule.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes22.dex */
public final class EditSelectVideoModule$initObservers$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ EditSelectVideoModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditSelectVideoModule$initObservers$2(EditSelectVideoModule editSelectVideoModule, Continuation<? super EditSelectVideoModule$initObservers$2> continuation) {
        super(2, continuation);
        this.this$0 = editSelectVideoModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditSelectVideoModule$initObservers$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            EditSelectVideoModule editSelectVideoModule = this.this$0;
            if (editSelectVideoModule.s != null) {
                PreviewVideoConfig previewVideoConfig = editSelectVideoModule.c;
                String str = editSelectVideoModule.d;
                this.label = 1;
                obj = VideoSelectVM.Yk1(previewVideoConfig, str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        Pair pair = (Pair) obj;
        if (pair != null) {
            EditSelectVideoModule editSelectVideoModule2 = this.this$0;
            String str2 = (String) pair.getFirst();
            String str3 = (String) pair.getSecond();
            editSelectVideoModule2.x = true;
            TextView textView = editSelectVideoModule2.g;
            if (textView != null) {
                textView.setText(str2);
            }
            TextView textView2 = editSelectVideoModule2.h;
            if (textView2 != null) {
                textView2.setText(str3);
            }
        }
        return Unit.INSTANCE;
    }
}
