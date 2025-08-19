package com.bytedance.ies.android.rifle.views.popup;

import com.ss.android.ugc.aweme.R;

/* loaded from: classes20.dex */
public enum OperationButton {
    refresh(R.id.v9z, "refresh"),
    copylink(R.id.v9y, "copylink"),
    openwithbrowser(R.id.v9w, "openwithbrowser");

    public final int id;
    public final String key;

    OperationButton(int i, String str) {
        this.id = i;
        this.key = str;
    }
}
