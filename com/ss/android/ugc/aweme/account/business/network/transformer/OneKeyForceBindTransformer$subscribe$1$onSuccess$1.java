package com.ss.android.ugc.aweme.account.business.network.transformer;

import X.AbstractC794700Uzh;
import X.AbstractC794750Uzm;
import X.C0UXQ;
import X.C0V19;
import X.C0VIV;
import X.C794220Uyv;
import X.C794740Uzl;
import X.InterfaceC793810UyG;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.network.transformer.OneKeyForceBindTransformer$subscribe$1$onSuccess$1", f = "OneKeyForceBindTransformer.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class OneKeyForceBindTransformer$subscribe$1$onSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $from;
    public final /* synthetic */ C0VIV $originAdapter;
    public final /* synthetic */ String $providerAppId;
    public final /* synthetic */ String $token;
    public int label;
    public final /* synthetic */ OneKeyForceBindTransformer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneKeyForceBindTransformer$subscribe$1$onSuccess$1(String str, String str2, OneKeyForceBindTransformer oneKeyForceBindTransformer, String str3, C0VIV c0viv, Continuation<? super OneKeyForceBindTransformer$subscribe$1$onSuccess$1> continuation) {
        super(2, continuation);
        this.$token = str;
        this.$from = str2;
        this.this$0 = oneKeyForceBindTransformer;
        this.$providerAppId = str3;
        this.$originAdapter = c0viv;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OneKeyForceBindTransformer$subscribe$1$onSuccess$1(this.$token, this.$from, this.this$0, this.$providerAppId, this.$originAdapter, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C0V19<C794220Uyv> c0v19;
        C0VIV c0viv;
        AbstractC794750Uzm abstractC794750Uzm;
        AbstractC794750Uzm abstractC794750Uzm2;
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
            IESAccountSaasKit iESAccountSaasKit = IESAccountSaasKit.LIZ;
            InterfaceC793810UyG interfaceC793810UyG = (InterfaceC793810UyG) IESAccountSaasKit.LIZ(InterfaceC793810UyG.class);
            if (interfaceC793810UyG != null) {
                C0UXQ c0uxq = new C0UXQ(this.$token, this.$from, this.this$0.LIZIZ, this.$providerAppId, 0, true, null, 48);
                this.label = 1;
                obj = interfaceC793810UyG.LJIIJJI(c0uxq, null, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                c0v19 = null;
                c0viv = this.$originAdapter;
                if ((c0viv instanceof AbstractC794750Uzm) && (abstractC794750Uzm = (AbstractC794750Uzm) c0viv) != null) {
                    ((C794740Uzl) abstractC794750Uzm).LIZJ(AbstractC794700Uzh.LJFF(c0v19));
                }
                return Unit.INSTANCE;
            }
        }
        c0v19 = (C0V19) obj;
        if (c0v19 != null && c0v19.success) {
            C0VIV c0viv2 = this.$originAdapter;
            if ((c0viv2 instanceof AbstractC794750Uzm) && (abstractC794750Uzm2 = (AbstractC794750Uzm) c0viv2) != null) {
                ((C794740Uzl) abstractC794750Uzm2).LIZLLL(c0v19);
            }
        } else {
            c0viv = this.$originAdapter;
            if (c0viv instanceof AbstractC794750Uzm) {
                ((C794740Uzl) abstractC794750Uzm).LIZJ(AbstractC794700Uzh.LJFF(c0v19));
            }
        }
        return Unit.INSTANCE;
    }
}
