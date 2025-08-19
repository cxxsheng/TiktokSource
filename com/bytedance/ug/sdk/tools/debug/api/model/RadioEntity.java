package com.bytedance.ug.sdk.tools.debug.api.model;

/* loaded from: classes43.dex */
public class RadioEntity extends SimpleEntity {
    public OnGroupBtnClickListener LIZIZ;
    public String LIZJ;
    public int LIZLLL;

    public int getCheckPosition() {
        return this.LIZLLL;
    }

    public String getGroupBtnName() {
        return this.LIZJ;
    }

    public OnGroupBtnClickListener getOnCheckedChangeListener() {
        return this.LIZIZ;
    }

    public RadioEntity setCheckPosition(int i) {
        this.LIZLLL = i;
        return this;
    }

    public RadioEntity setGroupBtnName(String str) {
        this.LIZJ = str;
        return this;
    }

    public RadioEntity setOnCheckedChangeListener(OnGroupBtnClickListener onGroupBtnClickListener) {
        this.LIZIZ = onGroupBtnClickListener;
        return this;
    }
}
