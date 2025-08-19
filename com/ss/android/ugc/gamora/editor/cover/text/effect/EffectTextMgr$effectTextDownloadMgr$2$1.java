package com.ss.android.ugc.gamora.editor.cover.text.effect;

import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBean;
import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextFontBean;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr$effectTextDownloadMgr$2$1", f = "EffectTextMgr.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class EffectTextMgr$effectTextDownloadMgr$2$1 extends SuspendLambda implements Function2<EffectTextBean, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ EffectTextMgr this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectTextMgr$effectTextDownloadMgr$2$1(EffectTextMgr effectTextMgr, Continuation<? super EffectTextMgr$effectTextDownloadMgr$2$1> continuation) {
        super(2, continuation);
        this.this$0 = effectTextMgr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EffectTextMgr$effectTextDownloadMgr$2$1 effectTextMgr$effectTextDownloadMgr$2$1 = new EffectTextMgr$effectTextDownloadMgr$2$1(this.this$0, continuation);
        effectTextMgr$effectTextDownloadMgr$2$1.L$0 = obj;
        return effectTextMgr$effectTextDownloadMgr$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(EffectTextBean effectTextBean, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(effectTextBean, continuation)).invokeSuspend(Unit.INSTANCE);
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
            EffectTextBean effectTextBean = (EffectTextBean) this.L$0;
            List<EffectTextFontBean> list = this.this$0.LIZJ;
            this.label = 1;
            if (effectTextBean.LIZLLL(list, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
