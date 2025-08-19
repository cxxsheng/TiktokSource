package com.ss.android.ugc.aweme.xsearch.music;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter;
import org.json.JSONException;

/* loaded from: classes46.dex */
public class LynxSearchMusic$$PropsSetter extends LynxUI$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) throws JSONException {
        LynxSearchMusic lynxSearchMusic = (LynxSearchMusic) lynxBaseUI;
        str.getClass();
        if (!str.equals("sessionid")) {
            if (!str.equals("logextra")) {
                super.setProperty(lynxBaseUI, str, stylesDiffMap);
                return;
            } else {
                lynxSearchMusic.setLogExtra(stylesDiffMap.getMap(str));
                return;
            }
        }
        lynxSearchMusic.setSessionId(stylesDiffMap.getString(str));
    }
}
