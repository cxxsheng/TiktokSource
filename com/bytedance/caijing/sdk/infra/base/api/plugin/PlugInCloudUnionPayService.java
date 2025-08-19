package com.bytedance.caijing.sdk.infra.base.api.plugin;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes3.dex */
public interface PlugInCloudUnionPayService extends ICJService {
    Object currentSession();

    boolean isInstalled(Context context);

    void notifyResult(Object obj, String str);

    void reportEvent(Object obj, String str, String str2);
}
