package com.ss.android.ugc.aweme.tools.infini.text.util;

import X.C0T61;
import X.C711530Roq;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S1122000_9;
import kotlin.jvm.internal.ALambdaS0S1123000_9;
import kotlin.jvm.internal.ALambdaS0S3112000_9;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS2S3000000_9;
import kotlin.jvm.internal.ALambdaS3S1102000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TextMobUtilKt {
    public static final void LIZ(CreationData model, String enterFrom) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("at_panel_show", new ALambdaS135S1100000_9(enterFrom, model, 73));
    }

    public static final void LJIILJJIL(CreationData model, String enterFrom) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("tag_panel_show", new ALambdaS135S1100000_9(enterFrom, model, 74));
    }

    public static final void LJ(CreationData model, String str) {
        Intrinsics.checkNotNullParameter(model, "model");
        C711530Roq mediaCount = model.getEditorData().getMediaCount();
        Pair pair = new Pair(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
        CreativeMonitorExperiment.LJFF("click_text_keyboard_entrance", C0T61.LIZJ(model), new ALambdaS3S1102000_9(model, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), str, 3));
    }

    public static final void LJIIIZ(CreationData model, int i) {
        Intrinsics.checkNotNullParameter(model, "model");
        C711530Roq mediaCount = model.getEditorData().getMediaCount();
        Pair pair = new Pair(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
        CreativeMonitorExperiment.LJFF("select_text_bg_color", C0T61.LIZJ(model), new ALambdaS0S1123000_9(model, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), "rich_text_editor_page", false, false, i, 0));
    }

    public static final void LJIIL(final CreationData model, final float f) {
        final String str = "rich_text_editor_page";
        final boolean z = false;
        Intrinsics.checkNotNullParameter(model, "model");
        C711530Roq mediaCount = model.getEditorData().getMediaCount();
        Pair pair = new Pair(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
        final int iIntValue = ((Number) pair.getFirst()).intValue();
        final int iIntValue2 = ((Number) pair.getSecond()).intValue();
        CreativeMonitorExperiment.LJFF("select_text_size", C0T61.LIZJ(model), new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.text.util.TextMobUtilKt$mobSelectTextSize$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", model.getEditContextModel().getCreationId());
                creativeMobEvent.appendParam("shoot_way", model.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(model));
                creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(model));
                int i = 1;
                if (iIntValue + iIntValue2 <= 1) {
                    i = 0;
                }
                creativeMobEvent.appendParam("is_multi_content", i);
                creativeMobEvent.appendParam("pic_cnt", iIntValue2);
                creativeMobEvent.appendParam("video_cnt", iIntValue);
                creativeMobEvent.appendParam("enter_from", str);
                if (z) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                creativeMobEvent.appendParam("is_text_template_used", str2);
                creativeMobEvent.appendParam("is_new_text_template", z ? 1 : 0);
                creativeMobEvent.appendParam("size", Float.valueOf(f));
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJIIZILJ(String effectId, String templateTab, String enterFrom) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(templateTab, "templateTab");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("select_text_template", new ALambdaS2S3000000_9(enterFrom, effectId, templateTab, 6));
    }

    public static final void LIZIZ(final CreationData model, String tabName, final boolean z) {
        final String str = "rich_text_editor_page";
        final boolean z2 = false;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        C711530Roq mediaCount = model.getEditorData().getMediaCount();
        Pair pair = new Pair(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
        final int iIntValue = ((Number) pair.getFirst()).intValue();
        final int iIntValue2 = ((Number) pair.getSecond()).intValue();
        CreativeMonitorExperiment.LJFF(tabName, C0T61.LIZJ(model), new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.text.util.TextMobUtilKt$mobChangeTab$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str2;
                String str3;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", model.getEditContextModel().getCreationId());
                creativeMobEvent.appendParam("shoot_way", model.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(model));
                creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(model));
                int i = 1;
                if (iIntValue + iIntValue2 <= 1) {
                    i = 0;
                }
                creativeMobEvent.appendParam("is_multi_content", i);
                creativeMobEvent.appendParam("pic_cnt", iIntValue2);
                creativeMobEvent.appendParam("video_cnt", iIntValue);
                creativeMobEvent.appendParam("enter_from", str);
                if (z2) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                creativeMobEvent.appendParam("is_text_template_used", str2);
                creativeMobEvent.appendParam("is_new_text_template", z2 ? 1 : 0);
                if (z) {
                    str3 = "click";
                } else {
                    str3 = "auto";
                }
                creativeMobEvent.appendParam("enter_method", str3);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJII(final CreationData model, final String str, final boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        C711530Roq mediaCount = model.getEditorData().getMediaCount();
        Pair pair = new Pair(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
        final int iIntValue = ((Number) pair.getFirst()).intValue();
        final int iIntValue2 = ((Number) pair.getSecond()).intValue();
        CreativeMonitorExperiment.LJFF("click_text_template_entrance", C0T61.LIZJ(model), new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.text.util.TextMobUtilKt$mobClickTextTemplateEntrance$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", model.getEditContextModel().getCreationId());
                creativeMobEvent.appendParam("shoot_way", model.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(model));
                creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(model));
                int i = 1;
                if (iIntValue + iIntValue2 <= 1) {
                    i = 0;
                }
                creativeMobEvent.appendParam("is_multi_content", i);
                creativeMobEvent.appendParam("pic_cnt", iIntValue2);
                creativeMobEvent.appendParam("video_cnt", iIntValue);
                creativeMobEvent.appendParam("enter_from", str);
                creativeMobEvent.appendParam("is_subtitle", "0");
                creativeMobEvent.appendParam("is_new_text_template", z ? 1 : 0);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LIZLLL(CreationData model, String str, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(model, "model");
        C711530Roq mediaCount = model.getEditorData().getMediaCount();
        Pair pair = new Pair(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
        CreativeMonitorExperiment.LJFF("click_text_font_entrance", C0T61.LIZJ(model), new ALambdaS0S1122000_9(model, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), str, z, z2, 1));
    }

    public static final void LJFF(CreationData model, String str, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(model, "model");
        C711530Roq mediaCount = model.getEditorData().getMediaCount();
        Pair pair = new Pair(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
        CreativeMonitorExperiment.LJFF("click_text_style_entrance", C0T61.LIZJ(model), new ALambdaS0S1122000_9(model, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), str, z, z2, 2));
    }

    public static final void LJIIIIZZ(CreationData model, String str, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(model, "model");
        C711530Roq mediaCount = model.getEditorData().getMediaCount();
        Pair pair = new Pair(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
        CreativeMonitorExperiment.LJFF("select_text_color", C0T61.LIZJ(model), new ALambdaS0S1122000_9(model, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), str, z, z2, 3));
    }

    public static final void LIZJ(CreationData model, String str, String toStatus, String changeMethod, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        Intrinsics.checkNotNullParameter(changeMethod, "changeMethod");
        C711530Roq mediaCount = model.getEditorData().getMediaCount();
        Pair pair = new Pair(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
        CreativeMonitorExperiment.LJFF("change_text_template_tab", C0T61.LIZJ(model), new ALambdaS0S3112000_9(model, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), str, toStatus, changeMethod, z, 0));
    }

    public static final void LJI(CreationData model, String str, String textTemplateId, String templateTab, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(textTemplateId, "textTemplateId");
        Intrinsics.checkNotNullParameter(templateTab, "templateTab");
        C711530Roq mediaCount = model.getEditorData().getMediaCount();
        Pair pair = new Pair(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
        CreativeMonitorExperiment.LJFF("click_text_template", C0T61.LIZJ(model), new ALambdaS0S3112000_9(model, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), str, textTemplateId, templateTab, z, 1));
    }

    public static final void LJIIJ(final CreationData model, final String str, final String font, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(font, "font");
        C711530Roq mediaCount = model.getEditorData().getMediaCount();
        Pair pair = new Pair(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
        final int iIntValue = ((Number) pair.getFirst()).intValue();
        final int iIntValue2 = ((Number) pair.getSecond()).intValue();
        CreativeMonitorExperiment.LJFF("select_text_font", C0T61.LIZJ(model), new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.text.util.TextMobUtilKt$mobSelectTextFont$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", model.getEditContextModel().getCreationId());
                creativeMobEvent.appendParam("shoot_way", model.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(model));
                creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(model));
                int i = 1;
                if (iIntValue + iIntValue2 <= 1) {
                    i = 0;
                }
                creativeMobEvent.appendParam("is_multi_content", i);
                creativeMobEvent.appendParam("pic_cnt", iIntValue2);
                creativeMobEvent.appendParam("video_cnt", iIntValue);
                creativeMobEvent.appendParam("enter_from", str);
                if (z) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                creativeMobEvent.appendParam("is_text_template_used", str2);
                creativeMobEvent.appendParam("is_new_text_template", z2 ? 1 : 0);
                creativeMobEvent.appendParam("font", font);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJIIJJI(CreationData model, String str, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(model, "model");
        C711530Roq mediaCount = model.getEditorData().getMediaCount();
        Pair pair = new Pair(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
        CreativeMonitorExperiment.LJFF("select_text_paragraph", C0T61.LIZJ(model), new ALambdaS0S1123000_9(model, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), str, z, z2, i, 1));
    }

    public static final void LJIILIIL(CreationData model, String str, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(model, "model");
        C711530Roq mediaCount = model.getEditorData().getMediaCount();
        Pair pair = new Pair(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
        CreativeMonitorExperiment.LJFF("select_text_style", C0T61.LIZJ(model), new ALambdaS0S1123000_9(model, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), str, z, z2, i, 2));
    }

    public static final void LJIJ(CreationData model, String str, String textTemplateId, String templateTab, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(textTemplateId, "textTemplateId");
        Intrinsics.checkNotNullParameter(templateTab, "templateTab");
        C711530Roq mediaCount = model.getEditorData().getMediaCount();
        Pair pair = new Pair(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
        CreativeMonitorExperiment.LJFF("text_template_edit", C0T61.LIZJ(model), new ALambdaS0S3112000_9(model, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), str, textTemplateId, templateTab, z, 2));
    }

    public static final void LJIILLIIL(final CreationData model, final String str, final String textTemplateId, final String templateTab, final String cancelMethod, final boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(textTemplateId, "textTemplateId");
        Intrinsics.checkNotNullParameter(templateTab, "templateTab");
        Intrinsics.checkNotNullParameter(cancelMethod, "cancelMethod");
        C711530Roq mediaCount = model.getEditorData().getMediaCount();
        Pair pair = new Pair(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
        final int iIntValue = ((Number) pair.getFirst()).intValue();
        final int iIntValue2 = ((Number) pair.getSecond()).intValue();
        CreativeMonitorExperiment.LJFF("text_template_cancel", C0T61.LIZJ(model), new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.text.util.TextMobUtilKt$mobTextTemplateCancel$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", model.getEditContextModel().getCreationId());
                creativeMobEvent.appendParam("shoot_way", model.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(model));
                creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(model));
                int i = 1;
                if (iIntValue + iIntValue2 <= 1) {
                    i = 0;
                }
                creativeMobEvent.appendParam("is_multi_content", i);
                creativeMobEvent.appendParam("pic_cnt", iIntValue2);
                creativeMobEvent.appendParam("video_cnt", iIntValue);
                creativeMobEvent.appendParam("enter_from", str);
                creativeMobEvent.appendParam("is_subtitle", "0");
                creativeMobEvent.appendParam("text_template_id", textTemplateId);
                creativeMobEvent.appendParam("template_tab", templateTab);
                creativeMobEvent.appendParam("cancel_method", cancelMethod);
                creativeMobEvent.appendParam("is_new_text_template", z ? 1 : 0);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJIJI(final CreationData model, final String str, final String textTemplateId, final String templateTab, final boolean z, final boolean z2, final boolean z3) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(textTemplateId, "textTemplateId");
        Intrinsics.checkNotNullParameter(templateTab, "templateTab");
        C711530Roq mediaCount = model.getEditorData().getMediaCount();
        Pair pair = new Pair(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
        final int iIntValue = ((Number) pair.getFirst()).intValue();
        final int iIntValue2 = ((Number) pair.getSecond()).intValue();
        CreativeMonitorExperiment.LJFF("text_template_edit_finish", C0T61.LIZJ(model), new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.text.util.TextMobUtilKt$mobTextTemplateEditFinish$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", model.getEditContextModel().getCreationId());
                creativeMobEvent.appendParam("shoot_way", model.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(model));
                creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(model));
                int i = 1;
                if (iIntValue + iIntValue2 <= 1) {
                    i = 0;
                }
                creativeMobEvent.appendParam("is_multi_content", i);
                creativeMobEvent.appendParam("pic_cnt", iIntValue2);
                creativeMobEvent.appendParam("video_cnt", iIntValue);
                creativeMobEvent.appendParam("enter_from", str);
                creativeMobEvent.appendParam("text_template_id", textTemplateId);
                creativeMobEvent.appendParam("template_tab", templateTab);
                creativeMobEvent.appendParam("is_template_edit", Boolean.valueOf(z));
                creativeMobEvent.appendParam("is_multi_lines_template", Boolean.valueOf(z2));
                creativeMobEvent.appendParam("is_new_text_template", z3 ? 1 : 0);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJIILL(final CreationData model, final String str, final String str2, final boolean z, final boolean z2, final boolean z3, final boolean z4, final String textAdded, final boolean z5) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(textAdded, "textAdded");
        C711530Roq mediaCount = model.getEditorData().getMediaCount();
        Pair pair = new Pair(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
        final int iIntValue = ((Number) pair.getFirst()).intValue();
        final int iIntValue2 = ((Number) pair.getSecond()).intValue();
        CreativeMonitorExperiment.LJFF("text_complete", C0T61.LIZJ(model), new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.text.util.TextMobUtilKt$mobTextComplete$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str3;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", model.getEditContextModel().getCreationId());
                creativeMobEvent.appendParam("shoot_way", model.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(model));
                creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(model));
                int i = 1;
                if (iIntValue + iIntValue2 <= 1) {
                    i = 0;
                }
                creativeMobEvent.appendParam("is_multi_content", i);
                creativeMobEvent.appendParam("pic_cnt", iIntValue2);
                creativeMobEvent.appendParam("video_cnt", iIntValue);
                creativeMobEvent.appendParam("enter_from", str);
                creativeMobEvent.appendParam("event_from", str2);
                creativeMobEvent.appendParam("text_added", textAdded);
                if (z) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                creativeMobEvent.appendParam("is_text_template_used", str3);
                creativeMobEvent.appendParam("is_text_scale_changed", Boolean.valueOf(z2));
                creativeMobEvent.appendParam("is_text_style_changed", Boolean.valueOf(z3));
                creativeMobEvent.appendParam("is_text_font_changed", Boolean.valueOf(z4));
                creativeMobEvent.appendParam("is_new_text_template", z5 ? 1 : 0);
                return Unit.INSTANCE;
            }
        });
    }
}
