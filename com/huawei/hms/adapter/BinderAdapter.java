package com.huawei.hms.adapter;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.huawei.hms.api.BindingFailedResolution;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Util;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes3.dex */
public class BinderAdapter implements ServiceConnection {
    public AsyncContext _async_context;
    public BinderCallBack callback;
    public final String mAction;
    public Context mContext;
    public final String mService;
    public IBinder serviceBinder;
    public final Object LOCK_CONNECT_TIMEOUT_HANDLER = new Object();
    public boolean bindFail = false;
    public Handler mBinderTimeoutHandler = null;
    public Handler delayDisconnectHandler = null;

    public interface BinderCallBack {
        void onBinderFailed(int i);

        void onBinderFailed(int i, Intent intent);

        void onNullBinding(ComponentName componentName);

        void onServiceConnected(ComponentName componentName, IBinder iBinder);

        void onServiceDisconnected(ComponentName componentName);

        void onTimedDisconnected();
    }

    /* renamed from: com_huawei_hms_adapter_BinderAdapter_-197343135_android_content_pm_ApplicationInfo_packageName, reason: not valid java name */
    public static String m693x7f2b0d0b(ApplicationInfo applicationInfo) {
        if (HeliosOptimize.shouldSkip(101319, applicationInfo)) {
            return applicationInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101319, applicationInfo, objArr)) {
            return applicationInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-197343135);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = applicationInfo.packageName;
        heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, str, extraInfo, true);
        return str;
    }

    public int getConnTimeOut() {
        return 0;
    }

    public int getMsgDelayDisconnect() {
        return 0;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_huawei_hms_adapter_BinderAdapter_fork_by_transmit_onServiceConnected(componentName, iBinder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public BinderCallBack getCallBack() {
        return this.callback;
    }

    public IBinder getServiceBinder() {
        return this.serviceBinder;
    }

    public void unBind() {
        Util.unBindServiceCatchException(this.mContext, this);
    }

    public void binderServiceFailed() {
        BinderCallBack callBack = getCallBack();
        if (callBack != null) {
            callBack.onBinderFailed(-1);
        }
    }

    private void cancelConnDelayHandle() {
        synchronized (this.LOCK_CONNECT_TIMEOUT_HANDLER) {
            Handler handler = this.mBinderTimeoutHandler;
            if (handler != null) {
                QmiHandler.removeMessages2(handler, getConnTimeOut());
                this.mBinderTimeoutHandler = null;
            }
        }
    }

    private void delayedUnbind() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: com.huawei.hms.adapter.BinderAdapter.2
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    return com_huawei_hms_adapter_BinderAdapter$2_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public boolean com_huawei_hms_adapter_BinderAdapter$2_fork_by_async_handleMessage(Message message) {
                if (message != null && message.what == BinderAdapter.this.getMsgDelayDisconnect()) {
                    HMSLog.i("BinderAdapter", "The serviceConnection has been bind for 60s, need to unbind.");
                    BinderAdapter.this.unBind();
                    BinderCallBack callBack = BinderAdapter.this.getCallBack();
                    if (callBack != null) {
                        callBack.onTimedDisconnected();
                        return true;
                    }
                    return true;
                }
                return false;
            }
        });
        QmiHandler.setName2(transmitHandler, "BinderAdapter_delayedUnbind_delayDisconnectHandler");
        this.delayDisconnectHandler = transmitHandler;
        transmitHandler.sendEmptyMessageDelayed(getMsgDelayDisconnect(), 60000L);
    }

    private void removeDelayDisconnectTask() {
        HMSLog.d("BinderAdapter", "removeDelayDisconnectTask.");
        synchronized (BinderAdapter.class) {
            Handler handler = this.delayDisconnectHandler;
            if (handler != null) {
                QmiHandler.removeMessages2(handler, getMsgDelayDisconnect());
            }
        }
    }

    private void bindCoreService() {
        if (TextUtils.isEmpty(this.mAction) || TextUtils.isEmpty(this.mService)) {
            getBindFailPendingIntent();
        }
        Intent intent = new Intent(this.mAction);
        intent.setPackage(this.mService);
        synchronized (this.LOCK_CONNECT_TIMEOUT_HANDLER) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.mContext, intent, this, 1)) {
                postConnDelayHandle();
            } else {
                this.bindFail = true;
                getBindFailPendingIntent();
            }
        }
    }

    private void getBindFailPendingIntent() {
        HMSLog.e("BinderAdapter", "In connect, bind core service fail");
        ComponentName componentName = new ComponentName(m693x7f2b0d0b(this.mContext.getApplicationInfo()), "com.huawei.hms.activity.BridgeActivity");
        Intent intent = new Intent();
        intent.setComponent(componentName);
        intent.putExtra("intent.extra.DELEGATE_CLASS_OBJECT", BindingFailedResolution.class.getName());
        BinderCallBack callBack = getCallBack();
        if (callBack != null) {
            callBack.onBinderFailed(-1, intent);
        }
    }

    private void postConnDelayHandle() {
        Handler handler = this.mBinderTimeoutHandler;
        if (handler != null) {
            QmiHandler.removeMessages2(handler, getConnTimeOut());
        } else {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: com.huawei.hms.adapter.BinderAdapter.1
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        return com_huawei_hms_adapter_BinderAdapter$1_fork_by_async_handleMessage(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                public boolean com_huawei_hms_adapter_BinderAdapter$1_fork_by_async_handleMessage(Message message) {
                    if (message != null && message.what == BinderAdapter.this.getConnTimeOut()) {
                        HMSLog.e("BinderAdapter", "In connect, bind core service time out");
                        BinderAdapter.this.binderServiceFailed();
                        return true;
                    }
                    return false;
                }
            });
            QmiHandler.setName2(transmitHandler, "BinderAdapter_postConnDelayHandle_mBinderTimeoutHandler");
            this.mBinderTimeoutHandler = transmitHandler;
        }
        this.mBinderTimeoutHandler.sendEmptyMessageDelayed(getConnTimeOut(), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public void updateDelayTask() {
        HMSLog.d("BinderAdapter", "updateDelayTask.");
        synchronized (BinderAdapter.class) {
            Handler handler = this.delayDisconnectHandler;
            if (handler != null) {
                QmiHandler.removeMessages2(handler, getMsgDelayDisconnect());
                this.delayDisconnectHandler.sendEmptyMessageDelayed(getMsgDelayDisconnect(), 60000L);
            }
        }
    }

    public void binder(BinderCallBack binderCallBack) {
        if (binderCallBack == null) {
            return;
        }
        this.callback = binderCallBack;
        bindCoreService();
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        HMSLog.e("BinderAdapter", "Enter onNullBinding, than unBind.");
        if (this.bindFail) {
            this.bindFail = false;
            return;
        }
        unBind();
        cancelConnDelayHandle();
        BinderCallBack callBack = getCallBack();
        if (callBack != null) {
            callBack.onNullBinding(componentName);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        HMSLog.i("BinderAdapter", "Enter onServiceDisconnected.");
        BinderCallBack callBack = getCallBack();
        if (callBack != null) {
            callBack.onServiceDisconnected(componentName);
        }
        removeDelayDisconnectTask();
    }

    public void com_huawei_hms_adapter_BinderAdapter_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HMSLog.i("BinderAdapter", "BinderAdapter Enter onServiceConnected.");
        this.serviceBinder = iBinder;
        cancelConnDelayHandle();
        BinderCallBack callBack = getCallBack();
        if (callBack != null) {
            callBack.onServiceConnected(componentName, iBinder);
        }
        delayedUnbind();
    }

    public BinderAdapter(Context context, String str, String str2) {
        this.mContext = context;
        this.mAction = str;
        this.mService = str2;
    }
}
