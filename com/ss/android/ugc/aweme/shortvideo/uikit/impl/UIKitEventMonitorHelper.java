package com.ss.android.ugc.aweme.shortvideo.uikit.impl;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class UIKitEventMonitorHelper {
    public static long LIZ = System.currentTimeMillis();
    public static final /* synthetic */ int LIZIZ = 0;

    public static void LIZ(final int i, final int i2, final String str, final String str2) {
        CreativeMonitorExperiment.LJII("av_uikit", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.uikit.impl.UIKitEventMonitorHelper$dialogMonitor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                String str3 = str;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, str3);
                String str5 = str2;
                if (str5 != null) {
                    str4 = str5;
                }
                creativeMobEvent.appendParam("msg", str4);
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, i2);
                creativeMobEvent.appendParam("action", i);
                creativeMobEvent.appendParam("type", 1);
                int i3 = i;
                if (1 == i3) {
                    UIKitEventMonitorHelper.LIZ = System.currentTimeMillis();
                } else if (2 == i3) {
                    creativeMobEvent.appendParam("cost_time", System.currentTimeMillis() - UIKitEventMonitorHelper.LIZ);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZIZ(final int i, final int i2, final int i3, final int i4, final String str) {
        CreativeMonitorExperiment.LJII("av_uikit", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.uikit.impl.UIKitEventMonitorHelper$loadingMonitor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                String str2 = str;
                if (str2 == null) {
                    str2 = "";
                }
                creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, str2);
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, i2);
                creativeMobEvent.appendParam("action", i);
                creativeMobEvent.appendParam("type", 4);
                creativeMobEvent.appendParam("style_type", i3);
                creativeMobEvent.appendParam("close_type", i4);
                int i5 = i;
                if (1 == i5) {
                    UIKitEventMonitorHelper.LIZ = System.currentTimeMillis();
                } else if (2 == i5) {
                    creativeMobEvent.appendParam("cost_time", System.currentTimeMillis() - UIKitEventMonitorHelper.LIZ);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
