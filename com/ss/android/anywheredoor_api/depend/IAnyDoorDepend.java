package com.ss.android.anywheredoor_api.depend;

import android.content.Context;
import com.ss.android.anywheredoor_api.constant.AppType;
import com.ss.android.anywheredoor_api.model.AnyDoorAppInfo;

/* loaded from: classes21.dex */
public interface IAnyDoorDepend {
    void cleanExtraMockCacheIfNeed();

    AnyDoorAppInfo getAppInfo();

    AppType getAppType();

    Context getContext();

    IAnyDoorRouterDepend getRouter();
}
