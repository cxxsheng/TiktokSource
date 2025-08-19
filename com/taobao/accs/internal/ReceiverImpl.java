package com.taobao.accs.internal;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.taobao.accs.base.IBaseReceiver;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;

/* loaded from: classes3.dex */
public class ReceiverImpl implements IBaseReceiver {
    @Override // com.taobao.accs.base.IBaseReceiver
    public void onReceive(Context context, Intent intent) {
        ALog.d("ReceiverImpl", "ReceiverImpl onReceive begin......", new Object[0]);
        if (intent == null || TextUtils.isEmpty(intent.getAction())) {
            intent = new Intent();
        }
        try {
            if (UtilityImpl.b(context)) {
                intent.setClassName(context.getPackageName(), "com.taobao.accs.ChannelService");
                com.taobao.accs.a.a.a(context.getApplicationContext(), intent);
            }
            if (UtilityImpl.c(context)) {
                intent.setClassName(context, com.taobao.accs.client.a.a());
                com.taobao.accs.a.a.a(context.getApplicationContext(), intent);
            }
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ReceiverImpl onReceive,exception,e=");
            sb.append(th.getMessage());
            ALog.e("ReceiverImpl", StringBuilderCache.release(sb), new Object[0]);
        }
    }
}
