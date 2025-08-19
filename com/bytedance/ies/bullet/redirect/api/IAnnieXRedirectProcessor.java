package com.bytedance.ies.bullet.redirect.api;

import X.C1024030ce6;
import android.net.Uri;

/* loaded from: classes17.dex */
public interface IAnnieXRedirectProcessor {

    /* loaded from: classes47.dex */
    public interface RedirectCallback {
        void onFail(int i, String str);

        void onSuccess(String str);
    }

    void LIZ(C1024030ce6 c1024030ce6);

    boolean LIZIZ(Uri uri);

    boolean redirect(String str, RedirectCallback redirectCallback);
}
