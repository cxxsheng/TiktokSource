package com.ss.android.ugc.aweme.emoji.emoticonpanel.panel;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.pop.BigEmojiPopHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelImpl$observePageEvent$3", f = "EmoticonPanelImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class EmoticonPanelImpl$observePageEvent$3 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ EmoticonPanelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmoticonPanelImpl$observePageEvent$3(EmoticonPanelImpl emoticonPanelImpl, Continuation<? super EmoticonPanelImpl$observePageEvent$3> continuation) {
        super(2, continuation);
        this.this$0 = emoticonPanelImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EmoticonPanelImpl$observePageEvent$3 emoticonPanelImpl$observePageEvent$3 = new EmoticonPanelImpl$observePageEvent$3(this.this$0, continuation);
        emoticonPanelImpl$observePageEvent$3.Z$0 = ((Boolean) obj).booleanValue();
        return emoticonPanelImpl$observePageEvent$3;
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
        BigEmojiPopHelper bigEmojiPopHelper;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.Z$0 && (bigEmojiPopHelper = (BigEmojiPopHelper) this.this$0.LJIIL.getValue()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(bigEmojiPopHelper.LJIIJJI());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
