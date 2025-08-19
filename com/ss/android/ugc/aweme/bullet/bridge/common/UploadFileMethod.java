package com.ss.android.ugc.aweme.bullet.bridge.common;

import X.AbstractC1506330pC0;
import X.C536730Kua;
import X.C536860Kun;
import X.InterfaceC537170KvI;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.fe.method.H5UploadFileMethod;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class UploadFileMethod extends AbstractC1506330pC0 {
    public ContextProviderFactory contextProviderFactory;
    public WeakReference<Context> mContextRef;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public String getName() {
        return "uploadFile";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public UploadFileMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        this.contextProviderFactory = contextProviderFactory;
        if (getContext() != null) {
            this.mContextRef = new WeakReference<>(getContext());
        }
    }

    @Override // X.AbstractC1506330pC0
    public void handle(JSONObject jSONObject, InterfaceC537170KvI interfaceC537170KvI) {
        KitType hybridType = getHybridType();
        if (hybridType == KitType.WEB) {
            JsMsg webJsMsg = getWebJsMsg(jSONObject);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("res");
            IBulletContainer iBulletContainer = (IBulletContainer) this.contextProviderFactory.provideInstance(IBulletContainer.class);
            IESJsBridge iESJsBridge = (IESJsBridge) this.contextProviderFactory.provideInstance(IESJsBridge.class);
            if (jSONObjectOptJSONObject != null) {
                WeakReference<Context> weakReference = this.mContextRef;
                if (weakReference != null && iESJsBridge != null) {
                    try {
                        new H5UploadFileMethod(weakReference, iESJsBridge).call(webJsMsg, jSONObjectOptJSONObject);
                        interfaceC537170KvI.onSuccess(null);
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.com.UploadFileMethod", "h", "java/lang/Exception", ProfileManager.VERSION);
                        interfaceC537170KvI.onFailed(0, e.getMessage());
                        return;
                    }
                }
                return;
            }
            WeakReference<Context> weakReference2 = this.mContextRef;
            if (weakReference2 != null && iBulletContainer != null) {
                try {
                    new C536860Kun(weakReference2, iBulletContainer).call(webJsMsg, new JSONObject());
                    interfaceC537170KvI.onSuccess(null);
                    return;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.br.com.UploadFileMethod", "h", "java/lang/Exception", ProfileManager.VERSION);
                    interfaceC537170KvI.onFailed(0, e2.getMessage());
                    return;
                }
            }
            return;
        }
        if (hybridType == KitType.LYNX) {
            try {
                new C536730Kua(this.contextProviderFactory).handle(jSONObject, interfaceC537170KvI);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.bul.br.com.UploadFileMethod", "h", "java/lang/Exception", ProfileManager.VERSION);
                interfaceC537170KvI.onFailed(0, e3.getMessage());
            }
        }
    }
}
