package com.bytedance.android.livesdkapi.jsb;

import android.app.Activity;
import com.bytedance.android.live.base.IService;

/* loaded from: classes25.dex */
public interface IExternalBrowserServiceForSaas extends IService {
    IExternalLiveHybridComponent createLynxComponent(Activity activity, String str, IExternalLiveLynxCallback iExternalLiveLynxCallback);

    IExternalLiveHybridComponent createWebViewRecord(Activity activity, String str, IExternalLiveWebCallback iExternalLiveWebCallback);
}
