package com.ss.android.ugc.aweme.comment.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("afd_unlogin_comment_more_query_count")
/* loaded from: classes.dex */
public final class NotLoginCommentMoreQueryCount {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((NotLoginCommentMoreQueryCount$count$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.comment.experiment.NotLoginCommentMoreQueryCount$count$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 3;
            try {
                intValue = SettingsManager.getInstance().getIntValue("afd_unlogin_comment_more_query_count", 3);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.ex.NotLoginCommentMoreQueryCount$count$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = NotLoginCommentMoreQueryCount.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
