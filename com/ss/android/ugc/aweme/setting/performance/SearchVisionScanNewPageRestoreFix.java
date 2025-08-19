package com.ss.android.ugc.aweme.setting.performance;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@SettingsKey("search_vision_scan_new_page_restore_fix_trigger")
/* loaded from: classes40.dex */
public final class SearchVisionScanNewPageRestoreFix {
    public static final SearchVisionScanNewPageRestoreFix INSTANCE = new SearchVisionScanNewPageRestoreFix();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(876));

    public final boolean getEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
