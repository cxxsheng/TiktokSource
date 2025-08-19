package com.ss.android.ugc.aweme.music.choosemusic.history;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes5.dex */
public class MusicSearchHistory {

    @SerializedName("keyword")
    public String keyword;

    @SerializedName("int")
    public int type;

    public MusicSearchHistory() {
    }

    public String getKeyword() {
        return this.keyword;
    }

    public int getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.keyword;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public void setKeyword(String str) {
        this.keyword = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public MusicSearchHistory(String str) {
        this.keyword = str;
        this.type = 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        String str = this.keyword;
        String str2 = ((MusicSearchHistory) obj).keyword;
        if (str != null) {
            return str.equals(str2);
        }
        if (str2 == null) {
            return true;
        }
        return false;
    }

    public MusicSearchHistory(String str, int i) {
        this.keyword = str;
        this.type = i;
    }
}
