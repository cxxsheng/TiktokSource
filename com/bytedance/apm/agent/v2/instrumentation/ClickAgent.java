package com.bytedance.apm.agent.v2.instrumentation;

import O.O;
import X.C439480H5b;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ClickAgent {
    public static void onTabChanged(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("view_name", str);
            jSONObject.put("click_type", "TabHost#OnTabChanged");
            C439480H5b.LIZJ("view_click", "", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.v2.instrumentation.ClickAgent", "onTabChanged", "java/lang/Exception", ProfileManager.VERSION);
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
            jSONObject.put("click_type", "View#OnClick");
            C439480H5b.LIZJ("view_click", "", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.v2.instrumentation.ClickAgent", "ocl", "java/lang/Exception", ProfileManager.VERSION);
            if (ApmContext.isDebugMode()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
