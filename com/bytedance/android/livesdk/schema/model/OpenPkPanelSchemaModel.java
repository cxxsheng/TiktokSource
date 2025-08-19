package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenPkPanelSchemaModel extends BaseSchemaModel {

    @SerializedName("guide_type")
    public final String guideType;

    @SerializedName("page")
    public final String page;

    @SerializedName("tab_type")
    public final Integer tabType;

    @SerializedName("to_user_group")
    public final String toUserGroup;

    @SerializedName("watch_uv")
    public final int watchUv;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_open_pk_panel";
    }

    public final String getGuideType() {
        return this.guideType;
    }

    public final String getPage() {
        return this.page;
    }

    public final Integer getTabType() {
        return this.tabType;
    }

    public final String getToUserGroup() {
        return this.toUserGroup;
    }

    public final int getWatchUv() {
        return this.watchUv;
    }

    public OpenPkPanelSchemaModel() {
        this("", 0, "", "", null);
    }

    public OpenPkPanelSchemaModel(String guideType, int i, String toUserGroup, String page, Integer num) {
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        Intrinsics.checkNotNullParameter(toUserGroup, "toUserGroup");
        Intrinsics.checkNotNullParameter(page, "page");
        this.guideType = guideType;
        this.watchUv = i;
        this.toUserGroup = toUserGroup;
        this.page = page;
        this.tabType = num;
    }
}
