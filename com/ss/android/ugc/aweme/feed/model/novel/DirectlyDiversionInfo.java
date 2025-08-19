package com.ss.android.ugc.aweme.feed.model.novel;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DirectlyDiversionInfo implements Serializable {

    @SerializedName("app_schema")
    public final String appScheme;

    @SerializedName("can_popup")
    public final Boolean canPopup;

    @SerializedName("is_novel_user")
    public final Boolean isNovelUser;

    @SerializedName("bottom_bar_popup_info")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public final DirectlyDiversionPopupInfo popupInfo;

    @SerializedName("right_content")
    public final String rightContent;

    @SerializedName("z_link")
    public final String zlink;

    public final DirectlyDiversionInfo copy(String str, Boolean bool, Boolean bool2, String str2, String str3, DirectlyDiversionPopupInfo directlyDiversionPopupInfo) {
        return new DirectlyDiversionInfo(str, bool, bool2, str2, str3, directlyDiversionPopupInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DirectlyDiversionInfo)) {
            return false;
        }
        DirectlyDiversionInfo directlyDiversionInfo = (DirectlyDiversionInfo) obj;
        return Intrinsics.areEqual(this.rightContent, directlyDiversionInfo.rightContent) && Intrinsics.areEqual(this.isNovelUser, directlyDiversionInfo.isNovelUser) && Intrinsics.areEqual(this.canPopup, directlyDiversionInfo.canPopup) && Intrinsics.areEqual(this.appScheme, directlyDiversionInfo.appScheme) && Intrinsics.areEqual(this.zlink, directlyDiversionInfo.zlink) && Intrinsics.areEqual(this.popupInfo, directlyDiversionInfo.popupInfo);
    }

    public int hashCode() {
        String str = this.rightContent;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isNovelUser;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.canPopup;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str2 = this.appScheme;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.zlink;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        DirectlyDiversionPopupInfo directlyDiversionPopupInfo = this.popupInfo;
        return iHashCode5 + (directlyDiversionPopupInfo != null ? directlyDiversionPopupInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DirectlyDiversionInfo(rightContent=");
        sb.append(this.rightContent);
        sb.append(", isNovelUser=");
        sb.append(this.isNovelUser);
        sb.append(", canPopup=");
        sb.append(this.canPopup);
        sb.append(", appScheme=");
        sb.append(this.appScheme);
        sb.append(", zlink=");
        sb.append(this.zlink);
        sb.append(", popupInfo=");
        sb.append(this.popupInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAppScheme() {
        return this.appScheme;
    }

    public final Boolean getCanPopup() {
        return this.canPopup;
    }

    public final DirectlyDiversionPopupInfo getPopupInfo() {
        return this.popupInfo;
    }

    public final String getRightContent() {
        return this.rightContent;
    }

    public final String getZlink() {
        return this.zlink;
    }

    public final Boolean isNovelUser() {
        return this.isNovelUser;
    }

    public DirectlyDiversionInfo() {
        this(null, Boolean.TRUE, Boolean.FALSE, null, null, null);
    }

    public DirectlyDiversionInfo(String str, Boolean bool, Boolean bool2, String str2, String str3, DirectlyDiversionPopupInfo directlyDiversionPopupInfo) {
        this.rightContent = str;
        this.isNovelUser = bool;
        this.canPopup = bool2;
        this.appScheme = str2;
        this.zlink = str3;
        this.popupInfo = directlyDiversionPopupInfo;
    }
}
