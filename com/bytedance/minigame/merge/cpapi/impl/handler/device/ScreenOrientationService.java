package com.bytedance.minigame.merge.cpapi.impl.handler.device;

import X.InterfaceC490030J3m;
import android.app.Activity;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.minigame.merge.appbase.core.GameAppInfo;
import com.minigame.merge.miniapp.extraWeb.control.DebugWebViewControl;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ScreenOrientationService extends ContextService<BdpAppContext> {
    public final List<Function1<Boolean, Unit>> cbList;
    public InterfaceC490030J3m iClodBridge;
    public final List<OnScreenOrientationChangedListener> listeners;

    public final InterfaceC490030J3m getIClodBridge() {
        return this.iClodBridge;
    }

    private final String getValueFromOrientation() {
        WindowManager windowManager;
        Display defaultDisplay;
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null && (windowManager = currentActivity.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            int rotation = defaultDisplay.getRotation();
            if (rotation != 1) {
                if (rotation == 2 || rotation != 3) {
                    return "portrait";
                }
                return "landscapeReverse";
            }
            return "landscape";
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onScreenOrientationChanged() {
        boolean zAreEqual;
        String valueFromOrientation = getValueFromOrientation();
        if (((SwitchManager) getAppContext().getService(SwitchManager.class)).isVConsoleSwitchOn()) {
            ((DebugWebViewControl) getAppContext().getService(DebugWebViewControl.class)).onScreenOrientationChanged(valueFromOrientation);
        }
        Iterator<T> it = this.cbList.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(Boolean.TRUE);
        }
        this.cbList.clear();
        for (OnScreenOrientationChangedListener onScreenOrientationChangedListener : this.listeners) {
            if (Intrinsics.areEqual(valueFromOrientation, "landscape")) {
                zAreEqual = 1;
            } else {
                zAreEqual = Intrinsics.areEqual(valueFromOrientation, "landscapeReverse");
            }
            onScreenOrientationChangedListener.onScreenOrientationChanged(!zAreEqual);
        }
        JsRuntime jsRuntime = ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).getJsRuntime();
        if (jsRuntime != null) {
            SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
            sandboxJsonObject.put("value", valueFromOrientation);
            jsRuntime.sendJsonDataToJsCore("onDeviceOrientationChange", sandboxJsonObject.toJson(), null).start();
        }
        InterfaceC490030J3m interfaceC490030J3m = this.iClodBridge;
        if (interfaceC490030J3m != null) {
            SandboxJsonObject sandboxJsonObject2 = new SandboxJsonObject();
            sandboxJsonObject2.put("value", valueFromOrientation);
            interfaceC490030J3m.call("onDeviceOrientationChange", sandboxJsonObject2.toJson());
        }
    }

    public final void setIClodBridge(InterfaceC490030J3m interfaceC490030J3m) {
        this.iClodBridge = interfaceC490030J3m;
    }

    public final void registerOnScreenOrientationChangedListener(OnScreenOrientationChangedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.add(listener);
    }

    public final void unregisterOnScreenOrientationChangedListener(OnScreenOrientationChangedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.remove(listener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenOrientationService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.cbList = new ArrayList();
        this.listeners = new ArrayList();
    }

    public final void setScreenOrientation(boolean z, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null) {
            if (getAppContext().getAppInfo().isLandScape() == z) {
                callback.invoke(Boolean.TRUE);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(currentActivity, !z ? 1 : 0);
            IAppInfo appInfo = getAppContext().getAppInfo();
            Intrinsics.checkNotNull(appInfo, "null cannot be cast to non-null type com.bytedance.minigame.merge.appbase.core.GameAppInfo");
            ((GameAppInfo) appInfo).setCurIsLandscape(Boolean.valueOf(z));
            this.cbList.add(callback);
            return;
        }
        callback.invoke(Boolean.FALSE);
    }
}
