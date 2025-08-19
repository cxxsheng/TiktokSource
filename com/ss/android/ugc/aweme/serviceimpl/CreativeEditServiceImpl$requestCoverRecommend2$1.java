package com.ss.android.ugc.aweme.serviceimpl;

import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.serviceimpl.CreativeEditServiceImpl$requestCoverRecommend2$1", f = "CreativeEditServiceImpl.kt", i = {}, l = {501, 512}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class CreativeEditServiceImpl$requestCoverRecommend2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<Boolean, RecommendCoverBean, Unit> $callback;
    public final /* synthetic */ String $createId;
    public final /* synthetic */ Function0<Unit> $destroyVE;
    public final /* synthetic */ int $duration;
    public final /* synthetic */ INLEMediaSession $session;
    public final /* synthetic */ int $videoHeight;
    public final /* synthetic */ int $videoWidth;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ CreativeEditServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CreativeEditServiceImpl$requestCoverRecommend2$1(CreativeEditServiceImpl creativeEditServiceImpl, INLEMediaSession iNLEMediaSession, int i, int i2, int i3, String str, Function0<Unit> function0, Function2<? super Boolean, ? super RecommendCoverBean, Unit> function2, Continuation<? super CreativeEditServiceImpl$requestCoverRecommend2$1> continuation) {
        super(2, continuation);
        this.this$0 = creativeEditServiceImpl;
        this.$session = iNLEMediaSession;
        this.$duration = i;
        this.$videoWidth = i2;
        this.$videoHeight = i3;
        this.$createId = str;
        this.$destroyVE = function0;
        this.$callback = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CreativeEditServiceImpl$requestCoverRecommend2$1 creativeEditServiceImpl$requestCoverRecommend2$1 = new CreativeEditServiceImpl$requestCoverRecommend2$1(this.this$0, this.$session, this.$duration, this.$videoWidth, this.$videoHeight, this.$createId, this.$destroyVE, this.$callback, continuation);
        creativeEditServiceImpl$requestCoverRecommend2$1.L$0 = obj;
        return creativeEditServiceImpl$requestCoverRecommend2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0167  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r95) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.serviceimpl.CreativeEditServiceImpl$requestCoverRecommend2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
