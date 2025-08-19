package com.dragon.reader.lib.datalevel.model;

import X.C2216471BiE;
import com.dragon.reader.lib.model.ProgressData;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class Book extends AbsExtra {
    public static final C2216471BiE Companion = new Object() { // from class: X.1BiE
    };
    public static final long serialVersionUID = -1621951203594L;
    public String bookId;
    public int catalogMaxLevel;
    public ProgressData progressData;
    public String bookName = "";
    public String authorName = "";
    public String bookCoverUrl = "";
    public List<Catalog> catalogTreeList = new LinkedList();
    public LinkedHashMap<String, ChapterItem> chapterLinkedHashMap = new LinkedHashMap<>();

    public final String getAuthorName() {
        return this.authorName;
    }

    public final String getBookCoverUrl() {
        return this.bookCoverUrl;
    }

    public final String getBookId() {
        return this.bookId;
    }

    public final String getBookName() {
        return this.bookName;
    }

    public final int getCatalogMaxLevel() {
        return this.catalogMaxLevel;
    }

    public final List<Catalog> getCatalogTreeList() {
        return this.catalogTreeList;
    }

    public final LinkedHashMap<String, ChapterItem> getChapterLinkedHashMap() {
        return this.chapterLinkedHashMap;
    }

    public final ProgressData getProgressData() {
        return this.progressData;
    }

    public final void setCatalogMaxLevel(int i) {
        this.catalogMaxLevel = i;
    }

    public final void setCatalogTreeList(List<Catalog> list) {
        this.catalogTreeList = list;
    }

    public final void setChapterLinkedHashMap(LinkedHashMap<String, ChapterItem> linkedHashMap) {
        this.chapterLinkedHashMap = linkedHashMap;
    }

    public final void setProgressData(ProgressData progressData) {
        this.progressData = progressData;
    }

    public final void setAuthorName(String str) {
        if (str == null) {
            str = "";
        }
        this.authorName = str;
    }

    public final void setBookCoverUrl(String str) {
        if (str == null) {
            str = "";
        }
        this.bookCoverUrl = str;
    }

    public final void setBookName(String str) {
        if (str == null) {
            str = "";
        }
        this.bookName = str;
    }

    public Book(String str) {
        ProgressData progressDataEmpty = ProgressData.empty();
        Intrinsics.checkExpressionValueIsNotNull(progressDataEmpty, "ProgressData.empty()");
        this.progressData = progressDataEmpty;
        this.catalogMaxLevel = 1;
        this.bookId = str;
    }
}
