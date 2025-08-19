package com.ss.android.ugc.aweme.tools.imagetemplate.utils;

import X.C0SD9;
import X.C1G59;
import X.C20845416av;
import X.C544310LGg;
import com.bytedance.ies.nleimage.jni.Layer;
import com.bytedance.ies.nleimage.jni.LayerVector;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.imgtemplate.ExtraData;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateScene;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S2020100_16;
import kotlin.jvm.internal.ALambdaS100S1200000_18;
import kotlin.jvm.internal.ALambdaS12S1100100_9;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.ALambdaS16S1110000_18;
import kotlin.jvm.internal.ALambdaS2S2000100_16;
import kotlin.jvm.internal.ALambdaS2S2110100_18;
import kotlin.jvm.internal.ALambdaS39S2100000_18;
import kotlin.jvm.internal.ALambdaS46S0100100_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public final class MobHelper {
    public static final MobHelper LIZ = new MobHelper();

    public static void LJI(ImageTemplateParams activityParams) {
        Intrinsics.checkNotNullParameter(activityParams, "activityParams");
        CreativeMonitorExperiment.LJII("enter_photo_mv_edit_page", new ALambdaS902S0100000_18(activityParams, 441));
    }

    public static void LJJIFFI(ImageTemplateParams activityParams) {
        Intrinsics.checkNotNullParameter(activityParams, "activityParams");
        CreativeMonitorExperiment.LJII("photo_mv_restore", new ALambdaS902S0100000_18(activityParams, 442));
    }

    public static void LIZJ(ImageTemplateParams activityParams, String str) {
        Intrinsics.checkNotNullParameter(activityParams, "activityParams");
        CreativeMonitorExperiment.LJII("photo_mv_cancel_popup_show", new ALambdaS143S1100000_18(activityParams, str, 39));
    }

    public static void LIZLLL(ImageTemplateParams activityParams, String str) {
        Intrinsics.checkNotNullParameter(activityParams, "activityParams");
        CreativeMonitorExperiment.LJII("photo_mv_cancel", new ALambdaS143S1100000_18(activityParams, str, 40));
    }

    public static void LJII(ExtraData extraData, String imgTemplateId) {
        Intrinsics.checkNotNullParameter(imgTemplateId, "imgTemplateId");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        CreativeMonitorExperiment.LJII("photo_mv_take_off_popup_show", new ALambdaS143S1100000_18(extraData, imgTemplateId, 41));
    }

    public static void LJIIJJI(ImageTemplateParams activityParams, String str) {
        Intrinsics.checkNotNullParameter(activityParams, "activityParams");
        CreativeMonitorExperiment.LJII("photo_mv_material_adjust", new ALambdaS143S1100000_18(activityParams, str, 42));
    }

    public static void LJIIL(ImageTemplateParams activityParams, String str) {
        Intrinsics.checkNotNullParameter(activityParams, "activityParams");
        CreativeMonitorExperiment.LJII("photo_mv_material_move", new ALambdaS143S1100000_18(activityParams, str, 43));
    }

    public static void LJIJJ(ImageTemplateParams activityParams, String str) {
        Intrinsics.checkNotNullParameter(activityParams, "activityParams");
        CreativeMonitorExperiment.LJII("photo_mv_save", new ALambdaS143S1100000_18(activityParams, str, 44));
    }

    public static void LJIL(ImageTemplateParams activityParams, String str) {
        Intrinsics.checkNotNullParameter(activityParams, "activityParams");
        CreativeMonitorExperiment.LJII("photo_edit_mv_entrance", new ALambdaS143S1100000_18(activityParams, str, 45));
    }

    public final void LJ(long j, ImageTemplateScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LJIILIIL(j, "img_tmpl_list_request_category", "");
        CreativeMonitorExperiment.LJII("img_tmpl_list_request_category", new ALambdaS46S0100100_18(j, scene, 10));
    }

    public final void LJIJJLI(long j, ImageTemplateScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LJIILIIL(j, "img_tmpl_list_request_pannel", "");
        CreativeMonitorExperiment.LJII("img_tmpl_list_request_pannel", new ALambdaS46S0100100_18(j, scene, 11));
    }

    public final void LJJIIJ(long j, ImageTemplateScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LJIILIIL(j, "img_tmpl_list_show", "");
        CreativeMonitorExperiment.LJII("img_tmpl_list_show", new ALambdaS46S0100100_18(j, scene, 12));
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, ExtraData extraData) {
        if (extraData == null) {
            return;
        }
        eventMapBuilder.appendParam("shoot_way", extraData.getShootWay());
        eventMapBuilder.appendParam("creation_id", extraData.getCreationId());
        eventMapBuilder.appendParam("content_source", extraData.getContentSource());
        eventMapBuilder.appendParam("is_multi_content", extraData.isMultiContent());
        eventMapBuilder.appendParam("enter_from", extraData.getEnterFrom());
        eventMapBuilder.appendParam("content_type", extraData.getContentType());
    }

    public static void LIZIZ(ImageTemplateParams activityParams, String str, String clickType) {
        Intrinsics.checkNotNullParameter(activityParams, "activityParams");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        CreativeMonitorExperiment.LJII("photo_mv_cancel_popup_click", new ALambdaS39S2100000_18(activityParams, str, clickType, 12));
    }

    public static void LJFF(ImageTemplateParams activityParams, String tabName, boolean z) {
        Intrinsics.checkNotNullParameter(activityParams, "activityParams");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("click_photo_mv_tab", new ALambdaS16S1110000_18(activityParams, tabName, z, 4));
    }

    public static void LJIIIIZZ(ImageTemplateParams activityParams, NLEImagePreviewView.LayerType layerType, String str) {
        Intrinsics.checkNotNullParameter(activityParams, "activityParams");
        Intrinsics.checkNotNullParameter(layerType, "layerType");
        CreativeMonitorExperiment.LJII("photo_mv_material_delete", new ALambdaS100S1200000_18(activityParams, layerType, str, 5));
    }

    public static void LJIIIZ(ImageTemplateParams activityParams, NLEImagePreviewView.LayerType layerType, String str) {
        Intrinsics.checkNotNullParameter(activityParams, "activityParams");
        Intrinsics.checkNotNullParameter(layerType, "layerType");
        CreativeMonitorExperiment.LJII("photo_mv_material_edit", new ALambdaS100S1200000_18(activityParams, layerType, str, 6));
    }

    public static void LJIIJ(ImageTemplateParams activityParams, NLEImagePreviewView.LayerType layerType, String str) {
        Intrinsics.checkNotNullParameter(activityParams, "activityParams");
        Intrinsics.checkNotNullParameter(layerType, "layerType");
        CreativeMonitorExperiment.LJII("photo_mv_edit_popup_show", new ALambdaS100S1200000_18(activityParams, layerType, str, 7));
    }

    public static void LJJ(ImageTemplateParams activityParams, String tabName, String photoMvId) {
        Intrinsics.checkNotNullParameter(activityParams, "activityParams");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(photoMvId, "photoMvId");
        CreativeMonitorExperiment.LJII("photo_mv_click", new ALambdaS39S2100000_18(activityParams, tabName, photoMvId, 13));
    }

    public static void LJJII(ImageTemplateParams activityParams, String tabName, String photoMvId) {
        Intrinsics.checkNotNullParameter(activityParams, "activityParams");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(photoMvId, "photoMvId");
        CreativeMonitorExperiment.LJII("photo_mv_show", new ALambdaS39S2100000_18(activityParams, tabName, photoMvId, 14));
    }

    public static void LJIILIIL(long j, String str, String str2) {
        C20845416av c20845416av = C20845416av.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sceneId:");
        sb.append(str);
        sb.append(", time cost :");
        sb.append(j);
        sb.append(", extr info : ");
        sb.append(str2);
        C1G59.LJIILIIL(c20845416av, StringBuilderCache.release(sb));
    }

    public static void LJIILJJIL(long j, String imgTemplateId, String str) {
        Intrinsics.checkNotNullParameter(imgTemplateId, "imgTemplateId");
        C544310LGg c544310LGg = C544310LGg.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("apply template cost = ");
        sb.append(j);
        sb.append("ms, enter from = ");
        sb.append(str);
        c544310LGg.LJIIJ(StringBuilderCache.release(sb));
        CreativeMonitorExperiment.LJII("img_tmpl_apply", new ALambdaS2S2000100_16(j, imgTemplateId, str, 0));
    }

    public static void LJIIZILJ(long j, String imgTemplateId, String str) {
        Intrinsics.checkNotNullParameter(imgTemplateId, "imgTemplateId");
        C544310LGg c544310LGg = C544310LGg.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("template finetune request cost = ");
        sb.append(j);
        sb.append("ms, enter from = ");
        sb.append(str);
        c544310LGg.LJIIJ(StringBuilderCache.release(sb));
        CreativeMonitorExperiment.LJII("img_tmpl_finetune_request", new ALambdaS2S2000100_16(j, imgTemplateId, str, 1));
    }

    public static void LJIJI(long j, String imgTemplateId, String str) {
        Intrinsics.checkNotNullParameter(imgTemplateId, "imgTemplateId");
        C544310LGg c544310LGg = C544310LGg.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("template click to apply total cost = ");
        sb.append(j);
        sb.append("ms, enter from = ");
        sb.append(str);
        c544310LGg.LJIIJ(StringBuilderCache.release(sb));
        CreativeMonitorExperiment.LJII("img_tmpl_total_cost", new ALambdaS2S2000100_16(j, imgTemplateId, str, 2));
    }

    public static void LJJIII(long j, String mediaId, ImageTemplateScene scene) {
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[mediaId=");
        sb.append(mediaId);
        sb.append(']');
        LJIILIIL(j, "img_tmpl_first_render", StringBuilderCache.release(sb));
        CreativeMonitorExperiment.LJII("img_tmpl_first_render", new ALambdaS12S1100100_9(j, mediaId, scene, 2));
    }

    public static void LJJIIJZLJL(long j, String mediaId, ImageTemplateScene scene) {
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[mediaId=");
        sb.append(mediaId);
        sb.append(']');
        LJIILIIL(j, "img_tmpl_render", StringBuilderCache.release(sb));
        CreativeMonitorExperiment.LJII("img_tmpl_render", new ALambdaS12S1100100_9(j, mediaId, scene, 3));
    }

    public static void LJIILLIIL(final long j, final String imgTemplateId, final String str, final boolean z) {
        Intrinsics.checkNotNullParameter(imgTemplateId, "imgTemplateId");
        C544310LGg c544310LGg = C544310LGg.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("template download zip file cost = ");
        sb.append(j);
        sb.append("ms, enter from = ");
        sb.append(str);
        c544310LGg.LJIIJ(StringBuilderCache.release(sb));
        CreativeMonitorExperiment.LJII("img_tmpl_download_zip_file", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.imagetemplate.utils.MobHelper$mobTemplateDownloadZipFileTime$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("photo_mv_id", imgTemplateId);
                creativeMobEvent.appendParam("status", !z ? 1 : 0);
                creativeMobEvent.appendParam("enter_from", str);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIJ(final long j, final String imgTemplateId, final String str, final C0SD9 imageEditor) {
        Intrinsics.checkNotNullParameter(imgTemplateId, "imgTemplateId");
        Intrinsics.checkNotNullParameter(imageEditor, "imageEditor");
        C544310LGg c544310LGg = C544310LGg.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("template redraw cost = ");
        sb.append(j);
        sb.append("ms, enter from = ");
        sb.append(str);
        c544310LGg.LJIIJ(StringBuilderCache.release(sb));
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        final Ref.IntRef intRef3 = new Ref.IntRef();
        final Ref.IntRef intRef4 = new Ref.IntRef();
        final Ref.IntRef intRef5 = new Ref.IntRef();
        LayerVector layerVectorLJJJJLI = imageEditor.LJJJJLI();
        if (layerVectorLJJJJLI != null) {
            Iterator<Layer> it = layerVectorLJJJJLI.iterator();
            while (it.hasNext()) {
                String strLJIIIIZZ = it.next().LJIIIIZZ();
                if (Intrinsics.areEqual(strLJIIIIZZ, "image_effect")) {
                    intRef3.element++;
                } else if (Intrinsics.areEqual(strLJIIIIZZ, NLEImageSwigJNI.ComposerFilterLayer_typeName_get())) {
                    intRef.element++;
                } else if (Intrinsics.areEqual(strLJIIIIZZ, NLEImageSwigJNI.ResourceFilterLayer_typeName_get())) {
                    intRef2.element++;
                } else if (Intrinsics.areEqual(strLJIIIIZZ, "mask")) {
                    intRef5.element++;
                } else if (Intrinsics.areEqual(strLJIIIIZZ, "eraser")) {
                    intRef4.element++;
                }
            }
        }
        CreativeMonitorExperiment.LJII("img_tmpl_redraw", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.imagetemplate.utils.MobHelper$mobTemplateRedrawTime$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int size;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("photo_mv_id", imgTemplateId);
                creativeMobEvent.appendParam("enter_from", str);
                creativeMobEvent.appendParam("image_effect_cnt", intRef3.element);
                creativeMobEvent.appendParam("composer_filter_cnt", intRef2.element);
                creativeMobEvent.appendParam("resource_filter_cnt", intRef.element);
                creativeMobEvent.appendParam("mask_cnt", intRef5.element);
                creativeMobEvent.appendParam("eraser_cnt", intRef4.element);
                LayerVector layerVectorLJJJJLI2 = imageEditor.LJJJJLI();
                if (layerVectorLJJJJLI2 != null) {
                    size = layerVectorLJJJJLI2.size();
                } else {
                    size = 0;
                }
                creativeMobEvent.appendParam("layers_cnt", size);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJI(ImageTemplateParams activityParams, String tabName, String photoMvId, long j, boolean z) {
        Intrinsics.checkNotNullParameter(activityParams, "activityParams");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(photoMvId, "photoMvId");
        CreativeMonitorExperiment.LJII("photo_mv_click_end", new ALambdaS2S2110100_18(activityParams, tabName, photoMvId, j, z, 1));
    }

    public static void LJIILL(long j, String imgTemplateId, String str, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(imgTemplateId, "imgTemplateId");
        C544310LGg c544310LGg = C544310LGg.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("template download media resource cost = ");
        sb.append(j);
        sb.append("ms, enter from = ");
        sb.append(str);
        c544310LGg.LJIIJ(StringBuilderCache.release(sb));
        CreativeMonitorExperiment.LJII("img_tmpl_download_media_resource", new ALambdaS0S2020100_16(j, imgTemplateId, z, z2, str, 2));
    }
}
