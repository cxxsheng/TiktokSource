package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("huolongguo_emoji_task_refresh")
/* loaded from: classes.dex */
public final class HuolongguoEmojiTaskRefreshSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((HuolongguoEmojiTaskRefreshSetting$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.HuolongguoEmojiTaskRefreshSetting$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("huolongguo_emoji_task_refresh", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.HuolongguoEmojiTaskRefreshSetting$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                booleanValue = false;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
