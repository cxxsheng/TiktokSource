package kotlin.jvm.internal;

import X.C1740710vI2;
import X.C1745020vOz;
import X.C561090Lsm;
import X.C561140Lsr;
import X.InterfaceC557150LmQ;
import X.RunnableC557160LmR;
import android.os.SystemClock;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.AckApplyEntryResp;
import com.bytedance.im.core.proto.ApplyErrorCode;
import com.bytedance.im.core.proto.ApplyStatusCode;
import com.bytedance.im.core.proto.ConversationApplyInfo;
import com.bytedance.im.core.proto.MultiAckConversationApplyResponseBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public class ALambdaS2S1400100_13 extends Lambda implements Function0 {
    public final int $t;
    public long j5;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v2 */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S1400100_13 aLambdaS2S1400100_13) {
        ApplyStatusCode applyStatusCode;
        ?? r5;
        C561140Lsr c561140Lsr = (C561140Lsr) aLambdaS2S1400100_13.l2;
        ConversationApplyInfo conversationApplyInfo = (ConversationApplyInfo) aLambdaS2S1400100_13.l3;
        if (conversationApplyInfo != null) {
            applyStatusCode = conversationApplyInfo.apply_status;
        } else {
            applyStatusCode = null;
        }
        c561140Lsr.LJFF = applyStatusCode;
        ((C561090Lsm) aLambdaS2S1400100_13.l4).fl1(c561140Lsr, CollectionsKt__CollectionsKt.mutableListOf(1));
        C561090Lsm c561090Lsm = (C561090Lsm) aLambdaS2S1400100_13.l4;
        c561090Lsm.f.postDelayed(new RunnableC557160LmR(c561090Lsm, (C561140Lsr) aLambdaS2S1400100_13.l2), 300L);
        C561140Lsr c561140Lsr2 = (C561140Lsr) aLambdaS2S1400100_13.l2;
        if (c561140Lsr2.LJFF == ApplyStatusCode.AGREE) {
            r5 = 1;
        } else {
            r5 = 0;
        }
        ((C561090Lsm) aLambdaS2S1400100_13.l4).bl1("single", r5, c561140Lsr2);
        ((C561090Lsm) aLambdaS2S1400100_13.l4).cl1(true, true, r5, Long.valueOf(((C561140Lsr) aLambdaS2S1400100_13.l2).LJ), (IMError) aLambdaS2S1400100_13.l1, aLambdaS2S1400100_13.s0, null, SystemClock.elapsedRealtime() - aLambdaS2S1400100_13.j5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S1400100_13 aLambdaS2S1400100_13) {
        ApplyStatusCode applyStatusCode;
        C561140Lsr c561140Lsr = (C561140Lsr) aLambdaS2S1400100_13.l2;
        ConversationApplyInfo conversationApplyInfo = (ConversationApplyInfo) aLambdaS2S1400100_13.l3;
        if (conversationApplyInfo != null) {
            applyStatusCode = conversationApplyInfo.apply_status;
        } else {
            applyStatusCode = null;
        }
        c561140Lsr.LJFF = applyStatusCode;
        C561090Lsm c561090Lsm = (C561090Lsm) aLambdaS2S1400100_13.l4;
        c561090Lsm.f.postDelayed(new RunnableC557160LmR(c561090Lsm, c561140Lsr), 0L);
        ((C561090Lsm) aLambdaS2S1400100_13.l4).cl1(true, false, true, Long.valueOf(((C561140Lsr) aLambdaS2S1400100_13.l2).LJ), (IMError) aLambdaS2S1400100_13.l1, aLambdaS2S1400100_13.s0, null, SystemClock.elapsedRealtime() - aLambdaS2S1400100_13.j5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S1400100_13 aLambdaS2S1400100_13) {
        Integer num;
        String str;
        List<? extends Object> arrayList;
        List<AckApplyEntryResp> list;
        boolean z;
        List<AckApplyEntryResp> list2;
        List<Object> adapterData;
        IMModuleTag iMModuleTag = IMModuleTag.ENTER_GROUP_REVIEW;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("batchIgnore onSuccess status:");
        MultiAckConversationApplyResponseBody multiAckConversationApplyResponseBody = (MultiAckConversationApplyResponseBody) aLambdaS2S1400100_13.l3;
        String str2 = null;
        if (multiAckConversationApplyResponseBody != null) {
            num = multiAckConversationApplyResponseBody.status;
        } else {
            num = null;
        }
        sb.append(num);
        sb.append(", status_msg:");
        MultiAckConversationApplyResponseBody multiAckConversationApplyResponseBody2 = (MultiAckConversationApplyResponseBody) aLambdaS2S1400100_13.l3;
        if (multiAckConversationApplyResponseBody2 != null) {
            str = multiAckConversationApplyResponseBody2.status_msg;
        } else {
            str = null;
        }
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        MultiAckConversationApplyResponseBody multiAckConversationApplyResponseBody3 = (MultiAckConversationApplyResponseBody) aLambdaS2S1400100_13.l3;
        if (multiAckConversationApplyResponseBody3 != null) {
            str2 = multiAckConversationApplyResponseBody3.status_msg;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(str2)) {
            C1745020vOz.LIZJ(C1740710vI2.LIZJ(), str2, 12);
        }
        InterfaceC557150LmQ interfaceC557150LmQ = ((C561090Lsm) aLambdaS2S1400100_13.l4).g;
        if (interfaceC557150LmQ == null || (adapterData = interfaceC557150LmQ.getAdapterData()) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) adapterData)) == null) {
            arrayList = new ArrayList<>();
        }
        MultiAckConversationApplyResponseBody multiAckConversationApplyResponseBody4 = (MultiAckConversationApplyResponseBody) aLambdaS2S1400100_13.l3;
        if (multiAckConversationApplyResponseBody4 != null && (list2 = multiAckConversationApplyResponseBody4.apply_resp_list) != null) {
            C561090Lsm c561090Lsm = (C561090Lsm) aLambdaS2S1400100_13.l4;
            for (AckApplyEntryResp ackApplyEntryResp : list2) {
                Iterator<? extends Object> it = arrayList.iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (next instanceof C561140Lsr) {
                            long j = ((C561140Lsr) next).LJ;
                            Long l = ackApplyEntryResp.apply_id;
                            if (l != null && j == l.longValue()) {
                                if (i >= 0) {
                                    Integer num2 = ackApplyEntryResp.status;
                                    c561090Lsm.getClass();
                                    if (C561090Lsm.el1(num2)) {
                                        arrayList.remove(i);
                                    }
                                }
                            }
                        }
                        i++;
                    }
                }
            }
        }
        InterfaceC557150LmQ interfaceC557150LmQ2 = ((C561090Lsm) aLambdaS2S1400100_13.l4).g;
        if (interfaceC557150LmQ2 != null) {
            interfaceC557150LmQ2.updateData(arrayList);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS2S1400100_13.j5;
        MultiAckConversationApplyResponseBody multiAckConversationApplyResponseBody5 = (MultiAckConversationApplyResponseBody) aLambdaS2S1400100_13.l3;
        if (multiAckConversationApplyResponseBody5 != null && (list = multiAckConversationApplyResponseBody5.apply_resp_list) != null && !list.isEmpty()) {
            C561090Lsm c561090Lsm2 = (C561090Lsm) aLambdaS2S1400100_13.l4;
            IMError iMError = (IMError) aLambdaS2S1400100_13.l2;
            String str3 = aLambdaS2S1400100_13.s0;
            for (AckApplyEntryResp ackApplyEntryResp2 : list) {
                Integer num3 = ackApplyEntryResp2.status;
                int value = ApplyErrorCode.APPLY_SUCCESS.getValue();
                if (num3 != null && num3.intValue() == value) {
                    z = true;
                } else {
                    z = false;
                }
                c561090Lsm2.cl1(false, false, z, ackApplyEntryResp2.apply_id, iMError, str3, ackApplyEntryResp2.status, jElapsedRealtime);
            }
        } else {
            List list3 = (List) aLambdaS2S1400100_13.l1;
            C561090Lsm c561090Lsm3 = (C561090Lsm) aLambdaS2S1400100_13.l4;
            IMError iMError2 = (IMError) aLambdaS2S1400100_13.l2;
            String str4 = aLambdaS2S1400100_13.s0;
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                c561090Lsm3.cl1(false, false, false, Long.valueOf(((Number) it2.next()).longValue()), iMError2, str4, null, jElapsedRealtime);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS2S1400100_13) (LINE:117637129) kotlin.jvm.internal.ALambdaS2S1400100_13.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS2S1400100_13(MultiAckConversationApplyResponseBody multiAckConversationApplyResponseBody, MultiAckConversationApplyResponseBody multiAckConversationApplyResponseBody2, C561090Lsm c561090Lsm, long j, List<Long> list, IMError iMError, String str) {
        Object obj;
        super(0);
        this.$t = str;
        this.l3 = multiAckConversationApplyResponseBody;
        this.l4 = multiAckConversationApplyResponseBody2;
        this.j5 = c561090Lsm;
        this.l1 = obj;
        this.l2 = list;
        this.s0 = iMError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1400100_13(C561140Lsr c561140Lsr, ConversationApplyInfo conversationApplyInfo, C561090Lsm c561090Lsm, IMError iMError, String str, long j, int i) {
        super(0);
        this.$t = i;
        this.l2 = c561140Lsr;
        this.l3 = conversationApplyInfo;
        this.l4 = c561090Lsm;
        this.l1 = iMError;
        this.s0 = str;
        this.j5 = j;
    }
}
