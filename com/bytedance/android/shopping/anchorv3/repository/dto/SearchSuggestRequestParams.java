package com.bytedance.android.shopping.anchorv3.repository.dto;

import X.C317570CQe;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class SearchSuggestRequestParams implements Serializable {
    public static final C317570CQe Companion = new Object() { // from class: X.0CQe
    };
    public String businessId;
    public String categoryName;
    public String pd;
    public final String penetrateParams;
    public String promotionId;
    public String wordSource;

    public final String getBusinessId() {
        return this.businessId;
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final String getPd() {
        return this.pd;
    }

    public final String getPenetrateParams() {
        return this.penetrateParams;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final String getWordSource() {
        return this.wordSource;
    }

    public SearchSuggestRequestParams() {
        this(null, null, null, null, null, null);
    }

    public final void setBusinessId(String str) {
        this.businessId = str;
    }

    public final void setCategoryName(String str) {
        this.categoryName = str;
    }

    public final void setPd(String str) {
        this.pd = str;
    }

    public final void setPromotionId(String str) {
        this.promotionId = str;
    }

    public final void setWordSource(String str) {
        this.wordSource = str;
    }

    public SearchSuggestRequestParams(String str, String str2, String str3, String str4, String str5, String str6) {
        this.businessId = str;
        this.pd = str2;
        this.categoryName = str3;
        this.wordSource = str4;
        this.promotionId = str5;
        this.penetrateParams = str6;
    }
}
