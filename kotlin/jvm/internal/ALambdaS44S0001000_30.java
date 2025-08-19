package kotlin.jvm.internal;

import X.C1422740n1B;
import X.C1440720nUB;
import X.C1621630sBy;
import X.C2524709oA;
import X.C941030aUE;
import X.InterfaceC1476330oPc;
import X.InterfaceC1487800oi7;
import com.bytedance.android.live.broadcast.api.model.StartLiveVisibilityUserList;
import com.bytedance.android.live.broadcast.api.model.VisibilityHistoryUser;
import com.bytedance.android.live.broadcast.preview.api.StartLiveVisibilityApi;
import com.bytedance.android.live.broadcast.preview.mock.LiveVisibilityRangeMockHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes25.dex */
public class ALambdaS44S0001000_30 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0001000_30(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS44S0001000_30 aLambdaS44S0001000_30, Object obj) {
        InterfaceC1476330oPc withPanel = (InterfaceC1476330oPc) obj;
        Intrinsics.checkNotNullParameter(withPanel, "$this$withPanel");
        if (aLambdaS44S0001000_30.i0 == 0) {
            withPanel.showDoubleBallLoading();
        } else {
            withPanel.hideDoubleBallLoading();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS44S0001000_30 aLambdaS44S0001000_30, Object obj) {
        InterfaceC1487800oi7 login = (InterfaceC1487800oi7) obj;
        Intrinsics.checkNotNullParameter(login, "$this$login");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a563);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        login.setMessage(strLJJIII);
        login.LIZ(aLambdaS44S0001000_30.i0);
        login.setEnterFrom("live_detail");
        login.setActionType("gift_send");
        login.setSource("enableGift");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS44S0001000_30 aLambdaS44S0001000_30, Object obj) {
        InterfaceC1487800oi7 login = (InterfaceC1487800oi7) obj;
        Intrinsics.checkNotNullParameter(login, "$this$login");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a563);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        login.setMessage(strLJJIII);
        login.LIZ(aLambdaS44S0001000_30.i0);
        login.setEnterFrom("live_detail");
        login.setActionType("gift_send");
        login.setSource("enableGift");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS44S0001000_30 aLambdaS44S0001000_30, Object obj) {
        C941030aUE c941030aUE = (C941030aUE) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("更新可见性范围列表成功，类型为");
        C1440720nUB c1440720nUB = StartLiveVisibilityApi.LIZ;
        int i = aLambdaS44S0001000_30.i0;
        c1440720nUB.getClass();
        sb.append(C1440720nUB.LIZ(i));
        sb.append("，更新失败的用户有");
        sb.append(((C2524709oA) c941030aUE.data).a);
        sb.append("个，更新取消的用户有");
        sb.append(((C2524709oA) c941030aUE.data).b);
        sb.append((char) 20010);
        C1422740n1B.LIZJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS44S0001000_30 aLambdaS44S0001000_30, Object obj) {
        C941030aUE c941030aUE = (C941030aUE) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("更新可见性范围列表成功，类型为");
        C1440720nUB c1440720nUB = StartLiveVisibilityApi.LIZ;
        int i = aLambdaS44S0001000_30.i0;
        c1440720nUB.getClass();
        sb.append(C1440720nUB.LIZ(i));
        sb.append("，更新失败的用户有");
        sb.append(((C2524709oA) c941030aUE.data).a);
        sb.append("个，更新取消的用户有");
        sb.append(((C2524709oA) c941030aUE.data).b);
        sb.append((char) 20010);
        C1422740n1B.LIZJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS44S0001000_30 aLambdaS44S0001000_30, Object obj) {
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (c941030aUE.statusCode == 0) {
            List<VisibilityHistoryUser> list = ((StartLiveVisibilityUserList) c941030aUE.data).a;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (VisibilityHistoryUser visibilityHistoryUser : list) {
                arrayList.add(Boolean.valueOf(((ArrayList) LiveVisibilityRangeMockHelper.LIZ).add(Long.valueOf(visibilityHistoryUser.a))));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("获取可见性范围列表成功，类型为");
            C1440720nUB c1440720nUB = StartLiveVisibilityApi.LIZ;
            int i = aLambdaS44S0001000_30.i0;
            c1440720nUB.getClass();
            sb.append(C1440720nUB.LIZ(i));
            sb.append("，数据有");
            sb.append(((ArrayList) LiveVisibilityRangeMockHelper.LIZ).size());
            sb.append((char) 20010);
            C1422740n1B.LIZJ(StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("获取列表异常，错误信息: ");
            sb2.append(c941030aUE.error.message);
            C1422740n1B.LIZJ(StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }
}
