package com.ss.android.ugc.aweme.account.business.integration;

import X.C0V1H;
import X.C0V5I;
import X.C0VKZ;
import X.C507290JoC;
import Y.AConsumerS106S0100000_19;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.AccountPhoneSmsMethodStyleExp;
import com.ss.android.ugc.aweme.account.business.integration.bean.IntegratedUser;
import com.ss.android.ugc.aweme.account.business.integration.bean.ShareInfo;
import com.ss.android.ugc.aweme.account.business.login.open.DouyinOpenViewModel;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.network.transformer.SendCodeBySecUidOrTokenTransformer;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.experiment.SmsLoginOpt;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedMobUtils;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import io.reactivex.Maybe;
import io.reactivex.functions.Predicate;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS242S0300000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class IntegratedLoginViewModel extends AndroidViewModel {
    public final MutableLiveData<AccountActionState> a;
    public final MutableLiveData<Pair<Integer, String>> b;
    public boolean c;
    public DouyinOpenViewModel d;
    public IntegratedUser e;
    public Map<String, String> f;
    public final HashMap<String, Pair<CommonRequestResponse, Long>> g;

    public final void Zk1() {
        String str;
        this.a.setValue(AccountActionState.NORMAL);
        MutableLiveData<Pair<Integer, String>> mutableLiveData = this.b;
        IntegratedUser integratedUser = this.e;
        if (integratedUser != null) {
            str = integratedUser.a;
        } else {
            str = null;
        }
        mutableLiveData.setValue(new Pair<>(3, str));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntegratedLoginViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.a = new MutableLiveData<>();
        this.b = new MutableLiveData<>();
        this.g = new HashMap<>();
    }

    public final void fl1(IntegratedUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.b.setValue(new Pair<>(1, user.a));
        this.a.setValue(AccountActionState.LOADING);
    }

    public static void bl1(BaseAccountLoginFragment fragment) {
        Bundle arguments;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Bundle arguments2 = fragment.getArguments();
        if (arguments2 != null) {
            arguments2.remove("switch_from_method");
        }
        Bundle arguments3 = fragment.getArguments();
        if (arguments3 != null) {
            arguments3.remove("switch_from_method_next_step");
        }
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            Lazy lazy = AccountPhoneSmsMethodStyleExp.LIZ;
            if ((((Number) lazy.getValue()).intValue() == 2 || ((Number) lazy.getValue()).intValue() == 0) && (arguments = fragment.getArguments()) != null) {
                arguments.putBoolean("use_container", true);
            }
        }
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DuxToastV2.makeShowSystemToast$default(duxToastV2, contextRequireContext, fragment.getString(R.string.__res_0x7f1101c3), null, null, 0, false, null, false, 252, null);
        Step step = Step.PHONE_SMS_LOGIN;
        Boolean bool = Boolean.TRUE;
        Bundle arguments4 = fragment.getArguments();
        if (arguments4 == null) {
            arguments4 = new Bundle();
        }
        C0V5I.LJII(fragment, step, bool, null, arguments4);
    }

    public final void el1(BaseAccountLoginFragment fragment) {
        String str;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Scene scene = Scene.LOGIN;
        Step stepAW = fragment.aW();
        int iLJJIIZI = NetworkHelper.LJJIIZI(fragment.aW());
        IntegratedUser integratedUser = this.e;
        if (integratedUser == null || (str = integratedUser.a) == null) {
            str = "";
        }
        SendCodeBySecUidOrTokenTransformer.Params params = new SendCodeBySecUidOrTokenTransformer.Params(scene, stepAW, iLJJIIZI, str, null, null, null, null);
        Pair<CommonRequestResponse, Long> pair = this.g.get(params.d);
        if (pair != null) {
            CommonRequestResponse first = pair.getFirst();
            int seconds = (int) TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - pair.getSecond().longValue());
            if (seconds < 60) {
                cl1(fragment, first, params, Integer.valueOf(60 - seconds), true);
                return;
            }
            this.g.remove(params.d);
        }
        Maybe maybeDoOnSuccess = NetworkHelper.LJJIIZ(fragment, params).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS242S0300000_19(this, fragment, params, 5), 41));
        final ALambdaS492S0200000_19 aLambdaS492S0200000_19 = new ALambdaS492S0200000_19(this, fragment, 17);
        maybeDoOnSuccess.LJIIJ(new Predicate(aLambdaS492S0200000_19) { // from class: X.0VCh
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS492S0200000_19, "function");
                this.a = aLambdaS492S0200000_19;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).LJIIL();
    }

    public static void dl1(BaseAccountLoginFragment fragment, JSONObject jSONObject, HashMap mobParams) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        AccountIntegratedMobUtils.LJII(fragment, jSONObject, mobParams);
    }

    public final boolean Yk1(BaseAccountLoginFragment fragment, HashMap<String, String> map, HashMap<String, String> map2) {
        int i;
        ShareInfo shareInfo;
        MutableLiveData<Boolean> mutableLiveData;
        DouyinOpenViewModel douyinOpenViewModel;
        MutableLiveData<Boolean> mutableLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (this.d == null) {
            DouyinOpenViewModel douyinOpenViewModel2 = (DouyinOpenViewModel) ViewModelProviders.of(fragment).get(DouyinOpenViewModel.class);
            FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            DouyinOpenViewModel.Yk1(douyinOpenViewModel2, fragmentActivityRequireActivity, fragment);
            this.d = douyinOpenViewModel2;
        }
        DouyinOpenViewModel douyinOpenViewModel3 = this.d;
        if (douyinOpenViewModel3 != null && (mutableLiveData = douyinOpenViewModel3.d) != null && !mutableLiveData.hasObservers() && (douyinOpenViewModel = this.d) != null && (mutableLiveData2 = douyinOpenViewModel.d) != null) {
            mutableLiveData2.observe(fragment, new C507290JoC(new ALambdaS903S0100000_19(this, 87)));
        }
        DouyinOpenViewModel douyinOpenViewModel4 = this.d;
        if (douyinOpenViewModel4 != null) {
            IntegratedUser integratedUser = this.e;
            if (integratedUser != null && (shareInfo = integratedUser.e) != null) {
                i = shareInfo.a;
            } else {
                i = 0;
            }
            douyinOpenViewModel4.g = i;
            C0VKZ c0vkz = douyinOpenViewModel4.a;
            if (c0vkz == null) {
                Intrinsics.throwUninitializedPropertyAccessException("openApi");
                c0vkz = null;
            }
            c0vkz.LIZIZ = i;
        }
        DouyinOpenViewModel douyinOpenViewModel5 = this.d;
        if (douyinOpenViewModel5 == null) {
            return false;
        }
        return douyinOpenViewModel5.bl1("share_login_aweme", false, false, map, map2, new ALambdaS903S0100000_19(this, 88));
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void al1(com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment r21, com.ss.android.ugc.aweme.account.business.integration.bean.IntegratedUser r22, X.C778530UZc r23, java.util.HashMap<java.lang.String, java.lang.String> r24) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.integration.IntegratedLoginViewModel.al1(com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.integration.bean.IntegratedUser, X.0UZc, java.util.HashMap):void");
    }

    public final void cl1(BaseAccountLoginFragment fragment, CommonRequestResponse response, SendCodeBySecUidOrTokenTransformer.Params params, Integer num, boolean z) {
        Object objClone;
        Bundle bundle;
        int iOptInt;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(params, "params");
        String strOptString = response.data.optString("mobile_ticket", "");
        String phoneNum = response.data.optString("mobile", "");
        String logId = response.data.optString("log_id", "");
        if (SmsLoginOpt.LIZ()) {
            Intrinsics.checkNotNull(logId);
            Intrinsics.checkNotNull(phoneNum);
            Intrinsics.checkNotNullParameter(logId, "logId");
            Intrinsics.checkNotNullParameter(phoneNum, "phoneNum");
            C0V1H.LIZIZ.put(logId, phoneNum);
        }
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            arguments.remove("switch_from_method");
        }
        Bundle arguments2 = fragment.getArguments();
        if (arguments2 != null) {
            arguments2.remove("switch_from_method_next_step");
        }
        ILiveSplitEnterRoomUtils.Utils utils = ILiveSplitEnterRoomUtils.Utils.INSTANCE;
        if (utils.isNotNullOrEmpty(phoneNum) && utils.isNotNullOrEmpty(strOptString)) {
            Bundle arguments3 = fragment.getArguments();
            if (arguments3 != null) {
                objClone = arguments3.clone();
            } else {
                objClone = null;
            }
            if (!(objClone instanceof Bundle) || (bundle = (Bundle) objClone) == null) {
                bundle = new Bundle();
            }
            FragmentBundleDataDelegateKt.put(bundle, "integrated_mobile", phoneNum);
            bundle.putParcelable("integrated_params", params);
            FragmentBundleDataDelegateKt.put(bundle, "account_source", AccountIntegratedMobUtils.LIZ(this.e));
            if (num != null) {
                iOptInt = num.intValue();
            } else {
                iOptInt = response.data.optInt("retry_time", 60);
            }
            FragmentBundleDataDelegateKt.put(bundle, "countdown_interval", Integer.valueOf(iOptInt));
            C0V5I.LJII(fragment, Step.PHONE_SMS_INPUT_SMS, Boolean.FALSE, null, bundle);
            if (!z) {
                this.g.put(params.d, new Pair<>(response, Long.valueOf(System.currentTimeMillis())));
                return;
            }
            return;
        }
        bl1(fragment);
    }
}
