package com.ss.android.ugc.aweme.lancet;

import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class TeenPrivacyLancet {
    public String getDeviceId() {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return null;
        }
        return (String) Origin.call();
    }

    public String getIccId() {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return null;
        }
        return (String) Origin.call();
    }

    public String getImei() {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return null;
        }
        return (String) Origin.call();
    }

    public String getSubscriberId() {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return null;
        }
        return (String) Origin.call();
    }

    public String getImei(int i) {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return null;
        }
        return (String) Origin.call();
    }
}
