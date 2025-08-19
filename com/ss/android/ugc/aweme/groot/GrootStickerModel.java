package com.ss.android.ugc.aweme.groot;

import com.ss.android.ugc.aweme.sticker.data.GrootDetailInfoStruct;
import com.ss.android.ugc.aweme.sticker.data.GrootModelResultStruct;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class GrootStickerModel implements Serializable {
    public String baikeId;
    public String curCoverPath;
    public String fromParentId;
    public GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct;
    public Integer isGrootNew;
    public Integer isGrootToastShow;
    public String projectId;
    public String reactId;
    public String speciesName;
    public String themeId;
    public String themeName;

    public final GrootStickerModel copy(GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct, String str, String str2, Integer num, Integer num2, String str3, String str4, String str5, String str6, String str7, String str8) {
        return new GrootStickerModel(grootModelResultStruct, str, str2, num, num2, str3, str4, str5, str6, str7, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GrootStickerModel)) {
            return false;
        }
        GrootStickerModel grootStickerModel = (GrootStickerModel) obj;
        return Intrinsics.areEqual(this.grootModelResultStruct, grootStickerModel.grootModelResultStruct) && Intrinsics.areEqual(this.reactId, grootStickerModel.reactId) && Intrinsics.areEqual(this.fromParentId, grootStickerModel.fromParentId) && Intrinsics.areEqual(this.isGrootNew, grootStickerModel.isGrootNew) && Intrinsics.areEqual(this.isGrootToastShow, grootStickerModel.isGrootToastShow) && Intrinsics.areEqual(this.curCoverPath, grootStickerModel.curCoverPath) && Intrinsics.areEqual(this.baikeId, grootStickerModel.baikeId) && Intrinsics.areEqual(this.speciesName, grootStickerModel.speciesName) && Intrinsics.areEqual(this.projectId, grootStickerModel.projectId) && Intrinsics.areEqual(this.themeId, grootStickerModel.themeId) && Intrinsics.areEqual(this.themeName, grootStickerModel.themeName);
    }

    public int hashCode() {
        GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct = this.grootModelResultStruct;
        int iHashCode = (grootModelResultStruct == null ? 0 : grootModelResultStruct.hashCode()) * 31;
        String str = this.reactId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fromParentId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.isGrootNew;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.isGrootToastShow;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.curCoverPath;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.baikeId;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.speciesName;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.projectId;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.themeId;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.themeName;
        return iHashCode10 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "GrootStickerModel(grootModelResultStruct=" + this.grootModelResultStruct + ", reactId=" + this.reactId + ", fromParentId=" + this.fromParentId + ", isGrootNew=" + this.isGrootNew + ", isGrootToastShow=" + this.isGrootToastShow + ", curCoverPath=" + this.curCoverPath + ", baikeId=" + this.baikeId + ", speciesName=" + this.speciesName + ", projectId=" + this.projectId + ", themeId=" + this.themeId + ", themeName=" + this.themeName + ')';
    }

    public final String getBaikeId() {
        return this.baikeId;
    }

    public final String getCurCoverPath() {
        return this.curCoverPath;
    }

    public final String getFromParentId() {
        return this.fromParentId;
    }

    public final GrootModelResultStruct<GrootDetailInfoStruct> getGrootModelResultStruct() {
        return this.grootModelResultStruct;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final String getReactId() {
        return this.reactId;
    }

    public final String getSpeciesName() {
        return this.speciesName;
    }

    public final String getThemeId() {
        return this.themeId;
    }

    public final String getThemeName() {
        return this.themeName;
    }

    public final Integer isGrootNew() {
        return this.isGrootNew;
    }

    public final Integer isGrootToastShow() {
        return this.isGrootToastShow;
    }

    public GrootStickerModel() {
        this(null, "", "", 0, 0, "", "", "", "", "", "");
    }

    public final void setBaikeId(String str) {
        this.baikeId = str;
    }

    public final void setCurCoverPath(String str) {
        this.curCoverPath = str;
    }

    public final void setFromParentId(String str) {
        this.fromParentId = str;
    }

    public final void setGrootModelResultStruct(GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct) {
        this.grootModelResultStruct = grootModelResultStruct;
    }

    public final void setGrootNew(Integer num) {
        this.isGrootNew = num;
    }

    public final void setGrootToastShow(Integer num) {
        this.isGrootToastShow = num;
    }

    public final void setProjectId(String str) {
        this.projectId = str;
    }

    public final void setReactId(String str) {
        this.reactId = str;
    }

    public final void setSpeciesName(String str) {
        this.speciesName = str;
    }

    public final void setThemeId(String str) {
        this.themeId = str;
    }

    public final void setThemeName(String str) {
        this.themeName = str;
    }

    public GrootStickerModel(GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct, String str, String str2, Integer num, Integer num2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.grootModelResultStruct = grootModelResultStruct;
        this.reactId = str;
        this.fromParentId = str2;
        this.isGrootNew = num;
        this.isGrootToastShow = num2;
        this.curCoverPath = str3;
        this.baikeId = str4;
        this.speciesName = str5;
        this.projectId = str6;
        this.themeId = str7;
        this.themeName = str8;
    }
}
