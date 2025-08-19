package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.inspire.detail.RecordInspireBottomPresenterLogic;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S0111100_9 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public long j3;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0111100_9 aLambdaS0S0111100_9, Object obj) {
        ((RecordInspireBottomPresenterLogic) aLambdaS0S0111100_9.l0).LJIILJJIL(aLambdaS0S0111100_9.z1);
        ((RecordInspireBottomPresenterLogic) aLambdaS0S0111100_9.l0).LJIIL(aLambdaS0S0111100_9.z1);
        RecordInspireBottomPresenterLogic.LJIIIZ((RecordInspireBottomPresenterLogic) aLambdaS0S0111100_9.l0, false, String.valueOf(aLambdaS0S0111100_9.j3), aLambdaS0S0111100_9.i2, !aLambdaS0S0111100_9.z1, -1, ((Throwable) obj).getMessage(), 64);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0111100_9 aLambdaS0S0111100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((InspireRVAdapter) aLambdaS0S0111100_9.l0).d.LIZIZ);
        creativeMobEvent.appendParam("shoot_way", ((InspireRVAdapter) aLambdaS0S0111100_9.l0).d.LIZ);
        creativeMobEvent.appendParam("shoot_enter_from", ((InspireRVAdapter) aLambdaS0S0111100_9.l0).d.LIZLLL);
        creativeMobEvent.appendParam("enter_from", "inspiration_page");
        creativeMobEvent.appendParam("category_name", ((InspireRVAdapter) aLambdaS0S0111100_9.l0).b.getName());
        creativeMobEvent.appendParam("category_id", ((InspireRVAdapter) aLambdaS0S0111100_9.l0).b.getId());
        creativeMobEvent.appendParam("preload", aLambdaS0S0111100_9.z1 ? 1 : 0);
        creativeMobEvent.appendParam("duration", aLambdaS0S0111100_9.j3);
        int i = aLambdaS0S0111100_9.i2;
        if (i >= 0) {
            creativeMobEvent.appendParam("first_cell_material_type", i);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0111100_9(RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic, boolean z, long j, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = recordInspireBottomPresenterLogic;
        this.z1 = z;
        this.j3 = j;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0111100_9(InspireRVAdapter inspireRVAdapter, boolean z, long j, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = inspireRVAdapter;
        this.z1 = z;
        this.j3 = j;
        this.i2 = i;
    }
}
