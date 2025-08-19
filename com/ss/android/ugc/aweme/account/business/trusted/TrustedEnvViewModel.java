package com.ss.android.ugc.aweme.account.business.trusted;

import X.C0V5I;
import X.C0VB8;
import X.C0VEK;
import X.C0VHK;
import X.C405780For;
import X.C793650Uy0;
import X.C799230VGs;
import Y.AActionS583S0100000_19;
import Y.AConsumerS106S0100000_19;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.PhoneLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.shared.reader.AccountReader;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS242S0300000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class TrustedEnvViewModel extends AndroidViewModel {
    public Bundle a;
    public BaseAccountFlowFragment b;
    public final MutableLiveData<AccountActionState> c;
    public final MutableLiveData<String> d;
    public final MutableLiveData<Pair<Integer, String>> e;
    public boolean f;
    public String g;
    public boolean h;
    public final Lazy i;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.e.setValue(new Pair<>(3, ""));
        EventBusWrapper.unregister(this);
    }

    public final void cl1() {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", this.g);
        c793650Uy0.LJFF("login_suggest_method", "trustdevice_one_click");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_guide_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvViewModel", "com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvViewModel", "mobLoginGuideClick", "()V", "0");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void handlePushVerifyPageResult(C405780For event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            this.h = false;
            BaseAccountFlowFragment baseAccountFlowFragment = this.b;
            if (baseAccountFlowFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragment");
                baseAccountFlowFragment = null;
            }
            FragmentActivity activity = baseAccountFlowFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrustedEnvViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
        this.g = "";
        this.h = true;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 348));
    }

    public final void dl1(TrustedEnvFragmentConfig pageConfig) {
        Intrinsics.checkNotNullParameter(pageConfig, "pageConfig");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment = this.b;
        BaseAccountFlowFragment baseAccountFlowFragment2 = null;
        if (baseAccountFlowFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragment");
            baseAccountFlowFragment = null;
        }
        HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_suggest_method", "trustdevice_one_click"), TuplesKt.to("trust_one_click_is_show", ProfileManager.VERSION));
        BaseAccountFlowFragment baseAccountFlowFragment3 = this.b;
        if (baseAccountFlowFragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragment");
        } else {
            baseAccountFlowFragment2 = baseAccountFlowFragment3;
        }
        mapHashMapOf.putAll(AccountMobHelper.LIZJ(baseAccountFlowFragment2));
        BaseLoginMethod baseLoginMethod = pageConfig.e;
        String strLIZIZ = C0VHK.LIZIZ(baseLoginMethod);
        Intrinsics.checkNotNull(strLIZIZ);
        if (strLIZIZ.length() > 0) {
            int i = C799230VGs.LIZ[baseLoginMethod.getLoginMethodName().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            mapHashMapOf.put("carrier_one_click_is_show", ProfileManager.VERSION);
                        }
                    } else {
                        mapHashMapOf.put("phone_password_show", ProfileManager.VERSION);
                    }
                } else {
                    mapHashMapOf.put("phone_sms_show", ProfileManager.VERSION);
                }
            } else {
                mapHashMapOf.put(strLIZIZ.concat("_is_show"), ProfileManager.VERSION);
            }
        }
        baseAccountFlowFragment.appendCommonParams(c793650Uy0, mapHashMapOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvViewModel", "com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvViewModel", "mobLoginNotify", "(Lcom/ss/android/ugc/aweme/account/business/trusted/TrustedEnvFragmentConfig;)V", "0");
    }

    public final void fl1(TrustedEnvFragmentConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.f) {
            return;
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseLoginMethod baseLoginMethod = config.e;
        String strLIZIZ = C0VHK.LIZIZ(baseLoginMethod);
        BaseAccountFlowFragment baseAccountFlowFragment = this.b;
        BaseAccountFlowFragment baseAccountFlowFragment2 = null;
        if (baseAccountFlowFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragment");
            baseAccountFlowFragment = null;
        }
        HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", "trustdevice_one_click"), TuplesKt.to("trust_one_click_is_show", ProfileManager.VERSION), TuplesKt.to("platform", strLIZIZ), TuplesKt.to("is_intermediate_process", "0"));
        BaseAccountFlowFragment baseAccountFlowFragment3 = this.b;
        if (baseAccountFlowFragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragment");
            baseAccountFlowFragment3 = null;
        }
        mapHashMapOf.putAll(AccountMobHelper.LIZJ(baseAccountFlowFragment3));
        if (baseLoginMethod instanceof PhoneLoginMethod) {
            mapHashMapOf.put("phone_country", String.valueOf(((PhoneLoginMethod) baseLoginMethod).getPhoneNumber().getCountryCode()));
        }
        baseAccountFlowFragment.appendCommonParams(c793650Uy0, mapHashMapOf);
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        AccountMobHelper.LJIILIIL(map);
        this.c.setValue(AccountActionState.LOADING);
        this.e.setValue(new Pair<>(1, config.a));
        BaseAccountFlowFragment baseAccountFlowFragment4 = this.b;
        if (baseAccountFlowFragment4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragment");
        } else {
            baseAccountFlowFragment2 = baseAccountFlowFragment4;
        }
        NetworkHelper.LJJJI(baseAccountFlowFragment2, config.a, config.d, config.e).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(this, config, 58), 93)).doOnComplete(new AActionS583S0100000_19(this, 91)).LJIIL();
    }

    public final void Zk1(Step nextStep, Bundle bundle) {
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        if (bundle == null && (bundle = this.a) == null) {
            bundle = new Bundle();
        }
        bundle.remove("from_last_page_manually");
        BaseAccountFlowFragment baseAccountFlowFragment = this.b;
        if (baseAccountFlowFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragment");
            baseAccountFlowFragment = null;
        }
        C0V5I.LJII(baseAccountFlowFragment, nextStep, Boolean.TRUE, null, bundle);
    }

    public final void bl1(Step nextStep, Bundle bundle) {
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        if (bundle == null && (bundle = this.a) == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("from_last_page_manually", true);
        BaseAccountFlowFragment baseAccountFlowFragment = this.b;
        if (baseAccountFlowFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragment");
            baseAccountFlowFragment = null;
        }
        C0V5I.LJII(baseAccountFlowFragment, nextStep, Boolean.FALSE, null, bundle);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
    public final void el1(TrustedEnvFragmentConfig pageConfig, JSONObject extra) {
        Intrinsics.checkNotNullParameter(pageConfig, "pageConfig");
        Intrinsics.checkNotNullParameter(extra, "extra");
        ALambdaS544S0200000_19 aLambdaS544S0200000_19 = new ALambdaS544S0200000_19(pageConfig.e, this, 42);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            AccountReader accountReader = AccountReader.LIZ;
            BaseAccountFlowFragment baseAccountFlowFragment = this.b;
            if (baseAccountFlowFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragment");
                baseAccountFlowFragment = null;
            }
            C0VEK c0vek = new C0VEK(new ALambdaS242S0300000_19(pageConfig, (TrustedEnvFragmentConfig) this, (TrustedEnvViewModel) aLambdaS544S0200000_19, (Function0<Unit>) 10), 3);
            accountReader.getClass();
            AccountReader.LIZIZ(baseAccountFlowFragment, c0vek);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public final void Yk1(int i, boolean z, Integer num) {
        BaseAccountFlowFragment baseAccountFlowFragment = null;
        if (z) {
            BaseAccountFlowFragment baseAccountFlowFragment2 = this.b;
            if (baseAccountFlowFragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragment");
                baseAccountFlowFragment2 = null;
            }
            FragmentActivity activity = baseAccountFlowFragment2.getActivity();
            if (activity != null) {
                ((C0VB8) ViewModelProviders.of(activity).get(C0VB8.class)).a.setValue(null);
            }
        }
        Bundle bundle = this.a;
        if (bundle == null) {
            bundle = new Bundle();
        }
        BaseAccountFlowFragment baseAccountFlowFragment3 = this.b;
        if (baseAccountFlowFragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragment");
        } else {
            baseAccountFlowFragment = baseAccountFlowFragment3;
        }
        bundle.putInt("next_page_need_to_jump", i);
        if (num != null && num.intValue() == 0) {
            boolean z2 = false;
            bundle.putBoolean("before_jump_finish_current", false);
            if (num.intValue() == 0) {
                z2 = true;
            }
            bundle.putBoolean("from_last_page_manually", z2);
        } else {
            bundle.putBoolean("before_jump_finish_current", true);
            bundle.remove("from_last_page_manually");
        }
        baseAccountFlowFragment.notifyResult(bundle, 1);
    }

    public final void al1(BaseAccountFlowFragment fragment, Intent intent, Bundle bundle) {
        TrustedEnvFragmentConfig trustedEnvFragmentConfig;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = fragment;
        if (intent != null) {
            intent.putExtra("keep_last_login_method", true);
        }
        this.a = bundle;
        if (bundle != null) {
            String string = bundle.getString("enter_from", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.g = string;
        }
        Bundle bundle2 = this.a;
        if (bundle2 != null && (trustedEnvFragmentConfig = (TrustedEnvFragmentConfig) bundle2.getParcelable("trusted_env_page_config")) != null && trustedEnvFragmentConfig.a.length() > 0 && trustedEnvFragmentConfig.b.length() > 0 && trustedEnvFragmentConfig.c.length() > 0) {
            EventBusWrapper.register(this);
        } else {
            fragment.onInterceptError(new JSONObject());
        }
    }
}
