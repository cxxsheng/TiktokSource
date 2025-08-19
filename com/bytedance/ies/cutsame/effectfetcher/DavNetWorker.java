package com.bytedance.ies.cutsame.effectfetcher;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.davinciresource.jni.HTTP_TYPE;
import com.ss.ugc.android.davinciresource.jni.HttpClientCallbackAction;
import com.ss.ugc.android.davinciresource.jni.HttpClientCallbackDelegate;
import com.ss.ugc.android.davinciresource.jni.IDAVHTTPClientDelegateWrapper;
import com.ss.ugc.android.davinciresource.jni.MapStringString;
import com.ss.ugc.android.davinciresource.jni.MsgExtParam;
import com.ss.ugc.android.davinciresource.jni.SWIGTYPE_p_void;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes47.dex */
public final class DavNetWorker extends IDAVHTTPClientDelegateWrapper {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(30));

    @Override // com.ss.ugc.android.davinciresource.jni.IDAVHTTPClientDelegateWrapper
    public final long getContentLength(long j) {
        Long l = (Long) ((ConcurrentHashMap) this.LIZ.getValue()).get(Long.valueOf(j));
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }

    @DebugMetadata(c = "com.bytedance.ies.cutsame.effectfetcher.DavNetWorker$requestNet$1", f = "DavNetWorker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.cutsame.effectfetcher.DavNetWorker$requestNet$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ byte[] $body;
        public final /* synthetic */ HttpClientCallbackDelegate $callback;
        public final /* synthetic */ String $contentType;
        public final /* synthetic */ MapStringString $headerMap;
        public final /* synthetic */ HTTP_TYPE $httpType;
        public final /* synthetic */ SWIGTYPE_p_void $pHttpClient;
        public final /* synthetic */ MapStringString $queryMap;
        public final /* synthetic */ long $requestId;
        public final /* synthetic */ String $url;
        public int label;
        public final /* synthetic */ DavNetWorker this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, DavNetWorker davNetWorker, HTTP_TYPE http_type, long j, MapStringString mapStringString, MapStringString mapStringString2, String str2, byte[] bArr, SWIGTYPE_p_void sWIGTYPE_p_void, HttpClientCallbackDelegate httpClientCallbackDelegate, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$url = str;
            this.this$0 = davNetWorker;
            this.$httpType = http_type;
            this.$requestId = j;
            this.$headerMap = mapStringString;
            this.$queryMap = mapStringString2;
            this.$contentType = str2;
            this.$body = bArr;
            this.$pHttpClient = sWIGTYPE_p_void;
            this.$callback = httpClientCallbackDelegate;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$url, this.this$0, this.$httpType, this.$requestId, this.$headerMap, this.$queryMap, this.$contentType, this.$body, this.$pHttpClient, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    this.this$0.LIZ(this.$url, this.$httpType, this.$requestId, this.$headerMap, this.$queryMap, this.$contentType, this.$body, this.$pHttpClient, this.$callback);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.cut1.effectfetcher.DavNetWorker$requestNet$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                    MsgExtParam msgExtParam = new MsgExtParam();
                    HTTP_TYPE http_type = this.$httpType;
                    if (http_type == null) {
                        http_type = HTTP_TYPE.HTTP_GET;
                    }
                    msgExtParam.setEHttpType(http_type);
                    msgExtParam.setUiReqId(this.$requestId);
                    msgExtParam.setErrorCode(-1);
                    byte[] bytes = "Network Failed".getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                    this.$callback.onCallback(this.$pHttpClient, HttpClientCallbackAction.FAIL, bytes, bytes.length, msgExtParam);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.ss.ugc.android.davinciresource.jni.IDAVHTTPClientDelegateWrapper
    public final boolean requestNet(String str, HTTP_TYPE http_type, long j, MapStringString mapStringString, MapStringString mapStringString2, String str2, byte[] bArr, SWIGTYPE_p_void sWIGTYPE_p_void, HttpClientCallbackDelegate httpClientCallbackDelegate) {
        if (str != null && sWIGTYPE_p_void != null && httpClientCallbackDelegate != null) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(str, this, http_type, j, mapStringString, mapStringString2, str2, bArr, sWIGTYPE_p_void, httpClientCallbackDelegate, null), 2, null);
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r17, com.ss.ugc.android.davinciresource.jni.HTTP_TYPE r18, long r19, com.ss.ugc.android.davinciresource.jni.MapStringString r21, com.ss.ugc.android.davinciresource.jni.MapStringString r22, java.lang.String r23, byte[] r24, com.ss.ugc.android.davinciresource.jni.SWIGTYPE_p_void r25, com.ss.ugc.android.davinciresource.jni.HttpClientCallbackDelegate r26) throws android.accounts.NetworkErrorException {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.cutsame.effectfetcher.DavNetWorker.LIZ(java.lang.String, com.ss.ugc.android.davinciresource.jni.HTTP_TYPE, long, com.ss.ugc.android.davinciresource.jni.MapStringString, com.ss.ugc.android.davinciresource.jni.MapStringString, java.lang.String, byte[], com.ss.ugc.android.davinciresource.jni.SWIGTYPE_p_void, com.ss.ugc.android.davinciresource.jni.HttpClientCallbackDelegate):void");
    }
}
