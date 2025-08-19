package com.ss.android.ugc.aweme.bullet.transcode.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.text.StringsKt__StringsKt;

@ABKey("search_transcode_render_gecko_for_video_site")
/* loaded from: classes21.dex */
public final class VideoTranscodeRenderGecko {

    @Group(isDefault = true, value = "默认")
    public static final List<String> LIZ = CollectionsKt__CollectionsJVMKt.listOf("search_web_optimization_movie&html/render.js");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(469));

    public static String LIZ() {
        try {
            return (String) StringsKt__StringsKt.split$default((CharSequence) ((List) LIZIZ.getValue()).get(0), new String[]{"&"}, false, 0, 6, (Object) null).get(1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.tra3.ab.vid114", "gbun", "java/lang/Throwable", ProfileManager.VERSION);
            return (String) StringsKt__StringsKt.split$default((CharSequence) LIZ.get(0), new String[]{"&"}, false, 0, 6, (Object) null).get(1);
        }
    }

    public static String LIZIZ() {
        try {
            return (String) StringsKt__StringsKt.split$default((CharSequence) ((List) LIZIZ.getValue()).get(0), new String[]{"&"}, false, 0, 6, (Object) null).get(0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.tra3.ab.vid114", "gcha2", "java/lang/Throwable", ProfileManager.VERSION);
            return (String) StringsKt__StringsKt.split$default((CharSequence) LIZ.get(0), new String[]{"&"}, false, 0, 6, (Object) null).get(0);
        }
    }
}
