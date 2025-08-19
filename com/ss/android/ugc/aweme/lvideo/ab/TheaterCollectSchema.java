package com.ss.android.ugc.aweme.lvideo.ab;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.exp.LVTheaterLargeFontAdaptationExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("theater_my_page_schema")
/* loaded from: classes.dex */
public final class TheaterCollectSchema {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TheaterCollectSchema$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.lvideo.ab.TheaterCollectSchema$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            Object objCreateFailure;
            Object obj = "aweme://lynxview/?route=collection&status_font_mode=default&from_page=lvideo_page&enable_prefetch=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Faweme_theater%2Fpages%2Fhistory%2Ftemplate.js&channel=aweme_theater&bundle=/pages/history/template.js&dynamic=1&should_full_screen=1&use_gecko_first=1&title=%E6%88%91%E7%9A%84&taskRefer=video_hall";
            try {
                objCreateFailure = SettingsManager.getInstance().getStringValue("theater_my_page_schema", "aweme://lynxview/?route=collection&status_font_mode=default&from_page=lvideo_page&enable_prefetch=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Faweme_theater%2Fpages%2Fhistory%2Ftemplate.js&channel=aweme_theater&bundle=/pages/history/template.js&dynamic=1&should_full_screen=1&use_gecko_first=1&title=%E6%88%91%E7%9A%84&taskRefer=video_hall");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.ab.TheaterCollectSchema$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Lazy lazy = TheaterCollectSchema.LIZ;
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Intrinsics.checkNotNullExpressionValue(obj, "getOrDefault(...)");
            return (String) obj;
        }
    });

    public static String LIZ(int i) {
        Object objCreateFailure;
        String string;
        try {
            objCreateFailure = Uri.parse((String) LIZ.getValue());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.ab.the11", "gsc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Uri uriBuild = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Uri uri = (Uri) objCreateFailure;
        if (uri != null) {
            Uri.Builder builderAppendQueryParameter = uri.buildUpon().appendQueryParameter("from_page", "lvideo_page").appendQueryParameter("spring_task", String.valueOf(i));
            if (LVTheaterLargeFontAdaptationExp.LIZ()) {
                builderAppendQueryParameter.appendQueryParameter("enable_font_scale", ProfileManager.VERSION);
            }
            uriBuild = builderAppendQueryParameter.build();
        }
        if (uriBuild == null || (string = uriBuild.toString()) == null) {
            return (String) LIZ.getValue();
        }
        return string;
    }
}
