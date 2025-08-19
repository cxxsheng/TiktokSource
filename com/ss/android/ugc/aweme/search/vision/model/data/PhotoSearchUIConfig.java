package com.ss.android.ugc.aweme.search.vision.model.data;

import X.C1198700hBp;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class PhotoSearchUIConfig implements Serializable {
    public static final C1198700hBp Companion = new Object() { // from class: X.0hBp
    };

    @SerializedName("bg_color")
    public String bgColor;

    @SerializedName("enable_pull_down_close")
    public boolean enablePullDownClose;

    @SerializedName("enable_skip_collapsed")
    public boolean enableSkipCollapsed;

    @SerializedName("has_origin_card")
    public boolean hasOriginCard;

    @SerializedName("no_crop_images_card")
    public boolean noCropImage;

    @SerializedName("result_bg_color")
    public String resultBgColor;
    public int resultPanelFadeAnim;

    @SerializedName("result_panel_anim")
    public boolean resultPanelRightAnim;

    @SerializedName("has_search_button")
    public boolean showSearchButton;

    @SerializedName("can_drag_panel")
    public boolean canDragResultPanel = true;

    @SerializedName("has_recognition_anim")
    public boolean hasRecognitionAnim = true;

    @SerializedName("title_name")
    public String titleName = "";

    @SerializedName("float_screen")
    public float floatScreen = 0.73f;

    @SerializedName("ue_can_swipe_up")
    public boolean enablePullUpExpand = true;
    public boolean hasCropAreaFs = true;
    public boolean canDragPanelFs = true;
    public ToolBarStyle toolBarStyle = ToolBarStyle.TRANSPARENT;
    public ResultPanelStatus resultPanelPattern = ResultPanelStatus.FULLSCREEN;
    public BackIconStyle backIconStyle = BackIconStyle.CLOSE;

    public final BackIconStyle getBackIconStyle() {
        return this.backIconStyle;
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final boolean getCanDragPanelFs() {
        return this.canDragPanelFs;
    }

    public final boolean getCanDragResultPanel() {
        return this.canDragResultPanel;
    }

    public final boolean getEnablePullDownClose() {
        return this.enablePullDownClose;
    }

    public final boolean getEnablePullUpExpand() {
        return this.enablePullUpExpand;
    }

    public final boolean getEnableSkipCollapsed() {
        return this.enableSkipCollapsed;
    }

    public final float getFloatScreen() {
        return this.floatScreen;
    }

    public final boolean getHasCropAreaFs() {
        return this.hasCropAreaFs;
    }

    public final boolean getHasOriginCard() {
        return this.hasOriginCard;
    }

    public final boolean getHasRecognitionAnim() {
        return this.hasRecognitionAnim;
    }

    public final boolean getNoCropImage() {
        return this.noCropImage;
    }

    public final String getResultBgColor() {
        return this.resultBgColor;
    }

    public final int getResultPanelFadeAnim() {
        return this.resultPanelFadeAnim;
    }

    public final ResultPanelStatus getResultPanelPattern() {
        return this.resultPanelPattern;
    }

    public final boolean getResultPanelRightAnim() {
        return this.resultPanelRightAnim;
    }

    public final boolean getShowSearchButton() {
        return this.showSearchButton;
    }

    public final String getTitleName() {
        return this.titleName;
    }

    public final ToolBarStyle getToolBarStyle() {
        return this.toolBarStyle;
    }

    public final void setBgColor(String str) {
        this.bgColor = str;
    }

    public final void setCanDragPanelFs(boolean z) {
        this.canDragPanelFs = z;
    }

    public final void setCanDragResultPanel(boolean z) {
        this.canDragResultPanel = z;
    }

    public final void setEnablePullDownClose(boolean z) {
        this.enablePullDownClose = z;
    }

    public final void setEnablePullUpExpand(boolean z) {
        this.enablePullUpExpand = z;
    }

    public final void setEnableSkipCollapsed(boolean z) {
        this.enableSkipCollapsed = z;
    }

    public final void setFloatScreen(float f) {
        this.floatScreen = f;
    }

    public final void setHasCropAreaFs(boolean z) {
        this.hasCropAreaFs = z;
    }

    public final void setHasOriginCard(boolean z) {
        this.hasOriginCard = z;
    }

    public final void setHasRecognitionAnim(boolean z) {
        this.hasRecognitionAnim = z;
    }

    public final void setNoCropImage(boolean z) {
        this.noCropImage = z;
    }

    public final void setResultBgColor(String str) {
        this.resultBgColor = str;
    }

    public final void setResultPanelFadeAnim(int i) {
        this.resultPanelFadeAnim = i;
    }

    public final void setResultPanelRightAnim(boolean z) {
        this.resultPanelRightAnim = z;
    }

    public final void setShowSearchButton(boolean z) {
        this.showSearchButton = z;
    }

    public final void setTitleName(String str) {
        this.titleName = str;
    }

    public final void setBackIconStyle(BackIconStyle backIconStyle) {
        Intrinsics.checkNotNullParameter(backIconStyle, "<set-?>");
        this.backIconStyle = backIconStyle;
    }

    public final void setResultPanelPattern(ResultPanelStatus resultPanelStatus) {
        Intrinsics.checkNotNullParameter(resultPanelStatus, "<set-?>");
        this.resultPanelPattern = resultPanelStatus;
    }

    public final void setToolBarStyle(ToolBarStyle toolBarStyle) {
        Intrinsics.checkNotNullParameter(toolBarStyle, "<set-?>");
        this.toolBarStyle = toolBarStyle;
    }
}
