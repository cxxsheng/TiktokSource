package com.bytedance.helios.mark.proxy;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

/* loaded from: classes46.dex */
public final class AppJumpProxy {
    public static final AppJumpProxy INSTANCE = new AppJumpProxy();

    @JvmStatic
    public static final void startActivity(Fragment fragment, Intent intent, Cert cert) {
        if (!SensitiveMarkEnable.INSTANCE.getEnable()) {
            fragment.startActivity(intent);
            return;
        }
        try {
            AppJumpEntry.startActivityUnsafe(fragment, intent, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.AppJumpProxy", "stac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivity(android.app.Fragment fragment, Intent intent, Cert cert) {
        if (!SensitiveMarkEnable.INSTANCE.getEnable()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForFragment(fragment, intent);
            return;
        }
        try {
            AppJumpEntry.startActivityUnsafe(fragment, intent, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.AppJumpProxy", "stac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivity(Context context, Intent intent, Cert cert) {
        if (!SensitiveMarkEnable.INSTANCE.getEnable()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            return;
        }
        try {
            AppJumpEntry.startActivityUnsafe(context, intent, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.AppJumpProxy", "stac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivity(Activity activity, Intent intent, Cert cert) {
        if (!SensitiveMarkEnable.INSTANCE.getEnable()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
            return;
        }
        try {
            AppJumpEntry.startActivityUnsafe(activity, intent, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.AppJumpProxy", "stac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivity(Activity activity, Intent intent, Bundle bundle, Cert cert) {
        if (!SensitiveMarkEnable.INSTANCE.getEnable()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent, bundle);
            return;
        }
        try {
            AppJumpEntry.startActivityUnsafe(activity, intent, bundle, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.AppJumpProxy", "stac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivityByCxtCompat(Context context, Intent intent, Bundle bundle, Cert cert) {
        if (!SensitiveMarkEnable.INSTANCE.getEnable()) {
            ContextCompat.startActivity(context, intent, bundle);
            return;
        }
        try {
            AppJumpEntry.startActivityByCxtCompatUnsafe(context, intent, bundle, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.AppJumpProxy", "startActivityByCxtCompat", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivityForResult(Activity activity, Intent intent, int i, Cert cert) {
        if (!SensitiveMarkEnable.INSTANCE.getEnable()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, i);
            return;
        }
        try {
            AppJumpEntry.startActivityForResultUnsafe(activity, intent, i, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.AppJumpProxy", "startActivityForResult", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivity(Context context, Intent intent, Bundle bundle, Cert cert) {
        if (!SensitiveMarkEnable.INSTANCE.getEnable()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent, bundle);
            return;
        }
        try {
            AppJumpEntry.startActivityUnsafe(context, intent, bundle, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.AppJumpProxy", "stac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivityForResult(android.app.Fragment fragment, Intent intent, int i, Cert cert) {
        if (!SensitiveMarkEnable.INSTANCE.getEnable()) {
            fragment.startActivityForResult(intent, i);
            return;
        }
        try {
            AppJumpEntry.startActivityForResultUnsafe(fragment, intent, i, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.AppJumpProxy", "startActivityForResult", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final boolean startActivityIfNeeded(Activity activity, Intent intent, int i, Cert cert) {
        if (!SensitiveMarkEnable.INSTANCE.getEnable()) {
            return activity.startActivityIfNeeded(intent, i);
        }
        try {
            return AppJumpEntry.startActivityIfNeededUnsafe(activity, intent, i, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.AppJumpProxy", "startActivityIfNeeded", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    @JvmStatic
    public static final void startActivity(Fragment fragment, Intent intent, Bundle bundle, Cert cert) {
        if (!SensitiveMarkEnable.INSTANCE.getEnable()) {
            fragment.startActivity(intent, bundle);
            return;
        }
        try {
            AppJumpEntry.startActivityUnsafe(fragment, intent, bundle, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.AppJumpProxy", "stac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivityForResult(Fragment fragment, Intent intent, int i, Cert cert) {
        if (!SensitiveMarkEnable.INSTANCE.getEnable()) {
            fragment.startActivityForResult(intent, i);
            return;
        }
        try {
            AppJumpEntry.startActivityForResultUnsafe(fragment, intent, i, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.AppJumpProxy", "startActivityForResult", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivity(android.app.Fragment fragment, Intent intent, Bundle bundle, Cert cert) {
        if (!SensitiveMarkEnable.INSTANCE.getEnable()) {
            fragment.startActivity(intent, bundle);
            return;
        }
        try {
            AppJumpEntry.startActivityUnsafe(fragment, intent, bundle, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.AppJumpProxy", "stac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivityForResultByActCompat(Activity activity, Intent intent, int i, Bundle bundle, Cert cert) {
        if (!SensitiveMarkEnable.INSTANCE.getEnable()) {
            ActivityCompat.startActivityForResult(activity, intent, i, bundle);
            return;
        }
        try {
            AppJumpEntry.startActivityForResultByActCompatUnsafe(activity, intent, i, bundle, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.AppJumpProxy", "startActivityForResultByActCompat", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final boolean startActivityIfNeeded(Activity activity, Intent intent, int i, Bundle bundle, Cert cert) {
        if (!SensitiveMarkEnable.INSTANCE.getEnable()) {
            return activity.startActivityIfNeeded(intent, i, bundle);
        }
        try {
            return AppJumpEntry.startActivityIfNeededUnsafe(activity, intent, i, bundle, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.AppJumpProxy", "startActivityIfNeeded", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    @JvmStatic
    public static final void startActivityForResult(Fragment fragment, Intent intent, int i, Bundle bundle, Cert cert) {
        if (!SensitiveMarkEnable.INSTANCE.getEnable()) {
            fragment.startActivityForResult(intent, i, bundle);
            return;
        }
        try {
            AppJumpEntry.startActivityForResultUnsafe(fragment, intent, i, bundle, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.AppJumpProxy", "startActivityForResult", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivityForResult(Activity activity, Intent intent, int i, Bundle bundle, Cert cert) {
        if (!SensitiveMarkEnable.INSTANCE.getEnable()) {
            activity.startActivityForResult(intent, i, bundle);
            return;
        }
        try {
            AppJumpEntry.startActivityForResultUnsafe(activity, intent, i, bundle, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.AppJumpProxy", "startActivityForResult", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivityForResult(android.app.Fragment fragment, Intent intent, int i, Bundle bundle, Cert cert) {
        if (!SensitiveMarkEnable.INSTANCE.getEnable()) {
            fragment.startActivityForResult(intent, i, bundle);
            return;
        }
        try {
            AppJumpEntry.startActivityForResultUnsafe(fragment, intent, i, bundle, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.AppJumpProxy", "startActivityForResult", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
