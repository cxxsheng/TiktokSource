package com.ss.android.ugc.aweme.account.business.network.transformer.login;

import X.AbstractC794300Uz3;
import X.AbstractC795330V1s;
import X.C0V30;
import X.C0V5O;
import X.C0V6R;
import X.C0V6W;
import X.C0VF9;
import X.C395690FWq;
import X.C793460Uxh;
import X.C793650Uy0;
import X.C795220V1h;
import X.C795260V1l;
import X.C795270V1m;
import X.C795280V1n;
import X.C795340V1t;
import X.C795740V3h;
import X.C800460VLl;
import X.C810030VjK;
import X.InterfaceC793810UyG;
import X.InterfaceC795370V1w;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MediatorLiveData;
import com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.RestRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.experiment.AccountHotsoonQQDialogFixSettings;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import com.ss.android.ugc.aweme.account.utils.ThirdPartyUtil;
import com.ss.android.ugc.aweme.user.network.UserApi;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import io.reactivex.MaybeEmitter;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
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
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class AuthorizeLoginOrBindTransformer extends AbstractC794300Uz3<C795340V1t> {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final BaseAccountFlowFragment LIZJ;
    public final ThirdPartyAuthInfo LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final Lazy LJIIIIZZ;

    @Override // X.AbstractC794300Uz3
    public final Map<String, String> LJFF(JSONObject jSONObject) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZJ;
        Intrinsics.checkNotNull(c793650Uy0);
        baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", this.LJIIIIZZ.getValue()), TuplesKt.to("platform", this.LJIIIIZZ.getValue())));
        c793650Uy0.LJ(LIZ(jSONObject));
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        return map;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.network.transformer.login.AuthorizeLoginOrBindTransformer$subscribe$1", f = "AuthorizeLoginOrBindTransformer.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.network.transformer.login.AuthorizeLoginOrBindTransformer$subscribe$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C795220V1h $callback;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C795220V1h c795220V1h, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = c795220V1h;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AuthorizeLoginOrBindTransformer.this.new AnonymousClass1(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C795340V1t c795340V1t;
            Object objLJIJJ = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(objLJIJJ);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(objLJIJJ);
                IESAccountSaasKit iESAccountSaasKit = IESAccountSaasKit.LIZ;
                InterfaceC793810UyG interfaceC793810UyG = (InterfaceC793810UyG) IESAccountSaasKit.LIZ(InterfaceC793810UyG.class);
                if (interfaceC793810UyG != null) {
                    AuthorizeLoginOrBindTransformer authorizeLoginOrBindTransformer = AuthorizeLoginOrBindTransformer.this;
                    String str = authorizeLoginOrBindTransformer.LJFF;
                    ThirdPartyAuthInfo thirdPartyAuthInfo = authorizeLoginOrBindTransformer.LIZLLL;
                    String str2 = thirdPartyAuthInfo.a;
                    String str3 = thirdPartyAuthInfo.b;
                    String str4 = thirdPartyAuthInfo.e;
                    Long lBoxLong = Boxing.boxLong(thirdPartyAuthInfo.c);
                    AuthorizeLoginOrBindTransformer authorizeLoginOrBindTransformer2 = AuthorizeLoginOrBindTransformer.this;
                    String str5 = authorizeLoginOrBindTransformer2.LJ;
                    ThirdPartyAuthInfo thirdPartyAuthInfo2 = authorizeLoginOrBindTransformer2.LIZLLL;
                    String str6 = thirdPartyAuthInfo2.d;
                    Integer numBoxInt = Boxing.boxInt(thirdPartyAuthInfo2.g);
                    String str7 = AuthorizeLoginOrBindTransformer.this.LIZLLL.h;
                    C800460VLl.LJ().LJIILIIL();
                    Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                    String str8 = AuthorizeLoginOrBindTransformer.this.LIZLLL.j;
                    C800460VLl.LJ().LJIILIIL();
                    C795260V1l c795260V1l = new C795260V1l(str, str2, str3, str4, lBoxLong, str5, str6, numBoxInt, str7, boolBoxBoolean, str8, true, true, Boxing.boxBoolean(Intrinsics.areEqual(AuthorizeLoginOrBindTransformer.this.LIZLLL.k, "8502")), Boxing.boxBoolean(Intrinsics.areEqual(AuthorizeLoginOrBindTransformer.this.LIZLLL.k, "8502")));
                    this.label = 1;
                    objLJIJJ = interfaceC793810UyG.LJIJJ(c795260V1l, null, this);
                    if (objLJIJJ == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    c795340V1t = null;
                    this.$callback.onResponse(c795340V1t);
                    return Unit.INSTANCE;
                }
            }
            c795340V1t = (C795340V1t) objLJIJJ;
            this.$callback.onResponse(c795340V1t);
            return Unit.INSTANCE;
        }
    }

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C795340V1t> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (this.LJII) {
            Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
            C795740V3h c795740V3h = C793460Uxh.LIZ().LJ;
            String platform = this.LJFF;
            c795740V3h.getClass();
            Intrinsics.checkNotNullParameter(platform, "platform");
            c795740V3h.LIZJ = platform;
            C795220V1h c795220V1h = new C795220V1h(c795740V3h, this, emitter);
            c795740V3h.LIZ("/auth/login/");
            if (!RestRelatedRequestUseSaaSOpt.LIZIZ()) {
                if (!TextUtils.isEmpty(this.LIZLLL.a)) {
                    this.LIZJ.getContext();
                    InterfaceC795370V1w interfaceC795370V1wLJII = C0VF9.LJII();
                    String str = this.LJ;
                    String str2 = this.LJFF;
                    ThirdPartyAuthInfo thirdPartyAuthInfo = this.LIZLLL;
                    ((C0VF9) interfaceC795370V1wLJII).LIZJ(str, str2, thirdPartyAuthInfo.a, thirdPartyAuthInfo.c, LJI(thirdPartyAuthInfo, this.LJII), c795220V1h);
                    return;
                }
                if (!TextUtils.isEmpty(this.LIZLLL.b)) {
                    this.LIZJ.getContext();
                    InterfaceC795370V1w interfaceC795370V1wLJII2 = C0VF9.LJII();
                    String str3 = this.LJ;
                    String str4 = this.LJFF;
                    ThirdPartyAuthInfo thirdPartyAuthInfo2 = this.LIZLLL;
                    ((C0VF9) interfaceC795370V1wLJII2).LJIIJ(str3, str4, thirdPartyAuthInfo2.b, thirdPartyAuthInfo2.c, LJI(thirdPartyAuthInfo2, this.LJII), c795220V1h);
                    return;
                }
                this.LIZJ.getContext();
                InterfaceC795370V1w interfaceC795370V1wLJII3 = C0VF9.LJII();
                String str5 = this.LJ;
                String str6 = this.LJFF;
                ThirdPartyAuthInfo thirdPartyAuthInfo3 = this.LIZLLL;
                ((C0VF9) interfaceC795370V1wLJII3).LJI(str5, str6, thirdPartyAuthInfo3.e, thirdPartyAuthInfo3.c, LJI(thirdPartyAuthInfo3, this.LJII), c795220V1h);
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.LIZJ), null, null, new AnonymousClass1(c795220V1h, null), 3, null);
            return;
        }
        AbstractC795330V1s abstractC795330V1s = new AbstractC795330V1s() { // from class: X.0V1j
            @Override // X.AbstractC795330V1s
            public final void LIZ(C795340V1t c795340V1t) throws JSONException {
                JSONObject jSONObject;
                int i;
                String str7;
                String str8;
                if (c795340V1t == null || (jSONObject = c795340V1t.result) == null) {
                    jSONObject = new JSONObject();
                }
                if (c795340V1t != null && (str8 = c795340V1t.LIZLLL) != null) {
                    jSONObject.put("profile_key", str8);
                }
                MaybeEmitter<C795340V1t> maybeEmitter = emitter;
                if (c795340V1t != null) {
                    i = c795340V1t.error;
                } else {
                    i = -1;
                }
                if (c795340V1t != null) {
                    str7 = c795340V1t.errorMsg;
                } else {
                    str7 = null;
                }
                maybeEmitter.onError(new NetworkException(i, str7, Scene.LOGIN, Step.THIRD_PARTY_LOGIN, jSONObject, c795340V1t));
                emitter.onComplete();
            }

            @Override // X.AbstractC795330V1s
            public final void LIZJ(C795340V1t c795340V1t) throws JSONException {
                if (c795340V1t != null) {
                    this.LJII(c795340V1t, emitter);
                } else {
                    emitter.onError(new NetworkException(-1, "no data", Scene.LOGIN, Step.PHONE_PASSWORD_LOGIN, null, c795340V1t));
                }
                emitter.onComplete();
            }

            @Override // X.AbstractC795330V1s
            public final void LIZIZ(C795340V1t c795340V1t, String str7) throws JSONException {
                JSONObject jSONObject;
                int i;
                String str8;
                String str9;
                JSONObject jSONObject2;
                if (c795340V1t == null || (jSONObject2 = c795340V1t.result) == null || (jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "data")) == null) {
                    jSONObject = new JSONObject();
                }
                if (c795340V1t != null && (str9 = c795340V1t.LIZLLL) != null) {
                    jSONObject.put("profile_key", str9);
                }
                MaybeEmitter<C795340V1t> maybeEmitter = emitter;
                if (c795340V1t != null) {
                    i = c795340V1t.error;
                } else {
                    i = -1;
                }
                if (c795340V1t != null) {
                    str8 = c795340V1t.errorMsg;
                } else {
                    str8 = null;
                }
                maybeEmitter.onError(new NetworkException(i, str8, Scene.LOGIN, Step.THIRD_PARTY_LOGIN, jSONObject, c795340V1t));
                emitter.onComplete();
            }
        };
        if (!TextUtils.isEmpty(this.LIZLLL.a)) {
            this.LIZJ.getContext();
            InterfaceC795370V1w interfaceC795370V1wLJII4 = C0VF9.LJII();
            String str7 = this.LJ;
            String str8 = this.LJFF;
            ThirdPartyAuthInfo thirdPartyAuthInfo4 = this.LIZLLL;
            ((C0VF9) interfaceC795370V1wLJII4).LJ(str7, str8, thirdPartyAuthInfo4.a, thirdPartyAuthInfo4.c, LJI(thirdPartyAuthInfo4, this.LJII), abstractC795330V1s);
            return;
        }
        this.LIZJ.getContext();
        InterfaceC795370V1w interfaceC795370V1wLJII5 = C0VF9.LJII();
        String str9 = this.LJ;
        String str10 = this.LJFF;
        ThirdPartyAuthInfo thirdPartyAuthInfo5 = this.LIZLLL;
        ((C0VF9) interfaceC795370V1wLJII5).LIZIZ(str9, str10, thirdPartyAuthInfo5.e, thirdPartyAuthInfo5.c, LJI(thirdPartyAuthInfo5, this.LJII), abstractC795330V1s);
    }

    public static Map LJI(ThirdPartyAuthInfo thirdPartyAuthInfo, boolean z) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(thirdPartyAuthInfo.d)) {
            map.put("uid", Uri.encode(thirdPartyAuthInfo.d));
        }
        int i = thirdPartyAuthInfo.g;
        if (i != -1) {
            map.put("verify_type", Uri.encode(String.valueOf(i)));
        }
        if (!TextUtils.isEmpty(thirdPartyAuthInfo.h)) {
            map.put("verified_ticket", Uri.encode(thirdPartyAuthInfo.h));
        }
        if (z) {
            C800460VLl.LJ().LJIILIIL();
            map.put("multi_login", Uri.encode(ProfileManager.VERSION));
        }
        if (!TextUtils.isEmpty(thirdPartyAuthInfo.j)) {
            map.put("profile_key", Uri.encode(thirdPartyAuthInfo.j));
        }
        if (z && Intrinsics.areEqual(thirdPartyAuthInfo.k, "8502")) {
            map.put("check_bind", "true");
            map.put("login_only", "true");
        }
        HashMap<String, String> mapLIZ = UserApi.LIZ();
        Intrinsics.checkNotNull(mapLIZ);
        for (Map.Entry<String, String> entry : mapLIZ.entrySet()) {
            map.put(entry.getKey(), Uri.encode(entry.getValue()));
        }
        return map;
    }

    public final void LJII(C795340V1t c795340V1t, MaybeEmitter maybeEmitter) throws JSONException {
        Scene scene;
        String str;
        Scene scene2;
        Bundle arguments;
        MediatorLiveData<ThirdPartyAuthInfo> mediatorLiveData;
        if (c795340V1t.LIZ != null) {
            C0V5O c0v5oLIZ = C0V6W.LIZ(this.LIZJ.getActivity());
            String string = null;
            if (c0v5oLIZ != null && (mediatorLiveData = c0v5oLIZ.b) != null) {
                mediatorLiveData.setValue(null);
            }
            C810030VjK c810030VjK = c795340V1t.LIZ;
            if (c810030VjK != null) {
                str = c810030VjK.LJIIIIZZ;
            } else {
                str = null;
            }
            ThirdPartyAuthInfo thirdPartyAuthInfo = this.LIZLLL;
            BaseAccountFlowFragment baseAccountFlowFragment = this.LIZJ;
            if (Intrinsics.areEqual(thirdPartyAuthInfo.k, "8502") && ((arguments = baseAccountFlowFragment.getArguments()) == null || !arguments.getBoolean("no_hotsoon_phone_login_dialog"))) {
                if (((Boolean) AccountHotsoonQQDialogFixSettings.LIZ.getValue()).booleanValue()) {
                    Bundle arguments2 = baseAccountFlowFragment.getArguments();
                    if (arguments2 != null) {
                        string = arguments2.getString("setting_page");
                    }
                    if (TextUtils.equals(string, "feedback_faq_list_page")) {
                        FragmentActivity activity = baseAccountFlowFragment.getActivity();
                        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        MediatorLiveData mediatorLiveDataLIZ = C0V30.LIZ(activity);
                        Bundle bundle = new Bundle();
                        FragmentBundleDataDelegateKt.put(bundle, "mobile_phone_for_qq_login", str);
                        mediatorLiveDataLIZ.postValue(bundle);
                    } else {
                        C395690FWq.LIZ(baseAccountFlowFragment.getContext(), str);
                    }
                } else {
                    ThirdPartyUtil.LIZ.getClass();
                    ThirdPartyUtil.LIZJ(baseAccountFlowFragment, str);
                }
            }
            BaseAccountFlowFragment baseAccountFlowFragment2 = this.LIZJ;
            if (this.LJII) {
                scene2 = Scene.LOGIN;
            } else {
                scene2 = Scene.BIND_THIRD_PARTY;
            }
            Step stepEV = baseAccountFlowFragment2.EV();
            C810030VjK userInfo = c795340V1t.LIZ;
            Intrinsics.checkNotNullExpressionValue(userInfo, "userInfo");
            C0V6R.LJFF(baseAccountFlowFragment2, scene2, stepEV, userInfo);
        } else {
            JSONObject jSONObjectPut = new JSONObject().put("web_to_third_party", this.LJI);
            BaseAccountFlowFragment baseAccountFlowFragment3 = this.LIZJ;
            if (this.LJII) {
                scene = Scene.LOGIN;
            } else {
                scene = Scene.BIND_THIRD_PARTY;
            }
            C795280V1n.LIZ(baseAccountFlowFragment3, new C795270V1m(-10000, "the info is null", scene, baseAccountFlowFragment3.EV(), jSONObjectPut, c795340V1t));
        }
        maybeEmitter.onSuccess(c795340V1t);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthorizeLoginOrBindTransformer(BaseAccountFlowFragment fragment, ThirdPartyAuthInfo info, String platformId, String platformName, boolean z, boolean z2) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(platformId, "platformId");
        Intrinsics.checkNotNullParameter(platformName, "platformName");
        this.LIZJ = fragment;
        this.LIZLLL = info;
        this.LJ = platformId;
        this.LJFF = platformName;
        this.LJI = z;
        this.LJII = z2;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 194));
    }
}
