package com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup;

import X.C980150bVK;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonDataStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.DialogUiConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PopupDataStruct {
    public static final C980150bVK Companion = new Object() { // from class: X.0bVK
    };

    @SerializedName("comm_data")
    public final CommonDataStruct commonData;

    @SerializedName("exclusive_card")
    public final List<Integer> exclusiveCard;
    public transient DialogUiConfig feedDialogUiConfig;

    @SerializedName("intercept_action")
    public final boolean interceptAction;
    public transient String style;

    @SerializedName("ui_config")
    public final String uiConfig;

    public final PopupDataStruct copy(CommonDataStruct commonDataStruct, String str, boolean z, List<Integer> list) {
        return new PopupDataStruct(commonDataStruct, str, z, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PopupDataStruct)) {
            return false;
        }
        PopupDataStruct popupDataStruct = (PopupDataStruct) obj;
        return Intrinsics.areEqual(this.commonData, popupDataStruct.commonData) && Intrinsics.areEqual(this.uiConfig, popupDataStruct.uiConfig) && this.interceptAction == popupDataStruct.interceptAction && Intrinsics.areEqual(this.exclusiveCard, popupDataStruct.exclusiveCard);
    }

    public int hashCode() {
        CommonDataStruct commonDataStruct = this.commonData;
        int iHashCode = (commonDataStruct == null ? 0 : commonDataStruct.hashCode()) * 31;
        String str = this.uiConfig;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.interceptAction ? 1231 : 1237)) * 31;
        List<Integer> list = this.exclusiveCard;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopupDataStruct(commonData=");
        sb.append(this.commonData);
        sb.append(", uiConfig=");
        sb.append(this.uiConfig);
        sb.append(", interceptAction=");
        sb.append(this.interceptAction);
        sb.append(", exclusiveCard=");
        sb.append(this.exclusiveCard);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CommonDataStruct getCommonData() {
        return this.commonData;
    }

    public final List<Integer> getExclusiveCard() {
        return this.exclusiveCard;
    }

    public final DialogUiConfig getFeedDialogUiConfig() {
        return this.feedDialogUiConfig;
    }

    public final boolean getInterceptAction() {
        return this.interceptAction;
    }

    public final String getStyle() {
        return this.style;
    }

    public final String getUiConfig() {
        return this.uiConfig;
    }

    public PopupDataStruct() {
        this(null, null, false, null);
    }

    public final void setFeedDialogUiConfig(DialogUiConfig dialogUiConfig) {
        this.feedDialogUiConfig = dialogUiConfig;
    }

    public final void setStyle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.style = str;
    }

    public PopupDataStruct(CommonDataStruct commonDataStruct, String str, boolean z, List<Integer> list) {
        this.commonData = commonDataStruct;
        this.uiConfig = str;
        this.interceptAction = z;
        this.exclusiveCard = list;
        this.style = "dialog";
    }
}
