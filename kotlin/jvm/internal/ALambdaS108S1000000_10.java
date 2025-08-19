package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ecom.pigeon.base.thread.MonitorExecutor$EventThreadFactory;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.teen.recommendfeed.precache.TeenCacheHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public class ALambdaS108S1000000_10 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS108S1000000_10 aLambdaS108S1000000_10) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS108S1000000_10.s0);
        sb.append("-pool-");
        sb.append(MonitorExecutor$EventThreadFactory.d.getAndIncrement());
        sb.append("-thread-");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS108S1000000_10 aLambdaS108S1000000_10) {
        AtomicBoolean atomicBoolean = TeenCacheHelper.LIZIZ;
        if (!atomicBoolean.get()) {
            atomicBoolean.set(true);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("source_id", aLambdaS108S1000000_10.s0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_video_cache_hit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.recommendfeed.precache.TeenCacheHelper", "com.ss.android.ugc.aweme.teen.recommendfeed.precache.TeenCacheHelper$mobVideoCacheHit$1", "invoke", "()V", "0");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS108S1000000_10(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
