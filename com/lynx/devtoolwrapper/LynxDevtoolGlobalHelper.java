package com.lynx.devtoolwrapper;

import X.C2293051EiS;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.service.ILynxDevToolService;
import com.lynx.tasm.service.LynxServiceCenter;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class LynxDevtoolGlobalHelper {
    public static ILynxDevToolService sDevToolService;
    public Map<String, String> mAppInfo;
    public Context mContext;
    public boolean remoteDebugAvailable;

    public void showDebugView(ViewGroup viewGroup) {
    }

    public static LynxDevtoolGlobalHelper getInstance() {
        return C2293051EiS.LIZ;
    }

    public boolean isRemoteDebugAvailable() {
        return this.remoteDebugAvailable;
    }

    public LynxDevtoolGlobalHelper() {
        HashMap map = new HashMap();
        this.mAppInfo = map;
        map.put("sdkVersion", LynxEnv.inst().getLynxVersion());
        initRemoteDebugIfNecessary();
        sDevToolService = (ILynxDevToolService) LynxServiceCenter.inst().getService(ILynxDevToolService.class);
    }

    private boolean initRemoteDebugIfNecessary() {
        if (!LynxEnv.inst().isNativeLibraryLoaded()) {
            Context context = this.mContext;
            if (context != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, "Lynx initialization not finished!", 0));
            }
            LLog.w("LynxDevtoolGlobalHelper", "liblynx.so not loaded!");
            return false;
        }
        if (this.remoteDebugAvailable) {
            return true;
        }
        if (LynxEnv.inst().isLaunchRecordEnabled()) {
            ILynxDevToolService iLynxDevToolService = sDevToolService;
            if (iLynxDevToolService != null) {
                iLynxDevToolService.globalDebugBridgeStartRecord();
            } else {
                LLog.e("LynxDevtoolGlobalHelper", "failed to get DevToolService");
                return this.remoteDebugAvailable;
            }
        }
        this.remoteDebugAvailable = true;
        return true;
    }

    public void registerCardListener(LynxDevtoolCardListener lynxDevtoolCardListener) {
        if (!initRemoteDebugIfNecessary()) {
            return;
        }
        ILynxDevToolService iLynxDevToolService = sDevToolService;
        if (iLynxDevToolService != null) {
            iLynxDevToolService.globalDebugBridgeRegisterCardListener(lynxDevtoolCardListener);
        } else {
            LLog.e("LynxDevtoolGlobalHelper", "failed to get DevToolService");
        }
    }

    public void setContext(Context context) {
        this.mContext = context;
        if (!initRemoteDebugIfNecessary()) {
            return;
        }
        ILynxDevToolService iLynxDevToolService = sDevToolService;
        if (iLynxDevToolService != null) {
            iLynxDevToolService.globalDebugBridgeSetContext(context);
        } else {
            LLog.e("LynxDevtoolGlobalHelper", "failed to get DevToolService");
        }
    }

    public boolean shouldPrepareRemoteDebug(String str) {
        if (!initRemoteDebugIfNecessary()) {
            return false;
        }
        ILynxDevToolService iLynxDevToolService = sDevToolService;
        if (iLynxDevToolService != null) {
            return iLynxDevToolService.globalDebugBridgeShouldPrepareRemoteDebug(str).booleanValue();
        }
        LLog.e("LynxDevtoolGlobalHelper", "failed to get DevToolService");
        return false;
    }

    public boolean prepareRemoteDebug(String str) {
        if (!initRemoteDebugIfNecessary()) {
            return false;
        }
        if (!LynxEnv.inst().isLynxDebugEnabled()) {
            Context context = this.mContext;
            if (context != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, "Debugging not supported in this package", 0));
            }
            LLog.w("LynxDevtoolGlobalHelper", "Debugging not supported in this package");
            return false;
        }
        if (!LynxEnv.inst().isDevtoolEnabled() && !LynxEnv.inst().isDevtoolEnabledForDebuggableView()) {
            Context context2 = this.mContext;
            if (context2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context2, "DevTool not enabled, turn on the switch!", 0));
            }
            LLog.w("LynxDevtoolGlobalHelper", "DevTool not enabled, turn on the switch!");
            return false;
        }
        setAppInfo(this.mContext, (Map<String, String>) null);
        ILynxDevToolService iLynxDevToolService = sDevToolService;
        if (iLynxDevToolService != null) {
            return iLynxDevToolService.globalDebugBridgePrepareRemoteDebug(str).booleanValue();
        }
        LLog.e("LynxDevtoolGlobalHelper", "failed to get DevToolService");
        return false;
    }

    public void setAppInfo(String str, String str2) {
        setAppInfo(null, str, str2);
    }

    public void setAppInfo(Context context, Map<String, String> map) {
        if (map != null) {
            this.mAppInfo.putAll(map);
        }
        if (!initRemoteDebugIfNecessary()) {
            return;
        }
        ILynxDevToolService iLynxDevToolService = sDevToolService;
        if (iLynxDevToolService != null) {
            iLynxDevToolService.globalDebugBridgeSetAppInfo(context, this.mAppInfo);
        } else {
            LLog.e("LynxDevtoolGlobalHelper", "failed to get DevToolService");
        }
    }

    public void onPerfMetricsEvent(String str, JSONObject jSONObject, int i) {
        if (!this.remoteDebugAvailable) {
            return;
        }
        ILynxDevToolService iLynxDevToolService = sDevToolService;
        if (iLynxDevToolService != null) {
            iLynxDevToolService.globalDebugBridgeOnPerfMetricsEvent(str, jSONObject, i);
        } else {
            LLog.e("LynxDevtoolGlobalHelper", "failed to get DevToolService");
        }
    }

    public void setAppInfo(Context context, String str, String str2) {
        HashMap map = new HashMap();
        map.put("App", str);
        map.put("AppVersion", str2);
        setAppInfo(context, map);
    }
}
