package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class OpenLiveTakePageSchemaModel extends BaseSchemaModel {

    @SerializedName("ban_show_clear_dialog")
    public Boolean banShowClearDialog;

    @SerializedName("source_params")
    public String sourceParams;

    @SerializedName("record_tab_only")
    public Boolean recordTabOnly = Boolean.FALSE;

    @SerializedName("refer")
    public String refer = "";

    @SerializedName("previous_page")
    public String previousPage = "";

    @SerializedName("shoot_way")
    public String shootWay = "";

    @SerializedName("enable_init_camera_early")
    public Boolean enableInitCameraEarly = Boolean.TRUE;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_open_live";
    }

    public final Boolean getBanShowClearDialog() {
        return this.banShowClearDialog;
    }

    public final Boolean getEnableInitCameraEarly() {
        return this.enableInitCameraEarly;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final Boolean getRecordTabOnly() {
        return this.recordTabOnly;
    }

    public final String getRefer() {
        return this.refer;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final String getSourceParams() {
        return this.sourceParams;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceParams: ");
        sb.append(this.sourceParams);
        sb.append(", recordTabOnly: ");
        sb.append(this.recordTabOnly);
        sb.append(", refer: ");
        sb.append(this.refer);
        sb.append(", previousPage: ");
        sb.append(this.previousPage);
        sb.append(", shootWay: ");
        sb.append(this.shootWay);
        sb.append(", banShowClearDialog: ");
        sb.append(this.banShowClearDialog);
        sb.append(", enableInitCameraEarly: ");
        sb.append(this.enableInitCameraEarly);
        return StringBuilderCache.release(sb);
    }

    public final void setBanShowClearDialog(Boolean bool) {
        this.banShowClearDialog = bool;
    }

    public final void setEnableInitCameraEarly(Boolean bool) {
        this.enableInitCameraEarly = bool;
    }

    public final void setPreviousPage(String str) {
        this.previousPage = str;
    }

    public final void setRecordTabOnly(Boolean bool) {
        this.recordTabOnly = bool;
    }

    public final void setRefer(String str) {
        this.refer = str;
    }

    public final void setShootWay(String str) {
        this.shootWay = str;
    }

    public final void setSourceParams(String str) {
        this.sourceParams = str;
    }
}
