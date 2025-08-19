package com.ss.android.ugc.aweme.bullet.module.base.ui;

import com.ss.android.ugc.aweme.R;

/* loaded from: classes26.dex */
public enum OperationButton {
    refresh(R.id.vt6, "refresh"),
    copylink(R.id.e8z, "copylink"),
    openwithbrowser(R.id.slu, "openwithbrowser");

    public int id;
    public String key;

    OperationButton(int i, String str) {
        this.id = i;
        this.key = str;
    }
}
