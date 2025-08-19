package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class ALambdaS75S0010000_16 extends Lambda implements Function2 {
    public final int $t;
    public boolean z0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0010000_16(boolean z, int i) {
        super(2);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS75S0010000_16 aLambdaS75S0010000_16, Object obj, Object obj2) {
        Observable fetcher = (Observable) obj;
        Observable cache = (Observable) obj2;
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        Intrinsics.checkNotNullParameter(cache, "cache");
        if (!aLambdaS75S0010000_16.z0) {
            Observable observableSwitchIfEmpty = cache.switchIfEmpty(fetcher);
            Intrinsics.checkNotNull(observableSwitchIfEmpty);
            return observableSwitchIfEmpty;
        }
        return fetcher;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS75S0010000_16 aLambdaS75S0010000_16, Object obj, Object obj2) {
        final boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        final boolean z = aLambdaS75S0010000_16.z0;
        CreativeMonitorExperiment.LJII("tool_performance_4k_video_select", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt$monitor4KVideoSelect$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("is_4k_enable", Boolean.TRUE);
                creativeMobEvent.appendParam("is_4k_video", Boolean.valueOf(zBooleanValue));
                creativeMobEvent.appendParam("is_success", Boolean.valueOf(z));
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }
}
