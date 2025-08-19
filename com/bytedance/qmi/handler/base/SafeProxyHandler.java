package com.bytedance.qmi.handler.base;

import X.HandlerC660102b6;
import android.os.Handler;
import android.os.Message;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public class SafeProxyHandler extends HandlerC660102b6 {
    @Override // android.os.Handler
    public String getMessageName(Message message) {
        Handler handler = this.r;
        if (handler == null) {
            return super.getMessageName(message);
        }
        return handler.getMessageName(message);
    }

    public String codeToString(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code:");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public SafeProxyHandler(Handler handler, String str) {
        super(handler, str);
    }
}
