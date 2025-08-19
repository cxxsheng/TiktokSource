package com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class CardConfig implements Serializable {

    @SerializedName("enable_share_mask_container")
    public boolean enableShareMaskContainer;

    @SerializedName("use_wrap_contentLayout")
    public boolean useWrapContentLayout;

    @SerializedName("enable_bottom_divider")
    public boolean enableBottomDivider = true;

    @SerializedName("enable_top_divider")
    public boolean enableTopDivider = true;

    @SerializedName("enable_popular_card")
    public boolean enablePopularCard = true;

    @SerializedName("enable_ambient")
    public boolean enableAmbient = true;

    @SerializedName("ui_quality_upgrade")
    public boolean uiQualityUpgrade = true;

    @SerializedName("update_card_padding")
    public boolean updateCardPadding = true;

    @SerializedName("show_schema_toast")
    public boolean showSchemaToast = true;

    @SerializedName("report_search_card_height")
    public boolean reportSearchCardHeight = true;

    @SerializedName("enable_image_preload")
    public boolean enableImagePreload = true;

    @SerializedName("enable_feed_back")
    public boolean enableFeedback = true;

    @SerializedName("disable_album_loop_when_back")
    public boolean disableAlbumLoopWhenBack = true;

    public final boolean getDisableAlbumLoopWhenBack() {
        return this.disableAlbumLoopWhenBack;
    }

    public final boolean getEnableAmbient() {
        return this.enableAmbient;
    }

    public final boolean getEnableBottomDivider() {
        return this.enableBottomDivider;
    }

    public final boolean getEnableFeedback() {
        return this.enableFeedback;
    }

    public final boolean getEnableImagePreload() {
        return this.enableImagePreload;
    }

    public final boolean getEnablePopularCard() {
        return this.enablePopularCard;
    }

    public final boolean getEnableShareMaskContainer() {
        return this.enableShareMaskContainer;
    }

    public final boolean getEnableTopDivider() {
        return this.enableTopDivider;
    }

    public final boolean getReportSearchCardHeight() {
        return this.reportSearchCardHeight;
    }

    public final boolean getShowSchemaToast() {
        return this.showSchemaToast;
    }

    public final boolean getUiQualityUpgrade() {
        return this.uiQualityUpgrade;
    }

    public final boolean getUpdateCardPadding() {
        return this.updateCardPadding;
    }

    public final boolean getUseWrapContentLayout() {
        return this.useWrapContentLayout;
    }

    public final void setDisableAlbumLoopWhenBack(boolean z) {
        this.disableAlbumLoopWhenBack = z;
    }

    public final void setEnableAmbient(boolean z) {
        this.enableAmbient = z;
    }

    public final void setEnableBottomDivider(boolean z) {
        this.enableBottomDivider = z;
    }

    public final void setEnableFeedback(boolean z) {
        this.enableFeedback = z;
    }

    public final void setEnableImagePreload(boolean z) {
        this.enableImagePreload = z;
    }

    public final void setEnablePopularCard(boolean z) {
        this.enablePopularCard = z;
    }

    public final void setEnableShareMaskContainer(boolean z) {
        this.enableShareMaskContainer = z;
    }

    public final void setEnableTopDivider(boolean z) {
        this.enableTopDivider = z;
    }

    public final void setReportSearchCardHeight(boolean z) {
        this.reportSearchCardHeight = z;
    }

    public final void setShowSchemaToast(boolean z) {
        this.showSchemaToast = z;
    }

    public final void setUiQualityUpgrade(boolean z) {
        this.uiQualityUpgrade = z;
    }

    public final void setUpdateCardPadding(boolean z) {
        this.updateCardPadding = z;
    }

    public final void setUseWrapContentLayout(boolean z) {
        this.useWrapContentLayout = z;
    }
}
