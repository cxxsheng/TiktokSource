package com.ss.android.ugc.aweme.setting.performance;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@ABKey("tools_record_hd_photo_size_opti_resolution")
/* loaded from: classes.dex */
public final class ToolsRecordHDPhotoSizeOptiResolution {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ToolsRecordHDPhotoSizeOptiResolution$resolution$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.setting.performance.ToolsRecordHDPhotoSizeOptiResolution$resolution$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "tools_record_hd_photo_size_opti_resolution", 31744, "1080x1600");
        }
    });

    @JvmStatic
    public static final Pair<Integer, Integer> LIZ() {
        try {
            String str = (String) LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(str, "<get-resolution>(...)");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"x"}, false, 0, 6, (Object) null);
            return new Pair<>(Integer.valueOf(Integer.parseInt((String) listSplit$default.get(0))), Integer.valueOf(Integer.parseInt((String) listSplit$default.get(1))));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.pe.ToolsRecordHDPhotoSizeOptiResolution", "getResolution", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return new Pair<>(1080, 1600);
        }
    }
}
