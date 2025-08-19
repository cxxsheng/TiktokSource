package com.ss.android.ugc.aweme.discover.absettings;

import X.C1177900geH;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_ui_quality_upgrade_gs")
/* loaded from: classes20.dex */
public final class SearchUiQualityGsExperiment {
    public static final SearchUiQualityGsExperiment INSTANCE = new SearchUiQualityGsExperiment();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(123));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(124));

    public static final class Config implements Serializable {
        public static final C1177900geH Companion = new Object() { // from class: X.0geH
        };

        @SerializedName("item_global_style")
        public int itemGlobalStyle;

        @SerializedName("item_scrolled_style")
        public int itemScrolledStyle;

        @SerializedName("light_color_start")
        public String lightColorStart = "#FFFFFFFF";

        @SerializedName("light_color_end")
        public String lightColorEnd = "#FFF8F8F8";

        @SerializedName("dark_color_start")
        public String darkColorStart = "#FF161823";

        @SerializedName("dark_color_end")
        public String darkColorEnd = "#FF0E0F1A";

        public final String getDarkColorEnd() {
            return this.darkColorEnd;
        }

        public final String getDarkColorStart() {
            return this.darkColorStart;
        }

        public final int getItemGlobalStyle() {
            return this.itemGlobalStyle;
        }

        public final int getItemScrolledStyle() {
            return this.itemScrolledStyle;
        }

        public final String getLightColorEnd() {
            return this.lightColorEnd;
        }

        public final String getLightColorStart() {
            return this.lightColorStart;
        }

        public final void setDarkColorEnd(String str) {
            this.darkColorEnd = str;
        }

        public final void setDarkColorStart(String str) {
            this.darkColorStart = str;
        }

        public final void setItemGlobalStyle(int i) {
            this.itemGlobalStyle = i;
        }

        public final void setItemScrolledStyle(int i) {
            this.itemScrolledStyle = i;
        }

        public final void setLightColorEnd(String str) {
            this.lightColorEnd = str;
        }

        public final void setLightColorStart(String str) {
            this.lightColorStart = str;
        }
    }

    public final boolean getEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public final Config getValue() {
        return (Config) LIZIZ.getValue();
    }
}
