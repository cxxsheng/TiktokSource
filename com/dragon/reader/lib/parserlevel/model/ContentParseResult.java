package com.dragon.reader.lib.parserlevel.model;

import com.dragon.reader.lib.datalevel.model.ChapterInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* loaded from: classes43.dex */
public final class ContentParseResult {
    public final ChapterInfo LIZ;
    public final List<RawData> LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ContentParseResult) {
            return CheckNpe.checkEqual(((ContentParseResult) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContentParseResult:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ContentParseResult(ChapterInfo chapterInfo, List<? extends RawData> list, boolean z) {
        this.LIZ = chapterInfo;
        this.LIZIZ = list;
        this.LIZJ = z;
    }
}
