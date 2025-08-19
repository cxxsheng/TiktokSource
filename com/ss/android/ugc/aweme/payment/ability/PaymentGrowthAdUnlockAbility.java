package com.ss.android.ugc.aweme.payment.ability;

import X.C1023260ccr;
import X.C1694220u53;
import X.C1694230u54;
import X.C1695330u6q;
import X.C1695410u6y;
import X.C1695420u6z;
import X.C1695530u7A;
import X.C1695570u7E;
import X.C1697090u9g;
import X.C19761912Dm;
import X.C1CZZ;
import X.C2237391Cas;
import X.C2237401Cat;
import X.C2237421Cav;
import X.C2237431Caw;
import X.C649602Yp;
import X.C960850b0C;
import X.C964130b5U;
import X.InterfaceC2236631CZe;
import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.payment.api.SendAwardResponse;
import com.ss.android.ugc.aweme.payment.experiment.PlayletGrowthIAAPreloadExp;
import com.ss.android.ugc.aweme.payment.util.AdChargeMonitor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class PaymentGrowthAdUnlockAbility extends PaymentAdUnlockAbility {
    public final String LJJJJ = "活动太火爆了，奖励领取失败";
    public List<Integer> LJJJJI = new ArrayList();
    public List<String> LJJJJIZL = new ArrayList();
    public boolean LJJJJJ;
    public C2237391Cas LJJJJJL;

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final String LJJJ() {
        return "倒计时 {{countdown}}s领奖励";
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final String LJJJI() {
        return this.LJJJJ;
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJLIIIJJIZ() {
        C2237391Cas c2237391Cas = this.LJJJJJL;
        if (c2237391Cas != null) {
            c2237391Cas.LJIIJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJL() {
        this.LJJJJI = new ArrayList();
        this.LJJJJIZL = new ArrayList();
        this.LJJJJJ = false;
        C2237391Cas c2237391Cas = this.LJJJJJL;
        if (c2237391Cas != null) {
            c2237391Cas.LJII();
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final String LJJIJLIJ() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaymentGrowthAdUnlockAbility[");
        sb.append(hashCode());
        sb.append("][");
        C1695330u6q c1695330u6q = this.LIZ;
        Integer num = null;
        if (c1695330u6q != null) {
            str = c1695330u6q.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("][");
        C1695330u6q c1695330u6q2 = this.LIZ;
        if (c1695330u6q2 != null) {
            num = c1695330u6q2.LIZLLL;
        }
        sb.append(num);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJJZ() {
        String str;
        Integer num;
        InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
        if (interfaceC2236631CZe != null) {
            List<Integer> list = this.LJJJJI;
            List<String> list2 = this.LJJJJIZL;
            C1695330u6q c1695330u6q = this.LIZ;
            String str2 = null;
            if (c1695330u6q != null) {
                str2 = c1695330u6q.LIZ;
                str = c1695330u6q.LJ;
                num = c1695330u6q.LIZLLL;
            } else {
                str = null;
                num = null;
            }
            interfaceC2236631CZe.LJJI(new C1694220u53(list, list2, str2, str, num, null, this.LJJII - 1, 64));
        }
        this.LJJJJJ = true;
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility, X.C1CZL
    public final void onShow() {
        Long lValueOf;
        LJJIJLIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append((char) 12304);
        C1695330u6q c1695330u6q = this.LIZ;
        Long lValueOf2 = null;
        if (c1695330u6q != null) {
            lValueOf = Long.valueOf(c1695330u6q.LJIIL);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append("】on show, currentLoadAdIndex: ");
        sb.append(this.LJJII);
        sb.append(", totalAdCount: ");
        sb.append(this.LJJI);
        StringBuilderCache.release(sb);
        C1695420u6z c1695420u6zLJJIIZ = LJJIIZ();
        if (c1695420u6zLJJIIZ != null && c1695420u6zLJJIIZ.LJIILLIIL && this.LJJII + 1 > this.LJJI) {
            LJJIJLIJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((char) 12304);
            C1695330u6q c1695330u6q2 = this.LIZ;
            if (c1695330u6q2 != null) {
                lValueOf2 = Long.valueOf(c1695330u6q2.LJIIL);
            }
            sb2.append(lValueOf2);
            sb2.append("】getAwardConfigs[on show][");
            sb2.append(Math.max(this.LJJIFFI, 1));
            sb2.append(']');
            StringBuilderCache.release(sb2);
            LJJIJ(Math.max(this.LJJIFFI, 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJJIL() {
        C1695530u7A c1695530u7A;
        C1695420u6z c1695420u6z;
        List<C1695530u7A> list;
        if (!PlayletGrowthIAAPreloadExp.LIZ().LIZLLL()) {
            super.LJJJIL();
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = this.LJIL.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            C1695530u7A c1695530u7AValueAt = this.LJIL.valueAt(i2);
            Intrinsics.checkNotNullExpressionValue(c1695530u7AValueAt, "valueAt(...)");
            arrayList.add(c1695530u7AValueAt);
        }
        C1695420u6z c1695420u6zLJJIIZ = LJJIIZ();
        if (c1695420u6zLJJIIZ != null && (list = c1695420u6zLJJIIZ.LIZLLL) != null) {
            c1695530u7A = (C1695530u7A) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        } else {
            c1695530u7A = null;
        }
        this.LJJI = 0;
        this.LJIL.clear();
        if (c1695530u7A != null) {
            String strLIZ = c1695530u7A.LIZ();
            int size2 = arrayList.size();
            while (true) {
                if (i < size2) {
                    if (Intrinsics.areEqual(((C1695530u7A) arrayList.get(i)).LIZ(), strLIZ)) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            if (i != -1) {
                int size3 = arrayList.size();
                for (int i3 = i; i3 < size3; i3++) {
                    this.LJIL.put((i3 - i) + 1, arrayList.get(i3));
                    this.LJJI++;
                }
            } else {
                this.LJIL.put(1, c1695530u7A);
                this.LJJI = 1;
            }
            this.LJJII = 1;
        }
        C1695330u6q c1695330u6q = this.LIZ;
        if (c1695330u6q != null && (c1695420u6z = c1695330u6q.LJI) != null) {
            Boolean bool = this.LJJIIJ;
            if (bool != null) {
                c1695420u6z.LJIILLIIL = bool.booleanValue();
            }
            Long l = this.LJJIIJZLJL;
            if (l != null) {
                c1695420u6z.LJIIZILJ = l.longValue();
            }
        }
        LJJIJLIJ();
        LJJIJIIJI();
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJJLL(int i) {
        C2237391Cas c2237391Cas = this.LJJJJJL;
        if (c2237391Cas != null) {
            c2237391Cas.LJI(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJ(JSONObject category) {
        Intrinsics.checkNotNullParameter(category, "category");
        InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
        if (interfaceC2236631CZe != null) {
            interfaceC2236631CZe.LJIJJLI("iap_turn_iaa_send_award", category);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJIIJZLJL(JSONObject category) {
        Intrinsics.checkNotNullParameter(category, "category");
        InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
        if (interfaceC2236631CZe != null) {
            interfaceC2236631CZe.LJIJJLI("iap_turn_iaa_report_viewing_fail", category);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility, X.C1CZL
    public final void LJIIJ(C1CZZ paymentDataProvider) {
        Intrinsics.checkNotNullParameter(paymentDataProvider, "paymentDataProvider");
        super.LJIIJ(paymentDataProvider);
        C2237391Cas c2237391Cas = new C2237391Cas();
        c2237391Cas.LIZLLL(this.LJII, this.LJIIIIZZ, this.LIZ, this.LJJIJ);
        this.LJJJJJL = c2237391Cas;
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJIFFI(JSONObject category) {
        Intrinsics.checkNotNullParameter(category, "category");
        InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
        if (interfaceC2236631CZe != null) {
            interfaceC2236631CZe.LJIJJLI("iap_turn_iaa_status_show", category);
        }
        C2237391Cas c2237391Cas = this.LJJJJJL;
        if (c2237391Cas != null) {
            C1697090u9g.LJIILLIIL(c2237391Cas.LIZ, "iaa_ad_load", category, false, c2237391Cas.LIZLLL);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJIIJ(JSONObject category) {
        Intrinsics.checkNotNullParameter(category, "category");
        InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
        if (interfaceC2236631CZe != null) {
            interfaceC2236631CZe.LJIJJLI("iap_turn_iaa_get_award_config", category);
        }
        C2237391Cas c2237391Cas = this.LJJJJJL;
        if (c2237391Cas != null) {
            C1697090u9g.LJIILLIIL(c2237391Cas.LIZ, "iaa_get_award_config", category, false, c2237391Cas.LIZLLL);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final String LJJIJIIJIL(C1695530u7A awardConfig) {
        C1695410u6y c1695410u6y;
        Integer numLIZIZ;
        int iIntValue;
        Intrinsics.checkNotNullParameter(awardConfig, "awardConfig");
        List<C1695410u6y> listLIZIZ = awardConfig.LIZIZ();
        if (listLIZIZ == null || (c1695410u6y = (C1695410u6y) CollectionsKt___CollectionsKt.last((List) listLIZIZ)) == null || (numLIZIZ = c1695410u6y.LIZIZ()) == null || 1 > (iIntValue = numLIZIZ.intValue()) || iIntValue >= 100) {
            return "解锁成功";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("已解锁 ");
        sb.append(iIntValue);
        sb.append('%');
        String strRelease = StringBuilderCache.release(sb);
        if (strRelease == null) {
            return "解锁成功";
        }
        return strRelease;
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final boolean LJJJJ(int i) {
        String strLJJIJLIJ = LJJIJLIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isHasReward: total ad count=");
        sb.append(this.LJJI);
        sb.append(", currentLoadAdIndex=");
        sb.append(i);
        ALog.i(strLJJIJLIJ, StringBuilderCache.release(sb));
        if (i < this.LJJI) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0130 A[PHI: r7
      0x0130: PHI (r7v3 java.lang.String) = (r7v0 java.lang.String), (r7v4 java.lang.String) binds: [B:60:0x012e, B:58:0x012a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0134 A[PHI: r7
      0x0134: PHI (r7v2 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:60:0x012e, B:62:0x0132] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ac A[PHI: r2 r5
      0x01ac: PHI (r2v3 long) = (r2v6 long), (r2v7 long) binds: [B:70:0x0144, B:68:0x0140] A[DONT_GENERATE, DONT_INLINE]
      0x01ac: PHI (r5v0 java.lang.String) = (r5v2 java.lang.String), (r5v3 java.lang.String) binds: [B:70:0x0144, B:68:0x0140] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJ(int r45) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.ability.PaymentGrowthAdUnlockAbility.LJJIJ(int):void");
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJLIIIIJ(int i, String str) {
        C2237391Cas c2237391Cas = this.LJJJJJL;
        if (c2237391Cas != null) {
            c2237391Cas.LJIIIIZZ(i, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJI(Map logMap, boolean z) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C2237391Cas c2237391Cas = this.LJJJJJL;
        if (c2237391Cas != null) {
            c2237391Cas.LIZ(logMap, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJLIIIJILLIZJL(Map logMap, boolean z) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        super.LJJLIIIJILLIZJL(logMap, z);
        C2237391Cas c2237391Cas = this.LJJJJJL;
        if (c2237391Cas != null) {
            c2237391Cas.LJIIIZ(logMap, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJIII(JSONObject category, AdChargeMonitor.SuccessType successType) {
        Intrinsics.checkNotNullParameter(category, "category");
        InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
        if (interfaceC2236631CZe != null) {
            interfaceC2236631CZe.LJIJJLI("iap_turn_iaa_status_show", category);
        }
        C2237391Cas c2237391Cas = this.LJJJJJL;
        if (c2237391Cas != null) {
            c2237391Cas.LIZJ(category, successType);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJJJZI(Map logMap, boolean z) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        super.LJJJJZI(logMap, z);
        C2237391Cas c2237391Cas = this.LJJJJJL;
        if (c2237391Cas != null) {
            C2237421Cav c2237421CavLIZ = C2237401Cat.LIZ(c2237391Cas.LIZ, c2237391Cas.LJ, logMap, z);
            String str = c2237391Cas.LIZIZ;
            if (str == null) {
                str = "";
            }
            c2237421CavLIZ.getClass();
            C2237421Cav c2237421Cav = C2237401Cat.LIZIZ;
            if (!Intrinsics.areEqual(c2237421CavLIZ, c2237421Cav)) {
                c2237421CavLIZ.LIZ = str;
            }
            if (!Intrinsics.areEqual(c2237421CavLIZ, c2237421Cav) && c2237421CavLIZ.LJFF == 0) {
                c2237421CavLIZ.LJFF = System.currentTimeMillis();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJIL(int i, Map<String, String> logMap) {
        C1695420u6z c1695420u6zLJJIIZ;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (this.LJJII + 1 >= this.LJJI && (c1695420u6zLJJIIZ = LJJIIZ()) != null && c1695420u6zLJJIIZ.LJIILLIIL) {
            LJJIJLIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 12304);
            C1695330u6q c1695330u6q = this.LIZ;
            if (c1695330u6q != null) {
                lValueOf = Long.valueOf(c1695330u6q.LJIIL);
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            sb.append("】getAwardConfigs[getMoreAdConfig][");
            sb.append(this.LJJIFFI);
            sb.append(']');
            StringBuilderCache.release(sb);
            LJJIJ(this.LJJIFFI);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJII(int i, Boolean bool, Map<String, String> logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C2237391Cas c2237391Cas = this.LJJJJJL;
        if (c2237391Cas != null) {
            c2237391Cas.LIZIZ(i, bool, logMap);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJJLIIL(String errorDesc, Map logMap, boolean z) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
        super.LJJJLIIL(errorDesc, logMap, z);
        C2237391Cas c2237391Cas = this.LJJJJJL;
        if (c2237391Cas != null) {
            c2237391Cas.LJFF(logMap, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJIL(C1695530u7A c1695530u7A, C19761912Dm rewardInfo, Map<String, String> logMap) throws JSONException {
        C1695410u6y c1695410u6y;
        Integer numLIZIZ;
        C2237431Caw c2237431CawLIZJ;
        C960850b0C c960850b0CLJ;
        Intrinsics.checkNotNullParameter(rewardInfo, "rewardInfo");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (c1695530u7A == null) {
            return;
        }
        if (LJJJJI(logMap)) {
            C1695570u7E c1695570u7ELJ = c1695530u7A.LJ();
            if (c1695570u7ELJ != null && (c2237431CawLIZJ = c1695570u7ELJ.LIZJ()) != null && (c960850b0CLJ = c2237431CawLIZJ.LJ()) != null && c960850b0CLJ.LIZ() != null && c960850b0CLJ.LIZIZ() != null) {
                rewardInfo.LJIILJJIL(CollectionsKt__CollectionsKt.mutableListOf(new C964130b5U(CollectionsKt__CollectionsJVMKt.listOf(c960850b0CLJ.LIZ()), CollectionsKt__CollectionsJVMKt.listOf(c960850b0CLJ.LIZIZ()))));
                return;
            }
            return;
        }
        List<C1695410u6y> listLIZIZ = c1695530u7A.LIZIZ();
        if (listLIZIZ != null && (c1695410u6y = (C1695410u6y) CollectionsKt___CollectionsKt.last((List) listLIZIZ)) != null) {
            Integer numLJFF = c1695410u6y.LJFF();
            if ((numLJFF == null || numLJFF.intValue() != 0) && !Intrinsics.areEqual(c1695410u6y.LJFF(), c1695410u6y.LIZ()) && (numLIZIZ = c1695410u6y.LIZIZ()) != null && numLIZIZ.intValue() > 0) {
                rewardInfo.LJIILJJIL(CollectionsKt__CollectionsKt.mutableListOf(new C964130b5U(CollectionsKt__CollectionsJVMKt.listOf(c1695410u6y.LIZIZ()), CollectionsKt__CollectionsJVMKt.listOf("%"))));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("reward_type", "custom_reward_prefix");
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("value", "已完成");
                    jSONObject.put("custom_reward_prefix_config", jSONObject2);
                    rewardInfo.LJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    rewardInfo.LJIIL(null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.abi.pay23", "conret7hin", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJJJZ(int i, String str, Map logMap, boolean z) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        super.LJJJJZ(i, str, logMap, z);
        C2237391Cas c2237391Cas = this.LJJJJJL;
        if (c2237391Cas != null) {
            c2237391Cas.LJ(i, str, logMap, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJLI(SendAwardResponse response, List<C1695410u6y> rewardConfig, int i, int i2, String str, String params, int i3, Map<String, String> logMap) {
        boolean z;
        Integer numLIZIZ;
        String strLIZ;
        Integer numLIZIZ2;
        int iIntValue;
        String strLIZJ;
        int i4;
        int iIntValue2;
        String strLJ;
        String str2;
        ComponentActivity componentActivity;
        LifecycleCoroutineScope lifecycleScope;
        InterfaceC2236631CZe interfaceC2236631CZe;
        String str3;
        String str4;
        Integer num;
        long jLongValue;
        Long l;
        List<C1695530u7A> list;
        Integer numLIZIZ3;
        String creatorId = str;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(rewardConfig, "rewardConfig");
        Intrinsics.checkNotNullParameter(creatorId, "creatorId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        super.LJJLI(response, rewardConfig, i, i2, creatorId, params, i3, logMap);
        C1023260ccr c1023260ccrLJJLIIIJLJLI = response.LJJLIIIJLJLI();
        if (c1023260ccrLJJLIIIJLJLI != null && (numLIZIZ3 = c1023260ccrLJJLIIIJLJLI.LIZIZ()) != null && numLIZIZ3.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1695530u7A c1695530u7A = this.LJIL.get(i);
            C1695420u6z c1695420u6zLJJIIZ = LJJIIZ();
            if (c1695420u6zLJJIIZ != null) {
                iIntValue = 0;
                strLIZJ = "";
                for (C1695410u6y c1695410u6y : rewardConfig) {
                    if (Intrinsics.areEqual(c1695410u6y.LJFF(), c1695410u6y.LIZ())) {
                        String strLJJIJLIJ = LJJIJLIJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onSendAwardResult: unlock episode, ");
                        sb.append(c1695410u6y.LIZLLL());
                        ALog.i(strLJJIJLIJ, StringBuilderCache.release(sb));
                        Long lLIZLLL = c1695410u6y.LIZLLL();
                        if (lLIZLLL != null) {
                            int iLongValue = (int) lLIZLLL.longValue();
                            Integer num2 = c1695420u6zLJJIIZ.LIZJ;
                            if (num2 != null && iLongValue == num2.intValue()) {
                                c1695420u6zLJJIIZ.LJIILL = 1L;
                            }
                            ((ArrayList) this.LJJJJI).add(Integer.valueOf(iLongValue));
                            List<String> list2 = this.LJJJJIZL;
                            String strLIZJ2 = c1695410u6y.LIZJ();
                            if (strLIZJ2 == null) {
                                strLIZJ2 = "";
                            }
                            ((ArrayList) list2).add(strLIZJ2);
                            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("progress", "100"));
                            Intrinsics.checkNotNullParameter(mapMutableMapOf, "<set-?>");
                            this.LJJIIZI = mapMutableMapOf;
                        }
                        iIntValue = 100;
                    } else {
                        Integer numLIZIZ4 = c1695410u6y.LIZIZ();
                        if (numLIZIZ4 != null) {
                            iIntValue = numLIZIZ4.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        strLIZJ = c1695410u6y.LIZJ();
                        if (strLIZJ == null) {
                            strLIZJ = "";
                        }
                        Map<String, String> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("progress", String.valueOf(iIntValue)));
                        Intrinsics.checkNotNullParameter(mapMutableMapOf2, "<set-?>");
                        this.LJJIIZI = mapMutableMapOf2;
                    }
                }
                C1695530u7A c1695530u7A2 = this.LJIL.get(i);
                if (c1695530u7A2 != null && (list = c1695420u6zLJJIIZ.LIZLLL) != null) {
                    list.remove(c1695530u7A2);
                }
            } else {
                iIntValue = 0;
                strLIZJ = "";
            }
            int i5 = i + 1;
            this.LJJII = i5;
            if (iIntValue > 0) {
                C1695530u7A c1695530u7A3 = this.LJIL.get(i5);
                if (c1695530u7A != null && (l = c1695530u7A.LJFF) != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                C1694230u54 c1694230u54 = new C1694230u54(iIntValue, strLIZJ, c1695530u7A3, jLongValue);
                InterfaceC2236631CZe interfaceC2236631CZe2 = this.LJ;
                if (interfaceC2236631CZe2 != null) {
                    interfaceC2236631CZe2.LJJ(c1694230u54);
                }
            }
            if (((ArrayList) this.LJJJJI).size() > 0 && iIntValue == 100 && (interfaceC2236631CZe = this.LJ) != null) {
                List<Integer> list3 = this.LJJJJI;
                List<String> list4 = this.LJJJJIZL;
                C1695330u6q c1695330u6q = this.LIZ;
                if (c1695330u6q != null) {
                    str3 = c1695330u6q.LIZ;
                    str4 = c1695330u6q.LJ;
                    num = c1695330u6q.LIZLLL;
                } else {
                    str3 = null;
                    str4 = null;
                    num = null;
                }
                i4 = 1;
                interfaceC2236631CZe.LJFF(new C1694220u53(list3, list4, str3, str4, num, logMap, 0, 128));
            } else {
                i4 = 1;
            }
            if (this.LJJJJJ) {
                LJJJZ();
            }
            String strLJJIJLIJ2 = LJJIJLIJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("请求发放奖励成功, currentLoadAdIndex=");
            sb2.append(this.LJJII);
            ALog.i(strLJJIJLIJ2, StringBuilderCache.release(sb2));
            HashMap<String, Integer> map = PaymentAdUnlockAbility.LJJJI;
            Integer num3 = map.get(creatorId);
            if (num3 != null) {
                iIntValue2 = num3.intValue();
            } else {
                iIntValue2 = 0;
            }
            map.put(creatorId, Integer.valueOf(iIntValue2 + 1));
            C1023260ccr c1023260ccrLJJLIIIJLJLI2 = response.LJJLIIIJLJLI();
            if (c1023260ccrLJJLIIIJLJLI2 != null) {
                strLJ = c1023260ccrLJJLIIIJLJLI2.LJ();
            } else {
                strLJ = null;
            }
            this.LJJIIZ = strLJ;
            Context context = this.LIZIZ;
            if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(componentActivity)) != null) {
                lifecycleScope.launchWhenResumed(new PaymentGrowthAdUnlockAbility$onSendAwardResult$2(this, null));
            }
            C1695530u7A c1695530u7A4 = this.LJIL.get(i);
            if (c1695530u7A4 != null) {
                C649602Yp c649602Yp = C649602Yp.LIZIZ;
                C1695330u6q c1695330u6q2 = this.LIZ;
                if (c1695330u6q2 == null || (str2 = c1695330u6q2.LJ) == null) {
                    str2 = "";
                }
                String strLIZLLL = c1695530u7A4.LIZLLL();
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                c649602Yp.LIZ(str2, strLIZLLL, CollectionsKt___CollectionsKt.toSet(this.LJJJJI));
            }
            Pair[] pairArr = new Pair[2];
            if (i2 > i4) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(creatorId);
                sb3.append("000");
                creatorId = StringBuilderCache.release(sb3);
            }
            pairArr[0] = TuplesKt.to("creator_id", creatorId);
            pairArr[i4] = TuplesKt.to("ce_watch_status", this.LJFF);
            Map<String, String> mapMutableMapOf3 = MapsKt__MapsKt.mutableMapOf(pairArr);
            mapMutableMapOf3.putAll(logMap);
            mapMutableMapOf3.put("progress", String.valueOf(iIntValue));
            LJJLIIIJL("ce_iaa_success", mapMutableMapOf3);
            InterfaceC2236631CZe interfaceC2236631CZe3 = this.LJ;
            if (interfaceC2236631CZe3 != null) {
                interfaceC2236631CZe3.LJIIIIZZ("iaa_ad_success", null, mapMutableMapOf3);
            }
            this.LJIL.remove(i);
            return;
        }
        String strLJJIJLIJ3 = LJJIJLIJ();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("onResultBack: 请求发放奖励失败，errorCode=");
        C1023260ccr c1023260ccrLJJLIIIJLJLI3 = response.LJJLIIIJLJLI();
        if (c1023260ccrLJJLIIIJLJLI3 != null) {
            numLIZIZ = c1023260ccrLJJLIIIJLJLI3.LIZIZ();
        } else {
            numLIZIZ = null;
        }
        sb4.append(numLIZIZ);
        sb4.append(", retryTimes=");
        sb4.append(i3);
        ALog.i(strLJJIJLIJ3, StringBuilderCache.release(sb4));
        int iIntValue3 = -1;
        if (i3 == 0) {
            LJJJLZIJ();
            C1023260ccr c1023260ccrLJJLIIIJLJLI4 = response.LJJLIIIJLJLI();
            if (c1023260ccrLJJLIIIJLJLI4 != null && (numLIZIZ2 = c1023260ccrLJJLIIIJLJLI4.LIZIZ()) != null) {
                iIntValue3 = numLIZIZ2.intValue();
            }
            C1023260ccr c1023260ccrLJJLIIIJLJLI5 = response.LJJLIIIJLJLI();
            if (c1023260ccrLJJLIIIJLJLI5 == null || (strLIZ = c1023260ccrLJJLIIIJLJLI5.LIZ()) == null) {
                strLIZ = "";
            }
            LJJJJIZL(iIntValue3, strLIZ, null);
            return;
        }
        LJJLIIIJLLLLLLLZ(params, creatorId, i, i2, i3 - 1, logMap);
    }
}
