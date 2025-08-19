package com.ss.android.ugc.aweme.discover.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("search_poi_append_client_server_extra")
/* loaded from: classes.dex */
public final class SearchPoiAppendClientServerExtraSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchPoiAppendClientServerExtraSettings$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.discover.settings.SearchPoiAppendClientServerExtraSettings$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("search_poi_append_client_server_extra", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.set1.SearchPoiAppendClientServerExtraSettings$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = SearchPoiAppendClientServerExtraSettings.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
