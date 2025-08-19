package com.ss.android.ugc.aweme.account.business.network.transformer.login;

import X.AbstractC794300Uz3;
import X.C01H9;
import X.C793460Uxh;
import X.C793620Uxx;
import X.C795340V1t;
import X.C795760V3j;
import X.InterfaceC793810UyG;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.experiment.RestRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountFragment;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.MaybeEmitter;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class RegisterSubAccountTransformer extends AbstractC794300Uz3<C795340V1t> {
    public final BaseAccountFlowFragment LIZJ;
    public final Scene LIZLLL;
    public final String LJ;

    @Override // X.AbstractC794300Uz3
    public final Map<String, String> LJFF(JSONObject jSONObject) {
        return MapsKt__MapsKt.emptyMap();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.network.transformer.login.RegisterSubAccountTransformer$subscribe$1", f = "RegisterSubAccountTransformer.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.network.transformer.login.RegisterSubAccountTransformer$subscribe$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C793620Uxx $originCallback;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C793620Uxx c793620Uxx, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$originCallback = c793620Uxx;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RegisterSubAccountTransformer.this.new AnonymousClass1(this.$originCallback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [X.0UQz] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CommonRequestResponse commonRequestResponse;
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
                commonRequestResponse = null;
                if (interfaceC793810UyG != 0) {
                    String str = RegisterSubAccountTransformer.this.LJ;
                    if (str == null) {
                        str = "";
                    }
                    ?? r1 = new C01H9(str) { // from class: X.0UQz
                        public final String LIZ;

                        public final int hashCode() {
                            return Objects.hash(this.LIZ);
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("AssistMobileRegisterParams:%s", this.LIZ);
                        }

                        @Override // X.C01H9
                        public final Map<String, String> toMap() {
                            return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("verify_ticket", this.LIZ));
                        }

                        {
                            Intrinsics.checkNotNullParameter(str, "verifyTicket");
                            this.LIZ = str;
                        }

                        public final boolean equals(Object obj2) {
                            if (this == obj2) {
                                return true;
                            }
                            if (!(obj2 instanceof C776420UQz)) {
                                return false;
                            }
                            return CheckNpe.checkEqual(new Object[]{((C776420UQz) obj2).LIZ}, new Object[]{this.LIZ});
                        }
                    };
                    this.label = 1;
                    obj = interfaceC793810UyG.LJJIFFI(r1, null, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                this.$originCallback.onResponse(commonRequestResponse);
                return Unit.INSTANCE;
            }
            commonRequestResponse = (CommonRequestResponse) obj;
            this.$originCallback.onResponse(commonRequestResponse);
            return Unit.INSTANCE;
        }
    }

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(MaybeEmitter<C795340V1t> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        String str = this.LJ;
        if (str == null) {
            str = "";
        }
        Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("verify_ticket", str));
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        C795760V3j c795760V3j = C793460Uxh.LIZ().LJFF;
        if (c795760V3j.LIZLLL) {
            c795760V3j.LIZIZ = System.currentTimeMillis();
        }
        C793620Uxx c793620Uxx = new C793620Uxx(c795760V3j, this, emitter);
        if (!RestRelatedRequestUseSaaSOpt.LIZIZ()) {
            BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/mobile/assist_mobile/register/", mapMapOf, c793620Uxx);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.LIZJ), null, null, new AnonymousClass1(c793620Uxx, null), 3, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegisterSubAccountTransformer(CreateSubAccountFragment fragment, Scene scene, String str) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZJ = fragment;
        this.LIZLLL = scene;
        this.LJ = str;
    }
}
