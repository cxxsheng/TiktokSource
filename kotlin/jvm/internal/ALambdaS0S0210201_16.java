package kotlin.jvm.internal;

import X.C1369280lcx;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterUIComponent;
import com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIComponent;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS0S0210201_16 extends Lambda implements Function1 {
    public final int $t;
    public float f5;
    public long j3;
    public long j4;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0210201_16 aLambdaS0S0210201_16, Object obj) {
        Integer numValueOf;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS0S0210201_16.j3 - aLambdaS0S0210201_16.j4);
        creativeMobEvent.appendParam("ts_start", aLambdaS0S0210201_16.j4);
        creativeMobEvent.appendParam("ts_end", aLambdaS0S0210201_16.j3);
        FilterBean filterBean = (FilterBean) aLambdaS0S0210201_16.l0;
        if (filterBean != null) {
            numValueOf = Integer.valueOf(filterBean.getId());
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("filter_id", numValueOf);
        creativeMobEvent.appendParam("filter_intensity", Float.valueOf(aLambdaS0S0210201_16.f5));
        creativeMobEvent.appendParam("use_cache", ObjectExtKt.toInt(aLambdaS0S0210201_16.z2));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniFilterUIComponent) aLambdaS0S0210201_16.l1).getCreationData()));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniFilterUIComponent) aLambdaS0S0210201_16.l1).getCreationData()));
        creativeMobEvent.appendParam("shoot_way", ((InfiniFilterUIComponent) aLambdaS0S0210201_16.l1).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", ((InfiniFilterUIComponent) aLambdaS0S0210201_16.l1).getCreationData().getEditReportModel().getEnterFrom());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0210201_16 aLambdaS0S0210201_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS0S0210201_16.j3 - aLambdaS0S0210201_16.j4);
        creativeMobEvent.appendParam("ts_start", aLambdaS0S0210201_16.j4);
        creativeMobEvent.appendParam("ts_end", aLambdaS0S0210201_16.j3);
        creativeMobEvent.appendParam("filter_id", ((C1369280lcx) aLambdaS0S0210201_16.l0).LIZLLL.LIZ);
        creativeMobEvent.appendParam("filter_intensity", Float.valueOf(aLambdaS0S0210201_16.f5));
        creativeMobEvent.appendParam("use_cache", ObjectExtKt.toInt(aLambdaS0S0210201_16.z2));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((FilterUIComponent) aLambdaS0S0210201_16.l1).getCreationData()));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((FilterUIComponent) aLambdaS0S0210201_16.l1).getCreationData()));
        creativeMobEvent.appendParam("shoot_way", ((FilterUIComponent) aLambdaS0S0210201_16.l1).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", ((FilterUIComponent) aLambdaS0S0210201_16.l1).getCreationData().getEditReportModel().getEnterFrom());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0210201_16(long j, long j2, C1369280lcx c1369280lcx, float f, boolean z, FilterUIComponent filterUIComponent, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.j4 = j2;
        this.l0 = c1369280lcx;
        this.f5 = f;
        this.z2 = z;
        this.l1 = filterUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0210201_16(long j, long j2, FilterBean filterBean, float f, boolean z, InfiniFilterUIComponent infiniFilterUIComponent, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.j4 = j2;
        this.l0 = filterBean;
        this.f5 = f;
        this.z2 = z;
        this.l1 = infiniFilterUIComponent;
    }
}
