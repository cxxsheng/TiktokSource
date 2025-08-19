package com.ss.android.ugc.aweme.account.business.login.loginpriority;

import X.C0VCP;
import X.C0X1W;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.AccountIntegratedLoginOpt;
import com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginAnimationOptExp;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedMobUtils;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes13.dex */
public final class IntegratedLoginMethod extends PriorityBaseLoginMethod {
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
    public IntegratedLoginMethod(BaseDYLoginActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LJ = Step.INTEGRATED_LOGIN;
    }

    /* JADX WARN: Type inference failed for: r1v15, types: [T, kotlinx.coroutines.Deferred] */
    /* JADX WARN: Type inference failed for: r1v16, types: [T, kotlinx.coroutines.Deferred] */
    @Override // com.ss.android.ugc.aweme.account.business.login.loginpriority.PriorityBaseLoginMethod
    public final void LJ(BaseAccountLoginFragment baseAccountLoginFragment, boolean z, DowngradeType downgradeType, Bundle bundle) {
        LifecycleOwner lifecycleOwner;
        List listEmptyList;
        ArrayList<String> stringArrayList;
        Intrinsics.checkNotNullParameter(downgradeType, "downgradeType");
        AccountLog.LIZIZ("IntegratedLoginMethod show");
        if (baseAccountLoginFragment == null) {
            lifecycleOwner = this.LIZ;
        } else {
            lifecycleOwner = baseAccountLoginFragment;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (!AccountIntegratedLoginOpt.LIZ()) {
            GlobalScope globalScope = GlobalScope.INSTANCE;
            objectRef.element = BuildersKt__Builders_commonKt.async$default(globalScope, null, null, new IntegratedLoginMethod$getTrustDataTask$1(this, lifecycleOwner, null), 3, null);
            objectRef2.element = BuildersKt__Builders_commonKt.async$default(globalScope, null, null, new IntegratedLoginMethod$getShareInfoTask$1(this, lifecycleOwner, null), 3, null);
        }
        if (!AccountLoginAnimationOptExp.LIZ() && !AccountIntegratedLoginOpt.LIZ()) {
            C0X1W.LIZJ(this.LIZ.w4());
        }
        boolean zLIZLLL = LIZLLL();
        Bundle extras = this.LIZ.getIntent().getExtras();
        if (extras == null || (stringArrayList = extras.getStringArrayList("trust_user_filter_list")) == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(stringArrayList)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        AccountIntegratedMobUtils.LJIILJJIL(new C0VCP("IntegratedLoginMethod", "start", zLIZLLL, listEmptyList.size(), (Integer) null, 0, false, ReportExperiment.MASK_REPORT));
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new IntegratedLoginMethod$show$1(objectRef, objectRef2, this, bundle, baseAccountLoginFragment, z, downgradeType, null), 3, null);
    }
}
