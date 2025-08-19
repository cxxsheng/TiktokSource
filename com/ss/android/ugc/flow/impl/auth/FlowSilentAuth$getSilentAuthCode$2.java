package com.ss.android.ugc.flow.impl.auth;

import X.C165400dV;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.flow.impl.auth.FlowSilentAuth;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

@DebugMetadata(c = "com.ss.android.ugc.flow.impl.auth.FlowSilentAuth$getSilentAuthCode$2", f = "FlowSilentAuth.kt", i = {}, l = {28}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class FlowSilentAuth$getSilentAuthCode$2 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
    public final /* synthetic */ String $clientKey;
    public final /* synthetic */ long $timeout;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowSilentAuth$getSilentAuthCode$2(long j, String str, Continuation<? super FlowSilentAuth$getSilentAuthCode$2> continuation) {
        super(1, continuation);
        this.$timeout = j;
        this.$clientKey = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new FlowSilentAuth$getSilentAuthCode$2(this.$timeout, this.$clientKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
            long j = this.$timeout;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$clientKey, null);
            this.label = 1;
            obj = TimeoutKt.withTimeoutOrNull(j, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }

    @DebugMetadata(c = "com.ss.android.ugc.flow.impl.auth.FlowSilentAuth$getSilentAuthCode$2$1", f = "FlowSilentAuth.kt", i = {}, l = {28}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.flow.impl.auth.FlowSilentAuth$getSilentAuthCode$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        public final /* synthetic */ String $clientKey;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$clientKey = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$clientKey, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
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
                FlowSilentAuth flowSilentAuth = FlowSilentAuth.LIZ;
                String str = this.$clientKey;
                this.label = 1;
                final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                BDAccountDelegate.getCommonRequestProxy().doCommonGetRequestWithUrlWithCache("https://aweme.snssdk.com/passport/open/silent_auth/", MapsKt__MapsKt.mapOf(TuplesKt.to("client_key", str), TuplesKt.to("scope", "login_id"), TuplesKt.to("response_type", "code"), TuplesKt.to("need_redirect", "0")), RangesKt___RangesKt.coerceAtLeast(C165400dV.LIZ, 0) * 1000, new AbsApiCall<CommonRequestResponse>() { // from class: X.0V2s
                    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                    public final void onResponse(BaseApiResponse baseApiResponse) {
                        Object objInvoke;
                        CancellableContinuation<String> cancellableContinuation = cancellableContinuationImpl;
                        FlowSilentAuth flowSilentAuth2 = FlowSilentAuth.LIZ;
                        try {
                            objInvoke = new ALambdaS850S0100000_19((CommonRequestResponse) baseApiResponse, 592).invoke();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.flo.im.aut.FlowSilentAuth", "safeReturn", "java/lang/Exception", ProfileManager.VERSION);
                            ALog.e("FlowSilentAuth", "safeReturn: " + e);
                            objInvoke = null;
                        }
                        Result.m1866constructorimpl(objInvoke);
                        cancellableContinuation.resumeWith(objInvoke);
                    }
                });
                obj = cancellableContinuationImpl.getResult();
                if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }
}
