package com.tt.miniapp.view.webcore;

import android.webkit.ValueCallback;

/* loaded from: classes.dex */
public abstract class TagValueCallback<T> implements ValueCallback<T> {
    public final String tag;

    public final String getTag() {
        return this.tag;
    }

    public TagValueCallback(String str) {
        this.tag = str;
    }
}
