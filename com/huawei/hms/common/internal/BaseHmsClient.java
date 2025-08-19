package com.huawei.hms.common.internal;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.huawei.hms.adapter.AvailableAdapter;
import com.huawei.hms.adapter.BinderAdapter;
import com.huawei.hms.adapter.InnerBinderAdapter;
import com.huawei.hms.adapter.OuterBinderAdapter;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.api.FailedBinderCallBack;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.api.IPCTransport;
import com.huawei.hms.core.aidl.d;
import com.huawei.hms.support.api.client.AidlApiClient;
import com.huawei.hms.support.api.client.SubAppInfo;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.Util;
import java.sql.Timestamp;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public abstract class BaseHmsClient implements AidlApiClient {
    public static BinderAdapter mInnerBinderAdapter;
    public static BinderAdapter mOuterBinderAdapter;
    public String mAppID;
    public final ClientSettings mClientSettings;
    public Handler mConnectTimeoutHandler = null;
    public final Context mContext;
    public volatile d mService;
    public String sessionId;
    public static final Object LOCK_CONNECT_TIMEOUT_HANDLER = new Object();
    public static final AtomicInteger CONN_STATUS = new AtomicInteger(1);
    public static final AtomicInteger INNER_CONN_STATUS = new AtomicInteger(1);

    public interface ConnectionCallbacks {
        void onConnected();

        void onConnectionSuspended(int i);
    }

    public interface OnConnectionFailedListener {
        void onConnectionFailed(ConnectionResult connectionResult);
    }

    public int getMinApkVersion() {
        return 30000000;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getAppID() {
        return this.mAppID;
    }

    public ClientSettings getClientSettings() {
        return this.mClientSettings;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public Context getContext() {
        return this.mContext;
    }

    @Override // com.huawei.hms.support.api.client.AidlApiClient
    public d getService() {
        return this.mService;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getSessionId() {
        return this.sessionId;
    }

    public void onConnecting() {
        connectionConnected();
    }

    private BinderAdapter.BinderCallBack newBinderCallBack() {
        return new BinderAdapter.BinderCallBack() { // from class: com.huawei.hms.common.internal.BaseHmsClient.1
            @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
            public void onTimedDisconnected() {
                BaseHmsClient.this.setConnectStatus(6);
            }

            @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
            public void onBinderFailed(int i) {
                onBinderFailed(i, null);
            }

            @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
            public void onNullBinding(ComponentName componentName) {
                BaseHmsClient.this.setConnectStatus(1);
                BaseHmsClient.this.notifyFailed(10);
            }

            @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
            public void onServiceDisconnected(ComponentName componentName) {
                HMSLog.i("BaseHmsClient", "Enter onServiceDisconnected.");
                BaseHmsClient.this.setConnectStatus(1);
                RequestManager.getHandler().sendEmptyMessage(10013);
            }

            @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                HMSLog.i("BaseHmsClient", "Enter onServiceConnected.");
                BaseHmsClient.this.connectedInternal(iBinder);
            }

            @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
            public void onBinderFailed(int i, Intent intent) {
                if (intent != null) {
                    Activity activeActivity = Util.getActiveActivity(BaseHmsClient.this.getClientSettings().getCpActivity(), BaseHmsClient.this.getContext());
                    if (activeActivity != null) {
                        HMSLog.i("BaseHmsClient", "onBinderFailed: SDK try to resolve and reConnect!");
                        long time = new Timestamp(System.currentTimeMillis()).getTime();
                        FailedBinderCallBack.getInstance().setCallBack(Long.valueOf(time), new FailedBinderCallBack.BinderCallBack() { // from class: com.huawei.hms.common.internal.BaseHmsClient.1.1
                            @Override // com.huawei.hms.api.FailedBinderCallBack.BinderCallBack
                            public void binderCallBack(int i2) {
                                if (i2 != 0) {
                                    BaseHmsClient.this.notifyFailed(new ConnectionResult(10, (PendingIntent) null));
                                    BaseHmsClient.this.mService = null;
                                }
                            }
                        });
                        intent.putExtra("callId", time);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activeActivity, intent);
                        return;
                    }
                    HMSLog.i("BaseHmsClient", "onBinderFailed: return pendingIntent to kit and cp");
                    BaseHmsClient.this.notifyFailed(new ConnectionResult(10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(BaseHmsClient.this.mContext, 11, intent, 67108864)));
                    BaseHmsClient.this.mService = null;
                    return;
                }
                HMSLog.i("BaseHmsClient", "onBinderFailed: intent is null!");
                BaseHmsClient.this.notifyFailed(new ConnectionResult(10, (PendingIntent) null));
                BaseHmsClient.this.mService = null;
            }
        };
    }

    @Override // com.huawei.hms.support.api.client.AidlApiClient
    public List<String> getApiNameList() {
        return this.mClientSettings.getApiName();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getCpID() {
        return this.mClientSettings.getCpID();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getPackageName() {
        return this.mClientSettings.getClientPackageName();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public SubAppInfo getSubAppInfo() {
        return this.mClientSettings.getSubAppID();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getTransportName() {
        return IPCTransport.class.getName();
    }

    public final void checkConnected() {
        if (isConnected()) {
        } else {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    public final void connectionConnected() {
        setConnectStatus(3);
        RequestManager.getHandler().sendEmptyMessage(10011);
    }

    private void cancelConnDelayHandle() {
        synchronized (LOCK_CONNECT_TIMEOUT_HANDLER) {
            Handler handler = this.mConnectTimeoutHandler;
            if (handler != null) {
                QmiHandler.removeMessages2(handler, 2);
                this.mConnectTimeoutHandler = null;
            }
        }
    }

    private void unBindAdapter() {
        if (this.mClientSettings.isUseInnerHms()) {
            BinderAdapter binderAdapter = mInnerBinderAdapter;
            if (binderAdapter != null) {
                binderAdapter.unBind();
                return;
            }
            return;
        }
        BinderAdapter binderAdapter2 = mOuterBinderAdapter;
        if (binderAdapter2 != null) {
            binderAdapter2.unBind();
        }
    }

    public int getConnectionStatus() {
        AtomicInteger atomicInteger;
        if (this.mClientSettings.isUseInnerHms()) {
            atomicInteger = INNER_CONN_STATUS;
        } else {
            atomicInteger = CONN_STATUS;
        }
        return atomicInteger.get();
    }

    public String getServiceAction() {
        HMSPackageManager hMSPackageManager = HMSPackageManager.getInstance(this.mContext);
        if (this.mClientSettings.isUseInnerHms()) {
            return hMSPackageManager.getInnerServiceAction();
        }
        return hMSPackageManager.getServiceAction();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public boolean isConnected() {
        if (this.mClientSettings.isUseInnerHms()) {
            if (INNER_CONN_STATUS.get() == 3) {
                return true;
            }
            return false;
        }
        if (CONN_STATUS.get() == 3) {
            return true;
        }
        return false;
    }

    public boolean isConnecting() {
        AtomicInteger atomicInteger;
        if (this.mClientSettings.isUseInnerHms()) {
            atomicInteger = INNER_CONN_STATUS;
        } else {
            atomicInteger = CONN_STATUS;
        }
        if (atomicInteger.get() == 5) {
            return true;
        }
        return false;
    }

    private void tryUnBind() {
        HMSLog.w("BaseHmsClient", "Failed to get service as interface, trying to unbind.");
        if (this.mClientSettings.isUseInnerHms()) {
            BinderAdapter binderAdapter = mInnerBinderAdapter;
            if (binderAdapter == null) {
                HMSLog.w("BaseHmsClient", "mInnerBinderAdapter is null.");
                return;
            }
            binderAdapter.unBind();
        } else {
            BinderAdapter binderAdapter2 = mOuterBinderAdapter;
            if (binderAdapter2 == null) {
                HMSLog.w("BaseHmsClient", "mOuterBinderAdapter is null.");
                return;
            }
            binderAdapter2.unBind();
        }
        setConnectStatus(1);
        notifyFailed(10);
    }

    public void bindCoreService() {
        String innerHmsPkg = this.mClientSettings.getInnerHmsPkg();
        String serviceAction = getServiceAction();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter bindCoreService, packageName is ");
        sb.append(innerHmsPkg);
        sb.append(", serviceAction is ");
        sb.append(serviceAction);
        HMSLog.i("BaseHmsClient", StringBuilderCache.release(sb));
        bindCoreInternal(innerHmsPkg, serviceAction);
    }

    public void disconnect() {
        AtomicInteger atomicInteger;
        if (this.mClientSettings.isUseInnerHms()) {
            atomicInteger = INNER_CONN_STATUS;
        } else {
            atomicInteger = CONN_STATUS;
        }
        int i = atomicInteger.get();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Enter disconnect, Connection Status: ");
        sb.append(i);
        HMSLog.i("BaseHmsClient", StringBuilderCache.release(sb));
        if (i != 1) {
            if (i != 3) {
                if (i == 5) {
                    cancelConnDelayHandle();
                    setConnectStatus(1);
                    return;
                }
                return;
            }
            unBindAdapter();
            setConnectStatus(1);
        }
    }

    public BinderAdapter getAdapter() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAdapter:isInner:");
        sb.append(this.mClientSettings.isUseInnerHms());
        sb.append(", mInnerBinderAdapter:");
        sb.append(mInnerBinderAdapter);
        sb.append(", mOuterBinderAdapter:");
        sb.append(mOuterBinderAdapter);
        HMSLog.i("BaseHmsClient", StringBuilderCache.release(sb));
        if (this.mClientSettings.isUseInnerHms()) {
            return mInnerBinderAdapter;
        }
        return mOuterBinderAdapter;
    }

    public void setService(d dVar) {
        this.mService = dVar;
    }

    public void connect(int i) {
        checkAvailabilityAndConnect(i, false);
    }

    public void connectedInternal(IBinder iBinder) {
        this.mService = d.a.a(iBinder);
        if (this.mService == null) {
            HMSLog.e("BaseHmsClient", "mService is null, try to unBind.");
            tryUnBind();
        } else {
            onConnecting();
        }
    }

    public void setConnectStatus(int i) {
        if (this.mClientSettings.isUseInnerHms()) {
            INNER_CONN_STATUS.set(i);
        } else {
            CONN_STATUS.set(i);
        }
    }

    public void notifyFailed(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyFailed result: ");
        sb.append(i);
        HMSLog.i("BaseHmsClient", StringBuilderCache.release(sb));
        Message message = new Message();
        message.what = 10012;
        message.arg1 = i;
        RequestManager.getHandler().sendMessage(message);
    }

    public void notifyFailed(ConnectionResult connectionResult) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyFailed result: ");
        sb.append(connectionResult.getErrorCode());
        HMSLog.i("BaseHmsClient", StringBuilderCache.release(sb));
        Message message = new Message();
        message.what = 10012;
        message.obj = connectionResult;
        RequestManager.getHandler().sendMessage(message);
    }

    public void connect(int i, boolean z) {
        checkAvailabilityAndConnect(i, z);
    }

    private void bindCoreInternal(String str, String str2) {
        if (this.mClientSettings.isUseInnerHms()) {
            mInnerBinderAdapter = InnerBinderAdapter.getInstance(this.mContext, str2, str);
            if (isConnected()) {
                HMSLog.i("BaseHmsClient", "The binder is already connected.");
                getAdapter().updateDelayTask();
                connectedInternal(getAdapter().getServiceBinder());
                return;
            } else {
                setConnectStatus(5);
                mInnerBinderAdapter.binder(newBinderCallBack());
                return;
            }
        }
        mOuterBinderAdapter = OuterBinderAdapter.getInstance(this.mContext, str2, str);
        if (isConnected()) {
            HMSLog.i("BaseHmsClient", "The binder is already connected.");
            getAdapter().updateDelayTask();
            connectedInternal(getAdapter().getServiceBinder());
        } else {
            setConnectStatus(5);
            mOuterBinderAdapter.binder(newBinderCallBack());
        }
    }

    private void notice(AvailableAdapter availableAdapter, int i) {
        HMSLog.i("BaseHmsClient", "enter notice");
        if (!getClientSettings().isHasActivity()) {
            if (i == 29) {
                i = 9;
            }
            notifyFailed(new ConnectionResult(26, HuaweiApiAvailability.getInstance().getErrPendingIntent(this.mContext, i, 0)));
        } else {
            Activity activeActivity = Util.getActiveActivity(getClientSettings().getCpActivity(), getContext());
            if (activeActivity != null) {
                availableAdapter.startNotice(activeActivity, new AvailableAdapter.AvailableCallBack() { // from class: com.huawei.hms.common.internal.BaseHmsClient.2
                    @Override // com.huawei.hms.adapter.AvailableAdapter.AvailableCallBack
                    public void onComplete(int i2) {
                        BaseHmsClient.this.notifyFailed(i2);
                    }
                });
            } else {
                notifyFailed(26);
            }
        }
    }

    private void resolution(AvailableAdapter availableAdapter, int i) {
        HMSLog.i("BaseHmsClient", "enter HmsCore resolution");
        if (!getClientSettings().isHasActivity()) {
            notifyFailed(new ConnectionResult(26, HuaweiApiAvailability.getInstance().getErrPendingIntent(this.mContext, i, 0)));
            return;
        }
        Activity activeActivity = Util.getActiveActivity(getClientSettings().getCpActivity(), getContext());
        if (activeActivity != null) {
            availableAdapter.startResolution(activeActivity, new AvailableAdapter.AvailableCallBack() { // from class: com.huawei.hms.common.internal.BaseHmsClient.3
                @Override // com.huawei.hms.adapter.AvailableAdapter.AvailableCallBack
                public void onComplete(int i2) {
                    if (i2 == 0) {
                        BaseHmsClient.this.bindCoreService();
                    } else {
                        BaseHmsClient.this.notifyFailed(i2);
                    }
                }
            });
        } else {
            notifyFailed(26);
        }
    }

    private void checkAvailabilityAndConnect(int i, boolean z) {
        AtomicInteger atomicInteger;
        HMSLog.i("BaseHmsClient", "====== HMSSDK version: 60400302 ======");
        if (this.mClientSettings.isUseInnerHms()) {
            atomicInteger = INNER_CONN_STATUS;
        } else {
            atomicInteger = CONN_STATUS;
        }
        int i2 = atomicInteger.get();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Enter connect, Connection Status: ");
        sb.append(i2);
        HMSLog.i("BaseHmsClient", StringBuilderCache.release(sb));
        if (!z && (i2 == 3 || i2 == 5)) {
            return;
        }
        if (getMinApkVersion() > i) {
            i = getMinApkVersion();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("connect minVersion:");
        sb2.append(i);
        sb2.append(" packageName:");
        sb2.append(this.mClientSettings.getInnerHmsPkg());
        HMSLog.i("BaseHmsClient", StringBuilderCache.release(sb2));
        if (this.mContext.getPackageName().equals(this.mClientSettings.getInnerHmsPkg())) {
            HMSLog.i("BaseHmsClient", "service packageName is same, bind core service return");
            bindCoreService();
            return;
        }
        if (Util.isAvailableLibExist(this.mContext)) {
            AvailableAdapter availableAdapter = new AvailableAdapter(i);
            int iIsHuaweiMobileServicesAvailable = availableAdapter.isHuaweiMobileServicesAvailable(this.mContext);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("check available result: ");
            sb3.append(iIsHuaweiMobileServicesAvailable);
            HMSLog.i("BaseHmsClient", StringBuilderCache.release(sb3));
            if (iIsHuaweiMobileServicesAvailable == 0) {
                bindCoreService();
                return;
            }
            if (availableAdapter.isUserResolvableError(iIsHuaweiMobileServicesAvailable)) {
                HMSLog.i("BaseHmsClient", "bindCoreService3.0 fail, start resolution now.");
                resolution(availableAdapter, iIsHuaweiMobileServicesAvailable);
                return;
            } else {
                if (availableAdapter.isUserNoticeError(iIsHuaweiMobileServicesAvailable)) {
                    HMSLog.i("BaseHmsClient", "bindCoreService3.0 fail, start notice now.");
                    notice(availableAdapter, iIsHuaweiMobileServicesAvailable);
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("bindCoreService3.0 fail: ");
                sb4.append(iIsHuaweiMobileServicesAvailable);
                sb4.append(" is not resolvable.");
                HMSLog.i("BaseHmsClient", StringBuilderCache.release(sb4));
                notifyFailed(iIsHuaweiMobileServicesAvailable);
                return;
            }
        }
        int iIsHuaweiMobileServicesAvailable2 = HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(this.mContext, i);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("HuaweiApiAvailability check available result: ");
        sb5.append(iIsHuaweiMobileServicesAvailable2);
        HMSLog.i("BaseHmsClient", StringBuilderCache.release(sb5));
        if (iIsHuaweiMobileServicesAvailable2 == 0) {
            bindCoreService();
        } else {
            notifyFailed(iIsHuaweiMobileServicesAvailable2);
        }
    }

    public BaseHmsClient(Context context, ClientSettings clientSettings, OnConnectionFailedListener onConnectionFailedListener, ConnectionCallbacks connectionCallbacks) {
        this.mContext = context;
        this.mClientSettings = clientSettings;
        this.mAppID = clientSettings.getAppID();
    }
}
