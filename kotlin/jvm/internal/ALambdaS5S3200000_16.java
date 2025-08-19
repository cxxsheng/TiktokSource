package kotlin.jvm.internal;

import X.C0RPV;
import X.C0RPW;
import X.C757910ThS;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS5S3200000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S3200000_16 aLambdaS5S3200000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ShortVideoContext shortVideoContext = ((C0RPV) aLambdaS5S3200000_16.l4).LIZ;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("video_source", aLambdaS5S3200000_16.s2);
        String str = aLambdaS5S3200000_16.s1;
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("tab_name", str);
        pairArr[2] = TuplesKt.to("prop_id", ((Effect) aLambdaS5S3200000_16.l3).getEffectId());
        pairArr[3] = TuplesKt.to("click_content", aLambdaS5S3200000_16.s0);
        creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) C757910ThS.LJ(shortVideoContext, pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S3200000_16 aLambdaS5S3200000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ShortVideoContext shortVideoContext = ((C0RPV) aLambdaS5S3200000_16.l4).LIZ;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("video_source", aLambdaS5S3200000_16.s2);
        String str = aLambdaS5S3200000_16.s1;
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("tab_name", str);
        pairArr[2] = TuplesKt.to("prop_id", ((Effect) aLambdaS5S3200000_16.l3).getEffectId());
        pairArr[3] = TuplesKt.to("click_content", aLambdaS5S3200000_16.s0);
        creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) C757910ThS.LJ(shortVideoContext, pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS5S3200000_16 aLambdaS5S3200000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ShortVideoContext shortVideoContext = ((C0RPW) aLambdaS5S3200000_16.l4).LIZ;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("picture_source", aLambdaS5S3200000_16.s2);
        String str = aLambdaS5S3200000_16.s1;
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("tab_name", str);
        pairArr[2] = TuplesKt.to("prop_id", ((Effect) aLambdaS5S3200000_16.l3).getEffectId());
        pairArr[3] = TuplesKt.to("click_content", aLambdaS5S3200000_16.s0);
        creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) C757910ThS.LJ(shortVideoContext, pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS5S3200000_16 aLambdaS5S3200000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ShortVideoContext shortVideoContext = ((C0RPW) aLambdaS5S3200000_16.l4).LIZ;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("picture_source", aLambdaS5S3200000_16.s2);
        String str = aLambdaS5S3200000_16.s1;
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("tab_name", str);
        pairArr[2] = TuplesKt.to("prop_id", ((Effect) aLambdaS5S3200000_16.l3).getEffectId());
        pairArr[3] = TuplesKt.to("click_content", aLambdaS5S3200000_16.s0);
        creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) C757910ThS.LJ(shortVideoContext, pairArr));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S3200000_16(C0RPV c0rpv, String str, String str2, Effect effect, String str3, int i) {
        super(1);
        this.$t = i;
        this.l4 = c0rpv;
        this.s2 = str;
        this.s1 = str2;
        this.l3 = effect;
        this.s0 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S3200000_16(C0RPW c0rpw, String str, String str2, Effect effect, String str3, int i) {
        super(1);
        this.$t = i;
        this.l4 = c0rpw;
        this.s2 = str;
        this.s1 = str2;
        this.l3 = effect;
        this.s0 = str3;
    }
}
