package com.ss.android.ugc.aweme.services.external.poi.content;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ChooseMediaConfig {
    public final boolean allowEdit;
    public final List<String> allowToolList;
    public final int maxChooseCount;

    public final ChooseMediaConfig copy(int i, boolean z, List<String> list) {
        return new ChooseMediaConfig(i, z, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChooseMediaConfig)) {
            return false;
        }
        ChooseMediaConfig chooseMediaConfig = (ChooseMediaConfig) obj;
        return this.maxChooseCount == chooseMediaConfig.maxChooseCount && this.allowEdit == chooseMediaConfig.allowEdit && Intrinsics.areEqual(this.allowToolList, chooseMediaConfig.allowToolList);
    }

    public int hashCode() {
        int i = ((this.maxChooseCount * 31) + (this.allowEdit ? 1231 : 1237)) * 31;
        List<String> list = this.allowToolList;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChooseMediaConfig(maxChooseCount=");
        sb.append(this.maxChooseCount);
        sb.append(", allowEdit=");
        sb.append(this.allowEdit);
        sb.append(", allowToolList=");
        sb.append(this.allowToolList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getAllowEdit() {
        return this.allowEdit;
    }

    public final List<String> getAllowToolList() {
        return this.allowToolList;
    }

    public final int getMaxChooseCount() {
        return this.maxChooseCount;
    }

    public ChooseMediaConfig(int i, boolean z, List<String> list) {
        this.maxChooseCount = i;
        this.allowEdit = z;
        this.allowToolList = list;
    }
}
