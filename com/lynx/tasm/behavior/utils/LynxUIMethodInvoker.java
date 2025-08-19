package com.lynx.tasm.behavior.utils;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;

/* loaded from: classes26.dex */
public interface LynxUIMethodInvoker<T extends LynxBaseUI> {
    void invoke(T t2, String str, ReadableMap readableMap, Callback callback);
}
