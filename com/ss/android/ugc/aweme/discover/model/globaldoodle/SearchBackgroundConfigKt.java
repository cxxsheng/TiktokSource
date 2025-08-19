package com.ss.android.ugc.aweme.discover.model.globaldoodle;

import X.C085A;
import com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityGsExperiment;

/* loaded from: classes20.dex */
public final class SearchBackgroundConfigKt {
    public static final SearchBackgroundConfig COMMODITY_DEFAULT_CONFIG;
    public static final SearchBackgroundConfig DEFAULT_CONFIG;

    public static final SearchBackgroundConfig LIZ() {
        return COMMODITY_DEFAULT_CONFIG;
    }

    public static final SearchBackgroundConfig LIZIZ() {
        return DEFAULT_CONFIG;
    }

    static {
        String lightColorStart;
        String lightColorEnd;
        String darkColorStart;
        String darkColorEnd;
        String darkColorEnd2;
        String lightColorEnd2;
        SearchBackgroundConfig searchBackgroundConfig = new SearchBackgroundConfig();
        SearchHeaderBackgroundConfig searchHeaderBackgroundConfig = new SearchHeaderBackgroundConfig();
        SearchUiQualityGsExperiment searchUiQualityGsExperiment = SearchUiQualityGsExperiment.INSTANCE;
        SearchUiQualityGsExperiment.Config value = searchUiQualityGsExperiment.getValue();
        if (value == null || (lightColorStart = value.getLightColorStart()) == null) {
            lightColorStart = "#FFFFFFFF";
        }
        SearchUiQualityGsExperiment.Config value2 = searchUiQualityGsExperiment.getValue();
        String str = "#FFF8F8F8";
        if (value2 == null || (lightColorEnd = value2.getLightColorEnd()) == null) {
            lightColorEnd = "#FFF8F8F8";
        }
        BackgroundGradientConfig backgroundGradientConfig = new BackgroundGradientConfig();
        backgroundGradientConfig.setStartColor(lightColorStart);
        backgroundGradientConfig.setCenterColor(lightColorStart);
        backgroundGradientConfig.setEndColor(lightColorEnd);
        searchHeaderBackgroundConfig.setBackgroundGradientConfigLight(backgroundGradientConfig);
        SearchUiQualityGsExperiment.Config value3 = searchUiQualityGsExperiment.getValue();
        if (value3 == null || (darkColorStart = value3.getDarkColorStart()) == null) {
            darkColorStart = "#FF161823";
        }
        SearchUiQualityGsExperiment.Config value4 = searchUiQualityGsExperiment.getValue();
        String str2 = "#FF0E0F1A";
        if (value4 == null || (darkColorEnd = value4.getDarkColorEnd()) == null) {
            darkColorEnd = "#FF0E0F1A";
        }
        BackgroundGradientConfig backgroundGradientConfig2 = new BackgroundGradientConfig();
        backgroundGradientConfig2.setStartColor(darkColorStart);
        backgroundGradientConfig2.setCenterColor(darkColorStart);
        backgroundGradientConfig2.setEndColor(darkColorEnd);
        searchHeaderBackgroundConfig.setBackgroundGradientConfigDark(backgroundGradientConfig2);
        searchBackgroundConfig.setSearchHeaderBackgroundConfig(searchHeaderBackgroundConfig);
        SearchResultBackgroundConfig searchResultBackgroundConfig = new SearchResultBackgroundConfig();
        searchResultBackgroundConfig.setHideCorner(1);
        searchResultBackgroundConfig.setAmbientColorSwitchDistance(Integer.valueOf((int) C085A.LIZIZ(10)));
        searchResultBackgroundConfig.setResultBackgroundBlankOffset(12);
        searchBackgroundConfig.setSearchResultBackgroundConfig(searchResultBackgroundConfig);
        SearchResultHeaderBackgroundConfig searchResultHeaderBackgroundConfig = new SearchResultHeaderBackgroundConfig();
        BackgroundColorConfig backgroundColorConfig = new BackgroundColorConfig();
        SearchUiQualityGsExperiment.Config value5 = searchUiQualityGsExperiment.getValue();
        if (value5 != null && (lightColorEnd2 = value5.getLightColorEnd()) != null) {
            str = lightColorEnd2;
        }
        backgroundColorConfig.setColor(str);
        searchResultHeaderBackgroundConfig.setBackgroundColorConfigLight(backgroundColorConfig);
        BackgroundColorConfig backgroundColorConfig2 = new BackgroundColorConfig();
        SearchUiQualityGsExperiment.Config value6 = searchUiQualityGsExperiment.getValue();
        if (value6 != null && (darkColorEnd2 = value6.getDarkColorEnd()) != null) {
            str2 = darkColorEnd2;
        }
        backgroundColorConfig2.setColor(str2);
        searchResultHeaderBackgroundConfig.setBackgroundColorConfigDark(backgroundColorConfig2);
        searchBackgroundConfig.setSearchResultHeaderBackgroundConfig(searchResultHeaderBackgroundConfig);
        DEFAULT_CONFIG = searchBackgroundConfig;
        SearchBackgroundConfig searchBackgroundConfig2 = new SearchBackgroundConfig();
        SearchHeaderBackgroundConfig searchHeaderBackgroundConfig2 = new SearchHeaderBackgroundConfig();
        BackgroundColorConfig backgroundColorConfig3 = new BackgroundColorConfig();
        backgroundColorConfig3.setColor("#F3F4F4");
        searchHeaderBackgroundConfig2.setBackgroundColorConfigLight(backgroundColorConfig3);
        BackgroundColorConfig backgroundColorConfig4 = new BackgroundColorConfig();
        backgroundColorConfig4.setColor("#F3F4F4");
        searchHeaderBackgroundConfig2.setBackgroundColorConfigDark(backgroundColorConfig4);
        searchBackgroundConfig2.setSearchHeaderBackgroundConfig(searchHeaderBackgroundConfig2);
        SearchResultHeaderBackgroundConfig searchResultHeaderBackgroundConfig2 = new SearchResultHeaderBackgroundConfig();
        BackgroundColorConfig backgroundColorConfig5 = new BackgroundColorConfig();
        backgroundColorConfig5.setColor("#F3F4F4");
        searchResultHeaderBackgroundConfig2.setBackgroundColorConfigLight(backgroundColorConfig5);
        BackgroundColorConfig backgroundColorConfig6 = new BackgroundColorConfig();
        backgroundColorConfig6.setColor("#F3F4F4");
        searchResultHeaderBackgroundConfig2.setBackgroundColorConfigDark(backgroundColorConfig6);
        searchBackgroundConfig2.setSearchResultHeaderBackgroundConfig(searchResultHeaderBackgroundConfig2);
        SearchResultBackgroundConfig searchResultBackgroundConfig2 = new SearchResultBackgroundConfig();
        BackgroundColorConfig backgroundColorConfig7 = new BackgroundColorConfig();
        backgroundColorConfig7.setColor("#F3F4F4");
        searchResultBackgroundConfig2.setBackgroundColorConfigLight(backgroundColorConfig7);
        BackgroundColorConfig backgroundColorConfig8 = new BackgroundColorConfig();
        backgroundColorConfig8.setColor("#F3F4F4");
        searchResultBackgroundConfig2.setBackgroundColorConfigDark(backgroundColorConfig8);
        searchResultBackgroundConfig2.setDisplayHeight(24);
        searchResultBackgroundConfig2.setHideCorner(1);
        searchResultBackgroundConfig2.setAmbientColorSwitchDistance(Integer.valueOf((int) C085A.LIZIZ(24)));
        searchBackgroundConfig2.setSearchResultBackgroundConfig(searchResultBackgroundConfig2);
        searchBackgroundConfig2.setECSearch(true);
        COMMODITY_DEFAULT_CONFIG = searchBackgroundConfig2;
    }
}
