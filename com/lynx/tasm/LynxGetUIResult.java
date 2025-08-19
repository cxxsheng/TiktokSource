package com.lynx.tasm;

import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.ReadableArray;

/* loaded from: classes46.dex */
public class LynxGetUIResult {
    public final int errCode;
    public final String errMsg;
    public final JavaOnlyArray uiArray;

    public int getErrCode() {
        return this.errCode;
    }

    public String getErrMsg() {
        return this.errMsg;
    }

    public ReadableArray getUiArray() {
        return this.uiArray;
    }

    public boolean succeed() {
        if (this.errCode == 0) {
            return true;
        }
        return false;
    }

    public static LynxGetUIResult create(JavaOnlyArray javaOnlyArray, int i, String str) {
        return new LynxGetUIResult(javaOnlyArray, i, str);
    }

    public LynxGetUIResult(JavaOnlyArray javaOnlyArray, int i, String str) {
        this.uiArray = javaOnlyArray;
        this.errCode = i;
        this.errMsg = str;
    }
}
