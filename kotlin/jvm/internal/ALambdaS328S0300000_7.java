package kotlin.jvm.internal;

import X.C0D0J;
import X.C0E62;
import X.C0E66;
import X.C0E67;
import X.C337620D5h;
import X.C363370E6i;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.model.BuyNowPreloadParams;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.livesdk.livecommerce.hybrid.bridges.ECAnchorFlashScreenShot;
import com.bytedance.android.livesdk.livecommerce.hybrid.bridges.ECAnchorFlashScreenShot$handle$1$1$1;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.FlashController;
import com.bytedance.android.shopping.anchorv4.bottom.BuyComponent;
import com.bytedance.android.shopping.anchorv4.bottom.BuyHelper;
import com.bytedance.android.shopping.anchorv4.bottom.BuyMeta;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes53.dex */
public class ALambdaS328S0300000_7 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS328S0300000_7 aLambdaS328S0300000_7, Object obj, Object obj2) {
        String str = (String) obj2;
        C363370E6i c363370E6i = (C363370E6i) aLambdaS328S0300000_7.l2;
        C0E62 c0e62 = (C0E62) aLambdaS328S0300000_7.l1;
        if (obj != null) {
            c363370E6i.getClass();
            c0e62.LIZJ(obj, "request-dispatch");
        }
        Map<String, ? extends Object> mapEmptyMap = c363370E6i.LIZJ;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        c0e62.LJJIIZI(mapEmptyMap);
        c0e62.LJJIIJZLJL(c363370E6i.LIZJ);
        ((Function2) aLambdaS328S0300000_7.l0).invoke(obj, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS328S0300000_7 aLambdaS328S0300000_7, Object obj, Object obj2) {
        Object objCreateFailure;
        String str = (String) obj;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ECAnchorFlashScreenShot");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("filePath = ");
        sb.append(str);
        sb.append(" errorReason = ");
        sb.append((String) obj2);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            try {
                objCreateFailure = BuildersKt__Builders_commonKt.launch$default(((FlashController) aLambdaS328S0300000_7.l0).LJIILL(), null, null, new ECAnchorFlashScreenShot$handle$1$1$1(str, (ECBaseBridgeMethod.IReturn) aLambdaS328S0300000_7.l1, null), 3, null);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.liv.hy.bri.ECAnchorFlashScreenShot$handle$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("ECAnchorFlashScreenShot"), "error", null, 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS328S0300000_7 aLambdaS328S0300000_7, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            if (!((BuyComponent) aLambdaS328S0300000_7.l2).LIZIZ()) {
                BuyHelper buyHelper = new BuyHelper();
                BuyComponent buyComponent = (BuyComponent) aLambdaS328S0300000_7.l2;
                buyHelper.LIZLLL(buyComponent.LIZ, (BuyMeta) aLambdaS328S0300000_7.l0, buyComponent.LJFF, buyComponent.LJI, (BuyNowPreloadParams) aLambdaS328S0300000_7.l1, buyComponent.LJII, Boolean.TRUE, buyComponent.LJIIIIZZ);
            }
        } else {
            ECProcessMonitor.LIZ.getClass();
            C0D0J.LJIIIZ(ECProcessMonitor.LIZLLL("ec_product_detail"), -3, null, 30);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS328S0300000_7 aLambdaS328S0300000_7, Object obj, Object obj2) {
        Boolean boolValueOf;
        int iIntValue = ((Number) obj).intValue();
        ((C0E62) aLambdaS328S0300000_7.l1).LIZJ(MapsKt__MapsKt.mapOf(TuplesKt.to("code", Integer.valueOf(iIntValue)), TuplesKt.to("msg", (String) obj2)), "selfTTPay");
        List list = (List) aLambdaS328S0300000_7.l2;
        if (list != null) {
            boolValueOf = Boolean.valueOf(list.contains(Integer.valueOf(iIntValue)));
        } else {
            boolValueOf = null;
        }
        if (C337620D5h.LJIIIIZZ(boolValueOf)) {
            ((Function1) aLambdaS328S0300000_7.l0).invoke(C0E67.LIZJ(false, null, null, 7));
        } else {
            ((Function1) aLambdaS328S0300000_7.l0).invoke(C0E67.LIZ(false, true, null, null, null, 57));
        }
        BuyNowLog.LIZLLL("selfTTPay", "ttPay finishes");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS328S0300000_7(ECAnchorFlashScreenShot eCAnchorFlashScreenShot, FlashController flashController, ECBaseBridgeMethod.IReturn iReturn, int i) {
        super(2);
        this.$t = i;
        this.l2 = eCAnchorFlashScreenShot;
        this.l0 = flashController;
        this.l1 = iReturn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS328S0300000_7(BuyComponent buyComponent, BuyMeta buyMeta, BuyNowPreloadParams buyNowPreloadParams, int i) {
        super(2);
        this.$t = i;
        this.l2 = buyComponent;
        this.l0 = buyMeta;
        this.l1 = buyNowPreloadParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS328S0300000_7(C363370E6i c363370E6i, C0E62 c0e62, Function2 function2, int i) {
        super(2);
        this.$t = i;
        this.l2 = c363370E6i;
        this.l1 = c0e62;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS328S0300000_7(C0E62 c0e62, C0E62 c0e622, List<Integer> list, Function1<? super C0E66, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l1 = c0e62;
        this.l2 = c0e622;
        this.l0 = list;
    }
}
