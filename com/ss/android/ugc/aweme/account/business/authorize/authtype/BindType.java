package com.ss.android.ugc.aweme.account.business.authorize.authtype;

import X.C0V04;
import X.C0VA4;
import X.C795320V1r;
import X.C795360V1v;
import X.C800460VLl;
import X.InterfaceC795310V1q;
import X.InterfaceC795370V1w;
import Y.AActionS411S0200000_19;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo;
import com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.IBindType;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes13.dex */
public final class BindType implements IBindType {
    @Override // com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.IBindType, X.C0V2B
    public int getType() {
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.IBindType
    public void onCancel(int i, String platformName, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(platformName, "platformName");
        if (i != 1 && i != 2) {
            return;
        }
        C800460VLl.LIZIZ().getClass();
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    @Override // com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.IBindType
    public void onError(int i, String platformName, int i2, Function1<? super Bundle, Unit> function1) {
        Intrinsics.checkNotNullParameter(platformName, "platformName");
        if (i != 1) {
            if (i == 2) {
                C800460VLl.LIZIZ().getClass();
                Bundle bundle = new Bundle();
                bundle.putString("platform", platformName);
                bundle.putInt("error_code", i2);
                if (function1 != null) {
                    function1.invoke(bundle);
                    return;
                }
                return;
            }
            return;
        }
        C800460VLl.LIZIZ().getClass();
    }

    @Override // com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.IBindType
    public void onSuccess(int i, ThirdPartyAuthInfo info, C0VA4 thirdAuth, Fragment fragment, InterfaceC795370V1w interfaceC795370V1w, Function0<Unit> function0, InterfaceC795310V1q interfaceC795310V1q) {
        String string;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(thirdAuth, "thirdAuth");
        if (i != 1) {
            if (i == 2 && interfaceC795310V1q != null) {
                if (!TextUtils.isEmpty(info.a)) {
                    if (interfaceC795370V1w != null) {
                        String strLJFF = thirdAuth.LJFF();
                        String strLJ = thirdAuth.LJ();
                        String str = info.a;
                        long j = info.c;
                        int i2 = info.g;
                        String str2 = info.h;
                        Intrinsics.checkNotNullExpressionValue(str2, "getVerifyTicket(...)");
                        interfaceC795370V1w.LJ(strLJFF, strLJ, str, j, C795360V1v.LIZ(info, i2, str2, false), new C795320V1r(interfaceC795310V1q));
                        return;
                    }
                    return;
                }
                if (interfaceC795370V1w == null) {
                    return;
                }
                String strLJFF2 = thirdAuth.LJFF();
                String strLJ2 = thirdAuth.LJ();
                String str3 = info.e;
                long j2 = info.c;
                int i3 = info.g;
                String str4 = info.h;
                Intrinsics.checkNotNullExpressionValue(str4, "getVerifyTicket(...)");
                interfaceC795370V1w.LIZIZ(strLJFF2, strLJ2, str3, j2, C795360V1v.LIZ(info, i3, str4, false), new C795320V1r(interfaceC795310V1q));
                return;
            }
            return;
        }
        if (fragment == null) {
            return;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            string = arguments.getString("setting_page");
        } else {
            string = null;
        }
        booleanRef.element = TextUtils.equals(string, "feedback_faq_list_page");
        Bundle arguments2 = fragment.getArguments();
        if (arguments2 != null) {
            arguments2.putString("platform", thirdAuth.LJ());
        }
        NetworkHelper.LJJJ(new C0V04(info, thirdAuth.LJFF(), thirdAuth.LJ(), booleanRef.element, false), (BaseAccountFlowFragment) fragment).doOnComplete(new AActionS411S0200000_19(booleanRef, function0, 0));
    }
}
