package com.ss.android.ugc.aweme.applet.publish;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("xigua_cover_prefix_setting")
/* loaded from: classes.dex */
public final class XiguaCoverPrefixSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((XiguaCoverPrefixSetting$prefix$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.applet.publish.XiguaCoverPrefixSetting$prefix$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            Object objCreateFailure;
            Object obj = "https://tosv.byted.org/obj/";
            try {
                objCreateFailure = SettingsManager.getInstance().getStringValue("xigua_cover_prefix_setting", "https://tosv.byted.org/obj/");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.app23.pu.XiguaCoverPrefixSetting$prefix$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Intrinsics.checkNotNullExpressionValue(obj, "getOrDefault(...)");
            return (String) obj;
        }
    });
}
