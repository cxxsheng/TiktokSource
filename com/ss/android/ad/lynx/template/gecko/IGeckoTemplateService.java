package com.ss.android.ad.lynx.template.gecko;

import X.C21455218r5;

/* loaded from: classes40.dex */
public interface IGeckoTemplateService {
    public static final C21455218r5 Companion = new Object() { // from class: X.18r5
    };

    void checkUpdate();

    byte[] getTemplateDataByUrl(String str);

    int getTemplateVersion();

    void initGeckoClient();

    boolean isPackageActive();
}
