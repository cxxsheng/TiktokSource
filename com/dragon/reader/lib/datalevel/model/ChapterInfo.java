package com.dragon.reader.lib.datalevel.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public final class ChapterInfo extends AbsExtra {
    public final String chapterId;
    public final String chapterName;
    public String contentMd5;
    public int parseMode;
    public String version;

    public final String getChapterId() {
        return this.chapterId;
    }

    public final String getChapterName() {
        return this.chapterName;
    }

    public final String getContentMd5() {
        return this.contentMd5;
    }

    public final int getParseMode() {
        return this.parseMode;
    }

    public final String getVersion() {
        return this.version;
    }

    public final boolean getHasNewCoordinate() {
        if (this.parseMode == 1) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChapterInfo(chapterId='");
        sb.append(this.chapterId);
        sb.append("', chapterName='");
        sb.append(this.chapterName);
        sb.append("', version='");
        sb.append(this.version);
        sb.append("', contentMd5='");
        sb.append(this.contentMd5);
        sb.append("', parseMode=");
        sb.append(this.parseMode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setParseMode(int i) {
        this.parseMode = i;
    }

    public final void setContentMd5(String str) {
        if (str == null) {
            str = "";
        }
        this.contentMd5 = str;
    }

    public final void setVersion(String str) {
        if (str == null) {
            str = "";
        }
        this.version = str;
    }

    public ChapterInfo(String str, String str2) {
        this.chapterId = str;
        this.chapterName = str2;
        this.version = "";
        this.contentMd5 = "";
    }

    public ChapterInfo(String str, String str2, String str3, String str4, int i) {
        this(str, str2);
        this.version = str3 == null ? "" : str3;
        this.contentMd5 = str4 == null ? "" : str4;
        this.parseMode = i;
    }
}
