package kotlin.jvm.internal;

import X.AbstractC1335980klF;
import X.C1335420kkL;
import X.C1335950klC;
import X.C1335960klD;
import X.C1335970klE;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobEventHelper;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public class ALambdaS2S0310100_16 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS2S0310100_16 aLambdaS2S0310100_16, Object obj) {
        Throwable th = (Throwable) obj;
        C1335960klD c1335960klD = (C1335960klD) aLambdaS2S0310100_16.l2;
        Function2<? super Boolean, ? super Exception, Unit> function2 = (Function2) aLambdaS2S0310100_16.l1;
        boolean z = aLambdaS2S0310100_16.z3;
        C1335420kkL c1335420kkL = (C1335420kkL) aLambdaS2S0310100_16.l0;
        long j = aLambdaS2S0310100_16.j4;
        Intrinsics.checkNotNull(th);
        c1335960klD.LIZLLL(function2, z, c1335420kkL, j, th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS2S0310100_16 aLambdaS2S0310100_16, Object obj) {
        Throwable th = (Throwable) obj;
        C1335960klD c1335960klD = (C1335960klD) aLambdaS2S0310100_16.l2;
        Function2<? super Boolean, ? super Exception, Unit> function2 = (Function2) aLambdaS2S0310100_16.l1;
        boolean z = aLambdaS2S0310100_16.z3;
        C1335420kkL c1335420kkL = (C1335420kkL) aLambdaS2S0310100_16.l0;
        long j = aLambdaS2S0310100_16.j4;
        Intrinsics.checkNotNull(th);
        c1335960klD.LIZLLL(function2, z, c1335420kkL, j, th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0310100_16 aLambdaS2S0310100_16, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        Function2 function2 = (Function2) aLambdaS2S0310100_16.l1;
        if (function2 != null) {
            Boolean boolValueOf = Boolean.valueOf(aLambdaS2S0310100_16.z3);
            Intrinsics.checkNotNull(baseResponse);
            function2.invoke(boolValueOf, baseResponse);
        }
        C1335970klE c1335970klE = (C1335970klE) aLambdaS2S0310100_16.l2;
        C1335420kkL c1335420kkL = (C1335420kkL) aLambdaS2S0310100_16.l0;
        long j = aLambdaS2S0310100_16.j4;
        c1335970klE.getClass();
        Lazy lazy = TrendsDetailMobUtils.LIZ;
        TrendsDetailMobUtils.LJIILJJIL(c1335420kkL, System.currentTimeMillis() - j, ObjectExtKt.toInt(true));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0310100_16 aLambdaS2S0310100_16, Object obj) {
        Throwable th = (Throwable) obj;
        Function2 function2 = (Function2) aLambdaS2S0310100_16.l1;
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(aLambdaS2S0310100_16.z3), new Exception(th));
        }
        C1335970klE c1335970klE = (C1335970klE) aLambdaS2S0310100_16.l2;
        C1335420kkL c1335420kkL = (C1335420kkL) aLambdaS2S0310100_16.l0;
        long j = aLambdaS2S0310100_16.j4;
        c1335970klE.getClass();
        Lazy lazy = TrendsDetailMobUtils.LIZ;
        TrendsDetailMobUtils.LJIILJJIL(c1335420kkL, System.currentTimeMillis() - j, ObjectExtKt.toInt(false));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS2S0310100_16 aLambdaS2S0310100_16, Object obj) {
        C1335950klC c1335950klC = (C1335950klC) obj;
        C1335960klD c1335960klD = (C1335960klD) aLambdaS2S0310100_16.l2;
        Function2 function2 = (Function2) aLambdaS2S0310100_16.l1;
        boolean z = aLambdaS2S0310100_16.z3;
        C1335420kkL c1335420kkL = (C1335420kkL) aLambdaS2S0310100_16.l0;
        long j = aLambdaS2S0310100_16.j4;
        c1335960klD.getClass();
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(z), c1335950klC);
        }
        Lazy lazy = TrendsDetailMobUtils.LIZ;
        TrendsDetailMobUtils.LJIILJJIL(c1335420kkL, System.currentTimeMillis() - j, ObjectExtKt.toInt(true));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS2S0310100_16 aLambdaS2S0310100_16, Object obj) {
        C1335950klC c1335950klC = (C1335950klC) obj;
        C1335960klD c1335960klD = (C1335960klD) aLambdaS2S0310100_16.l2;
        Function2 function2 = (Function2) aLambdaS2S0310100_16.l1;
        boolean z = aLambdaS2S0310100_16.z3;
        C1335420kkL c1335420kkL = (C1335420kkL) aLambdaS2S0310100_16.l0;
        long j = aLambdaS2S0310100_16.j4;
        c1335960klD.getClass();
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(z), c1335950klC);
        }
        Lazy lazy = TrendsDetailMobUtils.LIZ;
        TrendsDetailMobUtils.LJIILJJIL(c1335420kkL, System.currentTimeMillis() - j, ObjectExtKt.toInt(true));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S0310100_16 aLambdaS2S0310100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = StickPointMobEventHelper.LIZ();
        eventMapBuilderLIZ.appendParam("content_duration_ms", ((Ref.LongRef) aLambdaS2S0310100_16.l0).element);
        eventMapBuilderLIZ.appendParam("edit_duration", aLambdaS2S0310100_16.j4);
        eventMapBuilderLIZ.appendParam("is_edit", aLambdaS2S0310100_16.z3 ? 1 : 0);
        eventMapBuilderLIZ.appendParam("edit_type", "single");
        eventMapBuilderLIZ.appendParam("video_cnt", ((List) aLambdaS2S0310100_16.l2).size() - ((Ref.IntRef) aLambdaS2S0310100_16.l1).element);
        eventMapBuilderLIZ.appendParam("pic_cnt", ((Ref.IntRef) aLambdaS2S0310100_16.l1).element);
        int i = 1;
        if (((List) aLambdaS2S0310100_16.l2).size() <= 1) {
            i = 0;
        }
        eventMapBuilderLIZ.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0000: IPUT (r9 I:int), (r2 I:kotlin.jvm.internal.ALambdaS2S0310100_16) (LINE:100859904) kotlin.jvm.internal.ALambdaS2S0310100_16.$t int, block:B:2:0x0000 */
    public ALambdaS2S0310100_16(C1335960klD c1335960klD, C1335960klD c1335960klD2, Function2<? super Boolean, ? super AbstractC1335980klF, Unit> function2, boolean z, C1335420kkL c1335420kkL, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l2 = c1335960klD;
        this.l1 = c1335960klD2;
        this.z3 = function2;
        this.l0 = z;
        this.j4 = c1335420kkL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:boolean), (r1 I:kotlin.jvm.internal.ALambdaS2S0310100_16) (LINE:100925447) kotlin.jvm.internal.ALambdaS2S0310100_16.z3 boolean, block:B:2:0x0000 */
    public ALambdaS2S0310100_16(Ref.LongRef longRef, Ref.LongRef longRef2, long j, boolean z, List<? extends VideoSegment> list, Ref.IntRef intRef) {
        boolean z2;
        super(1);
        this.$t = intRef;
        this.l0 = longRef;
        this.j4 = longRef2;
        this.z3 = z2;
        this.l2 = z;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0000: IPUT (r9 I:int), (r2 I:kotlin.jvm.internal.ALambdaS2S0310100_16) (LINE:100990976) kotlin.jvm.internal.ALambdaS2S0310100_16.$t int, block:B:2:0x0000 */
    public ALambdaS2S0310100_16(Function2 function2, Function2<? super Boolean, ? super BaseResponse, Unit> function22, boolean z, C1335970klE c1335970klE, C1335420kkL c1335420kkL, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l1 = function2;
        this.z3 = function22;
        this.l2 = z;
        this.l0 = c1335970klE;
        this.j4 = c1335420kkL;
    }
}
