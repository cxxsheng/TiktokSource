package com.tt.miniapp.jsbridge;

import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PdfEvalInfo {
    public long endTs;
    public long evalDur;
    public int fileCount;
    public final MiniAppFileDao fileDao;
    public long fileSize;
    public int fileTotalCount;
    public boolean hasGraph;
    public boolean migration;
    public final LinkedHashSet<String> paths;
    public long readPdfDataDur;
    public long startTs;

    public final MiniAppFileDao component1() {
        return this.fileDao;
    }

    public final PdfEvalInfo copy(MiniAppFileDao fileDao) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return new PdfEvalInfo(fileDao);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PdfEvalInfo) && Intrinsics.areEqual(this.fileDao, ((PdfEvalInfo) obj).fileDao);
    }

    public int hashCode() {
        return this.fileDao.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PdfEvalInfo(paths=");
        sb.append(this.paths);
        sb.append(", fileCount=");
        sb.append(this.fileCount);
        sb.append(", fileTotalCount=");
        sb.append(this.fileTotalCount);
        sb.append(", fileSize=");
        sb.append(this.fileSize);
        sb.append(", startTs=");
        sb.append(this.startTs);
        sb.append(", endTs=");
        sb.append(this.endTs);
        sb.append(", hasGraph=");
        sb.append(this.hasGraph);
        sb.append(", readPdfDataDur=");
        sb.append(this.readPdfDataDur);
        sb.append(", evalDur=");
        sb.append(this.evalDur);
        sb.append(", migration=");
        sb.append(this.migration);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public PdfEvalInfo(MiniAppFileDao fileDao) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        this.fileDao = fileDao;
        this.paths = new LinkedHashSet<>();
    }
}
