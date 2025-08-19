package kotlin.jvm.internal;

import X.C1011290cJY;
import X.C1011350cJe;
import X.C972460bIv;
import X.C973460bKX;
import X.C975700bO9;
import X.C976460bPN;
import com.bytedance.locallife.aweme.groupon.basic.utils.log.GrouponLog;
import com.bytedance.locallife.aweme.groupon.basic.utils.log.GrouponTag;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageDitoResponse;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.GrouponHomePageRepository;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.dcard.DCardFeedComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.PoiDcardControlStruct;
import com.ss.ugc.aweme.PoiDcardRemoveConditionStruct;
import java.util.HashMap;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes17.dex */
public class ALambdaS33S0500000_23 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS33S0500000_23 aLambdaS33S0500000_23, Object obj) {
        Throwable th = (Throwable) obj;
        C972460bIv c972460bIv = (C972460bIv) aLambdaS33S0500000_23.l3;
        if (c972460bIv != null) {
            C972460bIv.LIZ(c972460bIv, "homepageLoadMore_fail");
        }
        GrouponTag grouponTag = GrouponTag.HOMEPAGE_REFRESH;
        Intrinsics.checkNotNull(th);
        GrouponLog.LIZ(grouponTag, "homepageLoadMore fail", th);
        ((GrouponHomePageRepository) aLambdaS33S0500000_23.l4).LJII((C975700bO9) aLambdaS33S0500000_23.l1, (C976460bPN) aLambdaS33S0500000_23.l2, null, th);
        CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS33S0500000_23.l0;
        GrouponHomePageRepository grouponHomePageRepository = (GrouponHomePageRepository) aLambdaS33S0500000_23.l4;
        C975700bO9 c975700bO9 = (C975700bO9) aLambdaS33S0500000_23.l1;
        C976460bPN c976460bPN = (C976460bPN) aLambdaS33S0500000_23.l2;
        grouponHomePageRepository.getClass();
        C973460bKX c973460bKXLJFF = GrouponHomePageRepository.LJFF(c975700bO9, false, true, c976460bPN);
        Result.m1866constructorimpl(c973460bKXLJFF);
        cancellableContinuation.resumeWith(c973460bKXLJFF);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS33S0500000_23 aLambdaS33S0500000_23, Object obj) {
        Throwable th = (Throwable) obj;
        C972460bIv c972460bIv = (C972460bIv) aLambdaS33S0500000_23.l3;
        if (c972460bIv != null) {
            C972460bIv.LIZ(c972460bIv, "homepageUpdate_fail");
        }
        GrouponTag grouponTag = GrouponTag.HOMEPAGE_REFRESH;
        Intrinsics.checkNotNull(th);
        GrouponLog.LIZ(grouponTag, "homepageUpdate fail", th);
        ((GrouponHomePageRepository) aLambdaS33S0500000_23.l4).LJII((C975700bO9) aLambdaS33S0500000_23.l1, (C976460bPN) aLambdaS33S0500000_23.l2, null, th);
        CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS33S0500000_23.l0;
        GrouponHomePageRepository grouponHomePageRepository = (GrouponHomePageRepository) aLambdaS33S0500000_23.l4;
        C975700bO9 c975700bO9 = (C975700bO9) aLambdaS33S0500000_23.l1;
        C976460bPN c976460bPN = (C976460bPN) aLambdaS33S0500000_23.l2;
        grouponHomePageRepository.getClass();
        C973460bKX c973460bKXLJFF = GrouponHomePageRepository.LJFF(c975700bO9, true, false, c976460bPN);
        Result.m1866constructorimpl(c973460bKXLJFF);
        cancellableContinuation.resumeWith(c973460bKXLJFF);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS33S0500000_23 aLambdaS33S0500000_23, Object obj) {
        Long lValueOf;
        C1011350cJe result = (C1011350cJe) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LIZ) {
            ((Function1) aLambdaS33S0500000_23.l3).invoke(result);
            PoiDcardRemoveConditionStruct poiDcardRemoveConditionStruct = ((PoiDcardControlStruct) aLambdaS33S0500000_23.l0).removeConditions;
            if (poiDcardRemoveConditionStruct != null && (lValueOf = Long.valueOf(poiDcardRemoveConditionStruct.notShowMaxAliveTime)) != null && lValueOf.longValue() > 0) {
                final DCardFeedComponent dCardFeedComponent = (DCardFeedComponent) aLambdaS33S0500000_23.l4;
                final Aweme aweme = (Aweme) aLambdaS33S0500000_23.l1;
                Runnable runnable = new Runnable() { // from class: X.0cJv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str = dCardFeedComponent.j;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("remove ");
                        sb.append(aweme.getAid());
                        sb.append(" cause over not show max alive time");
                        ALog.w(str, StringBuilderCache.release(sb));
                        Function1<String, C083V> function1 = dCardFeedComponent.f11688t;
                        String aid = aweme.getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        function1.invoke(aid);
                    }
                };
                HashMap<String, Runnable> map = dCardFeedComponent.p;
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                map.put(aid, runnable);
                ThreadUtils.LIZJ(lValueOf.longValue(), runnable);
                String str = ((DCardFeedComponent) aLambdaS33S0500000_23.l4).j;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("post not show max alive time task, duration: ");
                sb.append(lValueOf);
                ALog.i(str, StringBuilderCache.release(sb));
            }
        } else {
            ((Function1) aLambdaS33S0500000_23.l2).invoke(result);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS33S0500000_23 aLambdaS33S0500000_23, Object obj) {
        NearbyC2HomepageDitoResponse it = (NearbyC2HomepageDitoResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C972460bIv c972460bIv = (C972460bIv) aLambdaS33S0500000_23.l3;
        if (c972460bIv != null) {
            C972460bIv.LIZ(c972460bIv, "homepageLoadMore_response");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" onHomepageRequestEnd loadMore");
        sb.append(System.currentTimeMillis() - ((GrouponHomePageRepository) aLambdaS33S0500000_23.l4).LJFF);
        CrashlyticsWrapper.log("GrouponHomePageRepository", StringBuilderCache.release(sb));
        ((C976460bPN) aLambdaS33S0500000_23.l2).LJII = System.currentTimeMillis();
        C972460bIv c972460bIv2 = (C972460bIv) aLambdaS33S0500000_23.l3;
        if (c972460bIv2 != null) {
            C972460bIv.LIZ(c972460bIv2, "handleDitoRspToStruct_start");
        }
        GrouponHomePageRepository grouponHomePageRepository = (GrouponHomePageRepository) aLambdaS33S0500000_23.l4;
        C973460bKX c973460bKXLJI = grouponHomePageRepository.LJI((C975700bO9) aLambdaS33S0500000_23.l1, grouponHomePageRepository.LJ, it, (C972460bIv) aLambdaS33S0500000_23.l3);
        C972460bIv c972460bIv3 = (C972460bIv) aLambdaS33S0500000_23.l3;
        if (c972460bIv3 != null) {
            C972460bIv.LIZ(c972460bIv3, "handleDitoRspToStruct_end");
        }
        ((C976460bPN) aLambdaS33S0500000_23.l2).LJIIIIZZ = System.currentTimeMillis();
        CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS33S0500000_23.l0;
        Result.m1866constructorimpl(c973460bKXLJI);
        cancellableContinuation.resumeWith(c973460bKXLJI);
        C972460bIv c972460bIv4 = (C972460bIv) aLambdaS33S0500000_23.l3;
        if (c972460bIv4 != null) {
            C972460bIv.LIZ(c972460bIv4, "homepageLoadMore_resume");
        }
        return c973460bKXLJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS33S0500000_23 aLambdaS33S0500000_23, Object obj) {
        NearbyC2HomepageDitoResponse it = (NearbyC2HomepageDitoResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C972460bIv c972460bIv = (C972460bIv) aLambdaS33S0500000_23.l3;
        if (c972460bIv != null) {
            C972460bIv.LIZ(c972460bIv, "homepageUpdate_response");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" onHomepageRequestEnd update");
        sb.append(System.currentTimeMillis() - ((GrouponHomePageRepository) aLambdaS33S0500000_23.l4).LJFF);
        CrashlyticsWrapper.log("GrouponHomePageRepository", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((C976460bPN) aLambdaS33S0500000_23.l2).LJII = jCurrentTimeMillis;
        C972460bIv c972460bIv2 = (C972460bIv) aLambdaS33S0500000_23.l3;
        if (c972460bIv2 != null) {
            C972460bIv.LIZ(c972460bIv2, "handleDitoRspToStruct_start");
        }
        GrouponHomePageRepository grouponHomePageRepository = (GrouponHomePageRepository) aLambdaS33S0500000_23.l4;
        C973460bKX c973460bKXLJI = grouponHomePageRepository.LJI((C975700bO9) aLambdaS33S0500000_23.l1, grouponHomePageRepository.LJ, it, (C972460bIv) aLambdaS33S0500000_23.l3);
        C972460bIv c972460bIv3 = (C972460bIv) aLambdaS33S0500000_23.l3;
        if (c972460bIv3 != null) {
            C972460bIv.LIZ(c972460bIv3, "handleDitoRspToStruct_end");
        }
        ((C976460bPN) aLambdaS33S0500000_23.l2).LJIIIIZZ = System.currentTimeMillis();
        c973460bKXLJI.x = System.currentTimeMillis() - jCurrentTimeMillis;
        c973460bKXLJI.y = System.currentTimeMillis();
        CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS33S0500000_23.l0;
        Result.m1866constructorimpl(c973460bKXLJI);
        cancellableContinuation.resumeWith(c973460bKXLJI);
        C972460bIv c972460bIv4 = (C972460bIv) aLambdaS33S0500000_23.l3;
        if (c972460bIv4 != null) {
            C972460bIv.LIZ(c972460bIv4, "homepageUpdate_resume");
        }
        return c973460bKXLJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS33S0500000_23(Function1 function1, Function1<? super C1011290cJY, Unit> function12, PoiDcardControlStruct poiDcardControlStruct, DCardFeedComponent dCardFeedComponent, Aweme aweme, Function1<? super C1011290cJY, Unit> function13) {
        super(1);
        this.$t = function13;
        this.l3 = function1;
        this.l0 = function12;
        this.l4 = poiDcardControlStruct;
        this.l1 = dCardFeedComponent;
        this.l2 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS33S0500000_23(C972460bIv c972460bIv, C972460bIv c972460bIv2, GrouponHomePageRepository grouponHomePageRepository, C976460bPN c976460bPN, C975700bO9 c975700bO9, CancellableContinuation<? super C973460bKX> cancellableContinuation) {
        super(1);
        this.$t = cancellableContinuation;
        this.l3 = c972460bIv;
        this.l4 = c972460bIv2;
        this.l2 = grouponHomePageRepository;
        this.l1 = c976460bPN;
        this.l0 = c975700bO9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS33S0500000_23(C972460bIv c972460bIv, C972460bIv c972460bIv2, GrouponHomePageRepository grouponHomePageRepository, C975700bO9 c975700bO9, C976460bPN c976460bPN, CancellableContinuation<? super C973460bKX> cancellableContinuation) {
        super(1);
        this.$t = cancellableContinuation;
        this.l3 = c972460bIv;
        this.l4 = c972460bIv2;
        this.l1 = grouponHomePageRepository;
        this.l2 = c975700bO9;
        this.l0 = c976460bPN;
    }
}
