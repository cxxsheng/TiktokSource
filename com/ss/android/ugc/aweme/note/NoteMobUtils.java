package com.ss.android.ugc.aweme.note;

import X.C0T70;
import X.C0U62;
import X.C0U63;
import X.C0U64;
import X.C0U81;
import X.C1269650j2G;
import X.C699210ROa;
import X.C711530Roq;
import X.C733190Sig;
import X.InterfaceC744940T3x;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.property.CreateEnableMonitorNoteMemory;
import com.ss.android.ugc.aweme.services.composer.track.TrackingContext;
import com.ss.android.ugc.aweme.services.coverchoose.CoverEventInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.impl.VideoCoverChooseImpl;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.creative.AISearchCoverModel;
import com.ss.ugc.aweme.creative.CoverImgModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Arrays;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S3010000_4;
import kotlin.jvm.internal.ALambdaS0S4010000_9;
import kotlin.jvm.internal.ALambdaS0S4100000_9;
import kotlin.jvm.internal.ALambdaS11S3100000_17;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.ALambdaS16S1110000_18;
import kotlin.jvm.internal.ALambdaS1S1110200_17;
import kotlin.jvm.internal.ALambdaS1S4100000_18;
import kotlin.jvm.internal.ALambdaS1S4300000_18;
import kotlin.jvm.internal.ALambdaS1S5100000_18;
import kotlin.jvm.internal.ALambdaS24S2000000_17;
import kotlin.jvm.internal.ALambdaS2S2110100_18;
import kotlin.jvm.internal.ALambdaS31S0001000_16;
import kotlin.jvm.internal.ALambdaS33S2100000_9;
import kotlin.jvm.internal.ALambdaS38S2100000_17;
import kotlin.jvm.internal.ALambdaS3S2110000_17;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS4S2101000_9;
import kotlin.jvm.internal.ALambdaS4S2110000_18;
import kotlin.jvm.internal.ALambdaS8S3100000_9;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class NoteMobUtils {
    public static final C0U62 LIZ = new C0U62(null);

    public static void LJJJJIZL() {
        CreativeMonitorExperiment.LJII("note_image_template_start_scan_from_opti", new ALambdaS31S0001000_16(0, 9));
    }

    public static void LJII(CreationData model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!CreationReviewerExtKt.z(model)) {
            return;
        }
        CreativeMonitorExperiment.LJII("click_template_entrance", new ALambdaS902S0100000_18(model, 66));
    }

    public static void LJIILIIL(CreationData model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("click_cover_replace_editor", new ALambdaS901S0100000_17(model, 97));
    }

    public static void LJJIJIIJI(CreationData model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("cover_preview_click", new ALambdaS901S0100000_17(model, 98));
    }

    public static void LJJJJJL(CreationData model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("cover_guide_click", new ALambdaS901S0100000_17(model, 99));
    }

    public static void LJJLIIIJ(CreationData model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!CreationReviewerExtKt.z(model)) {
            return;
        }
        CreativeMonitorExperiment.LJII("template_mini_bar_show", new ALambdaS143S1100000_18(model, "mini_bar", 9));
    }

    public static String LJIIJJI(int i) {
        String str = String.format("%08x", Arrays.copyOf(new Object[]{Long.valueOf(4294967295L & i)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static EventMapBuilder LJIIIIZZ(CreationData creationData) {
        String creationId;
        String shootWay;
        String contentSource;
        String photoSource;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        EditContextModel editContextModel = creationData.getEditContextModel();
        String contentType = null;
        if (editContextModel != null) {
            creationId = editContextModel.getCreationId();
        } else {
            creationId = null;
        }
        eventMapBuilderNewBuilder.appendParam("creation_id", creationId);
        EditReportModel editReportModel = creationData.getEditReportModel();
        if (editReportModel != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        eventMapBuilderNewBuilder.appendParam("shoot_way", shootWay);
        EditReportModel editReportModel2 = creationData.getEditReportModel();
        if (editReportModel2 != null) {
            contentSource = editReportModel2.getContentSource();
        } else {
            contentSource = null;
        }
        eventMapBuilderNewBuilder.appendParam("content_source", contentSource);
        EditReportModel editReportModel3 = creationData.getEditReportModel();
        if (editReportModel3 != null) {
            contentType = editReportModel3.getContentType();
        }
        eventMapBuilderNewBuilder.appendParam("content_type", contentType);
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
        EditReportModel editReportModel4 = creationData.getEditReportModel();
        if (editReportModel4 == null || (photoSource = editReportModel4.getPhotoSource()) == null) {
            photoSource = "";
        }
        eventMapBuilderNewBuilder.appendParam("photo_source", photoSource);
        eventMapBuilderNewBuilder.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(creationData));
        return eventMapBuilderNewBuilder;
    }

    public static void LIZ(CreationData model, GenericTemplate genericTemplate) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("failed_aigc_photo_template_toast_show", new ALambdaS482S0200000_9(model, genericTemplate, 46));
    }

    public static void LJIIJ(CreationData model, String enterMethod) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (!CreationReviewerExtKt.LLLZ(model)) {
            return;
        }
        CreativeMonitorExperiment.LJII("enter_template_detail_page", new ALambdaS143S1100000_18(model, enterMethod, 7));
    }

    public static void LJIILJJIL(CreationData model, String str) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("click_cover_editor_tab", new ALambdaS33S2100000_9(model, str, "cover_editor", 5));
    }

    public static void LJIILLIIL(CreationData model, String str) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("click_template_type_tab", new ALambdaS33S2100000_9(model, str, "cover_editor", 6));
    }

    public static void LJJ(String clickArea, String textContent) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(textContent, "textContent");
        CreativeMonitorExperiment.LJII("cover_recommend_text_click", new ALambdaS24S2000000_17(clickArea, textContent, 0));
    }

    public static void LJJIFFI(CreationData model, String coverTemplateId) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(coverTemplateId, "coverTemplateId");
        CreativeMonitorExperiment.LJII("delete_cover_sticker", new ALambdaS142S1100000_17(model, coverTemplateId, 5));
    }

    public static void LJJIII(CreationData model, String coverTemplateId) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(coverTemplateId, "coverTemplateId");
        CreativeMonitorExperiment.LJII("edit_cover_sticker", new ALambdaS142S1100000_17(model, coverTemplateId, 6));
    }

    public static void LJJIIJ(CreationData model, String str) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("edit_cover_text", new ALambdaS33S2100000_9(model, str, "cover_editor", 7));
    }

    public static void LJJIIZ(CreationData model, String tabName) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("enter_cover_template_tab", new ALambdaS38S2100000_17(model, tabName, "click", 0));
    }

    public static void LJJIJ(CreationData creationData, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        CreativeMonitorExperiment.LJII("tool_performance_getimages", new ALambdaS143S1100000_18(from, creationData, 8));
    }

    @Deprecated(message = "不要在迭代了，用 adv_editor_undo_redo_xx 就可以区分体裁。重复上报徒增维护成本")
    public static void LJJIJIIJIL(CreationData model, String action) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(action, "action");
        CreativeMonitorExperiment.LJII("cover_edit_recall", new ALambdaS142S1100000_17(model, action, 7));
    }

    public static void LIZIZ(CreationData creationData, EventMapBuilder eventMapBuilder) {
        int i;
        C711530Roq mediaCount = creationData.getEditorData().getMediaCount();
        Pair pair = new Pair(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        eventMapBuilder.appendParam("creation_id", creationData.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("shoot_way", creationData.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("content_type", CreationReviewerExtKt.LJJIL(creationData));
        eventMapBuilder.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(creationData));
        if (iIntValue + iIntValue2 > 1) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilder.appendParam("is_multi_content", i);
        eventMapBuilder.appendParam("pic_cnt", iIntValue2);
        eventMapBuilder.appendParam("enter_from", "video_edit_page");
        eventMapBuilder.appendParam("is_note", 1);
    }

    public static EventMapBuilder LIZJ(EventMapBuilder eventMapBuilder, InterfaceC744940T3x model) {
        String templateId;
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        String str;
        MvMobModel mvMobModel;
        String fromMVId;
        String string;
        String templateId2;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        if (!model.isFromNotesWithoutSkip()) {
            return eventMapBuilder;
        }
        eventMapBuilder.appendParam("is_note", 1);
        String str2 = "";
        eventMapBuilder.appendParam("prop_req_id", "");
        eventMapBuilder.appendParam("prop_selected_from", "");
        String strOk = model.ok();
        if (strOk == null) {
            strOk = "";
        }
        eventMapBuilder.appendParam("template_recommend_type", strOk);
        eventMapBuilder.appendParam("has_image_template", model.In() ? 1 : 0);
        eventMapBuilder.appendParam("has_pixel_image_template", model.Jm() ? 1 : 0);
        Long lValueOf4 = null;
        if (model.Jm()) {
            String strRn = model.Rn();
            eventMapBuilder.appendParam("is_cutout_template", model.Zm() ? 1 : 0);
            eventMapBuilder.appendParam("is_aigc_photo_template", model.Em() ? 1 : 0);
            if (strRn == null) {
                str = "";
            } else {
                str = strRn;
            }
            eventMapBuilder.appendParam("pic_template_list", str);
            eventMapBuilder.appendParam("has_multi_photo_template", model.gm() ? 1 : 0);
            eventMapBuilder.appendParam("is_pic_template_edit", model.dl());
            eventMapBuilder.appendParam("is_pic_template_sticker_edit", model.up());
            eventMapBuilder.appendParam("is_pic_template_text_edit", model.Xo());
            SlideGenericTemplateModel slideGenericTemplateModelCj = model.cj();
            if (slideGenericTemplateModelCj != null && slideGenericTemplateModelCj.getTemplateId() != null) {
                SlideGenericTemplateModel slideGenericTemplateModelCj2 = model.cj();
                if (slideGenericTemplateModelCj2 != null) {
                    templateId2 = slideGenericTemplateModelCj2.getTemplateId();
                } else {
                    templateId2 = null;
                }
                if (Intrinsics.areEqual(templateId2, model.lk())) {
                    eventMapBuilder.appendParam("photo_template_source", "inspiration_tab");
                }
            }
            SlideGenericTemplateModel slideGenericTemplateModelCj3 = model.cj();
            if (slideGenericTemplateModelCj3 != null && (mvMobModel = slideGenericTemplateModelCj3.getMvMobModel()) != null && (fromMVId = mvMobModel.getFromMVId()) != null && !StringsKt__StringsKt.isBlank(fromMVId)) {
                if (strRn != null) {
                    if (fromMVId != null && (string = StringsKt__StringsKt.trim((CharSequence) fromMVId).toString()) != null) {
                        str2 = string;
                    }
                    if (StringsKt__StringsKt.contains$default((CharSequence) strRn, (CharSequence) str2, false, 2, (Object) null)) {
                        eventMapBuilder.appendParam("is_default_mv", ProfileManager.VERSION);
                    }
                }
                eventMapBuilder.appendParamIfNotNull("from_pic_template_list", fromMVId);
            }
            String strEk = model.ek();
            if (strEk != null && (!StringsKt__StringsKt.isBlank(strEk))) {
                eventMapBuilder.appendParam("is_posterior_upload_type", strEk);
            }
            String strLe = model.Le();
            if (strLe != null) {
                eventMapBuilder.appendParam("plus_icon_type", strLe);
            }
            eventMapBuilder.appendParam("mv_type", "pic_xiangsu_mv");
            eventMapBuilder.appendParamIfNotEmpty("mv_ability", model.Yo());
            eventMapBuilder.appendParamIfNotEmpty("mv_provider", model.Pl());
        } else if (model.nr()) {
            SlideGenericTemplateModel slideGenericTemplateModelCj4 = model.cj();
            if (slideGenericTemplateModelCj4 != null) {
                templateId = slideGenericTemplateModelCj4.getTemplateId();
            } else {
                templateId = null;
            }
            eventMapBuilder.appendParam("prop_list", templateId);
        }
        if (((Boolean) CreateEnableMonitorNoteMemory.LIZ.getValue()).booleanValue()) {
            C699210ROa c699210ROaLIZ = C1269650j2G.LIZ();
            if (c699210ROaLIZ != null) {
                lValueOf = Long.valueOf(c699210ROaLIZ.LIZ);
            } else {
                lValueOf = null;
            }
            eventMapBuilder.appendParam("memory_java_heap", lValueOf);
            if (c699210ROaLIZ != null) {
                lValueOf2 = Long.valueOf(c699210ROaLIZ.LIZIZ);
            } else {
                lValueOf2 = null;
            }
            eventMapBuilder.appendParam("memory_native_heap", lValueOf2);
            if (c699210ROaLIZ != null) {
                lValueOf3 = Long.valueOf(c699210ROaLIZ.LIZJ);
            } else {
                lValueOf3 = null;
            }
            eventMapBuilder.appendParam("memory_graphics_heap", lValueOf3);
            if (c699210ROaLIZ != null) {
                lValueOf4 = Long.valueOf(c699210ROaLIZ.LIZLLL);
            }
            eventMapBuilder.appendParam("memory_total_pss", lValueOf4);
        }
        return eventMapBuilder;
    }

    public static void LJJIIZI(CreationData model, String tabName, String enterTabType) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(enterTabType, "enterTabType");
        CreativeMonitorExperiment.LJII("enter_cover_text_template_tab", new ALambdaS38S2100000_17(model, tabName, enterTabType, 1));
    }

    public static void LJJIL(CreationData model, int i, String str) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("select_recommended_title", new ALambdaS4S2101000_9(model, str, i, "cover_editor", 0));
    }

    public static void LJJJJZ(CreationData model, String str, String str2) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!CreationReviewerExtKt.H(model)) {
            return;
        }
        CreativeMonitorExperiment.LJII("note_image_template_download_and_use_effect_click", new ALambdaS4S2110000_18(model, str, str2, true, 0));
    }

    public static void LJJJJL(NoteStage stage, final boolean z, final int i) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        int i2 = C0U64.LIZ[stage.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            C0U62 c0u62 = LIZ;
                            if (c0u62.LIZLLL != null) {
                                c0u62.LJ = Long.valueOf(System.currentTimeMillis());
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                Long l = c0u62.LIZLLL;
                                Intrinsics.checkNotNull(l);
                                c0u62.LJIIIZ = jCurrentTimeMillis - l.longValue();
                            }
                            CreativeMonitorExperiment.LJII("tool_performance_pixel_image_template_stage_time", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.note.NoteMobUtils$mobImageTemplateStageTimeInEditPage$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                                    C0U62 c0u622 = NoteMobUtils.LIZ;
                                    creativeMobEvent.appendParam("enter_edit_page_duration", c0u622.LJI);
                                    creativeMobEvent.appendParam("edit_page_first_frame_duration", c0u622.LJII);
                                    creativeMobEvent.appendParam("start_load_template_list_duration", c0u622.LJIIIIZZ);
                                    creativeMobEvent.appendParam("load_template_list_success_duration", c0u622.LJIIIZ);
                                    creativeMobEvent.appendParam("total_duration", c0u622.LJI + c0u622.LJII + c0u622.LJIIIIZZ + c0u622.LJIIIZ);
                                    creativeMobEvent.appendParam("success", z ? 1 : 0);
                                    creativeMobEvent.appendParam("count", i);
                                    creativeMobEvent.appendParam("is_pixel_template", 1);
                                    return Unit.INSTANCE;
                                }
                            });
                            c0u62.LIZ();
                            return;
                        }
                        return;
                    }
                    C0U62 c0u622 = LIZ;
                    if (c0u622.LIZJ == null) {
                        return;
                    }
                    c0u622.LIZLLL = Long.valueOf(System.currentTimeMillis());
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    Long l2 = c0u622.LIZJ;
                    Intrinsics.checkNotNull(l2);
                    c0u622.LJIIIIZZ = jCurrentTimeMillis2 - l2.longValue();
                    return;
                }
                C0U62 c0u623 = LIZ;
                if (c0u623.LIZIZ == null) {
                    return;
                }
                c0u623.LIZJ = Long.valueOf(System.currentTimeMillis());
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                Long l3 = c0u623.LIZIZ;
                Intrinsics.checkNotNull(l3);
                c0u623.LJII = jCurrentTimeMillis3 - l3.longValue();
                return;
            }
            C0U62 c0u624 = LIZ;
            if (c0u624.LIZ == null) {
                return;
            }
            c0u624.LIZIZ = Long.valueOf(System.currentTimeMillis());
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            Long l4 = c0u624.LIZ;
            Intrinsics.checkNotNull(l4);
            c0u624.LJI = jCurrentTimeMillis4 - l4.longValue();
            return;
        }
        C0U62 c0u625 = LIZ;
        c0u625.LIZ();
        c0u625.LIZ = Long.valueOf(System.currentTimeMillis());
    }

    public static void LJJJJLI(NoteStage stage, final String str, Integer num) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        int i = C0U64.LIZ[stage.ordinal()];
        int iIntValue = 0;
        if (i != 4) {
            if (i != 5 || str == null) {
                return;
            }
            C0U62 c0u62 = LIZ;
            Triple<Long, Long, Integer> triple = c0u62.LJIIJ.get(str);
            if (triple == null || triple.getSecond().longValue() > 0) {
                return;
            }
            long jLongValue = triple.getFirst().longValue();
            long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
            Map<String, Triple<Long, Long, Integer>> map = c0u62.LJIIJ;
            Long lValueOf = Long.valueOf(jLongValue);
            Long lValueOf2 = Long.valueOf(jCurrentTimeMillis);
            if (num != null) {
                iIntValue = num.intValue();
            }
            map.put(str, new Triple<>(lValueOf, lValueOf2, Integer.valueOf(iIntValue)));
            final Triple<Long, Long, Integer> triple2 = c0u62.LJIIJ.get(str);
            if (triple2 != null) {
                final boolean z = true;
                CreativeMonitorExperiment.LJII("tool_performance_pixel_image_template_stage_time_in_panel", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.note.NoteMobUtils$mobImageTemplateStageTimeInPanelPage$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                        int i2;
                        EventMapBuilder creativeMobEvent = eventMapBuilder;
                        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                        creativeMobEvent.appendParam("template_panel_tab_name", str);
                        creativeMobEvent.appendParam("template_panel_load_duration", triple2.getSecond().longValue());
                        if (triple2.getThird().intValue() > 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        creativeMobEvent.appendParam("success", i2);
                        creativeMobEvent.appendParam("count", triple2.getThird().intValue());
                        creativeMobEvent.appendParam("is_pixel_template", z ? 1 : 0);
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            return;
        }
        if (str == null) {
            return;
        }
        C0U62 c0u622 = LIZ;
        if (c0u622.LJIIJ.get(str) != null) {
            return;
        }
        c0u622.LJIIJ.put(str, new Triple<>(Long.valueOf(System.currentTimeMillis()), 0L, 0));
    }

    public static void LJ(CreationData model, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (CreationReviewerExtKt.LLLZ(model)) {
            CreativeMonitorExperiment.LJII("click_multi_photo_temp_change", new ALambdaS1S5100000_18(model, "template_detail_page", str, str3, str2, null, 1));
        }
    }

    public static void LJIIZILJ(boolean z, String str, String str2, TrackingContext trackingContext) {
        CreativeMonitorExperiment.LJFF("click_text_font_entrance", trackingContext, new ALambdaS0S3010000_4("cover_editor", z, str, str2, 0));
    }

    public static void LJIJ(boolean z, String str, String str2, TrackingContext trackingContext) {
        CreativeMonitorExperiment.LJFF("click_text_style_entrance", trackingContext, new ALambdaS0S3010000_4("cover_editor", z, str, str2, 1));
    }

    public static void LJIJI(boolean z, String str, String str2, TrackingContext trackingContext) {
        CreativeMonitorExperiment.LJFF("click_text_template", trackingContext, new ALambdaS0S3010000_4("cover_editor", z, str, str2, 2));
    }

    public static void LJIJJ(boolean z, String str, String str2, TrackingContext trackingContext) {
        CreativeMonitorExperiment.LJFF("click_text_template_entrance", trackingContext, new ALambdaS0S3010000_4("cover_editor", z, str, str2, 3));
    }

    public static void LJIJJLI(final CreationData model, final String str, final String str2, final String str3) {
        final String str4 = "cover_editor";
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("complete_cover_text", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.note.NoteMobUtils$mobCompleteCoverText$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("is_note", CreationReviewerExtKt.LLLZ(model) ? 1 : 0);
                creativeMobEvent.appendParam("text_id", str);
                String str5 = str4;
                if (str5 == null) {
                    str5 = "video_edit_page";
                }
                creativeMobEvent.appendParam("enter_from", str5);
                creativeMobEvent.appendParam("shoot_way", model.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(model));
                creativeMobEvent.appendParam("title_before", str2);
                creativeMobEvent.appendParam("title_after", str3);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJI(final CreationData model, final String tabName, final String templateId, final int i) {
        final String str = "click";
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        CreativeMonitorExperiment.LJII("cover_template_show", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.note.NoteMobUtils$mobCoverTemplateShowForVideo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                EventMapBuilder eventMapBuilderLJIIIIZZ = NoteMobUtils.LJIIIIZZ(model);
                eventMapBuilderLJIIIIZZ.appendParam("tab_name", tabName);
                eventMapBuilderLJIIIIZZ.appendParam("enter_tab_type", str);
                eventMapBuilderLJIIIIZZ.appendParam("template_id", templateId);
                eventMapBuilderLJIIIIZZ.appendParam("line_num", i);
                creativeMobEvent.appendParam(eventMapBuilderLJIIIIZZ.builder());
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJIJL(CreationData model, String templateID, String tabName, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(templateID, "templateID");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("select_cover_template", new ALambdaS3S2110000_17(model, templateID, tabName, z, 3));
    }

    public static void LJJJJI(CreationData model, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("single_template_show", new ALambdaS0S4100000_9(model, "cover_editor", str, str2, str3, 0));
    }

    public static void LJJJLIIL(CreationData model, String str, String str2, long j) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!CreationReviewerExtKt.H(model)) {
            return;
        }
        CreativeMonitorExperiment.LJII("note_image_template_download_and_use_effect_success", new ALambdaS2S2110100_18(model, str, str2, j, true, 0));
    }

    public static void LJJJLZIJ(CreationData model, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!CreationReviewerExtKt.LLLZ(model)) {
            return;
        }
        CreativeMonitorExperiment.LJII("photo_template_loading_toast_show", new ALambdaS8S3100000_9(model, str, str3, str2, 1));
    }

    public static void LJJII(CreationData model, String textTemplateId, String coverTemplateId, String title) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(textTemplateId, "textTemplateId");
        Intrinsics.checkNotNullParameter(coverTemplateId, "coverTemplateId");
        Intrinsics.checkNotNullParameter(title, "title");
        final EventMapBuilder eventMapBuilderLJIIIIZZ = LJIIIIZZ(model);
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderLJIIIIZZ, "createBaseParams(...)");
        eventMapBuilderLJIIIIZZ.appendParam(MiPushMessage.KEY_TITLE, title);
        C0T70.LIZIZ(eventMapBuilderLJIIIIZZ, "text_template_id", textTemplateId, StringExtKt.isNotNullOrEmpty(textTemplateId));
        C0T70.LIZIZ(eventMapBuilderLJIIIIZZ, "cover_template_id", coverTemplateId, StringExtKt.isNotNullOrEmpty(coverTemplateId));
        CreativeMonitorExperiment.LJII("delete_cover_text", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.note.NoteMobUtils$mobDeleteTextTemplateElement$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilderLJIIIIZZ.builder());
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJIIJZLJL(CreationData model, String textTemplateId, String coverTemplateId, String titleSource) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(textTemplateId, "textTemplateId");
        Intrinsics.checkNotNullParameter(coverTemplateId, "coverTemplateId");
        Intrinsics.checkNotNullParameter(titleSource, "titleSource");
        final EventMapBuilder eventMapBuilderLJIIIIZZ = LJIIIIZZ(model);
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderLJIIIIZZ, "createBaseParams(...)");
        eventMapBuilderLJIIIIZZ.appendParam("title_source", titleSource);
        C0T70.LIZIZ(eventMapBuilderLJIIIIZZ, "text_template_id", textTemplateId, StringExtKt.isNotNullOrEmpty(textTemplateId));
        C0T70.LIZIZ(eventMapBuilderLJIIIIZZ, "cover_template_id", coverTemplateId, StringExtKt.isNotNullOrEmpty(coverTemplateId));
        CreativeMonitorExperiment.LJII("edit_cover_text", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.note.NoteMobUtils$mobEditTextElement$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilderLJIIIIZZ.builder());
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJJJ(CreationData model, String effectId, String tabName, String title) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(title, "title");
        CreativeMonitorExperiment.LJII("select_cover_text_template", new ALambdaS11S3100000_17(model, effectId, tabName, title, 0));
    }

    public static void LJIIIZ(final C733190Sig slot, final boolean z, final boolean z2, final boolean z3, final boolean z4) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        CreativeMonitorExperiment.LJII("zoom_photo", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.note.NoteMobUtils$doSlotGestureMob$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String shootWay;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                StickerMobParams stickerMobParams = slot.i;
                String contentType = null;
                if (stickerMobParams != null) {
                    shootWay = stickerMobParams.getShootWay();
                } else {
                    shootWay = null;
                }
                creativeMobEvent.appendParam("shoot_way", shootWay);
                StickerMobParams stickerMobParams2 = slot.i;
                if (stickerMobParams2 != null) {
                    contentType = stickerMobParams2.getContentType();
                }
                creativeMobEvent.appendParam("content_type", contentType);
                creativeMobEvent.appendParam("has_multi_photo_template", slot.W ? 1 : 0);
                creativeMobEvent.appendParam("move", z ? 1 : 0);
                creativeMobEvent.appendParam("zoom_in", z2 ? 1 : 0);
                creativeMobEvent.appendParam("zoom_out", z3 ? 1 : 0);
                creativeMobEvent.appendParam("phone_rotate_status", z4 ? 1 : 0);
                creativeMobEvent.appendParam("is_aigc_photo_template", slot.L.LIZIZ.isAigcSlot() ? 1 : 0);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJIZ(final boolean z, final int i, final String str, final String str2, TrackingContext trackingContext) {
        final String str3 = "cover_editor";
        CreativeMonitorExperiment.LJFF("select_text_color", trackingContext, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.note.NoteMobUtils$mobSelectTextColor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                String str4 = str3;
                if (str4 == null) {
                    str4 = "video_edit_page";
                }
                creativeMobEvent.appendParam("enter_from", str4);
                creativeMobEvent.appendParam("is_note", z ? 1 : 0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(Integer.toHexString(i));
                creativeMobEvent.appendParam("color", StringBuilderCache.release(sb));
                creativeMobEvent.appendParam("shoot_way", str);
                creativeMobEvent.appendParam("content_type", str2);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJIJLIJ(final CreationData model, final String str, final String str2, final String str3, final String str4) {
        final String str5 = "cover_editor";
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("select_cover_text_type", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.note.NoteMobUtils$mobSelectCoverTextType$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                String str6 = str;
                String str7 = "";
                if (str6 == null) {
                    str6 = "";
                }
                creativeMobEvent.appendParam("text_id", str6);
                String str8 = str2;
                if (str8 != null) {
                    str7 = str8;
                }
                creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, str7);
                String str9 = str5;
                if (str9 == null) {
                    str9 = "video_edit_page";
                }
                creativeMobEvent.appendParam("enter_from", str9);
                creativeMobEvent.appendParam("shoot_way", str3);
                creativeMobEvent.appendParam("content_type", str4);
                creativeMobEvent.appendParam("is_note", CreationReviewerExtKt.LLLZ(model) ? 1 : 0);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJJ(boolean z, String str, String str2, String font, TrackingContext trackingContext) {
        Intrinsics.checkNotNullParameter(font, "font");
        CreativeMonitorExperiment.LJFF("select_text_font", trackingContext, new ALambdaS0S4010000_9("cover_editor", z, str, str2, font, 0));
    }

    public static void LJJJIL(boolean z, String str, String str2, String str3, TrackingContext trackingContext) {
        CreativeMonitorExperiment.LJFF("select_text_style", trackingContext, new ALambdaS0S4010000_9("cover_editor", z, str, str2, str3, 1));
    }

    public static void LJJJJJ(CreationData model, String effectId, long j, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        CreativeMonitorExperiment.LJII("video_cover_sticker_time", new ALambdaS1S1110200_17(model, effectId, j, j2, z, 0));
    }

    public static void LJJJI(final boolean z, int i, final String str, final String str2, TrackingContext trackingContext) {
        final String str3 = "cover_editor";
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "center";
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    objectRef.element = "right";
                }
            } else {
                objectRef.element = "center";
            }
        } else {
            objectRef.element = "left";
        }
        CreativeMonitorExperiment.LJFF("select_text_paragraph", trackingContext, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.note.NoteMobUtils$mobSelectTextParagraph$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                String str4 = str3;
                if (str4 == null) {
                    str4 = "video_edit_page";
                }
                creativeMobEvent.appendParam("enter_from", str4);
                creativeMobEvent.appendParam("is_note", z ? 1 : 0);
                creativeMobEvent.appendParam("paragraph_style", objectRef.element);
                creativeMobEvent.appendParam("shoot_way", str);
                creativeMobEvent.appendParam("content_type", str2);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJLIIIIJ(CreationData model, String btnType, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(btnType, "btnType");
        if (!CreationReviewerExtKt.LLLZ(model)) {
            return;
        }
        CreativeMonitorExperiment.LJII("template_cancle_pop_confirm", new ALambdaS1S4100000_18(model, str, str3, str2, btnType, 0));
    }

    public static void LIZLLL(CreationData model, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!CreationReviewerExtKt.LLLZ(model)) {
            return;
        }
        CreativeMonitorExperiment.LJII("cancel_template_material", new ALambdaS1S5100000_18(model, str, str3, str2, str4, str5, 0));
    }

    public static void LJFF(final CreationData model, final String str, final String str2, final String str3, final Boolean bool, final boolean z) {
        final boolean z2 = true;
        Intrinsics.checkNotNullParameter(model, "model");
        if (!CreationReviewerExtKt.LLLZ(model)) {
            return;
        }
        CreativeMonitorExperiment.LJII("click_template_apply_all", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.note.NoteMobUtils$clickTemplateApplyAll$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                NoteMobUtils.LIZIZ(model, creativeMobEvent);
                creativeMobEvent.appendParam("is_note", 1);
                String str4 = str;
                String str5 = "";
                if (str4 == null) {
                    str4 = "";
                }
                creativeMobEvent.appendParam("template_id", str4);
                String str6 = str3;
                if (str6 == null) {
                    str6 = "";
                }
                creativeMobEvent.appendParam("template_name", str6);
                String str7 = str2;
                if (str7 != null) {
                    str5 = str7;
                }
                creativeMobEvent.appendParam("template_type", str5);
                creativeMobEvent.appendParam("recommend_type", Intrinsics.areEqual(bool, Boolean.TRUE) ? 1 : 0);
                creativeMobEvent.appendParam("is_pixel_template", z ? 1 : 0);
                creativeMobEvent.appendParam("is_pixel_generate", z2 ? 1 : 0);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJJJZI(final CreationData model, final String str, final int i, final String str2, final String str3, final long j) {
        final boolean z = true;
        Intrinsics.checkNotNullParameter(model, "model");
        if (!CreationReviewerExtKt.H(model)) {
            return;
        }
        CreativeMonitorExperiment.LJII("note_image_template_download_and_use_effect_fail", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.note.NoteMobUtils$noteDownloadFail$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                NoteMobUtils.LIZIZ(model, creativeMobEvent);
                String str4 = str3;
                String str5 = "";
                if (str4 == null) {
                    str4 = "";
                }
                creativeMobEvent.appendParam("error_msg", str4);
                creativeMobEvent.appendParam("error_code", i);
                String str6 = str;
                if (str6 == null) {
                    str6 = "";
                }
                creativeMobEvent.appendParam("name", str6);
                String str7 = str2;
                if (str7 != null) {
                    str5 = str7;
                }
                creativeMobEvent.appendParam("effect_id", str5);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("is_pixel_template", z ? 1 : 0);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIILL(final CreationData model, final String str, final String str2, final String itemId, final int i, final boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        final CoverEventInfo coverDiagnosisEvent = VideoCoverChooseImpl.LIZ().getCoverDiagnosisEvent(itemId);
        CreativeMonitorExperiment.LJII("enter_cover_edit_tab", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.note.NoteMobUtils$mobClickCoverEditorTabForVideo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str3;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                EventMapBuilder eventMapBuilderLJIIIIZZ = NoteMobUtils.LJIIIIZZ(model);
                String str4 = str2;
                if (str4 == null) {
                    str4 = "";
                }
                eventMapBuilderLJIIIIZZ.appendParam("tab_name", str4);
                eventMapBuilderLJIIIIZZ.appendParam("enter_from", str);
                eventMapBuilderLJIIIIZZ.appendParam("is_from_after_pub_detect", i);
                if (z) {
                    str3 = "after_pub";
                } else {
                    str3 = "before_pub";
                }
                eventMapBuilderLJIIIIZZ.appendParam("occur_stage", str3);
                eventMapBuilderLJIIIIZZ.appendParam("item_id", itemId);
                CoverEventInfo coverEventInfo = coverDiagnosisEvent;
                if (coverEventInfo != null) {
                    eventMapBuilderLJIIIIZZ.appendParam("detect_result", coverEventInfo.getDetectResult());
                    eventMapBuilderLJIIIIZZ.appendParam("low_quality_num", coverEventInfo.getLowQualityNum());
                    eventMapBuilderLJIIIIZZ.appendParam("low_quality_detail", coverEventInfo.getLowQualityDetail());
                }
                creativeMobEvent.appendParam(eventMapBuilderLJIIIIZZ.builder());
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJJLL(final CreationData model, final String str, final String str2, final String str3, final String status, final long j) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(status, "status");
        if (!CreationReviewerExtKt.LLLZ(model)) {
            return;
        }
        CreativeMonitorExperiment.LJII("photo_template_loading_finish", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.note.NoteMobUtils$photoTemplateLoadingFinish$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                C711530Roq mediaCount = model.getEditorData().getMediaCount();
                Pair pair = new Pair(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
                int iIntValue = ((Number) pair.getFirst()).intValue();
                int iIntValue2 = ((Number) pair.getSecond()).intValue();
                creativeMobEvent.appendParam("shoot_way", model.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(model));
                creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(model));
                int i = 1;
                if (iIntValue + iIntValue2 <= 1) {
                    i = 0;
                }
                creativeMobEvent.appendParam("is_multi_content", i);
                String str4 = str;
                String str5 = "";
                if (str4 == null) {
                    str4 = "";
                }
                creativeMobEvent.appendParam("template_id", str4);
                String str6 = str3;
                if (str6 == null) {
                    str6 = "";
                }
                creativeMobEvent.appendParam("template_name", str6);
                String str7 = str2;
                if (str7 != null) {
                    str5 = str7;
                }
                creativeMobEvent.appendParam("template_type", str5);
                creativeMobEvent.appendParam("type", "cutout_template");
                creativeMobEvent.appendParam("status", status);
                creativeMobEvent.appendParam("duration", j);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIIL(CreationData model, String textTemplateId, String coverTemplateId, String title, String titleID, String titleSource) {
        String str;
        AISearchCoverModel aiSearchCoverModel;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(textTemplateId, "textTemplateId");
        Intrinsics.checkNotNullParameter(coverTemplateId, "coverTemplateId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titleID, "titleID");
        Intrinsics.checkNotNullParameter(titleSource, "titleSource");
        final EventMapBuilder eventMapBuilderLJIIIIZZ = LJIIIIZZ(model);
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderLJIIIIZZ, "createBaseParams(...)");
        eventMapBuilderLJIIIIZZ.appendParam("title_id", titleID);
        eventMapBuilderLJIIIIZZ.appendParam("title_source", titleSource);
        eventMapBuilderLJIIIIZZ.appendParam(MiPushMessage.KEY_TITLE, title);
        C0T70.LIZIZ(eventMapBuilderLJIIIIZZ, "text_template_id", textTemplateId, StringExtKt.isNotNullOrEmpty(textTemplateId));
        C0T70.LIZIZ(eventMapBuilderLJIIIIZZ, "cover_template_id", coverTemplateId, StringExtKt.isNotNullOrEmpty(coverTemplateId));
        CoverImgModel coverImgModel = model.getPublishModel().getCoverImgModel();
        if (coverImgModel != null && (aiSearchCoverModel = coverImgModel.getAiSearchCoverModel()) != null && Intrinsics.areEqual(aiSearchCoverModel.getHasAllResources(), Boolean.TRUE)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderLJIIIIZZ.appendParam("is_ai_cover", str);
        CreativeMonitorExperiment.LJII("add_cover_text", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.note.NoteMobUtils$mobAddText$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilderLJIIIIZZ.builder());
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJLI(CreationData model, String scene, String str, String str2, String str3, Boolean bool, GenericTemplate genericTemplate) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!CreationReviewerExtKt.LLLZ(model)) {
            return;
        }
        CreativeMonitorExperiment.LJII("single_template_show", new ALambdaS1S4300000_18(model, scene, str, str3, str2, bool, genericTemplate, 0));
    }

    public static void LJJJJLL(TemplateStage stage, final String str, boolean z, int i, boolean z2, boolean z3, String str2, int i2) {
        long jCurrentTimeMillis;
        Long l;
        Long l2;
        Long l3;
        Long l4;
        C0U63 c0u63;
        final String str3 = str2;
        final boolean z4 = z3;
        final boolean z5 = z2;
        final int i3 = i;
        boolean z6 = z;
        if ((i2 & 4) != 0) {
            z6 = false;
        }
        if ((i2 & 8) != 0) {
            i3 = -1;
        }
        if ((i2 & 16) != 0) {
            z5 = false;
        }
        if ((i2 & 64) != 0) {
            z4 = false;
        }
        if ((i2 & 128) != 0) {
            str3 = null;
        }
        if ((i2 & 256) != 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        Intrinsics.checkNotNullParameter(stage, "stage");
        switch (C0U64.LIZIZ[stage.ordinal()]) {
            case 1:
                if (str != null) {
                    C0U62 c0u62 = LIZ;
                    C0U63 c0u632 = c0u62.LJIIJJI.get(str);
                    if (c0u632 == null) {
                        c0u632 = new C0U63(null, 16383);
                        c0u632.LJIIL = z6;
                    }
                    c0u632.LJIIJJI = false;
                    c0u632.LJIIJ = Long.valueOf(System.currentTimeMillis());
                    c0u62.LJIIJJI.put(str, c0u632);
                    break;
                }
                break;
            case 2:
                if (str != null && (c0u63 = LIZ.LJIIJJI.get(str)) != null) {
                    if (c0u63.LJFF != null) {
                        c0u63.LJFF = null;
                    } else if (c0u63 == null) {
                    }
                    if (c0u63.LJII != null) {
                        c0u63.LJII = null;
                    } else if (c0u63 == null) {
                    }
                    c0u63.LJIIJJI = true;
                    break;
                }
                break;
            case 3:
                if (str != null) {
                    C0U62 c0u622 = LIZ;
                    if (c0u622.LJIIJJI.get(str) == null) {
                        C0U63 c0u633 = new C0U63(Long.valueOf(System.currentTimeMillis()), 16382);
                        c0u633.LJIIL = z6;
                        c0u622.LJIIJJI.put(str, c0u633);
                        break;
                    }
                }
                break;
            case 4:
                if (str != null) {
                    C0U62 c0u623 = LIZ;
                    C0U63 c0u634 = c0u623.LJIIJJI.get(str);
                    if (c0u634 != null && (l4 = c0u634.LIZ) != null) {
                        l4.longValue();
                        if (c0u634.LIZIZ <= 0) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            Long l5 = c0u634.LIZ;
                            Intrinsics.checkNotNull(l5);
                            c0u634.LIZIZ = jCurrentTimeMillis2 - l5.longValue();
                            c0u623.LJIIJJI.put(str, c0u634);
                            C0U63 c0u635 = c0u623.LJIIJJI.get(str);
                            if (c0u635 != null) {
                                CreativeMonitorExperiment.LJII("tool_performance_pixel_image_template_cover_time", new ALambdaS16S1110000_18(str, c0u635, z5, 1));
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                if (str != null) {
                    C0U62 c0u624 = LIZ;
                    C0U63 c0u636 = c0u624.LJIIJJI.get(str);
                    if (c0u636 == null || c0u636.LIZJ != null) {
                        if (z4) {
                            c0u636 = new C0U63(null, 16383);
                            c0u636.LJIIL = z6;
                            c0u636.LJIILIIL = true;
                        }
                    }
                    c0u636.LIZJ = Long.valueOf(System.currentTimeMillis());
                    c0u624.LJIIJJI.put(str, c0u636);
                    break;
                }
                break;
            case 6:
                if (str != null) {
                    C0U62 c0u625 = LIZ;
                    C0U63 c0u637 = c0u625.LJIIJJI.get(str);
                    if (c0u637 != null && (l3 = c0u637.LIZJ) != null) {
                        l3.longValue();
                        Long l6 = c0u637.LIZJ;
                        Intrinsics.checkNotNull(l6);
                        c0u637.LIZLLL = jCurrentTimeMillis - l6.longValue();
                        c0u625.LJIIJJI.put(str, c0u637);
                        final C0U63 c0u638 = c0u625.LJIIJJI.get(str);
                        if (c0u638 != null) {
                            CreativeMonitorExperiment.LJII("tool_performance_pixel_image_template_download_time", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.note.NoteMobUtils$mobDownload$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                                    String str4 = str;
                                    String str5 = "";
                                    if (str4 == null) {
                                        str4 = "";
                                    }
                                    creativeMobEvent.appendParam("template_id", str4);
                                    String str6 = str3;
                                    if (str6 != null) {
                                        str5 = str6;
                                    }
                                    creativeMobEvent.appendParam("template_name", str5);
                                    creativeMobEvent.appendParam("duration", c0u638.LIZLLL);
                                    creativeMobEvent.appendParam("success", z5 ? 1 : 0);
                                    creativeMobEvent.appendParam("hitCache", i3);
                                    creativeMobEvent.appendParam("is_pixel_template", c0u638.LJIIL ? 1 : 0);
                                    creativeMobEvent.appendParam("is_prefetch", z4 ? 1 : 0);
                                    return Unit.INSTANCE;
                                }
                            });
                            break;
                        }
                    }
                }
                break;
            case 7:
                if (str != null) {
                    C0U62 c0u626 = LIZ;
                    C0U63 c0u639 = c0u626.LJIIJJI.get(str);
                    if (c0u639 != null) {
                        c0u639.LJII = Long.valueOf(System.currentTimeMillis());
                        c0u626.LJIIJJI.put(str, c0u639);
                        break;
                    }
                }
                break;
            case 8:
                if (str != null) {
                    C0U62 c0u627 = LIZ;
                    C0U63 c0u6310 = c0u627.LJIIJJI.get(str);
                    if (c0u6310 != null && (l2 = c0u6310.LJII) != null) {
                        l2.longValue();
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        Long l7 = c0u6310.LJII;
                        Intrinsics.checkNotNull(l7);
                        c0u6310.LJIIIIZZ = jCurrentTimeMillis3 - l7.longValue();
                        c0u627.LJIIJJI.put(str, c0u6310);
                        C0U63 c0u6311 = c0u627.LJIIJJI.get(str);
                        if (c0u6311 != null) {
                            CreativeMonitorExperiment.LJII("tool_performance_pixel_image_template_preprocess_time", new ALambdaS16S1110000_18(str, c0u6311, z5, 2));
                            break;
                        }
                    }
                }
                break;
            case 9:
                if (str != null) {
                    C0U62 c0u628 = LIZ;
                    C0U63 c0u6312 = c0u628.LJIIJJI.get(str);
                    if (c0u6312 != null) {
                        c0u6312.LJFF = Long.valueOf(System.currentTimeMillis());
                        c0u628.LJIIJJI.put(str, c0u6312);
                        break;
                    }
                }
                break;
            case 10:
                if (str != null) {
                    C0U62 c0u629 = LIZ;
                    C0U63 c0u6313 = c0u629.LJIIJJI.get(str);
                    if (c0u6313 != null && (l = c0u6313.LJFF) != null) {
                        l.longValue();
                        long jCurrentTimeMillis4 = System.currentTimeMillis();
                        Long l8 = c0u6313.LJFF;
                        Intrinsics.checkNotNull(l8);
                        c0u6313.LJI = jCurrentTimeMillis4 - l8.longValue();
                        c0u629.LJIIJJI.put(str, c0u6313);
                        C0U63 c0u6314 = c0u629.LJIIJJI.get(str);
                        if (c0u6314 != null && !c0u6314.LJIIJJI) {
                            CreativeMonitorExperiment.LJII("tool_performance_pixel_image_template_apply_time", new ALambdaS16S1110000_18(str, c0u6314, z5, 0));
                            break;
                        }
                    }
                }
                break;
        }
    }

    public static void LJJJZ(final CreationData model, final String str, final String str2, final String str3, final String str4, final String templateEdits, final String templateStickerEdits, final String templateTextStickerEdits, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(templateEdits, "templateEdits");
        Intrinsics.checkNotNullParameter(templateStickerEdits, "templateStickerEdits");
        Intrinsics.checkNotNullParameter(templateTextStickerEdits, "templateTextStickerEdits");
        if (!CreationReviewerExtKt.LLLZ(model)) {
            return;
        }
        CreativeMonitorExperiment.LJII("save_template_material", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.note.NoteMobUtils$saveTemplateMaterial$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                NoteMobUtils.LIZIZ(model, creativeMobEvent);
                creativeMobEvent.appendParam("is_note", 1);
                String str5 = str;
                String str6 = "";
                if (str5 == null) {
                    str5 = "";
                }
                creativeMobEvent.appendParam("template_id", str5);
                String str7 = str3;
                if (str7 == null) {
                    str7 = "";
                }
                creativeMobEvent.appendParam("template_name", str7);
                String str8 = str2;
                if (str8 == null) {
                    str8 = "";
                }
                creativeMobEvent.appendParam("template_type", str8);
                String str9 = str4;
                if (str9 != null) {
                    str6 = str9;
                }
                creativeMobEvent.appendParam("template_recommend_type", str6);
                creativeMobEvent.appendParam("is_pic_template_edit", templateEdits);
                creativeMobEvent.appendParam("is_pic_template_sticker_edit", templateStickerEdits);
                creativeMobEvent.appendParam("is_pic_template_text_edit", templateTextStickerEdits);
                creativeMobEvent.appendParam("is_cutout_template", z ? 1 : 0);
                creativeMobEvent.appendParam("is_aigc_photo_template", z2 ? 1 : 0);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIL(CreationData model, int i, int i2, String titleSource, String str, String str2, String str3, String str4, String textTemplateId, String coverTemplateId) {
        boolean z;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(titleSource, "titleSource");
        Intrinsics.checkNotNullParameter(textTemplateId, "textTemplateId");
        Intrinsics.checkNotNullParameter(coverTemplateId, "coverTemplateId");
        final EventMapBuilder eventMapBuilderLJIIIIZZ = LJIIIIZZ(model);
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderLJIIIIZZ, "createBaseParams(...)");
        eventMapBuilderLJIIIIZZ.appendParam("title_before", str);
        eventMapBuilderLJIIIIZZ.appendParam("title_after", str2);
        eventMapBuilderLJIIIIZZ.appendParam("text_color", LJIIJJI(i));
        eventMapBuilderLJIIIIZZ.appendParam("text_style", i2);
        eventMapBuilderLJIIIIZZ.appendParam("is_rec_title_before", Boolean.valueOf(Intrinsics.areEqual(titleSource, "recommend")));
        boolean z2 = false;
        if (str3 != null && str3.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        C0T70.LIZIZ(eventMapBuilderLJIIIIZZ, "font_name", str3, !z);
        if (str4 == null || str4.length() == 0) {
            z2 = true;
        }
        C0T70.LIZIZ(eventMapBuilderLJIIIIZZ, "font_id", str4, !z2);
        C0T70.LIZIZ(eventMapBuilderLJIIIIZZ, "text_template_id", textTemplateId, StringExtKt.isNotNullOrEmpty(textTemplateId));
        C0T70.LIZIZ(eventMapBuilderLJIIIIZZ, "cover_template_id", coverTemplateId, StringExtKt.isNotNullOrEmpty(coverTemplateId));
        CreativeMonitorExperiment.LJII("complete_cover_text", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.note.NoteMobUtils$mobCompleteVideoCoverText$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilderLJIIIIZZ.builder());
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJI(final CreationData model, final String scene, final String str, final String str2, final String str3, Boolean bool, final boolean z, final boolean z2, boolean z3, String str4, int i) {
        final Boolean bool2 = bool;
        final boolean z4 = z3;
        final String str5 = str4;
        if ((i & 32) != 0) {
            bool2 = Boolean.FALSE;
        }
        if ((i & 256) != 0) {
            z4 = false;
        }
        if ((i & 512) != 0) {
            str5 = null;
        }
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(scene, "scene");
        CreativeMonitorExperiment.LJII("click_template_cancel", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.note.NoteMobUtils$clickTemplateCancel$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                NoteMobUtils.LIZIZ(model, creativeMobEvent);
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, scene);
                String str6 = str;
                String str7 = "";
                if (str6 == null) {
                    str6 = "";
                }
                creativeMobEvent.appendParam("template_id", str6);
                String str8 = str3;
                if (str8 == null) {
                    str8 = "";
                }
                creativeMobEvent.appendParam("template_name", str8);
                String str9 = str2;
                if (str9 != null) {
                    str7 = str9;
                }
                creativeMobEvent.appendParam("template_type", str7);
                creativeMobEvent.appendParam("recommend_type", Intrinsics.areEqual(bool2, Boolean.TRUE) ? 1 : 0);
                creativeMobEvent.appendParam("is_pixel_template", z ? 1 : 0);
                creativeMobEvent.appendParam("is_pixel_generate", z2 ? 1 : 0);
                String str10 = str5;
                if (str10 == null) {
                    str10 = "video_edit_page";
                }
                creativeMobEvent.appendParam("enter_from", str10);
                creativeMobEvent.appendParam("is_note", CreationReviewerExtKt.LLLZ(model) ? 1 : 0);
                creativeMobEvent.appendParam("is_cutout_template", z4 ? 1 : 0);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJL(final CreationData model, final String scene, final String str, final String str2, final String str3, Boolean bool, final boolean z, final boolean z2, String str4, GenericTemplate genericTemplate, int i) {
        final Boolean bool2 = bool;
        final String str5 = str4;
        final String str6 = "click";
        if ((i & 64) != 0) {
            bool2 = Boolean.FALSE;
        }
        final GenericTemplate genericTemplate2 = null;
        if ((i & 512) != 0) {
            str5 = null;
        }
        if ((i & 1024) == 0) {
            genericTemplate2 = genericTemplate;
        }
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(scene, "scene");
        CreativeMonitorExperiment.LJII("select_template", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.note.NoteMobUtils$selectTemplate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int i2;
                int i3;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                NoteMobUtils.LIZIZ(model, creativeMobEvent);
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, scene);
                creativeMobEvent.appendParam("is_note", CreationReviewerExtKt.LLLZ(model) ? 1 : 0);
                creativeMobEvent.appendParam("enter_method", str6);
                String str7 = str;
                String str8 = "";
                if (str7 == null) {
                    str7 = "";
                }
                creativeMobEvent.appendParam("template_id", str7);
                String str9 = str3;
                if (str9 == null) {
                    str9 = "";
                }
                creativeMobEvent.appendParam("template_name", str9);
                String str10 = str2;
                if (str10 != null) {
                    str8 = str10;
                }
                creativeMobEvent.appendParam("template_type", str8);
                creativeMobEvent.appendParam("recommend_type", Intrinsics.areEqual(bool2, Boolean.TRUE) ? 1 : 0);
                creativeMobEvent.appendParam("is_pixel_template", z ? 1 : 0);
                creativeMobEvent.appendParam("is_pixel_generate", z2 ? 1 : 0);
                String str11 = str5;
                if (str11 == null) {
                    str11 = "video_edit_page";
                }
                creativeMobEvent.appendParam("enter_from", str11);
                GenericTemplate genericTemplate3 = genericTemplate2;
                int i4 = 1;
                if (genericTemplate3 != null && C0U81.LIZIZ(genericTemplate3)) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                creativeMobEvent.appendParam("is_cutout_template", i2);
                GenericTemplate genericTemplate4 = genericTemplate2;
                if (genericTemplate4 != null && C0U81.LIZLLL(genericTemplate4)) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                creativeMobEvent.appendParam("has_multi_photo_template", i3);
                GenericTemplate genericTemplate5 = genericTemplate2;
                if (genericTemplate5 == null || !C0U81.LIZ(genericTemplate5)) {
                    i4 = 0;
                }
                creativeMobEvent.appendParam("is_aigc_photo_template", i4);
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b5 A[PHI: r12
      0x00b5: PHI (r12v1 int) = (r12v0 int), (r12v4 int) binds: [B:26:0x00b2, B:19:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJIJIL(final com.ss.android.ugc.aweme.shortvideo.infini.CreationData r19, final boolean r20, final com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackCoverModel r21, final com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r22, final boolean r23, final boolean r24, final java.util.List r25, final java.util.List r26, final java.util.List r27, final int r28, java.util.List r29, final java.util.List r30, final java.util.List r31, final boolean r32, final boolean r33) {
        /*
            java.lang.String r0 = "creationData"
            r6 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "textTemplateIds"
            r3 = r25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "textTemplateContents"
            r2 = r26
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r1 = "textContents"
            r0 = r27
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            java.lang.String r1 = "textColors"
            r4 = r29
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            java.lang.String r1 = "fontNames"
            r8 = r30
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            java.lang.String r1 = "fontIds"
            r7 = r31
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            r11 = r21
            if (r11 == 0) goto L72
            java.lang.String r5 = r11.getEnterFrom()
        L39:
            java.lang.String r1 = "personal_homepage"
            boolean r21 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            r5 = 0
            r22 = r22
            if (r22 == 0) goto L6f
            boolean r16 = r22.getUseGenericTemplate()
        L48:
            java.util.ArrayList r9 = new java.util.ArrayList
            r1 = 10
            int r1 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, r1)
            r9.<init>(r1)
            java.util.Iterator r4 = r4.iterator()
        L57:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L74
            java.lang.Object r1 = r4.next()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.String r1 = LJIIJJI(r1)
            r9.add(r1)
            goto L57
        L6f:
            r16 = 0
            goto L48
        L72:
            r5 = 0
            goto L39
        L74:
            if (r11 == 0) goto Lb1
            com.ss.ugc.aweme.creative.CoverClipParams r1 = r11.getPickFrameInfo()
            if (r1 == 0) goto Lb1
            int r12 = r1.getDraftCoverWidth()
        L80:
            com.ss.ugc.aweme.creative.CoverClipParams r1 = r11.getPickFrameInfo()
            if (r1 == 0) goto Lb5
            int r13 = r1.getDraftCoverHeight()
            if (r13 == 0) goto Lb6
            float r4 = (float) r12
            float r1 = (float) r13
            float r4 = r4 / r1
            java.lang.Float r14 = java.lang.Float.valueOf(r4)
        L93:
            com.ss.android.ugc.aweme.note.NoteMobUtils$mobSaveCoverEdit$1 r5 = new com.ss.android.ugc.aweme.note.NoteMobUtils$mobSaveCoverEdit$1
            r1 = r5
            r25 = r33
            r10 = r32
            r19 = r28
            r18 = r24
            r17 = r23
            r15 = r20
            r20 = r0
            r23 = r3
            r24 = r2
            r5.<init>()
            java.lang.String r0 = "save_cover_edit"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
            return
        Lb1:
            r12 = 0
            if (r11 == 0) goto Lb5
            goto L80
        Lb5:
            r13 = 0
        Lb6:
            java.lang.Integer r14 = java.lang.Integer.valueOf(r5)
            goto L93
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.note.NoteMobUtils.LJJIJIL(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, boolean, com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackCoverModel, com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel, boolean, boolean, java.util.List, java.util.List, java.util.List, int, java.util.List, java.util.List, java.util.List, boolean, boolean):void");
    }
}
