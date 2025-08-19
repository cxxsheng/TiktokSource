package com.bytedance.android.shopping.mall.homepage.card.headercard.toolarea;

/* loaded from: classes7.dex */
public final class BadgeStorageStruct {
    public final Long lastClickTime;
    public final String lastContent;

    public final Long getLastClickTime() {
        return this.lastClickTime;
    }

    public final String getLastContent() {
        return this.lastContent;
    }

    public BadgeStorageStruct(Long l, String str) {
        this.lastClickTime = l;
        this.lastContent = str;
    }
}
