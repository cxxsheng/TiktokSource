package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.memories.utils.AnnualMemoryDataUtil;
import com.ss.android.ugc.aweme.services.composer.edit.MusicDsl;
import com.ss.android.ugc.aweme.services.composer.flow.result.ImEditFlowResult;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.story.shootvideo.edit.IMEditUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.music.MusicConfigStrategy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS17S0000100_12 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S0000100_12(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S0000100_12 aLambdaS17S0000100_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("storage", aLambdaS17S0000100_12.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS17S0000100_12 aLambdaS17S0000100_12, Object obj) {
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setMusicId(String.valueOf(aLambdaS17S0000100_12.j0));
        music.setStrategy(MusicConfigStrategy.Specify);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS17S0000100_12 aLambdaS17S0000100_12, Object obj) {
        com.ss.android.ugc.aweme.services.composer.camera.MusicDsl music = (com.ss.android.ugc.aweme.services.composer.camera.MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setOriginalClipId(String.valueOf(aLambdaS17S0000100_12.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS17S0000100_12 aLambdaS17S0000100_12, Object obj) {
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setMusicId(String.valueOf(aLambdaS17S0000100_12.j0));
        music.setStrategy(MusicConfigStrategy.Specify);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS17S0000100_12 aLambdaS17S0000100_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        long jCurrentTimeMillis = 0;
        if (aLambdaS17S0000100_12.j0 > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS17S0000100_12.j0;
        }
        creativeMobEvent.appendParam("duration", jCurrentTimeMillis);
        creativeMobEvent.appendParam("shoot_way", "comment_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS17S0000100_12 aLambdaS17S0000100_12, Object obj) {
        ImEditFlowResult it = (ImEditFlowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ImEditOutData imEditOutData = it.getImEditOutData();
        if (imEditOutData != null) {
            long j = aLambdaS17S0000100_12.j0;
            if (imEditOutData.getImFinishActivity()) {
                EventBusWrapper.post(imEditOutData);
            }
            IMEditUtils.LIZJ(imEditOutData, j);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startImShootEdit finish, imEditOutData ");
        sb.append(it.getImEditOutData());
        CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S0000100_12 aLambdaS17S0000100_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        long jCurrentTimeMillis = System.currentTimeMillis();
        AnnualMemoryDataUtil annualMemoryDataUtil = AnnualMemoryDataUtil.LIZ;
        creativeMobEvent.appendParam("total", jCurrentTimeMillis - AnnualMemoryDataUtil.LJ);
        creativeMobEvent.appendParam("is_cache", Boolean.valueOf(AnnualMemoryDataUtil.LJII));
        creativeMobEvent.appendParam("memory_type", AnnualMemoryDataUtil.LJIIJ);
        creativeMobEvent.appendParam("aggregate_cost", AnnualMemoryDataUtil.LJIIIIZZ);
        creativeMobEvent.appendParam("aggregate_time_out", Boolean.valueOf(AnnualMemoryDataUtil.LJIIIZ));
        creativeMobEvent.appendParam("res_download_time", 0);
        creativeMobEvent.appendParam("is_template_cache", Boolean.valueOf(AnnualMemoryDataUtil.LJI));
        creativeMobEvent.appendParam("template_download_cost", AnnualMemoryDataUtil.LJFF);
        creativeMobEvent.appendParam("template_apply_cost", aLambdaS17S0000100_12.j0);
        return Unit.INSTANCE;
    }
}
