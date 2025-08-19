package com.ss.android.ugc.aweme.im.streak.model;

import X.C15NT;
import X.C1849310y7C;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;

/* loaded from: classes38.dex */
public final class StreakUIConfigParams implements Serializable {
    public static final C15NT Companion = new Object() { // from class: X.15NT
    };
    public static final StreakUIConfigParams DEFAULT_PARAMS = new C1849310y7C().LIZ;
    public int grayTextColor;
    public boolean isOnlyWhiteBg;
    public Float largeFontModeOpt;
    public int recoverTextColor;
    public int rootViewLeftMargin;
    public int rootViewRightMargin;
    public String styleSuffix;
    public int textSizeSp;
    public int iconWidth = 16;
    public int iconHeight = 20;
    public int icon2TextMargin = 2;
    public int textSizeDp = 12;
    public boolean adaptLargeFontMode = true;

    public final boolean getAdaptLargeFontMode() {
        return this.adaptLargeFontMode;
    }

    public final int getGrayTextColor() {
        return this.grayTextColor;
    }

    public final int getIcon2TextMargin() {
        return this.icon2TextMargin;
    }

    public final int getIconHeight() {
        return this.iconHeight;
    }

    public final int getIconWidth() {
        return this.iconWidth;
    }

    public final Float getLargeFontModeOpt() {
        return this.largeFontModeOpt;
    }

    public final int getRecoverTextColor() {
        return this.recoverTextColor;
    }

    public final int getRootViewLeftMargin() {
        return this.rootViewLeftMargin;
    }

    public final int getRootViewRightMargin() {
        return this.rootViewRightMargin;
    }

    public final String getStyleSuffix() {
        return this.styleSuffix;
    }

    public final int getTextSizeDp() {
        return this.textSizeDp;
    }

    public final int getTextSizeSp() {
        return this.textSizeSp;
    }

    public final boolean isOnlyWhiteBg() {
        return this.isOnlyWhiteBg;
    }

    @JvmStatic
    public static final C1849310y7C newBuilder() {
        Companion.getClass();
        return new C1849310y7C();
    }

    public final void setAdaptLargeFontMode(boolean z) {
        this.adaptLargeFontMode = z;
    }

    public final void setGrayTextColor(int i) {
        this.grayTextColor = i;
    }

    public final void setIcon2TextMargin(int i) {
        this.icon2TextMargin = i;
    }

    public final void setIconHeight(int i) {
        this.iconHeight = i;
    }

    public final void setIconWidth(int i) {
        this.iconWidth = i;
    }

    public final void setLargeFontModeOpt(Float f) {
        this.largeFontModeOpt = f;
    }

    public final void setOnlyWhiteBg(boolean z) {
        this.isOnlyWhiteBg = z;
    }

    public final void setRecoverTextColor(int i) {
        this.recoverTextColor = i;
    }

    public final void setRootViewLeftMargin(int i) {
        this.rootViewLeftMargin = i;
    }

    public final void setRootViewRightMargin(int i) {
        this.rootViewRightMargin = i;
    }

    public final void setStyleSuffix(String str) {
        this.styleSuffix = str;
    }

    public final void setTextSizeDp(int i) {
        this.textSizeDp = i;
    }

    public final void setTextSizeSp(int i) {
        this.textSizeSp = i;
    }
}
