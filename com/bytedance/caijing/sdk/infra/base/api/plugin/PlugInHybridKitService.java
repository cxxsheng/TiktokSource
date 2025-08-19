package com.bytedance.caijing.sdk.infra.base.api.plugin;

import android.content.Context;
import android.webkit.WebResourceResponse;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes35.dex */
public interface PlugInHybridKitService extends ICJService {
    String getAK();

    String getOfflineDir();

    WebResourceResponse shouldInterceptRequestByUrl(String str, Context context);
}
