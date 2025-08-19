package com.bytedance.novel.open_novel_impl.feed.xtab.data;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes46.dex */
public class XTabItem {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("index")
    public final Integer LIZIZ;

    @SerializedName("url")
    public final String LIZJ;

    @SerializedName("selected")
    public final Boolean LIZLLL;

    @SerializedName("id")
    public final String LJ;

    public final Boolean LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public XTabItem() {
        this("", 0, "", Boolean.FALSE, TabID.NONE.getValue());
    }

    public XTabItem(String str, Integer num, String str2, Boolean bool, String str3) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = bool;
        this.LJ = str3;
    }
}
