package com.bytedance.android.ug;

import O.O;
import X.C549501yM;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Build;
import com.bytedance.android.ug.clipboard.ClipboardReadSwitchDefaultValueSettings;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.clipboard.ClipboardEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class UGClipboardUtils {
    public static final UGClipboardUtils INSTANCE = new UGClipboardUtils();

    public final boolean canReadClipboard() {
        if (!UGClipboardKevaUtil.LIZ().getBoolean("ug_read_clipboard_switch_state_changed", false)) {
            return ((Boolean) ClipboardReadSwitchDefaultValueSettings.LIZ.getValue()).booleanValue();
        }
        return UGClipboardKevaUtil.LIZ().getBoolean("ug_read_clipboard_switch_state", false);
    }

    public final ClipboardManager getClipboardManager() {
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            return null;
        }
        try {
            Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            return (ClipboardManager) systemService;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.ugc2", "gcli2man", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean LJ(UGClipboardUtils uGClipboardUtils) {
        ClipboardManager clipboardManager = uGClipboardUtils.getClipboardManager();
        UGPermissionsCert uGPermissionsCert = UGPermissionsCert.LIZ;
        TokenCert tokenCert = UGPermissionsCert.LIZIZ;
        if (clipboardManager != null) {
            try {
                if (ClipboardEntry.Companion.hasPrimaryClip(clipboardManager, tokenCert)) {
                    return true;
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.ugc2", "hapri5cli1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(6, "UGClipboardUtils", O.C("copy to clipboard failed, reason: ", e.getMessage()));
                return false;
            }
        }
        return false;
    }

    public final ClipData LIZLLL(ClipboardManager clipboardManager, TokenCert tokenCert) {
        ClipData primaryClip = null;
        if (!canReadClipboard()) {
            return null;
        }
        try {
            C549501yM.LIZ(0, "read");
            primaryClip = TMClipboardSuiteAbWrapper.getPrimaryClip(clipboardManager, tokenCert);
            return primaryClip;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.ugc2", "gcli1d", "java/lang/Exception", ProfileManager.VERSION);
            C549501yM.LIZ(1, "read");
            CrashlyticsWrapper.log(6, "UGClipboardUtils", O.C("get clip data failed, reason: ", e.getMessage()));
            return primaryClip;
        }
    }

    public static void LIZ(ClipboardManager clipboardManager, TokenCert tokenCert) {
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                TMClipboardSuiteAbWrapper.LIZ(clipboardManager, tokenCert, null);
            } else {
                TMClipboardSuiteAbWrapper.setPrimaryClip(clipboardManager, tokenCert, ClipData.newPlainText("", ""));
            }
            C549501yM.LIZ(0, "clear");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.ugc2", "clecli2", "java/lang/Exception", ProfileManager.VERSION);
            C549501yM.LIZ(1, "clear");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get clip data failed, reason: ");
            sb.append(e.getMessage());
            CrashlyticsWrapper.log(6, "UGClipboardUtils", StringBuilderCache.release(sb));
        }
    }

    public static void LIZIZ(ClipboardManager clipboardManager, ClipData clipData, TokenCert tokenCert) {
        Intrinsics.checkNotNullParameter(clipData, "clipData");
        try {
            C549501yM.LIZ(0, "copy");
            TMClipboardSuiteAbWrapper.setPrimaryClip(clipboardManager, tokenCert, clipData);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.ugc2", "coptcli2", "java/lang/Exception", ProfileManager.VERSION);
            C549501yM.LIZ(1, "copy");
            CrashlyticsWrapper.log(6, "UGClipboardUtils", O.C("copy to clipboard failed, reason: ", e.getMessage()));
        }
    }

    public static void LIZJ(UGClipboardUtils uGClipboardUtils, ClipData clipData, TokenCert tokenCert, int i) {
        ClipboardManager clipboardManager;
        if ((i & 2) != 0) {
            clipboardManager = uGClipboardUtils.getClipboardManager();
        } else {
            clipboardManager = null;
        }
        if ((i & 4) != 0) {
            UGPermissionsCert.LIZ.getClass();
            tokenCert = UGPermissionsCert.LIZIZ;
        }
        uGClipboardUtils.getClass();
        LIZIZ(clipboardManager, clipData, tokenCert);
    }
}
