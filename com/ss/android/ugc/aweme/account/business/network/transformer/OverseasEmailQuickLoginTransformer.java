package com.ss.android.ugc.aweme.account.business.network.transformer;

import X.AbstractC794300Uz3;
import X.C01H9;
import X.C793390Uxa;
import X.C793470Uxi;
import X.C793650Uy0;
import X.InterfaceC793810UyG;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.experiment.RestRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputCodeContainerFragment;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.MaybeEmitter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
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
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class OverseasEmailQuickLoginTransformer extends AbstractC794300Uz3<CommonRequestResponse> {
    public final BaseAccountFlowFragment LIZJ;
    public final C793390Uxa LIZLLL;

    @Override // X.AbstractC794300Uz3
    public final Map<String, String> LJFF(JSONObject jSONObject) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZJ;
        Intrinsics.checkNotNull(c793650Uy0);
        baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", "email_sms")));
        c793650Uy0.LJ(LIZ(jSONObject));
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        return map;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.network.transformer.OverseasEmailQuickLoginTransformer$subscribe$1", f = "OverseasEmailQuickLoginTransformer.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.network.transformer.OverseasEmailQuickLoginTransformer$subscribe$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C793470Uxi $originCall;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C793470Uxi c793470Uxi, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$originCall = c793470Uxi;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OverseasEmailQuickLoginTransformer.this.new AnonymousClass1(this.$originCall, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [X.0UXM] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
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
                    C793390Uxa c793390Uxa = OverseasEmailQuickLoginTransformer.this.LIZLLL;
                    ?? r2 = new C01H9(c793390Uxa.LIZ, c793390Uxa.LIZIZ) { // from class: X.0UXM
                        public final String LIZ;
                        public final String LIZIZ;
                        public final boolean LIZJ;

                        public final Object[] LIZ() {
                            return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
                        }

                        public final boolean equals(Object obj2) {
                            if (this == obj2) {
                                return true;
                            }
                            if (obj2 instanceof C0UXM) {
                                return CheckNpe.checkEqual(((C0UXM) obj2).LIZ(), LIZ());
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return Objects.hash(LIZ());
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("EmailCodeLoginParams:%s,%s,%s", LIZ());
                        }

                        @Override // X.C01H9
                        public final Map<String, String> toMap() {
                            String str;
                            Pair[] pairArr = new Pair[4];
                            pairArr[0] = TuplesKt.to("email", StringUtils.encryptWithXor(this.LIZ));
                            pairArr[1] = TuplesKt.to("code", StringUtils.encryptWithXor(this.LIZIZ));
                            if (this.LIZJ) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            pairArr[2] = TuplesKt.to("user_api_need_combine", str);
                            pairArr[3] = TuplesKt.to("mix_mode", ProfileManager.VERSION);
                            return MapsKt__MapsKt.mutableMapOf(pairArr);
                        }

                        {
                            Intrinsics.checkNotNullParameter(email, "email");
                            Intrinsics.checkNotNullParameter(code, "code");
                            this.LIZ = email;
                            this.LIZIZ = code;
                            this.LIZJ = true;
                        }
                    };
                    this.label = 1;
                    obj = interfaceC793810UyG.LJIIL(r2, null, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                this.$originCall.onResponse(commonRequestResponse);
                return Unit.INSTANCE;
            }
            commonRequestResponse = (CommonRequestResponse) obj;
            this.$originCall.onResponse(commonRequestResponse);
            return Unit.INSTANCE;
        }
    }

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(MaybeEmitter<CommonRequestResponse> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("mix_mode", ProfileManager.VERSION), TuplesKt.to("user_api_need_combine", ProfileManager.VERSION));
        C793390Uxa c793390Uxa = this.LIZLLL;
        mapHashMapOf.putAll(MapsKt__MapsKt.mapOf(TuplesKt.to("email", StringUtils.encryptWithXor(c793390Uxa.LIZ)), TuplesKt.to("code", StringUtils.encryptWithXor(c793390Uxa.LIZIZ))));
        C793470Uxi c793470Uxi = new C793470Uxi(emitter, this);
        if (!RestRelatedRequestUseSaaSOpt.LIZIZ()) {
            BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/email/quick_login/", mapHashMapOf, c793470Uxi);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.LIZJ), null, null, new AnonymousClass1(c793470Uxi, null), 3, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverseasEmailQuickLoginTransformer(AccountOverseasEmailInputCodeContainerFragment fragment, C793390Uxa params) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZJ = fragment;
        this.LIZLLL = params;
    }
}
