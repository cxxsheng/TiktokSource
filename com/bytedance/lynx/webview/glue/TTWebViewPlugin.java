package com.bytedance.lynx.webview.glue;

import X.C21697019oz;
import android.os.Bundle;

/* loaded from: classes41.dex */
public abstract class TTWebViewPlugin {
    public final C21697019oz LIZ;

    public abstract boolean execute(String str, Bundle bundle);

    public abstract Object get(String str);

    public TTWebViewPlugin(Object obj) {
        this.LIZ = new C21697019oz(obj);
    }

    public Object query(String str) {
        C21697019oz c21697019oz = this.LIZ;
        if (c21697019oz != null) {
            return c21697019oz.query(str);
        }
        return null;
    }

    public boolean inform(String str, Object obj) {
        C21697019oz c21697019oz = this.LIZ;
        if (c21697019oz != null) {
            return c21697019oz.inform(str, obj);
        }
        return false;
    }
}
