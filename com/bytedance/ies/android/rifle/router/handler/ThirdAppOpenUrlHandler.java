package com.bytedance.ies.android.rifle.router.handler;

import X.AbstractC1557970qXI;
import X.C1544500qBZ;
import X.C1548830qIY;
import X.C1558000qXL;
import X.C1558010qXM;
import X.C1558080qXT;
import X.C1558130qXY;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.ss.android.common.util.ToolUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS156S1100000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public class ThirdAppOpenUrlHandler extends AbstractC1557970qXI {
    public static final /* synthetic */ KProperty[] LIZLLL;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 150));

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ThirdAppOpenUrlHandler.class), "intent", "getIntent()Landroid/content/Intent;");
        Reflection.property1(propertyReference1Impl);
        LIZLLL = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC1558140qXZ
    public boolean canHandle() {
        if (LIZJ().LIZJ.LIZIZ || TextUtils.isEmpty(LIZJ().LIZJ.LIZ)) {
            return false;
        }
        Context contextLIZIZ = LIZIZ();
        Lazy lazy = this.LIZJ;
        KProperty[] kPropertyArr = LIZLLL;
        return ToolUtils.isInstalledApp(contextLIZIZ, (Intent) lazy.getValue());
    }

    @Override // X.InterfaceC1558140qXZ
    public final boolean LIZ() {
        String str;
        String strReplace$default;
        String string;
        Lazy lazy = this.LIZJ;
        KProperty[] kPropertyArr = LIZLLL;
        Intent intent = (Intent) lazy.getValue();
        C1558000qXL c1558000qXLLIZJ = LIZJ();
        C1558010qXM c1558010qXM = c1558000qXLLIZJ.LIZJ;
        String strReplace$default2 = c1558010qXM.LIZ;
        if (TextUtils.isEmpty(c1558010qXM.LIZJ)) {
            str = c1558000qXLLIZJ.LIZLLL.LIZ;
        } else {
            str = c1558000qXLLIZJ.LIZJ.LIZJ;
        }
        String strValueOf = null;
        if (c1558000qXLLIZJ.LIZJ.LIZLLL) {
            String str2 = C1548830qIY.LIZ;
            if (strReplace$default2 != null) {
                if (StringsKt__StringsKt.contains$default((CharSequence) strReplace$default2, (CharSequence) "__back_url__", false, 2, (Object) null)) {
                    if (str != null && str.length() > 0) {
                        string = Uri.parse(strReplace$default2).buildUpon().appendQueryParameter("tag", str).build().toString();
                    } else {
                        string = strReplace$default2;
                    }
                    if (string != null) {
                        String strEncode = Uri.encode(C1548830qIY.LIZ);
                        Intrinsics.checkExpressionValueIsNotNull(strEncode, "Uri.encode(ADX_DEEP_LINK)");
                        strReplace$default = StringsKt__StringsJVMKt.replace$default(string, "__back_url__", strEncode, false, 4, (Object) null);
                    }
                } else {
                    strReplace$default = strReplace$default2;
                }
                if (strReplace$default != null) {
                    strReplace$default2 = strReplace$default;
                }
            }
            new ALambdaS156S1100000_31(c1558000qXLLIZJ, str, 7).invoke(new C1558080qXT<C1558130qXY>() { // from class: X.0qXU
                {
                    new Object() { // from class: X.0qXY
                    };
                }
            }.LIZ);
        } else if (StringsKt__StringsKt.contains$default((CharSequence) strReplace$default2, (CharSequence) "__back_url__", false, 2, (Object) null)) {
            String string2 = Uri.parse(C1548830qIY.LIZ).buildUpon().appendQueryParameter("tag", str).toString();
            Intrinsics.checkExpressionValueIsNotNull(string2, "Uri.parse(AdxDeepLinkMan…              .toString()");
            String strEncode2 = Uri.encode(string2);
            Intrinsics.checkExpressionValueIsNotNull(strEncode2, "Uri.encode(backUrl)");
            strReplace$default2 = StringsKt__StringsJVMKt.replace$default(strReplace$default2, "__back_url__", strEncode2, false, 4, (Object) null);
        }
        Uri.Builder builderBuildUpon = Uri.parse(strReplace$default2).buildUpon();
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null) {
            strValueOf = String.valueOf(iHostContextDepend.getAppId());
        }
        Uri uri = builderBuildUpon.appendQueryParameter("source_aid", strValueOf).build();
        Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
        intent.setData(uri);
        return AbstractC1557970qXI.LJ(LIZIZ(), intent);
    }
}
