package com.bytedance.bpea.entry.api.appjump;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.CheckResult;
import com.bytedance.bpea.basics.EntryCategory;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS112S0201000_20;
import kotlin.jvm.internal.ALambdaS133S0201000_49;
import kotlin.jvm.internal.ALambdaS294S0300000_20;
import kotlin.jvm.internal.ALambdaS302S0300000_28;
import kotlin.jvm.internal.ALambdaS322S0300000_49;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.ALambdaS574S0200000_49;
import kotlin.jvm.internal.ALambdaS74S0301000_44;
import kotlin.jvm.internal.ALambdaS75S0301000_49;

/* loaded from: classes46.dex */
public final class AppJumpEntry {
    public static final AppJumpEntry INSTANCE = new AppJumpEntry();

    /* loaded from: classes21.dex */
    public static final class EntryCompat {
        public static final EntryCompat INSTANCE = new EntryCompat();
        public static ITransformer sTransformer;

        public final ITransformer getSTransformer$appjump_entry_release() {
            return sTransformer;
        }

        public final void init(ITransformer iTransformer) {
            sTransformer = iTransformer;
        }

        public final void setSTransformer$appjump_entry_release(ITransformer iTransformer) {
            sTransformer = iTransformer;
        }
    }

    @JvmStatic
    public static final void checkStartActivityAuth(Cert cert, Intent intent, Function1<? super CheckResult, Unit> function1) {
        try {
            checkStartActivityAuthUnsafe(cert, intent, function1);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.appjump.AppJumpEntry", "checkStartActivityAuth", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void checkStartActivityAuthUnsafe(Cert cert, Intent intent, Function1<? super CheckResult, Unit> function1) {
        CertContext certContextBuildContext = INSTANCE.buildContext(cert, "customize_start_activity", -1, intent);
        BaseAuthEntry.Companion companion = BaseAuthEntry.Companion;
        CheckResult checkResultCheck = companion.check(certContextBuildContext);
        companion.call(certContextBuildContext, checkResultCheck, new ALambdaS574S0200000_49(function1, checkResultCheck, 11));
    }

    @JvmStatic
    public static final void startActivity(Fragment fragment, Intent intent, Cert cert) {
        try {
            startActivityUnsafe(fragment, intent, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.appjump.AppJumpEntry", "stac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivityUnsafe(Context context, Intent intent, Cert cert) {
        BaseAuthEntry.Companion.checkAndCall(INSTANCE.buildContext(cert, "ctx_start_activity", 130003, intent), new ALambdaS566S0200000_41(context, intent, 22));
    }

    @JvmStatic
    public static final void startActivity(Activity activity, Intent intent, Cert cert) {
        try {
            startActivityUnsafe(activity, intent, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.appjump.AppJumpEntry", "stac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivityUnsafe(androidx.fragment.app.Fragment fragment, Intent intent, Cert cert) {
        BaseAuthEntry.Companion.checkAndCall(INSTANCE.buildContext(cert, "compat_fragment_start_activity", 130006, intent), new ALambdaS574S0200000_49(fragment, intent, 12));
    }

    @JvmStatic
    public static final void startActivity(androidx.fragment.app.Fragment fragment, Intent intent, Cert cert) {
        try {
            startActivityUnsafe(fragment, intent, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.appjump.AppJumpEntry", "stac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivityUnsafe(Activity activity, Intent intent, Cert cert) {
        BaseAuthEntry.Companion.checkAndCall(INSTANCE.buildContext(cert, "act_start_activity", 130001, intent), new ALambdaS545S0200000_20(activity, intent, 6));
    }

    @JvmStatic
    public static final void startActivity(Context context, Intent intent, Cert cert) {
        try {
            startActivityUnsafe(context, intent, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.appjump.AppJumpEntry", "stac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivityUnsafe(Fragment fragment, Intent intent, Cert cert) {
        BaseAuthEntry.Companion.checkAndCall(INSTANCE.buildContext(cert, "frg_start_activity", 130004, intent), new ALambdaS545S0200000_20(fragment, intent, 7));
    }

    @JvmStatic
    public static final void startActivityByCxtCompat(Context context, Intent intent, Bundle bundle, Cert cert) {
        try {
            startActivityByCxtCompatUnsafe(context, intent, bundle, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.appjump.AppJumpEntry", "startActivityByCxtCompat", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivityByCxtCompatUnsafe(Context context, Intent intent, Bundle bundle, Cert cert) {
        BaseAuthEntry.Companion.checkAndCall(INSTANCE.buildContext(cert, "cxtcompat_start_activity", 130008, intent), new ALambdaS302S0300000_28(context, intent, bundle, 0));
    }

    @JvmStatic
    public static final boolean startActivityIfNeeded(Activity activity, Intent intent, int i, Cert cert) {
        try {
            return startActivityIfNeededUnsafe(activity, intent, i, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.appjump.AppJumpEntry", "startActivityIfNeeded", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    @JvmStatic
    public static final boolean startActivityIfNeededUnsafe(Activity activity, Intent intent, int i, Cert cert) {
        return ((Boolean) BaseAuthEntry.Companion.checkAndCall(INSTANCE.buildContext(cert, "start_activity_if_need", 130010, intent), new ALambdaS133S0201000_49(activity, intent, i, 3))).booleanValue();
    }

    public final CertContext buildContext(Cert cert, String str, int i, Intent intent) {
        Cert threadEnvCert;
        ITransformer sTransformer$appjump_entry_release = EntryCompat.INSTANCE.getSTransformer$appjump_entry_release();
        if ((sTransformer$appjump_entry_release != null && (threadEnvCert = sTransformer$appjump_entry_release.getThreadEnvCert(str, i)) != null) || (threadEnvCert = cert) != null) {
            String strCertToken = threadEnvCert.certToken();
            if (!TextUtils.isEmpty(strCertToken) && intent != null) {
                intent.putExtra("__security_bpea_auth_through__", strCertToken);
            }
        }
        return new CertContext(threadEnvCert, str, new String[]{"appjump"}, Integer.valueOf(EntryCategory.BPEA_ENTRY.getType()), "Collect", i);
    }

    @JvmStatic
    public static final void startActivityForResult(Activity activity, Intent intent, int i, Cert cert) {
        try {
            startActivityForResultUnsafe(activity, intent, i, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.appjump.AppJumpEntry", "startActivityForResult", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivityForResultUnsafe(Activity activity, Intent intent, int i, Cert cert) {
        BaseAuthEntry.Companion.checkAndCall(INSTANCE.buildContext(cert, "act_start_activity_for_result", 130002, intent), new ALambdaS112S0201000_20(activity, intent, i, 0));
    }

    @JvmStatic
    public static final void startActivity(androidx.fragment.app.Fragment fragment, Intent intent, Bundle bundle, Cert cert) {
        try {
            startActivityUnsafe(fragment, intent, bundle, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.appjump.AppJumpEntry", "stac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivityForResult(Fragment fragment, Intent intent, int i, Cert cert) {
        try {
            startActivityForResultUnsafe(fragment, intent, i, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.appjump.AppJumpEntry", "startActivityForResult", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivityForResultUnsafe(androidx.fragment.app.Fragment fragment, Intent intent, int i, Cert cert) {
        BaseAuthEntry.Companion.checkAndCall(INSTANCE.buildContext(cert, "compat_fragment_start_activity_for_result", 130007, intent), new ALambdaS133S0201000_49(fragment, intent, i, 2));
    }

    @JvmStatic
    public static final void startActivityUnsafe(Context context, Intent intent, Bundle bundle, Cert cert) {
        BaseAuthEntry.Companion.checkAndCall(INSTANCE.buildContext(cert, "ctx_start_activity", 130003, intent), new ALambdaS294S0300000_20(context, intent, bundle, 2));
    }

    @JvmStatic
    public static final void startActivity(Activity activity, Intent intent, Bundle bundle, Cert cert) {
        try {
            startActivityUnsafe(activity, intent, bundle, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.appjump.AppJumpEntry", "stac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivityForResult(androidx.fragment.app.Fragment fragment, Intent intent, int i, Cert cert) {
        try {
            startActivityForResultUnsafe(fragment, intent, i, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.appjump.AppJumpEntry", "startActivityForResult", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivityForResultUnsafe(Fragment fragment, Intent intent, int i, Cert cert) {
        BaseAuthEntry.Companion.checkAndCall(INSTANCE.buildContext(cert, "frg_start_activity_for_result", 130005, intent), new ALambdaS133S0201000_49(fragment, intent, i, 1));
    }

    @JvmStatic
    public static final void startActivityUnsafe(Activity activity, Intent intent, Bundle bundle, Cert cert) {
        BaseAuthEntry.Companion.checkAndCall(INSTANCE.buildContext(cert, "act_start_activity", 130001, intent), new ALambdaS294S0300000_20(activity, intent, bundle, 1));
    }

    @JvmStatic
    public static final void startActivity(Context context, Intent intent, Bundle bundle, Cert cert) {
        try {
            startActivityUnsafe(context, intent, bundle, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.appjump.AppJumpEntry", "stac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivityUnsafe(Fragment fragment, Intent intent, Bundle bundle, Cert cert) {
        BaseAuthEntry.Companion.checkAndCall(INSTANCE.buildContext(cert, "frg_start_activity", 130004, intent), new ALambdaS322S0300000_49(fragment, intent, bundle, 0));
    }

    @JvmStatic
    public static final void startActivity(Fragment fragment, Intent intent, Bundle bundle, Cert cert) {
        try {
            startActivityUnsafe(fragment, intent, bundle, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.appjump.AppJumpEntry", "stac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivityUnsafe(androidx.fragment.app.Fragment fragment, Intent intent, Bundle bundle, Cert cert) {
        BaseAuthEntry.Companion.checkAndCall(INSTANCE.buildContext(cert, "compat_fragment_start_activity", 130006, intent), new ALambdaS322S0300000_49(fragment, intent, bundle, 1));
    }

    @JvmStatic
    public static final void startActivityForResult(Activity activity, Intent intent, int i, Bundle bundle, Cert cert) {
        try {
            startActivityForResultUnsafe(activity, intent, i, bundle, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.appjump.AppJumpEntry", "startActivityForResult", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivityForResultByActCompat(Activity activity, Intent intent, int i, Bundle bundle, Cert cert) {
        try {
            startActivityForResultByActCompatUnsafe(activity, intent, i, bundle, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.appjump.AppJumpEntry", "startActivityForResultByActCompat", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivityForResultByActCompatUnsafe(Activity activity, Intent intent, int i, Bundle bundle, Cert cert) {
        BaseAuthEntry.Companion.checkAndCall(INSTANCE.buildContext(cert, "actcompat_start_activity_for_result", 130009, intent), new ALambdaS75S0301000_49(activity, intent, i, bundle, 0));
    }

    @JvmStatic
    public static final void startActivityForResultUnsafe(Fragment fragment, Intent intent, int i, Bundle bundle, Cert cert) {
        BaseAuthEntry.Companion.checkAndCall(INSTANCE.buildContext(cert, "frg_start_activity_for_result", 130005, intent), new ALambdaS75S0301000_49(fragment, intent, i, bundle, 2));
    }

    @JvmStatic
    public static final boolean startActivityIfNeededUnsafe(Activity activity, Intent intent, int i, Bundle bundle, Cert cert) {
        return ((Boolean) BaseAuthEntry.Companion.checkAndCall(INSTANCE.buildContext(cert, "start_activity_if_need", 130010, intent), new ALambdaS74S0301000_44(activity, intent, i, bundle, 0))).booleanValue();
    }

    @JvmStatic
    public static final void startActivityForResult(androidx.fragment.app.Fragment fragment, Intent intent, int i, Bundle bundle, Cert cert) {
        try {
            startActivityForResultUnsafe(fragment, intent, i, bundle, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.appjump.AppJumpEntry", "startActivityForResult", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivityForResultUnsafe(Activity activity, Intent intent, int i, Bundle bundle, Cert cert) {
        BaseAuthEntry.Companion.checkAndCall(INSTANCE.buildContext(cert, "act_start_activity_for_result", 130002, intent), new ALambdaS75S0301000_49(activity, intent, i, bundle, 1));
    }

    @JvmStatic
    public static final boolean startActivityIfNeeded(Activity activity, Intent intent, int i, Bundle bundle, Cert cert) {
        try {
            return startActivityIfNeededUnsafe(activity, intent, i, bundle, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.appjump.AppJumpEntry", "startActivityIfNeeded", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    @JvmStatic
    public static final void startActivityForResult(Fragment fragment, Intent intent, int i, Bundle bundle, Cert cert) {
        try {
            startActivityForResultUnsafe(fragment, intent, i, bundle, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.appjump.AppJumpEntry", "startActivityForResult", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void startActivityForResultUnsafe(androidx.fragment.app.Fragment fragment, Intent intent, int i, Bundle bundle, Cert cert) {
        BaseAuthEntry.Companion.checkAndCall(INSTANCE.buildContext(cert, "compat_fragment_start_activity_for_result", 130007, intent), new ALambdaS75S0301000_49(fragment, intent, i, bundle, 3));
    }
}
