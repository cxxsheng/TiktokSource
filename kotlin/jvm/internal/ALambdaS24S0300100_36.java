package kotlin.jvm.internal;

import X.C1733480v6N;
import X.C1844470xzO;
import X.C1844510xzS;
import X.C1853550yE2;
import X.C1854370yFM;
import X.C1855030yGQ;
import X.C20224513y4;
import X.C2063907w2;
import X.C536801wJ;
import X.C539460Kyz;
import X.InterfaceC1854380yFN;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.internal.UserActiveStatusRepository;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupMemberActiveInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupMemberActiveResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes31.dex */
public class ALambdaS24S0300100_36 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS24S0300100_36 aLambdaS24S0300100_36, Object obj) {
        ((InterfaceC1854380yFN) aLambdaS24S0300100_36.l0).bF(new C1733480v6N((ConcurrentHashMap) aLambdaS24S0300100_36.l1, (ConcurrentHashMap) aLambdaS24S0300100_36.l2));
        C1854370yFM.LIZ(aLambdaS24S0300100_36.j3, "group_online", "", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS24S0300100_36 aLambdaS24S0300100_36, Object obj) {
        ((UserActiveStatusRepository) aLambdaS24S0300100_36.l2).getClass();
        long jLIZ = C539460Kyz.LIZ();
        List<GroupMemberActiveInfo> listLJJLIIIJLJLI = ((GroupMemberActiveResponse) obj).LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI != null) {
            UserActiveStatusRepository userActiveStatusRepository = (UserActiveStatusRepository) aLambdaS24S0300100_36.l2;
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) aLambdaS24S0300100_36.l0;
            Set set = (Set) aLambdaS24S0300100_36.l1;
            for (GroupMemberActiveInfo groupMemberActiveInfo : listLJJLIIIJLJLI) {
                String secUid = groupMemberActiveInfo.getSecUid();
                if (secUid != null && secUid.length() > 0) {
                    C1853550yE2 c1853550yE2 = userActiveStatusRepository.LIZJ().get(secUid);
                    userActiveStatusRepository.LIZJ().put(secUid, new C1853550yE2(groupMemberActiveInfo.getLastActiveTime(), jLIZ));
                    concurrentHashMap.put(secUid, Long.valueOf(groupMemberActiveInfo.getLastActiveTime()));
                    if (c1853550yE2 == null || c1853550yE2.LIZ != groupMemberActiveInfo.getLastActiveTime()) {
                        set.add(secUid);
                    }
                }
            }
        }
        C1854370yFM.LIZ(aLambdaS24S0300100_36.j3, "group_online", "", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS24S0300100_36 aLambdaS24S0300100_36, Object obj) {
        C2063907w2 c2063907w2LIZ;
        String strLIZJ;
        C1844510xzS c1844510xzS = (C1844510xzS) obj;
        String strLIZIZ = null;
        C1855030yGQ.LIZ.LIZ("feed_task", null, new ALambdaS60S0100100_36(aLambdaS24S0300100_36.j3, (long) c1844510xzS, (C1844510xzS<C1844470xzO>) 13), true);
        if (!c1844510xzS.LIZLLL()) {
            Function2 function2 = (Function2) aLambdaS24S0300100_36.l0;
            if (function2 != null) {
                Boolean bool = Boolean.FALSE;
                C1844470xzO c1844470xzO = (C1844470xzO) c1844510xzS.LIZ();
                if (c1844470xzO != null) {
                    strLIZIZ = c1844470xzO.LIZIZ();
                }
                function2.invoke(bool, strLIZIZ);
            }
        } else {
            Function2 function22 = (Function2) aLambdaS24S0300100_36.l0;
            if (function22 != null) {
                Boolean bool2 = Boolean.TRUE;
                C1844470xzO c1844470xzO2 = (C1844470xzO) c1844510xzS.LIZ();
                if (c1844470xzO2 != null) {
                    strLIZJ = c1844470xzO2.LIZJ();
                } else {
                    strLIZJ = null;
                }
                function22.invoke(bool2, strLIZJ);
            }
            C1844470xzO c1844470xzO3 = (C1844470xzO) c1844510xzS.LIZ();
            if (c1844470xzO3 != null && (c2063907w2LIZ = c1844470xzO3.LIZ()) != null) {
                Conversation conversation = (Conversation) aLambdaS24S0300100_36.l1;
                C536801wJ c536801wJ = (C536801wJ) aLambdaS24S0300100_36.l2;
                IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_CHAT_FEED_SHARE_TASK;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("uidHasNext=");
                sb.append(c2063907w2LIZ.LIZIZ());
                sb.append(", chatHasNext=");
                sb.append(c2063907w2LIZ.LIZ());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                Boolean boolLIZIZ = c2063907w2LIZ.LIZIZ();
                if (boolLIZIZ != null) {
                    c536801wJ.LJ = boolLIZIZ.booleanValue();
                }
                if (Intrinsics.areEqual(c2063907w2LIZ.LIZ(), Boolean.FALSE)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("feed_share_task completed, chatId=");
                    sb2.append(conversation.getConversationShortId());
                    sb2.append(", current feedShareTaskCompletedChatIdList=");
                    sb2.append(c536801wJ.LIZ());
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                    C20224513y4.LIZ(Long.valueOf(conversation.getConversationShortId()), c536801wJ.LIZ());
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS24S0300100_36) (LINE:84017159) kotlin.jvm.internal.ALambdaS24S0300100_36.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS24S0300100_36(UserActiveStatusRepository userActiveStatusRepository, UserActiveStatusRepository userActiveStatusRepository2, long j, ConcurrentHashMap<String, Long> concurrentHashMap, Set<String> set) {
        Object obj;
        super(1);
        this.$t = set;
        this.l2 = userActiveStatusRepository;
        this.j3 = userActiveStatusRepository2;
        this.l0 = obj;
        this.l1 = concurrentHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS24S0300100_36) (LINE:84082695) kotlin.jvm.internal.ALambdaS24S0300100_36.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS24S0300100_36(Function2 function2, Function2<? super Boolean, ? super String, Unit> function22, long j, Conversation conversation, C536801wJ c536801wJ) {
        Object obj;
        super(1);
        this.$t = c536801wJ;
        this.l0 = function2;
        this.j3 = function22;
        this.l1 = obj;
        this.l2 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0000: IPUT (r8 I:int), (r2 I:kotlin.jvm.internal.ALambdaS24S0300100_36) (LINE:84148224) kotlin.jvm.internal.ALambdaS24S0300100_36.$t int, block:B:2:0x0000 */
    public ALambdaS24S0300100_36(InterfaceC1854380yFN interfaceC1854380yFN, InterfaceC1854380yFN interfaceC1854380yFN2, ConcurrentHashMap<String, Long> concurrentHashMap, ConcurrentHashMap<String, GroupActiveInfo> concurrentHashMap2, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = interfaceC1854380yFN;
        this.l1 = interfaceC1854380yFN2;
        this.l2 = concurrentHashMap;
        this.j3 = concurrentHashMap2;
    }
}
