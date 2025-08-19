package com.ss.android.ugc.aweme.account.business.network.transformer.login;

import X.AbstractC793770UyC;
import X.AbstractC794300Uz3;
import X.C0V0J;
import X.C0V19;
import X.C778610UZk;
import X.C793460Uxh;
import X.C793650Uy0;
import X.C793980UyX;
import X.C794230Uyw;
import X.C795230V1i;
import X.C795740V3h;
import X.C798360VDj;
import X.InterfaceC793810UyG;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.PhoneRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.network.transformer.SendCodeBySecUidOrTokenTransformer;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.PhoneSmsLoginTransformer;
import com.ss.android.ugc.aweme.account.log.AccountLoginAlogHelper;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class PhoneSmsLoginTransformer extends AbstractC794300Uz3<C0V19<C794230Uyw>> {
    public final BaseAccountFlowFragment LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final Map<String, String> LJI;
    public final SendCodeBySecUidOrTokenTransformer.Params LJII;

    @Override // X.AbstractC794300Uz3
    public final Map<String, String> LJFF(JSONObject jSONObject) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZJ;
        Intrinsics.checkNotNull(c793650Uy0);
        baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", "phone_sms"), TuplesKt.to("sms_verify_type", LiveAudienceAvatarConfig.DEFAULT), TuplesKt.to("platform", "sms_verification")));
        c793650Uy0.LJ(LIZ(jSONObject));
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        return map;
    }

    public final Map<String, String> LJI(JSONObject jSONObject) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZJ;
        Intrinsics.checkNotNull(c793650Uy0);
        baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", "phone_sms"), TuplesKt.to("sms_verify_type", LiveAudienceAvatarConfig.DEFAULT), TuplesKt.to("platform", "sms_verification")));
        c793650Uy0.LJ(LIZIZ(jSONObject));
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0UyC, X.0UyX] */
    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C0V19<C794230Uyw>> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        boolean z = this.LJFF;
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        final C795740V3h c795740V3h = C793460Uxh.LIZ().LJ;
        c795740V3h.LIZ("/mobile/sms_login/");
        C798360VDj.LIZIZ.LIZLLL();
        ?? r7 = new AbstractC793770UyC() { // from class: X.0UyX
            @Override // X.AbstractC794050Uye
            /* renamed from: LJII */
            public final void LJFF(C0V19<C794230Uyw> c0v19) {
                c795740V3h.LIZIZ();
                C797950VBu c797950VBu = C798360VDj.LIZIZ;
                c797950VBu.LJ();
                if (c0v19 != null) {
                    C793990UyY.LIZ = "success";
                    AccountLoginAlogHelper.LJ(AccountLoginAlogHelper.ALogLoginPart.LOGIN_BY_PHONE_SMS, AccountLoginAlogHelper.ALogLoginMethod.PHONE_SMS, "");
                    PhoneSmsLoginTransformer phoneSmsLoginTransformer = this;
                    phoneSmsLoginTransformer.getClass();
                    C0V2E.LIZJ(0, phoneSmsLoginTransformer.LJI(AbstractC794300Uz3.LIZJ(c0v19)));
                    PhoneSmsLoginTransformer phoneSmsLoginTransformer2 = this;
                    phoneSmsLoginTransformer2.getClass();
                    c797950VBu.LJI("phone_sms");
                    c797950VBu.LIZ(phoneSmsLoginTransformer2.LJI(AbstractC794300Uz3.LIZJ(c0v19)));
                    emitter.onSuccess(c0v19);
                } else {
                    emitter.onError(new NetworkException(-1, "no data", Scene.LOGIN, Step.PHONE_SMS_LOGIN, null, c0v19));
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
                PhoneSmsLoginTransformer phoneSmsLoginTransformer = this;
                phoneSmsLoginTransformer.getClass();
                C0V2E.LIZJ(1, phoneSmsLoginTransformer.LJFF(AbstractC794300Uz3.LIZJ(c0v19)));
                JSONObject jSONObject2 = null;
                if (c0v19 != null) {
                    numValueOf = Integer.valueOf(c0v19.error);
                } else {
                    numValueOf = null;
                }
                String strValueOf = String.valueOf(numValueOf);
                if (c0v19 != null) {
                    str2 = c0v19.errorMsg;
                } else {
                    str2 = null;
                }
                AccountLoginAlogHelper.LIZJ(strValueOf, str2, null, AccountLoginAlogHelper.ALogLoginMethod.PHONE_SMS);
                C0VHP c0vhp = C0VHQ.LIZ;
                if (c0v19 != null) {
                    i = c0v19.error;
                } else {
                    i = -1;
                }
                if (c0v19 != null && (str4 = c0v19.errorMsg) != null) {
                    str5 = str4;
                }
                c0vhp.LJIIZILJ(i, str5, this.LIZJ.getEnterFrom(), this.LIZJ.getEnterMethod(), this.LIZJ.FV(), false);
                MaybeEmitter<C0V19<C794230Uyw>> maybeEmitter = emitter;
                if (c0v19 != null) {
                    i2 = c0v19.error;
                    str3 = c0v19.errorMsg;
                } else {
                    i2 = -10000;
                    str3 = null;
                }
                Scene scene = Scene.LOGIN;
                Step step = Step.PHONE_SMS_LOGIN;
                if (c0v19 != null && (t2 = c0v19.LIZ) != 0 && (jSONObject = t2.LIZLLL) != null) {
                    jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
                }
                maybeEmitter.onError(new NetworkException(i2, str3, scene, step, jSONObject2, c0v19));
                emitter.onComplete();
            }

            @Override // X.AbstractC794050Uye
            /* renamed from: LJI */
            public final void LIZLLL(C0V19<C794230Uyw> c0v19, int i) {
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
                PhoneSmsLoginTransformer phoneSmsLoginTransformer = this;
                phoneSmsLoginTransformer.getClass();
                C0V2E.LIZJ(1, phoneSmsLoginTransformer.LJFF(AbstractC794300Uz3.LIZJ(c0v19)));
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
                AccountLoginAlogHelper.LIZJ(strValueOf, StringBuilderCache.release(sb2), null, AccountLoginAlogHelper.ALogLoginMethod.PHONE_SMS);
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
                c0vhp.LJIIZILJ(i2, StringBuilderCache.release(sb3), this.LIZJ.getEnterFrom(), this.LIZJ.getEnterMethod(), this.LIZJ.FV(), false);
                MaybeEmitter<C0V19<C794230Uyw>> maybeEmitter = emitter;
                if (c0v19 != null) {
                    str7 = c0v19.errorMsg;
                } else {
                    str7 = null;
                }
                Scene scene = Scene.LOGIN;
                Step step = Step.PHONE_SMS_LOGIN;
                if (c0v19 != null && (t2 = c0v19.LIZ) != 0 && (jSONObject = t2.LIZLLL) != null) {
                    jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
                }
                maybeEmitter.onError(new NetworkException(i, str7, scene, step, jSONObject2, c0v19));
                emitter.onComplete();
            }
        };
        if (!PhoneRelatedRequestUseSaaSOpt.LIZ()) {
            C0V0J c0v0jCreateBDAccountApi = BDAccountDelegate.createBDAccountApi(this.LIZJ.getContext());
            String str = this.LIZLLL;
            String str2 = this.LJ;
            Integer numValueOf = Integer.valueOf(z ? 1 : 0);
            boolean z2 = C795230V1i.LIZ;
            HashMap<String, String> mapLIZ = UserApi.LIZ();
            Intrinsics.checkNotNullExpressionValue(mapLIZ, "buildQueryLiteUserParams(...)");
            C795230V1i.LIZIZ(mapLIZ);
            Map<String, String> map = this.LJI;
            if (map != null) {
                mapLIZ.putAll(map);
            }
            c0v0jCreateBDAccountApi.LJIILJJIL(str, str2, numValueOf, mapLIZ, r7);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.LIZJ), null, null, new AnonymousClass1(z ? 1 : 0, r7, null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.network.transformer.login.PhoneSmsLoginTransformer$subscribe$1", f = "PhoneSmsLoginTransformer.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.network.transformer.login.PhoneSmsLoginTransformer$subscribe$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ int $authorizeVcd;
        public final /* synthetic */ C793980UyX $callback;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, C793980UyX c793980UyX, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$authorizeVcd = i;
            this.$callback = c793980UyX;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneSmsLoginTransformer.this.new AnonymousClass1(this.$authorizeVcd, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer numBoxInt;
            String str;
            String str2;
            String str3;
            String str4;
            Object objLJII = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(objLJII);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(objLJII);
                IESAccountSaasKit iESAccountSaasKit = IESAccountSaasKit.LIZ;
                InterfaceC793810UyG interfaceC793810UyG = (InterfaceC793810UyG) IESAccountSaasKit.LIZ(InterfaceC793810UyG.class);
                if (interfaceC793810UyG != null) {
                    PhoneSmsLoginTransformer phoneSmsLoginTransformer = PhoneSmsLoginTransformer.this;
                    String str5 = phoneSmsLoginTransformer.LIZLLL;
                    String str6 = phoneSmsLoginTransformer.LJ;
                    boolean z = C795230V1i.LIZ;
                    SendCodeBySecUidOrTokenTransformer.Params params = phoneSmsLoginTransformer.LJII;
                    String str7 = null;
                    if (params != null) {
                        numBoxInt = Boxing.boxInt(params.c);
                    } else {
                        numBoxInt = null;
                    }
                    SendCodeBySecUidOrTokenTransformer.Params params2 = PhoneSmsLoginTransformer.this.LJII;
                    if (params2 != null) {
                        str7 = params2.d;
                        str = params2.e;
                        str2 = params2.f;
                        str3 = params2.g;
                        str4 = params2.h;
                    } else {
                        str = null;
                        str2 = null;
                        str3 = null;
                        str4 = null;
                    }
                    String str8 = str;
                    String str9 = str7;
                    C778610UZk c778610UZk = new C778610UZk(str5, str6, null, Boxing.boxInt(this.$authorizeVcd), z, numBoxInt, str9, str8, str2, str3, str4, 12);
                    this.label = 1;
                    objLJII = interfaceC793810UyG.LJII(c778610UZk, null, this);
                    if (objLJII == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            C0V19 c0v19 = (C0V19) objLJII;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneSmsLoginTransformer(BaseAccountFlowFragment fragment, String phoneNumber, String code, boolean z, Map<String, String> map, SendCodeBySecUidOrTokenTransformer.Params params) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(code, "code");
        this.LIZJ = fragment;
        this.LIZLLL = phoneNumber;
        this.LJ = code;
        this.LJFF = z;
        this.LJI = map;
        this.LJII = params;
    }
}
