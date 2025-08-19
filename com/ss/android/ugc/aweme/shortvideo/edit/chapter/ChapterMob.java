package com.ss.android.ugc.aweme.shortvideo.edit.chapter;

import X.AbstractActivityC763900Tr7;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S2122000_18;
import kotlin.jvm.internal.ALambdaS0S3411000_18;
import kotlin.jvm.internal.ALambdaS12S3100000_18;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.ALambdaS39S2100000_18;
import kotlin.jvm.internal.ALambdaS46S0210000_18;
import kotlin.jvm.internal.ALambdaS4S2110000_18;
import kotlin.jvm.internal.ALambdaS5S2100100_18;
import kotlin.jvm.internal.ALambdaS6S1102000_18;
import kotlin.jvm.internal.ALambdaS88S0110000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ChapterMob {
    public static final /* synthetic */ int LIZLLL = 0;
    public final IChapterEditData LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public final void LJIIIZ() {
        CreativeMonitorExperiment.LJII("prf_page_load", new ALambdaS902S0100000_18(this, 97));
    }

    public final void LJIIZILJ() {
        CreativeMonitorExperiment.LJII("chapter_video_summary_add", new ALambdaS902S0100000_18(this, 98));
    }

    public final void LJIL() {
        CreativeMonitorExperiment.LJII("chapter_recommend_btn_click", new ALambdaS902S0100000_18(this, 99));
    }

    public final void LJJ() {
        CreativeMonitorExperiment.LJII("chapter_recommend_btn_show", new ALambdaS902S0100000_18(this, 100));
    }

    public final EventMapBuilder LIZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", this.LIZ.getCreationId());
        eventMapBuilderNewBuilder.appendParam("shoot_way", this.LIZ.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("content_source", this.LIZ.getEditReportModel().getContentSource());
        eventMapBuilderNewBuilder.appendParam("content_type", this.LIZ.getEditReportModel().getContentType());
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("file_duration_ms", this.LIZ.getVideoDurationMS());
        eventMapBuilderNewBuilder.appendParam("resolution", this.LIZ.getResolution());
        eventMapBuilderNewBuilder.appendParam("original_resolution", this.LIZ.getOriginalResolution());
        return eventMapBuilderNewBuilder;
    }

    public final void LIZJ(boolean z) {
        CreativeMonitorExperiment.LJII("ai_chapter_auto_generate_popup_click", new ALambdaS88S0110000_18(this, z, 6));
    }

    public final void LJ(String str) {
        CreativeMonitorExperiment.LJII("chapter_overview", new ALambdaS143S1100000_18(this, str, 12));
    }

    public final void LJII(String str) {
        CreativeMonitorExperiment.LJII("chapter_clear_all", new ALambdaS143S1100000_18(this, str, 13));
    }

    public final void LJIIJ(String str) {
        CreativeMonitorExperiment.LJII("chapter_rectangle_edit", new ALambdaS143S1100000_18(this, str, 14));
    }

    public final void LJIJ(String str) {
        CreativeMonitorExperiment.LJII("chapter_video_summary_delete", new ALambdaS143S1100000_18(this, str, 16));
    }

    public final void LJIJI(String str) {
        CreativeMonitorExperiment.LJII("chapter_video_summary_rename", new ALambdaS143S1100000_18(this, str, 17));
    }

    public final void LJJI(boolean z) {
        CreativeMonitorExperiment.LJII("ai_chapter_auto_generate_popup_show", new ALambdaS88S0110000_18(this, z, 7));
    }

    public final void LJIILL(String toastType) {
        Intrinsics.checkNotNullParameter(toastType, "toastType");
        CreativeMonitorExperiment.LJII("chapter_toast_show", new ALambdaS143S1100000_18(this, toastType, 15));
    }

    public final void LJIILLIIL(Boolean bool, boolean z) {
        CreativeMonitorExperiment.LJII("chapter_type_select", new ALambdaS46S0210000_18(this, z, bool, 1));
    }

    public final void LJIJJ(String str, String str2) {
        CreativeMonitorExperiment.LJII("chapter_video_summary_save", new ALambdaS39S2100000_18(this, str, str2, 4));
    }

    public ChapterMob(IChapterEditData model, String enterFrom) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = model;
        this.LIZIZ = enterFrom;
        this.LIZJ = System.currentTimeMillis();
    }

    public final void LJJIFFI(long j, String str) {
        String str2;
        if (ActivityStack.getTopActivity() instanceof AbstractActivityC763900Tr7) {
            str2 = "chapter_edit";
        } else {
            str2 = "publish";
        }
        CreativeMonitorExperiment.LJII("chapter_recommend_fail", new ALambdaS5S2100100_18(this, str, j, str2, 0));
    }

    public final void LIZIZ(int i, int i2, String str) {
        CreativeMonitorExperiment.LJII("chapter_knowledge_new_click", new ALambdaS6S1102000_18(this, i, i2, str, 0));
    }

    public final void LJIJJLI(int i, int i2, String str) {
        CreativeMonitorExperiment.LJII("chapter_knowledge_delete_click", new ALambdaS6S1102000_18(this, i, i2, str, 1));
    }

    public final void LJJIII(String popupType, String autoApply, boolean z) {
        Intrinsics.checkNotNullParameter(popupType, "popupType");
        Intrinsics.checkNotNullParameter(autoApply, "autoApply");
        CreativeMonitorExperiment.LJII("chapter_ai_generate_popup_show", new ALambdaS4S2110000_18(this, z, popupType, autoApply, 2));
    }

    public final void LJJIIJ(String str, String resultReason, String token) {
        Intrinsics.checkNotNullParameter(resultReason, "resultReason");
        Intrinsics.checkNotNullParameter(token, "token");
        CreativeMonitorExperiment.LJII("chapter_ai_generate_result", new ALambdaS12S3100000_18(this, str, resultReason, token, 1));
    }

    public final void LIZLLL(final int i, final String str, final String str2, final boolean z) {
        CreativeMonitorExperiment.LJII("chapter_add", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob$mobChapterAdd$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str3;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                EventMapBuilder eventMapBuilderLIZ = this.this$0.LIZ();
                eventMapBuilderLIZ.appendParam("action_type", str);
                creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
                if (z) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                creativeMobEvent.appendParam("is_knowledge_point", str3);
                creativeMobEvent.appendParam("chapter_num", i);
                creativeMobEvent.appendParam("group_id", str2);
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJJII(final String actionType, final Boolean bool, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        CreativeMonitorExperiment.LJII("chapter_ai_generate_popup_click", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob$mobSmartChapterGeneratePanelClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str;
                String str2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                EventMapBuilder eventMapBuilderLIZ = this.this$0.LIZ();
                eventMapBuilderLIZ.appendParam("is_sync_permitted", z ? 1 : 0);
                eventMapBuilderLIZ.appendParam("action_type", actionType);
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    str = "on";
                } else if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                    str = "off";
                } else {
                    str = null;
                }
                eventMapBuilderLIZ.appendParam("ai_chapter_auto_application_to_status", str);
                if (!Intrinsics.areEqual(actionType, "cancel")) {
                    str2 = "";
                } else if (z2) {
                    str2 = "slide";
                } else {
                    str2 = "click";
                }
                eventMapBuilderLIZ.appendParam("cancel_type", str2);
                creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJIIIIZZ(String str, int i, boolean z, boolean z2, String str2, int i2) {
        CreativeMonitorExperiment.LJII("chapter_delete", new ALambdaS0S2122000_18(this, str, z2, i, i2, str2, z, 0));
    }

    public final void LJIIJJI(String str, int i, boolean z, boolean z2, String str2, int i2) {
        CreativeMonitorExperiment.LJII("chapter_rename", new ALambdaS0S2122000_18(this, str, z2, i, i2, str2, z, 1));
    }

    public final void LJFF(String str, Boolean bool, Boolean bool2, Boolean bool3, String str2, boolean z, int i, String str3) {
        CreativeMonitorExperiment.LJII("chapter_edit_cancel", new ALambdaS0S3411000_18(this, str, str2, z, i, str3, bool, bool2, bool3, 0));
    }

    public final void LJIILIIL(String str, Boolean bool, Boolean bool2, Boolean bool3, String str2, boolean z, int i, String str3) {
        CreativeMonitorExperiment.LJII("chapter_edit_save", new ALambdaS0S3411000_18(this, str, str2, z, i, str3, bool, bool2, bool3, 1));
    }
}
