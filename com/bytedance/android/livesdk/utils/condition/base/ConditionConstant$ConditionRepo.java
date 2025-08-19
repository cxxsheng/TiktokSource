package com.bytedance.android.livesdk.utils.condition.base;

/* loaded from: classes34.dex */
public enum ConditionConstant$ConditionRepo {
    SHOW_CLEAR_GUIDE(0, "房间信息过载时，展示清屏的引导提示"),
    SHOW_PERFORMANCE_CLEAR_GUIDE(1, "房间低功耗或卡顿时，展示清屏的引导提示");

    public String description;
    public int id;

    public String getDescription() {
        return this.description;
    }

    public int getId() {
        return this.id;
    }

    ConditionConstant$ConditionRepo(int i, String str) {
        this.id = i;
        this.description = str;
    }
}
