package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveUIContainer;
import com.bytedance.unisus.uniservice.IUnisusService;
import com.bytedance.unisus.uniservice.UnisusServiceManager;
import com.bytedance.unisus.uniservice.settings.UnisusSettings;
import com.bytedance.unisus.uniservice.tracker.UnisusTrackerService;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public class ALambdaS11S0110100_11 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S0110100_11 aLambdaS11S0110100_11) {
        ((GLiveUIContainer) aLambdaS11S0110100_11.l0).getMUIPanel$minigame_ext_live_stream_release().updateNormalMessage(aLambdaS11S0110100_11.j2, aLambdaS11S0110100_11.z1);
        ((GLiveUIContainer) aLambdaS11S0110100_11.l0).run();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S0110100_11 aLambdaS11S0110100_11) {
        String str;
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("index", String.valueOf(((UnisusSettings) aLambdaS11S0110100_11.l0).parseIndex.getAndIncrement()));
        if (aLambdaS11S0110100_11.z1) {
            str = "success";
        } else {
            str = "fail";
        }
        pairArr[1] = TuplesKt.to("result", str);
        pairArr[2] = TuplesKt.to("type", "parse");
        pairArr[3] = TuplesKt.to("duration", String.valueOf(aLambdaS11S0110100_11.j2));
        pairArr[4] = TuplesKt.to("bdp_id", ((UnisusSettings) aLambdaS11S0110100_11.l0).id);
        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        IUnisusService iUnisusService = UnisusServiceManager.serviceInstanceMap.get(UnisusTrackerService.class);
        if (iUnisusService != null) {
            ((UnisusTrackerService) iUnisusService).trackerEvent("mp_settings_read_write_result", mapMapOf);
            return Unit.INSTANCE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UnisusTrackerService.class.getName());
        sb.append(" must register service before");
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0110100_11(UnisusSettings unisusSettings, boolean z, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = unisusSettings;
        this.z1 = z;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0110100_11(GLiveUIContainer gLiveUIContainer, long j, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = gLiveUIContainer;
        this.j2 = j;
        this.z1 = z;
    }
}
