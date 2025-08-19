package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("search_bcm_enter_from_second")
/* loaded from: classes20.dex */
public final class SearchBcmEnterFromSecondSettings {
    public static final SearchBcmEnterFromSecondSettings LIZ = new SearchBcmEnterFromSecondSettings();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(986));

    @JvmStatic
    public static final List<String> getBlackEnterFromList() {
        LIZ.getClass();
        SearchBcmEnterFromSecondData searchBcmEnterFromSecondData = (SearchBcmEnterFromSecondData) LIZIZ.getValue();
        if (searchBcmEnterFromSecondData != null) {
            return searchBcmEnterFromSecondData.getBlackEnterFrom();
        }
        return null;
    }

    @JvmStatic
    public static final List<String> getBlackList() {
        LIZ.getClass();
        SearchBcmEnterFromSecondData searchBcmEnterFromSecondData = (SearchBcmEnterFromSecondData) LIZIZ.getValue();
        if (searchBcmEnterFromSecondData != null) {
            return searchBcmEnterFromSecondData.getBlackList();
        }
        return null;
    }

    @JvmStatic
    public static final List<String> getSecondFromPattern() {
        LIZ.getClass();
        SearchBcmEnterFromSecondData searchBcmEnterFromSecondData = (SearchBcmEnterFromSecondData) LIZIZ.getValue();
        if (searchBcmEnterFromSecondData != null) {
            return searchBcmEnterFromSecondData.getSecondFromPattern();
        }
        return null;
    }

    @JvmStatic
    public static final int getStepNum() {
        LIZ.getClass();
        SearchBcmEnterFromSecondData searchBcmEnterFromSecondData = (SearchBcmEnterFromSecondData) LIZIZ.getValue();
        if (searchBcmEnterFromSecondData != null) {
            return searchBcmEnterFromSecondData.getStepNum();
        }
        return 0;
    }

    @JvmStatic
    public static final List<SearchBcmEnterFromSecondConfig> getWhiteList() {
        LIZ.getClass();
        SearchBcmEnterFromSecondData searchBcmEnterFromSecondData = (SearchBcmEnterFromSecondData) LIZIZ.getValue();
        if (searchBcmEnterFromSecondData != null) {
            return searchBcmEnterFromSecondData.getWhiteList();
        }
        return null;
    }
}
