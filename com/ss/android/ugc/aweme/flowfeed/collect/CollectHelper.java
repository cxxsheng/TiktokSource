package com.ss.android.ugc.aweme.flowfeed.collect;

import X.C0VSS;
import X.C1066350dkM;
import X.C16EO;
import X.InterfaceC1067450dm8;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class CollectHelper {
    public final Context LIZ;
    public final String LIZIZ;
    public Aweme LIZJ;

    public static final class a implements AccountProxyService.OnLoginCallback {
        public final /* synthetic */ Aweme b;
        public final /* synthetic */ Function0<Unit> c;

        public a(Aweme aweme, Function0<Unit> function0) {
            this.b = aweme;
            this.c = function0;
        }

        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
        public final /* synthetic */ void onResultCancelled(Bundle bundle) {
            AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
        }

        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
        public final void onResultOK() {
            CollectHelper.this.LIZ(this.b, this.c);
        }
    }

    public CollectHelper(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = str;
    }

    public void sendCollectEvent(InterfaceC1067450dm8 interfaceC1067450dm8, Map<String, String> map) {
        Aweme aweme = this.LIZJ;
        String str = this.LIZIZ;
        if (str == null) {
            str = "";
        }
        C1066350dkM.LIZ(true, aweme, str, interfaceC1067450dm8, map);
    }

    public final void LIZ(Aweme aweme, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(block, "block");
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            return;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            ComplianceServiceProvider.businessService().showExitGuestModeDialog(this.LIZ);
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            String aid = aweme.getAid();
            String str = "";
            if (aid == null) {
                aid = "";
            }
            Context context = this.LIZ;
            String str2 = this.LIZIZ;
            if (str2 != null) {
                str = str2;
            }
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("group_id", aid);
            c0vss.LIZ.putString("log_pb", C16EO.LJIJ(aid));
            AccountProxyService.showLogin(context, str, "click_favorite_video", c0vss.LIZ, new a(aweme, block));
            return;
        }
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            DmtToast.makeNeutralToast(this.LIZ, R.string.__res_0x7f1188c6).show();
        } else if (CommonAdDataBaseUtils.LJJIL(aweme)) {
            DmtToast.makeNegativeToast(this.LIZ, R.string.__res_0x7f110288).show();
        } else {
            block.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendCollectEvent$default(CollectHelper collectHelper, InterfaceC1067450dm8 interfaceC1067450dm8, Map map, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                interfaceC1067450dm8 = null;
            }
            if ((i & 2) != 0) {
                map = null;
            }
            collectHelper.sendCollectEvent(interfaceC1067450dm8, map);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendCollectEvent");
    }

    public static void sendUnCollectEvent$default(CollectHelper collectHelper, InterfaceC1067450dm8 interfaceC1067450dm8, Map map, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                interfaceC1067450dm8 = null;
            }
            if ((i & 2) != 0) {
                map = null;
            }
            collectHelper.getClass();
            Aweme aweme = collectHelper.LIZJ;
            String str = collectHelper.LIZIZ;
            if (str == null) {
                str = "";
            }
            C1066350dkM.LIZ(false, aweme, str, interfaceC1067450dm8, map);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendUnCollectEvent");
    }
}
