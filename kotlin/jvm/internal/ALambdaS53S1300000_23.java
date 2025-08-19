package kotlin.jvm.internal;

import X.AbstractC1021500ca1;
import X.C1001600c3v;
import X.C1001610c3w;
import X.C969690bES;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.opt.cache.NearbyFeedColdCacheManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedItemList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes17.dex */
public class ALambdaS53S1300000_23 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS53S1300000_23 aLambdaS53S1300000_23, Object obj) {
        List<Aweme> items;
        NearbyFeedColdCacheManager nearbyFeedColdCacheManager = (NearbyFeedColdCacheManager) aLambdaS53S1300000_23.l3;
        NearbyFeedStyle nearbyFeedStyle = (NearbyFeedStyle) aLambdaS53S1300000_23.l2;
        nearbyFeedColdCacheManager.getClass();
        C1001600c3v c1001600c3vLIZ = NearbyFeedColdCacheManager.LIZ(nearbyFeedStyle);
        NearbyFeedItemList nearbyFeedItemList = (NearbyFeedItemList) aLambdaS53S1300000_23.l1;
        if (nearbyFeedItemList == null || nearbyFeedItemList.getItems() == null || ((items = ((NearbyFeedItemList) aLambdaS53S1300000_23.l1).getItems()) != null && items.size() == 0)) {
            ((NearbyFeedColdCacheManager) aLambdaS53S1300000_23.l3).LJI().erase(c1001600c3vLIZ.LIZIZ());
        } else {
            ((NearbyFeedColdCacheManager) aLambdaS53S1300000_23.l3).LJII.put(c1001600c3vLIZ, new C1001610c3w(aLambdaS53S1300000_23.s0, System.currentTimeMillis(), (NearbyFeedItemList) aLambdaS53S1300000_23.l1));
            ((NearbyFeedColdCacheManager) aLambdaS53S1300000_23.l3).LJIIIZ(c1001600c3vLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS53S1300000_23 aLambdaS53S1300000_23, Object obj) {
        C969690bES it = (C969690bES) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ() != 0) {
            List list = (List) aLambdaS53S1300000_23.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(it.LJI());
            sb.append('#');
            sb.append(it.LIZ());
            list.add(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("request trigger=");
            sb2.append((AbstractC1021500ca1) aLambdaS53S1300000_23.l3);
            sb2.append(" uid=");
            sb2.append(aLambdaS53S1300000_23.s0);
            sb2.append(", error scene: ");
            sb2.append(it.LJI());
            sb2.append(", code=");
            sb2.append(it.LIZ());
            sb2.append(", msg=");
            sb2.append(it.LJFF());
            ALog.i("MsgReachFetcher", StringBuilderCache.release(sb2));
        }
        if (CollectionsKt___CollectionsKt.contains((Set) aLambdaS53S1300000_23.l2, it.LJI())) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("request trigger=");
            sb3.append((AbstractC1021500ca1) aLambdaS53S1300000_23.l3);
            sb3.append(" uid=");
            sb3.append(aLambdaS53S1300000_23.s0);
            sb3.append(", filter excluded scene: ");
            sb3.append(it.LJI());
            ALog.i("MsgReachFetcher", StringBuilderCache.release(sb3));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS53S1300000_23(List list, List<String> list2, AbstractC1021500ca1 abstractC1021500ca1, String str, Set<String> set) {
        super(1);
        this.$t = set;
        this.l1 = list;
        this.l3 = list2;
        this.s0 = abstractC1021500ca1;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS53S1300000_23(NearbyFeedColdCacheManager nearbyFeedColdCacheManager, NearbyFeedStyle nearbyFeedStyle, NearbyFeedItemList nearbyFeedItemList, String str, int i) {
        super(1);
        this.$t = i;
        this.l3 = nearbyFeedColdCacheManager;
        this.l2 = nearbyFeedStyle;
        this.l1 = nearbyFeedItemList;
        this.s0 = str;
    }
}
