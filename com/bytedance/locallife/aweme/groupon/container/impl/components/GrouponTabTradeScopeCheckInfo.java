package com.bytedance.locallife.aweme.groupon.container.impl.components;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("groupon_tab_trade_scope_check_info")
/* loaded from: classes.dex */
public final class GrouponTabTradeScopeCheckInfo {
    public static final GrouponTabTradeScopeCheckInfo INSTANCE = new GrouponTabTradeScopeCheckInfo();

    @Group
    public static final int DEFAULT = 1;

    public final int getDEFAULT() {
        return DEFAULT;
    }

    public final int get() {
        try {
            return SettingsManager.getInstance().getIntValue("groupon_tab_trade_scope_check_info", 1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.con.im.com7.GrouponTabTradeScopeCheckInfo", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return DEFAULT;
        }
    }
}
