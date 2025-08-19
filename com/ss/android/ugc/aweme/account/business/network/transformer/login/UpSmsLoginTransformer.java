package com.ss.android.ugc.aweme.account.business.network.transformer.login;

import X.AbstractC794300Uz3;
import X.C01H9;
import X.C793630Uxy;
import X.C793650Uy0;
import X.C800460VLl;
import X.C810030VjK;
import X.InterfaceC793810UyG;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.PhoneRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.business.phone.upsmslogin.UpSmsLoginFragment;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.MaybeEmitter;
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
public final class UpSmsLoginTransformer extends AbstractC794300Uz3<C810030VjK> {
    public final BaseAccountFlowFragment LIZJ;
    public final String LIZLLL;
    public final Scene LJ;
    public final Step LJFF;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.network.transformer.login.UpSmsLoginTransformer$subscribe$1", f = "UpSmsLoginTransformer.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_16}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.network.transformer.login.UpSmsLoginTransformer$subscribe$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C793630Uxy $originCallback;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C793630Uxy c793630Uxy, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$originCallback = c793630Uxy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UpSmsLoginTransformer.this.new AnonymousClass1(this.$originCallback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [X.0UR0] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            CommonRequestResponse commonRequestResponse;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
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
                    String str = UpSmsLoginTransformer.this.LIZLLL;
                    C800460VLl.LJ().LJIILIIL();
                    ?? r2 = new C01H9(str, z) { // from class: X.0UR0
                        public final String LIZ;
                        public final boolean LIZIZ;

                        public final Object[] LIZ() {
                            return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
                        }

                        public final boolean equals(Object obj2) {
                            if (this == obj2) {
                                return true;
                            }
                            if (obj2 instanceof C0UR0) {
                                return CheckNpe.checkEqual(((C0UR0) obj2).LIZ(), LIZ());
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return Objects.hash(LIZ());
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("UpSmsParams:%s,%s", LIZ());
                        }

                        @Override // X.C01H9
                        public final Map<String, String> toMap() {
                            String str2;
                            Pair[] pairArr = new Pair[2];
                            pairArr[0] = TuplesKt.to("verify_ticket", this.LIZ);
                            if (this.LIZIZ) {
                                str2 = ProfileManager.VERSION;
                            } else {
                                str2 = "0";
                            }
                            pairArr[1] = TuplesKt.to("multi_login", str2);
                            return MapsKt__MapsKt.mapOf(pairArr);
                        }

                        {
                            Intrinsics.checkNotNullParameter(str, "verifyTicket");
                            this.LIZ = str;
                            this.LIZIZ = z;
                        }
                    };
                    this.label = 1;
                    obj = interfaceC793810UyG.LJIILLIIL(r2, null, this);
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

    @Override // X.AbstractC794300Uz3
    public final Map<String, String> LJFF(JSONObject jSONObject) {
        String strOptString;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZJ;
        Intrinsics.checkNotNull(c793650Uy0);
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("login_method", "phone_sms");
        pairArr[1] = TuplesKt.to("sms_verify_type", "up");
        pairArr[2] = TuplesKt.to("error_code", AbstractC794300Uz3.LJ(jSONObject));
        if (jSONObject == null || (strOptString = jSONObject.optString(MiPushMessage.KEY_DESC)) == null) {
            strOptString = "";
        }
        pairArr[3] = TuplesKt.to("fail_info", strOptString);
        pairArr[4] = TuplesKt.to("platform", "sms_verification");
        baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(pairArr));
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        return map;
    }

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(MaybeEmitter<C810030VjK> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C793630Uxy c793630Uxy = new C793630Uxy(this, emitter);
        if (!PhoneRelatedRequestUseSaaSOpt.LIZ()) {
            C800460VLl.LJ().LJIILIIL();
            BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/upsms/login/", MapsKt__MapsKt.mapOf(TuplesKt.to("verify_ticket", this.LIZLLL), TuplesKt.to("multi_login", ProfileManager.VERSION)), c793630Uxy);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.LIZJ), null, null, new AnonymousClass1(c793630Uxy, null), 3, null);
        }
    }

    public static void LJI(int i, String str, String str2) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LIZLLL("status", str);
        c793650Uy0.LIZ(i, "error_code");
        c793650Uy0.LIZLLL("fail_info", str2);
        c793650Uy0.LIZLLL("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("msg_verify_submit", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.network.transformer.login.UpSmsLoginTransformer", "com.ss.android.ugc.aweme.account.business.network.transformer.login.UpSmsLoginTransformer", "upSmsMobClickHelp", "(Ljava/lang/String;ILjava/lang/String;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpSmsLoginTransformer(UpSmsLoginFragment fragment, Scene scene, Step step, String verifyTicket) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(verifyTicket, "verifyTicket");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        this.LIZJ = fragment;
        this.LIZLLL = verifyTicket;
        this.LJ = scene;
        this.LJFF = step;
    }
}
