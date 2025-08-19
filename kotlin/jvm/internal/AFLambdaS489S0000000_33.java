package kotlin.jvm.internal;

import X.InterfaceC1663700tHp;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;

/* loaded from: classes28.dex */
public class AFLambdaS489S0000000_33 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(3);
    public final int $t;

    public static AFLambdaS489S0000000_33 get$arr$(int i) {
        AFLambdaS489S0000000_33 aFLambdaS489S0000000_33 = (AFLambdaS489S0000000_33) arr$.get(i);
        if (aFLambdaS489S0000000_33 != null) {
            return aFLambdaS489S0000000_33;
        }
        arr$.compareAndSet(i, null, new AFLambdaS489S0000000_33(i));
        return (AFLambdaS489S0000000_33) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS489S0000000_33(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS489S0000000_33 aFLambdaS489S0000000_33, Object obj, Object obj2, Object obj3) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((HorizonStruct) obj, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter((HorizonParams) obj3, "<anonymous parameter 2>");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS489S0000000_33 aFLambdaS489S0000000_33, Object obj, Object obj2, Object obj3) {
        HorizonPagerAdapter.Holder holder = (HorizonPagerAdapter.Holder) obj;
        HorizonStruct data = (HorizonStruct) obj2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter((HorizonParams) obj3, "<anonymous parameter 2>");
        if (holder instanceof InterfaceC1663700tHp) {
            ((InterfaceC1663700tHp) holder).LIZIZ(data, holder.f);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS489S0000000_33 aFLambdaS489S0000000_33, Object obj, Object obj2, Object obj3) {
        BottomBarInfo bottomBarInfo = (BottomBarInfo) obj;
        VideoItemParams videoItemParams = (VideoItemParams) obj2;
        IBottomBarProvider iBottomBarProvider = (IBottomBarProvider) obj3;
        Intrinsics.checkNotNullParameter(bottomBarInfo, "bottomBarInfo");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return MapsKt__MapsKt.mapOf(TuplesKt.to(new ALambdaS854S0100000_23(bottomBarInfo, 361), "showDataJudgeShow"), TuplesKt.to(new ALambdaS558S0200000_33(bottomBarInfo, videoItemParams, 20), "FeedBottomBarReverse"), TuplesKt.to(new ALambdaS298S0300000_24(iBottomBarProvider, videoItemParams, bottomBarInfo, 21), "additionalConditionForShow"), TuplesKt.to(new ALambdaS547S0200000_22(bottomBarInfo, videoItemParams, 169), "eventTypeJudgeShow"), TuplesKt.to(new ALambdaS547S0200000_22(bottomBarInfo, videoItemParams, 170), "displayIdentity"), TuplesKt.to(new ALambdaS860S0100000_29(videoItemParams, 316), "isKolVideoListPage"), TuplesKt.to(new ALambdaS558S0200000_33(videoItemParams, iBottomBarProvider, 21), "avoidInP0Gov"), TuplesKt.to(new ALambdaS832S0100000_1(iBottomBarProvider, 191), "defaultCanShow"), TuplesKt.to(new ALambdaS549S0200000_24(videoItemParams, bottomBarInfo, 60), "disableInLongArticle"), TuplesKt.to(new ALambdaS864S0100000_33(videoItemParams, 290), "dataSourceUrl error"), TuplesKt.to(new ALambdaS558S0200000_33(videoItemParams, bottomBarInfo, 19), "disableBottomBarInCocreateAndAnchor"));
    }
}
