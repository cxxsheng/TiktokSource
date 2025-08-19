package com.ss.android.ugc.aweme.virgo.tasker.utils;

import X.C1002310c54;
import X.C513290Jxs;
import X.InterfaceC2336721GSd;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class TaskerTrackManager {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(InterfaceC2336721GSd task, Function0 curSection) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(curSection, "curSection");
        task.status().observeForever(new C513290Jxs(new ALambdaS485S0200000_12(task, (InterfaceC2336721GSd) curSection, (Function0<String>) 393)));
    }

    public static void LIZJ(Exception e, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(e, "e");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error_at_");
        sb.append(scene);
        String strRelease = StringBuilderCache.release(sb);
        String message = e.getMessage();
        if (message == null) {
            message = "";
        }
        LIZ(strRelease, message, null);
        C1002310c54.LIZJ("local_live_virgo_exception", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, scene), TuplesKt.to("msg", e.getMessage())));
    }

    public static void LIZ(String tag, String msg, Map map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("sub_tag", tag), TuplesKt.to("msg", msg));
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        mapMutableMapOf.putAll(map);
        ALog.d("VirgoLog", mapMutableMapOf.toString());
    }
}
