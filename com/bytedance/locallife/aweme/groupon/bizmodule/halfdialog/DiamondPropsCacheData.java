package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog;

import X.C994370bsG;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DiamondPropsCacheData extends C994370bsG {

    @SerializedName("anchor_view_id")
    public final String anchorViewID;

    @SerializedName("anchor_view_props")
    public final AnchorViewProps anchorViewProps;

    @SerializedName("dialog_props")
    public final DialogProps dialogProps;

    @SerializedName("group_id")
    public final String groupId;

    @SerializedName("search_height")
    public Integer searchHeight;

    @SerializedName("view_id")
    public String viewId;

    @SerializedName("x_tab_height")
    public Integer xTabHeight;

    public final String getAnchorViewID() {
        return this.anchorViewID;
    }

    public final AnchorViewProps getAnchorViewProps() {
        return this.anchorViewProps;
    }

    public final DialogProps getDialogProps() {
        return this.dialogProps;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final Integer getSearchHeight() {
        return this.searchHeight;
    }

    public final String getViewId() {
        return this.viewId;
    }

    public final Integer getXTabHeight() {
        return this.xTabHeight;
    }

    public DiamondPropsCacheData() {
        this("", "", "", null, null);
    }

    public final void setSearchHeight(Integer num) {
        this.searchHeight = num;
    }

    public final void setXTabHeight(Integer num) {
        this.xTabHeight = num;
    }

    public final void setViewId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.viewId = str;
    }

    public DiamondPropsCacheData(String viewId, String anchorViewID, String groupId, AnchorViewProps anchorViewProps, DialogProps dialogProps) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(anchorViewID, "anchorViewID");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        this.viewId = viewId;
        this.anchorViewID = anchorViewID;
        this.groupId = groupId;
        this.anchorViewProps = anchorViewProps;
        this.dialogProps = dialogProps;
    }
}
