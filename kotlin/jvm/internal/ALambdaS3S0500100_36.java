package kotlin.jvm.internal;

import X.C1733480v6N;
import X.C1854370yFM;
import X.C539460Kyz;
import X.InterfaceC1854380yFN;
import Y.AConsumerS123S0100000_36;
import Y.AFunctionS468S0100000_36;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.internal.UserActiveStatusRepository;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class ALambdaS3S0500100_36 extends Lambda implements Function1 {
    public final int $t;
    public long j5;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0500100_36 aLambdaS3S0500100_36, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchUserActiveStatusInternal onError: ");
        sb.append(((Throwable) obj).getMessage());
        sb.append(", ");
        sb.append(((ConcurrentHashMap) aLambdaS3S0500100_36.l2).size());
        sb.append(", ");
        sb.append(((ConcurrentHashMap) aLambdaS3S0500100_36.l1).size());
        sb.append(", ");
        sb.append(((ConcurrentHashMap) aLambdaS3S0500100_36.l4).size());
        IMLog.i(StringBuilderCache.release(sb));
        ((InterfaceC1854380yFN) aLambdaS3S0500100_36.l0).bF(new C1733480v6N((ConcurrentHashMap) aLambdaS3S0500100_36.l2, (ConcurrentHashMap) aLambdaS3S0500100_36.l1, (ConcurrentHashMap) aLambdaS3S0500100_36.l4));
        C1854370yFM.LIZ(aLambdaS3S0500100_36.j5, "active_status", ((UserActiveFetchScene) aLambdaS3S0500100_36.l3).getValue(), 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0500100_36 aLambdaS3S0500100_36, Object obj) {
        ((UserActiveStatusRepository) aLambdaS3S0500100_36.l4).getClass();
        long jLIZ = C539460Kyz.LIZ();
        Observable observableObserveOn = CommonNetApiUtil.LIZ.getGroupMemberActiveStatus(Long.valueOf(aLambdaS3S0500100_36.j5)).subscribeOn(ImThreadManager.LIZLLL()).map(new AFunctionS468S0100000_36(AFLambdaS394S0000000_36.get$arr$(132), 7)).observeOn(AndroidSchedulers.mainThread());
        AConsumerS123S0100000_36 aConsumerS123S0100000_36 = new AConsumerS123S0100000_36((Function1) new ALambdaS24S0300100_36((UserActiveStatusRepository) aLambdaS3S0500100_36.l4, (UserActiveStatusRepository) jLIZ, (long) aLambdaS3S0500100_36.l1, (ConcurrentHashMap<String, Long>) aLambdaS3S0500100_36.l3, (Set<String>) 1), 62);
        AConsumerS123S0100000_36 aConsumerS123S0100000_362 = new AConsumerS123S0100000_36((Function1) new ALambdaS24S0300100_36((InterfaceC1854380yFN) aLambdaS3S0500100_36.l0, (InterfaceC1854380yFN) aLambdaS3S0500100_36.l1, (ConcurrentHashMap<String, Long>) aLambdaS3S0500100_36.l2, (ConcurrentHashMap<String, GroupActiveInfo>) jLIZ, 2L), 62);
        final UserActiveStatusRepository userActiveStatusRepository = (UserActiveStatusRepository) aLambdaS3S0500100_36.l4;
        final Set set = (Set) aLambdaS3S0500100_36.l3;
        final InterfaceC1854380yFN interfaceC1854380yFN = (InterfaceC1854380yFN) aLambdaS3S0500100_36.l0;
        final ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) aLambdaS3S0500100_36.l1;
        final ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) aLambdaS3S0500100_36.l2;
        observableObserveOn.subscribe(aConsumerS123S0100000_36, aConsumerS123S0100000_362, new Action() { // from class: X.0yFG
            @Override // io.reactivex.functions.Action
            public final void run() {
                InterfaceC530330KkG interfaceC530330KkG;
                if (userActiveStatusRepository.LJFF && (!set.isEmpty()) && (interfaceC530330KkG = userActiveStatusRepository.LJ) != null) {
                    interfaceC530330KkG.eH0(UserActiveFetchScene.CHAT_PULL, set);
                }
                interfaceC1854380yFN.bF(new C1733480v6N(concurrentHashMap, concurrentHashMap2));
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x000d: IPUT (r9 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS3S0500100_36) (LINE:117637133) kotlin.jvm.internal.ALambdaS3S0500100_36.l3 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS3S0500100_36(ConcurrentHashMap concurrentHashMap, ConcurrentHashMap<String, Long> concurrentHashMap2, ConcurrentHashMap<String, GroupActiveInfo> concurrentHashMap3, ConcurrentHashMap<String, Long> concurrentHashMap4, InterfaceC1854380yFN interfaceC1854380yFN, long j, UserActiveFetchScene userActiveFetchScene) {
        Object obj;
        super(1);
        this.$t = userActiveFetchScene;
        this.l2 = concurrentHashMap;
        this.l1 = concurrentHashMap2;
        this.l4 = concurrentHashMap3;
        this.l0 = concurrentHashMap4;
        this.j5 = interfaceC1854380yFN;
        this.l3 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS3S0500100_36) (LINE:117702663) kotlin.jvm.internal.ALambdaS3S0500100_36.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS3S0500100_36(UserActiveStatusRepository userActiveStatusRepository, UserActiveStatusRepository userActiveStatusRepository2, long j, ConcurrentHashMap<String, Long> concurrentHashMap, Set<String> set, InterfaceC1854380yFN interfaceC1854380yFN, ConcurrentHashMap<String, GroupActiveInfo> concurrentHashMap2) {
        Object obj;
        super(1);
        this.$t = concurrentHashMap2;
        this.l4 = userActiveStatusRepository;
        this.j5 = userActiveStatusRepository2;
        this.l1 = obj;
        this.l3 = concurrentHashMap;
        this.l0 = set;
        this.l2 = interfaceC1854380yFN;
    }
}
