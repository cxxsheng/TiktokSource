package com.ss.android.ugc.aweme.account.business.login.loginpriority;

import X.C0V1Q;
import X.C0V8Q;
import X.C0VBC;
import X.C0VEJ;
import X.C0VEN;
import X.C0X1W;
import X.C797950VBu;
import X.C798300VDd;
import X.C798330VDg;
import X.C798360VDj;
import X.C800460VLl;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.platform.onekey.NetworkTypeHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity;
import com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneService;
import com.ss.android.ugc.aweme.account.experiment.AccountMultiTrustUserWhenLoginNewUiExperiment;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS14S0410000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PhoneOneKeyLoginMethod extends PriorityBaseLoginMethod {
    public final Step LJ;
    public OneLoginPhoneBean LJFF;
    public C0VBC LJI;

    @Override // com.ss.android.ugc.aweme.account.business.login.loginpriority.PriorityBaseLoginMethod
    public final Step LIZJ() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.loginpriority.PriorityBaseLoginMethod
    public final void LJI() {
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        BaseDYLoginActivity baseDYLoginActivity = this.LIZ;
        DuxToastV2.makeShowSystemToast$default(duxToastV2, baseDYLoginActivity, baseDYLoginActivity.getString(R.string.__res_0x7f1101c3), null, null, 0, false, null, false, 252, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneOneKeyLoginMethod(BaseDYLoginActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LJ = Step.ONE_KEY_LOGIN;
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.loginpriority.PriorityBaseLoginMethod
    public final void LJIIIZ(Bundle bundle) {
        Intent intent;
        if (bundle == null && ((intent = this.LIZ.getIntent()) == null || (bundle = intent.getExtras()) == null)) {
            bundle = new Bundle();
        }
        bundle.putSerializable("one_key_phone_info", this.LJFF);
        super.LJIIIZ(bundle);
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.loginpriority.PriorityBaseLoginMethod
    public final void LJIIIIZZ(BaseAccountLoginFragment baseAccountLoginFragment, DowngradeType downgradeType, Bundle bundle) {
        Bundle bundle2;
        Intrinsics.checkNotNullParameter(downgradeType, "downgradeType");
        if (baseAccountLoginFragment == null || (bundle2 = baseAccountLoginFragment.getArguments()) == null) {
            bundle2 = new Bundle();
        }
        bundle2.putSerializable("one_key_phone_info", this.LJFF);
        super.LJIIIIZZ(baseAccountLoginFragment, downgradeType, bundle2);
    }

    /* JADX WARN: Type inference failed for: r0v38, types: [X.0VBC] */
    @Override // com.ss.android.ugc.aweme.account.business.login.loginpriority.PriorityBaseLoginMethod
    public final void LJ(BaseAccountLoginFragment baseAccountLoginFragment, boolean z, DowngradeType downgradeType, Bundle bundle) {
        boolean z2;
        boolean z3;
        boolean z4;
        C798330VDg c798330VDg;
        C798330VDg c798330VDg2;
        Bundle arguments;
        C798330VDg c798330VDg3;
        Intrinsics.checkNotNullParameter(downgradeType, "downgradeType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isMobileEabled is ");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isMobileEabled, isMobileEabled is ");
        int iLJII = C800460VLl.LJIIJJI().LJII();
        if (iLJII != 1 && iLJII != 3) {
            z2 = false;
        } else {
            z2 = true;
        }
        sb2.append(z2);
        AccountLog.LIZJ("OneKeyLoginUtils", StringBuilderCache.release(sb2));
        int iLJII2 = C800460VLl.LJIIJJI().LJII();
        if (iLJII2 != 1 && iLJII2 != 3) {
            z3 = false;
        } else {
            z3 = true;
        }
        sb.append(z3);
        sb.append(", isNetworkEnabled is ");
        String strLIZJ = NetworkTypeHelper.LIZJ(NetworkTypeHelper.LJ(AppContextManager.INSTANCE.getApplicationContext()));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("isNetworkEnabled, carrierNetType is ");
        sb3.append(strLIZJ);
        AccountLog.LIZJ("OneKeyLoginUtils", StringBuilderCache.release(sb3));
        if (strLIZJ.length() != 0 && !Intrinsics.areEqual(strLIZJ, "2g") && !Intrinsics.areEqual(strLIZJ, "3g")) {
            z4 = true;
        } else {
            z4 = false;
        }
        sb.append(z4);
        AccountLog.LIZJ("OneKeyLoginUtils", StringBuilderCache.release(sb));
        if (!C0VEN.LIZIZ.LJI()) {
            AccountLog.LIZJ("OneKeyLoginUtils", "switch disabled.");
        } else if (!LIZLLL() || !AccountMultiTrustUserWhenLoginNewUiExperiment.LIZ()) {
            if (downgradeType == DowngradeType.MANUAL_DOWNGRADE) {
                C798300VDd c798300VDd = C798360VDj.LIZ;
                String str = c798300VDd.LJIIIZ;
                c798300VDd.LIZ();
                if (c798300VDd.LIZIZ) {
                    c798300VDd.LJIIJ = str;
                }
            }
            C798300VDd c798300VDd2 = C798360VDj.LIZ;
            if (c798300VDd2.LIZIZ && (c798330VDg3 = c798300VDd2.LJFF) != null) {
                c798330VDg3.LIZ = System.currentTimeMillis() - c798300VDd2.LIZ;
            }
            if (baseAccountLoginFragment != null && (arguments = baseAccountLoginFragment.getArguments()) != null) {
                arguments.putBoolean("one_key_try_get_phone", true);
            }
            final ALambdaS14S0410000_19 aLambdaS14S0410000_19 = new ALambdaS14S0410000_19(this, baseAccountLoginFragment, z, downgradeType, bundle, 0);
            Lazy<PrefetchPhoneService> lazy = PrefetchPhoneService.LJII;
            if (!C0VEJ.LIZ().LJ()) {
                if (c798300VDd2.LIZIZ && (c798330VDg2 = c798300VDd2.LJFF) != null) {
                    c798330VDg2.LIZLLL = 0;
                }
                C797950VBu c797950VBu = C798360VDj.LIZIZ;
                if (c797950VBu.LIZJ) {
                    c797950VBu.LJIIJ = false;
                }
                this.LJI = new C0V1Q() { // from class: X.0VBC
                    @Override // X.C0V1Q
                    public final void LIZ(Object obj, C0V1C c0v1c) {
                        OneLoginPhoneBean oneLoginPhoneBean = (OneLoginPhoneBean) obj;
                        if (oneLoginPhoneBean != null) {
                            Lazy<PrefetchPhoneService> lazy2 = PrefetchPhoneService.LJII;
                            C0VEJ.LIZ().LJFF(oneLoginPhoneBean, "OneKeyLoginGuide", 0);
                            PrefetchPhoneService prefetchPhoneServiceLIZ = C0VEJ.LIZ();
                            String strLIZIZ = C0VEJ.LIZIZ("OneKeyLoginGuide");
                            prefetchPhoneServiceLIZ.getClass();
                            PrefetchPhoneService.LJI(0, 0, strLIZIZ, "");
                        }
                        aLambdaS14S0410000_19.invoke(oneLoginPhoneBean);
                    }
                };
                C0X1W.LIZJ(this.LIZ.w4());
                C0V8Q.LIZ().LIZLLL(this.LJI);
                return;
            }
            if (c798300VDd2.LIZIZ && (c798330VDg = c798300VDd2.LJFF) != null) {
                c798330VDg.LIZLLL = 1;
            }
            C797950VBu c797950VBu2 = C798360VDj.LIZIZ;
            if (c797950VBu2.LIZJ) {
                c797950VBu2.LJIIJ = true;
            }
            aLambdaS14S0410000_19.invoke(C0VEJ.LIZ().LIZLLL.LIZ);
            return;
        }
        LIZIZ(baseAccountLoginFragment, z, downgradeType, bundle);
    }
}
