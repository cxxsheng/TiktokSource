package com.ss.android.ugc.aweme.account.business.login.loginpriority;

import X.C0VCP;
import X.C0X1W;
import Y.AContinuationS71S0400000_19;
import android.content.Intent;
import android.os.Bundle;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnv2;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvFragmentConfig;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedMobUtils;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS14S0410000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class TrustEnvLoginMethod extends PriorityBaseLoginMethod {
    public TrustedEnvFragmentConfig LJ;
    public ArrayList<TrustedEnvFragmentConfig> LJFF;
    public Integer LJI;
    public final Step LJII;

    @Override // com.ss.android.ugc.aweme.account.business.login.loginpriority.PriorityBaseLoginMethod
    public final Step LIZJ() {
        return this.LJII;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrustEnvLoginMethod(BaseDYLoginActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LJII = Step.TRUSTED_ENV_LOGIN;
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.loginpriority.PriorityBaseLoginMethod
    public final void LJIIIZ(Bundle bundle) {
        Intent intent;
        if (bundle == null && ((intent = this.LIZ.getIntent()) == null || (bundle = intent.getExtras()) == null)) {
            bundle = new Bundle();
        }
        bundle.putParcelable("trusted_env_page_config", this.LJ);
        ArrayList<TrustedEnvFragmentConfig> arrayList = this.LJFF;
        if (arrayList != null) {
            bundle.putParcelableArrayList("trusted_env_page_configs", arrayList);
        }
        Integer num = this.LJI;
        if (num != null) {
            bundle.putInt("trusted_env_page_configs_available_count", num.intValue());
        }
        super.LJIIIZ(bundle);
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.loginpriority.PriorityBaseLoginMethod
    public final void LJIIIIZZ(BaseAccountLoginFragment baseAccountLoginFragment, DowngradeType downgradeType, Bundle bundle) {
        Bundle bundle2;
        Intrinsics.checkNotNullParameter(downgradeType, "downgradeType");
        if (baseAccountLoginFragment == null || (bundle2 = baseAccountLoginFragment.getArguments()) == null) {
            bundle2 = new Bundle();
        }
        bundle2.putParcelable("trusted_env_page_config", this.LJ);
        ArrayList<TrustedEnvFragmentConfig> arrayList = this.LJFF;
        if (arrayList != null) {
            bundle2.putParcelableArrayList("trusted_env_page_configs", arrayList);
        }
        Integer num = this.LJI;
        if (num != null) {
            bundle2.putInt("trusted_env_page_configs_available_count", num.intValue());
        }
        super.LJIIIIZZ(baseAccountLoginFragment, downgradeType, bundle2);
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.loginpriority.PriorityBaseLoginMethod
    public final void LJ(BaseAccountLoginFragment baseAccountLoginFragment, boolean z, DowngradeType downgradeType, Bundle bundle) {
        Object owner;
        List listEmptyList;
        boolean z2;
        ArrayList<String> stringArrayList;
        Intrinsics.checkNotNullParameter(downgradeType, "downgradeType");
        if (baseAccountLoginFragment == null) {
            owner = this.LIZ;
        } else {
            owner = baseAccountLoginFragment;
        }
        C0X1W.LIZJ(this.LIZ.w4());
        Bundle extras = this.LIZ.getIntent().getExtras();
        if (extras == null || (stringArrayList = extras.getStringArrayList("trust_user_filter_list")) == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(stringArrayList)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Bundle extras2 = this.LIZ.getIntent().getExtras();
        boolean z3 = false;
        if (extras2 != null) {
            z2 = extras2.getBoolean("show_multi_trust_user_page", false);
        } else {
            z2 = false;
        }
        AccountIntegratedMobUtils.LJIILJJIL(new C0VCP("TrustEnvLoginMethod", "start", LIZLLL(), listEmptyList.size(), (Integer) null, 0, false, ReportExperiment.MASK_REPORT));
        if (z2) {
            z3 = true;
        }
        boolean zLIZLLL = LIZLLL();
        ALambdaS14S0410000_19 aLambdaS14S0410000_19 = new ALambdaS14S0410000_19(this, baseAccountLoginFragment, z, downgradeType, bundle, 1);
        Intrinsics.checkNotNullParameter(owner, "owner");
        TrustedEnv2.LIZIZ = zLIZLLL;
        TrustedEnv2.LIZ = z3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showMultiTrustUserPage is ");
        sb.append(z3);
        AccountLog.LIZJ("TrustedEnv2", StringBuilderCache.release(sb));
        LoginMethodManager.LJFF(Task.UI_THREAD_EXECUTOR).continueWith(new AContinuationS71S0400000_19(owner, listEmptyList, null, aLambdaS14S0410000_19, 1), Task.UI_THREAD_EXECUTOR);
    }
}
