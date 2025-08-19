package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.bridge;

import X.C0K7A;
import X.C0K7C;
import X.C0K7D;
import X.C0KLG;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceImpl;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes5.dex */
public final class ImFetchPetAIAggrInfoMethodIDL extends C0K7C {

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.bridge.ImFetchPetAIAggrInfoMethodIDL$handle$1", f = "ImFetchPetAIAggrInfoMethodIDL.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.bridge.ImFetchPetAIAggrInfoMethodIDL$handle$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CompletionBlock<C0K7A> $callback;
        public final /* synthetic */ C0K7D $params;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C0K7D c0k7d, CompletionBlock<C0K7A> completionBlock, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$params = c0k7d;
            this.$callback = completionBlock;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ImFetchPetAIAggrInfoMethodIDL.this.new AnonymousClass1(this.$params, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    ImFetchPetAIAggrInfoMethodIDL imFetchPetAIAggrInfoMethodIDL = ImFetchPetAIAggrInfoMethodIDL.this;
                    C0K7D c0k7d = this.$params;
                    CompletionBlock<C0K7A> completionBlock = this.$callback;
                    this.label = 1;
                    if (imFetchPetAIAggrInfoMethodIDL.LIZ(c0k7d, completionBlock, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.petai.mem.br.ImFetchPetAIAggrInfoMethodIDL$handle$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                IMLog2.LIZLLL(IMModuleTag.PETAI, "fetchPetAIAggrInfo error", e);
                CompletionBlock.DefaultImpls.onFailure$default(this.$callback, 0, "fetchPetAIAggrInfo error", null, 4, null);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        PetAIServiceLogic petAIServiceLogic;
        C0K7D params = (C0K7D) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMModuleTag iMModuleTag = IMModuleTag.PETAI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im.fetchPetAIAggrInfo called, scene=");
        sb.append(params.getScene());
        sb.append(", conversationId=");
        sb.append(params.getConversationID());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (Intrinsics.areEqual(params.getScene(), "im_enter_conversation_page")) {
            PetAIServiceImpl petAIServiceImpl = PetAIServiceImpl.LIZ;
            String conversationId = params.getConversationID();
            petAIServiceImpl.getClass();
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            if (petAIServiceImpl.LIZJ()) {
                MemoryManagerImpl memoryManagerImplLJII = PetAIServiceImpl.LJII();
                memoryManagerImplLJII.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onEnterChatJsbCall,conversationId=");
                sb2.append(conversationId);
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb2), null);
                C0KLG c0klg = memoryManagerImplLJII.LJIIIIZZ;
                if (c0klg != null && Intrinsics.areEqual(c0klg.LIZ, conversationId)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("cancelEnterChatAggrCheck,cancel enterChatAggrJob,conversationId=");
                    sb3.append(conversationId);
                    sb3.append("，from=");
                    sb3.append("onEnterChatJsbCall");
                    IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb3), null);
                    Job job = c0klg.LIZIZ;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                }
                Activity topActivity = PlatformAbility.LIZIZ.getApplication().getTopActivity();
                if (topActivity != null && (petAIServiceLogic = (PetAIServiceLogic) RipsDslKt.getRipsService(topActivity, PetAIServiceLogic.class, RipsScene.ChatRoom)) != null && !petAIServiceLogic.f10471t) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("markEnterChat, conversationId=");
                    sb4.append(petAIServiceLogic.e.getConversationId());
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb4), null);
                    petAIServiceLogic.f10471t = true;
                }
            }
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(params, callback, null), 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ea  */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object, java.util.HashMap, java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C0K7D r15, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock<X.C0K7A> r16, kotlin.coroutines.Continuation<? super kotlin.Unit> r17) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.bridge.ImFetchPetAIAggrInfoMethodIDL.LIZ(X.0K7D, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
