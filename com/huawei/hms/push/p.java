package com.huawei.hms.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.huawei.hms.support.log.HMSLog;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes3.dex */
public class p {
    public ServiceConnection a;
    public Messenger b = null;

    public class a implements ServiceConnection {
        public AsyncContext _async_context;
        public final /* synthetic */ Bundle a;
        public final /* synthetic */ Context b;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_huawei_hms_push_p$a_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            HMSLog.i("RemoteService", "remote service onDisconnected");
            p.this.b = null;
        }

        public void com_huawei_hms_push_p$a_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
            HMSLog.i("RemoteService", "remote service onConnected");
            p.this.b = new Messenger(iBinder);
            Message messageObtain = Message.obtain();
            messageObtain.setData(this.a);
            try {
                AsyncStackHandler.send(p.this.b, messageObtain);
            } catch (RemoteException unused) {
                HMSLog.i("RemoteService", "remote service message send failed");
            }
            HMSLog.i("RemoteService", "remote service unbindservice");
            this.b.unbindService(p.this.a);
        }

        public a(Bundle bundle, Context context) {
            this.a = bundle;
            this.b = context;
        }
    }

    public boolean a(Context context, Bundle bundle, Intent intent) {
        Context applicationContext = context.getApplicationContext();
        this.a = new a(bundle, applicationContext);
        HMSLog.i("RemoteService", "remote service bind service start");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(applicationContext, intent, this.a, 1);
    }
}
