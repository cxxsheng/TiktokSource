package com.ss.android.ugc.aweme.goldbooster_api.popup;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes19.dex */
public final class PopupUIStruct {

    @SerializedName("close_button")
    public final PopupCloseButton closeButton;

    @SerializedName("container")
    public final PopupContainer container;

    @SerializedName("head_image")
    public final PopupHeadImage headImage;

    @SerializedName("widgets")
    public final List<WidgetWrapper> widgets;

    public final PopupCloseButton getCloseButton() {
        return this.closeButton;
    }

    public final PopupContainer getContainer() {
        return this.container;
    }

    public final PopupHeadImage getHeadImage() {
        return this.headImage;
    }

    public final List<WidgetWrapper> getWidgets() {
        return this.widgets;
    }

    public PopupUIStruct() {
        this(null, null, null, null);
    }

    public PopupUIStruct(PopupContainer popupContainer, PopupHeadImage popupHeadImage, PopupCloseButton popupCloseButton, List<WidgetWrapper> list) {
        this.container = popupContainer;
        this.headImage = popupHeadImage;
        this.closeButton = popupCloseButton;
        this.widgets = list;
    }
}
