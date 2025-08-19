package com.ss.android.ugc.aweme.shortvideo.util;

import X.C0GHI;
import X.C1G59;
import X.C679850Qeq;
import android.content.Intent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS44S0100100_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes9.dex */
public final class PublishPerfMobHelper implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int f = 0;
    public final VideoPublishEditModel a;
    public long b;
    public boolean c;
    public final String d;
    public final long e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (this.b == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.b = jCurrentTimeMillis;
            if (!this.c) {
                long j = this.e;
                if (j > 0) {
                    this.c = true;
                    long j2 = jCurrentTimeMillis - j;
                    AVPerformance.a.end("av_video_publish_first_frame", "mobPublishFirstFrame");
                    CreativeMonitorExperiment.LJII("tool_performance_publish_first_frame", new ALambdaS44S0100100_16(this, j2, 8));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("first frame: ");
                    sb.append(j2);
                    String msg = StringBuilderCache.release(sb);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C0GHI c0ghi = C0GHI.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ImageGroupMonitor ");
                    sb2.append(msg);
                    C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb2));
                    C679850Qeq.LIZ(j2, "click_next_in_edit");
                }
            }
            PerfStepMonitor.LIZ.path("creative_tools_pref_path_publish_first_frame", new ALambdaS900S0100000_16(this, 753));
        }
    }

    public final void LIZ(String nextPage) {
        Intrinsics.checkNotNullParameter(nextPage, "nextPage");
        CreativeMonitorExperiment.LJII("tool_performance_publish_next", new ALambdaS141S1100000_16(this, nextPage, 40));
    }

    public PublishPerfMobHelper(Intent intent, VideoPublishEditModel model) {
        long longExtra;
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = model;
        String stringExtra = (intent == null || (stringExtra = intent.getStringExtra("extra_perf_pre_page")) == null) ? "unknown" : stringExtra;
        this.d = stringExtra;
        if (StringsKt__StringsJVMKt.startsWith$default(stringExtra, "album_", false, 2, null)) {
            longExtra = 0;
            if (intent != null) {
                longExtra = intent.getLongExtra("extra_start_enter_edit_page", 0L);
            }
        } else {
            longExtra = model.clickGoNextBtnTime;
        }
        this.e = longExtra;
    }
}
