package com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.panel;

import X.C11A4;
import X.C1373505Ja;
import X.C15KI;
import X.C15KJ;
import X.C1726060uuP;
import X.C1866710yZG;
import android.content.Context;
import android.view.View;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeButton;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeContentConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeParam;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeUiConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public abstract class BaseGlobalPanel {
    public final C15KI LIZ;
    public String LIZIZ;
    public SkyEyeContentConfig LIZJ;

    public abstract View LIZIZ();

    public abstract void LJI(SkyEyeUiConfig skyEyeUiConfig);

    public final Context LIZJ() {
        Context context = LIZIZ().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final int LIZ() {
        Integer numLIZ;
        SkyEyeContentConfig skyEyeContentConfig = this.LIZJ;
        if (skyEyeContentConfig != null && (numLIZ = skyEyeContentConfig.LIZ()) != null) {
            return numLIZ.intValue();
        }
        return -1;
    }

    public final int LIZLLL() {
        Integer numLIZLLL;
        SkyEyeContentConfig skyEyeContentConfig = this.LIZJ;
        if (skyEyeContentConfig != null && (numLIZLLL = skyEyeContentConfig.LIZLLL()) != null) {
            return numLIZLLL.intValue();
        }
        return -1;
    }

    public BaseGlobalPanel(C15KI host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.LIZ = host;
        this.LIZIZ = "";
    }

    public final void LJFF(SkyEyeParam linkParam) throws JSONException {
        Intrinsics.checkNotNullParameter(linkParam, "linkParam");
        String strLIZIZ = linkParam.LIZIZ();
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            C1726060uuP.LIZIZ(linkParam.LIZIZ(), "sky_eye");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("toast_code", this.LIZIZ);
            jSONObject.put("config_id", LIZ());
            jSONObject.put("ui_type", LIZLLL());
            jSONObject.put("action_type", "click_link");
            jSONObject.put("link_type", C11A4.LIZIZ(linkParam));
            jSONObject.put("skyeye_extra", this.LIZ.getExtra());
            C1866710yZG.LJI("im_warning_global_window", jSONObject);
        }
    }

    public final void LJ(View view, SkyEyeButton config, List<String> list) {
        int iIntValue;
        List list2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (C1373505Ja.LIZIZ(view, 1200) || PlatformAbility.LIZIZ.getInnerPush().LJII()) {
            return;
        }
        Integer numLIZJ = config.LIZJ();
        if (numLIZJ != null) {
            iIntValue = numLIZJ.intValue();
        } else {
            iIntValue = 0;
        }
        String strLIZLLL = config.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = config.LJFF();
        }
        this.LIZ.LIZ(new C15KJ(Integer.valueOf(LIZ()), strLIZLLL, list));
        List<String> listLIZ = config.LIZ();
        if (listLIZ != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZ) {
                String str = (String) obj;
                if (str != null && str.length() != 0) {
                    arrayList.add(obj);
                }
            }
            list2 = CollectionsKt___CollectionsKt.toList(arrayList);
        } else {
            list2 = null;
        }
        if (!(list2 instanceof List)) {
            list2 = null;
        }
        if (iIntValue > 0 || list2 == null || list2.isEmpty()) {
            this.LIZ.LLJILJILJ(iIntValue);
        } else {
            BuildersKt__Builders_commonKt.launch$default(this.LIZ.LLJIJIL(), null, null, new BaseGlobalPanel$handleButtonClick$1(list2, this, null), 3, null);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("toast_code", this.LIZIZ);
        jSONObject.put("config_id", LIZ());
        jSONObject.put("ui_type", LIZLLL());
        jSONObject.put("action_type", "click_button");
        jSONObject.put("report_value", strLIZLLL);
        jSONObject.put("skyeye_extra", this.LIZ.getExtra());
        C1866710yZG.LJI("im_warning_global_window", jSONObject);
    }
}
