package com.ss.android.ugc.aweme.im.business.chat.feature.input.old;

import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import t.TimonTransmit;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI$jumpMentionInput$3$2", f = "InputUI.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class InputUI$jumpMentionInput$3$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $source;
    public int label;
    public final /* synthetic */ InputUI<inputLogic> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputUI$jumpMentionInput$3$2(String str, InputUI<inputLogic> inputUI, Continuation<? super InputUI$jumpMentionInput$3$2> continuation) {
        super(2, continuation);
        this.$source = str;
        this.this$0 = inputUI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InputUI$jumpMentionInput$3$2(this.$source, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(this.$source, "incentive_task_panel")) {
                j = 500;
            } else {
                j = 0;
            }
            SearchableEditText searchableEditTextM869getEditText = this.this$0.m869getEditText();
            if (searchableEditTextM869getEditText != null) {
                final InputUI<inputLogic> inputUI = this.this$0;
                Boxing.boxBoolean(TimonTransmit.android_view_View_postDelayed(searchableEditTextM869getEditText, new Runnable() { // from class: X.0ugh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SearchableEditText searchableEditTextM869getEditText2 = inputUI.m869getEditText();
                        if (searchableEditTextM869getEditText2 != null) {
                            searchableEditTextM869getEditText2.requestFocus();
                        }
                        KeyboardUtils.openKeyboardImplicit(inputUI.m869getEditText());
                    }
                }, j));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
