package com.lynx.tasm.event;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes46.dex */
public class LynxImpressionEvent extends LynxCustomEvent {
    public HashMap<String, Object> mParams;
    public String mParamsName;

    @Override // com.lynx.tasm.event.LynxCustomEvent
    public String paramsName() {
        String str = this.mParamsName;
        if (str != null) {
            return str;
        }
        return "params";
    }

    @Override // com.lynx.tasm.event.LynxCustomEvent
    public Map<String, Object> eventParams() {
        HashMap<String, Object> map = this.mParams;
        if (map == null) {
            return new HashMap();
        }
        return map;
    }

    public static LynxImpressionEvent createAttachEvent(int i) {
        return new LynxImpressionEvent(i, "attach");
    }

    public static LynxImpressionEvent createDetachEvent(int i) {
        return new LynxImpressionEvent(i, "detach");
    }

    public LynxImpressionEvent(int i, String str) {
        super(i, str);
    }

    public static LynxImpressionEvent createImpressionEvent(int i, String str) {
        return new LynxImpressionEvent(i, str);
    }

    public void setParmas(String str, HashMap<String, Object> map) {
        this.mParamsName = str;
        this.mParams = map;
    }
}
