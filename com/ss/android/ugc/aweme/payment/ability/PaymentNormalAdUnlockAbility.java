package com.ss.android.ugc.aweme.payment.ability;

import X.C1023260ccr;
import X.C1694220u53;
import X.C1695330u6q;
import X.C1695410u6y;
import X.C1695420u6z;
import X.C1695480u75;
import X.C1695530u7A;
import X.C1695570u7E;
import X.C1697090u9g;
import X.C19761912Dm;
import X.C1CZZ;
import X.C2237391Cas;
import X.C2237401Cat;
import X.C2237421Cav;
import X.C2237431Caw;
import X.C2237461Caz;
import X.C649602Yp;
import X.C960850b0C;
import X.C964130b5U;
import X.InterfaceC2236631CZe;
import Y.AConsumerS135S0100000_48;
import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.payment.adcharge.AdChargeLogIdInterceptor;
import com.ss.android.ugc.aweme.payment.api.GetSendAwardConfigResponse;
import com.ss.android.ugc.aweme.payment.api.PaymentADChargeAPI;
import com.ss.android.ugc.aweme.payment.api.SendAwardResponse;
import com.ss.android.ugc.aweme.payment.experiment.AdChargeShowOptExperiment;
import com.ss.android.ugc.aweme.payment.experiment.PlayletGrowthIAAPreloadExp;
import com.ss.android.ugc.aweme.payment.util.AdChargeMonitor;
import com.ss.android.ugc.aweme.playlet.api.CampaignAdExtra;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS2S0402000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class PaymentNormalAdUnlockAbility extends PaymentAdUnlockAbility {
    public List<Integer> LJJJJ = new ArrayList();
    public List<String> LJJJJI = new ArrayList();
    public C2237391Cas LJJJJIZL;

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final String LJJIJIIJIL(C1695530u7A awardConfig) {
        Intrinsics.checkNotNullParameter(awardConfig, "awardConfig");
        return "解锁成功";
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final String LJJJ() {
        return "倒计时 {{countdown}}s领奖励";
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJLIIIJJIZ() {
        C2237391Cas c2237391Cas = this.LJJJJIZL;
        if (c2237391Cas != null) {
            c2237391Cas.LJIIJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJL() {
        this.LJJJJ = new ArrayList();
        this.LJJJJI = new ArrayList();
        C2237391Cas c2237391Cas = this.LJJJJIZL;
        if (c2237391Cas != null) {
            c2237391Cas.LJII();
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final String LJJIJLIJ() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaymentNormalAdUnlockAbility[");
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
        String str2;
        Integer num;
        String str3;
        String str4;
        ALog.i(LJJIJLIJ(), "onCloseAd");
        String strLJJIJLIJ = LJJIJLIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCloseAd onHasFullRight unlockEpisodes: ");
        sb.append(this.LJJJJ);
        sb.append(" unlockAids:");
        sb.append(this.LJJJJI);
        sb.append("contentid: ");
        C1695330u6q c1695330u6q = this.LIZ;
        Integer num2 = null;
        if (c1695330u6q != null) {
            str = c1695330u6q.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(",parentid:");
        C1695330u6q c1695330u6q2 = this.LIZ;
        if (c1695330u6q2 != null) {
            str2 = c1695330u6q2.LJ;
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append(" contenttype:");
        C1695330u6q c1695330u6q3 = this.LIZ;
        if (c1695330u6q3 != null) {
            num = c1695330u6q3.LIZLLL;
        } else {
            num = null;
        }
        sb.append(num);
        ALog.i(strLJJIJLIJ, StringBuilderCache.release(sb));
        InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
        if (interfaceC2236631CZe != null) {
            List<Integer> list = this.LJJJJ;
            List<String> list2 = this.LJJJJI;
            C1695330u6q c1695330u6q4 = this.LIZ;
            if (c1695330u6q4 != null) {
                str3 = c1695330u6q4.LIZ;
                str4 = c1695330u6q4.LJ;
                num2 = c1695330u6q4.LIZLLL;
            } else {
                str3 = null;
                str4 = null;
            }
            interfaceC2236631CZe.LJJI(new C1694220u53(list, list2, str3, str4, num2, null, this.LJJII - 1, 64));
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJJLL(int i) {
        C2237391Cas c2237391Cas = this.LJJJJIZL;
        if (c2237391Cas != null) {
            c2237391Cas.LJI(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJ(JSONObject category) {
        Intrinsics.checkNotNullParameter(category, "category");
        InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
        if (interfaceC2236631CZe != null) {
            interfaceC2236631CZe.LJIJJLI("iaa_video_play", category);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJIIJZLJL(JSONObject category) {
        Intrinsics.checkNotNullParameter(category, "category");
        InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
        if (interfaceC2236631CZe != null) {
            interfaceC2236631CZe.LJIJJLI("iaa_report_viewing_fail", category);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility, X.C1CZL
    public final void LJIIJ(C1CZZ paymentDataProvider) {
        Intrinsics.checkNotNullParameter(paymentDataProvider, "paymentDataProvider");
        super.LJIIJ(paymentDataProvider);
        C2237391Cas c2237391Cas = new C2237391Cas();
        c2237391Cas.LIZLLL(this.LJII, this.LJIIIIZZ, this.LIZ, this.LJJIJ);
        this.LJJJJIZL = c2237391Cas;
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJIFFI(JSONObject category) {
        Intrinsics.checkNotNullParameter(category, "category");
        InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
        if (interfaceC2236631CZe != null) {
            interfaceC2236631CZe.LJIJJLI("iaa_status_show", category);
        }
        C2237391Cas c2237391Cas = this.LJJJJIZL;
        if (c2237391Cas != null) {
            C1697090u9g.LJIILLIIL(c2237391Cas.LIZ, "iaa_ad_load", category, false, c2237391Cas.LIZLLL);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJIIJ(JSONObject category) {
        Intrinsics.checkNotNullParameter(category, "category");
        InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
        if (interfaceC2236631CZe != null) {
            interfaceC2236631CZe.LJIJJLI("iaa_get_award_config", category);
        }
        C2237391Cas c2237391Cas = this.LJJJJIZL;
        if (c2237391Cas != null) {
            C1697090u9g.LJIILLIIL(c2237391Cas.LIZ, "iaa_get_award_config", category, false, c2237391Cas.LIZLLL);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final boolean LJJJJ(int i) {
        String strLJJIJLIJ = LJJIJLIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasRemainedUnlockAd: currentAwardConfigs=");
        sb.append(this.LJIL);
        sb.append(", ");
        sb.append(this.LJIL.size());
        ALog.i(strLJJIJLIJ, StringBuilderCache.release(sb));
        if (this.LJIL.get(i + 1, null) != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJLIIIIJ(int i, String str) {
        C2237391Cas c2237391Cas = this.LJJJJIZL;
        if (c2237391Cas != null) {
            c2237391Cas.LJIIIIZZ(i, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJI(Map logMap, boolean z) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C2237391Cas c2237391Cas = this.LJJJJIZL;
        if (c2237391Cas != null) {
            c2237391Cas.LIZ(logMap, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJLIIIJILLIZJL(Map logMap, boolean z) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        super.LJJLIIIJILLIZJL(logMap, z);
        C2237391Cas c2237391Cas = this.LJJJJIZL;
        if (c2237391Cas != null) {
            c2237391Cas.LJIIIZ(logMap, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJIII(JSONObject category, AdChargeMonitor.SuccessType successType) {
        Intrinsics.checkNotNullParameter(category, "category");
        InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
        if (interfaceC2236631CZe != null) {
            interfaceC2236631CZe.LJIJJLI("iaa_status_show", category);
        }
        C2237391Cas c2237391Cas = this.LJJJJIZL;
        if (c2237391Cas != null) {
            c2237391Cas.LIZJ(category, successType);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJJJZI(Map logMap, boolean z) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        super.LJJJJZI(logMap, z);
        C2237391Cas c2237391Cas = this.LJJJJIZL;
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
        int iLIZ;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        int i2 = this.LJJIFFI;
        if (i == i2 - 1 && i2 > 0) {
            LJJIJLIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getAdChargeConfig[getMoreAdConfig]: adIndex: ");
            sb.append(this.LJJIFFI);
            sb.append(", can retry times=");
            C2237461Caz c2237461CazLIZ = AdChargeShowOptExperiment.LIZ();
            int iLIZ2 = 0;
            if (c2237461CazLIZ != null) {
                iLIZ = c2237461CazLIZ.LIZ();
            } else {
                iLIZ = 0;
            }
            sb.append(iLIZ);
            StringBuilderCache.release(sb);
            int i3 = this.LJJIFFI;
            C2237461Caz c2237461CazLIZ2 = AdChargeShowOptExperiment.LIZ();
            if (c2237461CazLIZ2 != null) {
                iLIZ2 = c2237461CazLIZ2.LIZ();
            }
            LJJIIZI(i3, null, iLIZ2, logMap, null);
            this.LJJIFFI = -1;
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJII(int i, Boolean bool, Map<String, String> logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C2237391Cas c2237391Cas = this.LJJJJIZL;
        if (c2237391Cas != null) {
            c2237391Cas.LIZIZ(i, bool, logMap);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJJLIIL(String errorDesc, Map logMap, boolean z) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
        super.LJJJLIIL(errorDesc, logMap, z);
        C2237391Cas c2237391Cas = this.LJJJJIZL;
        if (c2237391Cas != null) {
            c2237391Cas.LJFF(logMap, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJIL(C1695530u7A c1695530u7A, C19761912Dm rewardInfo, Map<String, String> logMap) {
        C1695570u7E c1695570u7ELJ;
        C2237431Caw c2237431CawLIZJ;
        C960850b0C c960850b0CLJ;
        Intrinsics.checkNotNullParameter(rewardInfo, "rewardInfo");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (LJJJJI(logMap) && c1695530u7A != null && (c1695570u7ELJ = c1695530u7A.LJ()) != null && (c2237431CawLIZJ = c1695570u7ELJ.LIZJ()) != null && (c960850b0CLJ = c2237431CawLIZJ.LJ()) != null && c960850b0CLJ.LIZ() != null && c960850b0CLJ.LIZIZ() != null) {
            rewardInfo.LJIILJJIL(CollectionsKt__CollectionsKt.mutableListOf(new C964130b5U(CollectionsKt__CollectionsJVMKt.listOf(c960850b0CLJ.LIZ()), CollectionsKt__CollectionsJVMKt.listOf(c960850b0CLJ.LIZIZ()))));
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJJJZ(int i, String str, Map logMap, boolean z) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        super.LJJJJZ(i, str, logMap, z);
        C2237391Cas c2237391Cas = this.LJJJJIZL;
        if (c2237391Cas != null) {
            c2237391Cas.LJ(i, str, logMap, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJIIZI(int i, C1695410u6y c1695410u6y, int i2, Map<String, String> logMap, Function1<? super Boolean, Unit> function1) {
        C1695420u6z c1695420u6z;
        C1695480u75 c1695480u75;
        String str;
        int iIntValue;
        Observable<GetSendAwardConfigResponse> observableSubscribeOn;
        C1695480u75 c1695480u752;
        Integer num;
        C1695330u6q c1695330u6q;
        C1695420u6z c1695420u6z2;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Long lValueOf = null;
        if (PlayletGrowthIAAPreloadExp.LIZ().LIZ() && (c1695330u6q = this.LIZ) != null && (c1695420u6z2 = c1695330u6q.LJI) != null && Intrinsics.areEqual(c1695420u6z2.LIZIZ, Boolean.TRUE)) {
            LJJIJLIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 12304);
            C1695330u6q c1695330u6q2 = this.LIZ;
            if (c1695330u6q2 != null) {
                lValueOf = Long.valueOf(c1695330u6q2.LJIIL);
            }
            sb.append(lValueOf);
            sb.append("】getAdChargeConfig, has paid, return");
            StringBuilderCache.release(sb);
            return;
        }
        if (i == 1 && this.LJJ && this.LJIL.get(i) != null) {
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
            LJJIJLIJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((char) 12304);
            C1695330u6q c1695330u6q3 = this.LIZ;
            if (c1695330u6q3 != null) {
                lValueOf = Long.valueOf(c1695330u6q3.LJIIL);
            }
            sb2.append(lValueOf);
            sb2.append("】getAdChargeConfig, already preload, return");
            StringBuilderCache.release(sb2);
            return;
        }
        LJJIJLIJ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append((char) 12304);
        C1695330u6q c1695330u6q4 = this.LIZ;
        if (c1695330u6q4 != null) {
            lValueOf = Long.valueOf(c1695330u6q4.LJIIL);
        }
        sb3.append(lValueOf);
        sb3.append("】getAdChargeConfig: adIndex: ");
        sb3.append(i);
        sb3.append(", currentAwardConfigs: ");
        sb3.append(LJJIJIIJI());
        StringBuilderCache.release(sb3);
        C1695330u6q c1695330u6q5 = this.LIZ;
        if (c1695330u6q5 != null && (c1695420u6z = c1695330u6q5.LJI) != null && (c1695480u75 = c1695330u6q5.LJIIIZ) != null) {
            LJJJJLI(-1, this.LJJIJ, i, logMap, -1, 0, "", null);
            Lazy lazy = PaymentADChargeAPI.LIZ;
            C1695330u6q c1695330u6q6 = this.LIZ;
            String str2 = "";
            if (c1695330u6q6 == null || (str = c1695330u6q6.LIZ) == null) {
                str = "";
            }
            String strLJJIZ = LJJIZ();
            String str3 = this.LJII;
            String str4 = this.LJIIIIZZ;
            if (str4 == null) {
                str4 = "";
            }
            long j = this.LJIIIZ;
            int i3 = this.LJIIJJI;
            CampaignAdExtra campaignAdExtra = this.LJIJ;
            long j2 = this.LJIIJ;
            int i4 = this.LJIIL;
            int i5 = c1695420u6z.LJIJ;
            String parentContentId = this.LJJIJ;
            String entPaidUgParam = this.LJIJJLI;
            C1695330u6q c1695330u6q7 = this.LIZ;
            if (c1695330u6q7 != null && (c1695480u752 = c1695330u6q7.LJIIIZ) != null && (num = c1695480u752.LIZ) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            String str5 = this.LJIJI;
            Intrinsics.checkNotNullParameter(parentContentId, "parentContentId");
            Intrinsics.checkNotNullParameter(entPaidUgParam, "entPaidUgParam");
            PaymentADChargeAPI.API apiLIZ = PaymentADChargeAPI.LIZ();
            String str6 = c1695480u75.LIZJ;
            if (str6 == null) {
                str6 = "";
            }
            String str7 = c1695480u75.LJ;
            if (str7 == null) {
                str7 = "";
            }
            long j3 = c1695420u6z.LJIILIIL;
            String str8 = c1695420u6z.LJIILJJIL;
            if (str8 == null) {
                str8 = "";
            }
            String str9 = c1695420u6z.LJ;
            if (str9 != null) {
                str2 = str9;
            }
            Observable<GetSendAwardConfigResponse> observableObserveOn = apiLIZ.getAdChargeConfig(str6, str7, i, str, j3, str8, str2, strLJJIZ, str3, str4, j, i3, campaignAdExtra, j2, i4, i5, parentContentId, entPaidUgParam, iIntValue, str5).observeOn(AndroidSchedulers.mainThread());
            if (observableObserveOn != null && (observableSubscribeOn = observableObserveOn.subscribeOn(Schedulers.io())) != null) {
                observableSubscribeOn.subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS2S0402000_48(this, (PaymentNormalAdUnlockAbility) i, (int) logMap, (Map<String, String>) i2, (int) function1, (Function1<? super Boolean, Unit>) c1695410u6y, (C1695410u6y) 0), 68), new AConsumerS135S0100000_48((Function1) new ALambdaS2S0402000_48(i2, (int) this, (PaymentNormalAdUnlockAbility) i, (int) logMap, (Map<String, String>) function1, (Function1<? super Boolean, Unit>) c1695410u6y, (C1695410u6y) 1), 68));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJLI(SendAwardResponse response, List<C1695410u6y> rewardConfig, int i, int i2, String creatorId, String params, int i3, Map<String, String> logMap) {
        boolean z;
        int iIntValue;
        String strRelease;
        String strLIZLLL;
        Integer numLIZIZ;
        int iIntValue2;
        String strRelease2;
        int iIntValue3;
        String str;
        Integer num;
        String str2;
        ComponentActivity componentActivity;
        LifecycleCoroutineScope lifecycleScope;
        int iIntValue4;
        String strLJ;
        InterfaceC2236631CZe interfaceC2236631CZe;
        Integer numValueOf;
        Long l;
        Long l2;
        int iLongValue;
        Integer numLIZIZ2;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(rewardConfig, "rewardConfig");
        Intrinsics.checkNotNullParameter(creatorId, "creatorId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        super.LJJLI(response, rewardConfig, i, i2, creatorId, params, i3, logMap);
        String strLJJIJLIJ = LJJIJLIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSendAwardResult ");
        sb.append(response);
        ALog.i(strLJJIJLIJ, StringBuilderCache.release(sb));
        C1023260ccr c1023260ccrLJJLIIIJLJLI = response.LJJLIIIJLJLI();
        if (c1023260ccrLJJLIIIJLJLI != null && (numLIZIZ2 = c1023260ccrLJJLIIIJLJLI.LIZIZ()) != null && numLIZIZ2.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        Object objLIZIZ = null;
        if (z) {
            C1695420u6z c1695420u6zLJJIIZ = LJJIIZ();
            String str3 = "";
            if (c1695420u6zLJJIIZ != null) {
                C1695420u6z c1695420u6zLJJIIZ2 = LJJIIZ();
                if (c1695420u6zLJJIIZ2 != null) {
                    c1695420u6zLJJIIZ2.LJIILL = 1L;
                }
                ALog.i(LJJIJLIJ(), "gainAward: total unlock");
                String strLJJIJLIJ2 = LJJIJLIJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("gainAward: ");
                sb2.append(c1695420u6zLJJIIZ.LIZLLL);
                ALog.i(strLJJIJLIJ2, StringBuilderCache.release(sb2));
                String strLJJIJLIJ3 = LJJIJLIJ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("rewards: ");
                sb3.append(rewardConfig);
                ALog.i(strLJJIJLIJ3, StringBuilderCache.release(sb3));
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(rewardConfig, 10));
                Iterator<T> it = rewardConfig.iterator();
                while (it.hasNext()) {
                    Long lLIZLLL = ((C1695410u6y) it.next()).LIZLLL();
                    if (lLIZLLL != null) {
                        iLongValue = (int) lLIZLLL.longValue();
                    } else {
                        iLongValue = -1;
                    }
                    arrayList.add(Integer.valueOf(iLongValue));
                }
                String strLJJIJLIJ4 = LJJIJLIJ();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("episodes: ");
                sb4.append(arrayList);
                ALog.i(strLJJIJLIJ4, StringBuilderCache.release(sb4));
                HashMap<String, Integer> map = PaymentAdUnlockAbility.LJJJIL;
                Integer num2 = map.get(creatorId);
                if (num2 != null) {
                    iIntValue4 = num2.intValue();
                } else {
                    iIntValue4 = 0;
                }
                map.put(creatorId, Integer.valueOf(iIntValue4 + arrayList.size()));
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(rewardConfig, 10));
                Iterator<T> it2 = rewardConfig.iterator();
                while (it2.hasNext()) {
                    String strLIZJ = ((C1695410u6y) it2.next()).LIZJ();
                    if (strLIZJ == null) {
                        strLIZJ = "";
                    }
                    arrayList2.add(strLIZJ);
                }
                ((ArrayList) this.LJJJJI).addAll(arrayList2);
                ((ArrayList) this.LJJJJ).addAll(arrayList);
                InterfaceC2236631CZe interfaceC2236631CZe2 = this.LJ;
                if (interfaceC2236631CZe2 != null) {
                    Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(logMap);
                    mutableMap.put("current_load_ad_index", String.valueOf(i));
                    mutableMap.put("retry_times", String.valueOf(i3));
                    interfaceC2236631CZe2.LJIIIIZZ("has_full_right", null, mutableMap);
                }
                C1023260ccr c1023260ccrLJJLIIIJLJLI2 = response.LJJLIIIJLJLI();
                if (c1023260ccrLJJLIIIJLJLI2 != null) {
                    strLJ = c1023260ccrLJJLIIIJLJLI2.LJ();
                } else {
                    strLJ = null;
                }
                this.LJJIIZ = strLJ;
                InterfaceC2236631CZe interfaceC2236631CZe3 = this.LJ;
                if (interfaceC2236631CZe3 != null) {
                    Map<String, String> mutableMap2 = MapsKt__MapsKt.toMutableMap(logMap);
                    mutableMap2.put("current_load_ad_index", String.valueOf(i));
                    C1695420u6z c1695420u6zLJJIIZ3 = LJJIIZ();
                    if (c1695420u6zLJJIIZ3 != null) {
                        l = c1695420u6zLJJIIZ3.LJIILL;
                    } else {
                        l = null;
                    }
                    mutableMap2.put("unlock_type", String.valueOf(l));
                    C1695420u6z c1695420u6zLJJIIZ4 = LJJIIZ();
                    if (c1695420u6zLJJIIZ4 != null) {
                        l2 = c1695420u6zLJJIIZ4.LJIIJ;
                    } else {
                        l2 = null;
                    }
                    mutableMap2.put("remain_watch_duration", String.valueOf(l2));
                    mutableMap2.put("retry_times", String.valueOf(i3));
                    interfaceC2236631CZe3.LJIIIIZZ("iaa_send_award_success", null, mutableMap2);
                }
                C1695530u7A c1695530u7A = this.LJIL.get(i);
                if (c1695530u7A != null) {
                    List<C1695530u7A> list = c1695420u6zLJJIIZ.LIZLLL;
                    if (list != null) {
                        list.remove(c1695530u7A);
                    }
                    List<C1695530u7A> list2 = c1695420u6zLJJIIZ.LIZLLL;
                    if (list2 != null) {
                        numValueOf = Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(list2.size(), 0));
                    } else {
                        numValueOf = null;
                    }
                    c1695420u6zLJJIIZ.LJIIIZ = numValueOf;
                }
                C1695330u6q c1695330u6q = this.LIZ;
                if (c1695330u6q != null && (interfaceC2236631CZe = this.LJ) != null) {
                    interfaceC2236631CZe.LJIILJJIL(c1695330u6q);
                }
            }
            this.LJJII = i + 1;
            String strLJJIJLIJ5 = LJJIJLIJ();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("请求发放奖励成功, currentLoadAdIndex=");
            sb5.append(this.LJJII);
            ALog.i(strLJJIJLIJ5, StringBuilderCache.release(sb5));
            HashMap<String, Integer> map2 = PaymentAdUnlockAbility.LJJJI;
            Integer num3 = map2.get(creatorId);
            if (num3 != null) {
                iIntValue2 = num3.intValue();
            } else {
                iIntValue2 = 0;
            }
            map2.put(creatorId, Integer.valueOf(iIntValue2 + 1));
            Context context = this.LIZIZ;
            if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(componentActivity)) != null) {
                lifecycleScope.launchWhenResumed(new PaymentNormalAdUnlockAbility$onSendAwardResult$2(this, null));
            }
            C1695530u7A c1695530u7A2 = this.LJIL.get(i);
            if (c1695530u7A2 != null) {
                C649602Yp c649602Yp = C649602Yp.LIZIZ;
                C1695330u6q c1695330u6q2 = this.LIZ;
                if (c1695330u6q2 == null || (str2 = c1695330u6q2.LJ) == null) {
                    str2 = "";
                }
                String strLIZLLL2 = c1695530u7A2.LIZLLL();
                if (strLIZLLL2 != null) {
                    str3 = strLIZLLL2;
                }
                c649602Yp.LIZ(str2, str3, CollectionsKt___CollectionsKt.toSet(this.LJJJJ));
            }
            Pair[] pairArr = new Pair[3];
            if (i2 > 1) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(creatorId);
                sb6.append("000");
                strRelease2 = StringBuilderCache.release(sb6);
            } else {
                strRelease2 = creatorId;
            }
            pairArr[0] = TuplesKt.to("creator_id", strRelease2);
            pairArr[1] = TuplesKt.to("ce_watch_status", this.LJFF);
            Integer num4 = PaymentAdUnlockAbility.LJJJIL.get(creatorId);
            if (num4 != null) {
                iIntValue3 = num4.intValue();
            } else {
                iIntValue3 = 0;
            }
            pairArr[2] = TuplesKt.to("ce_episode_ranks", String.valueOf(iIntValue3));
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            mapMutableMapOf.putAll(logMap);
            LJJLIIIJL("ce_iaa_success", mapMutableMapOf);
            InterfaceC2236631CZe interfaceC2236631CZe4 = this.LJ;
            if (interfaceC2236631CZe4 != null) {
                interfaceC2236631CZe4.LJIIIIZZ("iaa_ad_success", null, mapMutableMapOf);
            }
            this.LJIL.remove(i);
            InterfaceC2236631CZe interfaceC2236631CZe5 = this.LJ;
            if (interfaceC2236631CZe5 != null) {
                List<Integer> list3 = this.LJJJJ;
                List<String> list4 = this.LJJJJI;
                C1695330u6q c1695330u6q3 = this.LIZ;
                if (c1695330u6q3 != null) {
                    objLIZIZ = c1695330u6q3.LIZ;
                    str = c1695330u6q3.LJ;
                    num = c1695330u6q3.LIZLLL;
                } else {
                    str = null;
                    num = null;
                }
                interfaceC2236631CZe5.LJFF(new C1694220u53(list3, list4, objLIZIZ, str, num, logMap, this.LJJII - 1));
                return;
            }
            return;
        }
        String strLJJIJLIJ6 = LJJIJLIJ();
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("onResultBack: 请求发放奖励失败，errorCode=");
        C1023260ccr c1023260ccrLJJLIIIJLJLI3 = response.LJJLIIIJLJLI();
        if (c1023260ccrLJJLIIIJLJLI3 != null) {
            objLIZIZ = c1023260ccrLJJLIIIJLJLI3.LIZIZ();
        }
        sb7.append(objLIZIZ);
        sb7.append(", retryTimes=");
        sb7.append(i3);
        ALog.i(strLJJIJLIJ6, StringBuilderCache.release(sb7));
        if (i3 == 0) {
            LJJJLZIJ();
            C1023260ccr c1023260ccrLJJLIIIJLJLI4 = response.LJJLIIIJLJLI();
            if (c1023260ccrLJJLIIIJLJLI4 != null && (numLIZIZ = c1023260ccrLJJLIIIJLJLI4.LIZIZ()) != null) {
                iIntValue = numLIZIZ.intValue();
            } else {
                iIntValue = -99;
            }
            C1023260ccr c1023260ccrLJJLIIIJLJLI5 = response.LJJLIIIJLJLI();
            if (c1023260ccrLJJLIIIJLJLI5 == null || (strRelease = c1023260ccrLJJLIIIJLJLI5.LIZ()) == null) {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("请求发放奖励失败3次; ");
                sb8.append(response);
                strRelease = StringBuilderCache.release(sb8);
            }
            C1023260ccr c1023260ccrLJJLIIIJLJLI6 = response.LJJLIIIJLJLI();
            if (c1023260ccrLJJLIIIJLJLI6 == null || (strLIZLLL = c1023260ccrLJJLIIIJLJLI6.LIZLLL()) == null || strLIZLLL.length() <= 0) {
                strLIZLLL = AdChargeLogIdInterceptor.b;
            }
            LJJJJIZL(iIntValue, strRelease, strLIZLLL);
            return;
        }
        LJJLIIIJLLLLLLLZ(params, creatorId, i, i2, i3 - 1, logMap);
    }
}
