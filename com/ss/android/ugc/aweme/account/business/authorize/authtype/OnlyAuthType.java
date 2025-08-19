package com.ss.android.ugc.aweme.account.business.authorize.authtype;

import android.os.Bundle;
import com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo;
import com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.IOnlyAuth;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class OnlyAuthType implements IOnlyAuth {
    @Override // com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.IOnlyAuth, X.C0V2B
    public int getType() {
        return 3;
    }

    @Override // com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.IOnlyAuth
    public void onCancel(int i, Bundle bundle, String platformName, Function1<? super Bundle, Unit> function1) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(platformName, "platformName");
        bundle.putString("platform", platformName);
        bundle.putInt("third_party_auth_error_code", -1);
        if (i == 1) {
            bundle.putInt("result", 0);
        }
        if (function1 != null) {
            function1.invoke(bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.IOnlyAuth
    public void onError(int i, Bundle bundle, String platformName, Function1<? super Bundle, Unit> function1) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(platformName, "platformName");
        bundle.putString("platform", platformName);
        bundle.putInt("third_party_auth_error_code", 0);
        if (i == 1) {
            bundle.putInt("result", 0);
        }
        if (function1 != null) {
            function1.invoke(bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.IOnlyAuth
    public void onSuccess(int i, ThirdPartyAuthInfo thirdPartyAuthInfo, Bundle bundle, String platformName, Function1<? super Bundle, Unit> function1) {
        String str;
        String str2;
        String str3;
        Long lValueOf;
        String str4;
        String str5;
        String jSONString;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(platformName, "platformName");
        String str6 = null;
        if (thirdPartyAuthInfo != null) {
            str = thirdPartyAuthInfo.d;
        } else {
            str = null;
        }
        bundle.putString("AUTHORIZE_OK_OPEN_ID", str);
        if (thirdPartyAuthInfo != null) {
            str2 = thirdPartyAuthInfo.a;
        } else {
            str2 = null;
        }
        bundle.putString("AUTHORIZE_OK_ACCESS_TOKEN", str2);
        if (thirdPartyAuthInfo != null) {
            str3 = thirdPartyAuthInfo.b;
        } else {
            str3 = null;
        }
        bundle.putString("AUTHORIZE_OK_ACCESS_TOKEN_SECRET", str3);
        if (thirdPartyAuthInfo != null) {
            lValueOf = Long.valueOf(thirdPartyAuthInfo.c);
        } else {
            lValueOf = null;
        }
        bundle.putString("AUTHORIZE_OK_EXPIRE_IN", String.valueOf(lValueOf));
        if (thirdPartyAuthInfo != null) {
            str4 = thirdPartyAuthInfo.e;
        } else {
            str4 = null;
        }
        bundle.putString("AUTHORIZE_OK_CODE", str4);
        bundle.putString("platform", platformName);
        if (thirdPartyAuthInfo != null) {
            str6 = thirdPartyAuthInfo.i;
        }
        bundle.putString("ori_platform", str6);
        String str7 = "";
        if (thirdPartyAuthInfo == null || (str5 = thirdPartyAuthInfo.k) == null) {
            str5 = "";
        }
        bundle.putString("ori_platform_app_id", str5);
        if (thirdPartyAuthInfo != null && (jSONString = FormatExtensionKtKt.toJSONString(thirdPartyAuthInfo)) != null) {
            str7 = jSONString;
        }
        bundle.putString("platform_raw_data", str7);
        if (i == 1) {
            bundle.putInt("result", -1);
            bundle.putBoolean("IS_AUTHORIZE_ONLY", true);
        }
        if (function1 != null) {
            function1.invoke(bundle);
        }
    }
}
