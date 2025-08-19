package com.bytedance.android.sif.views.popup;

import com.ss.android.ugc.aweme.R;

/* loaded from: classes26.dex */
public enum OperationButton {
    refresh(R.id.ybk, "refresh"),
    copylink(R.id.ybj, "copylink"),
    openwithbrowser(R.id.ybh, "openwithbrowser");

    public final int id;
    public final String key;

    OperationButton(int i, String str) {
        this.id = i;
        this.key = str;
    }
}
