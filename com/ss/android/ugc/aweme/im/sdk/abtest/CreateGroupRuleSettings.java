package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("create_group_rule_protect")
/* loaded from: classes.dex */
public final class CreateGroupRuleSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CreateGroupRuleSettings$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.CreateGroupRuleSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("create_group_rule_protect", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.CreateGroupRuleSettings$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = CreateGroupRuleSettings.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
