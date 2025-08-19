package com.lynx.tasm.event;

import java.util.Map;

/* loaded from: classes16.dex */
public class LynxDetailEvent extends LynxCustomEvent {
    @Override // com.lynx.tasm.event.LynxCustomEvent
    public String paramsName() {
        return "detail";
    }

    @Override // com.lynx.tasm.event.LynxCustomEvent
    public Map<String, Object> eventParams() {
        return this.mParams;
    }

    public LynxDetailEvent(int i, String str) {
        super(i, str);
    }

    public LynxDetailEvent(int i, String str, Map<String, Object> map) {
        super(i, str, map);
    }
}
