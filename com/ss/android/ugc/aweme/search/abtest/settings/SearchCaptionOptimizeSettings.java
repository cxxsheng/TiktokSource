package com.ss.android.ugc.aweme.search.abtest.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("search_caption_optimize_enable")
/* loaded from: classes.dex */
public final class SearchCaptionOptimizeSettings {
    public static final SearchCaptionOptimizeSettings INSTANCE = new SearchCaptionOptimizeSettings();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchCaptionOptimizeSettings$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.search.abtest.settings.SearchCaptionOptimizeSettings$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_caption_optimize_enable", true));
        }
    });

    public final boolean getEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
