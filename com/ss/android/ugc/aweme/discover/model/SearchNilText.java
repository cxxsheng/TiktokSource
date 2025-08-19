package com.ss.android.ugc.aweme.discover.model;

import java.io.Serializable;

/* loaded from: classes15.dex */
public class SearchNilText implements Serializable {
    public String content;
    public String link;
    public String url;

    public SearchNilText() {
    }

    public String getContent() {
        return this.content;
    }

    public String getLink() {
        return this.link;
    }

    public String getUrl() {
        return this.url;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setLink(String str) {
        this.link = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public SearchNilText(String str, String str2, String str3) {
        this.content = str;
        this.link = str2;
        this.url = str3;
    }
}
