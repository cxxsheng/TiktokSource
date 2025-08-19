package com.ss.android.ugc.aweme.poi.service;

import android.content.Context;

/* loaded from: classes47.dex */
public interface IPoiLiveDebugService {
    void addDebugData(String str, String str2, String str3, String str4, Object obj);

    void clearDebugData();

    boolean getEnterDebugEnable();

    void setEnterDebugEnable(boolean z);

    void showLiveLifeDebugDialogFragment(Context context, String str);
}
