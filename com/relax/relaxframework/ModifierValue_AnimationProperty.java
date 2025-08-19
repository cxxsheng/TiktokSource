package com.relax.relaxframework;

import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;

/* loaded from: classes16.dex */
public enum ModifierValue_AnimationProperty {
    None(0),
    Opacity(1),
    ScaleX(2),
    ScaleY(4),
    ScaleXY(8),
    Width(16),
    Height(32),
    BackgroundColor(64),
    Visibility(128),
    Left(256),
    Top(512),
    Right(1024),
    Bottom(2048),
    Transform(4096),
    Color(8192),
    MaxWidth(16384),
    MinWidth(32768),
    MaxHeight(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP),
    MinHeight(131072),
    Filter(262144),
    PaddingLeft(262145),
    PaddingRight(262146),
    PaddingTop(262147),
    PaddingBottom(262148),
    MarginLeft(262149),
    MarginRight(262150),
    MarginTop(262151),
    MarginBottom(262152),
    BorderLeftWidth(262153),
    BorderRightWidth(262154),
    BorderTopWidth(262155),
    BorderBottomWidth(262156),
    BorderTopColor(262157),
    BorderLeftColor(262158),
    BorderRightColor(262159),
    BorderBottomColor(262160),
    FlexBasis(262161),
    FlexGrow(262162),
    All(524288);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    ModifierValue_AnimationProperty(int i) {
        this.value = i;
    }
}
