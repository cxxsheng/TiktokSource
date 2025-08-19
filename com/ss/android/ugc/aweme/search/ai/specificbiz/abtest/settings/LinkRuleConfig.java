package com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.settings;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LinkRuleConfig {
    public final LinkRules rules;
    public final boolean validate;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.validate), this.rules};
    }

    public final LinkRuleConfig copy(boolean z, LinkRules rules) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        return new LinkRuleConfig(z, rules);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LinkRuleConfig) {
            return CheckNpe.checkEqual(((LinkRuleConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LinkRuleConfig:%s,%s", getObjects());
    }

    public final LinkRules getRules() {
        return this.rules;
    }

    public final boolean getValidate() {
        return this.validate;
    }

    public LinkRuleConfig() {
        this(true, new LinkRules(CollectionsKt__CollectionsJVMKt.listOf("aweme://lynxview_popup"), CollectionsKt__CollectionsJVMKt.listOf("aweme://webview_popup"), CollectionsKt__CollectionsJVMKt.listOf("url=https%3A%2F%2Fm.baike.com")));
    }

    public LinkRuleConfig(boolean z, LinkRules rules) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        this.validate = z;
        this.rules = rules;
    }
}
