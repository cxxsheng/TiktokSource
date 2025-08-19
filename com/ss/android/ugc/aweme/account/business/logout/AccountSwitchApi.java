package com.ss.android.ugc.aweme.account.business.logout;

import X.C0VQJ;
import X.C801500VPl;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.user.network.UserApi;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes13.dex */
public final class AccountSwitchApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(219));

    public static void LIZ(C801500VPl targetInfo, final C0VQJ callback) {
        boolean z;
        String str;
        String strLJII;
        Intrinsics.checkNotNullParameter(targetInfo, "targetInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strLJIIIZ = targetInfo.LJIIIZ();
        String strLJII2 = targetInfo.LJII();
        boolean z2 = true;
        if (strLJIIIZ.length() != 0 && !StringsKt__StringsJVMKt.equals(strLJIIIZ, AccountProxyService.userService().getCurUserId(), true)) {
            z = false;
        } else {
            z = true;
        }
        C801500VPl c801500VPlFindSignificanUserInfo = AccountProxyService.userService().findSignificanUserInfo(strLJIIIZ);
        HashMap<String, String> mapLIZ = UserApi.LIZ();
        if (c801500VPlFindSignificanUserInfo == null || c801500VPlFindSignificanUserInfo.LJIIL()) {
            z2 = false;
        }
        if (z2) {
            Intrinsics.checkNotNull(mapLIZ);
            mapLIZ.put("to_user_id", strLJIIIZ);
            String strLJIIIIZZ = null;
            if (c801500VPlFindSignificanUserInfo != null) {
                strLJII = c801500VPlFindSignificanUserInfo.LJII();
            } else {
                strLJII = null;
            }
            mapLIZ.put("sec_to_user_id", strLJII);
            if (c801500VPlFindSignificanUserInfo != null) {
                strLJIIIIZZ = c801500VPlFindSignificanUserInfo.LJIIIIZZ();
            }
            mapLIZ.put("relation_user_token", strLJIIIIZZ);
            str = "/passport/account/switch_relation_user/";
        } else {
            if (!z) {
                Intrinsics.checkNotNull(mapLIZ);
                mapLIZ.put("to_user_id", strLJIIIZ);
            } else {
                Intrinsics.checkNotNull(mapLIZ);
                mapLIZ.put("sec_to_user_id", strLJII2);
            }
            str = "/passport/account/switch/";
        }
        BDAccountDelegate.getCommonRequestProxy().LIZIZ(str, mapLIZ, new AbsApiCall<CommonRequestResponse>() { // from class: X.0VQ6
            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
            public final void onResponse(BaseApiResponse baseApiResponse) {
                int i;
                C795340V1t c795340V1t = (C795340V1t) baseApiResponse;
                if (c795340V1t != null && c795340V1t.success) {
                    callback.LIZ(c795340V1t);
                    return;
                }
                C0VQJ c0vqj = callback;
                if (c795340V1t != null) {
                    i = c795340V1t.error;
                } else {
                    i = -1;
                }
                c0vqj.LIZIZ(c795340V1t, i);
            }
        });
    }
}
