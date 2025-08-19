package com.ss.android.ugc.aweme.tools.mvtemplate.cutsame;

import X.C1099170ebI;
import X.C1099210ebM;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameServerProcessHelper$toPicture$2", f = "CutSameServerProcessHelper.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class CutSameServerProcessHelper$toPicture$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1099170ebI>, Object> {
    public final /* synthetic */ C1099210ebM $gamePlayEntity;
    public final /* synthetic */ String $savePath;
    public final /* synthetic */ String $sourcePath;
    public final /* synthetic */ String $templateID;
    public int label;
    public final /* synthetic */ CutSameServerProcessHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CutSameServerProcessHelper$toPicture$2(CutSameServerProcessHelper cutSameServerProcessHelper, String str, String str2, String str3, C1099210ebM c1099210ebM, Continuation<? super CutSameServerProcessHelper$toPicture$2> continuation) {
        super(2, continuation);
        this.this$0 = cutSameServerProcessHelper;
        this.$templateID = str;
        this.$savePath = str2;
        this.$sourcePath = str3;
        this.$gamePlayEntity = c1099210ebM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CutSameServerProcessHelper$toPicture$2(this.this$0, this.$templateID, this.$savePath, this.$sourcePath, this.$gamePlayEntity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1099170ebI> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x021b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameServerProcessHelper$toPicture$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
