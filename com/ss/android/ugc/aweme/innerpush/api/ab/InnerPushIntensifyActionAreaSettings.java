package com.ss.android.ugc.aweme.innerpush.api.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@SettingsKey("inner_push_emphasized_button_config")
/* loaded from: classes44.dex */
public final class InnerPushIntensifyActionAreaSettings {
    public static final InnerPushIntensifyActionAreaSettings INSTANCE = new InnerPushIntensifyActionAreaSettings();

    @Group(isDefault = true, value = "默认配置")
    public static final Config[] DEFAULT = {new Config(Float.valueOf(36.0f), Float.valueOf(18.0f), Float.valueOf(8.0f), "#FE2C55", Float.valueOf(0.08f), "#FE2C55", Float.valueOf(1.0f))};
    public static final Lazy configs$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(354));

    public static final class Config {

        @SerializedName("button_alpha")
        public final Float buttonBgAlpha;

        @SerializedName("button_color")
        public final String buttonBgColor;

        @SerializedName("button_corner_radius")
        public final Float buttonCornerRadius;

        @SerializedName("button_height")
        public final Float buttonHeight;

        @SerializedName("button_inner_padding")
        public final Float buttonInnerPadding;

        @SerializedName("text_alpha")
        public final Float textAlpha;

        @SerializedName("text_color")
        public final String textColor;

        public final Float getButtonBgAlpha() {
            return this.buttonBgAlpha;
        }

        public final String getButtonBgColor() {
            return this.buttonBgColor;
        }

        public final Float getButtonCornerRadius() {
            return this.buttonCornerRadius;
        }

        public final Float getButtonHeight() {
            return this.buttonHeight;
        }

        public final Float getButtonInnerPadding() {
            return this.buttonInnerPadding;
        }

        public final Float getTextAlpha() {
            return this.textAlpha;
        }

        public final String getTextColor() {
            return this.textColor;
        }

        public Config() {
            this(null, null, null, null, null, null, null);
        }

        public Config(Float f, Float f2, Float f3, String str, Float f4, String str2, Float f5) {
            this.buttonHeight = f;
            this.buttonInnerPadding = f2;
            this.buttonCornerRadius = f3;
            this.buttonBgColor = str;
            this.buttonBgAlpha = f4;
            this.textColor = str2;
            this.textAlpha = f5;
        }
    }

    public final Config[] getDEFAULT() {
        return DEFAULT;
    }

    private final Config[] getConfigs() {
        return (Config[]) configs$delegate.getValue();
    }

    @JvmStatic
    public static final Config pushTailStyle() {
        InnerPushIntensifyActionAreaSettings innerPushIntensifyActionAreaSettings = INSTANCE;
        if (innerPushIntensifyActionAreaSettings.getConfigs().length == 0) {
            return DEFAULT[0];
        }
        return innerPushIntensifyActionAreaSettings.getConfigs()[0];
    }
}
