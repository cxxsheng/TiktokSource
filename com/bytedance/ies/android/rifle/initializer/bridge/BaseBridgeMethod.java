package com.bytedance.ies.android.rifle.initializer.bridge;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.bridge.ContainerBridgeMethod;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public abstract class BaseBridgeMethod extends ContainerBridgeMethod implements StatefulMethod, ByteXGenericLifecycleObserver {

    public interface IReturn {
        void onFailed(int i, String str);

        void onRawSuccess(JSONObject jSONObject);

        void onSuccess(Object obj);

        void onSuccess(Object obj, int i, String str);
    }

    public void handle(JSONObject jSONObject, IReturn iReturn) {
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final IBulletContainer getIBulletContainer() {
        return (IBulletContainer) getContextProviderFactory().provideInstance(IBulletContainer.class);
    }

    public final IESJsBridge getJsBridge() {
        return (IESJsBridge) getContextProviderFactory().provideInstance(IESJsBridge.class);
    }

    public final SchemaModelUnion getSchemaModelUnion() {
        IBulletContainer iBulletContainer = getIBulletContainer();
        if (iBulletContainer != null) {
            return iBulletContainer.getSchemaModelUnion();
        }
        return null;
    }

    public final KitType getHybridType() {
        IKitViewService kitView;
        KitType kitType;
        IBulletContainer iBulletContainer = getIBulletContainer();
        if (iBulletContainer != null && (kitView = iBulletContainer.getKitView()) != null && (kitType = kitView.getKitType()) != null) {
            return kitType;
        }
        return KitType.LYNX;
    }

    public final IMonitorReportService getMonitorService() {
        IBulletContainer iBulletContainer = getIBulletContainer();
        if (iBulletContainer != null) {
            return (IMonitorReportService) iBulletContainer.getBulletService(IMonitorReportService.class);
        }
        return null;
    }

    public BaseBridgeMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
    }

    public final <T extends ISchemaModel> T getExtraParamsBundleByType(Class<T> cls) {
        IBulletContainer iBulletContainer = getIBulletContainer();
        if (iBulletContainer != null) {
            return (T) iBulletContainer.extraSchemaModelOfType(cls);
        }
        return null;
    }

    public final Activity getActivityById(String str) {
        IBulletContainer iBulletContainer;
        IBulletActivityWrapper activityWrapper;
        if (str == null || (iBulletContainer = (IBulletContainer) getContextProviderFactory().provideInstance(IBulletContainer.class)) == null || (activityWrapper = iBulletContainer.getActivityWrapper()) == null) {
            return null;
        }
        return activityWrapper.getActivity();
    }

    public final JsMsg getWebJsMsg(JSONObject jSONObject) {
        JsMsg jsMsg = new JsMsg();
        jsMsg.params = jSONObject;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("jsMsg");
        if (jSONObjectOptJSONObject != null) {
            jsMsg.type = jSONObjectOptJSONObject.optString("type");
            jsMsg.func = jSONObjectOptJSONObject.optString("func");
            jsMsg.callback_id = jSONObjectOptJSONObject.optString("callback_id");
            jsMsg.version = jSONObjectOptJSONObject.optInt("version");
            jsMsg.needCallback = jSONObjectOptJSONObject.optBoolean("needCallback");
            jsMsg.permissionGroup = jSONObjectOptJSONObject.optString("permissionGroup");
        }
        return jsMsg;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
    public void handle(JSONObject jSONObject, final IBridgeMethod.ICallback iCallback) {
        handle(jSONObject, new IReturn() { // from class: X.0hfi
            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod.IReturn
            public final void onRawSuccess(JSONObject jSONObject2) {
                if (jSONObject2 != null) {
                    try {
                        iCallback.onComplete(jSONObject2);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.br.BaseBridgeMethod$handle$1", "onRawSuccess", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod.IReturn
            public final void onSuccess(Object obj) throws JSONException {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", 1);
                    jSONObject2.put("data", obj);
                    iCallback.onComplete(jSONObject2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.br.BaseBridgeMethod$handle$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod.IReturn
            public final void onFailed(int i, String str) {
                IBridgeMethod.ICallback iCallback2 = iCallback;
                if (str == null) {
                    str = "";
                }
                iCallback2.onError(i, str);
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod.IReturn
            public final void onSuccess(Object obj, int i, String str) throws JSONException {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", i);
                    jSONObject2.put("msg", str);
                    jSONObject2.put("data", obj);
                    iCallback.onComplete(jSONObject2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.br.BaseBridgeMethod$handle$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
    }

    public final void sendEvent(final String str, final JSONObject jSONObject) {
        IBulletContainer iBulletContainer = getIBulletContainer();
        if (iBulletContainer != null) {
            iBulletContainer.onEvent(new IEvent(str, jSONObject) { // from class: X.0pH9
                public final String LIZ;
                public final JSONObject LIZIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return this.LIZ;
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZIZ;
                }

                {
                    this.LIZ = str;
                    this.LIZIZ = jSONObject;
                }
            });
        }
    }
}
