package com.bytedance.bdp.app.miniapp.annie;

import android.app.Activity;
import android.view.View;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleModel;
import com.tt.miniapp.annie.callback.IAnnieLynxViewLifeCycle;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.container.listeners.IBdpActivityResultListener;
import com.tt.miniapp.jsbridge.TMARuntime;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BdpAnnieContainerService extends IBdpService {
    View createAnnieLynxView(BdpAppContext bdpAppContext, String str, String str2, Map<String, ? extends Object> map, String str3, IAnnieLynxViewLifeCycle iAnnieLynxViewLifeCycle);

    TMARuntime createLynxMergeRuntime(boolean z, boolean z2, BaseBundleModel baseBundleModel, PreloadEntryType preloadEntryType, String str);

    BaseAppComponent createLynxViewComponent(BdpAppContext bdpAppContext);

    String findEmbedIdByContainer(BdpAppContext bdpAppContext, String str);

    BaseRenderView getAnnieRenderViewById(BdpAppContext bdpAppContext, int i);

    JSONObject getAppLaunchData(BdpAppContext bdpAppContext);

    void onAppHotLaunch(BdpAppContext bdpAppContext, boolean z, String str);

    void operateLynxViewComponent(BaseAppComponent baseAppComponent, JSONObject jSONObject);

    void preloadLynxPage(String str, boolean z);

    void preloadLynxRuntime(String str, String str2, IBaseBundleModel iBaseBundleModel, String str3, PreloadEntryType preloadEntryType);

    void refreshLynxBackgroundWithBaseBundle(String str, IBaseBundleModel iBaseBundleModel);

    void sendAppEnterBackground(BdpAppContext bdpAppContext);

    void sendAppEnterForeground(BdpAppContext bdpAppContext, SchemaInfo schemaInfo);

    void sendMsgToLynxTmaCore(BdpAppContext bdpAppContext, String str, JSONObject jSONObject);

    void sendMsgToLynxTmaCoreSync(BdpAppContext bdpAppContext, String str, JSONObject jSONObject);

    void sendOnAppRouteFromWebView(BdpAppContext bdpAppContext, JSONObject jSONObject);

    void setActivityResultListener(Activity activity, IBdpActivityResultListener iBdpActivityResultListener);
}
