package com.ss.android.ugc.aweme.profile.panda.network;

import X.C415210G9s;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.experiment.ProfileRecordHeaderSettings;
import java.util.Map;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi$6$1", f = "PandaNetApi.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PandaNetApi$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BaseResponse>, Object> {
    public final /* synthetic */ IPandaNetUrl $api;
    public final /* synthetic */ C415210G9s $param;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PandaNetApi$6$1(IPandaNetUrl iPandaNetUrl, C415210G9s c415210G9s, Continuation<? super PandaNetApi$6$1> continuation) {
        super(2, continuation);
        this.$api = iPandaNetUrl;
        this.$param = c415210G9s;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PandaNetApi$6$1(this.$api, this.$param, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BaseResponse> continuation) {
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
            IPandaNetUrl iPandaNetUrl = this.$api;
            C415210G9s c415210G9s = this.$param;
            String str = c415210G9s.LIZIZ;
            Map<String, Object> map = c415210G9s.LIZJ;
            Lazy lazy = ProfileRecordHeaderSettings.LIZ;
            String str2 = (String) ProfileRecordHeaderSettings.LIZ.getValue();
            this.label = 1;
            obj = iPandaNetUrl.recordEnterProfile(str, map, str2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
