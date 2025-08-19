package com.ss.android.ugc.aweme.services;

import X.C1024830cfO;
import X.InterfaceC447470HZu;
import android.content.Context;
import android.net.Uri;

/* loaded from: classes17.dex */
public class MainServiceForPush implements InterfaceC447470HZu {
    public String filterUrl(Context context, String str) {
        return str;
    }

    @Override // X.InterfaceC447470HZu
    public String getDefaultUninstallQuestionUrl() {
        return Uri.parse(C1024830cfO.LIZ).toString();
    }
}
