package com.ss.android.ugc.aweme.aigc;

import X.C0GFD;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl$transferSyncToAsync$1", f = "AigcAbilityServiceImpl.kt", i = {}, l = {602}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AigcAbilityServiceImpl$transferSyncToAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Integer $aiType;
    public final /* synthetic */ AigcProcessRequest $aigcProcessRequest;
    public final /* synthetic */ C0GFD $commonConfig;
    public final /* synthetic */ Integer $createObjectType;
    public final /* synthetic */ Effect $effect;
    public final /* synthetic */ String $taskId;
    public final /* synthetic */ boolean $ugcFusion;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public boolean Z$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcAbilityServiceImpl$transferSyncToAsync$1(C0GFD c0gfd, AigcProcessRequest aigcProcessRequest, String str, boolean z, Effect effect, Integer num, Integer num2, Continuation<? super AigcAbilityServiceImpl$transferSyncToAsync$1> continuation) {
        super(2, continuation);
        this.$commonConfig = c0gfd;
        this.$aigcProcessRequest = aigcProcessRequest;
        this.$taskId = str;
        this.$ugcFusion = z;
        this.$effect = effect;
        this.$aiType = num;
        this.$createObjectType = num2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AigcAbilityServiceImpl$transferSyncToAsync$1(this.$commonConfig, this.$aigcProcessRequest, this.$taskId, this.$ugcFusion, this.$effect, this.$aiType, this.$createObjectType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0121  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl$transferSyncToAsync$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
