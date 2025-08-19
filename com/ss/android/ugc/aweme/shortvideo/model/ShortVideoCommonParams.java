package com.ss.android.ugc.aweme.shortvideo.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ShortVideoCommonParams {
    public final String contentSource;
    public final String contentType;
    public final String creationId;
    public final String customStickerEntrance;
    public final String enterFrom;
    public final String enterMethod;
    public final Integer isDraft;
    public final Integer isInitiator;
    public final Integer isMultiContent;
    public final Boolean isSocialCamera;
    public final Integer isSyncPage;
    public final String mixType;
    public final String shootWay;
    public final String textType;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortVideoCommonParams)) {
            return false;
        }
        ShortVideoCommonParams shortVideoCommonParams = (ShortVideoCommonParams) obj;
        return Intrinsics.areEqual(this.shootWay, shortVideoCommonParams.shootWay) && Intrinsics.areEqual(this.contentSource, shortVideoCommonParams.contentSource) && Intrinsics.areEqual(this.contentType, shortVideoCommonParams.contentType) && Intrinsics.areEqual(this.creationId, shortVideoCommonParams.creationId) && Intrinsics.areEqual(this.enterFrom, shortVideoCommonParams.enterFrom) && Intrinsics.areEqual(this.enterMethod, shortVideoCommonParams.enterMethod) && Intrinsics.areEqual(this.textType, shortVideoCommonParams.textType) && Intrinsics.areEqual(this.customStickerEntrance, shortVideoCommonParams.customStickerEntrance) && Intrinsics.areEqual(this.isInitiator, shortVideoCommonParams.isInitiator) && Intrinsics.areEqual(this.isMultiContent, shortVideoCommonParams.isMultiContent) && Intrinsics.areEqual(this.mixType, shortVideoCommonParams.mixType) && Intrinsics.areEqual(this.isDraft, shortVideoCommonParams.isDraft) && Intrinsics.areEqual(this.isSyncPage, shortVideoCommonParams.isSyncPage) && Intrinsics.areEqual(this.isSocialCamera, shortVideoCommonParams.isSocialCamera);
    }

    public final int hashCode() {
        String str = this.shootWay;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.contentSource;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.contentType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.creationId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.enterFrom;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.enterMethod;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.textType;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.customStickerEntrance;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num = this.isInitiator;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.isMultiContent;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str9 = this.mixType;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num3 = this.isDraft;
        int iHashCode12 = (iHashCode11 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.isSyncPage;
        int iHashCode13 = (iHashCode12 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Boolean bool = this.isSocialCamera;
        return iHashCode13 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "ShortVideoCommonParams(shootWay=" + this.shootWay + ", contentSource=" + this.contentSource + ", contentType=" + this.contentType + ", creationId=" + this.creationId + ", enterFrom=" + this.enterFrom + ", enterMethod=" + this.enterMethod + ", textType=" + this.textType + ", customStickerEntrance=" + this.customStickerEntrance + ", isInitiator=" + this.isInitiator + ", isMultiContent=" + this.isMultiContent + ", mixType=" + this.mixType + ", isDraft=" + this.isDraft + ", isSyncPage=" + this.isSyncPage + ", isSocialCamera=" + this.isSocialCamera + ')';
    }

    public final String LIZ() {
        return this.contentSource;
    }

    public final String LIZIZ() {
        return this.contentType;
    }

    public final String LIZJ() {
        return this.creationId;
    }

    public final String LIZLLL() {
        return this.customStickerEntrance;
    }

    public final String LJ() {
        return this.enterFrom;
    }

    public final String LJFF() {
        return this.enterMethod;
    }

    public final String LJI() {
        return this.mixType;
    }

    public final String LJII() {
        return this.shootWay;
    }

    public final String LJIIIIZZ() {
        return this.textType;
    }

    public final Integer LJIIIZ() {
        return this.isDraft;
    }

    public final Integer LJIIJ() {
        return this.isInitiator;
    }

    public final Integer LJIIJJI() {
        return this.isMultiContent;
    }

    public final Boolean LJIIL() {
        return this.isSocialCamera;
    }

    public final Integer LJIILIIL() {
        return this.isSyncPage;
    }

    public ShortVideoCommonParams(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, Integer num2, String str9, Integer num3, Integer num4, Boolean bool, int i) {
        String str10 = str6;
        String str11 = str7;
        String str12 = str8;
        Integer num5 = num;
        Integer num6 = num2;
        String str13 = str9;
        Integer num7 = num3;
        Boolean bool2 = bool;
        String str14 = (i & 16) != 0 ? null : str5;
        str10 = (i & 32) != 0 ? null : str10;
        str11 = (i & 64) != 0 ? null : str11;
        str12 = (i & 128) != 0 ? null : str12;
        num5 = (i & 256) != 0 ? null : num5;
        num6 = (i & 512) != 0 ? null : num6;
        str13 = (i & 1024) != 0 ? null : str13;
        num7 = (i & 2048) != 0 ? null : num7;
        Integer num8 = (i & 4096) == 0 ? num4 : null;
        bool2 = (i & 8192) != 0 ? Boolean.FALSE : bool2;
        this.shootWay = str;
        this.contentSource = str2;
        this.contentType = str3;
        this.creationId = str4;
        this.enterFrom = str14;
        this.enterMethod = str10;
        this.textType = str11;
        this.customStickerEntrance = str12;
        this.isInitiator = num5;
        this.isMultiContent = num6;
        this.mixType = str13;
        this.isDraft = num7;
        this.isSyncPage = num8;
        this.isSocialCamera = bool2;
    }
}
