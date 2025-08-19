package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_fix_notice_null_ptr_setting")
/* loaded from: classes.dex */
public final class FixNoticeNullSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FixNoticeNullSetting$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.FixNoticeNullSetting$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = false;
            try {
                boolean booleanValue = SettingsManager.getInstance().getBooleanValue("im_fix_notice_null_ptr_setting", true);
                Lazy lazy = FixNoticeNullSetting.LIZ;
                if (booleanValue) {
                    z = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.FixNoticeNullSetting$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
            return Boolean.valueOf(z);
        }
    });
}
