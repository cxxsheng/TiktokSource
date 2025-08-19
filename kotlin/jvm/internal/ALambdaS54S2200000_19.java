package kotlin.jvm.internal;

import X.AbstractC795560V2p;
import X.C0V0I;
import X.C0VR0;
import X.C0VR4;
import X.C0VT7;
import X.C793650Uy0;
import X.C801500VPl;
import X.C806850VeC;
import X.C816920VuR;
import android.content.DialogInterface;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.logout.AccountSwitchApi;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsDataManager;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsManagerActivity;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes13.dex */
public class ALambdaS54S2200000_19 extends Lambda implements Function2 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS54S2200000_19 aLambdaS54S2200000_19, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        MultiAccountsManagerActivity multiAccountsManagerActivity = (MultiAccountsManagerActivity) aLambdaS54S2200000_19.l3;
        String strLJIILIIL = ((C806850VeC) aLambdaS54S2200000_19.l2).LJIILIIL();
        String str = aLambdaS54S2200000_19.s1;
        String str2 = aLambdaS54S2200000_19.s0;
        multiAccountsManagerActivity.getClass();
        MultiAccountsManagerActivity.d4(strLJIILIIL, str, str2, "cancel");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [X.0V2q] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS54S2200000_19 aLambdaS54S2200000_19, Object obj, Object obj2) {
        boolean z;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LIZ(((ArrayList) ((MultiAccountsManagerActivity) aLambdaS54S2200000_19.l3).h).size(), "account_cnt");
        c793650Uy0.LJFF("user_id", ((C806850VeC) aLambdaS54S2200000_19.l2).LJIILIIL());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("log_out", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsManagerActivity", "com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsManagerActivity$onDeleteClick$2", "invoke", "(Landroid/content/DialogInterface;I)V", "0");
        Lazy lazy = AccountSwitchApi.LIZ;
        String strLJIILIIL = ((C806850VeC) aLambdaS54S2200000_19.l2).LJIILIIL();
        final C806850VeC c806850VeC = (C806850VeC) aLambdaS54S2200000_19.l2;
        final ?? r7 = new AbstractC795560V2p() { // from class: X.0V2q
            @Override // X.AbstractC795540V2n
            public final void LJFF(BaseApiResponse baseApiResponse) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Passport removed UID: ");
                sb.append(c806850VeC.LJIILIIL());
                AccountLog.LIZJ("MultiAccount", StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC795540V2n
            public final void LIZLLL(BaseApiResponse baseApiResponse, int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Passport failed to remove UID: ");
                sb.append(c806850VeC.LJIILIIL());
                AccountLog.LIZJ("MultiAccount", StringBuilderCache.release(sb));
            }
        };
        C801500VPl c801500VPlFindSignificanUserInfo = AccountProxyService.userService().findSignificanUserInfo(strLJIILIIL);
        int i = 0;
        if (c801500VPlFindSignificanUserInfo != null && !c801500VPlFindSignificanUserInfo.LJIIL()) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (strLJIILIIL == null) {
                strLJIILIIL = "";
            }
            linkedHashMap.put("removed_user_id", strLJIILIIL);
            linkedHashMap.put("relation_user_token", c801500VPlFindSignificanUserInfo.LJIIIIZZ());
            BDAccountDelegate.getCommonRequestProxy().LJII(C0VT7.LIZ("/passport/account/remove/"), linkedHashMap, new AbsApiCall<CommonRequestResponse>() { // from class: X.0V2o
                @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                public final void onResponse(BaseApiResponse baseApiResponse) {
                    int i2;
                    if (baseApiResponse != null && baseApiResponse.success) {
                        LJFF(baseApiResponse);
                        return;
                    }
                    AbstractC795560V2p abstractC795560V2p = r7;
                    if (baseApiResponse != null) {
                        i2 = baseApiResponse.error;
                    } else {
                        i2 = -1;
                    }
                    abstractC795560V2p.LIZLLL(baseApiResponse, i2);
                }
            });
        } else {
            ((C0V0I) AccountSwitchApi.LIZ.getValue()).LJJIIJ(strLJIILIIL, r7);
        }
        String strLJIILIIL2 = ((C806850VeC) aLambdaS54S2200000_19.l2).LJIILIIL();
        if (strLJIILIIL2 != null) {
            str = strLJIILIIL2;
        }
        MultiAccountsDataManager.LIZ(str);
        C816920VuR c816920VuR = ((MultiAccountsManagerActivity) aLambdaS54S2200000_19.l3).b;
        if (c816920VuR != null) {
            C806850VeC user = (C806850VeC) aLambdaS54S2200000_19.l2;
            Intrinsics.checkNotNullParameter(user, "user");
            Iterator it = ((ArrayList) c816920VuR.c).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (Intrinsics.areEqual(((C0VR0) it.next()).LIZ.LJIILIIL(), user.LJIILIIL())) {
                    if (i >= 0) {
                        ((ArrayList) c816920VuR.c).remove(i);
                        c816920VuR.LLLLJI(true);
                    }
                } else {
                    i++;
                }
            }
        }
        ((ArrayList) ((MultiAccountsManagerActivity) aLambdaS54S2200000_19.l3).h).remove((C806850VeC) aLambdaS54S2200000_19.l2);
        Map<String, C0VR4> map = ((MultiAccountsManagerActivity) aLambdaS54S2200000_19.l3).i;
        TypeIntrinsics.asMutableMap(map).remove(((C806850VeC) aLambdaS54S2200000_19.l2).LJIILIIL());
        MultiAccountsManagerActivity multiAccountsManagerActivity = (MultiAccountsManagerActivity) aLambdaS54S2200000_19.l3;
        String strLJIILIIL3 = ((C806850VeC) aLambdaS54S2200000_19.l2).LJIILIIL();
        String str2 = aLambdaS54S2200000_19.s1;
        String str3 = aLambdaS54S2200000_19.s0;
        multiAccountsManagerActivity.getClass();
        MultiAccountsManagerActivity.d4(strLJIILIIL3, str2, str3, "confirm");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S2200000_19(MultiAccountsManagerActivity multiAccountsManagerActivity, C806850VeC c806850VeC, String str, String str2, int i) {
        super(2);
        this.$t = i;
        this.l3 = multiAccountsManagerActivity;
        this.l2 = c806850VeC;
        this.s1 = str;
        this.s0 = str2;
    }
}
