package com.bytedance.bpea.entry.api.permission;

import android.app.Activity;
import android.app.Fragment;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.CheckResult;
import com.bytedance.bpea.basics.EntryCategory;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS112S0201000_20;
import kotlin.jvm.internal.ALambdaS545S0200000_20;

/* loaded from: classes14.dex */
public final class PermissionEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final void checkPermissionCert(String[] strArr, Cert cert, Function1<? super CheckResult, Unit> function1) {
        Companion.checkPermissionCert(strArr, cert, function1);
    }

    @Deprecated(message = "use checkPermissionCert")
    @JvmStatic
    public static final BPEAException checkRequestPermissionCert(String[] strArr, Cert cert) {
        return Companion.checkRequestPermissionCert(strArr, cert);
    }

    @JvmStatic
    public static final void requestPermissions(Activity activity, String[] strArr, int i, Cert cert) {
        Companion.requestPermissions(activity, strArr, i, cert);
    }

    @JvmStatic
    public static final void requestPermissions(Fragment fragment, String[] strArr, int i, Cert cert) {
        Companion.requestPermissions(fragment, strArr, i, cert);
    }

    @JvmStatic
    public static final void requestPermissions(androidx.fragment.app.Fragment fragment, String[] strArr, int i, Cert cert) {
        Companion.requestPermissions(fragment, strArr, i, cert);
    }

    @JvmStatic
    public static final void requestPermissionsByActivityCompat(Activity activity, String[] strArr, int i, Cert cert) {
        Companion.requestPermissionsByActivityCompat(activity, strArr, i, cert);
    }

    public static final class Companion {
        private final CertContext buildPermissionContext(Cert cert) {
            return new CertContext(cert, "permission_request", new String[]{"permission"}, Integer.valueOf(EntryCategory.BPEA_ENTRY.getType()), "Collect");
        }

        private final CertContext buildPermissionContext(String[] strArr, Cert cert) {
            CertContext certContext = new CertContext(cert, "permission_request", new String[]{"permission"}, Integer.valueOf(EntryCategory.BPEA_ENTRY.getType()), "Collect");
            certContext.addExtraInfo("permission", strArr);
            return certContext;
        }

        @Deprecated(message = "use checkPermissionCert")
        @JvmStatic
        public final BPEAException checkRequestPermissionCert(String[] strArr, Cert cert) {
            try {
                BaseAuthEntry.Companion.check(buildPermissionContext(strArr, cert));
                return null;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.per.PermissionEntry$Companion", "checkRequestPermissionCert", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                return e;
            }
        }

        @JvmStatic
        public final void checkPermissionCert(String[] strArr, Cert cert, Function1<? super CheckResult, Unit> function1) {
            CertContext certContextBuildPermissionContext = buildPermissionContext(strArr, cert);
            BaseAuthEntry.Companion companion = BaseAuthEntry.Companion;
            CheckResult checkResultCheck = companion.check(certContextBuildPermissionContext);
            companion.call(certContextBuildPermissionContext, checkResultCheck, new ALambdaS545S0200000_20(function1, checkResultCheck, 16));
        }

        private final CertContext buildPermissionContext(String[] strArr, Cert cert, int i) {
            CertContext certContext = new CertContext(cert, "permission_request", i, new String[]{"permission"}, Integer.valueOf(EntryCategory.BPEA_ENTRY.getType()), "Collect");
            certContext.addExtraInfo("permission", strArr);
            return certContext;
        }

        @JvmStatic
        public final void requestPermissions(Fragment fragment, String[] strArr, int i, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildPermissionContext(strArr, cert, 102601), new ALambdaS112S0201000_20(fragment, strArr, i, 2));
        }

        @JvmStatic
        public final void requestPermissionsByActivityCompat(Activity activity, String[] strArr, int i, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildPermissionContext(strArr, cert, 102600), new ALambdaS112S0201000_20(activity, strArr, i, 4));
        }

        @JvmStatic
        public final void requestPermissions(androidx.fragment.app.Fragment fragment, String[] strArr, int i, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildPermissionContext(strArr, cert, 102600), new ALambdaS112S0201000_20(fragment, strArr, i, 3));
        }

        @JvmStatic
        public final void requestPermissions(Activity activity, String[] strArr, int i, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildPermissionContext(strArr, cert, 102600), new ALambdaS112S0201000_20(activity, strArr, i, 1));
        }
    }
}
