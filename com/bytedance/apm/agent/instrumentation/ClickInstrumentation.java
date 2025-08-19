package com.bytedance.apm.agent.instrumentation;

import O.O;
import X.C439480H5b;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ClickInstrumentation {
    public static void onTabChanged(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("view_name", str);
            jSONObject.put("click_type", "TabHost#OnTabChanged");
            C439480H5b.LIZJ("view_click", "", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.ClickInstrumentation", "onTabChanged", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onClick(View view) throws JSONException {
        CharSequence text;
        if (view == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            Resources resources = view.getContext().getResources();
            if (view.getId() != -1) {
                jSONObject.put("view_id", view.getId());
                jSONObject.put("view_name", resources.getResourceEntryName(view.getId()));
            }
            if ((view instanceof TextView) && (text = ((TextView) view).getText()) != null) {
                String string = text.toString();
                if (string.length() > 100) {
                    string = string.substring(0, 100);
                }
                jSONObject.put("view_text", string);
            }
            if (view.getParent() != null) {
                String simpleName = view.getParent().getClass().getSimpleName();
                if (view.getParent().getParent() != null) {
                    new StringBuilder();
                    simpleName = O.C(view.getParent().getParent().getClass().getSimpleName(), "#", simpleName, "#", view.getClass().getSimpleName());
                }
                jSONObject.put("view_path", simpleName);
            }
            if (view.getTag(-16777215) != null && !TextUtils.isEmpty(view.getTag(-16777215).toString())) {
                jSONObject.put("view_tag_1", view.getTag(-16777215).toString());
            }
            if (view.getTag(-16777214) != null && !TextUtils.isEmpty(view.getTag(-16777214).toString())) {
                jSONObject.put("view_tag_2", view.getTag(-16777214).toString());
            }
            if (view.getTag(-16777213) != null && (view.getTag(-16777213) instanceof Map)) {
                for (Map.Entry entry : ((Map) view.getTag(-16777213)).entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    new StringBuilder();
                    jSONObject.put(O.C("view_tag_map_", key.toString()), value.toString());
                }
            }
            jSONObject.put("click_type", "View#OnClick");
            C439480H5b.LIZJ("view_click", "", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.ClickInstrumentation", "ocl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
