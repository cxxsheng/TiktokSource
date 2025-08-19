package kotlin.jvm.internal;

import X.C0X1W;
import X.C798300VDd;
import X.C798330VDg;
import X.C798360VDj;
import android.os.Bundle;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.login.loginpriority.DowngradeType;
import com.ss.android.ugc.aweme.account.business.login.loginpriority.PhoneOneKeyLoginMethod;
import com.ss.android.ugc.aweme.account.business.login.loginpriority.TrustEnvLoginMethod;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvFragmentConfig;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes13.dex */
public class ALambdaS14S0410000_19 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S0410000_19 aLambdaS14S0410000_19, Object obj) {
        C798330VDg c798330VDg;
        OneLoginPhoneBean oneLoginPhoneBean = (OneLoginPhoneBean) obj;
        C798300VDd c798300VDd = C798360VDj.LIZ;
        if (c798300VDd.LIZIZ && (c798330VDg = c798300VDd.LJFF) != null) {
            c798330VDg.LIZIZ = (System.currentTimeMillis() - c798300VDd.LIZ) - c798330VDg.LIZ;
        }
        if (oneLoginPhoneBean == null) {
            ((PhoneOneKeyLoginMethod) aLambdaS14S0410000_19.l3).LIZIZ((BaseAccountLoginFragment) aLambdaS14S0410000_19.l2, aLambdaS14S0410000_19.z4, (DowngradeType) aLambdaS14S0410000_19.l1, (Bundle) aLambdaS14S0410000_19.l0);
        } else {
            PhoneOneKeyLoginMethod phoneOneKeyLoginMethod = (PhoneOneKeyLoginMethod) aLambdaS14S0410000_19.l3;
            phoneOneKeyLoginMethod.LJFF = oneLoginPhoneBean;
            phoneOneKeyLoginMethod.LJII((BaseAccountLoginFragment) aLambdaS14S0410000_19.l2, aLambdaS14S0410000_19.z4, (DowngradeType) aLambdaS14S0410000_19.l1, (Bundle) aLambdaS14S0410000_19.l0);
        }
        C0X1W.LIZ(((PhoneOneKeyLoginMethod) aLambdaS14S0410000_19.l3).LIZ.w4());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S0410000_19 aLambdaS14S0410000_19, Object obj) {
        TrustedEnvFragmentConfig trustedEnvFragmentConfig;
        int iValueOf;
        Bundle bundle = (Bundle) obj;
        TrustEnvLoginMethod trustEnvLoginMethod = (TrustEnvLoginMethod) aLambdaS14S0410000_19.l3;
        ArrayList<TrustedEnvFragmentConfig> parcelableArrayList = null;
        if (bundle != null) {
            trustedEnvFragmentConfig = (TrustedEnvFragmentConfig) bundle.getParcelable("trusted_env_page_config");
        } else {
            trustedEnvFragmentConfig = null;
        }
        trustEnvLoginMethod.LJ = trustedEnvFragmentConfig;
        TrustEnvLoginMethod trustEnvLoginMethod2 = (TrustEnvLoginMethod) aLambdaS14S0410000_19.l3;
        if (bundle != null) {
            parcelableArrayList = bundle.getParcelableArrayList("trusted_env_page_configs");
        }
        trustEnvLoginMethod2.LJFF = parcelableArrayList;
        TrustEnvLoginMethod trustEnvLoginMethod3 = (TrustEnvLoginMethod) aLambdaS14S0410000_19.l3;
        if (bundle != null) {
            iValueOf = Integer.valueOf(bundle.getInt("trusted_env_page_configs_available_count", 1));
        } else {
            iValueOf = 1;
        }
        trustEnvLoginMethod3.LJI = iValueOf;
        TrustEnvLoginMethod trustEnvLoginMethod4 = (TrustEnvLoginMethod) aLambdaS14S0410000_19.l3;
        if (trustEnvLoginMethod4.LJ != null) {
            trustEnvLoginMethod4.LJII((BaseAccountLoginFragment) aLambdaS14S0410000_19.l2, aLambdaS14S0410000_19.z4, (DowngradeType) aLambdaS14S0410000_19.l1, (Bundle) aLambdaS14S0410000_19.l0);
        } else {
            trustEnvLoginMethod4.LIZIZ((BaseAccountLoginFragment) aLambdaS14S0410000_19.l2, aLambdaS14S0410000_19.z4, (DowngradeType) aLambdaS14S0410000_19.l1, (Bundle) aLambdaS14S0410000_19.l0);
        }
        C0X1W.LIZ(((TrustEnvLoginMethod) aLambdaS14S0410000_19.l3).LIZ.w4());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S0410000_19(PhoneOneKeyLoginMethod phoneOneKeyLoginMethod, BaseAccountLoginFragment baseAccountLoginFragment, boolean z, DowngradeType downgradeType, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.l3 = phoneOneKeyLoginMethod;
        this.l2 = baseAccountLoginFragment;
        this.z4 = z;
        this.l1 = downgradeType;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S0410000_19(TrustEnvLoginMethod trustEnvLoginMethod, BaseAccountLoginFragment baseAccountLoginFragment, boolean z, DowngradeType downgradeType, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.l3 = trustEnvLoginMethod;
        this.l2 = baseAccountLoginFragment;
        this.z4 = z;
        this.l1 = downgradeType;
        this.l0 = bundle;
    }
}
