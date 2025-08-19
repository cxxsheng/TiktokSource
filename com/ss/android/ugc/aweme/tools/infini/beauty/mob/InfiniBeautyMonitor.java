package com.ss.android.ugc.aweme.tools.infini.beauty.mob;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS0S2112100_9;
import kotlin.jvm.internal.ALambdaS0S4111100_9;
import kotlin.jvm.internal.ALambdaS12S1100100_9;
import kotlin.jvm.internal.ALambdaS1S2101100_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InfiniBeautyMonitor {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(CreationData creationData, String eventType, long j) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        CreativeMonitorExperiment.LJII("edit_beauty_performance_face_detect", new ALambdaS12S1100100_9(creationData, eventType, j, 4));
    }

    public static void LJ(CreationData creationData, String eventType, int i, String interactionType, long j) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(interactionType, "interactionType");
        CreativeMonitorExperiment.LJII("edit_beauty_performance_render_effect", new ALambdaS1S2101100_9(creationData, eventType, i, interactionType, j, 2));
    }

    public static void LIZJ(CreationData creationData, String eventType, int i, boolean z, long j, int i2, String errorMsg) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        CreativeMonitorExperiment.LJII("edit_beauty_performance_fetch_data", new ALambdaS0S2112100_9(creationData, eventType, i, z, j, i2, errorMsg, 0));
    }

    public static void LIZ(CreationData creationData, String eventType, String itemId, String itemName, long j, int i, String str, int i2) {
        String errorMsg = str;
        int i3 = i;
        long j2 = j;
        if ((i2 & 32) != 0) {
            j2 = 0;
        }
        if ((i2 & 64) != 0) {
            i3 = 0;
        }
        if ((i2 & 128) != 0) {
            errorMsg = "";
        }
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        CreativeMonitorExperiment.LJII("edit_beauty_performance_download_resource", new ALambdaS0S4111100_9(creationData, eventType, itemId, itemName, false, j2, i3, errorMsg, 0));
    }
}
