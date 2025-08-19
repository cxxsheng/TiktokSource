package com.lynx.tasm.event;

import com.lynx.tasm.event.LynxEvent;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes46.dex */
public class LynxCustomEvent extends LynxEvent {
    public Map<String, Object> mParams;

    public String paramsName() {
        return "params";
    }

    public Map<String, Object> eventParams() {
        return this.mParams;
    }

    public LynxCustomEvent(int i, String str) {
        super(i, str, LynxEvent.LynxEventType.kCustom);
        this.mParams = new HashMap();
    }

    public void addDetail(String str, Object obj) {
        if (this.mParams == null) {
            this.mParams = new HashMap();
        }
        this.mParams.put(str, obj);
    }

    public LynxCustomEvent(int i, String str, Map<String, Object> map) {
        super(i, str, LynxEvent.LynxEventType.kCustom);
        this.mParams = map;
    }
}
