package com.ss.android.ugc.aweme.homepage.dialog_monitor;

import X.C813702zs;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.ab.DialogMonitorBlackListConfig;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.ab.DialogMonitorExp;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes12.dex */
public final class DialogMonitorHelper {
    public static final DialogMonitorHelper INSTANCE = new DialogMonitorHelper();

    public final boolean enableMonitor() {
        if (((Boolean) DialogMonitorExp.LIZ.getValue()).booleanValue() && !GlobalDialogMonitorOpt.LIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(String str, String str2) {
        Lazy lazy = DialogMonitorBlackListConfig.LIZIZ;
        List<String> listLIZIZ = ((C813702zs) lazy.getValue()).LIZIZ();
        if (listLIZIZ != null && CollectionsKt___CollectionsKt.contains(listLIZIZ, str)) {
            return true;
        }
        List<String> listLIZ = ((C813702zs) lazy.getValue()).LIZ();
        if (listLIZ != null && CollectionsKt___CollectionsKt.contains(listLIZ, str2)) {
            return true;
        }
        return false;
    }
}
