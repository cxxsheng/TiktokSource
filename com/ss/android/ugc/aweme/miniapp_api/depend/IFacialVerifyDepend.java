package com.ss.android.ugc.aweme.miniapp_api.depend;

import android.content.Context;
import java.util.HashMap;

/* loaded from: classes23.dex */
public interface IFacialVerifyDepend {

    public interface IFaceLiveCallback {
        void onDetectFaceLiveFinish(int i, String str, String str2, String str3);
    }

    void startFaceLive(Context context, HashMap<String, String> map, IFaceLiveCallback iFaceLiveCallback);
}
