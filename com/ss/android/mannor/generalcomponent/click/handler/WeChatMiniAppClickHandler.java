package com.ss.android.mannor.generalcomponent.click.handler;

import X.AbstractC21490618wn;
import X.C12VW;
import X.C19810512We;
import X.C19810712Wg;
import X.C19811012Wj;
import X.C19811112Wk;
import X.C21390618gf;
import X.C21490718wo;
import X.C21505118z8;
import android.content.Context;
import com.ss.android.mannor.api.applink.AppLinkEventConfig;
import com.ss.android.mannor_data.model.AdData;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class WeChatMiniAppClickHandler extends AbstractC21490618wn {
    @Override // X.AbstractC21490618wn
    public boolean meetCondition(AdData adData, Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(adData, "adData");
        String wcMiniAppInfo = adData.getWcMiniAppInfo();
        if (wcMiniAppInfo != null && wcMiniAppInfo.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    @Override // X.AbstractC21490618wn
    public boolean realHandle(C21490718wo clickDataModel, Context context) {
        AdData adData;
        String wcMiniAppInfo;
        long jLongValue;
        String str;
        String str2;
        Long creativeId;
        Boolean boolInvoke;
        Intrinsics.checkNotNullParameter(clickDataModel, "clickDataModel");
        if (!Intrinsics.areEqual(clickDataModel.LJ.optString("clickType", "business"), "action")) {
            return new LandPageClickHandler().handle(clickDataModel, context);
        }
        Function1<C21490718wo, Boolean> action = getAction();
        JSONObject jSONObject = null;
        if (action != null && (boolInvoke = action.invoke(clickDataModel)) != null) {
            return boolInvoke.booleanValue();
        }
        if (context == null || (adData = clickDataModel.LIZIZ) == null || (wcMiniAppInfo = adData.getWcMiniAppInfo()) == null || wcMiniAppInfo.length() == 0) {
            return false;
        }
        C19810712Wg c19810712Wg = new C19810712Wg();
        AdData adData2 = clickDataModel.LIZIZ;
        if (adData2 != null && (creativeId = adData2.getCreativeId()) != null) {
            jLongValue = creativeId.longValue();
        } else {
            jLongValue = 0;
        }
        c19810712Wg.LIZ.LIZ = jLongValue;
        String str3 = clickDataModel.LIZLLL;
        if (str3 == null) {
            str3 = "";
        }
        c19810712Wg.LIZ.LIZIZ = str3;
        C19811012Wj c19811012WjLIZ = C19811112Wk.LIZ(new JSONObject(wcMiniAppInfo));
        if (c19811012WjLIZ == null) {
            c19811012WjLIZ = new C19811012Wj();
        }
        c19810712Wg.LIZ.LIZJ = c19811012WjLIZ;
        C19810512We appLinkModel = c19810712Wg.LIZ();
        C12VW c12vw = new C12VW();
        C21390618gf clickMobParams = getClickMobParams();
        if (clickMobParams == null) {
            str = null;
        } else {
            str = clickMobParams.LIZ;
        }
        c12vw.LIZ.LIZLLL = str;
        C21390618gf clickMobParams2 = getClickMobParams();
        if (clickMobParams2 == null) {
            str2 = null;
        } else {
            str2 = clickMobParams2.LIZIZ;
        }
        c12vw.LIZ.LJ = str2;
        C21390618gf clickMobParams3 = getClickMobParams();
        if (clickMobParams3 != null) {
            jSONObject = clickMobParams3.LIZLLL;
        }
        c12vw.LIZ.LJFF = jSONObject;
        AppLinkEventConfig appLinkEventConfig = c12vw.LIZ();
        Intrinsics.checkNotNullParameter(appLinkModel, "appLinkModel");
        Intrinsics.checkNotNullParameter(appLinkEventConfig, "appLinkEventConfig");
        C21505118z8.LIZ.LIZ();
        return false;
    }
}
