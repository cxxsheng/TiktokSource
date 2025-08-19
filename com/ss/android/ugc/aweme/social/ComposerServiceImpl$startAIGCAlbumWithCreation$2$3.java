package com.ss.android.ugc.aweme.social;

import android.content.Context;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.ugc.aweme.creation.BizData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.ComposerServiceImpl$startAIGCAlbumWithCreation$2$3", f = "ComposerServiceImpl.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 2, 3, 3}, l = {1533, 1576, 1580, 1584}, m = "invokeSuspend", n = {"$this$launch", "dialogJob", "$this$launch", "dialogJob", "loraMultiPortraitAsync", "$this$launch", "dialogJob", "it", "multiPortraitModel", "$this$launch", "dialogJob"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$6", "L$7", "L$0", "L$1"})
/* loaded from: classes2.dex */
public final class ComposerServiceImpl$startAIGCAlbumWithCreation$2$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ BizData $bizData;
    public final /* synthetic */ Object $context;
    public final /* synthetic */ Creation $creation;
    public final /* synthetic */ String $effectId;
    public final /* synthetic */ Context $realContext;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public int label;
    public final /* synthetic */ ComposerServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerServiceImpl$startAIGCAlbumWithCreation$2$3(ComposerServiceImpl composerServiceImpl, Context context, Creation creation, String str, Object obj, BizData bizData, Continuation<? super ComposerServiceImpl$startAIGCAlbumWithCreation$2$3> continuation) {
        super(2, continuation);
        this.this$0 = composerServiceImpl;
        this.$realContext = context;
        this.$creation = creation;
        this.$effectId = str;
        this.$context = obj;
        this.$bizData = bizData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ComposerServiceImpl$startAIGCAlbumWithCreation$2$3 composerServiceImpl$startAIGCAlbumWithCreation$2$3 = new ComposerServiceImpl$startAIGCAlbumWithCreation$2$3(this.this$0, this.$realContext, this.$creation, this.$effectId, this.$context, this.$bizData, continuation);
        composerServiceImpl$startAIGCAlbumWithCreation$2$3.L$0 = obj;
        return composerServiceImpl$startAIGCAlbumWithCreation$2$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0165 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0166  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.ComposerServiceImpl$startAIGCAlbumWithCreation$2$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
