package kotlin.jvm.internal;

import X.C1422740n1B;
import X.C1440720nUB;
import X.C1637570sbg;
import X.C2524709oA;
import X.C941030aUE;
import X.C944130aZE;
import X.C945080aal;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcast.preview.api.StartLiveVisibilityApi;
import com.bytedance.android.live.broadcast.preview.mock.LiveVisibilityRangeMockHelper;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes25.dex */
public class ALambdaS4S0001100_30 extends Lambda implements Function0 {
    public final int $t;
    public int i0;
    public long j1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0001100_30 aLambdaS4S0001100_30) {
        List<Long> list = LiveVisibilityRangeMockHelper.LIZ;
        ArrayList arrayList = (ArrayList) list;
        arrayList.add(Long.valueOf(aLambdaS4S0001100_30.j1));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("开始更新可见性范围列表，类型为");
        C1440720nUB c1440720nUB = StartLiveVisibilityApi.LIZ;
        int i = aLambdaS4S0001100_30.i0;
        c1440720nUB.getClass();
        sb.append(C1440720nUB.LIZ(i));
        sb.append("，数据有");
        sb.append(arrayList.size());
        sb.append((char) 20010);
        C1422740n1B.LIZJ(StringBuilderCache.release(sb));
        StartLiveVisibilityApi startLiveVisibilityApi = (StartLiveVisibilityApi) LiveBroadcastBaseClient.LIZ(StartLiveVisibilityApi.class);
        if (startLiveVisibilityApi != null) {
            String strLIZ = C944130aZE.LIZ(list);
            String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
            Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
            int i2 = aLambdaS4S0001100_30.i0;
            Observable<C941030aUE<C2524709oA>> observableUpdateAllVisibilityAudienceList = startLiveVisibilityApi.updateAllVisibilityAudienceList(strLIZ, currentUserIdStr, i2, C1440720nUB.LIZ(i2), "");
            if (observableUpdateAllVisibilityAudienceList != null) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable<R> observableCompose = observableUpdateAllVisibilityAudienceList.compose(new C945080aal());
                if (observableCompose != 0) {
                    observableCompose.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS44S0001000_30(aLambdaS4S0001100_30.i0, 0), 120), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(48), 120));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0001100_30 aLambdaS4S0001100_30) {
        List<Long> list = LiveVisibilityRangeMockHelper.LIZ;
        ArrayList arrayList = (ArrayList) list;
        arrayList.remove(Long.valueOf(aLambdaS4S0001100_30.j1));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("开始更新可见性范围列表，类型为");
        C1440720nUB c1440720nUB = StartLiveVisibilityApi.LIZ;
        int i = aLambdaS4S0001100_30.i0;
        c1440720nUB.getClass();
        sb.append(C1440720nUB.LIZ(i));
        sb.append("，数据有");
        sb.append(arrayList.size());
        sb.append((char) 20010);
        C1422740n1B.LIZJ(StringBuilderCache.release(sb));
        StartLiveVisibilityApi startLiveVisibilityApi = (StartLiveVisibilityApi) LiveBroadcastBaseClient.LIZ(StartLiveVisibilityApi.class);
        if (startLiveVisibilityApi != null) {
            String strLIZ = C944130aZE.LIZ(list);
            String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
            Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
            int i2 = aLambdaS4S0001100_30.i0;
            Observable<C941030aUE<C2524709oA>> observableUpdateAllVisibilityAudienceList = startLiveVisibilityApi.updateAllVisibilityAudienceList(strLIZ, currentUserIdStr, i2, C1440720nUB.LIZ(i2), "");
            if (observableUpdateAllVisibilityAudienceList != null) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable<R> observableCompose = observableUpdateAllVisibilityAudienceList.compose(new C945080aal());
                if (observableCompose != 0) {
                    observableCompose.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS44S0001000_30(aLambdaS4S0001100_30.i0, 1), 120), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(49), 120));
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0001100_30(long j, int i, int i2) {
        super(0);
        this.$t = i2;
        this.j1 = j;
        this.i0 = i;
    }
}
