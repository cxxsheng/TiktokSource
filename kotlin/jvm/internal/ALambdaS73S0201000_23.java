package kotlin.jvm.internal;

import X.C1003920c7f;
import X.C1004010c7o;
import X.C1005530cAG;
import X.C1006140cBF;
import X.C1010520cIJ;
import X.C1021060cZJ;
import X.C891403Tp;
import X.C972830bJW;
import X.C976530bPU;
import X.C976700bPl;
import X.C976710bPm;
import X.C976730bPo;
import com.bytedance.locallife.aweme.groupon.basic.interceptor.NearbyDualFeedNetRetryInterceptor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.api.NearbyC2FeedRequestViewModel;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.api.NearbyDualFeedApi;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.opt.cache.NearbyFeedColdCacheManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.NearbyPoiCardMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct;
import com.ss.android.ugc.aweme.homepage.api.constant.TabConstant$ShowBadgeResult;
import com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachFunnelChartMobExtKt;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes17.dex */
public class ALambdaS73S0201000_23 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS73S0201000_23 aLambdaS73S0201000_23, Object obj) {
        boolean z;
        C1010520cIJ info = (C1010520cIJ) obj;
        Intrinsics.checkNotNullParameter(info, "info");
        if (info.LIZ) {
            info.LJ = "event type changed";
            z = false;
        } else {
            z = true;
            Integer numValueOf = Integer.valueOf(aLambdaS73S0201000_23.i2 + info.LIZJ + 1);
            Map<String, Integer> map = C1003920c7f.LJIILIIL;
            String aid = ((Aweme) aLambdaS73S0201000_23.l1).getAid();
            if (aid == null) {
                aid = "";
            }
            map.put(aid, numValueOf);
            C1003920c7f.LJIIL++;
            NearbyPoiCardMobHelper.LIZ((NearbyLifeCardStruct) aLambdaS73S0201000_23.l0);
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS73S0201000_23 aLambdaS73S0201000_23, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(aLambdaS73S0201000_23.i2);
        sb.append("]showRedPoint, DOT <<< result=");
        sb.append(iIntValue);
        ALog.d("MsgReachUtils", StringBuilderCache.release(sb));
        C1005530cAG c1005530cAG = TabConstant$ShowBadgeResult.Companion;
        Integer numValueOf = Integer.valueOf(iIntValue);
        c1005530cAG.getClass();
        if (C1005530cAG.LIZ(numValueOf)) {
            Function2 function2 = (Function2) aLambdaS73S0201000_23.l1;
            if (function2 != null) {
                function2.invoke((C1021060cZJ) aLambdaS73S0201000_23.l0, 999);
            }
        } else {
            C1021060cZJ c1021060cZJ = (C1021060cZJ) aLambdaS73S0201000_23.l0;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("subCode=");
            sb2.append(iIntValue);
            MsgReachFunnelChartMobExtKt.LIZLLL(c1021060cZJ, 13, StringBuilderCache.release(sb2), Integer.valueOf(iIntValue), null, true, 8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS73S0201000_23 aLambdaS73S0201000_23, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C972830bJW<NearbyFeedColdCacheManager> c972830bJW = NearbyFeedColdCacheManager.LJIIJJI;
        NearbyFeedColdCacheManager nearbyFeedColdCacheManagerLIZ = C976530bPU.LIZ(((NearbyC2FeedRequestViewModel) aLambdaS73S0201000_23.l1).getPageType());
        if (nearbyFeedColdCacheManagerLIZ != null) {
            NearbyFeedStyle nearbyFeedStyle = NearbyFeedStyle.DUAL;
            String strLJII = C1006140cBF.LJII(((NearbyC2FeedRequestViewModel) aLambdaS73S0201000_23.l1).getPageType());
            Intrinsics.checkNotNullExpressionValue(strLJII, "getNearbyCityCode(...)");
            if (nearbyFeedColdCacheManagerLIZ.LJII(nearbyFeedStyle, strLJII, false)) {
                NearbyFeedColdCacheManager nearbyFeedColdCacheManagerLIZ2 = C976530bPU.LIZ(((NearbyC2FeedRequestViewModel) aLambdaS73S0201000_23.l1).getPageType());
                if (nearbyFeedColdCacheManagerLIZ2 != null) {
                    return nearbyFeedColdCacheManagerLIZ2.LIZLLL(NearbyFeedStyle.DUAL);
                }
                return null;
            }
        }
        C976700bPl commonParams = (C976700bPl) aLambdaS73S0201000_23.l0;
        int i = aLambdaS73S0201000_23.i2;
        boolean z = ((NearbyC2FeedRequestViewModel) aLambdaS73S0201000_23.l1).h;
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        C976710bPm c976710bPm = new C976710bPm(commonParams, C1004010c7o.LIZIZ(), i, C891403Tp.LIZ(), z ? 1 : 0);
        NearbyDualFeedNetRetryInterceptor nearbyDualFeedNetRetryInterceptor = NearbyDualFeedApi.LIZ;
        NearbyDualFeedApi.RetrofitApi retrofitApiLIZ = C976730bPo.LIZ();
        int i2 = c976710bPm.LIZIZ;
        C976700bPl c976700bPl = c976710bPm.LIZ;
        return retrofitApiLIZ.fetchNearbyFeed(i2, c976700bPl.LIZ, c976700bPl.LIZIZ, c976700bPl.LIZJ, c976700bPl.LIZLLL, c976700bPl.LJ, c976700bPl.LJFF, c976700bPl.LJI, c976700bPl.LJII, c976700bPl.LJIIIIZZ, c976700bPl.LJIIIZ, c976700bPl.LJIIJ, c976710bPm.LIZJ, c976700bPl.LJIIJJI, c976700bPl.LJIIL, c976700bPl.LJIILIIL, c976710bPm.LIZLLL, c976710bPm.LJ, 0, c976710bPm.LJFF, c976700bPl.LJIILJJIL, null, c976700bPl.LJIJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS73S0201000_23(NearbyC2FeedRequestViewModel nearbyC2FeedRequestViewModel, C976700bPl c976700bPl, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = nearbyC2FeedRequestViewModel;
        this.l0 = c976700bPl;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS73S0201000_23(int i, Aweme aweme, NearbyLifeCardStruct nearbyLifeCardStruct, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l1 = aweme;
        this.l0 = nearbyLifeCardStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS73S0201000_23(int i, int i2, Function2<? super C1021060cZJ, ? super Integer, Unit> function2, C1021060cZJ c1021060cZJ) {
        super(1);
        this.$t = c1021060cZJ;
        this.i2 = i;
        this.l1 = i2;
        this.l0 = function2;
    }
}
