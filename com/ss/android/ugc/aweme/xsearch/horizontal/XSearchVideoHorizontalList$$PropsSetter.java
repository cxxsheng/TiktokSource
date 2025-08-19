package com.ss.android.ugc.aweme.xsearch.horizontal;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter;

/* loaded from: classes15.dex */
public class XSearchVideoHorizontalList$$PropsSetter extends LynxUI$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        Integer numValueOf;
        XSearchVideoHorizontalList xSearchVideoHorizontalList = (XSearchVideoHorizontalList) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case 3492908:
                if (str.equals("rank")) {
                    if (stylesDiffMap.isNull(str)) {
                        numValueOf = null;
                    } else {
                        numValueOf = Integer.valueOf(stylesDiffMap.getInt(str, 0));
                    }
                    xSearchVideoHorizontalList.rank(numValueOf);
                    return;
                }
                break;
            case 607797809:
                if (str.equals("sessionid")) {
                    xSearchVideoHorizontalList.setSessionIdFromLynx(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 850708551:
                if (str.equals("log-extra")) {
                    xSearchVideoHorizontalList.logExtra(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 1333661593:
                if (str.equals("videolist")) {
                    xSearchVideoHorizontalList.setSrc(stylesDiffMap.getArray(str));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
