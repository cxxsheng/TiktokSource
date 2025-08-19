package com.bytedance.notification;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes3.dex */
public class SmpNotificationDeleteBroadcastReceiver extends NotificationDeleteBroadcastReceiver {
    public AsyncContext _async_context;

    @Override // com.bytedance.notification.NotificationDeleteBroadcastReceiver
    public final boolean LIZJ(Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(context.getPackageName());
        sb.append(".pushsdk.notification.delete.action.smp");
        return TextUtils.equals(str, StringBuilderCache.release(sb));
    }
}
