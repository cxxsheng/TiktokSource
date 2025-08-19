package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("manual_search_excitation")
/* loaded from: classes19.dex */
public final class SearchManualExcitation {
    public static final SearchManualExcitation INSTANCE = new SearchManualExcitation();

    @JvmStatic
    public static final boolean enable() {
        return true;
    }
}
