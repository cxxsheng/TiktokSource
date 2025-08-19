package com.ss.android.ugc.aweme.permission;

import X.C0L12;
import android.app.Activity;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.permission.Permissions;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;

/* loaded from: classes5.dex */
public class Permissions {
    public static final C0L12 IMPL;

    public interface Callback {
        void onRequestPermissionResult(String[] strArr, int[] iArr);
    }

    public static boolean systemSupportsRuntimePermission() {
        return true;
    }

    static {
        if (systemSupportsRuntimePermission()) {
            IMPL = new C0L12() { // from class: X.0L0z
                @Override // X.C0L12
                public final void LIZ(Activity activity, String[] strArr, Permissions.Callback callback) {
                    if (activity.getFragmentManager().findFragmentByTag("permissions") == null) {
                        FragmentC540330L0y fragmentC540330L0y = new FragmentC540330L0y();
                        Bundle bundle = new Bundle();
                        bundle.putStringArray("permissions", strArr);
                        fragmentC540330L0y.setArguments(bundle);
                        fragmentC540330L0y.a = callback;
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(activity.getFragmentManager().beginTransaction(), fragmentC540330L0y, "permissions").commitAllowingStateLoss();
                    }
                }
            };
        } else {
            IMPL = new C0L12() { // from class: X.0L10
                public final TransmitHandler LIZ;

                {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "Permissions$BaseImpl_<init>_mHandler");
                    this.LIZ = transmitHandler;
                }

                @Override // X.C0L12
                public final void LIZ(Activity activity, final String[] strArr, final Permissions.Callback callback) {
                    this.LIZ.post(new Runnable() { // from class: X.0L11
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (callback != null) {
                                int[] iArr = new int[strArr.length];
                                Arrays.fill(iArr, 0);
                                callback.onRequestPermissionResult(strArr, iArr);
                            }
                        }
                    });
                }
            };
        }
    }

    public static void requestPermissions(Activity activity, String[] strArr, Callback callback) {
        IMPL.LIZ(activity, strArr, callback);
    }
}
