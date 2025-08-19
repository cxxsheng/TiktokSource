package com.ss.android.ugc.aweme.services.external.poi.content;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RecordConfig {
    public final boolean allowEdit;
    public final List<String> allowToolList;
    public final int maxShootCount;
    public final boolean saveToAlbum;
    public final boolean shootOnly;

    public final RecordConfig copy(boolean z, boolean z2, int i, boolean z3, List<String> list) {
        return new RecordConfig(z, z2, i, z3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecordConfig)) {
            return false;
        }
        RecordConfig recordConfig = (RecordConfig) obj;
        return this.saveToAlbum == recordConfig.saveToAlbum && this.shootOnly == recordConfig.shootOnly && this.maxShootCount == recordConfig.maxShootCount && this.allowEdit == recordConfig.allowEdit && Intrinsics.areEqual(this.allowToolList, recordConfig.allowToolList);
    }

    public int hashCode() {
        int i = (((((((this.saveToAlbum ? 1231 : 1237) * 31) + (this.shootOnly ? 1231 : 1237)) * 31) + this.maxShootCount) * 31) + (this.allowEdit ? 1231 : 1237)) * 31;
        List<String> list = this.allowToolList;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordConfig(saveToAlbum=");
        sb.append(this.saveToAlbum);
        sb.append(", shootOnly=");
        sb.append(this.shootOnly);
        sb.append(", maxShootCount=");
        sb.append(this.maxShootCount);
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

    public final int getMaxShootCount() {
        return this.maxShootCount;
    }

    public final boolean getSaveToAlbum() {
        return this.saveToAlbum;
    }

    public final boolean getShootOnly() {
        return this.shootOnly;
    }

    public RecordConfig() {
        this(false, true, 1, true, null);
    }

    public RecordConfig(boolean z, boolean z2, int i, boolean z3, List<String> list) {
        this.saveToAlbum = z;
        this.shootOnly = z2;
        this.maxShootCount = i;
        this.allowEdit = z3;
        this.allowToolList = list;
    }
}
