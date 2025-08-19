package com.bytedance.sysoptimizer.javahook;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.android.internal.policy.PhoneWindow;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.proxyinstance.ProxyInstance;

/* loaded from: classes14.dex */
public class ProxyPhoneWindowV2 extends PhoneWindow {
    public static boolean sLog;

    @Override // com.android.internal.policy.PhoneWindow, android.view.Window
    public synchronized View getDecorView() {
        return super.getDecorView();
    }

    public ProxyPhoneWindowV2(Context context) {
        super(context);
    }

    @Override // com.android.internal.policy.PhoneWindow, android.view.Window
    public synchronized void setContentView(int i) {
        super.setContentView(i);
        if (sLog) {
            ProxyInstance.ICallback callback = ProxyInstance.getCallback();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setContentView() called with: layoutResID = [");
            sb.append(i);
            sb.append("]");
            callback.e("ProxyPhoneWindowV2", StringBuilderCache.release(sb), new Throwable());
        }
    }

    @Override // com.android.internal.policy.PhoneWindow, android.view.Window
    public synchronized void setContentView(View view) {
        super.setContentView(view);
        if (sLog) {
            ProxyInstance.ICallback callback = ProxyInstance.getCallback();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setContentView() called with: view = [");
            sb.append(view);
            sb.append("]");
            callback.e("ProxyPhoneWindowV2", StringBuilderCache.release(sb), new Throwable());
        }
    }

    @Override // com.android.internal.policy.PhoneWindow, android.view.Window
    public synchronized void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.addContentView(view, layoutParams);
        if (sLog) {
            ProxyInstance.ICallback callback = ProxyInstance.getCallback();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addContentView() called with: view = [");
            sb.append(view);
            sb.append("], params = [");
            sb.append(layoutParams);
            sb.append("]");
            callback.e("ProxyPhoneWindowV2", StringBuilderCache.release(sb), new Throwable());
        }
    }

    @Override // com.android.internal.policy.PhoneWindow, android.view.Window
    public synchronized void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
        if (sLog) {
            ProxyInstance.ICallback callback = ProxyInstance.getCallback();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setContentView() called with: view = [");
            sb.append(view);
            sb.append("], params = [");
            sb.append(layoutParams);
            sb.append("]");
            callback.e("ProxyPhoneWindowV2", StringBuilderCache.release(sb), new Throwable());
        }
    }
}
