package com.ss.android.ugc.aweme.ml.video.format.abtest;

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

@SettingsKey("lvideo_format_widget_schema")
/* loaded from: classes.dex */
public final class LVideoFormatSchema {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LVideoFormatSchema$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.ml.video.format.abtest.LVideoFormatSchema$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            Object objCreateFailure;
            Object obj = "aweme://hunter_lynxview?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Flvideo_interaction_components%2Fmain%2Ftemplate.js&channel=lvideo_interaction_components&bundle=main%2Ftemplate.js&use_gecko_first=1&dynamic=1";
            Lazy lazy = LVideoFormatSchema.LIZ;
            try {
                objCreateFailure = SettingsManager.getInstance().getStringValue("lvideo_format_widget_schema", "aweme://hunter_lynxview?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Flvideo_interaction_components%2Fmain%2Ftemplate.js&channel=lvideo_interaction_components&bundle=main%2Ftemplate.js&use_gecko_first=1&dynamic=1");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.for.ab.LVideoFormatSchema$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Lazy lazy2 = LVideoFormatSchema.LIZ;
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Intrinsics.checkNotNullExpressionValue(obj, "getOrDefault(...)");
            return (String) obj;
        }
    });
}
