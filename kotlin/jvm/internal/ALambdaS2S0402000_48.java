package kotlin.jvm.internal;

import X.C029B;
import X.C1695410u6y;
import X.C2237461Caz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.payment.ability.PaymentNormalAdUnlockAbility;
import com.ss.android.ugc.aweme.payment.adcharge.AdChargeLogIdInterceptor;
import com.ss.android.ugc.aweme.payment.api.GetSendAwardConfigResponse;
import com.ss.android.ugc.aweme.payment.experiment.AdChargeShowOptExperiment;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class ALambdaS2S0402000_48 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0402000_48 aLambdaS2S0402000_48, Object obj) {
        String string;
        int iLIZ;
        int iIntValue;
        ApiServerException apiServerException;
        Throwable th = (Throwable) obj;
        int i = aLambdaS2S0402000_48.i5;
        if (i == 0) {
            Integer numValueOf = null;
            if ((th instanceof ApiServerException) && (apiServerException = (ApiServerException) th) != null) {
                string = apiServerException.getResponse();
                if (string != null) {
                    try {
                        JSONObject jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(string);
                        if (jSONObjectOrNull != null) {
                            numValueOf = Integer.valueOf(jSONObjectOrNull.optInt("status_code"));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.abi.PaymentNormalAdUnlockAbility$getAdChargeConfig$disposable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            } else {
                string = null;
            }
            PaymentNormalAdUnlockAbility paymentNormalAdUnlockAbility = (PaymentNormalAdUnlockAbility) aLambdaS2S0402000_48.l3;
            String str = paymentNormalAdUnlockAbility.LJJIJ;
            int i2 = aLambdaS2S0402000_48.i4;
            Map<String, String> map = (Map) aLambdaS2S0402000_48.l1;
            C2237461Caz c2237461CazLIZ = AdChargeShowOptExperiment.LIZ();
            if (c2237461CazLIZ != null) {
                iLIZ = c2237461CazLIZ.LIZ();
            } else {
                iLIZ = 0;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = -99;
            }
            if (string == null && (th == null || (string = th.toString()) == null)) {
                string = "NO_MESSAGE";
            }
            paymentNormalAdUnlockAbility.LJJJJLI(1, str, i2, map, iLIZ, iIntValue, string, AdChargeLogIdInterceptor.a);
            Function1 function1 = (Function1) aLambdaS2S0402000_48.l0;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
        } else {
            ((PaymentNormalAdUnlockAbility) aLambdaS2S0402000_48.l3).LJJIIZI(aLambdaS2S0402000_48.i4, (C1695410u6y) aLambdaS2S0402000_48.l2, i - 1, (Map) aLambdaS2S0402000_48.l1, (Function1) aLambdaS2S0402000_48.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0402000_48 aLambdaS2S0402000_48, Object obj) {
        boolean z;
        int iLIZ;
        int iIntValue;
        String strLIZ;
        String strLIZLLL;
        Integer numLIZIZ;
        Integer numLIZIZ2;
        GetSendAwardConfigResponse getSendAwardConfigResponse = (GetSendAwardConfigResponse) obj;
        C029B c029bLJJLIIIJLJLI = null;
        if (getSendAwardConfigResponse != null) {
            c029bLJJLIIIJLJLI = getSendAwardConfigResponse.LJJLIIIJLJLI();
        }
        int iLIZ2 = 0;
        if (c029bLJJLIIIJLJLI != null && (numLIZIZ2 = c029bLJJLIIIJLJLI.LIZIZ()) != null && numLIZIZ2.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        int i = -1;
        if (z) {
            PaymentNormalAdUnlockAbility paymentNormalAdUnlockAbility = (PaymentNormalAdUnlockAbility) aLambdaS2S0402000_48.l3;
            String str = paymentNormalAdUnlockAbility.LJJIJ;
            int i2 = aLambdaS2S0402000_48.i4;
            Map<String, String> map = (Map) aLambdaS2S0402000_48.l1;
            C2237461Caz c2237461CazLIZ = AdChargeShowOptExperiment.LIZ();
            if (c2237461CazLIZ != null) {
                iLIZ2 = c2237461CazLIZ.LIZ();
            }
            paymentNormalAdUnlockAbility.LJJJJLI(0, str, i2, map, iLIZ2 - aLambdaS2S0402000_48.i5, 0, "", null);
            if (c029bLJJLIIIJLJLI.LJFF() != null) {
                ((PaymentNormalAdUnlockAbility) aLambdaS2S0402000_48.l3).LJIL.remove(aLambdaS2S0402000_48.i4);
                ((PaymentNormalAdUnlockAbility) aLambdaS2S0402000_48.l3).LJIL.append(aLambdaS2S0402000_48.i4, c029bLJJLIIIJLJLI.LJFF());
                if (aLambdaS2S0402000_48.i4 == 1) {
                    ((PaymentNormalAdUnlockAbility) aLambdaS2S0402000_48.l3).LJJ = true;
                }
                if (c029bLJJLIIIJLJLI.LJ() != null) {
                    ((PaymentNormalAdUnlockAbility) aLambdaS2S0402000_48.l3).LJIL.remove(aLambdaS2S0402000_48.i4 + 1);
                    ((PaymentNormalAdUnlockAbility) aLambdaS2S0402000_48.l3).LJIL.append(aLambdaS2S0402000_48.i4 + 1, c029bLJJLIIIJLJLI.LJ());
                    PaymentNormalAdUnlockAbility paymentNormalAdUnlockAbility2 = (PaymentNormalAdUnlockAbility) aLambdaS2S0402000_48.l3;
                    Boolean boolLIZJ = c029bLJJLIIIJLJLI.LIZJ();
                    Boolean bool = Boolean.TRUE;
                    if (Intrinsics.areEqual(boolLIZJ, bool)) {
                        i = aLambdaS2S0402000_48.i4 + 2;
                    }
                    paymentNormalAdUnlockAbility2.LJJIFFI = i;
                    Function1 function1 = (Function1) aLambdaS2S0402000_48.l0;
                    if (function1 != null) {
                        function1.invoke(bool);
                    }
                } else {
                    String strLJJIJLIJ = ((PaymentNormalAdUnlockAbility) aLambdaS2S0402000_48.l3).LJJIJLIJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((char) 31532);
                    sb.append(aLambdaS2S0402000_48.i4 + 1);
                    sb.append(" 次广告解锁信息为空");
                    ALog.i(strLJJIJLIJ, StringBuilderCache.release(sb));
                    Function1 function12 = (Function1) aLambdaS2S0402000_48.l0;
                    if (function12 != null) {
                        function12.invoke(Boolean.TRUE);
                    }
                }
            } else {
                String strLJJIJLIJ2 = ((PaymentNormalAdUnlockAbility) aLambdaS2S0402000_48.l3).LJJIJLIJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((char) 31532);
                sb2.append(aLambdaS2S0402000_48.i4);
                sb2.append(" 次广告解锁信息为空");
                ALog.i(strLJJIJLIJ2, StringBuilderCache.release(sb2));
                Function1 function13 = (Function1) aLambdaS2S0402000_48.l0;
                if (function13 != null) {
                    function13.invoke(Boolean.TRUE);
                }
            }
        } else {
            int i3 = aLambdaS2S0402000_48.i5;
            if (i3 == 0) {
                PaymentNormalAdUnlockAbility paymentNormalAdUnlockAbility3 = (PaymentNormalAdUnlockAbility) aLambdaS2S0402000_48.l3;
                String str2 = paymentNormalAdUnlockAbility3.LJJIJ;
                int i4 = aLambdaS2S0402000_48.i4;
                Map<String, String> map2 = (Map) aLambdaS2S0402000_48.l1;
                C2237461Caz c2237461CazLIZ2 = AdChargeShowOptExperiment.LIZ();
                if (c2237461CazLIZ2 != null) {
                    iLIZ = c2237461CazLIZ2.LIZ();
                } else {
                    iLIZ = 0;
                }
                if (c029bLJJLIIIJLJLI != null && (numLIZIZ = c029bLJJLIIIJLJLI.LIZIZ()) != null) {
                    iIntValue = numLIZIZ.intValue();
                } else {
                    iIntValue = -98;
                }
                if (c029bLJJLIIIJLJLI == null || (strLIZ = c029bLJJLIIIJLJLI.LIZ()) == null) {
                    strLIZ = "";
                }
                if (c029bLJJLIIIJLJLI == null || (strLIZLLL = c029bLJJLIIIJLJLI.LIZLLL()) == null || strLIZLLL.length() <= 0) {
                    strLIZLLL = AdChargeLogIdInterceptor.a;
                }
                paymentNormalAdUnlockAbility3.LJJJJLI(1, str2, i4, map2, iLIZ, iIntValue, strLIZ, strLIZLLL);
                Function1 function14 = (Function1) aLambdaS2S0402000_48.l0;
                if (function14 != null) {
                    function14.invoke(Boolean.FALSE);
                }
            } else {
                ((PaymentNormalAdUnlockAbility) aLambdaS2S0402000_48.l3).LJJIIZI(aLambdaS2S0402000_48.i4, (C1695410u6y) aLambdaS2S0402000_48.l2, (-1) + i3, (Map) aLambdaS2S0402000_48.l1, (Function1) aLambdaS2S0402000_48.l0);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S0402000_48(int i, int i2, PaymentNormalAdUnlockAbility paymentNormalAdUnlockAbility, int i3, Map<String, String> map, Function1<? super Boolean, Unit> function1, C1695410u6y c1695410u6y) {
        super(1);
        this.$t = c1695410u6y;
        this.i5 = i;
        this.l3 = i2;
        this.i4 = paymentNormalAdUnlockAbility;
        this.l1 = i3;
        this.l0 = map;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S0402000_48(PaymentNormalAdUnlockAbility paymentNormalAdUnlockAbility, PaymentNormalAdUnlockAbility paymentNormalAdUnlockAbility2, int i, Map<String, String> map, int i2, Function1<? super Boolean, Unit> function1, C1695410u6y c1695410u6y) {
        super(1);
        this.$t = c1695410u6y;
        this.l3 = paymentNormalAdUnlockAbility;
        this.i4 = paymentNormalAdUnlockAbility2;
        this.l1 = i;
        this.i5 = map;
        this.l0 = i2;
        this.l2 = function1;
    }
}
