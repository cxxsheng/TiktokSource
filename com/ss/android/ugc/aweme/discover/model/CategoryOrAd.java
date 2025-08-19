package com.ss.android.ugc.aweme.discover.model;

import java.io.Serializable;

/* loaded from: classes40.dex */
public final class CategoryOrAd implements Serializable {
    public static final long serialVersionUID = 42;
    public final CategoryListAdInfo ad;
    public final Category category;

    public int hashCode() {
        return super.hashCode();
    }

    public boolean isAd() {
        if (this.ad != null) {
            return true;
        }
        return false;
    }

    public boolean isCategory() {
        if (this.category != null) {
            return true;
        }
        return false;
    }

    public String toString() {
        if (isAd()) {
            return String.format("CategoryOrAd[Ad %d]", this.ad.getAdId());
        }
        if (this.category.getChallenge() != null) {
            return String.format("CategoryOrAd[Category.challenge %s]", this.category.getChallenge().getDesc());
        }
        if (this.category.getMusic() != null) {
            return String.format("CategoryOrAd[Category.music %s]", this.category.getMusic().getAlbum());
        }
        if (this.category.getItems() != null) {
            return String.format("CategoryOrAd[Category.items %d]", Integer.valueOf(this.category.getItems().size()));
        }
        return "CategoryOrAd[Category.unknown]";
    }

    public CategoryOrAd(CategoryListAdInfo categoryListAdInfo) {
        this.ad = categoryListAdInfo;
    }

    public CategoryOrAd(Category category) {
        this.category = category;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CategoryOrAd)) {
            return false;
        }
        CategoryOrAd categoryOrAd = (CategoryOrAd) obj;
        if (isCategory() && categoryOrAd.isCategory()) {
            if (this.category.getChallenge() != null && categoryOrAd.category.getChallenge() != null) {
                return this.category.getChallenge().getCid().equals(categoryOrAd.category.getChallenge().getCid());
            }
            if (this.category.getMusic() == null || categoryOrAd.category.getMusic() == null) {
                return false;
            }
            return this.category.getMusic().equals(categoryOrAd.category.getMusic());
        }
        if (!isAd() || !categoryOrAd.isAd()) {
            return false;
        }
        CategoryListAdInfo categoryListAdInfo = this.ad;
        CategoryListAdInfo categoryListAdInfo2 = categoryOrAd.ad;
        if (categoryListAdInfo != categoryListAdInfo2) {
            if (categoryListAdInfo == null || categoryListAdInfo2 == null) {
                return false;
            }
            Long adId = categoryListAdInfo.getAdId();
            Long adId2 = categoryListAdInfo2.getAdId();
            if (adId == null) {
                if (adId2 != null) {
                    return false;
                }
            } else {
                return adId.equals(adId2);
            }
        }
        return true;
    }
}
