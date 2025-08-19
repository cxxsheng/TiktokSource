package com.ss.android.ugc.aweme.feed.detail_page_panel.config;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("works_detail_business_ab_test_keys_list")
/* loaded from: classes.dex */
public final class DetailPageABTestKeysList {

    @Group(isDefault = true)
    public static final HashMap<String, String> LIZ = new HashMap<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((DetailPageABTestKeysList$ABList$2) new Function0<Map<String, ? extends String>>() { // from class: com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPageABTestKeysList$ABList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
            Object objCreateFailure;
            HashMap<String, String> map = DetailPageABTestKeysList.LIZ;
            try {
                objCreateFailure = (Map) SettingsManager.getInstance().getValueSafely("works_detail_business_ab_test_keys_list", HashMap.class, DetailPageABTestKeysList.LIZ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.det4.con1.DetailPageABTestKeysList$ABList$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            HashMap<String, String> map2 = DetailPageABTestKeysList.LIZ;
            HashMap<String, String> map3 = DetailPageABTestKeysList.LIZ;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = map3;
            }
            Map<String, ? extends String> map4 = (Map) objCreateFailure;
            if (map4 == null) {
                return new HashMap();
            }
            return map4;
        }
    });
}
