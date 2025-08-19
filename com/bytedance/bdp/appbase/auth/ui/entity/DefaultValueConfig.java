package com.bytedance.bdp.appbase.auth.ui.entity;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class DefaultValueConfig {
    public final String allowText;
    public final String authSubTitleText;
    public final String cancelText;
    public final Rect contentPadding;
    public final int negativeBackgroundColor;
    public final int negativeCheckBoxColor;
    public final int negativeTextColor;
    public final int positiveBackgroundColor;
    public final int positiveColor;
    public final int positiveTextColor;
    public final String rememberChoiceText;
    public final int requiredCheckBoxColor;
    public final int transparentColor;

    public DefaultValueConfig(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Rect contentPadding, String authSubTitleText, String allowText, String cancelText, String rememberChoiceText) {
        Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
        Intrinsics.checkNotNullParameter(authSubTitleText, "authSubTitleText");
        Intrinsics.checkNotNullParameter(allowText, "allowText");
        Intrinsics.checkNotNullParameter(cancelText, "cancelText");
        Intrinsics.checkNotNullParameter(rememberChoiceText, "rememberChoiceText");
        this.positiveTextColor = i;
        this.positiveBackgroundColor = i2;
        this.negativeTextColor = i3;
        this.negativeBackgroundColor = i4;
        this.positiveColor = i5;
        this.requiredCheckBoxColor = i6;
        this.negativeCheckBoxColor = i7;
        this.transparentColor = i8;
        this.contentPadding = contentPadding;
        this.authSubTitleText = authSubTitleText;
        this.allowText = allowText;
        this.cancelText = cancelText;
        this.rememberChoiceText = rememberChoiceText;
    }
}
