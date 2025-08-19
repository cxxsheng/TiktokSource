package com.bytedance.android.shopping.orderlist.common.freq;

import X.C362870E4k;
import android.content.Context;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS183S1100000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes53.dex */
public final class OrderFreqControlManager {
    public final Context LIZ;
    public Map<String, Map<String, SingleFreqCache>> LIZJ;
    public final String LIZIZ = ECUserService.INSTANCE.getCurrentUserId();
    public final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public final Type LJ = new TypeToken<Map<String, Map<String, SingleFreqCache>>>() { // from class: X.0E21
    }.getType();

    public final Map<String, Map<String, SingleFreqCache>> LIZ() {
        if (!this.LIZLLL.get()) {
            LIZIZ();
        }
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("iesec_orderlist_freq", new ALambdaS838S0100000_7(this, 781));
        return this.LIZJ;
    }

    public final void LIZIZ() {
        Map<String, Map<String, SingleFreqCache>> linkedHashMap;
        if (this.LIZLLL.get()) {
            return;
        }
        Context context = this.LIZ;
        String strLIZ = null;
        if (context != null) {
            strLIZ = C362870E4k.LIZ(context, "__iesec_order_list_freq_control_key__");
        }
        Object objFromJson = GsonProtectorUtils.fromJson(GsonUtil.LIZ(), strLIZ, this.LJ);
        if (!TypeIntrinsics.isMutableMap(objFromJson) || (linkedHashMap = (Map) objFromJson) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        this.LIZJ = linkedHashMap;
        this.LIZLLL.compareAndSet(false, true);
    }

    public OrderFreqControlManager(Context context) {
        this.LIZ = context;
    }

    public static boolean LJII(SingleFreqCache singleFreqCache) {
        FreqStatus status;
        FreqStatus status2 = null;
        if (singleFreqCache != null) {
            status = singleFreqCache.getStatus();
        } else {
            status = null;
        }
        if (status != FreqStatus.STATUS_DEAD) {
            if (singleFreqCache != null) {
                status2 = singleFreqCache.getStatus();
            }
            if (status2 == FreqStatus.STATUS_FREEZE && singleFreqCache.getUnfreezeDate() != null) {
                Long unfreezeDate = singleFreqCache.getUnfreezeDate();
                Intrinsics.checkNotNull(unfreezeDate);
                if (unfreezeDate.longValue() >= System.currentTimeMillis()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, com.bytedance.android.shopping.orderlist.common.freq.JudgeStrategyResult> LJFF(com.bytedance.android.shopping.orderlist.common.freq.TransferParams r17) {
        /*
            r16 = this;
            com.bytedance.android.shopping.orderlist.common.freq.FreqStorage r0 = r17.getServerStore()
            r7 = 0
            if (r0 == 0) goto La5
            java.util.Map r2 = r0.getView()
            if (r2 == 0) goto La6
            java.util.Set r0 = r2.keySet()
        L11:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            if (r0 == 0) goto La9
            java.util.Iterator r5 = r0.iterator()
        L1c:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto La9
            java.lang.Object r0 = r5.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r3 = r17.getFreqLimitID()
            r4.append(r3)
            r4.append(r0)
            java.lang.String r12 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            r6 = r16
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, com.bytedance.android.shopping.orderlist.common.freq.SingleFreqCache>> r3 = r6.LIZJ
            if (r3 == 0) goto L70
            java.lang.Object r4 = r3.get(r12)
            java.util.Map r4 = (java.util.Map) r4
            if (r4 == 0) goto L70
            java.lang.String r3 = r6.LIZIZ
            java.lang.Object r3 = r4.get(r3)
            if (r3 == 0) goto L70
            com.bytedance.android.shopping.orderlist.common.freq.JudgeStrategyResult r4 = new com.bytedance.android.shopping.orderlist.common.freq.JudgeStrategyResult
            com.bytedance.android.shopping.orderlist.common.freq.SingleFreqCache r6 = new com.bytedance.android.shopping.orderlist.common.freq.SingleFreqCache
            java.util.LinkedList r9 = new java.util.LinkedList
            r9.<init>()
            java.util.LinkedList r10 = new java.util.LinkedList
            r10.<init>()
            java.util.LinkedList r11 = new java.util.LinkedList
            r11.<init>()
            r8 = r7
            r6.<init>(r7, r8, r9, r10, r11)
            java.lang.String r3 = ""
            r4.<init>(r3, r6)
            r1.put(r0, r4)
            goto L1c
        L70:
            com.bytedance.android.shopping.orderlist.common.freq.SingleFreqCache r6 = new com.bytedance.android.shopping.orderlist.common.freq.SingleFreqCache
            java.util.LinkedList r9 = new java.util.LinkedList
            r9.<init>()
            java.util.LinkedList r10 = new java.util.LinkedList
            r10.<init>()
            java.util.LinkedList r11 = new java.util.LinkedList
            r11.<init>()
            r8 = r7
            r6.<init>(r7, r8, r9, r10, r11)
            long r14 = java.lang.System.currentTimeMillis()
            java.lang.Object r3 = r2.get(r0)
            java.util.List r3 = (java.util.List) r3
            r6.setView(r3)
            com.bytedance.android.shopping.orderlist.common.freq.JudgeStrategyParams r10 = new com.bytedance.android.shopping.orderlist.common.freq.JudgeStrategyParams
            java.util.List r13 = r17.getStrategy()
            r11 = r6
            r10.<init>(r11, r12, r13, r14)
            com.bytedance.android.shopping.orderlist.common.freq.JudgeStrategyResult r3 = LJI(r10)
            r1.put(r0, r3)
            goto L1c
        La5:
            r2 = r7
        La6:
            r0 = r7
            goto L11
        La9:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.orderlist.common.freq.OrderFreqControlManager.LJFF(com.bytedance.android.shopping.orderlist.common.freq.TransferParams):java.util.Map");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008e A[PHI: r2 r12
      0x008e: PHI (r2v8 com.bytedance.android.shopping.orderlist.common.freq.FreqParam) = 
      (r2v7 com.bytedance.android.shopping.orderlist.common.freq.FreqParam)
      (r2v9 com.bytedance.android.shopping.orderlist.common.freq.FreqParam)
     binds: [B:72:0x012f, B:31:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x008e: PHI (r12v3 int) = (r12v0 int), (r12v4 int) binds: [B:72:0x012f, B:31:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0101 A[PHI: r16
      0x0101: PHI (r16v4 java.util.List<java.lang.Long>) = (r16v3 java.util.List<java.lang.Long>), (r16v5 java.util.List<java.lang.Long>) binds: [B:47:0x00d1, B:55:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0109 A[ADDED_TO_REGION, EDGE_INSN: B:59:0x0109->B:111:0x000a BREAK  A[LOOP:1: B:8:0x0021->B:60:0x010b]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012d A[PHI: r2
      0x012d: PHI (r2v7 com.bytedance.android.shopping.orderlist.common.freq.FreqParam) = 
      (r2v6 com.bytedance.android.shopping.orderlist.common.freq.FreqParam)
      (r2v9 com.bytedance.android.shopping.orderlist.common.freq.FreqParam)
      (r2v9 com.bytedance.android.shopping.orderlist.common.freq.FreqParam)
      (r2v9 com.bytedance.android.shopping.orderlist.common.freq.FreqParam)
     binds: [B:70:0x012c, B:26:0x007c, B:28:0x0082, B:30:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0133 A[PHI: r12
      0x0133: PHI (r12v1 int) = (r12v0 int), (r12v3 int), (r12v3 int) binds: [B:72:0x012f, B:33:0x0092, B:35:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.shopping.orderlist.common.freq.JudgeStrategyResult LJI(com.bytedance.android.shopping.orderlist.common.freq.JudgeStrategyParams r21) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.orderlist.common.freq.OrderFreqControlManager.LJI(com.bytedance.android.shopping.orderlist.common.freq.JudgeStrategyParams):com.bytedance.android.shopping.orderlist.common.freq.JudgeStrategyResult");
    }

    public final void LIZLLL(String id, SingleFreqCache singleCache) {
        Map<String, Map<String, SingleFreqCache>> map;
        Map<String, SingleFreqCache> map2;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(singleCache, "singleCache");
        Map<String, Map<String, SingleFreqCache>> map3 = this.LIZJ;
        if ((map3 == null || map3.get(id) == null) && (map = this.LIZJ) != null) {
            map.put(id, new LinkedHashMap());
        }
        Map<String, Map<String, SingleFreqCache>> map4 = this.LIZJ;
        if (map4 != null && (map2 = map4.get(id)) != null) {
            map2.put(this.LIZIZ, singleCache);
        }
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("iesec_orderlist_freq", new ALambdaS183S1100000_7(id, singleCache, 18));
        Context context = this.LIZ;
        if (context != null) {
            String json = GsonProtectorUtils.toJson(GsonUtil.LIZ(), this.LIZJ, this.LJ);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            C362870E4k.LIZIZ(context, "__iesec_order_list_freq_control_key__", json);
            OrderCommonLog.LIZJ("iesec_orderlist_freq", new ALambdaS838S0100000_7(this, 782));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.shopping.orderlist.common.freq.ConsumeResult LJ(java.lang.String r5, java.util.List r6) {
        /*
            r4 = this;
            java.lang.String r0 = "freqLimitId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            if (r6 != 0) goto Ld
            java.lang.String r0 = X.C362190E1u.LIZIZ
            java.util.List r6 = kotlin.collections.CollectionsKt.listOf(r0)
        Ld:
            java.util.Iterator r3 = r6.iterator()
        L11:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L60
            java.lang.Object r2 = r3.next()
            java.lang.String r2 = (java.lang.String) r2
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, com.bytedance.android.shopping.orderlist.common.freq.SingleFreqCache>> r1 = r4.LIZJ
            if (r1 == 0) goto L5e
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r5)
            r0.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            java.lang.Object r1 = r1.get(r0)
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L5e
            java.lang.String r0 = r4.LIZIZ
            java.lang.Object r0 = r1.get(r0)
            com.bytedance.android.shopping.orderlist.common.freq.SingleFreqCache r0 = (com.bytedance.android.shopping.orderlist.common.freq.SingleFreqCache) r0
            if (r0 == 0) goto L44
            r0.getUnfreezeDate()
        L44:
            boolean r0 = LJII(r0)
            if (r0 != 0) goto L11
            com.bytedance.android.shopping.orderlist.common.freq.ConsumeResult r1 = new com.bytedance.android.shopping.orderlist.common.freq.ConsumeResult
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r5)
            r0.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.<init>(r0)
            return r1
        L5e:
            r0 = 0
            goto L44
        L60:
            com.bytedance.android.shopping.orderlist.common.freq.ConsumeResult r1 = new com.bytedance.android.shopping.orderlist.common.freq.ConsumeResult
            java.lang.String r0 = ""
            r1.<init>(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.orderlist.common.freq.OrderFreqControlManager.LJ(java.lang.String, java.util.List):com.bytedance.android.shopping.orderlist.common.freq.ConsumeResult");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.android.shopping.orderlist.common.freq.ProduceFreq r23, final boolean r24) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.orderlist.common.freq.OrderFreqControlManager.LIZJ(com.bytedance.android.shopping.orderlist.common.freq.ProduceFreq, boolean):void");
    }
}
