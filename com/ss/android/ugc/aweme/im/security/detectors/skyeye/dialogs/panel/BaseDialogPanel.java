package com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.panel;

import X.C1098060eZV;
import X.C11A6;
import X.C1373505Ja;
import X.C1726060uuP;
import X.C1866710yZG;
import X.InterfaceC20542515Js;
import android.content.Context;
import android.view.View;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityButtonConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityConfigParam;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public abstract class BaseDialogPanel {
    public final InterfaceC20542515Js LIZ;
    public ImSecurityInterventionConfig LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public String LJFF;

    public abstract View LIZIZ();

    public void LJII() {
    }

    public abstract void LJIIIIZZ(ImSecurityInterventionConfig imSecurityInterventionConfig);

    public void LJIIIZ() {
    }

    public final String LIZLLL() {
        return this.LIZ.getExtra();
    }

    public final Context LIZJ() {
        Context context = LIZIZ().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final int LJ() {
        ImSecurityInterventionConfig imSecurityInterventionConfig = this.LIZIZ;
        if (imSecurityInterventionConfig != null) {
            return C11A6.LJ(imSecurityInterventionConfig);
        }
        return -1;
    }

    public final int LIZ() {
        Integer numLJI;
        ImSecurityInterventionConfig imSecurityInterventionConfig = this.LIZIZ;
        if (imSecurityInterventionConfig != null && (numLJI = imSecurityInterventionConfig.LJI()) != null) {
            return numLJI.intValue();
        }
        return -1;
    }

    public BaseDialogPanel(InterfaceC20542515Js host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.LIZ = host;
        this.LIZJ = -1;
    }

    public final void LJI(ImSecurityConfigParam linkParam) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(linkParam, "linkParam");
        String strLIZ = linkParam.LIZ();
        if (strLIZ != null && strLIZ.length() != 0) {
            C1726060uuP.LIZIZ(linkParam.LIZ(), "sky_eye");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("toast_id", LIZ());
            jSONObject.put("window_type", LJ());
            if (this.LJ) {
                str = "group";
            } else {
                str = "private";
            }
            jSONObject.put("chat_type", str);
            jSONObject.put("conversation_id", this.LIZLLL);
            jSONObject.put("action_type", "click_link");
            jSONObject.put("link_type", C11A6.LIZLLL(linkParam));
            jSONObject.put("skyeye_extra", LIZLLL());
            C1866710yZG.LJI("im_warning_window", jSONObject);
        }
    }

    public final void LJFF(View view, ImSecurityButtonConfig config, List<String> list) {
        int iIntValue;
        List list2;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (C1373505Ja.LIZIZ(view, 1200) || PlatformAbility.LIZIZ.getInnerPush().LJII()) {
            return;
        }
        Integer numLJ = config.LJ();
        if (numLJ != null) {
            iIntValue = numLJ.intValue();
        } else {
            iIntValue = 0;
        }
        String strLJFF = config.LJFF();
        if (strLJFF == null) {
            strLJFF = config.LJII();
        }
        this.LIZ.LLJILLL(iIntValue, new C1098060eZV(Integer.valueOf(LIZ()), Integer.valueOf(this.LIZJ), strLJFF, list));
        List<String> listLIZ = config.LIZ();
        if (listLIZ != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZ) {
                String str2 = (String) obj;
                if (str2 != null && str2.length() != 0) {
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
            BuildersKt__Builders_commonKt.launch$default(this.LIZ.LLJIJIL(), null, null, new BaseDialogPanel$handleButtonClick$1(list2, this, null), 3, null);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("toast_id", LIZ());
        jSONObject.put("window_type", LJ());
        if (this.LJ) {
            str = "group";
        } else {
            str = "private";
        }
        jSONObject.put("chat_type", str);
        jSONObject.put("conversation_id", this.LIZLLL);
        jSONObject.put("action_type", "click_button");
        jSONObject.put("report_value", strLJFF);
        jSONObject.put("skyeye_extra", LIZLLL());
        C1866710yZG.LJI("im_warning_window", jSONObject);
    }
}
