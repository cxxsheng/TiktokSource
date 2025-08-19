package com.bytedance.ies.logic.model.api.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ProfileNaviDataModel implements Serializable {

    @SerializedName("animated_gifs")
    public List<Object> animationList;

    @SerializedName("background_color")
    public String background_color;

    @SerializedName("features")
    public List<ProfileNaviFeatureDataModel> features;

    @SerializedName("navi_id")
    public String navi_id;

    @SerializedName("staticImage")
    public List<Object> staticImage;

    @SerializedName("user_id")
    public String user_id;

    public final ProfileNaviDataModel copy(String str, String str2, String str3, List<Object> list, List<ProfileNaviFeatureDataModel> list2, List<Object> list3) {
        return new ProfileNaviDataModel(str, str2, str3, list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileNaviDataModel)) {
            return false;
        }
        ProfileNaviDataModel profileNaviDataModel = (ProfileNaviDataModel) obj;
        return Intrinsics.areEqual(this.navi_id, profileNaviDataModel.navi_id) && Intrinsics.areEqual(this.user_id, profileNaviDataModel.user_id) && Intrinsics.areEqual(this.background_color, profileNaviDataModel.background_color) && Intrinsics.areEqual(this.animationList, profileNaviDataModel.animationList) && Intrinsics.areEqual(this.features, profileNaviDataModel.features) && Intrinsics.areEqual(this.staticImage, profileNaviDataModel.staticImage);
    }

    public int hashCode() {
        String str = this.navi_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.user_id;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.background_color;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<Object> list = this.animationList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<ProfileNaviFeatureDataModel> list2 = this.features;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Object> list3 = this.staticImage;
        return iHashCode5 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileNaviDataModel(navi_id=");
        sb.append(this.navi_id);
        sb.append(", user_id=");
        sb.append(this.user_id);
        sb.append(", background_color=");
        sb.append(this.background_color);
        sb.append(", animationList=");
        sb.append(this.animationList);
        sb.append(", features=");
        sb.append(this.features);
        sb.append(", staticImage=");
        sb.append(this.staticImage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Object> getAnimationList() {
        return this.animationList;
    }

    public final String getBackground_color() {
        return this.background_color;
    }

    public final List<ProfileNaviFeatureDataModel> getFeatures() {
        return this.features;
    }

    public final String getNavi_id() {
        return this.navi_id;
    }

    public final List<Object> getStaticImage() {
        return this.staticImage;
    }

    public final String getUser_id() {
        return this.user_id;
    }

    public ProfileNaviDataModel() {
        this(null, null, "#A5E6FF", null, null, null);
    }

    public final void setAnimationList(List<Object> list) {
        this.animationList = list;
    }

    public final void setBackground_color(String str) {
        this.background_color = str;
    }

    public final void setFeatures(List<ProfileNaviFeatureDataModel> list) {
        this.features = list;
    }

    public final void setNavi_id(String str) {
        this.navi_id = str;
    }

    public final void setStaticImage(List<Object> list) {
        this.staticImage = list;
    }

    public final void setUser_id(String str) {
        this.user_id = str;
    }

    public ProfileNaviDataModel(String str, String str2, String str3, List<Object> list, List<ProfileNaviFeatureDataModel> list2, List<Object> list3) {
        this.navi_id = str;
        this.user_id = str2;
        this.background_color = str3;
        this.animationList = list;
        this.features = list2;
        this.staticImage = list3;
    }
}
