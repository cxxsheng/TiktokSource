package com.taobao.accs.net;

import android.content.Intent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.taobao.accs.utl.ALog;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

/* loaded from: classes3.dex */
public class g implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ f a;

    @Override // java.lang.Runnable
    public void run() {
        try {
            ALog.d("HeartbeatManager", "default start", new Object[0]);
            String packageName = this.a.a.getPackageName();
            Intent intent = new Intent();
            intent.setPackage(packageName);
            intent.setAction("com.taobao.accs.intent.action.COMMAND");
            intent.putExtra(MiPushCommandMessage.KEY_COMMAND, 201);
            intent.setClassName(packageName, "com.taobao.accs.ChannelService");
            com.taobao.accs.a.a.a(this.a.a, intent);
        } catch (Throwable th) {
            ALog.e("HeartbeatManager", "default e:", th, new Object[0]);
        }
    }

    public g(f fVar) {
        this.a = fVar;
    }
}
