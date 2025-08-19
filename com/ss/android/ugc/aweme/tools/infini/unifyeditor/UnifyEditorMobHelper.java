package com.ss.android.ugc.aweme.tools.infini.unifyeditor;

import X.C500380Jd3;
import X.C764270Tri;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.ALambdaS16S1110000_18;
import kotlin.jvm.internal.ALambdaS20S1101000_18;
import kotlin.jvm.internal.ALambdaS39S2100000_18;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class UnifyEditorMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(NLEResType nleType) {
        Intrinsics.checkNotNullParameter(nleType, "nleType");
        int i = C764270Tri.LIZ[nleType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return "";
            }
            return UGCMonitor.TYPE_PHOTO;
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    public static void LJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_mini_bar", new ALambdaS893S0100000_9(creationData, 1002));
    }

    public static void LJFF(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_trim_delete", new ALambdaS893S0100000_9(creationData, 1003));
    }

    public static void LJI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("edit_clip_delete", new ALambdaS902S0100000_18(creationData, 811));
    }

    public static void LJIIIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_flip_btn", new ALambdaS902S0100000_18(creationData, 812));
    }

    public static void LJIIJJI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("rotate_90", new ALambdaS902S0100000_18(creationData, 813));
    }

    public static void LJIIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("trim_view_slide", new ALambdaS893S0100000_9(creationData, 1004));
    }

    public static void LIZIZ(CreationData creationData, String ratio) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(ratio, "ratio");
        CreativeMonitorExperiment.LJII("click_cut_ratio", new ALambdaS143S1100000_18(creationData, ratio, 51));
    }

    public static void LJIILLIIL(CreationData creationData, EventMapBuilder eventMapBuilder) {
        eventMapBuilder.appendParam("content_type", CreationReviewerExtKt.LJJIL(creationData));
        eventMapBuilder.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(creationData));
        String creationId = creationData.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        eventMapBuilder.appendParam("creation_id", creationId);
        eventMapBuilder.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(creationData));
        eventMapBuilder.appendParam("shoot_way", creationData.getEditReportModel().getShootWay());
    }

    public static void LIZJ(CreationData creationData, int i, String materialType) {
        Intrinsics.checkNotNullParameter(materialType, "materialType");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_trim_material", new ALambdaS20S1101000_18(creationData, materialType, i, 7));
    }

    public static void LIZLLL(CreationData creationData, int i, String materialType) {
        Intrinsics.checkNotNullParameter(materialType, "materialType");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_trim_all_material", new ALambdaS20S1101000_18(creationData, materialType, i, 8));
    }

    public static void LJIILIIL(CreationData creationData, int i, String materialType) {
        Intrinsics.checkNotNullParameter(materialType, "materialType");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("select_material", new ALambdaS20S1101000_18(creationData, materialType, i, 9));
    }

    public static void LJIILJJIL(CreationData creationData, String duration, String materialType) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(materialType, "materialType");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("adjust_video_order", new ALambdaS39S2100000_18(creationData, materialType, duration, 15));
    }

    public static void LJIILL(CreationData creationData, String str, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("pinch_photo_cut", new ALambdaS16S1110000_18(creationData, str, z, 6));
    }

    public static void LJII(String enterFrom, UnifyEditorApi.Function function, CreationData creationData) {
        String str;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(function, "function");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        int i = C764270Tri.LIZIZ[function.ordinal()];
        if (i != 1) {
            if (i == 2) {
                str = "click_cut_entrance";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str = "click_video_trim";
        }
        CreativeMonitorExperiment.LJII(str, new ALambdaS135S1100000_9(creationData, enterFrom, 77));
    }

    public static void LJIIIIZZ(boolean z, final boolean z2, final boolean z3, final CreationData creationData, UnifyEditorApi.Function function) {
        final String str;
        final String str2;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(function, "function");
        if (z) {
            str = "click_trim_cancel";
        } else {
            str = "click_trim_complete";
        }
        int i = C764270Tri.LIZIZ[function.ordinal()];
        if (i != 1) {
            if (i == 2) {
                str2 = "edit_crop_page";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str2 = "edit_trim_page";
        }
        CreativeMonitorExperiment.LJII(str, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorMobHelper$mobExit$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                Map<String, String> map;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                UnifyEditorMobHelper.LJIILLIIL(creationData, creativeMobEvent);
                List<InfiniPackData> packData = creationData.getEditorData().getPackData();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = packData.iterator();
                while (it.hasNext()) {
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((InfiniPackData) it.next()).getOriginDataList());
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (((InfiniClipOriginalData) next).getType() == InfiniResourceMode.IMAGE) {
                        arrayList2.add(next);
                    }
                }
                creativeMobEvent.appendParam("pic_cnt", arrayList2.size());
                List<InfiniPackData> packData2 = creationData.getEditorData().getPackData();
                ArrayList arrayList3 = new ArrayList();
                Iterator<T> it3 = packData2.iterator();
                while (it3.hasNext()) {
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList3, ((InfiniPackData) it3.next()).getOriginDataList());
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    Object next2 = it4.next();
                    if (((InfiniClipOriginalData) next2).getType() == InfiniResourceMode.VIDEO) {
                        arrayList4.add(next2);
                    }
                }
                creativeMobEvent.appendParam("video_cnt", arrayList4.size());
                creativeMobEvent.appendParam("is_use_trim", z2 ? 1 : 0);
                creativeMobEvent.appendParam("is_use_crop", z3 ? 1 : 0);
                Map<String, Map<String, String>> composerMob = creationData.getPassThroughData().getComposerMob();
                if (composerMob != null && (map = composerMob.get(str)) != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
                    }
                }
                creativeMobEvent.appendParam("enter_from", str2);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIIJ(final CreationData creationData, final int i, final long j, final boolean z, final String enterFrom, final String clickPosition) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("preview_item", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorMobHelper$mobPlay$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String strValueOf;
                String str;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                UnifyEditorMobHelper.LJIILLIIL(creationData, creativeMobEvent);
                String str2 = "unknown/error";
                if (creationData.getEditorData().isImageMode()) {
                    int i2 = i;
                    if (i2 != 1 && i2 != 2) {
                        if (i2 != 3) {
                            strValueOf = "unknown/error";
                        } else {
                            strValueOf = String.valueOf(j);
                        }
                    } else {
                        strValueOf = "";
                    }
                } else {
                    strValueOf = String.valueOf(j);
                }
                creativeMobEvent.appendParam("material_duration", strValueOf);
                int i3 = i;
                if (i3 != 1 && i3 != 2) {
                    if (i3 == 3) {
                        str2 = UGCMonitor.TYPE_VIDEO;
                    }
                } else {
                    str2 = UGCMonitor.TYPE_PHOTO;
                }
                creativeMobEvent.appendParam("material_type", str2);
                if (z) {
                    str = "play";
                } else {
                    str = "stop";
                }
                creativeMobEvent.appendParam("click_type", str);
                creativeMobEvent.appendParam("enter_from", enterFrom);
                creativeMobEvent.appendParam("click_position", clickPosition);
                return Unit.INSTANCE;
            }
        });
    }
}
