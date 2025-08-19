package com.lynx.tasm.behavior.utils;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.shadow.ShadowNode;

/* loaded from: classes46.dex */
public interface ShadowNodeSetter<T extends ShadowNode> extends Settable {
    void setProperty(ShadowNode shadowNode, String str, StylesDiffMap stylesDiffMap);
}
