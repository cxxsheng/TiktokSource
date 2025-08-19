package com.dragon.reader.lib.parserlevel.model;

import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.datalevel.model.ChapterInfo;
import com.dragon.reader.lib.model.LayoutType;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* loaded from: classes43.dex */
public final class ContentParserArgs {
    public final LayoutType LIZ;
    public final List<IDragonPage> cachePageList;
    public final ChapterInfo chapterInfo;
    public final ReaderClient client;
    public final String originalContent;
    public final boolean parseCoordinate;

    public final Object[] LIZIZ() {
        return new Object[]{this.client, this.chapterInfo, this.originalContent, this.cachePageList, Boolean.valueOf(this.parseCoordinate), this.LIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ContentParserArgs) {
            return CheckNpe.checkEqual(((ContentParserArgs) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContentParserArgs:%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final List<IDragonPage> getCachePageList() {
        return this.cachePageList;
    }

    public final ChapterInfo getChapterInfo() {
        return this.chapterInfo;
    }

    public final ReaderClient getClient() {
        return this.client;
    }

    public final String getOriginalContent() {
        return this.originalContent;
    }

    public final boolean getParseCoordinate() {
        return this.parseCoordinate;
    }

    public static ContentParserArgs LIZ(ContentParserArgs contentParserArgs, List list) {
        ReaderClient readerClient = contentParserArgs.client;
        ChapterInfo chapterInfo = contentParserArgs.chapterInfo;
        String str = contentParserArgs.originalContent;
        boolean z = contentParserArgs.parseCoordinate;
        LayoutType layoutType = contentParserArgs.LIZ;
        contentParserArgs.getClass();
        return new ContentParserArgs(readerClient, chapterInfo, str, list, z, layoutType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ContentParserArgs(ReaderClient readerClient, ChapterInfo chapterInfo, String str, List<? extends IDragonPage> list, boolean z, LayoutType layoutType) {
        this.client = readerClient;
        this.chapterInfo = chapterInfo;
        this.originalContent = str;
        this.cachePageList = list;
        this.parseCoordinate = z;
        this.LIZ = layoutType;
    }
}
