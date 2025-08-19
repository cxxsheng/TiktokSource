package com.ss.android.ugc.aweme.inspire.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rv.IPanel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InspirePanel implements IPanel {
    public final List<MaterialDetail> LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InspirePanel)) {
            return false;
        }
        InspirePanel inspirePanel = (InspirePanel) obj;
        return Intrinsics.areEqual(this.LIZ, inspirePanel.LIZ) && this.LIZIZ == inspirePanel.LIZIZ && this.LIZJ == inspirePanel.LIZJ;
    }

    public final int hashCode() {
        List<MaterialDetail> list = this.LIZ;
        return ((((list == null ? 0 : list.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InspirePanel(effects=");
        sb.append(this.LIZ);
        sb.append(", hasNext=");
        sb.append(this.LIZIZ);
        sb.append(", isCache=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.rv.IPanel
    public List<MaterialDetail> getEffects() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.rv.IPanel
    public boolean getHasNext() {
        return this.LIZIZ;
    }

    public final boolean isCache() {
        return this.LIZJ;
    }

    public InspirePanel(List<MaterialDetail> list, boolean z, boolean z2) {
        this.LIZ = list;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
