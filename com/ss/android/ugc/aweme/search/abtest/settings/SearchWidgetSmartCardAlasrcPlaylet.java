package com.ss.android.ugc.aweme.search.abtest.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("search_widget_smart_card_alasrc_playlet")
/* loaded from: classes.dex */
public final class SearchWidgetSmartCardAlasrcPlaylet {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchWidgetSmartCardAlasrcPlaylet$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.search.abtest.settings.SearchWidgetSmartCardAlasrcPlaylet$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = "douyin_microapp_playlet";
            try {
                stringValue = SettingsManager.getInstance().getStringValue("search_widget_smart_card_alasrc_playlet", "douyin_microapp_playlet");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ab.set1.SearchWidgetSmartCardAlasrcPlaylet$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            Intrinsics.checkNotNull(stringValue);
            return stringValue;
        }
    });
}
