package com.ss.android.ugc.aweme.wavepublish.infini.utils;

import X.AbstractC745520T6d;
import X.C0T6G;
import X.C0T6V;
import X.C0T6X;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import java.util.HashMap;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes11.dex */
public final class MixedMaterialsPublishTimer {
    public final HashMap<PublishNodeTag, C0T6G> LIZ = MapsKt__MapsKt.hashMapOf(TuplesKt.to(PublishNodeTag.PRE_UPLOAD_IMAGE_COMPILE_TASK, new C0T6G(0)), TuplesKt.to(PublishNodeTag.PRE_UPLOAD_VIDEO_COMPILE_TASK, new C0T6G(0)), TuplesKt.to(PublishNodeTag.PRE_UPLOAD_LOW_VERSION_COMPILE_TASK, new C0T6G(0)), TuplesKt.to(PublishNodeTag.PRE_UPLOAD_IMAGE_UPLOAD_TASK, new C0T6G(0)), TuplesKt.to(PublishNodeTag.PRE_UPLOAD_VIDEO_UPLOAD_TASK, new C0T6G(0)), TuplesKt.to(PublishNodeTag.PRE_UPLOAD_LOW_VERSION_UPLOAD_TASK, new C0T6G(0)), TuplesKt.to(PublishNodeTag.NORMAL_IMAGE_COMPILE_TASK, new C0T6G(0)), TuplesKt.to(PublishNodeTag.NORMAL_VIDEO_COMPILE_TASK, new C0T6G(0)), TuplesKt.to(PublishNodeTag.NORMAL_LOW_VERSION_COMPILE_TASK, new C0T6G(0)), TuplesKt.to(PublishNodeTag.NORMAL_IMAGE_UPLOAD_TASK, new C0T6G(0)), TuplesKt.to(PublishNodeTag.NORMAL_VIDEO_UPLOAD_TASK, new C0T6G(0)), TuplesKt.to(PublishNodeTag.NORMAL_LOW_VERSION_UPLOAD_TASK, new C0T6G(0)));
    public boolean LIZIZ;

    public static final class IllegalTimeRangeException extends Exception {
    }

    public final void onNetEvent(AbstractC745520T6d event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C0T6G c0t6g = this.LIZ.get(event.LIZ);
        if (c0t6g == null) {
            return;
        }
        if (event instanceof C0T6X) {
            c0t6g.LIZ = Long.valueOf(event.LIZIZ.LIZIZ);
        } else if (event instanceof C0T6V) {
            c0t6g.LIZIZ = Long.valueOf(event.LIZIZ.LIZIZ);
        }
        this.LIZIZ = true;
    }

    public final long LIZIZ(Set<? extends PublishNodeTag> set) throws IllegalTimeRangeException {
        long jLongValue = 0;
        if (set.isEmpty()) {
            return 0L;
        }
        for (C0T6G c0t6g : SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(MapsKt___MapsKt.asSequence(this.LIZ), new ALambdaS896S0100000_12((Set) set, (Set<? extends PublishNodeTag>) 1110)), AFLambdaS365S0000000_12.get$arr$(908))) {
            if (c0t6g.LIZ != null && c0t6g.LIZIZ != null) {
                Long l = c0t6g.LIZIZ;
                Intrinsics.checkNotNull(l);
                long jLongValue2 = l.longValue();
                Long l2 = c0t6g.LIZ;
                Intrinsics.checkNotNull(l2);
                Long lValueOf = Long.valueOf(jLongValue2 - l2.longValue());
                if (lValueOf != null) {
                    jLongValue += lValueOf.longValue();
                }
            }
            throw new IllegalTimeRangeException();
        }
        return jLongValue;
    }

    public final void LIZ(EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        try {
            if (!this.LIZIZ) {
                return;
            }
            PublishNodeTag publishNodeTag = PublishNodeTag.PRE_UPLOAD_IMAGE_COMPILE_TASK;
            PublishNodeTag publishNodeTag2 = PublishNodeTag.PRE_UPLOAD_VIDEO_COMPILE_TASK;
            PublishNodeTag publishNodeTag3 = PublishNodeTag.PRE_UPLOAD_LOW_VERSION_COMPILE_TASK;
            PublishNodeTag publishNodeTag4 = PublishNodeTag.NORMAL_IMAGE_COMPILE_TASK;
            PublishNodeTag publishNodeTag5 = PublishNodeTag.NORMAL_VIDEO_COMPILE_TASK;
            PublishNodeTag publishNodeTag6 = PublishNodeTag.NORMAL_LOW_VERSION_COMPILE_TASK;
            PublishNodeTag[] publishNodeTagArr = {publishNodeTag, publishNodeTag2, publishNodeTag3, publishNodeTag4, publishNodeTag5, publishNodeTag6};
            PublishNodeTag[] publishNodeTagArr2 = {publishNodeTag, publishNodeTag4};
            PublishNodeTag[] publishNodeTagArr3 = {publishNodeTag2, publishNodeTag5};
            PublishNodeTag[] publishNodeTagArr4 = {publishNodeTag3, publishNodeTag6};
            PublishNodeTag publishNodeTag7 = PublishNodeTag.PRE_UPLOAD_IMAGE_UPLOAD_TASK;
            PublishNodeTag publishNodeTag8 = PublishNodeTag.PRE_UPLOAD_VIDEO_UPLOAD_TASK;
            PublishNodeTag publishNodeTag9 = PublishNodeTag.PRE_UPLOAD_LOW_VERSION_UPLOAD_TASK;
            PublishNodeTag publishNodeTag10 = PublishNodeTag.NORMAL_IMAGE_UPLOAD_TASK;
            PublishNodeTag publishNodeTag11 = PublishNodeTag.NORMAL_VIDEO_UPLOAD_TASK;
            PublishNodeTag publishNodeTag12 = PublishNodeTag.NORMAL_LOW_VERSION_UPLOAD_TASK;
            builder.appendParam(MapsKt__MapsKt.mapOf(TuplesKt.to("mixed_materials_compile_total_time", String.valueOf(LIZIZ(SetsKt__SetsKt.hashSetOf(publishNodeTagArr)))), TuplesKt.to("mixed_materials_compile_images_time", String.valueOf(LIZIZ(SetsKt__SetsKt.hashSetOf(publishNodeTagArr2)))), TuplesKt.to("mixed_materials_compile_videos_time", String.valueOf(LIZIZ(SetsKt__SetsKt.hashSetOf(publishNodeTagArr3)))), TuplesKt.to("mixed_materials_compile_low_versions_time", String.valueOf(LIZIZ(SetsKt__SetsKt.hashSetOf(publishNodeTagArr4)))), TuplesKt.to("mixed_materials_upload_total_time", String.valueOf(LIZIZ(SetsKt__SetsKt.hashSetOf(publishNodeTag7, publishNodeTag8, publishNodeTag9, publishNodeTag10, publishNodeTag11, publishNodeTag12)))), TuplesKt.to("mixed_materials_upload_images_time", String.valueOf(LIZIZ(SetsKt__SetsKt.hashSetOf(publishNodeTag7, publishNodeTag10)))), TuplesKt.to("mixed_materials_upload_videos_time", String.valueOf(LIZIZ(SetsKt__SetsKt.hashSetOf(publishNodeTag8, publishNodeTag11)))), TuplesKt.to("mixed_materials_upload_low_versions_time", String.valueOf(LIZIZ(SetsKt__SetsKt.hashSetOf(publishNodeTag9, publishNodeTag12))))));
            Result.m1866constructorimpl(builder);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wa.inf.ut.mix20", "aptim4m", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
