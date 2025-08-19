package com.ss.android.ugc.aweme.im.service.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class IMLog2Delegate {
    public static void LIZ(String str, Map map) {
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMLog2Delegate_logUnread ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), map);
    }

    public final void logPostUnread(int i, int i2, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "IMLog2Delegate_logPostUnread", MapsKt__MapsKt.mapOf(TuplesKt.to("group", String.valueOf(i)), TuplesKt.to("count", String.valueOf(i2)), TuplesKt.to(Scene.SCENE_SERVICE, String.valueOf(scene))));
    }
}
