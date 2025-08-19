package com.dragon.reader.lib.parserlevel.processor;

import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.datalevel.model.ChapterInfo;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* loaded from: classes43.dex */
public interface IPageResultProcessor {

    public interface Chain {
        void proceed();

        Source source();
    }

    void process(Chain chain);

    public static final class Source {
        public final boolean LIZ;
        public final ChapterInfo chapterInfo;
        public final ReaderClient readerClient;
        public final List<IDragonPage> resultList;

        public final Object[] LIZ() {
            return new Object[]{this.readerClient, this.chapterInfo, this.resultList, Boolean.valueOf(this.LIZ)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Source) {
                return CheckNpe.checkEqual(((Source) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("IPageResultProcessor$Source:%s,%s,%s,%s", LIZ());
        }

        public final ChapterInfo getChapterInfo() {
            return this.chapterInfo;
        }

        public final ReaderClient getReaderClient() {
            return this.readerClient;
        }

        public final List<IDragonPage> getResultList() {
            return this.resultList;
        }

        public Source(ReaderClient readerClient, ChapterInfo chapterInfo, List<IDragonPage> list, boolean z) {
            this.readerClient = readerClient;
            this.chapterInfo = chapterInfo;
            this.resultList = list;
            this.LIZ = z;
        }
    }
}
