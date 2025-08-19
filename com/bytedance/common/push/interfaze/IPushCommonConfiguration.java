package com.bytedance.common.push.interfaze;

import O.O;
import X.C0HZA;
import X.InterfaceC449160Hcd;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.interfaze.SensorAbility;
import com.bytedance.common.model.SyncConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.proxy.IActualObjGetterForHandlerBeDynamicProxy;
import com.bytedance.common.push.user.AccountSDKImpl;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.push.frontier.FrontierStrategy;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public abstract class IPushCommonConfiguration {
    public final String TAG = "IPushCommonConfiguration";

    public boolean addInstrumentationListener(IInstrumentationListener iInstrumentationListener) {
        return false;
    }

    public boolean autoRequestNotificationPermission() {
        return true;
    }

    public boolean defaultEnableUnDuplicateMessage() {
        return false;
    }

    public boolean disableAutoStartChildProcess() {
        return false;
    }

    public boolean enableExceptionInDebugModeWhenFatalError() {
        return true;
    }

    public boolean enableInstrKa() {
        return true;
    }

    public boolean enableMonitorNotificationClick() {
        return false;
    }

    public boolean fixAssociationStartMonitorServiceAnr() {
        return true;
    }

    public int getAppIconResId() {
        return R.drawable.status_icon;
    }

    public IEventReportListener getEventReportListener() {
        return null;
    }

    public InterfaceC449160Hcd getFrontierService() {
        return null;
    }

    public IHostSysAccountConfig getHostSysAccountConfig() {
        return null;
    }

    public IHostWidgetService getHostWidgetService() {
        return null;
    }

    public NetworkClient getNetworkClient() {
        return null;
    }

    public String getSessionId() {
        return "";
    }

    public SyncConfig getSyncConfig() {
        return null;
    }

    public boolean hasAgreedForPrivacyDialog() {
        return true;
    }

    public void invokeActivityLifeCycleMethod(Method method, Activity activity) {
    }

    public boolean isGuestMode() {
        return false;
    }

    public void onRemoteViewsServiceGetView(int i) {
    }

    public boolean optActivityThreadHandlerGetScreenState() {
        return true;
    }

    public boolean optAnr() {
        return false;
    }

    public boolean optMainProcessInitTimeCost() {
        return false;
    }

    public boolean optMainProcessInitTimeCostV2() {
        return false;
    }

    public boolean optUidChangeByHostInvoke() {
        return false;
    }

    public void requestPermissions(Activity activity, String[] strArr, int i) {
    }

    public FrontierStrategy getFrontierMode() {
        return FrontierStrategy.STRATEGY_USE_HOST;
    }

    public IAccountService getAccountService() {
        return new AccountSDKImpl();
    }

    public IActualObjGetterForHandlerBeDynamicProxy getActualObjGetterForHandlerBeDynamicProxy() {
        return new IActualObjGetterForHandlerBeDynamicProxy() { // from class: com.bytedance.common.push.interfaze.IPushCommonConfiguration.2
            @Override // com.bytedance.common.proxy.IActualObjGetterForHandlerBeDynamicProxy
            public IInterface getActualActivityManagerWhenHandlerBeDynamicProxy(IInterface iInterface, IActualObjGetterForHandlerBeDynamicProxy iActualObjGetterForHandlerBeDynamicProxy) {
                C0HZA.LJIIIZ("IActualObjGetterForHandlerBeDynamicProxy", "default empty getActualActivityManagerWhenHandlerBeDynamicProxy");
                return null;
            }

            @Override // com.bytedance.common.proxy.IActualObjGetterForHandlerBeDynamicProxy
            public IBinder getActualBinderWhenHandlerBeDynamicProxy(IBinder iBinder, IActualObjGetterForHandlerBeDynamicProxy iActualObjGetterForHandlerBeDynamicProxy) {
                C0HZA.LIZIZ("IActualObjGetterForHandlerBeDynamicProxy", "default empty getActualBinderWhenHandlerBeDynamicProxy");
                return null;
            }
        };
    }

    public SensorAbility getSensorAbility() {
        return new SensorAbility() { // from class: com.bytedance.common.push.interfaze.IPushCommonConfiguration.1
            @Override // com.bytedance.common.interfaze.SensorAbility
            public Sensor getDefaultSensor(SensorManager sensorManager, int i) {
                C0HZA.LIZIZ("IPushCommonConfiguration", "default SensorAbility#getDefaultSensor");
                return null;
            }

            @Override // com.bytedance.common.interfaze.SensorAbility
            public void unregisterListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor) {
                C0HZA.LIZIZ("IPushCommonConfiguration", "default SensorAbility#unregisterListener");
            }

            @Override // com.bytedance.common.interfaze.SensorAbility
            public boolean registerListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i) {
                C0HZA.LIZIZ("IPushCommonConfiguration", "default SensorAbility#registerListener");
                return false;
            }
        };
    }

    public String getProfileId() {
        IAccountService accountService = getAccountService();
        String strMd5Hex = null;
        if (accountService != null) {
            String secUid = accountService.getSecUid();
            if (!TextUtils.isEmpty(secUid)) {
                try {
                    strMd5Hex = DigestUtils.md5Hex(secUid);
                    C0HZA.LIZIZ("IPushCommonConfiguration", O.C("success md5 sec_uid,sec_uid:", secUid, " profile_id:", strMd5Hex));
                    return strMd5Hex;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.com.pus.interfaze.IPushCommonConfiguration", "getProfileId", "java/lang/Throwable", ProfileManager.VERSION);
                    C0HZA.LJFF("IPushCommonConfiguration", "error when md5 sec_uid ", th);
                }
            }
        }
        return strMd5Hex;
    }

    public Intent registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        if (Build.VERSION.SDK_INT >= 33) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter, 2);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter);
    }
}
