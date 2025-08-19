package kotlin.jvm.internal;

import X.C029D;
import X.C1695330u6q;
import X.C1695420u6z;
import X.C1695530u7A;
import X.C1745560vPr;
import X.C1745570vPs;
import X.C1865790yXm;
import X.C2246011Com;
import X.C2246801Cq3;
import android.os.SystemClock;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.PushCheckerScene;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.payment.ability.PaymentGrowthAdUnlockAbility;
import com.ss.android.ugc.aweme.payment.api.GetSendAwardConfigResponseV2;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class ALambdaS17S0101100_48 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public long j2;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S0101100_48 aLambdaS17S0101100_48, Object obj) {
        boolean z;
        CheckResult it = (CheckResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getPass()) {
            STFinishNoticeHelper sTFinishNoticeHelper = STFinishNoticeHelper.a;
            C1745560vPr c1745560vPrLIZ = C1745570vPs.LIZ((Message) aLambdaS17S0101100_48.l0, null, null, new C2246011Com(aLambdaS17S0101100_48.i1, SystemClock.elapsedRealtime()), aLambdaS17S0101100_48.i1, 6);
            long j = aLambdaS17S0101100_48.j2;
            sTFinishNoticeHelper.getClass();
            if (C1865790yXm.LJI() && !C1865790yXm.LJIIIIZZ() && !C1865790yXm.LJIIIZ() && !C1865790yXm.LJIIJJI() && !C1865790yXm.LJFF()) {
                z = true;
            } else {
                z = false;
            }
            C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
            CheckResult checkResultLIZJ = C2246801Cq3.LIZJ(c1745560vPrLIZ);
            if (checkResultLIZJ.getPass() && (z || !C1865790yXm.LJI())) {
                IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(STFinishNoticeHelper.e, c1745560vPrLIZ.LIZ, "stage_pre_request", System.currentTimeMillis() - j, new CheckResult(true, ""), null, 16, null);
                STFinishNoticeHelper.LJIILJJIL(c1745560vPrLIZ.LIZ);
            } else {
                IMModuleTag iMModuleTag = IMModuleTag.INNER_PUSH;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("show im push failed: ");
                sb.append(checkResultLIZJ);
                sb.append(", add it to assemble list");
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(STFinishNoticeHelper.e, c1745560vPrLIZ.LIZ, "stage_pre_request", System.currentTimeMillis() - j, checkResultLIZJ, null, 16, null);
                Message message = c1745560vPrLIZ.LIZ;
                C2246801Cq3.LJIL(message, PushCheckerScene.ST_NOTICE, new ALambdaS144S0101000_48(message, c1745560vPrLIZ.LJ, 0), false);
            }
        } else {
            IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(STFinishNoticeHelper.e, (Message) aLambdaS17S0101100_48.l0, "stage_pre_request", System.currentTimeMillis() - aLambdaS17S0101100_48.j2, it, null, 16, null);
            IMModuleTag iMModuleTag2 = IMModuleTag.INNER_PUSH;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ImLog_Push add im chat push failed for: ");
            sb2.append(it);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S0101100_48 aLambdaS17S0101100_48, Object obj) {
        Integer numLIZJ;
        int i;
        C1695420u6z c1695420u6z;
        long jLongValue;
        Long lValueOf;
        String strLIZ;
        C029D c029dLJJLIIIJLJLI = ((GetSendAwardConfigResponseV2) obj).LJJLIIIJLJLI();
        if (c029dLJJLIIIJLJLI != null && (numLIZJ = c029dLJJLIIIJLJLI.LIZJ()) != null && numLIZJ.intValue() == 0) {
            List<C1695530u7A> listLIZ = c029dLJJLIIIJLJLI.LIZ();
            if (listLIZ != null) {
                PaymentGrowthAdUnlockAbility paymentGrowthAdUnlockAbility = (PaymentGrowthAdUnlockAbility) aLambdaS17S0101100_48.l0;
                long j = aLambdaS17S0101100_48.j2;
                int i2 = paymentGrowthAdUnlockAbility.LJJI;
                Iterator<T> it = listLIZ.iterator();
                boolean z = true;
                while (true) {
                    lValueOf = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    C1695530u7A c1695530u7A = (C1695530u7A) it.next();
                    c1695530u7A.LJFF = Long.valueOf(j);
                    if (z) {
                        if (1 <= i2) {
                            int i3 = 1;
                            while (true) {
                                C1695530u7A c1695530u7A2 = paymentGrowthAdUnlockAbility.LJIL.get(i3);
                                if (c1695530u7A2 != null) {
                                    strLIZ = c1695530u7A2.LIZ();
                                } else {
                                    strLIZ = null;
                                }
                                if (Intrinsics.areEqual(strLIZ, c1695530u7A.LIZ())) {
                                    paymentGrowthAdUnlockAbility.LJIL.put(i3, c1695530u7A);
                                    if (i3 == 1) {
                                        paymentGrowthAdUnlockAbility.LJJ = true;
                                    }
                                } else {
                                    if (i3 == i2) {
                                        break;
                                    }
                                    i3++;
                                }
                            }
                        }
                        int i4 = paymentGrowthAdUnlockAbility.LJJI + 1;
                        paymentGrowthAdUnlockAbility.LJJI = i4;
                        paymentGrowthAdUnlockAbility.LJIL.put(i4, c1695530u7A);
                        z = false;
                    } else {
                        int i5 = paymentGrowthAdUnlockAbility.LJJI + 1;
                        paymentGrowthAdUnlockAbility.LJJI = i5;
                        paymentGrowthAdUnlockAbility.LJIL.put(i5, c1695530u7A);
                    }
                }
                paymentGrowthAdUnlockAbility.LJJIJLIJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append((char) 12304);
                C1695330u6q c1695330u6q = paymentGrowthAdUnlockAbility.LIZ;
                if (c1695330u6q != null) {
                    lValueOf = Long.valueOf(c1695330u6q.LJIIL);
                }
                sb.append(lValueOf);
                sb.append("】updateAwardConfigs: ");
                sb.append(paymentGrowthAdUnlockAbility.LJJIJIIJI());
                StringBuilderCache.release(sb);
            }
            PaymentGrowthAdUnlockAbility paymentGrowthAdUnlockAbility2 = (PaymentGrowthAdUnlockAbility) aLambdaS17S0101100_48.l0;
            C1695330u6q c1695330u6q2 = paymentGrowthAdUnlockAbility2.LIZ;
            if (c1695330u6q2 != null && (c1695420u6z = c1695330u6q2.LJI) != null) {
                c1695420u6z.LJIILLIIL = Intrinsics.areEqual(c029dLJJLIIIJLJLI.LIZLLL(), Boolean.TRUE);
                Long lLIZIZ = c029dLJJLIIIJLJLI.LIZIZ();
                if (lLIZIZ != null) {
                    jLongValue = lLIZIZ.longValue();
                } else {
                    jLongValue = 0;
                }
                c1695420u6z.LJIIZILJ = jLongValue;
                paymentGrowthAdUnlockAbility2.LJJIIJ = Boolean.valueOf(c1695420u6z.LJIILLIIL);
                paymentGrowthAdUnlockAbility2.LJJIIJZLJL = Long.valueOf(c1695420u6z.LJIIZILJ);
            }
            PaymentGrowthAdUnlockAbility paymentGrowthAdUnlockAbility3 = (PaymentGrowthAdUnlockAbility) aLambdaS17S0101100_48.l0;
            if (Intrinsics.areEqual(c029dLJJLIIIJLJLI.LIZLLL(), Boolean.TRUE)) {
                i = aLambdaS17S0101100_48.i1 + 2;
            } else {
                i = -1;
            }
            paymentGrowthAdUnlockAbility3.LJJIFFI = i;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S0101100_48(Message message, int i, long j, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = message;
        this.i1 = i;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S0101100_48(PaymentGrowthAdUnlockAbility paymentGrowthAdUnlockAbility, int i, long j, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = paymentGrowthAdUnlockAbility;
        this.i1 = i;
        this.j2 = j;
    }
}
