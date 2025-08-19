package com.ss.android.ugc.aweme.account.utils;

import X.C01RQ;
import X.C07LF;
import X.C0VOD;
import X.C0VP5;
import X.C0VP8;
import X.C0VP9;
import X.C0VPC;
import X.C0VPP;
import X.C305650Brk;
import X.C805030VbG;
import X.InterfaceC794120Uyl;
import X.InterfaceC799950VJm;
import android.content.Context;
import com.ss.android.ugc.aweme.saasdepend.ThirdPartyDepend;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class AccountSDKExternalDependUtil extends C0VP8 {
    public static final AccountSDKExternalDependUtil LIZ = new AccountSDKExternalDependUtil();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(339));

    @Override // X.C0VP8
    public final boolean LIZ(int i) {
        InterfaceC794120Uyl interfaceC794120UylLJIILL;
        if (C01RQ.LIZ()) {
            C0VP9 c0vp9 = (C0VP9) LIZIZ.getValue();
            if (c0vp9 != null && (interfaceC794120UylLJIILL = c0vp9.LJIILL()) != null && interfaceC794120UylLJIILL.LIZ(i)) {
                return true;
            }
            return false;
        }
        return C0VOD.LIZ.LIZ(i);
    }

    @Override // X.C0VP8
    public final boolean LIZLLL(C07LF dialogParams) {
        C0VP5 c0vp5LJJIII;
        Intrinsics.checkNotNullParameter(dialogParams, "dialogParams");
        if (C01RQ.LIZ()) {
            C0VP9 c0vp9 = (C0VP9) LIZIZ.getValue();
            if (c0vp9 != null && (c0vp5LJJIII = c0vp9.LJJIII()) != null && c0vp5LJJIII.LIZ(dialogParams)) {
                return true;
            }
            return false;
        }
        return C0VPP.LIZ.LIZ(dialogParams);
    }

    @Override // X.C0VP8
    public final boolean LIZJ(String str, String url) {
        InterfaceC799950VJm routerDepend;
        Intrinsics.checkNotNullParameter(url, "url");
        if (C01RQ.LIZ()) {
            C0VP9 c0vp9 = (C0VP9) LIZIZ.getValue();
            if (c0vp9 != null && (routerDepend = c0vp9.getRouterDepend()) != null) {
                if (str == null) {
                    str = "";
                }
                routerDepend.LIZ(str, url, MapsKt__MapsKt.emptyMap());
                return true;
            }
            return false;
        }
        C305650Brk c305650Brk = C305650Brk.LIZ;
        if (str == null) {
            str = "";
        }
        c305650Brk.LIZ(str, url, MapsKt__MapsKt.emptyMap());
        return true;
    }

    @Override // X.C0VP8
    public final void LIZIZ(Context context, String platform, boolean z, C805030VbG callback) throws JSONException {
        C0VPC c0vpcLJIJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (C01RQ.LIZ()) {
            C0VP9 c0vp9 = (C0VP9) LIZIZ.getValue();
            if (c0vp9 != null && (c0vpcLJIJ = c0vp9.LJIJ()) != null) {
                c0vpcLJIJ.LIZ(context, platform, z, callback);
                return;
            }
            return;
        }
        ThirdPartyDepend.LIZ.LIZ(context, platform, z, callback);
    }
}
