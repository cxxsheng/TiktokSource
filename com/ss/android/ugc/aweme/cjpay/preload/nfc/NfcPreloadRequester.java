package com.ss.android.ugc.aweme.cjpay.preload.nfc;

import X.InterfaceC546690LPk;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetCallBack;
import com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetResponse;
import com.bytedance.ttcjpaysdk.code.common.nfc.NfcPreloadError;
import com.bytedance.ttcjpaysdk.code.common.nfc.NfcPreloadState;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class NfcPreloadRequester {
    public final InterfaceC546690LPk LIZ;
    public final CoroutineScope LIZIZ;
    public final Lazy LIZJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0LRD] */
    public final Object LIZIZ(Continuation<? super NfcPreloadState> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        BuildersKt__Builders_commonKt.launch$default(this.LIZIZ, null, null, new NfcPreloadRequester$request$2$1(this, new TTNetCallBack() { // from class: X.0LRD
            @Override // com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetCallBack
            public final void onFailure(Throwable th) {
                String message;
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                NfcPreloadError.NetError netError = new NfcPreloadError.NetError(message, 1);
                CancellableContinuation<NfcPreloadState> cancellableContinuation = cancellableContinuationImpl;
                NfcPreloadState.PreLoadFail preLoadFail = new NfcPreloadState.PreLoadFail(netError);
                Result.m1866constructorimpl(preLoadFail);
                cancellableContinuation.resumeWith(preLoadFail);
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetCallBack
            public final void onResponse(TTNetResponse tTNetResponse) {
                String body;
                JSONObject jSONObjectSafeCreate = null;
                if (tTNetResponse != null && (body = tTNetResponse.getBody()) != null && body.length() > 0) {
                    jSONObjectSafeCreate = KtSafeMethodExtensionKt.safeCreate(body);
                }
                CancellableContinuation<NfcPreloadState> cancellableContinuation = cancellableContinuationImpl;
                NfcPreloadState.PreLoadFinish preLoadFinish = new NfcPreloadState.PreLoadFinish(jSONObjectSafeCreate);
                Result.m1866constructorimpl(preLoadFinish);
                cancellableContinuation.resumeWith(preLoadFinish);
            }
        }, null), 3, null);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super X.C0LRF> r14) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.cjpay.preload.nfc.NfcPreloadRequester.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public NfcPreloadRequester(InterfaceC546690LPk preloadReq, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(preloadReq, "preloadReq");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LIZ = preloadReq;
        this.LIZIZ = scope;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(270));
    }
}
