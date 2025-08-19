package com.ss.android.ugc.aweme.tools.moment.smartvideo.utils;

import cn.everphoto.onekey.ErrorState;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S1003100_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class MomentMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(long j, int i, int i2) {
        if (j >= 0) {
            CreativeMonitorExperiment.LJII("smart_video_loading_page_match", new ALambdaS0S1003100_4(j, i, i2, 0, "", 0));
        }
    }

    public static void LJI(long j, int i, int i2) {
        if (j >= 0) {
            CreativeMonitorExperiment.LJII("smart_video_loading_page_fetch", new ALambdaS0S1003100_4(j, i, i2, 0, "", 1));
        }
    }

    public static void LIZIZ(final long j, final int i, final int i2, final int i3) {
        final int i4 = 0;
        final String str = "";
        if (j >= 0) {
            CreativeMonitorExperiment.LJII("smart_video_loading_page_analyse", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.moment.smartvideo.utils.MomentMobHelper$mobAnalyse$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("duration", j);
                    creativeMobEvent.appendParam("video_cnt", i);
                    creativeMobEvent.appendParam("pic_cnt", i2);
                    creativeMobEvent.appendParam("duration", j);
                    creativeMobEvent.appendParam("is_cache", i3);
                    creativeMobEvent.appendParam("error_code", i4);
                    creativeMobEvent.appendParam("error_msg", str);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static void LIZJ(final int i, final int i2, final String str, final String str2, final int i3, final String mixType) {
        final String str3 = "ai_upload";
        final String str4 = "upload";
        Intrinsics.checkNotNullParameter(mixType, "mixType");
        CreativeMonitorExperiment.LJII("click_ai_upload_retry", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.moment.smartvideo.utils.MomentMobHelper$mobClickAiUploadRetry$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", str);
                creativeMobEvent.appendParam("shoot_way", str2);
                creativeMobEvent.appendParam("content_type", str3);
                creativeMobEvent.appendParam("content_source", str4);
                creativeMobEvent.appendParam("is_multi_content", i);
                creativeMobEvent.appendParam("mix_type", mixType);
                creativeMobEvent.appendParam("video_cnt", i2);
                creativeMobEvent.appendParam("pic_cnt", i3);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZLLL(final int i, final int i2, final int i3, final String templateId, final long j, final String str) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        if (j < 0) {
            return;
        }
        CreativeMonitorExperiment.LJII("smart_video_compress_template_material", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.moment.smartvideo.utils.MomentMobHelper$mobCompressMaterial$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("video_cnt", i);
                creativeMobEvent.appendParam("pic_cnt", i2);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("error_code", i3);
                creativeMobEvent.appendParam("error_msg", str);
                creativeMobEvent.appendParam("template_id", templateId);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJ(final String str, final int i, final int i2, final String str2, final String requestId, final String str3) {
        final String str4 = "ai_upload";
        final String str5 = "upload";
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        CreativeMonitorExperiment.LJII("ai_upload_loading", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.moment.smartvideo.utils.MomentMobHelper$mobEnterUploadActivity$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", str);
                creativeMobEvent.appendParam("shoot_way", str2);
                creativeMobEvent.appendParam("content_type", str4);
                creativeMobEvent.appendParam("content_source", str5);
                creativeMobEvent.appendParam("video_cnt", i);
                creativeMobEvent.appendParam("pic_cnt", i2);
                creativeMobEvent.appendParam("mv_request_id", requestId);
                creativeMobEvent.appendParam("ai_upload_entrance", str3);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJII(final String str, final String str2, final String str3, final String templateId, final float f, final long j, final int i, final String str4) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        if (j < 0) {
            return;
        }
        CreativeMonitorExperiment.LJII("smart_video_import_template_finish", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.moment.smartvideo.utils.MomentMobHelper$mobImportTemplate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", str);
                creativeMobEvent.appendParam("shoot_way", str2);
                creativeMobEvent.appendParam("ai_upload_entrance", str3);
                creativeMobEvent.appendParam("template_id", templateId);
                creativeMobEvent.appendParam("template_size", Float.valueOf(f));
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("error_code", i);
                creativeMobEvent.appendParam("error_msg", str4);
                creativeMobEvent.appendParam("type", "recommend");
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJFF(final String str, final int i, final String str2, final String str3, final String str4, final int i2, final int i3, final String str5, final String str6) {
        CreativeMonitorExperiment.LJII("intelligent_loading_result", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.moment.smartvideo.utils.MomentMobHelper$mobExitLoadingPage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", str);
                creativeMobEvent.appendParam("shoot_way", str2);
                creativeMobEvent.appendParam("ai_upload_entrance", str3);
                creativeMobEvent.appendParam("is_multi_content", i);
                creativeMobEvent.appendParam("mix_type", str4);
                creativeMobEvent.appendParam("video_cnt", i2);
                creativeMobEvent.appendParam("pic_cnt", i3);
                creativeMobEvent.appendParam("previous_page", str5);
                creativeMobEvent.appendParam("enter_from", str6);
                creativeMobEvent.appendParam("edit_type", "intelligent_edit");
                creativeMobEvent.appendParam("result", "manual_close");
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIIIZ(final int i, final int i2, final int i3, final long j, final String str, final String str2, final String str3, final int i4, final String str4) {
        if (j < 0) {
            return;
        }
        CreativeMonitorExperiment.LJII("smart_video_loading_recommend", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.moment.smartvideo.utils.MomentMobHelper$mobRecommendAiUpload$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", str);
                creativeMobEvent.appendParam("shoot_way", str2);
                creativeMobEvent.appendParam("ai_upload_entrance", str3);
                creativeMobEvent.appendParam("video_cnt", i);
                creativeMobEvent.appendParam("video_duration", i2);
                creativeMobEvent.appendParam("pic_cnt", i3);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("error_code", i4);
                creativeMobEvent.appendParam("error_msg", str4);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIIIIZZ(final String str, final String str2, final String str3, final String templateId, final float f, final int i, final int i2, final int i3, final long j, final ErrorState errorState, final int i4, final String str4, final int i5, String requestId) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(errorState, "errorState");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        if (j < 0) {
            return;
        }
        CreativeMonitorExperiment.LJII("smart_video_loading_page_success_rate", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.moment.smartvideo.utils.MomentMobHelper$mobLoadingAiUpload$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", str);
                creativeMobEvent.appendParam("shoot_way", str2);
                creativeMobEvent.appendParam("ai_upload_entrance", str3);
                creativeMobEvent.appendParam("template_id", templateId);
                creativeMobEvent.appendParam("template_size", Float.valueOf(f));
                creativeMobEvent.appendParam("video_cnt", i);
                creativeMobEvent.appendParam("video_duration", i2);
                creativeMobEvent.appendParam("pic_cnt", i3);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("error_code", i4);
                creativeMobEvent.appendParam("error_msg", str4);
                creativeMobEvent.appendParam("status", i5);
                creativeMobEvent.appendParam("error_state", errorState);
                return Unit.INSTANCE;
            }
        });
    }
}
