package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes31.dex */
public final class EntryLimitExt implements Serializable {

    @SerializedName("entry_button_text")
    public String entryBtn;

    @SerializedName("entry_detail")
    public String entryDetail;

    @SerializedName("entry_detail_template")
    public List<EntryDetailTemplate> entryDetailTemplate;

    @SerializedName("entry_type")
    public Integer entryType;

    public final String getEntryBtn() {
        return this.entryBtn;
    }

    public final String getEntryDetail() {
        return this.entryDetail;
    }

    public final List<EntryDetailTemplate> getEntryDetailTemplate() {
        return this.entryDetailTemplate;
    }

    public final Integer getEntryType() {
        return this.entryType;
    }

    public final void setEntryBtn(String str) {
        this.entryBtn = str;
    }

    public final void setEntryDetail(String str) {
        this.entryDetail = str;
    }

    public final void setEntryDetailTemplate(List<EntryDetailTemplate> list) {
        this.entryDetailTemplate = list;
    }

    public final void setEntryType(Integer num) {
        this.entryType = num;
    }
}
