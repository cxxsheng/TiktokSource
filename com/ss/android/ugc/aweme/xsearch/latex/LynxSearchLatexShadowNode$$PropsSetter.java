package com.ss.android.ugc.aweme.xsearch.latex;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode$$PropsSetter;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes43.dex */
public class LynxSearchLatexShadowNode$$PropsSetter extends BaseTextShadowNode$$PropsSetter {
    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode$$PropsSetter, com.lynx.tasm.behavior.shadow.ShadowNode$$PropsSetter, com.lynx.tasm.behavior.utils.ShadowNodeSetter
    public final void setProperty(ShadowNode shadowNode, String str, StylesDiffMap stylesDiffMap) {
        LynxSearchLatexShadowNode lynxSearchLatexShadowNode = (LynxSearchLatexShadowNode) shadowNode;
        str.getClass();
        if (!str.equals(MiPushMessage.KEY_CONTENT)) {
            super.setProperty(shadowNode, str, stylesDiffMap);
        } else {
            lynxSearchLatexShadowNode.setText(stylesDiffMap.getString(str));
        }
    }
}
