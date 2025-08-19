package com.ss.android.ugc.aweme.sticker.slideslip.config;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class EditInsertPropConfig {
    public final String LIZ;
    public final boolean LIZIZ;
    public final List<String> LIZJ;
    public final List<String> LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditInsertPropConfig)) {
            return false;
        }
        EditInsertPropConfig editInsertPropConfig = (EditInsertPropConfig) obj;
        return Intrinsics.areEqual(this.LIZ, editInsertPropConfig.LIZ) && this.LIZIZ == editInsertPropConfig.LIZIZ && Intrinsics.areEqual(this.LIZJ, editInsertPropConfig.LIZJ) && Intrinsics.areEqual(this.LIZLLL, editInsertPropConfig.LIZLLL) && this.LJ == editInsertPropConfig.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        List<String> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZLLL;
        return ((iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditInsertPropConfig(propId=");
        sb.append(this.LIZ);
        sb.append(", autoApply=");
        sb.append(this.LIZIZ);
        sb.append(", inheritPropList=");
        sb.append(this.LIZJ);
        sb.append(", templateList=");
        sb.append(this.LIZLLL);
        sb.append(", autoShowPanel=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getAutoShowPanel() {
        return this.LJ;
    }

    public final List<String> getInheritPropList() {
        return this.LIZJ;
    }

    public final String getPropId() {
        return this.LIZ;
    }

    public final List<String> getTemplateList() {
        return this.LIZLLL;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ EditInsertPropConfig(String str, boolean z, boolean z2, List list, int i) {
        boolean z3 = z2;
        this(str, z, (i & 16) != 0 ? true : z3, (i & 4) != 0 ? null : list, (List) null);
    }

    public EditInsertPropConfig(String propId, boolean z, boolean z2, List list, List list2) {
        Intrinsics.checkNotNullParameter(propId, "propId");
        this.LIZ = propId;
        this.LIZIZ = z;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = z2;
    }
}
