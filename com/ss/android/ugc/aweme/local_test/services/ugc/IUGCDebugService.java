package com.ss.android.ugc.aweme.local_test.services.ugc;

import android.app.Activity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public interface IUGCDebugService {

    public static final class DefaultImpls {
        public static boolean enableDebugLabelShow(IUGCDebugService iUGCDebugService) {
            return false;
        }

        public static void showOverallDebugPanel(IUGCDebugService iUGCDebugService, Activity activity, String enterFrom) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        }

        public static void showRecallDebugPanel(IUGCDebugService iUGCDebugService, Activity activity, Aweme aweme, String enterFrom, String str) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        }

        public static String tryGetRecallReason(IUGCDebugService iUGCDebugService, Aweme aweme, boolean z) {
            return "";
        }
    }

    boolean enableDebugLabelShow();

    void showOverallDebugPanel(Activity activity, String str);

    void showRecallDebugPanel(Activity activity, Aweme aweme, String str, String str2);

    String tryGetRecallReason(Aweme aweme, boolean z);
}
