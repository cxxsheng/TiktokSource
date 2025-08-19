package com.lynx.jsbridge;

import android.text.TextUtils;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.WritableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.text.TextHelper;

/* loaded from: classes26.dex */
public class LynxTextInfoModule extends LynxContextModule {
    public LynxTextInfoModule(LynxContext lynxContext) {
        super(lynxContext);
    }

    public LynxTextInfoModule(LynxContext lynxContext, Object obj) {
        super(lynxContext, obj);
    }

    @LynxMethod
    public WritableMap getTextInfo(String str, ReadableMap readableMap) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        int i = 1;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxTextInfoModule", "getTextInfo", "(Ljava/lang/String;Lcom/lynx/react/bridge/ReadableMap;)Lcom/lynx/react/bridge/WritableMap;"}, str, readableMap)) {
            return new JavaOnlyMap();
        }
        String string = readableMap.getString("fontSize");
        if (TextUtils.isEmpty(string)) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            javaOnlyMap.putInt("width", 0);
            lynxBridgeHook.hookReturn(javaOnlyMap);
            return javaOnlyMap;
        }
        String string2 = readableMap.getString("fontFamily");
        String string3 = readableMap.getString("maxWidth");
        if (readableMap.hasKey("maxLine")) {
            i = readableMap.getInt("maxLine");
        }
        JavaOnlyMap textInfo = TextHelper.getTextInfo(str, string, string2, string3, i);
        lynxBridgeHook.hookReturn(textInfo);
        return textInfo;
    }
}
