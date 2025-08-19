package com.bytedance.ug.sdk.luckycat.offline;

import X.C1156270g5O;
import X.InterfaceC1156210g5I;
import android.content.Context;

/* loaded from: classes19.dex */
public interface ILuckyCatGeckoClientManager {
    C1156270g5O getDefaultGeckoConfigInfo();

    String getDefaultGeckoKey();

    String getGeckoBaseDir(Context context);

    InterfaceC1156210g5I getGeckoClient(String str);

    void initDefaultGeckoClient();
}
