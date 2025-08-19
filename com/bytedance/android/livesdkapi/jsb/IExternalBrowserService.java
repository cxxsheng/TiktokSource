package com.bytedance.android.livesdkapi.jsb;

import X.InterfaceC1931107ac;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.live.browser.ExternalBrowserService")
/* loaded from: classes25.dex */
public interface IExternalBrowserService extends IService, IExternalBrowserServiceForSaas {
    String conversionUrlToGeckoUrl(String str, String str2, String str3);

    IOuterAnnieCardComponent createAnnieCardComponent(Context context, Uri uri, IOuterAnnieCardCallback iOuterAnnieCardCallback);

    IExternalLiveAnnieComponent createHybrideCard(Context context, Uri uri, InterfaceC1931107ac interfaceC1931107ac);

    IExternalLiveHybridComponent createLynxComponent(Activity activity, String str, IExternalLiveLynxCallback iExternalLiveLynxCallback, boolean z);

    IExternalLiveHybridComponent createWebViewRecord(Activity activity, String str, IExternalLiveWebCallback iExternalLiveWebCallback, boolean z);

    void enqueueEvent(String str, JSONObject jSONObject);

    void initAnnie();

    boolean initAnnieXCardLiveEnv();

    JSONObject readGeckoFromChannel(String str, String str2, String str3);

    <T> void sendEventToAllJsBridges(String str, T t2);
}
