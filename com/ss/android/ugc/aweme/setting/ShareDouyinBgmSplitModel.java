package com.ss.android.ugc.aweme.setting;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ShareDouyinBgmSplitModel {
    public final int index;
    public final String regex;

    private Object[] getObjects() {
        return new Object[]{this.regex, Integer.valueOf(this.index)};
    }

    public final ShareDouyinBgmSplitModel copy(String regex, int i) {
        Intrinsics.checkNotNullParameter(regex, "regex");
        return new ShareDouyinBgmSplitModel(regex, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShareDouyinBgmSplitModel) {
            return CheckNpe.checkEqual(((ShareDouyinBgmSplitModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ShareDouyinBgmSplitModel:%s,%s", getObjects());
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getRegex() {
        return this.regex;
    }

    public ShareDouyinBgmSplitModel() {
        this("/share/music/", 1);
    }

    public ShareDouyinBgmSplitModel(String regex, int i) {
        Intrinsics.checkNotNullParameter(regex, "regex");
        this.regex = regex;
        this.index = i;
    }
}
