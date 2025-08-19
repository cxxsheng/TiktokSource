package com.ss.android.ugc.aweme;

import X.C11PG;
import X.InterfaceC19534911Oe;
import android.content.Context;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.lego.LegoTask;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IGameCenterService {
    void action(Context context, JSONObject jSONObject, JSONObject jSONObject2);

    void cancelDownload(Context context, JSONObject jSONObject, JSONObject jSONObject2);

    void cancelOrder(Context context, JSONObject jSONObject);

    void getDownloadList(Context context, JSONObject jSONObject, InterfaceC19534911Oe interfaceC19534911Oe);

    LegoTask getInitGameCenterTask();

    void initGameCenterConfig(Context context);

    void onDownloadSdkInitFinish();

    void orderGame(Context context, JSONObject jSONObject);

    List<IBridgeMethod> registerGameCenterBridge(ContextProviderFactory contextProviderFactory);

    void registerJavaMethod(DMTJsBridge dMTJsBridge, WeakReference<Context> weakReference);

    void registerMiniAppMethod(Context context);

    void subscribe(Context context, JSONObject jSONObject, JSONObject jSONObject2, C11PG c11pg);

    void unSubscribe(Context context, JSONObject jSONObject, JSONObject jSONObject2);

    void updateDownloadConfig(Context context, JSONObject jSONObject, JSONObject jSONObject2);
}
