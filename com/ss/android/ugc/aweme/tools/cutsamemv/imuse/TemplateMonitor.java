package com.ss.android.ugc.aweme.tools.cutsamemv.imuse;

import X.C0RK7;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.VEUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public final class TemplateMonitor {
    public static final TemplateMonitor LIZ = new TemplateMonitor();

    public static void LIZJ(String str, final Map map) {
        CreativeMonitorExperiment.LJII(str, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.cutsamemv.imuse.TemplateMonitor$mob$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(map);
                return Unit.INSTANCE;
            }
        });
        C0RK7 c0rk7 = C0RK7.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mob: event: ");
        sb.append(str);
        sb.append(", params: ");
        sb.append(map);
        ToolsLogUtil.d(c0rk7, "TemplateMonitor_", StringBuilderCache.release(sb));
    }

    public static EventMapBuilder LIZ(String str, Integer num, String str2, boolean z) {
        String str3;
        int iIntValue;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("status", str3);
        if (!z) {
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            eventMapBuilderNewBuilder.appendParam("error_code", iIntValue);
            eventMapBuilderNewBuilder.appendParam("error_msg", str);
            eventMapBuilderNewBuilder.appendParam("log_id", str2);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }

    public static void LJIIL(boolean z, long j, String mvId, int i) {
        TemplateMonitor templateMonitor = LIZ;
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        templateMonitor.getClass();
        EventMapBuilder eventMapBuilderLIZ = LIZ("", 0, null, z);
        eventMapBuilderLIZ.appendParam("duration", j);
        eventMapBuilderLIZ.appendParam("mv_id", mvId);
        eventMapBuilderLIZ.appendParam("pic_cnt", i);
        Map<String, String> mapBuilder = eventMapBuilderLIZ.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LIZJ("mv_classic_import_material", mapBuilder);
    }

    public static void LJIILIIL(String mvId, String str, boolean z, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        EventMapBuilder eventMapBuilderLIZ = LIZ(str, num, str2, z);
        eventMapBuilderLIZ.appendParam("mv_id", mvId);
        Map<String, String> mapBuilder = eventMapBuilderLIZ.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LIZJ("mv_media_template_detail_error_state", mapBuilder);
    }

    public final void LJIIIIZZ(String mvId, long j, boolean z, Integer num, String str) {
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        getClass();
        EventMapBuilder eventMapBuilderLIZ = LIZ(str, num, null, z);
        eventMapBuilderLIZ.appendParam("duration", j);
        eventMapBuilderLIZ.appendParam("mv_id", mvId);
        Map<String, String> mapBuilder = eventMapBuilderLIZ.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LIZJ("mv_classic_resource_download", mapBuilder);
    }

    public static void LIZLLL(boolean z, Integer num, String mvId, String str, String str2, int i, boolean z2) {
        String str3;
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        EventMapBuilder eventMapBuilderLIZ = LIZ(str, num, str2, z);
        eventMapBuilderLIZ.appendParam("mv_id", mvId);
        eventMapBuilderLIZ.appendParam("type", i);
        if (z2) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        eventMapBuilderLIZ.appendParam("operation_type", str3);
        Map<String, String> mapBuilder = eventMapBuilderLIZ.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LIZJ("mv_template_collection_error_state", mapBuilder);
    }

    public final void LJFF(boolean z, String str, long j, NewMvItem newMvItem, boolean z2, Integer num, String str2) {
        String nleTemplateUrl;
        if (newMvItem == null || !newMvItem.isCutsame()) {
            return;
        }
        CutsameDataItem cutsameDataItem = newMvItem.getCutsameDataItem();
        String nleTemplateMd5 = null;
        if (cutsameDataItem != null) {
            if (z2) {
                nleTemplateUrl = cutsameDataItem.getTemplateUrl();
            } else {
                nleTemplateUrl = cutsameDataItem.getNleTemplateUrl();
            }
        } else {
            nleTemplateUrl = null;
        }
        CutsameDataItem cutsameDataItem2 = newMvItem.getCutsameDataItem();
        if (cutsameDataItem2 != null) {
            if (z2) {
                nleTemplateMd5 = cutsameDataItem2.getMd5();
            } else {
                nleTemplateMd5 = cutsameDataItem2.getNleTemplateMd5();
            }
        }
        getClass();
        EventMapBuilder eventMapBuilderLIZ = LIZ(str2, num, null, z);
        eventMapBuilderLIZ.appendParam("mv_id", newMvItem.getId());
        eventMapBuilderLIZ.appendParam("mv_url", nleTemplateUrl);
        eventMapBuilderLIZ.appendParam("mv_md5", nleTemplateMd5);
        eventMapBuilderLIZ.appendParam("duration", j);
        eventMapBuilderLIZ.appendParam("template_type", z2 ? 1 : 0);
        Map<String, String> mapBuilder = eventMapBuilderLIZ.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LIZJ(str, mapBuilder);
    }

    public final void LJII(boolean z, long j, ArrayList<MediaModel> arrayList, String mvId, String str, Integer num, String str2) {
        int i;
        int i2;
        long j2;
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        long duration = 0;
        if (arrayList != null) {
            Iterator<MediaModel> it = arrayList.iterator();
            long jLJFF = 0;
            i = 0;
            i2 = 0;
            while (it.hasNext()) {
                MediaModel next = it.next();
                if (FileAdapterUtils.LJIJ(next.getFileLocalUriPath(), false)) {
                    i2++;
                    jLJFF += FileAdapterUtils.LJFF(next.getFileLocalUriPath());
                } else {
                    i++;
                    duration += next.getDuration();
                }
            }
            j2 = duration;
            duration = jLJFF;
        } else {
            i = 0;
            i2 = 0;
            j2 = 0;
        }
        getClass();
        EventMapBuilder eventMapBuilderLIZ = LIZ(str2, num, null, z);
        eventMapBuilderLIZ.appendParam("duration", j);
        eventMapBuilderLIZ.appendParam("enter_method", LiveAudienceAvatarConfig.DEFAULT);
        eventMapBuilderLIZ.appendParam("content_type", "mv");
        eventMapBuilderLIZ.appendParam("mv_id", mvId);
        eventMapBuilderLIZ.appendParam("mv_tab", str);
        eventMapBuilderLIZ.appendParam("pic_cnt", i2);
        eventMapBuilderLIZ.appendParam("video_cnt", i);
        eventMapBuilderLIZ.appendParam("pic_size", duration);
        eventMapBuilderLIZ.appendParam("video_duration", j2);
        Map<String, String> mapBuilder = eventMapBuilderLIZ.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LIZJ("mv_compose_time", mapBuilder);
    }

    public static void LJI(final boolean z, final long j, final ArrayList arrayList, final String mvId, final String str, final boolean z2, final Integer num, final String str2) {
        final String str3 = LiveAudienceAvatarConfig.DEFAULT;
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        final Ref.LongRef longRef = new Ref.LongRef();
        final Ref.LongRef longRef2 = new Ref.LongRef();
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        ThreadExtensionKt.LIZIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.cutsamemv.imuse.TemplateMonitor$monitorMvCompressTime$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                long j2;
                ArrayList<MediaItem> arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Ref.IntRef intRef3 = intRef2;
                    Ref.LongRef longRef3 = longRef2;
                    Ref.IntRef intRef4 = intRef;
                    Ref.LongRef longRef4 = longRef;
                    Iterator<MediaItem> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        MediaItem next = it.next();
                        if (FileAdapterUtils.LJIJ(next.l, false)) {
                            intRef3.element++;
                            longRef3.element += FileAdapterUtils.LJFF(next.l);
                        } else {
                            intRef4.element++;
                            long j3 = longRef4.element;
                            VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(next.l);
                            if (videoFileInfo != null) {
                                j2 = videoFileInfo.duration;
                            } else {
                                j2 = 0;
                            }
                            longRef4.element = j3 + j2;
                        }
                    }
                }
                TemplateMonitor templateMonitor = TemplateMonitor.LIZ;
                boolean z3 = z;
                Integer num2 = num;
                String str4 = str2;
                templateMonitor.getClass();
                EventMapBuilder eventMapBuilderLIZ = TemplateMonitor.LIZ(str4, num2, null, z3);
                eventMapBuilderLIZ.appendParam("duration", j);
                eventMapBuilderLIZ.appendParam("enter_method", str3);
                eventMapBuilderLIZ.appendParam("content_type", "jianying_mv");
                eventMapBuilderLIZ.appendParam("mv_id", mvId);
                eventMapBuilderLIZ.appendParam("mv_tab", str);
                eventMapBuilderLIZ.appendParam("pic_cnt", intRef2.element);
                eventMapBuilderLIZ.appendParam("video_cnt", intRef.element);
                eventMapBuilderLIZ.appendParam("pic_size", longRef2.element);
                eventMapBuilderLIZ.appendParam("video_duration", longRef.element);
                eventMapBuilderLIZ.appendParam("template_type", z2 ? 1 : 0);
                Map<String, String> mapBuilder = eventMapBuilderLIZ.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                TemplateMonitor.LIZJ("mv_compose_time", mapBuilder);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIIJ(String gamePlayName, String str, long j, String str2, int i, boolean z, Integer num, String str3) {
        Intrinsics.checkNotNullParameter(gamePlayName, "gamePlayName");
        EventMapBuilder eventMapBuilderLIZ = LIZ(str2, num, str3, z);
        eventMapBuilderLIZ.appendParam("duration", j);
        eventMapBuilderLIZ.appendParam("algorithm_names", gamePlayName);
        eventMapBuilderLIZ.appendParam("pic_cnt", i);
        eventMapBuilderLIZ.appendParam("mv_id", str);
        Map<String, String> mapBuilder = eventMapBuilderLIZ.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LIZJ("mv_classic_gameplay", mapBuilder);
    }

    public static void LJIILJJIL(boolean z, Integer num, boolean z2, String mvIds, int i, Integer num2, String str, String str2) {
        Intrinsics.checkNotNullParameter(mvIds, "mvIds");
        EventMapBuilder eventMapBuilderLIZ = LIZ(str, num2, str2, z);
        eventMapBuilderLIZ.appendParam("mv_type", num);
        eventMapBuilderLIZ.appendParam("is_simple", z2 ? 1 : 0);
        eventMapBuilderLIZ.appendParam("mv_ids", mvIds);
        eventMapBuilderLIZ.appendParam("source", i);
        Map<String, String> mapBuilder = eventMapBuilderLIZ.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LIZJ("mv_merged_template_detail_error_state", mapBuilder);
    }
}
