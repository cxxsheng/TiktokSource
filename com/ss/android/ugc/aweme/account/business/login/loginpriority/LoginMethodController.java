package com.ss.android.ugc.aweme.account.business.login.loginpriority;

import X.C798310VDe;
import X.C798350VDi;
import X.C798450VDs;
import X.C798460VDt;
import android.content.Intent;
import android.os.Bundle;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity;
import com.ss.android.ugc.aweme.account.business.login.loginpriority.DowngradeType;
import com.ss.android.ugc.aweme.account.experiment.AccountMultiTrustUserWhenLoginNewUiExperiment;
import com.ss.android.ugc.aweme.account.experiment.LoginMethodConfig;
import com.ss.android.ugc.aweme.account.experiment.LoginPriorityInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LoginMethodController {
    public static final Map<String, LoginPriorityInfo> LJIIIZ;
    public final BaseDYLoginActivity LIZ;
    public final IntegratedLoginMethod LIZIZ;
    public final TrustEnvLoginMethod LIZJ;
    public final PhoneOneKeyLoginMethod LIZLLL;
    public final C798310VDe LJ;
    public final C798450VDs LJFF;
    public final C798350VDi LJI;
    public final Map<Step, PriorityBaseLoginMethod> LJII;
    public final Lazy LJIIIIZZ;

    static {
        LoginPriorityInfo loginPriorityInfo = new LoginPriorityInfo();
        loginPriorityInfo.setFirstShowPanel("trust_env");
        LoginMethodConfig loginMethodConfig = new LoginMethodConfig();
        loginMethodConfig.setName("trust_env");
        loginMethodConfig.setFail("phone_sms");
        loginMethodConfig.setManual("phone_sms");
        loginPriorityInfo.setLoginMethodList(CollectionsKt__CollectionsJVMKt.listOf(loginMethodConfig));
        LJIIIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("switch_account", loginPriorityInfo));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0VDe] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0VDs] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0VDi] */
    public LoginMethodController(final BaseDYLoginActivity activity) {
        LoginPriorityInfo loginPriorityInfo;
        List<LoginMethodConfig> loginMethodList;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = new IntegratedLoginMethod(activity);
        this.LIZJ = new TrustEnvLoginMethod(activity);
        this.LIZLLL = new PhoneOneKeyLoginMethod(activity);
        this.LJ = new PriorityBaseLoginMethod(activity) { // from class: X.0VDe
            public final Step LJ;

            @Override // com.ss.android.ugc.aweme.account.business.login.loginpriority.PriorityBaseLoginMethod
            public final boolean LIZ() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.account.business.login.loginpriority.PriorityBaseLoginMethod
            public final Step LIZJ() {
                return this.LJ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(activity);
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.LJ = Step.PHONE_SMS_LOGIN;
            }

            @Override // com.ss.android.ugc.aweme.account.business.login.loginpriority.PriorityBaseLoginMethod
            public final void LJIIIZ(Bundle bundle) {
                Intent intent;
                if (bundle == null && ((intent = this.LIZ.getIntent()) == null || (bundle = intent.getExtras()) == null)) {
                    bundle = new Bundle();
                }
                bundle.putSerializable("auto_fill_phone_number", Boolean.TRUE);
                super.LJIIIZ(bundle);
            }

            @Override // com.ss.android.ugc.aweme.account.business.login.loginpriority.PriorityBaseLoginMethod
            public final void LJ(BaseAccountLoginFragment baseAccountLoginFragment, boolean z, DowngradeType downgradeType, Bundle bundle) {
                C798340VDh c798340VDh;
                Intrinsics.checkNotNullParameter(downgradeType, "downgradeType");
                if (downgradeType == DowngradeType.MANUAL_DOWNGRADE) {
                    C798300VDd c798300VDd = C798360VDj.LIZ;
                    String str = c798300VDd.LJIIIZ;
                    c798300VDd.LIZ();
                    if (c798300VDd.LIZIZ) {
                        c798300VDd.LJIIJ = str;
                    }
                }
                C798300VDd c798300VDd2 = C798360VDj.LIZ;
                if (c798300VDd2.LIZIZ && (c798340VDh = c798300VDd2.LJI) != null) {
                    c798340VDh.LIZ = System.currentTimeMillis() - c798300VDd2.LIZ;
                }
                super.LJ(baseAccountLoginFragment, z, downgradeType, bundle);
            }
        };
        this.LJFF = new PriorityBaseLoginMethod(activity) { // from class: X.0VDs
            public final Step LJ;

            @Override // com.ss.android.ugc.aweme.account.business.login.loginpriority.PriorityBaseLoginMethod
            public final boolean LIZ() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.account.business.login.loginpriority.PriorityBaseLoginMethod
            public final Step LIZJ() {
                return this.LJ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(activity);
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.LJ = Step.PHONE_PASSWORD_LOGIN;
            }
        };
        this.LJI = new PriorityBaseLoginMethod(activity) { // from class: X.0VDi
            public final Step LJ;

            @Override // com.ss.android.ugc.aweme.account.business.login.loginpriority.PriorityBaseLoginMethod
            public final Step LIZJ() {
                return this.LJ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                Step step;
                super(activity);
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (C799130VGi.LIZIZ() && C799130VGi.LIZ()) {
                    step = Step.EMAIL_SMS_LOGIN;
                } else {
                    step = Step.EMAIL_PASSWORD_LOGIN;
                }
                this.LJ = step;
            }
        };
        this.LJII = new LinkedHashMap();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 137));
        this.LJIIIIZZ = lazy;
        if (AccountMultiTrustUserWhenLoginNewUiExperiment.LIZ() || (loginPriorityInfo = LJIIIZ.get(lazy.getValue())) == null || (loginMethodList = loginPriorityInfo.getLoginMethodList()) == null) {
            loginMethodList = C798460VDt.LIZLLL;
            if (loginMethodList != null) {
            }
            this.LJII.put(Step.INTEGRATED_LOGIN, this.LIZIZ);
            this.LJII.put(Step.TRUSTED_ENV_LOGIN, this.LIZJ);
            this.LJII.put(Step.ONE_KEY_LOGIN, this.LIZLLL);
            this.LJII.put(Step.PHONE_SMS_LOGIN, this.LJ);
            this.LJII.put(Step.PHONE_PASSWORD_LOGIN, this.LJFF);
            this.LJII.put(Step.EMAIL_PASSWORD_LOGIN, this.LJI);
        }
        for (LoginMethodConfig loginMethodConfig : loginMethodList) {
            String name = loginMethodConfig.getName();
            if (name != null) {
                int iHashCode = name.hashCode();
                if (iHashCode != -1123389643) {
                    if (iHashCode != 1766722182) {
                        if (iHashCode == 1981424745 && name.equals("combine_login")) {
                            LIZIZ(loginMethodConfig, this.LIZIZ);
                        }
                    } else if (name.equals("trust_env")) {
                        LIZIZ(loginMethodConfig, this.LIZJ);
                    }
                } else if (name.equals("phone_one_key")) {
                    LIZIZ(loginMethodConfig, this.LIZLLL);
                }
            }
        }
        this.LJII.put(Step.INTEGRATED_LOGIN, this.LIZIZ);
        this.LJII.put(Step.TRUSTED_ENV_LOGIN, this.LIZJ);
        this.LJII.put(Step.ONE_KEY_LOGIN, this.LIZLLL);
        this.LJII.put(Step.PHONE_SMS_LOGIN, this.LJ);
        this.LJII.put(Step.PHONE_PASSWORD_LOGIN, this.LJFF);
        this.LJII.put(Step.EMAIL_PASSWORD_LOGIN, this.LJI);
    }

    public static void LIZIZ(LoginMethodConfig loginMethodConfig, PriorityBaseLoginMethod priorityBaseLoginMethod) {
        LoginPriorityInfo loginPriorityInfo = C798460VDt.LIZ;
        String fail = loginMethodConfig.getFail();
        String str = "";
        if (fail == null) {
            fail = "";
        }
        Step stepLIZ = C798460VDt.LIZ(fail);
        priorityBaseLoginMethod.getClass();
        Intrinsics.checkNotNullParameter(stepLIZ, "<set-?>");
        priorityBaseLoginMethod.LIZIZ = stepLIZ;
        String manual = loginMethodConfig.getManual();
        if (manual != null) {
            str = manual;
        }
        Step stepLIZ2 = C798460VDt.LIZ(str);
        Intrinsics.checkNotNullParameter(stepLIZ2, "<set-?>");
        priorityBaseLoginMethod.LIZJ = stepLIZ2;
    }

    public final void LIZ(Step step, BaseAccountLoginFragment fragment) {
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        PriorityBaseLoginMethod priorityBaseLoginMethod = (PriorityBaseLoginMethod) ((LinkedHashMap) this.LJII).get(step);
        if (priorityBaseLoginMethod != null) {
            priorityBaseLoginMethod.LJI();
        }
        PriorityBaseLoginMethod priorityBaseLoginMethod2 = (PriorityBaseLoginMethod) ((LinkedHashMap) this.LJII).get(step);
        if (priorityBaseLoginMethod2 != null) {
            priorityBaseLoginMethod2.LIZIZ(fragment, false, DowngradeType.FAIL_DOWNGRADE, null);
        }
    }
}
