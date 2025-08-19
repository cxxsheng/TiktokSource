package com.ss.android.ugc.aweme.payment.ability;

import X.C1023260ccr;
import X.C1695330u6q;
import X.C1695410u6y;
import X.C1695420u6z;
import X.C1695530u7A;
import X.C1CZU;
import X.C1CZW;
import X.C909680Zff;
import X.InterfaceC2236631CZe;
import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.payment.api.SendAwardResponse;
import com.ss.android.ugc.aweme.payment.util.AdChargeMonitor;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class PaymentPartiallyAdUnlockAbility extends PaymentAdUnlockAbility {
    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final String LJJIJLIJ() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaymentPartiallyAdUnlockAbility[");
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
    public final void LJJ(JSONObject category) {
        Intrinsics.checkNotNullParameter(category, "category");
        InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
        if (interfaceC2236631CZe != null) {
            interfaceC2236631CZe.LJIJJLI("lvideo_iaa_send_award", category);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJIFFI(JSONObject category) {
        Intrinsics.checkNotNullParameter(category, "category");
        InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
        if (interfaceC2236631CZe != null) {
            interfaceC2236631CZe.LJIJJLI("lvideo_iaa_status_show", category);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJIIJZLJL(JSONObject category) {
        Intrinsics.checkNotNullParameter(category, "category");
        InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
        if (interfaceC2236631CZe != null) {
            interfaceC2236631CZe.LJIJJLI("lvideo_iaa_report_viewing_fail", category);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final boolean LJJJJ(int i) {
        String strLJJIJLIJ = LJJIJLIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasRemainedUnlockAd: remainedAdCount=");
        sb.append(this.LJJIII);
        sb.append(", currentLoadAdIndex=");
        sb.append(i);
        ALog.i(strLJJIJLIJ, StringBuilderCache.release(sb));
        if (this.LJJIII - i > 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJIII(JSONObject category, AdChargeMonitor.SuccessType successType) {
        Intrinsics.checkNotNullParameter(category, "category");
        InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
        if (interfaceC2236631CZe != null) {
            interfaceC2236631CZe.LJIJJLI("lvideo_iaa_status_show", category);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility
    public final void LJJLI(SendAwardResponse response, List<C1695410u6y> rewardConfig, int i, int i2, String str, String params, int i3, Map<String, String> logMap) {
        Integer numLIZIZ;
        String strLIZ;
        Integer numLIZIZ2;
        Integer numLIZIZ3;
        int iIntValue;
        ComponentActivity componentActivity;
        LifecycleCoroutineScope lifecycleScope;
        InterfaceC2236631CZe interfaceC2236631CZe;
        Integer numValueOf;
        Long l;
        Long l2;
        Long l3;
        Long lValueOf;
        Long l4;
        Long l5;
        long jLongValue;
        String creatorId = str;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(rewardConfig, "rewardConfig");
        Intrinsics.checkNotNullParameter(creatorId, "creatorId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        super.LJJLI(response, rewardConfig, i, i2, creatorId, params, i3, logMap);
        C1023260ccr c1023260ccrLJJLIIIJLJLI = response.LJJLIIIJLJLI();
        if (c1023260ccrLJJLIIIJLJLI != null && (numLIZIZ3 = c1023260ccrLJJLIIIJLJLI.LIZIZ()) != null && numLIZIZ3.intValue() == 0) {
            C1695420u6z c1695420u6zLJJIIZ = LJJIIZ();
            if (c1695420u6zLJJIIZ != null) {
                for (C1695410u6y c1695410u6y : rewardConfig) {
                    Integer numLJIIIIZZ = c1695410u6y.LJIIIIZZ();
                    if (numLJIIIIZZ != null && numLJIIIIZZ.intValue() == 0) {
                        String strLJJIJLIJ = LJJIJLIJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("gainAward: unlock time start, remainWatchDuration=");
                        C1695420u6z c1695420u6zLJJIIZ2 = LJJIIZ();
                        if (c1695420u6zLJJIIZ2 != null) {
                            l3 = c1695420u6zLJJIIZ2.LJIIJ;
                        } else {
                            l3 = null;
                        }
                        sb.append(l3);
                        ALog.i(strLJJIJLIJ, StringBuilderCache.release(sb));
                        Long l6 = c1695420u6zLJJIIZ.LJIIJ;
                        long jLongValue2 = 0;
                        if (l6 != null) {
                            long jLongValue3 = l6.longValue();
                            Long lLJIIIZ = c1695410u6y.LJIIIZ();
                            if (lLJIIIZ != null) {
                                jLongValue = lLJIIIZ.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            lValueOf = Long.valueOf(jLongValue3 + jLongValue);
                        } else {
                            lValueOf = null;
                        }
                        c1695420u6zLJJIIZ.LJIIJ = lValueOf;
                        String strLJJIJLIJ2 = LJJIJLIJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("gainAward: unlock time finish, remainWatchDuration=");
                        C1695420u6z c1695420u6zLJJIIZ3 = LJJIIZ();
                        if (c1695420u6zLJJIIZ3 != null) {
                            l4 = c1695420u6zLJJIIZ3.LJIIJ;
                        } else {
                            l4 = null;
                        }
                        sb2.append(l4);
                        ALog.i(strLJJIJLIJ2, StringBuilderCache.release(sb2));
                        c1695420u6zLJJIIZ.LJIILL = 2L;
                        long j = this.LJJIJLIJ;
                        TimeUnit timeUnit = TimeUnit.MINUTES;
                        Long lLJIIIZ2 = c1695410u6y.LJIIIZ();
                        if (lLJIIIZ2 != null) {
                            jLongValue2 = lLJIIIZ2.longValue();
                        }
                        this.LJJIJLIJ = j + timeUnit.convert(jLongValue2, TimeUnit.SECONDS);
                        C909680Zff c909680Zff = this.LIZJ;
                        if (c909680Zff != null) {
                            C909680Zff.LIZIZ(c909680Zff, new C1CZU());
                        }
                        InterfaceC2236631CZe interfaceC2236631CZe2 = this.LJ;
                        if (interfaceC2236631CZe2 != null) {
                            interfaceC2236631CZe2.LJI(Long.valueOf(this.LJJIJLIJ));
                        }
                        InterfaceC2236631CZe interfaceC2236631CZe3 = this.LJ;
                        if (interfaceC2236631CZe3 != null) {
                            Pair[] pairArr = new Pair[4];
                            pairArr[0] = TuplesKt.to("current_load_ad_index", String.valueOf(i));
                            C1695420u6z c1695420u6zLJJIIZ4 = LJJIIZ();
                            if (c1695420u6zLJJIIZ4 != null) {
                                l5 = c1695420u6zLJJIIZ4.LJIIJ;
                            } else {
                                l5 = null;
                            }
                            pairArr[1] = TuplesKt.to("remain_watch_duration", String.valueOf(l5));
                            pairArr[2] = TuplesKt.to("gain_duration", String.valueOf(c1695410u6y.LJIIIZ()));
                            pairArr[3] = TuplesKt.to("retry_times", String.valueOf(i3));
                            interfaceC2236631CZe3.LJIIIIZZ("gain_award_time", null, MapsKt__MapsKt.mutableMapOf(pairArr));
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("解锁获得");
                        sb3.append(this.LJJIJLIJ);
                        sb3.append("分钟观看时长");
                        this.LJJIIZ = StringBuilderCache.release(sb3);
                    } else {
                        C1695420u6z c1695420u6zLJJIIZ5 = LJJIIZ();
                        if (c1695420u6zLJJIIZ5 != null) {
                            c1695420u6zLJJIIZ5.LJIILL = 1L;
                        }
                        ALog.i(LJJIJLIJ(), "gainAward: total unlock");
                        C909680Zff c909680Zff2 = this.LIZJ;
                        if (c909680Zff2 != null) {
                            C909680Zff.LIZIZ(c909680Zff2, new C1CZW());
                        }
                        InterfaceC2236631CZe interfaceC2236631CZe4 = this.LJ;
                        if (interfaceC2236631CZe4 != null) {
                            Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(logMap);
                            mutableMap.put("current_load_ad_index", String.valueOf(i));
                            mutableMap.put("retry_times", String.valueOf(i3));
                            interfaceC2236631CZe4.LJIIIIZZ("has_full_right", null, mutableMap);
                        }
                        this.LJJIIZ = "恭喜你已全部解锁";
                    }
                }
                InterfaceC2236631CZe interfaceC2236631CZe5 = this.LJ;
                if (interfaceC2236631CZe5 != null) {
                    Map<String, String> mutableMap2 = MapsKt__MapsKt.toMutableMap(logMap);
                    mutableMap2.put("current_load_ad_index", String.valueOf(i));
                    C1695420u6z c1695420u6zLJJIIZ6 = LJJIIZ();
                    if (c1695420u6zLJJIIZ6 != null) {
                        l = c1695420u6zLJJIIZ6.LJIILL;
                    } else {
                        l = null;
                    }
                    mutableMap2.put("unlock_type", String.valueOf(l));
                    C1695420u6z c1695420u6zLJJIIZ7 = LJJIIZ();
                    if (c1695420u6zLJJIIZ7 != null) {
                        l2 = c1695420u6zLJJIIZ7.LJIIJ;
                    } else {
                        l2 = null;
                    }
                    mutableMap2.put("remain_watch_duration", String.valueOf(l2));
                    mutableMap2.put("retry_times", String.valueOf(i3));
                    interfaceC2236631CZe5.LJIIIIZZ("iaa_send_award_success", null, mutableMap2);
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
            String strLJJIJLIJ3 = LJJIJLIJ();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("请求发放奖励成功, currentLoadAdIndex=");
            sb4.append(this.LJJII);
            ALog.i(strLJJIJLIJ3, StringBuilderCache.release(sb4));
            HashMap<String, Integer> map = PaymentAdUnlockAbility.LJJJI;
            Integer num = map.get(creatorId);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            map.put(creatorId, Integer.valueOf(iIntValue + 1));
            Context context = this.LIZIZ;
            if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(componentActivity)) != null) {
                lifecycleScope.launchWhenResumed(new PaymentPartiallyAdUnlockAbility$onSendAwardResult$2(this, null));
            }
            Pair[] pairArr2 = new Pair[2];
            if (i2 > 1) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(creatorId);
                sb5.append("000");
                creatorId = StringBuilderCache.release(sb5);
            }
            pairArr2[0] = TuplesKt.to("creator_id", creatorId);
            pairArr2[1] = TuplesKt.to("ce_watch_status", this.LJFF);
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr2);
            mapMutableMapOf.putAll(logMap);
            LJJLIIIJL("ce_iaa_success", mapMutableMapOf);
            InterfaceC2236631CZe interfaceC2236631CZe6 = this.LJ;
            if (interfaceC2236631CZe6 != null) {
                interfaceC2236631CZe6.LJIIIIZZ("iaa_ad_success", null, mapMutableMapOf);
            }
            this.LJIL.remove(i);
            return;
        }
        String strLJJIJLIJ4 = LJJIJLIJ();
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("onResultBack: 请求发放奖励失败，errorCode=");
        C1023260ccr c1023260ccrLJJLIIIJLJLI2 = response.LJJLIIIJLJLI();
        if (c1023260ccrLJJLIIIJLJLI2 != null) {
            numLIZIZ = c1023260ccrLJJLIIIJLJLI2.LIZIZ();
        } else {
            numLIZIZ = null;
        }
        sb6.append(numLIZIZ);
        sb6.append(", retryTimes=");
        sb6.append(i3);
        ALog.i(strLJJIJLIJ4, StringBuilderCache.release(sb6));
        int iIntValue2 = -1;
        if (i3 == 0) {
            LJJJLZIJ();
            C1023260ccr c1023260ccrLJJLIIIJLJLI3 = response.LJJLIIIJLJLI();
            if (c1023260ccrLJJLIIIJLJLI3 != null && (numLIZIZ2 = c1023260ccrLJJLIIIJLJLI3.LIZIZ()) != null) {
                iIntValue2 = numLIZIZ2.intValue();
            }
            C1023260ccr c1023260ccrLJJLIIIJLJLI4 = response.LJJLIIIJLJLI();
            if (c1023260ccrLJJLIIIJLJLI4 == null || (strLIZ = c1023260ccrLJJLIIIJLJLI4.LIZ()) == null) {
                strLIZ = "";
            }
            LJJJJIZL(iIntValue2, strLIZ, null);
            return;
        }
        LJJLIIIJLLLLLLLZ(params, creatorId, i, i2, i3 - 1, logMap);
    }
}
