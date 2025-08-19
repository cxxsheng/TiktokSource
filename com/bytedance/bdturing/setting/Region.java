package com.bytedance.bdturing.setting;

/* loaded from: classes14.dex */
public enum Region {
    CN("cn"),
    SINGAPOER("sg"),
    USA_EAST("va"),
    INDIA("in"),
    BOE("boe");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    Region(String str) {
        this.value = str;
    }
}
