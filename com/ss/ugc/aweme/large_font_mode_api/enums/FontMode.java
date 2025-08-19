package com.ss.ugc.aweme.large_font_mode_api.enums;

import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class FontMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FontMode[] $VALUES;
    public static final FontMode FollowSystem;
    public static final FontMode LargeFont115;

    @Deprecated(message = "V2 已废弃，目前仅有FollowSystem、StandardFont100、LargeFont115、LargeFont130四种")
    public static final FontMode LargeFont115V2;

    @Deprecated(message = "已废弃，目前仅有FollowSystem、StandardFont100、LargeFont115、LargeFont130四种")
    public static final FontMode LargeFont125;
    public static final FontMode LargeFont130;

    @Deprecated(message = "V2 已废弃，目前仅有FollowSystem、StandardFont100、LargeFont115、LargeFont130四种")
    public static final FontMode LargeFont130V2;

    @Deprecated(message = "已废弃，目前仅有FollowSystem、StandardFont100、LargeFont115、LargeFont130四种")
    public static final FontMode LargeFont160;
    public static final FontMode StandardFont100;
    public static final FontMode Uninitialized;
    public float fontScale;
    public final String modeId;
    public final int modeLevel;
    public float specialScale;
    public final float viewZoom;

    public static EnumEntries<FontMode> getEntries() {
        return $ENTRIES;
    }

    @Deprecated(message = "未使用")
    public static /* synthetic */ void getSpecialScale$annotations() {
    }

    public final float getFontScale() {
        return this.fontScale;
    }

    public final String getModeId() {
        return this.modeId;
    }

    public final int getModeLevel() {
        return this.modeLevel;
    }

    public final float getSpecialScale() {
        return this.specialScale;
    }

    public final float getViewZoom() {
        return this.viewZoom;
    }

    public static FontMode[] values() {
        return (FontMode[]) $VALUES.clone();
    }

    static {
        FontMode fontMode = new FontMode("Uninitialized", 0, "Uninitialized", 0, 0.0f, 0.0f, 1.0f);
        Uninitialized = fontMode;
        Lazy lazy = FontModeKt.LIZ;
        FontMode fontMode2 = new FontMode("FollowSystem", 1, "0", 0, ((ILargeFontModeService) lazy.getValue()).getSystemFontScaleLimited(), ((ILargeFontModeService) lazy.getValue()).getSystemFontScale(), 1.0f);
        FollowSystem = fontMode2;
        FontMode fontMode3 = new FontMode("StandardFont100", 2, "100", 100, 1.0f, 1.0f, 1.0f);
        StandardFont100 = fontMode3;
        FontMode fontMode4 = new FontMode("LargeFont115", 3, "115", 115, 1.15f, 1.15f, 1.0f);
        LargeFont115 = fontMode4;
        FontMode fontMode5 = new FontMode("LargeFont130", 4, "130", 130, 1.3f, 1.3f, 1.0f);
        LargeFont130 = fontMode5;
        FontMode fontMode6 = new FontMode("LargeFont125", 5, "125", 125, 1.25f, 1.25f, 1.0f);
        LargeFont125 = fontMode6;
        FontMode fontMode7 = new FontMode("LargeFont160", 6, "160", BalanceExecutionNormalLow.ID, 1.3f, 1.6f, 1.0f);
        LargeFont160 = fontMode7;
        FontMode fontMode8 = new FontMode("LargeFont115V2", 7, "115_v2", 115, 1.0f, 1.0f, ((ILargeFontModeService) lazy.getValue()).getViewZoomForFontMode());
        LargeFont115V2 = fontMode8;
        FontMode fontMode9 = new FontMode("LargeFont130V2", 8, "130_v2", 130, 1.13f, 1.13f, ((ILargeFontModeService) lazy.getValue()).getViewZoomForFontMode());
        LargeFont130V2 = fontMode9;
        FontMode[] fontModeArr = {fontMode, fontMode2, fontMode3, fontMode4, fontMode5, fontMode6, fontMode7, fontMode8, fontMode9};
        $VALUES = fontModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fontModeArr);
    }

    public final void setFontScale(float f) {
        this.fontScale = f;
    }

    public final void setSpecialScale(float f) {
        this.specialScale = f;
    }

    public static FontMode valueOf(String str) {
        return (FontMode) Enum.valueOf(FontMode.class, str);
    }

    public FontMode(String str, int i, String str2, int i2, float f, float f2, float f3) {
        this.modeId = str2;
        this.modeLevel = i2;
        this.fontScale = f;
        this.specialScale = f2;
        this.viewZoom = f3;
    }
}
