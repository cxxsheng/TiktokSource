package com.ss.android.ugc.aweme.recuser.core.model;

import X.AbstractC2063307vw;
import X.C18NZ;
import X.C192223101y;
import Y.AObjectS175S0100000_38;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.core.model.RecUserShareResponseDataSource;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;

/* loaded from: classes33.dex */
public final class RecUserShareResponseDataSource extends AbsRecUserDataSource {
    public static final C192223101y LJFF;
    public static final Map<String, Map<Integer, MutableLiveData<AbstractC2063307vw>>> LJI;
    public final AObjectS175S0100000_38 LJ = new AObjectS175S0100000_38(this, 197);

    /* JADX WARN: Type inference failed for: r1v0, types: [X.101y, java.lang.Object] */
    static {
        ?? r1 = new Object() { // from class: X.101y
        };
        LJFF = r1;
        LJI = new LinkedHashMap();
        new RecUserUserObserver(null, new RecUserShareResponseDataSource$Companion$recUserObserver$1(r1), new RecUserShareResponseDataSource$Companion$recUserObserver$2(r1), AFLambdaS396S0000000_38.get$arr$(464), AFLambdaS336S0000000_38.get$arr$(630), true, false, false, false, false, 960).LIZ();
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.102L
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "RecUserShareResponseDataSource";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (i != 2 && i != 3) {
                    return;
                }
                RecUserShareResponseDataSource.LJFF.getClass();
                ((LinkedHashMap) RecUserShareResponseDataSource.LJI).clear();
            }
        });
        ComplianceServiceProvider.businessService().addPersonalRecommendStatusListener(new C18NZ() { // from class: X.102M
            @Override // X.C18NZ
            public final void LJJLL(boolean z) {
                if (!z) {
                    RecUserShareResponseDataSource.LJFF.getClass();
                    ((LinkedHashMap) RecUserShareResponseDataSource.LJI).clear();
                }
            }
        });
    }
}
