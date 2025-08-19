package com.bytedance.locallife.pdp.groupondetail.vo;

/* loaded from: classes45.dex */
public enum ActionTriggerType {
    CLICK("click"),
    EXPOSE("expose");

    public final String type;

    public final String getType() {
        return this.type;
    }

    ActionTriggerType(String str) {
        this.type = str;
    }
}
