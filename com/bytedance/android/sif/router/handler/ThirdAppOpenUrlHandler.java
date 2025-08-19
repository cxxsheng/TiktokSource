package com.bytedance.android.sif.router.handler;

import X.AbstractC1557970qXI;
import X.C12VK;
import X.C12VO;
import X.C12VQ;
import X.C1544500qBZ;
import X.C1548820qIX;
import X.C1557850qX6;
import X.C1557990qXK;
import X.C1558000qXL;
import X.C1558010qXM;
import X.C1558050qXQ;
import X.C1558100qXV;
import X.C19808412Vj;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.ss.android.ad.applinksdk.model.AppLinkEventConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS156S1100000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes26.dex */
public class ThirdAppOpenUrlHandler extends AbstractC1557970qXI {
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 76));

    @Override // X.InterfaceC1558140qXZ
    public final boolean LIZ() throws JSONException {
        String str;
        String strReplace$default;
        String string;
        C1558000qXL c1558000qXLLIZJ = LIZJ();
        String str2 = LIZJ().LIZJ.LIZ;
        Context contextLIZIZ = LIZIZ();
        if (c1558000qXLLIZJ != null) {
            C12VO c12vo = new C12VO();
            C1557990qXK c1557990qXK = c1558000qXLLIZJ.LIZ;
            c12vo.LIZ.LIZIZ = c1557990qXK.LIZ;
            c12vo.LJFF(c1557990qXK.LIZIZ);
            String str3 = "";
            c12vo.LIZ.LJI = "";
            if (str2 != null) {
                str3 = str2;
            }
            C12VK c12vk = c12vo.LIZ;
            c12vk.LJFF = str3;
            c12vk.LJIIIIZZ = true;
            C12VK c12vkLIZ = c12vo.LIZ();
            C12VQ c12vq = new C12VQ();
            AppLinkEventConfig appLinkEventConfig = c12vq.LIZ;
            appLinkEventConfig.LJI = true;
            appLinkEventConfig.LIZLLL = "landing_ad";
            AppLinkEventConfig appLinkEventConfigLIZ = c12vq.LIZ();
            C19808412Vj.LIZ.getClass();
            if (C19808412Vj.LIZ(contextLIZIZ, c12vkLIZ, appLinkEventConfigLIZ).LIZ()) {
                return true;
            }
        }
        C1557850qX6 c1557850qX6 = C1557850qX6.LIZ;
        Long lValueOf = Long.valueOf(c1558000qXLLIZJ.LIZ.LIZ);
        c1557850qX6.getClass();
        C1557850qX6.LJ(lValueOf, "bdasif_start_activity_third_runtime", str2, "ThirdAppOpenUrlHandler", null);
        Intent intent = (Intent) this.LIZJ.getValue();
        C1558000qXL c1558000qXLLIZJ2 = LIZJ();
        C1558010qXM c1558010qXM = c1558000qXLLIZJ2.LIZJ;
        String strReplace$default2 = c1558010qXM.LIZ;
        if (TextUtils.isEmpty(c1558010qXM.LIZJ)) {
            str = c1558000qXLLIZJ2.LIZLLL.LIZ;
        } else {
            str = c1558000qXLLIZJ2.LIZJ.LIZJ;
        }
        String string2 = null;
        if (c1558000qXLLIZJ2.LIZJ.LIZLLL) {
            String str4 = C1548820qIX.LIZ;
            if (strReplace$default2 != null) {
                if (StringsKt__StringsKt.contains$default((CharSequence) strReplace$default2, (CharSequence) "__back_url__", false, 2, (Object) null)) {
                    if (str != null && str.length() > 0) {
                        string = Uri.parse(strReplace$default2).buildUpon().appendQueryParameter("tag", str).build().toString();
                    } else {
                        string = strReplace$default2;
                    }
                    if (string != null) {
                        String strEncode = Uri.encode(C1548820qIX.LIZ);
                        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(ADX_DEEP_LINK)");
                        strReplace$default = StringsKt__StringsJVMKt.replace$default(string, "__back_url__", strEncode, false, 4, (Object) null);
                    }
                } else {
                    strReplace$default = strReplace$default2;
                }
                if (strReplace$default != null) {
                    strReplace$default2 = strReplace$default;
                }
            }
            new ALambdaS156S1100000_31(c1558000qXLLIZJ2, str, 4).invoke(new C1558050qXQ<C1558100qXV>() { // from class: X.0qXR
                {
                    new Object() { // from class: X.0qXV
                    };
                }
            }.LIZ);
        } else if (StringsKt__StringsKt.contains$default((CharSequence) strReplace$default2, (CharSequence) "__back_url__", false, 2, (Object) null)) {
            String string3 = Uri.parse(C1548820qIX.LIZ).buildUpon().appendQueryParameter("tag", str).toString();
            Intrinsics.checkNotNullExpressionValue(string3, "parse(AdxDeepLinkManager…              .toString()");
            String strEncode2 = Uri.encode(string3);
            Intrinsics.checkNotNullExpressionValue(strEncode2, "encode(backUrl)");
            strReplace$default2 = StringsKt__StringsJVMKt.replace$default(strReplace$default2, "__back_url__", strEncode2, false, 4, (Object) null);
        }
        Uri.Builder builderBuildUpon = Uri.parse(strReplace$default2).buildUpon();
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null) {
            string2 = Integer.valueOf(iHostContextDepend.getAppId()).toString();
        }
        Uri uri = builderBuildUpon.appendQueryParameter("source_aid", string2).build();
        Intrinsics.checkNotNullExpressionValue(uri, "uri");
        intent.setData(uri);
        return AbstractC1557970qXI.LJ(LIZIZ(), intent);
    }
}
