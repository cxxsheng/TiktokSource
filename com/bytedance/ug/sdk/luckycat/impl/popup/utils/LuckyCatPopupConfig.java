package com.bytedance.ug.sdk.luckycat.impl.popup.utils;

import X.C1156710g66;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;

/* loaded from: classes19.dex */
public final class LuckyCatPopupConfig implements Serializable {
    public static final C1156710g66 Companion = new C1156710g66();
    public static final long serialVersionUID = 1;
    public double aspectRatio;
    public boolean closeByMask;
    public int height;
    public int heightPercent;
    public boolean isBlockBackPress;
    public boolean isPreload;
    public boolean isUseDialogFullScreenStyle;
    public String originContainerId;
    public int radius;
    public int width;
    public int widthPercent;
    public String maskColor = "";
    public String popupEnterType = "";
    public String popupExitType = "";

    @JvmStatic
    public static final LuckyCatPopupConfig convert(String str) {
        Companion.getClass();
        return C1156710g66.LIZ(str);
    }

    public final double getAspectRatio() {
        return this.aspectRatio;
    }

    public final boolean getCloseByMask() {
        return this.closeByMask;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getHeightPercent() {
        return this.heightPercent;
    }

    public final String getMaskColor() {
        return this.maskColor;
    }

    public final String getOriginContainerId() {
        return this.originContainerId;
    }

    public final String getPopupEnterType() {
        return this.popupEnterType;
    }

    public final String getPopupExitType() {
        return this.popupExitType;
    }

    public final int getRadius() {
        return this.radius;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getWidthPercent() {
        return this.widthPercent;
    }

    public final boolean isBlockBackPress() {
        return this.isBlockBackPress;
    }

    public final boolean isPreload() {
        return this.isPreload;
    }

    public final boolean isUseDialogFullScreenStyle() {
        return this.isUseDialogFullScreenStyle;
    }

    public final void setAspectRatio(double d) {
        this.aspectRatio = d;
    }

    public final void setBlockBackPress(boolean z) {
        this.isBlockBackPress = z;
    }

    public final void setCloseByMask(boolean z) {
        this.closeByMask = z;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setHeightPercent(int i) {
        this.heightPercent = i;
    }

    public final void setMaskColor(String str) {
        this.maskColor = str;
    }

    public final void setOriginContainerId(String str) {
        this.originContainerId = str;
    }

    public final void setPopupEnterType(String str) {
        this.popupEnterType = str;
    }

    public final void setPopupExitType(String str) {
        this.popupExitType = str;
    }

    public final void setPreload(boolean z) {
        this.isPreload = z;
    }

    public final void setRadius(int i) {
        this.radius = i;
    }

    public final void setUseDialogFullScreenStyle(boolean z) {
        this.isUseDialogFullScreenStyle = z;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setWidthPercent(int i) {
        this.widthPercent = i;
    }
}
