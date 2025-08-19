package com.oplus.ocs.base.common.api;

import O.O;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.oplus.ocs.base.IAuthenticationListener;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* loaded from: classes46.dex */
public class InternalClient implements Handler.Callback {
    public static final String TAG = "InternalClient";
    public e mAuthenticateCustomer;
    public String mClient;
    public Context mContext;
    public Handler mHandler;
    public boolean mIsActiveWritePermits;
    public boolean mIsWaitService;
    public IAuthenticationListener mListener;
    public String mPackageName;
    public int mThirdPid;

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_oplus_ocs_base_common_api_InternalClient_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public void serviceUnbind() {
        this.mHandler.sendEmptyMessage(1001);
    }

    public boolean connect() {
        e eVar = this.mAuthenticateCustomer;
        if (eVar != null) {
            return eVar.a();
        }
        return false;
    }

    public boolean connect4Stat() {
        e eVar = this.mAuthenticateCustomer;
        if (eVar != null) {
            return eVar.b();
        }
        return false;
    }

    public boolean com_oplus_ocs_base_common_api_InternalClient_fork_by_async_handleMessage(Message message) {
        e eVar;
        com.oplus.ocs.base.utils.a.a(TAG, String.format("current thread - %s and what - %d", ThreadMethodProxy.currentThread().getName(), Integer.valueOf(message.what)));
        if (message.what == 1001 && (eVar = this.mAuthenticateCustomer) != null) {
            eVar.c();
        }
        return false;
    }

    public Intent getServiceIntent4Stat(String str, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.setComponent(new ComponentName(str2, str3));
        intent.putExtra("bind_type", 2);
        intent.putExtra("internal_third_packagename", this.mPackageName);
        intent.putExtra("internal_capability_client", this.mClient);
        intent.setType(O.C("internal_service_", this.mClient));
        return intent;
    }

    public Intent getServiceIntent(String str, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.setComponent(new ComponentName(str2, str3));
        intent.putExtra("bind_type", 1);
        intent.putExtra("internal_third_packagename", this.mPackageName);
        intent.putExtra("internal_capability_client", this.mClient);
        intent.putExtra("internal_third_pid", this.mThirdPid);
        intent.putExtra("internal_active_write_permits", this.mIsActiveWritePermits);
        intent.putExtra("internal_base_version", "1.0.11");
        intent.putExtra("internal_wait_service", this.mIsWaitService);
        intent.setType(O.C("internal_service_", this.mClient));
        return intent;
    }

    public InternalClient(Context context, String str, String str2, int i, boolean z, IAuthenticationListener iAuthenticationListener) {
        this(context, str, str2, i, z, false, iAuthenticationListener);
    }

    public InternalClient(Context context, String str, String str2, int i, boolean z, boolean z2, IAuthenticationListener iAuthenticationListener) {
        this.mContext = context.getApplicationContext();
        this.mListener = iAuthenticationListener;
        this.mPackageName = str;
        this.mClient = str2;
        this.mThirdPid = i;
        this.mIsActiveWritePermits = z;
        this.mIsWaitService = z2;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("internal");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        if (pthreadHandlerThreadV2.getLooper() != null) {
            TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), this);
            QmiHandler.setName2(transmitHandler, "InternalClient_<init>_mHandler");
            this.mHandler = transmitHandler;
        } else {
            TransmitHandler transmitHandler2 = new TransmitHandler(this);
            QmiHandler.setName2(transmitHandler2, "InternalClient_<init>_mHandler");
            this.mHandler = transmitHandler2;
        }
        b.a();
        this.mAuthenticateCustomer = b.a(this.mContext, this, this.mListener);
    }
}
