package kotlin.jvm.internal;

import X.AbstractC1523690pe0;
import X.AbstractRunnableC1494860otV;
import X.C1523300pdN;
import X.C1523430pda;
import X.InterfaceC1544980qCL;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.salamander.anniex.AccessLayerStringField;
import com.bytedance.salamander.anniex.SLAnnieXMonitor;
import com.ss.android.ugc.aweme.ad.lynxprefetch.AdLynxPrefetchApi;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ALambdaS82S1000000_31 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S1000000_31(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS82S1000000_31 aLambdaS82S1000000_31, Object obj) {
        IAnnieXLifeCycle it = (IAnnieXLifeCycle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.shouldRedirectImageUrl(aLambdaS82S1000000_31.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS82S1000000_31 aLambdaS82S1000000_31, Object obj) {
        return Boolean.valueOf(Intrinsics.areEqual(((AbstractRunnableC1494860otV) obj).a, aLambdaS82S1000000_31.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS82S1000000_31 aLambdaS82S1000000_31, Object obj) {
        AbstractC1523690pe0 abstractC1523690pe0 = (AbstractC1523690pe0) obj;
        if (abstractC1523690pe0 instanceof C1523300pdN) {
            ((C1523300pdN) abstractC1523690pe0).LIZIZ = aLambdaS82S1000000_31.s0;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS82S1000000_31 aLambdaS82S1000000_31, Object obj) {
        AdLynxPrefetchApi.LIZJ.put(aLambdaS82S1000000_31.s0, (String) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS82S1000000_31 aLambdaS82S1000000_31, Object obj) {
        SLAnnieXMonitor collectContainerBaseStringField = (SLAnnieXMonitor) obj;
        Intrinsics.checkNotNullParameter(collectContainerBaseStringField, "$this$collectContainerBaseStringField");
        collectContainerBaseStringField.LIZIZ(AccessLayerStringField.Biz, aLambdaS82S1000000_31.s0);
        collectContainerBaseStringField.LIZIZ(AccessLayerStringField.CoreViewType, "AnnieXCard");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS82S1000000_31 aLambdaS82S1000000_31, Object obj) {
        SLAnnieXMonitor collectContainerBaseStringField = (SLAnnieXMonitor) obj;
        Intrinsics.checkNotNullParameter(collectContainerBaseStringField, "$this$collectContainerBaseStringField");
        collectContainerBaseStringField.LIZIZ(AccessLayerStringField.Biz, aLambdaS82S1000000_31.s0);
        collectContainerBaseStringField.LIZIZ(AccessLayerStringField.CoreViewType, "AnnieXCard");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS82S1000000_31 aLambdaS82S1000000_31, Object obj) {
        Map toJsonObject = (Map) obj;
        Intrinsics.checkNotNullParameter(toJsonObject, "$this$toJsonObject");
        toJsonObject.put("containerID", aLambdaS82S1000000_31.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS82S1000000_31 aLambdaS82S1000000_31, Object obj) {
        Map toJsonObject = (Map) obj;
        Intrinsics.checkNotNullParameter(toJsonObject, "$this$toJsonObject");
        toJsonObject.put("containerID", aLambdaS82S1000000_31.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS82S1000000_31 aLambdaS82S1000000_31, Object obj) {
        Map toJsonObject = (Map) obj;
        Intrinsics.checkNotNullParameter(toJsonObject, "$this$toJsonObject");
        toJsonObject.put("containerID", aLambdaS82S1000000_31.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS82S1000000_31 aLambdaS82S1000000_31, Object obj) {
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1523430pda c1523430pda = C1523430pda.LIZ;
        C1523430pda.LJ(aLambdaS82S1000000_31.s0, it, 1, "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS82S1000000_31 aLambdaS82S1000000_31, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1523430pda c1523430pda = C1523430pda.LIZ;
        C1523430pda.LJ(aLambdaS82S1000000_31.s0, null, 0, it.getMessage());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS82S1000000_31 aLambdaS82S1000000_31, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.put("jsb_name", "createJumpSourceBtmToken");
        jSONObject.put("btm", aLambdaS82S1000000_31.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS82S1000000_31 aLambdaS82S1000000_31, Object obj) {
        Map toJsonObject = (Map) obj;
        Intrinsics.checkNotNullParameter(toJsonObject, "$this$toJsonObject");
        toJsonObject.put("containerID", aLambdaS82S1000000_31.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS82S1000000_31 aLambdaS82S1000000_31, Object obj) {
        Map toJsonObject = (Map) obj;
        Intrinsics.checkNotNullParameter(toJsonObject, "$this$toJsonObject");
        toJsonObject.put("containerID", aLambdaS82S1000000_31.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS82S1000000_31 aLambdaS82S1000000_31, Object obj) {
        Map toJsonObject = (Map) obj;
        Intrinsics.checkNotNullParameter(toJsonObject, "$this$toJsonObject");
        toJsonObject.put("containerID", aLambdaS82S1000000_31.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS82S1000000_31 aLambdaS82S1000000_31, Object obj) {
        InterfaceC1544980qCL it = (InterfaceC1544980qCL) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.Wl(aLambdaS82S1000000_31.s0, "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS82S1000000_31 aLambdaS82S1000000_31, Object obj) {
        CheckRequestBodyModel.TargetChannel it = (CheckRequestBodyModel.TargetChannel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.channelName, aLambdaS82S1000000_31.s0));
    }
}
