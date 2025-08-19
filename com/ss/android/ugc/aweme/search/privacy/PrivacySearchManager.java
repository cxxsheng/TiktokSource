package com.ss.android.ugc.aweme.search.privacy;

import X.C0FRV;
import Y.AConsumerS98S0100000_10;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS61S1000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class PrivacySearchManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(255));

    @JvmStatic
    public static final boolean LIZIZ() {
        return Intrinsics.areEqual(LIZ(), "on");
    }

    @JvmStatic
    public static final String LIZ() {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() || ComplianceServiceProvider.businessService().isGuestMode()) {
            return "off";
        }
        Lazy lazy = LIZ;
        if (!((Keva) lazy.getValue()).contains("privacy_search_state")) {
            return "off";
        }
        String string = ((Keva) lazy.getValue()).getString("privacy_search_state", "off");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @JvmStatic
    public static final void LIZJ(String state) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(state, "state");
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.search.privacy.PrivacySearchManager$switchPrivacySearchState$provider$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            };
            IPrivacySettingApi.LIZ.getClass();
            try {
                objCreateFailure = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(bDNetworkTagContextProviderAdapter).second;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.pri.ipr2", "popri4set", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = "";
            }
            String str = (String) objCreateFailure;
            IPrivacySettingApi iPrivacySettingApi = C0FRV.LIZIZ;
            Intrinsics.checkNotNull(str);
            iPrivacySettingApi.postPrivacySetting(str, 60, state).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS98S0100000_10((Function1) new ALambdaS61S1000000_10(state, 3), 13), new AConsumerS98S0100000_10((Function1) AFLambdaS353S0000000_1.get$arr$(388), 13));
        }
    }
}
