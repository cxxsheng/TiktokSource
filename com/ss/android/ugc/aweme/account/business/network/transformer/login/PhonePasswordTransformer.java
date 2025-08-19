package com.ss.android.ugc.aweme.account.business.network.transformer.login;

import X.AbstractC793800UyF;
import X.AbstractC794300Uz3;
import X.C0UXR;
import X.C0V0J;
import X.C0V19;
import X.C793460Uxh;
import X.C793650Uy0;
import X.C793970UyW;
import X.C794240Uyx;
import X.C795230V1i;
import X.C795740V3h;
import X.InterfaceC793810UyG;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.RestRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.PhonePasswordTransformer;
import com.ss.android.ugc.aweme.account.experiment.PasswordLoginOpt;
import com.ss.android.ugc.aweme.account.log.AccountLoginAlogHelper;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import com.ss.android.ugc.aweme.account.service.VcdService;
import com.ss.android.ugc.aweme.user.network.UserApi;
import io.reactivex.MaybeEmitter;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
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
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class PhonePasswordTransformer extends AbstractC794300Uz3<C0V19<C794240Uyx>> {
    public final BaseAccountFlowFragment LIZJ;
    public final String LIZLLL;
    public final String LJ;

    @Override // X.AbstractC794300Uz3
    public final Map<String, String> LJFF(JSONObject jSONObject) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZJ;
        Intrinsics.checkNotNull(c793650Uy0);
        baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", "password"), TuplesKt.to("platform", "phone")));
        c793650Uy0.LJ(LIZ(jSONObject));
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        return map;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.network.transformer.login.PhonePasswordTransformer$subscribe$1", f = "PhonePasswordTransformer.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.network.transformer.login.PhonePasswordTransformer$subscribe$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C793970UyW $originCall;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C793970UyW c793970UyW, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$originCall = c793970UyW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhonePasswordTransformer.this.new AnonymousClass1(this.$originCall, continuation);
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
                ((VcdService) AccountProxyService.vcdService()).LIZJ();
                IESAccountSaasKit iESAccountSaasKit = IESAccountSaasKit.LIZ;
                InterfaceC793810UyG interfaceC793810UyG = (InterfaceC793810UyG) IESAccountSaasKit.LIZ(InterfaceC793810UyG.class);
                if (interfaceC793810UyG != null) {
                    PhonePasswordTransformer phonePasswordTransformer = PhonePasswordTransformer.this;
                    C0UXR c0uxr = new C0UXR(null, phonePasswordTransformer.LIZLLL, phonePasswordTransformer.LJ, true, C795230V1i.LIZ, PasswordLoginOpt.LIZ(), 9);
                    this.label = 1;
                    obj = interfaceC793810UyG.LJIIIZ(c0uxr, null, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            C0V19 c0v19 = (C0V19) obj;
            if (c0v19 != null) {
                if (c0v19.success) {
                    LJFF(c0v19);
                } else {
                    LIZLLL(c0v19, c0v19.error);
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0UyF, X.0UyW] */
    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C0V19<C794240Uyx>> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        final C795740V3h c795740V3h = C793460Uxh.LIZ().LJ;
        c795740V3h.LIZ("/mobile/login/");
        ?? r6 = new AbstractC793800UyF() { // from class: X.0UyW
            @Override // X.AbstractC794050Uye
            /* renamed from: LJII */
            public final void LJFF(C0V19<C794240Uyx> c0v19) {
                c795740V3h.LIZIZ();
                if (c0v19 != null) {
                    C793990UyY.LIZ = "success";
                    AccountLoginAlogHelper.LJ(AccountLoginAlogHelper.ALogLoginPart.LOGIN_BY_PASS, AccountLoginAlogHelper.ALogLoginMethod.PHONE_NUMBER_PASS, "");
                    PhonePasswordTransformer phonePasswordTransformer = this;
                    phonePasswordTransformer.getClass();
                    JSONObject jSONObjectLIZJ = AbstractC794300Uz3.LIZJ(c0v19);
                    C793650Uy0 c793650Uy0 = new C793650Uy0();
                    BaseAccountFlowFragment baseAccountFlowFragment = phonePasswordTransformer.LIZJ;
                    Intrinsics.checkNotNull(c793650Uy0);
                    baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", "password"), TuplesKt.to("platform", "phone")));
                    c793650Uy0.LJ(phonePasswordTransformer.LIZIZ(jSONObjectLIZJ));
                    Map<String, String> map = c793650Uy0.LIZ;
                    Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
                    C0V2E.LIZJ(0, map);
                    emitter.onSuccess(c0v19);
                } else {
                    emitter.onError(new NetworkException(-1, "no data", Scene.LOGIN, Step.PHONE_PASSWORD_LOGIN, null, c0v19));
                }
                emitter.onComplete();
            }

            @Override // X.AbstractC795540V2n
            public final void LJ(BaseApiResponse baseApiResponse) {
                String str;
                Integer numValueOf;
                String str2;
                int i;
                int i2;
                String str3;
                T t2;
                JSONObject jSONObject;
                String str4;
                C0V19 c0v19 = (C0V19) baseApiResponse;
                String str5 = "";
                if (c0v19 == null || (str = c0v19.errorMsg) == null) {
                    str = "";
                }
                C793990UyY.LIZ = str;
                JSONObject jSONObject2 = null;
                if (c0v19 != null) {
                    numValueOf = Integer.valueOf(c0v19.error);
                } else {
                    numValueOf = null;
                }
                String strValueOf = String.valueOf(numValueOf);
                if (c0v19 == null || (str2 = c0v19.errorMsg) == null) {
                    str2 = "";
                }
                AccountLoginAlogHelper.LIZJ(strValueOf, str2, null, AccountLoginAlogHelper.ALogLoginMethod.PHONE_NUMBER_PASS);
                C0VHP c0vhp = C0VHQ.LIZ;
                if (c0v19 != null) {
                    i = c0v19.error;
                } else {
                    i = -1;
                }
                if (c0v19 != null && (str4 = c0v19.errorMsg) != null) {
                    str5 = str4;
                }
                c0vhp.LJIILLIIL(i, str5, this.LIZJ.getEnterFrom(), this.LIZJ.getEnterMethod(), this.LIZJ.FV(), false);
                PhonePasswordTransformer phonePasswordTransformer = this;
                phonePasswordTransformer.getClass();
                C0V2E.LIZJ(1, phonePasswordTransformer.LJFF(AbstractC794300Uz3.LIZJ(c0v19)));
                MaybeEmitter<C0V19<C794240Uyx>> maybeEmitter = emitter;
                if (c0v19 != null) {
                    i2 = c0v19.error;
                    str3 = c0v19.errorMsg;
                } else {
                    i2 = -10000;
                    str3 = null;
                }
                Scene scene = Scene.LOGIN;
                Step step = Step.PHONE_PASSWORD_LOGIN;
                if (c0v19 != null && (t2 = c0v19.LIZ) != 0 && (jSONObject = t2.LIZLLL) != null) {
                    jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
                }
                maybeEmitter.onError(new NetworkException(i2, str3, scene, step, jSONObject2, c0v19));
                emitter.onComplete();
            }

            @Override // X.AbstractC794050Uye
            /* renamed from: LJI */
            public final void LIZLLL(C0V19<C794240Uyx> c0v19, int i) {
                String str;
                String str2;
                Integer numValueOf;
                String str3;
                String str4;
                int i2;
                String str5;
                String str6;
                String str7;
                T t2;
                JSONObject jSONObject;
                if (C796200V5b.LIZ().LIZIZ) {
                    FragmentActivity activity = this.LIZJ.getActivity();
                    if (activity != null) {
                        activity.finish();
                        return;
                    }
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                JSONObject jSONObject2 = null;
                if (c0v19 != null) {
                    str = c0v19.errorMsg;
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append('|');
                if (c0v19 != null) {
                    str2 = c0v19.mDetailErrorMsg;
                } else {
                    str2 = null;
                }
                sb.append(str2);
                C0VHR.LJ(StringBuilderCache.release(sb));
                if (c0v19 != null) {
                    numValueOf = Integer.valueOf(c0v19.error);
                } else {
                    numValueOf = null;
                }
                String strValueOf = String.valueOf(numValueOf);
                StringBuilder sb2 = StringBuilderCache.get();
                if (c0v19 != null) {
                    str3 = c0v19.errorMsg;
                } else {
                    str3 = null;
                }
                sb2.append(str3);
                sb2.append('|');
                if (c0v19 != null) {
                    str4 = c0v19.mDetailErrorMsg;
                } else {
                    str4 = null;
                }
                sb2.append(str4);
                AccountLoginAlogHelper.LIZJ(strValueOf, StringBuilderCache.release(sb2), null, AccountLoginAlogHelper.ALogLoginMethod.PHONE_NUMBER_PASS);
                C0VHP c0vhp = C0VHQ.LIZ;
                if (c0v19 != null) {
                    i2 = c0v19.error;
                } else {
                    i2 = -1;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                if (c0v19 != null) {
                    str5 = c0v19.errorMsg;
                } else {
                    str5 = null;
                }
                sb3.append(str5);
                sb3.append('|');
                if (c0v19 != null) {
                    str6 = c0v19.mDetailErrorMsg;
                } else {
                    str6 = null;
                }
                sb3.append(str6);
                c0vhp.LJIILLIIL(i2, StringBuilderCache.release(sb3), this.LIZJ.getEnterFrom(), this.LIZJ.getEnterMethod(), this.LIZJ.FV(), false);
                PhonePasswordTransformer phonePasswordTransformer = this;
                phonePasswordTransformer.getClass();
                C0V2E.LIZJ(1, phonePasswordTransformer.LJFF(AbstractC794300Uz3.LIZJ(c0v19)));
                MaybeEmitter<C0V19<C794240Uyx>> maybeEmitter = emitter;
                if (c0v19 != null) {
                    str7 = c0v19.errorMsg;
                } else {
                    str7 = null;
                }
                Scene scene = Scene.LOGIN;
                Step step = Step.PHONE_PASSWORD_LOGIN;
                if (c0v19 != null && (t2 = c0v19.LIZ) != 0 && (jSONObject = t2.LIZLLL) != null) {
                    jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
                }
                maybeEmitter.onError(new NetworkException(i, str7, scene, step, jSONObject2, c0v19));
                emitter.onComplete();
            }
        };
        if (!RestRelatedRequestUseSaaSOpt.LIZIZ()) {
            C0V0J c0v0jCreateBDAccountApi = BDAccountDelegate.createBDAccountApi(this.LIZJ.getContext());
            String str = this.LIZLLL;
            String str2 = this.LJ;
            Lazy lazy2 = PasswordLoginOpt.LIZ;
            boolean z = C795230V1i.LIZ;
            HashMap<String, String> mapLIZ = UserApi.LIZ();
            Intrinsics.checkNotNullExpressionValue(mapLIZ, "buildQueryLiteUserParams(...)");
            C795230V1i.LIZIZ(mapLIZ);
            mapLIZ.put("need_check_base_info", String.valueOf(PasswordLoginOpt.LIZ()));
            c0v0jCreateBDAccountApi.LJJIII(str, str2, mapLIZ, r6);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.LIZJ), null, null, new AnonymousClass1(r6, null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhonePasswordTransformer(BaseAccountFlowFragment fragment, String phoneNumber, String code) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(code, "code");
        this.LIZJ = fragment;
        this.LIZLLL = phoneNumber;
        this.LJ = code;
    }
}
