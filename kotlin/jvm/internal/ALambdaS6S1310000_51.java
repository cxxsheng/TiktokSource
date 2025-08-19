package kotlin.jvm.internal;

import com.bytedance.forest.model.Response;
import com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingAnimationModel;
import com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingTemplateModel;
import com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.preload.ECMallColdStartResourcePreloadHelper;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes48.dex */
public class ALambdaS6S1310000_51 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
    public boolean z4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S1310000_51 aLambdaS6S1310000_51, Object obj) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        int iIntValue5 = 0;
        if (aLambdaS6S1310000_51.z4) {
            if (response.isSucceed()) {
                Map<String, Integer> map = ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJIJI;
                Integer num = map.get("highSuccess");
                if (num != null) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = 0;
                }
                map.put("highSuccess", Integer.valueOf(iIntValue2 + 1));
                Map<String, Integer> map2 = ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJIJI;
                Integer num2 = map2.get("totalSuccess");
                if (num2 != null) {
                    iIntValue3 = num2.intValue();
                } else {
                    iIntValue3 = 0;
                }
                map2.put("totalSuccess", Integer.valueOf(iIntValue3 + 1));
                Map<String, Integer> map3 = ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJIJJLI;
                Integer num3 = map3.get("success");
                if (num3 != null) {
                    iIntValue4 = num3.intValue();
                } else {
                    iIntValue4 = 0;
                }
                map3.put("success", Integer.valueOf(iIntValue4 + 1));
            } else {
                ((ArrayList) ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJJIFFI).add(aLambdaS6S1310000_51.s0);
                ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJJIIJZLJL.put(aLambdaS6S1310000_51.s0, response.getErrorInfo().toString());
            }
            int iIncrementAndGet = ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LIZJ.incrementAndGet();
            Integer num4 = ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJIJI.get("high");
            if (num4 != null && iIncrementAndGet == num4.intValue()) {
                Function1 function1 = (Function1) aLambdaS6S1310000_51.l2;
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
                ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJIILJJIL = System.currentTimeMillis();
                Integer num5 = ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJIJI.get("medium");
                if (num5 == null || num5.intValue() == 0) {
                    ECMallColdStartResourcePreloadHelper eCMallColdStartResourcePreloadHelper = (ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3;
                    eCMallColdStartResourcePreloadHelper.LJIILIIL = eCMallColdStartResourcePreloadHelper.LJIILJJIL;
                    eCMallColdStartResourcePreloadHelper.LJIIJ("animations", (ECMarketingAnimationModel) aLambdaS6S1310000_51.l1);
                }
            }
        } else {
            if (response.isSucceed()) {
                Map<String, Integer> map4 = ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJIJI;
                Integer num6 = map4.get("totalSuccess");
                if (num6 != null) {
                    iIntValue = num6.intValue();
                } else {
                    iIntValue = 0;
                }
                map4.put("totalSuccess", Integer.valueOf(iIntValue + 1));
                Map<String, Integer> map5 = ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJIJJLI;
                Integer num7 = map5.get("success");
                if (num7 != null) {
                    iIntValue5 = num7.intValue();
                }
                map5.put("success", Integer.valueOf(iIntValue5 + 1));
            } else {
                ((ArrayList) ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJJIFFI).add(aLambdaS6S1310000_51.s0);
                ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJJIIJZLJL.put(aLambdaS6S1310000_51.s0, response.getErrorInfo().toString());
            }
            int iIncrementAndGet2 = ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LIZLLL.incrementAndGet();
            Integer num8 = ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJIJI.get("medium");
            if (num8 != null && iIncrementAndGet2 == num8.intValue()) {
                ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJIILIIL = System.currentTimeMillis();
                ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJIIJ("animations", (ECMarketingAnimationModel) aLambdaS6S1310000_51.l1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S1310000_51 aLambdaS6S1310000_51, Object obj) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        int iIntValue5 = 0;
        if (aLambdaS6S1310000_51.z4) {
            if (response.isSucceed()) {
                Map<String, Integer> map = ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJIJJ;
                Integer num = map.get("highSuccess");
                if (num != null) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = 0;
                }
                map.put("highSuccess", Integer.valueOf(iIntValue2 + 1));
                Map<String, Integer> map2 = ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJIJJ;
                Integer num2 = map2.get("totalSuccess");
                if (num2 != null) {
                    iIntValue3 = num2.intValue();
                } else {
                    iIntValue3 = 0;
                }
                map2.put("totalSuccess", Integer.valueOf(iIntValue3 + 1));
                Map<String, Integer> map3 = ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJIJJLI;
                Integer num3 = map3.get("success");
                if (num3 != null) {
                    iIntValue4 = num3.intValue();
                } else {
                    iIntValue4 = 0;
                }
                map3.put("success", Integer.valueOf(iIntValue4 + 1));
            } else {
                ((ArrayList) ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJJIII).add(aLambdaS6S1310000_51.s0);
                ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJJIIZ.put(aLambdaS6S1310000_51.s0, response.getErrorInfo().toString());
            }
            int iIncrementAndGet = ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJ.incrementAndGet();
            Integer num4 = ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJIJJ.get("high");
            if (num4 != null && iIncrementAndGet == num4.intValue()) {
                Function1 function1 = (Function1) aLambdaS6S1310000_51.l1;
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
                ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJIIZILJ = System.currentTimeMillis();
                Integer num5 = ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJIJJ.get("medium");
                if (num5 == null || num5.intValue() == 0) {
                    ECMallColdStartResourcePreloadHelper eCMallColdStartResourcePreloadHelper = (ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3;
                    eCMallColdStartResourcePreloadHelper.LJIILLIIL = eCMallColdStartResourcePreloadHelper.LJIIZILJ;
                    eCMallColdStartResourcePreloadHelper.LJIIJ("templates", (ECMarketingTemplateModel) aLambdaS6S1310000_51.l2);
                }
            }
        } else {
            if (response.isSucceed()) {
                Map<String, Integer> map4 = ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJIJJ;
                Integer num6 = map4.get("totalSuccess");
                if (num6 != null) {
                    iIntValue = num6.intValue();
                } else {
                    iIntValue = 0;
                }
                map4.put("totalSuccess", Integer.valueOf(iIntValue + 1));
                Map<String, Integer> map5 = ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJIJJLI;
                Integer num7 = map5.get("success");
                if (num7 != null) {
                    iIntValue5 = num7.intValue();
                }
                map5.put("success", Integer.valueOf(iIntValue5 + 1));
            } else {
                ((ArrayList) ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJJIII).add(aLambdaS6S1310000_51.s0);
                ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJJIIZ.put(aLambdaS6S1310000_51.s0, response.getErrorInfo().toString());
            }
            int iIncrementAndGet2 = ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJFF.incrementAndGet();
            Integer num8 = ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJIJJ.get("medium");
            if (num8 != null && iIncrementAndGet2 == num8.intValue()) {
                ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJIILLIIL = System.currentTimeMillis();
                ((ECMallColdStartResourcePreloadHelper) aLambdaS6S1310000_51.l3).LJIIJ("templates", (ECMarketingTemplateModel) aLambdaS6S1310000_51.l2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S1310000_51(boolean z, boolean z2, ECMallColdStartResourcePreloadHelper eCMallColdStartResourcePreloadHelper, String str, Function1<? super Boolean, Unit> function1, ECMarketingAnimationModel eCMarketingAnimationModel) {
        super(1);
        this.$t = eCMarketingAnimationModel;
        this.z4 = z;
        this.l3 = z2;
        this.s0 = eCMallColdStartResourcePreloadHelper;
        this.l2 = str;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S1310000_51(boolean z, boolean z2, ECMallColdStartResourcePreloadHelper eCMallColdStartResourcePreloadHelper, String str, Function1<? super Boolean, Unit> function1, ECMarketingTemplateModel eCMarketingTemplateModel) {
        super(1);
        this.$t = eCMarketingTemplateModel;
        this.z4 = z;
        this.l3 = z2;
        this.s0 = eCMallColdStartResourcePreloadHelper;
        this.l1 = str;
        this.l2 = function1;
    }
}
