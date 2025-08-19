package kotlin.jvm.internal;

import X.C687130Qqa;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS3S2010000_16 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S2010000_16 aLambdaS3S2010000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_stream", aLambdaS3S2010000_16.z2 ? 1 : 0);
        creativeMobEvent.appendParam("music_id", aLambdaS3S2010000_16.s1);
        creativeMobEvent.appendParam("status", "error");
        creativeMobEvent.appendParam("msg", aLambdaS3S2010000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S2010000_16 aLambdaS3S2010000_16, Object obj) {
        C687130Qqa setState = (C687130Qqa) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C687130Qqa.LIZ(setState, null, null, new UIEvent(new Triple(Boolean.valueOf(aLambdaS3S2010000_16.z2), aLambdaS3S2010000_16.s1, aLambdaS3S2010000_16.s0)), null, null, 959);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S2010000_16 aLambdaS3S2010000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("enter_from", ScanMobHelper.LIZIZ());
        pairArr[1] = TuplesKt.to("tab_name", aLambdaS3S2010000_16.s0);
        pairArr[2] = TuplesKt.to("to_status", aLambdaS3S2010000_16.s1);
        if (aLambdaS3S2010000_16.z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[3] = TuplesKt.to("is_permanent", str);
        creativeMobEvent.appendParam(MapsKt__MapsKt.mutableMapOf(pairArr));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2010000_16(String str, String str2, boolean z, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2010000_16(boolean z, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.s1 = str;
        this.s0 = str2;
    }
}
