package com.ss.android.ugc.appdownload.impl.method;

import X.AbstractC19763512Ec;
import X.InterfaceC19763412Eb;
import X.InterfaceC19763612Ed;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes35.dex */
public final class AbilityDownloadAppMethod extends AbstractC19763512Ec implements StatefulMethod {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(46));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 446));

    public final Context getContext() {
        return (Context) this.d.getValue();
    }

    @DebugMetadata(c = "com.ss.android.ugc.appdownload.impl.method.AbilityDownloadAppMethod$handle$1", f = "AbilityDownloadAppMethod.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.appdownload.impl.method.AbilityDownloadAppMethod$handle$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CompletionBlock<InterfaceC19763612Ed> $callback;
        public final /* synthetic */ InterfaceC19763412Eb $params;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InterfaceC19763412Eb interfaceC19763412Eb, CompletionBlock<InterfaceC19763612Ed> completionBlock, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$params = interfaceC19763412Eb;
            this.$callback = completionBlock;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbilityDownloadAppMethod.this.new AnonymousClass1(this.$params, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:136:0x0397  */
        /* JADX WARN: Removed duplicated region for block: B:140:0x03a9  */
        /* JADX WARN: Removed duplicated region for block: B:142:0x03c8  */
        /* JADX WARN: Removed duplicated region for block: B:195:0x051c A[Catch: JSONException -> 0x0525, TRY_LEAVE, TryCatch #2 {JSONException -> 0x0525, blocks: (B:187:0x0504, B:192:0x0512, B:193:0x0514, B:195:0x051c), top: B:275:0x0504 }] */
        /* JADX WARN: Removed duplicated region for block: B:202:0x054a  */
        /* JADX WARN: Removed duplicated region for block: B:205:0x0559  */
        /* JADX WARN: Removed duplicated region for block: B:208:0x05ae  */
        /* JADX WARN: Removed duplicated region for block: B:293:0x04fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0182 A[PHI: r1
          0x0182: PHI (r1v26 java.lang.String) = (r1v17 java.lang.String), (r1v28 java.lang.String) binds: [B:71:0x0180, B:65:0x0164] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r28) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 1979
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.appdownload.impl.method.AbilityDownloadAppMethod.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        InterfaceC19763412Eb params = (InterfaceC19763412Eb) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(params, callback, null), 3, null);
    }
}
