package com.ss.android.ugc.aweme.openplatform.webjsb.xbridge;

import X.AbstractC528090Kge;
import X.InterfaceC522780KVl;
import X.InterfaceC528100Kgf;
import X.InterfaceC538600Kxb;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS999S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public final class JoinGroupMethod extends AbstractC528090Kge {

    @DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.webjsb.xbridge.JoinGroupMethod$handle$1", f = "JoinGroupMethod.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.openplatform.webjsb.xbridge.JoinGroupMethod$handle$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CompletionBlock<InterfaceC522780KVl> $callback;
        public final /* synthetic */ InterfaceC528100Kgf $params;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InterfaceC528100Kgf interfaceC528100Kgf, CompletionBlock<InterfaceC522780KVl> completionBlock, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$params = interfaceC528100Kgf;
            this.$callback = completionBlock;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return JoinGroupMethod.this.new AnonymousClass1(this.$params, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
                JoinGroupMethod joinGroupMethod = JoinGroupMethod.this;
                String clientKey = this.$params.getClientKey();
                String openID = this.$params.getOpenID();
                this.label = 1;
                obj = joinGroupMethod.LIZJ(clientKey, openID, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (!((Boolean) obj).booleanValue()) {
                this.$callback.onFailure(21001, "The inviter is not the current login user", (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC522780KVl.class));
                return Unit.INSTANCE;
            }
            OpenPlatformServiceImpl.LJJIII().joinGroup(false, this.$params.getClientKey(), this.$params.getOpenID(), this.$params.getGroupID(), true, new ALambdaS999S0100000_12(this.$callback, (CompletionBlock<InterfaceC538600Kxb>) 12));
            return Unit.INSTANCE;
        }
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        InterfaceC528100Kgf params = (InterfaceC528100Kgf) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(params, callback, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.openplatform.webjsb.xbridge.JoinGroupMethod$checkAccountMatchCurUser$1
            if (r0 == 0) goto L63
            r4 = r8
            com.ss.android.ugc.aweme.openplatform.webjsb.xbridge.JoinGroupMethod$checkAccountMatchCurUser$1 r4 = (com.ss.android.ugc.aweme.openplatform.webjsb.xbridge.JoinGroupMethod$checkAccountMatchCurUser$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L63
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L4b
            if (r0 != r2) goto L6f
            java.lang.Object r7 = r4.L$0
            kotlin.ResultKt.throwOnFailure(r1)
        L24:
            java.util.HashMap r1 = (java.util.HashMap) r1
            if (r1 == 0) goto L69
            java.lang.Object r2 = r1.get(r7)
            X.0Kgh r2 = (X.C528120Kgh) r2
            if (r2 == 0) goto L69
            int r0 = r2.LIZ
            if (r0 != 0) goto L69
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            java.lang.String r1 = r0.getUid()
            java.lang.String r0 = r2.LIZIZ
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L4b:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.Lazy<com.ss.android.ugc.aweme.openplatform.manager.OpenIdToUidManager> r0 = com.ss.android.ugc.aweme.openplatform.manager.OpenIdToUidManager.LIZ
            com.ss.android.ugc.aweme.openplatform.manager.OpenIdToUidManager r1 = X.C528110Kgg.LIZ()
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r7)
            r4.L$0 = r7
            r4.label = r2
            java.lang.Object r1 = r1.LIZIZ(r6, r0, r4)
            if (r1 != r3) goto L24
            return r3
        L63:
            com.ss.android.ugc.aweme.openplatform.webjsb.xbridge.JoinGroupMethod$checkAccountMatchCurUser$1 r4 = new com.ss.android.ugc.aweme.openplatform.webjsb.xbridge.JoinGroupMethod$checkAccountMatchCurUser$1
            r4.<init>(r5, r8)
            goto L12
        L69:
            r0 = 0
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L6f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.webjsb.xbridge.JoinGroupMethod.LIZJ(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
