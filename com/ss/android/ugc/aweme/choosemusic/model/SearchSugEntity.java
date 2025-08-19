package com.ss.android.ugc.aweme.choosemusic.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.Position;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes52.dex */
public final class SearchSugEntity implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;
    public Map<String, String> extraParam;
    public boolean isMobShow;

    @SerializedName("pos")
    public List<? extends Position> position;

    @SerializedName("word_record")
    public Word wordRecord;

    public final String getContent() {
        return this.content;
    }

    public final Map<String, String> getExtraParam() {
        return this.extraParam;
    }

    public final List<Position> getPosition() {
        return this.position;
    }

    public final Word getWordRecord() {
        return this.wordRecord;
    }

    public final boolean isMobShow() {
        return this.isMobShow;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setExtraParam(Map<String, String> map) {
        this.extraParam = map;
    }

    public final void setMobShow(boolean z) {
        this.isMobShow = z;
    }

    public final void setPosition(List<? extends Position> list) {
        this.position = list;
    }

    public final void setWordRecord(Word word) {
        this.wordRecord = word;
    }
}
