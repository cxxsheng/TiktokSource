package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("search_ad_params_switch")
/* loaded from: classes20.dex */
public final class SearchAdParamsSettings {
    public static final SearchAdParamsSettings INSTANCE = new SearchAdParamsSettings();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(983));

    public final boolean isChunkBugFixSwitch() {
        Boolean boolIsChunkBugFixSwitch;
        SearchAdParamsSwitch searchAdParamsSwitch = (SearchAdParamsSwitch) LIZ.getValue();
        if (searchAdParamsSwitch != null && (boolIsChunkBugFixSwitch = searchAdParamsSwitch.isChunkBugFixSwitch()) != null) {
            return boolIsChunkBugFixSwitch.booleanValue();
        }
        return false;
    }

    public final boolean isSwitch() {
        Boolean boolIsSwitch;
        SearchAdParamsSwitch searchAdParamsSwitch = (SearchAdParamsSwitch) LIZ.getValue();
        if (searchAdParamsSwitch != null && (boolIsSwitch = searchAdParamsSwitch.isSwitch()) != null) {
            return boolIsSwitch.booleanValue();
        }
        return false;
    }
}
