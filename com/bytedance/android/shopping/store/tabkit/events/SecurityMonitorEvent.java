package com.bytedance.android.shopping.store.tabkit.events;

import com.bytedance.android.ec.core.event.BaseMetricsEvent2;
import com.bytedance.android.ec.core.event.eventdumper.EventKey;

/* loaded from: classes7.dex */
public final class SecurityMonitorEvent extends BaseMetricsEvent2 {

    @EventKey("rule_type")
    public String ruleType;

    @EventKey("url")
    public String url;

    @EventKey("verify_mode")
    public Integer verifyMode;

    @EventKey("version")
    public Integer version;

    public final String getRuleType() {
        return this.ruleType;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Integer getVerifyMode() {
        return this.verifyMode;
    }

    public final Integer getVersion() {
        return this.version;
    }

    public SecurityMonitorEvent() {
        super("ec_tabkit_security_monitor");
    }

    public final void setRuleType(String str) {
        this.ruleType = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setVerifyMode(Integer num) {
        this.verifyMode = num;
    }

    public final void setVersion(Integer num) {
        this.version = num;
    }
}
