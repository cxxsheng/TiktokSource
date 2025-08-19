package com.huawei.hms.api;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.api.FailedBinderCallBack;
import com.huawei.hms.common.internal.BindResolveClients;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.ui.AbstractDialog;
import com.huawei.hms.ui.AbstractPromptDialog;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.ResourceLoaderUtil;
import com.huawei.hms.utils.UIUtil;
import com.huawei.hms.utils.Util;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes3.dex */
public class BindingFailedResolution implements IBridgeActivityDelegate, ServiceConnection {
    public static final Object g = new Object();
    public AsyncContext _async_context;
    public Activity a;
    public d c;
    public FailedBinderCallBack.BinderCallBack d;
    public boolean b = true;
    public Handler e = null;
    public Handler f = null;

    public static boolean android_app_Activity_fork_by_transmit_bindService(Activity activity, Intent intent, ServiceConnection serviceConnection, int i) {
        if (serviceConnection != null) {
            CallbackContextCarrier.captureAndSet(serviceConnection);
        }
        return m694x2e6715c8(activity, intent, serviceConnection, i);
    }

    /* renamed from: com_huawei_hms_api_BindingFailedResolution_-836993221_android_app_Activity_bindService, reason: not valid java name */
    public static boolean m694x2e6715c8(Activity activity, Intent intent, ServiceConnection serviceConnection, int i) {
        if (HeliosOptimize.shouldSkip(101401, activity)) {
            return activity.bindService(intent, serviceConnection, i);
        }
        Object[] objArr = {intent, serviceConnection, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101401, activity, objArr)) {
            return activity.bindService(intent, serviceConnection, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z");
        extraInfo.setHashTokenValue(-836993221);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101401, "android/app/Activity", "bindService", activity, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : activity.bindService(intent, serviceConnection, i);
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        return 2003;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_huawei_hms_api_BindingFailedResolution_fork_by_transmit_onServiceConnected(componentName, iBinder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }

    public static class d extends AbstractPromptDialog {
        public d() {
        }

        public /* synthetic */ d(a aVar) {
            this();
        }

        @Override // com.huawei.hms.ui.AbstractDialog
        public String onGetPositiveButtonString(Context context) {
            return ResourceLoaderUtil.getString("hms_confirm");
        }

        @Override // com.huawei.hms.ui.AbstractDialog
        public String onGetMessageString(Context context) {
            return ResourceLoaderUtil.getString("hms_bindfaildlg_message", Util.getAppName(context, null), Util.getAppName(context, HMSPackageManager.getInstance(context).getHMSPackageNameForMultiService()));
        }
    }

    public Activity getActivity() {
        return this.a;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        a();
        com.huawei.hms.api.a.b.b(this.a);
        this.a = null;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
        if (this.c == null) {
            return;
        }
        HMSLog.i("BindingFailedResolution", "re show prompt dialog");
        d();
    }

    private void a() {
        synchronized (g) {
            Handler handler = this.e;
            if (handler != null) {
                QmiHandler.removeMessages2(handler, 2);
                this.e = null;
            }
        }
    }

    private void b() {
        Handler handler = this.e;
        if (handler != null) {
            QmiHandler.removeMessages2(handler, 2);
        } else {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new b());
            QmiHandler.setName2(transmitHandler, "BindingFailedResolution_b_e");
            this.e = transmitHandler;
        }
        this.e.sendEmptyMessageDelayed(2, 5000L);
    }

    private void c() {
        Handler handler = this.f;
        if (handler != null) {
            QmiHandler.removeMessages2(handler, 3);
        } else {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new a());
            QmiHandler.setName2(transmitHandler, "BindingFailedResolution_c_f");
            this.f = transmitHandler;
        }
        this.f.sendEmptyMessageDelayed(3, 4000L);
    }

    private void d() {
        Activity activity = getActivity();
        if (activity != null && !activity.isFinishing()) {
            d dVar = this.c;
            if (dVar == null) {
                this.c = new d(null);
            } else {
                dVar.dismiss();
            }
            HMSLog.i("BindingFailedResolution", "showPromptdlg to resolve conn error");
            this.c.show(activity, new c());
        }
    }

    public class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                return com_huawei_hms_api_BindingFailedResolution$a_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public a() {
        }

        public boolean com_huawei_hms_api_BindingFailedResolution$a_fork_by_async_handleMessage(Message message) {
            if (message == null || message.what != 3) {
                return false;
            }
            BindingFailedResolution.this.a(8);
            return true;
        }
    }

    public class b implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                return com_huawei_hms_api_BindingFailedResolution$b_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public b() {
        }

        public boolean com_huawei_hms_api_BindingFailedResolution$b_fork_by_async_handleMessage(Message message) {
            if (message == null || message.what != 2) {
                return false;
            }
            HMSLog.e("BindingFailedResolution", "In connect, bind core try timeout");
            BindingFailedResolution.this.b(false);
            return true;
        }
    }

    public class c implements AbstractDialog.Callback {
        public c() {
        }

        @Override // com.huawei.hms.ui.AbstractDialog.Callback
        public void onCancel(AbstractDialog abstractDialog) {
            BindingFailedResolution.this.c = null;
            BindResolveClients.getInstance().unRegisterAll();
            BindingFailedResolution.this.a(8);
        }

        @Override // com.huawei.hms.ui.AbstractDialog.Callback
        public void onDoWork(AbstractDialog abstractDialog) {
            BindingFailedResolution.this.c = null;
            BindResolveClients.getInstance().unRegisterAll();
            BindingFailedResolution.this.a(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        if (this.b) {
            this.b = false;
            onStartResult(z);
        }
    }

    public void onStartResult(boolean z) {
        if (getActivity() == null) {
            return;
        }
        if (z) {
            a(0);
        } else {
            d();
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity activity) {
        Intent intent = activity.getIntent();
        if (intent != null && intent.hasExtra("callId")) {
            this.d = FailedBinderCallBack.getInstance().getCallBack(Long.valueOf(intent.getLongExtra("callId", 0L)));
        }
        this.a = activity;
        com.huawei.hms.api.a.b.a(activity);
        c();
        a(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        Activity activity = getActivity();
        if (activity != null && !activity.isFinishing()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("finishBridgeActivity：");
            sb.append(i);
            HMSLog.i("BindingFailedResolution", StringBuilderCache.release(sb));
            Intent intent = new Intent();
            intent.putExtra("intent.extra.RESULT", i);
            activity.setResult(-1, intent);
            Util.unBindServiceCatchException(activity, this);
            activity.finish();
        }
    }

    private void a(boolean z) {
        Activity activity = getActivity();
        if (activity == null) {
            HMSLog.e("BindingFailedResolution", "In connect, bind core try fail");
            b(false);
            a(z, 8);
            return;
        }
        Intent intent = new Intent(HMSPackageManager.getInstance(activity.getApplicationContext()).getServiceAction());
        intent.setPackage(HMSPackageManager.getInstance(activity.getApplicationContext()).getHMSPackageNameForMultiService());
        synchronized (g) {
            if (android_app_Activity_fork_by_transmit_bindService(activity, intent, this, 1)) {
                b();
                return;
            }
            HMSLog.e("BindingFailedResolution", "In connect, bind core try fail");
            b(false);
            a(z, 8);
        }
    }

    private void a(Activity activity) {
        Intent intent = new Intent();
        intent.putExtra("intent.extra.isfullscreen", UIUtil.isActivityFullscreen(activity));
        intent.setClassName(HMSPackageManager.getInstance(activity.getApplicationContext()).getHMSPackageNameForMultiService(), "com.huawei.hms.core.activity.JumpActivity");
        HMSLog.i("BindingFailedResolution", "onBridgeActivityCreate：try to start HMS");
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, getRequestCode());
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ActivityNotFoundException：");
            sb.append(th.getMessage());
            HMSLog.e("BindingFailedResolution", StringBuilderCache.release(sb));
            Handler handler = this.f;
            if (handler != null) {
                QmiHandler.removeMessages2(handler, 3);
                this.f = null;
            }
            a(false);
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int i, KeyEvent keyEvent) {
        HMSLog.i("BindingFailedResolution", "On key up when resolve conn error");
    }

    private void a(boolean z, int i) {
        FailedBinderCallBack.BinderCallBack binderCallBack;
        if (z && (binderCallBack = this.d) != null) {
            binderCallBack.binderCallBack(i);
        }
    }

    public void com_huawei_hms_api_BindingFailedResolution_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
        a();
        b(true);
        if (getActivity() == null) {
            return;
        }
        HMSLog.i("BindingFailedResolution", "test connect success, try to reConnect and reply message");
        BindResolveClients.getInstance().notifyClientReconnect();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int i, int i2, Intent intent) {
        if (i != getRequestCode()) {
            return false;
        }
        HMSLog.i("BindingFailedResolution", "onBridgeActivityResult");
        Handler handler = this.f;
        if (handler != null) {
            QmiHandler.removeMessages2(handler, 3);
            this.f = null;
        }
        a(true);
        return true;
    }
}
