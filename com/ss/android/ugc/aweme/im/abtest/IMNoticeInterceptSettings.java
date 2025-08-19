package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_notice_disable_show_settings")
/* loaded from: classes.dex */
public final class IMNoticeInterceptSettings {

    @Group(isDefault = true)
    public static final Map<String, List<String>> LIZ = MapsKt__MapsKt.emptyMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((IMNoticeInterceptSettings$value$2) new Function0<Map<String, ? extends List<? extends String>>>() { // from class: com.ss.android.ugc.aweme.im.abtest.IMNoticeInterceptSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends List<? extends String>> invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = (Map) SettingsManager.getInstance().getValueSafely("im_notice_disable_show_settings", Map.class, IMNoticeInterceptSettings.LIZ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.IMNoticeInterceptSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Map<String, ? extends List<? extends String>> map = (Map) objCreateFailure;
            if (map == null) {
                return IMNoticeInterceptSettings.LIZ;
            }
            return map;
        }
    });
}
