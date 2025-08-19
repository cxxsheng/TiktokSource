package com.relax.util;

import android.text.TextUtils;
import com.lynx.tasm.event.LynxCustomEvent;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes46.dex */
public final class LynxUIParamAdapter {
    public static final HashSet<String> LIZ = new HashSet<String>() { // from class: com.relax.util.LynxUIParamAdapter.1
        {
            add("exposure");
            add("uiappear");
            add("disexposure");
            add("uidisappear");
        }
    };
    public static final HashMap<String, String> LIZIZ = new HashMap<String, String>() { // from class: com.relax.util.LynxUIParamAdapter.2
        {
            put("uiappear", "exposure");
            put("uidisappear", "disexposure");
        }
    };
    public static final HashSet<String> LIZJ = new HashSet<String>() { // from class: com.relax.util.LynxUIParamAdapter.3
        {
            add("animationstart");
            add("animationiteration");
            add("animationend");
            add("animationcancel");
            add("transitionstart");
            add("transitionend");
        }
    };
    public static final HashSet<String> LIZLLL = new HashSet<String>() { // from class: com.relax.util.LynxUIParamAdapter.4
        {
            add("fps");
        }
    };

    public static String LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (str.equals("input-view")) {
            return "x-input-ng";
        }
        if (str.equals("textarea-view")) {
            return "x-textarea-ng";
        }
        if (str.equals("lottie-view")) {
            return "animax-view";
        }
        if (str.equals("markdown")) {
            return "x-markdown";
        }
        return str;
    }

    public static void LIZ(LynxCustomEvent lynxCustomEvent, String str, String str2, boolean z) {
        if (lynxCustomEvent == null || lynxCustomEvent.eventParams() == null || !lynxCustomEvent.eventParams().containsKey(str) || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str.equals(str2)) {
            return;
        }
        lynxCustomEvent.eventParams().put(str2, lynxCustomEvent.eventParams().get(str));
        if (z) {
            lynxCustomEvent.eventParams().remove(str);
        }
    }
}
