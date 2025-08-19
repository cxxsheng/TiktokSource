package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.bridge;

import X.AbstractC526420Kdx;
import X.C529660KjB;
import X.InterfaceC526410Kdw;
import X.InterfaceC526430Kdy;
import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public final class ImQueryMemoryDataMethod extends AbstractC526420Kdx {

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.bridge.ImQueryMemoryDataMethod$handle$1", f = "ImQueryMemoryDataMethod.kt", i = {}, l = {40, GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL, 64}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.bridge.ImQueryMemoryDataMethod$handle$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CompletionBlock<InterfaceC526410Kdw> $callback;
        public final /* synthetic */ long $conShortId;
        public final /* synthetic */ InterfaceC526430Kdy $params;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, InterfaceC526430Kdy interfaceC526430Kdy, CompletionBlock<InterfaceC526410Kdw> completionBlock, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$conShortId = j;
            this.$params = interfaceC526430Kdy;
            this.$callback = completionBlock;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$conShortId, this.$params, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:44:0x010c  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instructions count: 335
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.bridge.ImQueryMemoryDataMethod.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public /* bridge */ /* synthetic */ void handle(IBDXBridgeContext iBDXBridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock completionBlock) {
        handle(iBDXBridgeContext, (InterfaceC526430Kdy) xBaseParamModel, (CompletionBlock<InterfaceC526410Kdw>) completionBlock);
    }

    public void handle(IBDXBridgeContext bridgeContext, InterfaceC526430Kdy params, CompletionBlock<InterfaceC526410Kdw> callback) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(params.getConShortId());
        if (longOrNull != null) {
            long jLongValue = longOrNull.longValue();
            if (!C529660KjB.LIZ.LIZ()) {
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "isEnableInCurApp is false", null, 4, null);
                return;
            } else {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(jLongValue, params, callback, null), 2, null);
                return;
            }
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "conShortId is invalid", null, 4, null);
    }
}
