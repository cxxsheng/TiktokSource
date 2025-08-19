package kotlin.jvm.internal;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.scan.result.CommonScanItem;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS1S0220100_16 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l0;
    public Object l1;
    public boolean z2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0220100_16 aLambdaS1S0220100_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[8];
        String species = ((CommonScanItem) aLambdaS1S0220100_16.l0).getSpecies();
        String str2 = "";
        if (species == null) {
            species = "";
        }
        pairArr[0] = TuplesKt.to("reality_type", species);
        String label = ((CommonScanItem) aLambdaS1S0220100_16.l0).getLabel();
        if (label != null) {
            str2 = label;
        }
        pairArr[1] = TuplesKt.to("reality_tag_name", str2);
        pairArr[2] = TuplesKt.to("track_id", String.valueOf(((CommonScanItem) aLambdaS1S0220100_16.l0).getTrack_id()));
        pairArr[3] = TuplesKt.to("enter_from", ScanMobHelper.LIZIZ());
        pairArr[4] = TuplesKt.to("reality_id", ScanMobHelper.LJI);
        pairArr[5] = TuplesKt.to("duration", String.valueOf(aLambdaS1S0220100_16.j4 - ScanMobHelper.LIZJ));
        pairArr[6] = TuplesKt.to("is_green", String.valueOf(aLambdaS1S0220100_16.z3));
        if (aLambdaS1S0220100_16.z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[7] = TuplesKt.to("is_first_show", str);
        Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Long l = (Long) aLambdaS1S0220100_16.l1;
        long j = aLambdaS1S0220100_16.j4;
        if (l != null) {
            mapMutableMapOf.put("show_duration", String.valueOf(j - l.longValue()));
        }
        creativeMobEvent.appendParam(mapMutableMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0220100_16 aLambdaS1S0220100_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[9];
        String species = ((CommonScanItem) aLambdaS1S0220100_16.l0).getSpecies();
        String str2 = "";
        if (species == null) {
            species = "";
        }
        pairArr[0] = TuplesKt.to("reality_type", species);
        String label = ((CommonScanItem) aLambdaS1S0220100_16.l0).getLabel();
        if (label != null) {
            str2 = label;
        }
        pairArr[1] = TuplesKt.to("reality_tag_name", str2);
        pairArr[2] = TuplesKt.to("track_id", String.valueOf(((CommonScanItem) aLambdaS1S0220100_16.l0).getTrack_id()));
        pairArr[3] = TuplesKt.to("enter_from", ScanMobHelper.LIZIZ());
        pairArr[4] = TuplesKt.to("reality_id", ScanMobHelper.LJI);
        pairArr[5] = TuplesKt.to("duration", String.valueOf(aLambdaS1S0220100_16.j4 - ScanMobHelper.LIZJ));
        pairArr[6] = TuplesKt.to("is_green", String.valueOf(aLambdaS1S0220100_16.z3));
        if (aLambdaS1S0220100_16.z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[7] = TuplesKt.to("is_first_show", str);
        pairArr[8] = TuplesKt.to("tab_name", ScanMobHelper.LIZLLL());
        Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Long l = (Long) aLambdaS1S0220100_16.l1;
        long j = aLambdaS1S0220100_16.j4;
        if (l != null) {
            mapMutableMapOf.put("show_duration", String.valueOf(j - l.longValue()));
        }
        creativeMobEvent.appendParam(mapMutableMapOf);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0220100_16(CommonScanItem commonScanItem, long j, boolean z, boolean z2, Long l, int i) {
        super(1);
        this.$t = i;
        this.l0 = commonScanItem;
        this.j4 = j;
        this.z3 = z;
        this.z2 = z2;
        this.l1 = l;
    }
}
