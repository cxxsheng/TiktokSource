package com.bytedance.ies.ugc.aweme.learning.utils.mob;

import com.bytedance.ies.ugc.aweme.learning.experiment.LearningFeedListNewChunkExperiment;
import com.bytedance.ies.ugc.aweme.learning.manager.LearningFeedFirstDataManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.xtab.XTabService;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class LearningLaunchStatistics implements ILearningLaunchStatistics {
    public static volatile LearningLaunchStatistics LJIJI;
    public int LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public int LJIILLIIL;
    public long LJIIZILJ;
    public boolean LJIJ;
    public String LJFF = "";
    public String LJI = "";
    public final Map<String, Object> LJIIJJI = new LinkedHashMap();
    public final AtomicBoolean LJIIL = new AtomicBoolean(false);

    public static LearningLaunchStatistics LJIILIIL() {
        if (LJIJI == null) {
            synchronized (LearningLaunchStatistics.class) {
                if (LJIJI == null) {
                    LJIJI = new LearningLaunchStatistics();
                }
            }
        }
        return LJIJI;
    }

    public static long LJIILJJIL(long j, long j2) {
        if (j == 0 || j2 == 0) {
            return -1L;
        }
        return j - j2;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.utils.mob.ILearningLaunchStatistics
    public final void LIZLLL() {
        this.LJIILLIIL = 1;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.utils.mob.ILearningLaunchStatistics
    public final Map<String, Object> getExtraMap() {
        return this.LJIIJJI;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.utils.mob.ILearningLaunchStatistics
    public final void LIZ() {
        this.LJ = System.currentTimeMillis();
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.utils.mob.ILearningLaunchStatistics
    public final void LIZIZ() {
        this.LJII = System.currentTimeMillis();
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.utils.mob.ILearningLaunchStatistics
    public final boolean LJII() {
        return this.LJIIL.get();
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.utils.mob.ILearningLaunchStatistics
    public final void LJIIIIZZ() {
        this.LJIIZILJ = 1L;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.utils.mob.ILearningLaunchStatistics
    public final void LJIIIZ() {
        this.LIZIZ = System.currentTimeMillis();
    }

    public static ILearningLaunchStatistics LJIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILearningLaunchStatistics.class, false);
        if (serviceFromMap != null) {
            return (ILearningLaunchStatistics) serviceFromMap;
        }
        return LJIILIIL();
    }

    public final String toString() {
        return "LearningLaunchStatistics(visibleToUser=" + this.LIZ + ", parseBeanEndTime=" + this.LIZIZ + ", requestEndTimeStamp=" + this.LIZJ + ", requestStartTimeStamp=" + this.LIZLLL + ", bindTimeStamp=" + this.LJ + ", enterFrom='" + this.LJFF + "', enterMethod='" + this.LJI + "', channelId=0, fragmentOnCreate=" + this.LJII + ", cacheCoverLoadStartTimeStamp=" + this.LJIIIIZZ + ", netCoverLoadStartTimeStamp=" + this.LJIIIZ + ", cacheCoverLoadEndTimeStamp=" + this.LJIIJ + ", extraMap=" + this.LJIIJJI + ", reported=" + this.LJIIL + ", netCoverLoadEndTimeStamp=" + this.LJIILIIL + ", cacheVideoPlayTimeStamp=" + this.LJIILJJIL + ", netVideoPlayTimeStamp=" + this.LJIILL + ", usedCache=" + this.LJIILLIIL + ", cacheRequestDuration=0, cacheOptimizeEnable=" + this.LJIIZILJ + ", left=" + this.LJIJ + ')';
    }

    public final void LJIILL() {
        String str;
        long jCurrentTimeMillis;
        if (this.LJIIL.getAndSet(true)) {
            return;
        }
        String enterFrom = this.LJFF;
        String enterMethod = this.LJI;
        long jLJIILJJIL = LJIILJJIL(this.LJIIJ, this.LJII);
        long jLJIILJJIL2 = LJIILJJIL(this.LJIILJJIL, this.LJII);
        long jLJIILJJIL3 = LJIILJJIL(this.LJIILIIL, this.LJII);
        long jLJIILJJIL4 = LJIILJJIL(this.LJIILL, this.LJII);
        long jLJIILJJIL5 = LJIILJJIL(this.LJ, this.LJII);
        long jLJIILJJIL6 = LJIILJJIL(this.LIZIZ, this.LIZLLL);
        long jLJIILJJIL7 = LJIILJJIL(this.LIZIZ, this.LIZJ);
        long jLJIILJJIL8 = LJIILJJIL(this.LJIIJ, this.LJIIIIZZ);
        long jLJIILJJIL9 = LJIILJJIL(this.LJIILIIL, this.LJIIIZ);
        long j = this.LJIIJ;
        long j2 = this.LJ;
        long jMax = Math.max(0L, Math.max(j - j2, this.LIZIZ - j2));
        long jLJIILJJIL10 = LJIILJJIL(this.LJIILIIL, this.LIZIZ);
        int i = this.LIZ;
        int i2 = this.LJIILLIIL;
        Map<String, Object> map = this.LJIIJJI;
        int i3 = 1;
        if (((Number) LearningFeedListNewChunkExperiment.LIZ.getValue()).intValue() != 1) {
            i3 = 0;
        }
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("total_duration", jLJIILJJIL);
        eventMapBuilderNewBuilder.appendParam("first_frame_total_duration", jLJIILJJIL2);
        eventMapBuilderNewBuilder.appendParam("net_cover_total_duration", jLJIILJJIL3);
        eventMapBuilderNewBuilder.appendParam("net_first_frame_total_duration", jLJIILJJIL4);
        eventMapBuilderNewBuilder.appendParam("transition_duration", jLJIILJJIL5);
        eventMapBuilderNewBuilder.appendParam("request_duration", jLJIILJJIL6);
        eventMapBuilderNewBuilder.appendParam("analysis_duration", jLJIILJJIL7);
        eventMapBuilderNewBuilder.appendParam("cover_duration", jLJIILJJIL8);
        eventMapBuilderNewBuilder.appendParam("net_cover_duration", jLJIILJJIL9);
        eventMapBuilderNewBuilder.appendParam("waiting_duration", jMax);
        eventMapBuilderNewBuilder.appendParam("is_appearing", i);
        eventMapBuilderNewBuilder.appendParam("used_cache", i2);
        if (Intrinsics.areEqual(XTabService.INSTANCE.getShowingXTabChannel(), "learn")) {
            str = "xtab";
        } else {
            str = "xtab_second";
        }
        eventMapBuilderNewBuilder.appendParam("enter_position", str);
        Long l = LearningFeedFirstDataManager.LJI;
        if (l == null) {
            jCurrentTimeMillis = 0;
        } else {
            jCurrentTimeMillis = (System.currentTimeMillis() - l.longValue()) / 1000;
        }
        eventMapBuilderNewBuilder.appendParam("cache_request_duration", jCurrentTimeMillis);
        eventMapBuilderNewBuilder.appendParam("bean_to_cover_end", jLJIILJJIL10);
        eventMapBuilderNewBuilder.appendParam("use_chunk", i3);
        if (map != null) {
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("learning_launch_statistics", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMob", "com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMob", "mobLearningLaunchStatistics", "(Ljava/lang/String;Ljava/lang/String;JJJJJJJJJJJIIZLjava/util/Map;)V", "0");
        this.LJFF = "";
        this.LJI = "";
        this.LIZ = 0;
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
        this.LJ = 0L;
        this.LJII = 0L;
        this.LJIIIIZZ = 0L;
        this.LJIILLIIL = 0;
        this.LJIIZILJ = 0L;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.utils.mob.ILearningLaunchStatistics
    public final void LJI(long j) {
        this.LIZLLL = j;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.utils.mob.ILearningLaunchStatistics
    public final void LJIIJ(long j) {
        this.LIZJ = j;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.utils.mob.ILearningLaunchStatistics
    public final void LJ(boolean z) {
        if (z) {
            this.LJIIIIZZ = System.currentTimeMillis();
        } else {
            this.LJIIIZ = System.currentTimeMillis();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.utils.mob.ILearningLaunchStatistics
    public final void LJIIJJI(boolean z) {
        int i = 1;
        if (!z || this.LJIJ) {
            this.LJIJ = true;
            i = 0;
        }
        this.LIZ = i;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.utils.mob.ILearningLaunchStatistics
    public final void LIZJ(boolean z) {
        if (z) {
            this.LJIILJJIL = System.currentTimeMillis();
        } else {
            this.LJIILL = System.currentTimeMillis();
            LJIILL();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.utils.mob.ILearningLaunchStatistics
    public final void LJFF(boolean z) {
        if (z) {
            this.LJIIJ = System.currentTimeMillis();
            return;
        }
        this.LJIILIIL = System.currentTimeMillis();
        if (!Intrinsics.areEqual(((LinkedHashMap) this.LJIIJJI).get("net_report_type"), (Object) 0)) {
            return;
        }
        LJIILL();
    }
}
