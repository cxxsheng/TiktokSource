package com.lynx.tasm.behavior.shadow;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.utils.ShadowNodeSetter;

/* loaded from: classes46.dex */
public class ShadowNode$$PropsSetter implements ShadowNodeSetter<ShadowNode> {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.utils.ShadowNodeSetter
    public void setProperty(ShadowNode shadowNode, String str, StylesDiffMap stylesDiffMap) {
        str.getClass();
        switch (str.hashCode()) {
            case -1559879186:
                if (str.equals("vertical-align")) {
                    shadowNode.setVerticalAlign(stylesDiffMap.getArray(str));
                    break;
                }
                break;
            case -992853731:
                if (str.equals("ignore-focus")) {
                    shadowNode.setIgnoreFocus(stylesDiffMap.getDynamic(str));
                    break;
                }
                break;
            case 856740501:
                if (str.equals("enable-touch-pseudo-propagation")) {
                    shadowNode.setEventThroughPropagation(stylesDiffMap.getDynamic(str));
                    break;
                }
                break;
            case 1443214456:
                if (str.equals("dataset")) {
                    shadowNode.setDataset(stylesDiffMap.getMap(str));
                    break;
                }
                break;
            case 2100930194:
                if (str.equals("event-through")) {
                    shadowNode.setEventThrough(stylesDiffMap.getDynamic(str));
                    break;
                }
                break;
        }
    }
}
