package com.ss.android.ugc.aweme.shortvideo.edit;

import X.C0T61;
import X.C677710QbO;
import X.C704590Rde;
import android.content.Intent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class EditPerfMobHelper {
    public static final /* synthetic */ int c = 0;
    public final Intent a;
    public final VideoPublishEditModel b;

    public static final class ImageEditPerfMobHelper extends EditPerfMobHelper implements ByteXGenericLifecycleObserver {
        public final long d;
        public long e;
        public long f;
        public boolean g;

        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_RESUME) {
                onResume();
            } else if (event == Lifecycle.Event.ON_DESTROY) {
                onDestroy();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public final void onDestroy() {
            LIZJ();
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
        public final void onResume() {
            if (this.e == 0) {
                this.e = System.currentTimeMillis();
                if (this.f != 0) {
                    LIZJ();
                }
            }
        }

        public final void LIZJ() {
            final String strValueOf;
            final Long lValueOf;
            if (!this.g) {
                long j = this.d;
                if (j > 0) {
                    this.g = true;
                    long j2 = this.f;
                    final String strValueOf2 = "0";
                    if (j2 <= 0) {
                        strValueOf = "0";
                    } else {
                        strValueOf = String.valueOf(j2 - j);
                    }
                    long j3 = this.e;
                    if (j3 > 0) {
                        long j4 = this.d;
                        if (j4 > 0) {
                            strValueOf2 = String.valueOf(j3 - j4);
                        }
                    }
                    Pair<Integer, Integer> pairLJJLIIIJ = MobUtilsKt.LJJLIIIJ(this.b);
                    final int iIntValue = pairLJJLIIIJ.getFirst().intValue();
                    final int iIntValue2 = pairLJJLIIIJ.getSecond().intValue();
                    Intent intent = this.a;
                    if (intent != null) {
                        lValueOf = Long.valueOf(intent.getLongExtra("extra_import_compile_cost_time", 0L));
                    } else {
                        lValueOf = null;
                    }
                    CreativeMonitorExperiment.LJFF("tool_performance_edit_first_frame", C0T61.LJI(this.b), new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.EditPerfMobHelper$ImageEditPerfMobHelper$mobFirstFrame$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                            String str;
                            String str2;
                            MvCreateVideoData mvCreateVideoData;
                            EventMapBuilder creativeMobEvent = eventMapBuilder;
                            Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                            creativeMobEvent.appendParam("first_frame_duration", strValueOf);
                            creativeMobEvent.appendParam("first_ui_frame_duration", strValueOf2);
                            creativeMobEvent.appendParam("is_fast_import", Boolean.valueOf(this.b.getEditImportModel().isFastImportForLog()));
                            creativeMobEvent.appendParam("content_type", VideoEditPageMobHelper.LJIIIIZZ(this.b));
                            creativeMobEvent.appendParam("content_source", VideoEditPageMobHelper.LJII(this.b));
                            creativeMobEvent.appendParam("mix_type", C677710QbO.LIZ(this.b.getEditImportModel().getVideoCount(), this.b.getEditImportModel().getPhotoCount(), 0));
                            if (C704590Rde.LIZIZ()) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            creativeMobEvent.appendParam("is_hardcode", str);
                            creativeMobEvent.appendParam("resolution", this.b.getVideoResolution());
                            creativeMobEvent.appendParam("compile_time", lValueOf);
                            creativeMobEvent.appendParam("is_stream_edit", Boolean.valueOf(VideoPublishEditModelExtKt.LJLJJI(this.b)));
                            creativeMobEvent.appendParam("video_cnt", iIntValue);
                            creativeMobEvent.appendParam("pic_cnt", iIntValue2);
                            creativeMobEvent.appendParam("pre_page", this.LIZ());
                            creativeMobEvent.appendParam("is_infini", 0);
                            creativeMobEvent.appendParam("bite_rate", String.valueOf(C704590Rde.LJIIIIZZ()));
                            creativeMobEvent.appendParam("video_quality", C704590Rde.LJIIIZ());
                            creativeMobEvent.appendParam("record_mode", this.b.getEditContextModel().getRecordMode());
                            creativeMobEvent.appendParam("reshoot", Boolean.valueOf(this.b.isRetakeVideo()));
                            VideoPublishEditModel model = this.b;
                            Intrinsics.checkNotNullParameter(model, "model");
                            if (model.isMvThemeVideoType() && (mvCreateVideoData = model.mvCreateVideoData) != null) {
                                if (mvCreateVideoData.isUseRGBAMode) {
                                    str2 = "rgba";
                                } else {
                                    str2 = "image";
                                }
                            } else {
                                str2 = "";
                            }
                            creativeMobEvent.appendParam("mv_source_type", str2);
                            creativeMobEvent.appendParam("shoot_way", this.b.getEditReportModel().getShootWay());
                            creativeMobEvent.appendParam("creation_id", this.b.getEditContextModel().getCreationId());
                            creativeMobEvent.appendParam("ab_upload_optimized", ProfileManager.VERSION);
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageEditPerfMobHelper(Intent intent, VideoPublishEditModel model) {
            super(intent, model);
            Intrinsics.checkNotNullParameter(model, "model");
            this.d = intent != null ? intent.getLongExtra("extra_start_enter_edit_page", 0L) : 0L;
        }
    }

    public final String LIZ() {
        String stringExtra;
        Intent intent = this.a;
        if (intent == null || (stringExtra = intent.getStringExtra("extra_perf_pre_page")) == null) {
            Intent intent2 = this.a;
            if (intent2 != null && intent2.getIntExtra("draft_to_edit_from", -1) == 0) {
                stringExtra = "draft_box";
            } else {
                stringExtra = "unknown";
            }
        }
        this.b.performancePrePage = stringExtra;
        return stringExtra;
    }

    public final void LIZIZ(String nextPage) {
        Intrinsics.checkNotNullParameter(nextPage, "nextPage");
        CreativeMonitorExperiment.LJII("tool_performance_edit_next", new ALambdaS141S1100000_16(this, nextPage, 21));
    }

    public EditPerfMobHelper(Intent intent, VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = intent;
        this.b = model;
    }
}
