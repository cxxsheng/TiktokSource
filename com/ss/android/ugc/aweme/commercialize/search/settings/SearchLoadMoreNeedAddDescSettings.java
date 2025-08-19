package com.ss.android.ugc.aweme.commercialize.search.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("search_load_more_need_add_desc")
/* loaded from: classes.dex */
public final class SearchLoadMoreNeedAddDescSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchLoadMoreNeedAddDescSettings$value_$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.search.settings.SearchLoadMoreNeedAddDescSettings$value_$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("search_load_more_need_add_desc", false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.sea.set1.SearchLoadMoreNeedAddDescSettings$value_$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
