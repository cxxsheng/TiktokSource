package com.ss.android.ugc.aweme.flowfeed.vh.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@SettingsKey("search_video_card_observe_earphone_fix")
/* loaded from: classes15.dex */
public final class SearchVideoCardObserveEarPhoneFix {
    public static final SearchVideoCardObserveEarPhoneFix LIZ = new SearchVideoCardObserveEarPhoneFix();

    @Group(isDefault = true, value = "默认打开")
    public static final int LIZIZ = 1;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(369));

    public static final boolean getEnable() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }
}
