package com.taobao.accs.net;

import android.content.Intent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.utl.ALog;
import org.android.agoo.common.Config;

/* loaded from: classes3.dex */
public class d implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ a a;

    @Override // java.lang.Runnable
    public void run() {
        ALog.d(this.a.c(), "startChannelService", new Object[0]);
        Intent intent = new Intent("com.taobao.accs.intent.action.START_SERVICE");
        intent.putExtra("appKey", this.a.i());
        intent.putExtra("ttid", this.a.a);
        intent.putExtra("packageName", GlobalClientInfo.getContext().getPackageName());
        intent.putExtra("app_sercet", this.a.i.getAppSecret());
        intent.putExtra("mode", 0);
        intent.putExtra("agoo_app_key", Config.a(GlobalClientInfo.getContext()));
        intent.putExtra("configTag", this.a.f14190m);
        intent.setClassName(GlobalClientInfo.getContext().getPackageName(), "com.taobao.accs.ChannelService");
        com.taobao.accs.a.a.a(GlobalClientInfo.getContext(), intent);
        Intent intent2 = new Intent();
        intent2.setAction("org.agoo.android.intent.action.REPORT");
        intent2.setPackage(GlobalClientInfo.getContext().getPackageName());
        intent2.setClassName(GlobalClientInfo.getContext().getPackageName(), com.taobao.accs.client.a.a());
        com.taobao.accs.a.a.a(GlobalClientInfo.getContext(), intent2);
    }

    public d(a aVar) {
        this.a = aVar;
    }
}
