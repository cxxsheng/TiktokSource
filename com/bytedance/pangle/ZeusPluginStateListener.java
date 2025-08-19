package com.bytedance.pangle;

import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class ZeusPluginStateListener {
    public static final Handler mHandler;

    public void onPluginStateChange(String str, int i, Object... objArr) {
    }

    public void onStateChangeOnCurThread(String str, int i, Object... objArr) {
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ZeusPluginStateListener_<clinit>_mHandler");
        mHandler = transmitHandler;
    }

    public static void postStateChange(final String str, final int i, final Object... objArr) {
        String str2;
        mHandler.post(new Runnable() { // from class: com.bytedance.pangle.ZeusPluginStateListener.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str3;
                List<ZeusPluginStateListener> list = j.a().b;
                if (list != null && list.size() > 0) {
                    for (ZeusPluginStateListener zeusPluginStateListener : list) {
                        if (TextUtils.isEmpty(str)) {
                            str3 = "UNKNOWN";
                        } else {
                            str3 = str;
                        }
                        zeusPluginStateListener.onPluginStateChange(str3, i, objArr);
                    }
                }
            }
        });
        List<ZeusPluginStateListener> list = j.a().b;
        if (list != null && list.size() > 0) {
            for (ZeusPluginStateListener zeusPluginStateListener : list) {
                if (TextUtils.isEmpty(str)) {
                    str2 = "UNKNOWN";
                } else {
                    str2 = str;
                }
                zeusPluginStateListener.onStateChangeOnCurThread(str2, i, objArr);
            }
        }
    }
}
