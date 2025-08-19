package com.taobao.accs.data;

import android.content.Intent;
import android.text.TextUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.utl.ALog;

/* loaded from: classes3.dex */
public class i implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Intent a;
    public final /* synthetic */ MsgDistributeService b;

    @Override // java.lang.Runnable
    public void run() {
        ALog.i("MsgDistributeService", "onStartCommand send message", new Object[0]);
        ACCSManager.AccsRequest accsRequest = (ACCSManager.AccsRequest) this.a.getSerializableExtra("reqdata");
        String stringExtra = this.a.getStringExtra("packageName");
        String stringExtra2 = this.a.getStringExtra("appKey");
        String stringExtra3 = this.a.getStringExtra("configTag");
        if (!TextUtils.isEmpty(stringExtra3)) {
            stringExtra2 = stringExtra3;
        }
        ACCSManager.getAccsInstance(this.b.getApplicationContext(), stringExtra2).sendRequest(this.b.getApplicationContext(), accsRequest, stringExtra, false);
    }

    public i(MsgDistributeService msgDistributeService, Intent intent) {
        this.b = msgDistributeService;
        this.a = intent;
    }
}
