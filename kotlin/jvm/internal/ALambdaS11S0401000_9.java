package kotlin.jvm.internal;

import X.C0GV9;
import X.C0GVA;
import X.C421110GWk;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelComponent;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS11S0401000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S0401000_9 aLambdaS11S0401000_9, Object obj) {
        C0GV9 setState = (C0GV9) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0GV9.LIZ(setState, null, null, null, false, false, (List) aLambdaS11S0401000_9.l2, new C0GVA(aLambdaS11S0401000_9.i4, ((AICreationCreatePanelComponent) aLambdaS11S0401000_9.l3).getState().LIZJ.size(), (List) aLambdaS11S0401000_9.l1, (List) aLambdaS11S0401000_9.l0), 639);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S0401000_9 aLambdaS11S0401000_9, Object obj) {
        String strJoinToString$default;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((ShortVideoContext) aLambdaS11S0401000_9.l3).F);
        creativeMobEvent.appendParam("shoot_way", ((ShortVideoContext) aLambdaS11S0401000_9.l3).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("status", aLambdaS11S0401000_9.i4);
        List list = (List) aLambdaS11S0401000_9.l1;
        if (list != null) {
            creativeMobEvent.appendParam("fetch_prop_ids_origin", CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            creativeMobEvent.appendParam("fetch_list_size", list.size());
        }
        List list2 = (List) aLambdaS11S0401000_9.l2;
        if (list2 != null) {
            creativeMobEvent.appendParam("response_prop_list", CollectionsKt___CollectionsKt.joinToString$default(list2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        }
        List list3 = (List) aLambdaS11S0401000_9.l0;
        if (list3 != null) {
            creativeMobEvent.appendParam("fetch_fail_prop_ids", CollectionsKt___CollectionsKt.joinToString$default(list3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        }
        if (aLambdaS11S0401000_9.i4 == 0) {
            List list4 = (List) aLambdaS11S0401000_9.l1;
            String strJoinToString$default2 = null;
            if (list4 != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list4, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default = null;
            }
            List list5 = (List) aLambdaS11S0401000_9.l2;
            if (list5 != null) {
                strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(list5, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            }
            creativeMobEvent.appendParam("response_match", Boolean.valueOf(Intrinsics.areEqual(strJoinToString$default, strJoinToString$default2)));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS11S0401000_9(List list, List<C421110GWk> list2, int i, List<C421110GWk> list3, List<C421110GWk> list4, AICreationCreatePanelComponent aICreationCreatePanelComponent) {
        super(1);
        this.$t = aICreationCreatePanelComponent;
        this.l2 = list;
        this.i4 = list2;
        this.l1 = i;
        this.l0 = list3;
        this.l3 = list4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS11S0401000_9(ShortVideoContext shortVideoContext, ShortVideoContext shortVideoContext2, int i, List<String> list, List<String> list2, List<String> list3) {
        super(1);
        this.$t = list3;
        this.l3 = shortVideoContext;
        this.i4 = shortVideoContext2;
        this.l1 = i;
        this.l2 = list;
        this.l0 = list2;
    }
}
