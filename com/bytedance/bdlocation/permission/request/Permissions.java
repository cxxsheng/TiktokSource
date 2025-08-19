package com.bytedance.bdlocation.permission.request;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;

/* loaded from: classes5.dex */
public class Permissions {
    public static final Impl IMPL;

    public interface Callback {
        void onRequestPermissionResult(String[] strArr, int[] iArr);
    }

    public interface Impl {
        void requestPermissions(Activity activity, String[] strArr, Callback callback);
    }

    public static boolean systemSupportsRuntimePermission() {
        return true;
    }

    public static class BaseImpl implements Impl {
        public final Handler mHandler;

        public BaseImpl() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "Permissions$BaseImpl_<init>_mHandler");
            this.mHandler = transmitHandler;
        }

        @Override // com.bytedance.bdlocation.permission.request.Permissions.Impl
        public void requestPermissions(Activity activity, final String[] strArr, final Callback callback) {
            this.mHandler.post(new Runnable() { // from class: com.bytedance.bdlocation.permission.request.Permissions.BaseImpl.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (callback != null) {
                        int[] iArr = new int[strArr.length];
                        Arrays.fill(iArr, 0);
                        callback.onRequestPermissionResult(strArr, iArr);
                    }
                }
            });
        }
    }

    static {
        if (systemSupportsRuntimePermission()) {
            IMPL = new MarshmallowImpl();
        } else {
            IMPL = new BaseImpl();
        }
    }

    public static void requestPermissions(Activity activity, String[] strArr, Callback callback) {
        IMPL.requestPermissions(activity, strArr, callback);
    }

    public static class MarshmallowImpl implements Impl {
        @Override // com.bytedance.bdlocation.permission.request.Permissions.Impl
        public void requestPermissions(Activity activity, String[] strArr, Callback callback) {
            if (activity.getFragmentManager().findFragmentByTag("permissions") == null) {
                PermissionFragment permissionFragment = new PermissionFragment();
                Bundle bundle = new Bundle();
                bundle.putStringArray("permissions", strArr);
                permissionFragment.setArguments(bundle);
                permissionFragment.mCallback = callback;
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(activity.getFragmentManager().beginTransaction(), permissionFragment, "permissions").commitAllowingStateLoss();
            }
        }
    }
}
