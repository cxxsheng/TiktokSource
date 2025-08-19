package com.taobao.accs.net;

import android.content.Intent;
import anet.channel.ISessionListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.utl.ALog;

/* loaded from: classes3.dex */
public class m implements ISessionListener {
    public final /* synthetic */ k a;

    public m(k kVar) {
        this.a = kVar;
    }

    @Override // anet.channel.ISessionListener
    public void onConnectionChanged(Intent intent) {
        if (intent != null) {
            boolean booleanExtra = intent.getBooleanExtra("connect_avail", false);
            String stringExtra = intent.getStringExtra("host");
            String strC = this.a.c();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append(this.a.i.getInappHost());
            ALog.e(strC, "onConnectionChanged", "currentHost", StringBuilderCache.release(sb), "changeHost", stringExtra, "state", Boolean.valueOf(booleanExtra));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("https://");
            sb2.append(this.a.i.getInappHost());
            if (StringBuilderCache.release(sb2).equals(stringExtra)) {
                i.a(GlobalClientInfo.getContext()).a();
            }
        }
    }
}
