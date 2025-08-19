package com.ss.android.ugc.aweme.tools.infini.memories;

import android.content.Context;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.edit.MemoriesMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.ALambdaS18S1210000_52;
import kotlin.jvm.internal.ALambdaS524S0200000_52;
import kotlin.jvm.internal.ALambdaS5S1220000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class MemoriesEditMob {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(CreationData creationData, Context context) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(context, "context");
        CreativeMonitorExperiment.LJII("cancel_memory_clip_change", new ALambdaS524S0200000_52(creationData, context, 136));
    }

    public static void LJFF(CreationData creationData, Context context) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(context, "context");
        CreativeMonitorExperiment.LJII("flashback_more", new ALambdaS524S0200000_52(creationData, context, 137));
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, CreationData creationData, Context context) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(context, "context");
        String memoriesScene = null;
        boolean zCheckLocalMemoryPermission = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().localMemoryHelper().checkLocalMemoryPermission(context);
        eventMapBuilder.appendParam("enter_from", creationData.getEditReportModel().getEnterFrom());
        eventMapBuilder.appendParam("enter_method", creationData.getEditReportModel().getEnterMethod());
        eventMapBuilder.appendParam("card_content", "memories");
        MemoriesMobModel memoriesMobModel = creationData.getEditReportModel().getMemoriesMobModel();
        if (memoriesMobModel != null) {
            memoriesScene = memoriesMobModel.getMemoriesScene();
        }
        eventMapBuilder.appendParam(MiPushMessage.KEY_TITLE, memoriesScene);
        eventMapBuilder.appendParam("flashback_status", zCheckLocalMemoryPermission ? 1 : 0);
        eventMapBuilder.appendParam("from_local", 1);
    }

    public static void LIZJ(CreationData creationData, Context context, boolean z, String str) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(context, "context");
        CreativeMonitorExperiment.LJII("cancel_memory_clip_crop", new ALambdaS18S1210000_52(creationData, context, z, str, 1));
    }

    public static void LIZLLL(CreationData creationData, Context context, boolean z, String str) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(context, "context");
        CreativeMonitorExperiment.LJII("complete_memory_clip_change", new ALambdaS18S1210000_52(creationData, context, z, str, 5));
    }

    public static void LJII(CreationData creationData, Context context, boolean z, String str) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(context, "context");
        CreativeMonitorExperiment.LJII("memory_clip_change", new ALambdaS18S1210000_52(creationData, context, z, str, 7));
    }

    public static void LJIIIIZZ(CreationData creationData, Context context, boolean z, String str) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(context, "context");
        CreativeMonitorExperiment.LJII("memory_clip_crop", new ALambdaS18S1210000_52(creationData, context, z, str, 8));
    }

    public static void LJIIIZ(CreationData creationData, Context context, boolean z, String str) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(context, "context");
        CreativeMonitorExperiment.LJII("memory_clip_delete", new ALambdaS18S1210000_52(creationData, context, z, str, 9));
    }

    public static void LJIIJJI(CreationData creationData, Context context, boolean z, String str) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(context, "context");
        CreativeMonitorExperiment.LJII("memory_clip_delete_popup_show", new ALambdaS18S1210000_52(creationData, context, z, str, 10));
    }

    public static void LJ(CreationData creationData, Context context, boolean z, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(context, "context");
        CreativeMonitorExperiment.LJII("complete_memory_clip_crop", new ALambdaS5S1220000_52(creationData, context, z, z2, str, 0));
    }

    public static void LJI(CreationData creationData, Context context, boolean z, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(context, "context");
        CreativeMonitorExperiment.LJII("memories_player_status", new ALambdaS5S1220000_52(creationData, context, z, z2, str, 1));
    }

    public static void LJIIJ(CreationData creationData, Context context, boolean z, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(context, "context");
        CreativeMonitorExperiment.LJII("memory_clip_delete_popup_click", new ALambdaS5S1220000_52(creationData, context, z, z2, str, 2));
    }
}
