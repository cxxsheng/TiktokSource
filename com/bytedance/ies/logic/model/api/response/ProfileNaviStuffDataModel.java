package com.bytedance.ies.logic.model.api.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ProfileNaviStuffDataModel implements Serializable {

    @SerializedName("category")
    public String category;

    @SerializedName("name")
    public String name;

    @SerializedName("source")
    public String source;

    public final ProfileNaviStuffDataModel copy(String str, String str2, String str3) {
        return new ProfileNaviStuffDataModel(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileNaviStuffDataModel)) {
            return false;
        }
        ProfileNaviStuffDataModel profileNaviStuffDataModel = (ProfileNaviStuffDataModel) obj;
        return Intrinsics.areEqual(this.name, profileNaviStuffDataModel.name) && Intrinsics.areEqual(this.category, profileNaviStuffDataModel.category) && Intrinsics.areEqual(this.source, profileNaviStuffDataModel.source);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.category;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.source;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileNaviStuffDataModel(name=");
        sb.append(this.name);
        sb.append(", category=");
        sb.append(this.category);
        sb.append(", source=");
        sb.append(this.source);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSource() {
        return this.source;
    }

    public ProfileNaviStuffDataModel() {
        this("", "", "");
    }

    public final void setCategory(String str) {
        this.category = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public ProfileNaviStuffDataModel(String str, String str2, String str3) {
        this.name = str;
        this.category = str2;
        this.source = str3;
    }
}
