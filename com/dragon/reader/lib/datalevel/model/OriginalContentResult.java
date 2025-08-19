package com.dragon.reader.lib.datalevel.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class OriginalContentResult extends Result {
    public final ChapterInfo LIZ;
    public final String LIZIZ;
    public final List<IDragonPage> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OriginalContentResult)) {
            return false;
        }
        OriginalContentResult originalContentResult = (OriginalContentResult) obj;
        return Intrinsics.areEqual(this.LIZ, originalContentResult.LIZ) && Intrinsics.areEqual(this.LIZIZ, originalContentResult.LIZIZ) && Intrinsics.areEqual(this.LIZJ, originalContentResult.LIZJ);
    }

    public final int hashCode() {
        ChapterInfo chapterInfo = this.LIZ;
        int iHashCode = (chapterInfo != null ? chapterInfo.hashCode() : 0) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        List<IDragonPage> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OriginalContentResult(chapter id='");
        sb.append(this.LIZ.getChapterId());
        sb.append("', chapter name='");
        sb.append(this.LIZ.getChapterName());
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OriginalContentResult(ChapterInfo chapterInfo, String str, List<? extends IDragonPage> list) {
        super(true);
        this.LIZ = chapterInfo;
        this.LIZIZ = str;
        this.LIZJ = list;
    }
}
