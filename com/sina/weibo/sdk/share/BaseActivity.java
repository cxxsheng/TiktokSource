package com.sina.weibo.sdk.share;

import android.app.Activity;
import android.content.pm.ActivityInfo;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.sina.weibo.sdk.utils.LogUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ipc.IPCLiveOptAB;
import com.ss.android.ugc.aweme.lancet.ipc.OrientationLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class BaseActivity extends Activity {
    public void com_sina_weibo_sdk_share_BaseActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Activity
    public void onStop() {
        com_sina_weibo_sdk_share_BaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    private boolean fixOrientation() throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = Activity.class.getDeclaredField("mActivityInfo");
            declaredField.setAccessible(true);
            ((ActivityInfo) declaredField.get(this)).screenOrientation = -1;
            declaredField.setAccessible(false);
            return true;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    private boolean isTranslucentOrFloating() throws NoSuchMethodException, SecurityException {
        boolean zBooleanValue;
        Method method;
        try {
            TypedArray typedArrayObtainStyledAttributes = obtainStyledAttributes((int[]) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.internal.R$styleable").getField("Window").get(null));
            method = ActivityInfo.class.getMethod("isTranslucentOrFloating", TypedArray.class);
            method.setAccessible(true);
            zBooleanValue = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{typedArrayObtainStyledAttributes})).booleanValue();
        } catch (Exception e) {
            e = e;
            zBooleanValue = false;
        }
        try {
            method.setAccessible(false);
            return zBooleanValue;
        } catch (Exception e2) {
            e = e2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return zBooleanValue;
        }
    }

    public static void com_sina_weibo_sdk_share_BaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(BaseActivity baseActivity) {
        baseActivity.com_sina_weibo_sdk_share_BaseActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(baseActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i) {
        if (Build.VERSION.SDK_INT == 26 && isTranslucentOrFloating()) {
            LogUtil.i("BaseActivity", "avoid calling setRequestedOrientation when Oreo.");
        } else {
            INVOKESPECIAL_com_sina_weibo_sdk_share_BaseActivity_com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, i);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws NoSuchFieldException, SecurityException {
        if (Build.VERSION.SDK_INT == 26 && isTranslucentOrFloating()) {
            boolean zFixOrientation = fixOrientation();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreate fixOrientation when Oreo, result = ");
            sb.append(zFixOrientation);
            LogUtil.i("BaseActivity", StringBuilderCache.release(sb));
        }
        INVOKESPECIAL_com_sina_weibo_sdk_share_BaseActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
    }

    public static void INVOKESPECIAL_com_sina_weibo_sdk_share_BaseActivity_com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(Activity activity, int i) {
        if (Build.VERSION.SDK_INT == 26) {
            super.setRequestedOrientation(i);
            return;
        }
        if (IPCLiveOptAB.INSTANCE.optGetRequestedOrientation() && (activity.getClass().getSimpleName().equals("LivePlayActivity") || activity.getClass().getSimpleName().equals("LivePlayActivityV2"))) {
            OrientationLancet.mOrientation = i;
        }
        super.setRequestedOrientation(i);
    }

    public static void INVOKESPECIAL_com_sina_weibo_sdk_share_BaseActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
        super.onCreate(bundle);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(activity, activity.getResources().getConfiguration());
        } catch (ClassCastException unused) {
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }
}
