package com.ss.android.ugc.aweme.profile.panda.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("follow_back_guide_title_config")
/* loaded from: classes.dex */
public final class FollowBackGuideTitleSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<String>() { // from class: com.ss.android.ugc.aweme.profile.panda.utils.FollowBackGuideTitleSettings$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = "已通过，是否回关对方？";
            try {
                stringValue = SettingsManager.getInstance().getStringValue("follow_back_guide_title_config", "已通过，是否回关对方？");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.ut.FollowBackGuideTitleSettings$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            Intrinsics.checkNotNull(stringValue);
            return stringValue;
        }
    });
}
