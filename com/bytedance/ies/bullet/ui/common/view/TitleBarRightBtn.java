package com.bytedance.ies.bullet.ui.common.view;

import X.C1545820qDh;

/* loaded from: classes26.dex */
public enum TitleBarRightBtn {
    REPORT("report"),
    SHARE("share"),
    COLLECT("collect"),
    NONE("none");

    public static final C1545820qDh Companion = new C1545820qDh();
    public final String type;

    public final String getType() {
        return this.type;
    }

    TitleBarRightBtn(String str) {
        this.type = str;
    }
}
