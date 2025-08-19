package kotlin.jvm.internal;

import X.C1295300jhd;
import X.C1304160jvv;
import X.C1308860k3V;
import X.C1309020k3l;
import X.C1313650kBE;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.more.TeenMoreBehaviorFactory;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public class ALambdaS7S0111000_28 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S0111000_28 aLambdaS7S0111000_28, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f111e3b).show();
            ((C1313650kBE) aLambdaS7S0111000_28.l0).vV();
            HashMap map = new HashMap();
            if (aLambdaS7S0111000_28.z1) {
                map.put("entrance", "weekend");
            } else {
                map.put("entrance", "weekday");
            }
            map.put("time_limit", String.valueOf(aLambdaS7S0111000_28.i2));
            map.put("is_teen_mode", ProfileManager.VERSION);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_time_limit_adjust_result", map, "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockGuardianSetTimeFragment", "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockGuardianSetTimeFragment$onTimeSelect$1", "invoke", "(Z)V", "0");
        } else {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f111e34).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S0111000_28 aLambdaS7S0111000_28, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MutableLiveData<Boolean> mutableLiveData = C1308860k3V.LIZ;
        C1308860k3V.LIZIZ(!aLambdaS7S0111000_28.z1);
        TeenMoreBehaviorFactory teenMoreBehaviorFactory = (TeenMoreBehaviorFactory) aLambdaS7S0111000_28.l0;
        int i = aLambdaS7S0111000_28.i2;
        teenMoreBehaviorFactory.getClass();
        TeenMoreBehaviorFactory.LJ(i);
        if (C1295300jhd.LIZ()) {
            if (UiExtKt.LJI().getResources().getConfiguration().orientation == 2) {
                z = true;
            } else {
                z = false;
            }
            boolean zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
            boolean z2 = !aLambdaS7S0111000_28.z1;
            C1309020k3l c1309020k3l = ((TeenMoreBehaviorFactory) aLambdaS7S0111000_28.l0).LIZIZ;
            C1304160jvv.LIZ(c1309020k3l.LIZIZ, c1309020k3l.LIZLLL, "long_press", z2, z, zIsTeenModeON);
        }
        ((TeenMoreBehaviorFactory) aLambdaS7S0111000_28.l0).LIZ.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0111000_28(C1313650kBE c1313650kBE, boolean z, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c1313650kBE;
        this.z1 = z;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0111000_28(boolean z, TeenMoreBehaviorFactory teenMoreBehaviorFactory, int i, int i2) {
        super(1);
        this.$t = i2;
        this.z1 = z;
        this.l0 = teenMoreBehaviorFactory;
        this.i2 = i;
    }
}
