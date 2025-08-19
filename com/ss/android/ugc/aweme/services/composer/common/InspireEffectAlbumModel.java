package com.ss.android.ugc.aweme.services.composer.common;

import java.io.Serializable;
import java.util.Map;

/* loaded from: classes2.dex */
public final class InspireEffectAlbumModel implements Serializable {
    public Integer categoryId;
    public String categoryName;
    public String enterFrom;
    public Map<String, String> extra;
    public String shootEnterFrom;

    public final Integer getCategoryId() {
        return this.categoryId;
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final String getShootEnterFrom() {
        return this.shootEnterFrom;
    }

    public final void setCategoryId(Integer num) {
        this.categoryId = num;
    }

    public final void setCategoryName(String str) {
        this.categoryName = str;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setShootEnterFrom(String str) {
        this.shootEnterFrom = str;
    }
}
