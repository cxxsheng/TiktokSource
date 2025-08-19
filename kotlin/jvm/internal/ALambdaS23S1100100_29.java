package kotlin.jvm.internal;

import X.AbstractC1368600lbr;
import X.C2243941ClR;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.aweme.im.face2face.group.F2fGroupCreateFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS23S1100100_29 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS23S1100100_29 aLambdaS23S1100100_29, Object obj) {
        AbstractC1368600lbr abstractC1368600lbr = (AbstractC1368600lbr) aLambdaS23S1100100_29.l1;
        if (abstractC1368600lbr != null) {
            abstractC1368600lbr.LJFF(System.currentTimeMillis() - aLambdaS23S1100100_29.j2, aLambdaS23S1100100_29.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS23S1100100_29 aLambdaS23S1100100_29, Object obj) {
        Exception exc;
        Throwable th = (Throwable) obj;
        AbstractC1368600lbr abstractC1368600lbr = (AbstractC1368600lbr) aLambdaS23S1100100_29.l1;
        if (abstractC1368600lbr != null) {
            String str = aLambdaS23S1100100_29.s0;
            long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS23S1100100_29.j2;
            if (th instanceof Exception) {
                exc = (Exception) th;
            } else {
                exc = null;
            }
            abstractC1368600lbr.LJ(str, jCurrentTimeMillis, exc, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS23S1100100_29 aLambdaS23S1100100_29, Object obj) {
        int size;
        List<SummonFriendItem> items;
        SummonFriendList summonFriendList = (SummonFriendList) obj;
        C2243941ClR c2243941ClR = (C2243941ClR) aLambdaS23S1100100_29.l1;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS23S1100100_29.j2;
        c2243941ClR.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mention_sug_api_cost", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.mention.model.DiscoverMentionModel", "com.ss.android.ugc.aweme.interaction.mention.model.DiscoverMentionModel", "sendReqDurationMob", "(Ljava/lang/String;J)V", "0");
        C2243941ClR c2243941ClR2 = (C2243941ClR) aLambdaS23S1100100_29.l1;
        String str = aLambdaS23S1100100_29.s0;
        if (summonFriendList != null && (items = summonFriendList.getItems()) != null) {
            size = items.size();
        } else {
            size = 0;
        }
        c2243941ClR2.getClass();
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("keyword", str);
        eventMapBuilderNewBuilder2.appendParam("size", size);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mention_sug_api_success", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.interaction.mention.model.DiscoverMentionModel", "com.ss.android.ugc.aweme.interaction.mention.model.DiscoverMentionModel", "sendReqSuccessMob", "(Ljava/lang/String;Ljava/lang/String;I)V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0189  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS23S1100100_29 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS23S1100100_29.invoke$0(kotlin.jvm.internal.ALambdaS23S1100100_29, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S1100100_29(C2243941ClR c2243941ClR, long j, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2243941ClR;
        this.j2 = j;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S1100100_29(AbstractC1368600lbr abstractC1368600lbr, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = abstractC1368600lbr;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S1100100_29(F2fGroupCreateFragment f2fGroupCreateFragment, long j, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = f2fGroupCreateFragment;
        this.j2 = j;
        this.s0 = str;
    }
}
