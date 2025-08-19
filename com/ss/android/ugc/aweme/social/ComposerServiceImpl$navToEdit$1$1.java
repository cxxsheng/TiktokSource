package com.ss.android.ugc.aweme.social;

import X.C761920Tnv;
import android.content.Intent;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.ComposerServiceImpl$navToEdit$1$1", f = "ComposerServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ComposerServiceImpl$navToEdit$1$1 extends SuspendLambda implements Function2<C761920Tnv, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InfiniComposerConfigParser $configParser;
    public final /* synthetic */ InfiniComposer $infiniComposer;
    public final /* synthetic */ Intent $intent;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerServiceImpl$navToEdit$1$1(InfiniComposerConfigParser infiniComposerConfigParser, InfiniComposer infiniComposer, Intent intent, Continuation<? super ComposerServiceImpl$navToEdit$1$1> continuation) {
        super(2, continuation);
        this.$configParser = infiniComposerConfigParser;
        this.$infiniComposer = infiniComposer;
        this.$intent = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ComposerServiceImpl$navToEdit$1$1 composerServiceImpl$navToEdit$1$1 = new ComposerServiceImpl$navToEdit$1$1(this.$configParser, this.$infiniComposer, this.$intent, continuation);
        composerServiceImpl$navToEdit$1$1.L$0 = obj;
        return composerServiceImpl$navToEdit$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C761920Tnv c761920Tnv, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c761920Tnv, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C761920Tnv c761920Tnv = (C761920Tnv) this.L$0;
            InfiniComposerConfigParser infiniComposerConfigParser = this.$configParser;
            InfiniComposer infiniComposer = this.$infiniComposer;
            Intent intent = this.$intent;
            infiniComposerConfigParser.getClass();
            CreationData creationDataLIZJ = InfiniComposerConfigParser.LIZJ(intent, infiniComposer);
            c761920Tnv.LIZ(InfiniComposer.class, this.$infiniComposer);
            c761920Tnv.LIZ(CreationData.class, creationDataLIZJ);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
