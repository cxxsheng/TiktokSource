package com.huawei.nfc.sdk.service;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.huawei.nfc.sdk.service.ICUPOnlinePayCallBackService;
import com.huawei.nfc.sdk.service.ICUPOnlinePayService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;

/* loaded from: classes41.dex */
public class HwOpenPayTask {
    public boolean haveInitService;
    public WeakReference mContext;
    public ICUPOnlinePayService mOpenService;
    public IHwPayResultCallBack payResultCallBack;
    public IHwResultCallBack resultCallBack;
    public final byte[] lock = new byte[0];
    public ServiceConnection mNfcServiceConnection = new MyServiceConnection();
    public ICUPOnlinePayCallBackService hwPayCallBackService = new ICUPOnlinePayCallBackService.Stub() { // from class: com.huawei.nfc.sdk.service.HwOpenPayTask.1
        @Override // com.huawei.nfc.sdk.service.ICUPOnlinePayCallBackService
        public void onError(String str, String str2) {
            IHwPayResultCallBack iHwPayResultCallBack = HwOpenPayTask.this.payResultCallBack;
            if (iHwPayResultCallBack != null) {
                iHwPayResultCallBack.onError(str, str2);
                HwOpenPayTask.this.payResultCallBack = null;
            }
            HwOpenPayTask hwOpenPayTask = HwOpenPayTask.this;
            if (hwOpenPayTask.haveInitService) {
                hwOpenPayTask.disConnect();
            }
        }

        @Override // com.huawei.nfc.sdk.service.ICUPOnlinePayCallBackService
        public void onResult(Bundle bundle) {
            IHwPayResultCallBack iHwPayResultCallBack = HwOpenPayTask.this.payResultCallBack;
            if (iHwPayResultCallBack != null) {
                iHwPayResultCallBack.onResult(bundle);
                HwOpenPayTask.this.payResultCallBack = null;
            }
            HwOpenPayTask hwOpenPayTask = HwOpenPayTask.this;
            if (hwOpenPayTask.haveInitService) {
                hwOpenPayTask.disConnect();
            }
        }
    };

    public interface IHwPayResultCallBack {
        void onError(String str, String str2);

        void onResult(Bundle bundle);
    }

    public interface IHwResultCallBack {
        void onResult(int i, Bundle bundle);
    }

    public class MyServiceConnection implements ServiceConnection {
        public AsyncContext _async_context;

        public MyServiceConnection() {
        }

        public void com_huawei_nfc_sdk_service_HwOpenPayTask$MyServiceConnection_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
            synchronized (HwOpenPayTask.this.lock) {
                HwOpenPayTask.this.mOpenService = ICUPOnlinePayService.Stub.asInterface(iBinder);
                HwOpenPayTask.this.lock.notifyAll();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_huawei_nfc_sdk_service_HwOpenPayTask$MyServiceConnection_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            synchronized (HwOpenPayTask.this.lock) {
                HwOpenPayTask hwOpenPayTask = HwOpenPayTask.this;
                hwOpenPayTask.mOpenService = null;
                hwOpenPayTask.lock.notifyAll();
            }
        }
    }

    /* loaded from: classes50.dex */
    public interface SupportCapacityResult {
    }

    public HwOpenPayTask(Context context) {
        this.mContext = new WeakReference(context);
    }

    public void disConnect() {
        if (this.haveInitService) {
            this.haveInitService = false;
            this.mOpenService = null;
            WeakReference weakReference = this.mContext;
            if (weakReference == null || this.mNfcServiceConnection == null) {
                return;
            }
            try {
                Context context = (Context) weakReference.get();
                if (context != null) {
                    context.unbindService(this.mNfcServiceConnection);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void failResult() {
        IHwResultCallBack iHwResultCallBack = this.resultCallBack;
        if (iHwResultCallBack != null) {
            iHwResultCallBack.onResult(0, new Bundle());
        }
        IHwPayResultCallBack iHwPayResultCallBack = this.payResultCallBack;
        if (iHwPayResultCallBack != null) {
            iHwPayResultCallBack.onError("003", "WALLET VERSION LOWER");
        }
        disConnect();
    }

    public void getUnionOnlinePayStatus(final IHwPayResultCallBack iHwPayResultCallBack) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool().execute(new Runnable() { // from class: com.huawei.nfc.sdk.service.HwOpenPayTask.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                synchronized (HwOpenPayTask.this.lock) {
                    HwOpenPayTask hwOpenPayTask = HwOpenPayTask.this;
                    hwOpenPayTask.payResultCallBack = iHwPayResultCallBack;
                    hwOpenPayTask.initNfcService();
                    HwOpenPayTask hwOpenPayTask2 = HwOpenPayTask.this;
                    ICUPOnlinePayService iCUPOnlinePayService = hwOpenPayTask2.mOpenService;
                    if (iCUPOnlinePayService != null) {
                        try {
                            iCUPOnlinePayService.getUnionOnlinePayStatus(hwOpenPayTask2.hwPayCallBackService);
                        } catch (Exception unused) {
                            HwOpenPayTask.this.failResult();
                        }
                    }
                }
            }
        });
    }

    public void initNfcService() {
        Context context;
        synchronized (this.lock) {
            if (this.mOpenService == null) {
                Intent intent = new Intent("com.huawei.nfc.action.OPEN_AIDL_API_PAY");
                intent.setPackage("com.huawei.wallet");
                WeakReference weakReference = this.mContext;
                if ((weakReference == null || (context = (Context) weakReference.get()) == null) ? false : GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(context, intent, this.mNfcServiceConnection, 1)) {
                    this.haveInitService = true;
                    if (this.mOpenService == null) {
                        try {
                            this.lock.wait();
                        } catch (Exception unused) {
                        }
                    }
                } else {
                    failResult();
                }
            }
        }
    }

    public void supportCapacity(final String str, final IHwResultCallBack iHwResultCallBack) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool().execute(new Runnable() { // from class: com.huawei.nfc.sdk.service.HwOpenPayTask.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                HwOpenPayTask hwOpenPayTask;
                synchronized (HwOpenPayTask.this.lock) {
                    HwOpenPayTask hwOpenPayTask2 = HwOpenPayTask.this;
                    hwOpenPayTask2.resultCallBack = iHwResultCallBack;
                    hwOpenPayTask2.initNfcService();
                    ICUPOnlinePayService iCUPOnlinePayService = HwOpenPayTask.this.mOpenService;
                    if (iCUPOnlinePayService != null) {
                        try {
                            try {
                                boolean zSupportCapacity = iCUPOnlinePayService.supportCapacity(str);
                                IHwResultCallBack iHwResultCallBack2 = iHwResultCallBack;
                                if (iHwResultCallBack2 != null) {
                                    iHwResultCallBack2.onResult(zSupportCapacity ? 1 : 0, new Bundle());
                                }
                                hwOpenPayTask = HwOpenPayTask.this;
                            } catch (Exception unused) {
                                iHwResultCallBack.onResult(0, new Bundle());
                                hwOpenPayTask = HwOpenPayTask.this;
                            }
                            hwOpenPayTask.disConnect();
                        } catch (Throwable th) {
                            HwOpenPayTask.this.disConnect();
                            throw th;
                        }
                    }
                }
            }
        });
    }
}
