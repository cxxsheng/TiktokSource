package com.ss.android.ugc.aweme.profile.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class NovelCollectStruct implements Serializable {

    @SerializedName("author")
    public String author;

    @SerializedName("book_id")
    public String bookId;

    @SerializedName("item_schema")
    public String itemSchema;

    @SerializedName("name")
    public String name;

    @SerializedName("read_progress")
    public int readCount;

    @SerializedName("read_process")
    public Double readProcess;

    @SerializedName("serial_count")
    public int serialCount;

    @SerializedName("thumb_url")
    public String thumbUrl;

    @SerializedName("word_num")
    public Long wordNum = 0L;

    @SerializedName("from_knowledge")
    public String fromKnowledge = "0";

    @SerializedName("bookshelf_invisible")
    public String bookShelfInVisible = "0";

    @SerializedName("bookshelf_invisible_tipword")
    public String bookShelfInVisibleWord = "";

    @SerializedName("genre")
    public String gene = "0";

    @SerializedName("book_type")
    public Integer bookShelfType = 0;

    @SerializedName("creation_status")
    public String creationStatus = "0";

    public final String getAuthor() {
        return this.author;
    }

    public final String getBookId() {
        return this.bookId;
    }

    public final String getBookShelfInVisible() {
        return this.bookShelfInVisible;
    }

    public final String getBookShelfInVisibleWord() {
        return this.bookShelfInVisibleWord;
    }

    public final Integer getBookShelfType() {
        return this.bookShelfType;
    }

    public final String getCreationStatus() {
        return this.creationStatus;
    }

    public final String getFromKnowledge() {
        return this.fromKnowledge;
    }

    public final String getGene() {
        return this.gene;
    }

    public final String getItemSchema() {
        return this.itemSchema;
    }

    public final String getName() {
        return this.name;
    }

    public final int getReadCount() {
        return this.readCount;
    }

    public final Double getReadProcess() {
        return this.readProcess;
    }

    public final int getSerialCount() {
        return this.serialCount;
    }

    public final String getThumbUrl() {
        return this.thumbUrl;
    }

    public final Long getWordNum() {
        return this.wordNum;
    }

    public final void setAuthor(String str) {
        this.author = str;
    }

    public final void setBookId(String str) {
        this.bookId = str;
    }

    public final void setBookShelfInVisible(String str) {
        this.bookShelfInVisible = str;
    }

    public final void setBookShelfType(Integer num) {
        this.bookShelfType = num;
    }

    public final void setCreationStatus(String str) {
        this.creationStatus = str;
    }

    public final void setFromKnowledge(String str) {
        this.fromKnowledge = str;
    }

    public final void setItemSchema(String str) {
        this.itemSchema = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setReadCount(int i) {
        this.readCount = i;
    }

    public final void setReadProcess(Double d) {
        this.readProcess = d;
    }

    public final void setSerialCount(int i) {
        this.serialCount = i;
    }

    public final void setThumbUrl(String str) {
        this.thumbUrl = str;
    }

    public final void setWordNum(Long l) {
        this.wordNum = l;
    }

    public final void setBookShelfInVisibleWord(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bookShelfInVisibleWord = str;
    }

    public final void setGene(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.gene = str;
    }
}
