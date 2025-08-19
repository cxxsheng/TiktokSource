package com.ss.android.ugc.aweme.feed.detail_page_panel.config;

import X.C098S;
import X.C1693080u3D;
import X.C21629519e6;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

@ABKey("dpp_ai_tabs_config")
/* loaded from: classes20.dex */
public final class DppAIPanelExp {

    @Group(isDefault = true, value = "线上")
    public static final Config LIZ = new Config(null, null, null, null, null, null, null, null, null, null, 0, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(302));
    public static final boolean LIZJ;
    public static final String LIZLLL;
    public static final Integer LJ;
    public static final String LJFF;
    public static final String LJI;
    public static final String LJII;
    public static final int LJIIIIZZ;

    public static final class Config {

        @SerializedName("ai_parse_expand_type")
        public final int aiParseExpandType;

        @SerializedName("allow_scene")
        public final List<String> allowScene;

        @SerializedName("desc_icon_type")
        public final Integer descIconType;

        @SerializedName("desc_text")
        public final String descText;

        @SerializedName("enable")
        public final Integer enable;

        @SerializedName("enable_ai_element")
        public final Integer enableAiElement;

        @SerializedName("enable_auto_expand")
        public final Integer enableAutoExpand;

        @SerializedName("enable_key_word")
        public final Integer enableKeyWord;

        @SerializedName("enable_sticky_bar")
        public final Integer enableStickyBar;

        @SerializedName("panel_text")
        public final String panelText;

        @SerializedName("panel_url")
        public final String panelUrl;

        @SerializedName("panel_url_dark")
        public final String panelUrlDark;

        public final Config copy(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str, Integer num6, String str2, String str3, String str4, int i, List<String> list) {
            return new Config(num, num2, num3, num4, num5, str, num6, str2, str3, str4, i, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return Intrinsics.areEqual(this.enable, config.enable) && Intrinsics.areEqual(this.enableStickyBar, config.enableStickyBar) && Intrinsics.areEqual(this.enableAutoExpand, config.enableAutoExpand) && Intrinsics.areEqual(this.enableKeyWord, config.enableKeyWord) && Intrinsics.areEqual(this.enableAiElement, config.enableAiElement) && Intrinsics.areEqual(this.descText, config.descText) && Intrinsics.areEqual(this.descIconType, config.descIconType) && Intrinsics.areEqual(this.panelText, config.panelText) && Intrinsics.areEqual(this.panelUrl, config.panelUrl) && Intrinsics.areEqual(this.panelUrlDark, config.panelUrlDark) && this.aiParseExpandType == config.aiParseExpandType && Intrinsics.areEqual(this.allowScene, config.allowScene);
        }

        public int hashCode() {
            Integer num = this.enable;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.enableStickyBar;
            int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.enableAutoExpand;
            int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
            Integer num4 = this.enableKeyWord;
            int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
            Integer num5 = this.enableAiElement;
            int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
            String str = this.descText;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            Integer num6 = this.descIconType;
            int iHashCode7 = (iHashCode6 + (num6 == null ? 0 : num6.hashCode())) * 31;
            String str2 = this.panelText;
            int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.panelUrl;
            int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.panelUrlDark;
            int iHashCode10 = (((iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.aiParseExpandType) * 31;
            List<String> list = this.allowScene;
            return iHashCode10 + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return "Config(enable=" + this.enable + ", enableStickyBar=" + this.enableStickyBar + ", enableAutoExpand=" + this.enableAutoExpand + ", enableKeyWord=" + this.enableKeyWord + ", enableAiElement=" + this.enableAiElement + ", descText=" + this.descText + ", descIconType=" + this.descIconType + ", panelText=" + this.panelText + ", panelUrl=" + this.panelUrl + ", panelUrlDark=" + this.panelUrlDark + ", aiParseExpandType=" + this.aiParseExpandType + ", allowScene=" + this.allowScene + ')';
        }

        public final int getAiParseExpandType() {
            return this.aiParseExpandType;
        }

        public final List<String> getAllowScene() {
            return this.allowScene;
        }

        public final Integer getDescIconType() {
            return this.descIconType;
        }

        public final String getDescText() {
            return this.descText;
        }

        public final Integer getEnable() {
            return this.enable;
        }

        public final Integer getEnableAiElement() {
            return this.enableAiElement;
        }

        public final Integer getEnableAutoExpand() {
            return this.enableAutoExpand;
        }

        public final Integer getEnableKeyWord() {
            return this.enableKeyWord;
        }

        public final Integer getEnableStickyBar() {
            return this.enableStickyBar;
        }

        public final String getPanelText() {
            return this.panelText;
        }

        public final String getPanelUrl() {
            return this.panelUrl;
        }

        public final String getPanelUrlDark() {
            return this.panelUrlDark;
        }

        public Config() {
            this(null, null, null, null, null, null, null, null, null, null, 0, null);
        }

        public Config(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str, Integer num6, String str2, String str3, String str4, int i, List<String> list) {
            this.enable = num;
            this.enableStickyBar = num2;
            this.enableAutoExpand = num3;
            this.enableKeyWord = num4;
            this.enableAiElement = num5;
            this.descText = str;
            this.descIconType = num6;
            this.panelText = str2;
            this.panelUrl = str3;
            this.panelUrlDark = str4;
            this.aiParseExpandType = i;
            this.allowScene = list;
        }
    }

    public static Config LJ() {
        return (Config) LIZIZ.getValue();
    }

    public static boolean LIZLLL() {
        Integer enable = LJ().getEnable();
        if (enable != null && enable.intValue() == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0073  */
    static {
        /*
            com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp r0 = new com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp
            com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp$Config r0 = new com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp$Config
            r1 = 0
            r11 = 0
            r2 = r1
            r3 = r1
            r4 = r1
            r5 = r1
            r6 = r1
            r7 = r1
            r8 = r1
            r9 = r1
            r10 = r1
            r12 = r1
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp.LIZ = r0
            r0 = 302(0x12e, float:4.23E-43)
            kotlin.jvm.internal.AFLambdaS324S0000000_26 r0 = kotlin.jvm.internal.AFLambdaS324S0000000_26.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS324S0000000_26 r0 = (kotlin.jvm.internal.AFLambdaS324S0000000_26) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp.LIZIZ = r0
            com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp$Config r0 = LJ()
            java.lang.Integer r0 = r0.getEnableAiElement()
            if (r0 == 0) goto L73
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L73
        L34:
            com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp.LIZJ = r1
            com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp$Config r0 = LJ()
            java.lang.String r0 = r0.getDescText()
            com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp.LIZLLL = r0
            com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp$Config r0 = LJ()
            java.lang.Integer r0 = r0.getDescIconType()
            com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp.LJ = r0
            com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp$Config r0 = LJ()
            java.lang.String r0 = r0.getPanelText()
            com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp.LJFF = r0
            com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp$Config r0 = LJ()
            java.lang.String r0 = r0.getPanelUrl()
            com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp.LJI = r0
            com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp$Config r0 = LJ()
            java.lang.String r0 = r0.getPanelUrlDark()
            com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp.LJII = r0
            com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp$Config r0 = LJ()
            int r0 = r0.getAiParseExpandType()
            com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp.LJIIIIZZ = r0
            return
        L73:
            r1 = 0
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp.<clinit>():void");
    }

    public static boolean LIZIZ(String str) {
        Integer enableAiElement;
        if (LJFF(str) && (enableAiElement = LJ().getEnableAiElement()) != null && enableAiElement.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(String str) {
        Integer enableKeyWord;
        if (LJFF(str) && (enableKeyWord = LJ().getEnableKeyWord()) != null && enableKeyWord.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(String str) {
        Boolean boolValueOf;
        if (LIZLLL() && StringExtKt.isNotNullOrEmpty(str)) {
            List<String> allowScene = LJ().getAllowScene();
            if (allowScene != null) {
                boolValueOf = Boolean.valueOf(CollectionsKt___CollectionsKt.contains(allowScene, str));
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZIZ(boolValueOf)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZ(Aweme aweme, String str) {
        String str2;
        SearchExtraStruct searchExtraStruct;
        List<String> list;
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn() || ComplianceServiceProvider.businessService().isGuestMode() || !DetailPagePanelConfig.LIZIZ() || !LJFF(str) || (str2 = LIZLLL) == null || str2.length() == 0 || aweme == null || aweme.isAd() || aweme.isMusicVideo() || C21629519e6.LJJJZ(aweme) || C1693080u3D.LJIIZILJ(aweme) || C21629519e6.LJJJJJ(aweme) || !C21629519e6.LJJIIJZLJL(aweme)) {
            return false;
        }
        if (Intrinsics.areEqual(str, "homepage_hot") && (!LIZJ(str) || (list = aweme.relatedSuggestWord) == null || list.isEmpty())) {
            return false;
        }
        if (Intrinsics.areEqual(str, "general_search") && (!LIZIZ(str) || (searchExtraStruct = aweme.getSearchExtraStruct()) == null || searchExtraStruct.getGeneralAbstract() == null)) {
            return false;
        }
        return true;
    }
}
