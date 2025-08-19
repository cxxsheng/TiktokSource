package com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.settings;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LinkRules {
    public final List<String> full;
    public final List<String> protocol;
    public final List<String> surl;

    private Object[] getObjects() {
        return new Object[]{this.full, this.protocol, this.surl};
    }

    public final LinkRules copy(List<String> full, List<String> protocol, List<String> surl) {
        Intrinsics.checkNotNullParameter(full, "full");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(surl, "surl");
        return new LinkRules(full, protocol, surl);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LinkRules) {
            return CheckNpe.checkEqual(((LinkRules) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LinkRules:%s,%s,%s", getObjects());
    }

    public final List<String> getFull() {
        return this.full;
    }

    public final List<String> getProtocol() {
        return this.protocol;
    }

    public final List<String> getSurl() {
        return this.surl;
    }

    public LinkRules() {
        this(CollectionsKt__CollectionsJVMKt.listOf("aweme://lynxview_popup"), CollectionsKt__CollectionsJVMKt.listOf("aweme://webview_popup"), CollectionsKt__CollectionsJVMKt.listOf("url=https%3A%2F%2Fm.baike.com"));
    }

    public LinkRules(List<String> full, List<String> protocol, List<String> surl) {
        Intrinsics.checkNotNullParameter(full, "full");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(surl, "surl");
        this.full = full;
        this.protocol = protocol;
        this.surl = surl;
    }
}
