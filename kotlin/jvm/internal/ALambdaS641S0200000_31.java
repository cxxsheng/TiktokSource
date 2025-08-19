package kotlin.jvm.internal;

import com.bytedance.android.bst.bridge.SendBstExposureMethod;
import com.bytedance.android.btm.bridge.method.MethodCallback;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.locallife.host.share.pdp.bulletservcie.LifeImShareInfoManager;
import com.ss.android.ugc.aweme.poi.share.bulletservcie.CardType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes26.dex */
public class ALambdaS641S0200000_31 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS641S0200000_31(SendBstExposureMethod sendBstExposureMethod, XBridgeMethod.Callback callback, int i) {
        super(3);
        this.$t = i;
        this.l1 = sendBstExposureMethod;
        this.l0 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS641S0200000_31(CardType cardType, SharePackage sharePackage, int i) {
        super(3);
        this.$t = i;
        this.l0 = cardType;
        this.l1 = sharePackage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS641S0200000_31(com.bytedance.locallife.host.share.pdp.bulletservcie.CardType cardType, SharePackage sharePackage, int i) {
        super(3);
        this.$t = i;
        this.l0 = cardType;
        this.l1 = sharePackage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS641S0200000_31(XCoreBridgeMethod xCoreBridgeMethod, XBridgeMethod.Callback callback, int i) {
        super(3);
        this.$t = i;
        this.l1 = xCoreBridgeMethod;
        this.l0 = callback;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS641S0200000_31 aLambdaS641S0200000_31, Object obj, Object obj2, Object obj3) {
        Map<String, Object> map = (Map) obj2;
        String str = (String) obj3;
        if (((Boolean) obj).booleanValue()) {
            MethodCallback.INSTANCE.onSuccess((SendBstExposureMethod) aLambdaS641S0200000_31.l1, (XBridgeMethod.Callback) aLambdaS641S0200000_31.l0, map);
        } else {
            MethodCallback.INSTANCE.onFailure((SendBstExposureMethod) aLambdaS641S0200000_31.l1, (XBridgeMethod.Callback) aLambdaS641S0200000_31.l0, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS641S0200000_31 aLambdaS641S0200000_31, Object obj, Object obj2, Object obj3) {
        Map<String, Object> map = (Map) obj2;
        String str = (String) obj3;
        if (((Boolean) obj).booleanValue() && map != null) {
            MethodCallback.INSTANCE.onSuccess((XCoreBridgeMethod) aLambdaS641S0200000_31.l1, (XBridgeMethod.Callback) aLambdaS641S0200000_31.l0, map);
        } else {
            MethodCallback.INSTANCE.onFailure((XCoreBridgeMethod) aLambdaS641S0200000_31.l1, (XBridgeMethod.Callback) aLambdaS641S0200000_31.l0, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS641S0200000_31 aLambdaS641S0200000_31, Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        String sessionId = (String) obj2;
        String result = (String) obj3;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(result, "result");
        ConcurrentHashMap<String, String> concurrentHashMap = LifeImShareInfoManager.LIZ.get((com.bytedance.locallife.host.share.pdp.bulletservcie.CardType) aLambdaS641S0200000_31.l0);
        if (concurrentHashMap != null) {
            concurrentHashMap.put(sessionId, result);
        }
        LifeImShareInfoManager.LIZ((SharePackage) aLambdaS641S0200000_31.l1, result);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS641S0200000_31 aLambdaS641S0200000_31, Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        String sessionId = (String) obj2;
        String result = (String) obj3;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(result, "result");
        ConcurrentHashMap<String, String> concurrentHashMap = com.ss.android.ugc.aweme.poi.share.bulletservcie.LifeImShareInfoManager.LIZ.get((CardType) aLambdaS641S0200000_31.l0);
        if (concurrentHashMap != null) {
            concurrentHashMap.put(sessionId, result);
        }
        com.ss.android.ugc.aweme.poi.share.bulletservcie.LifeImShareInfoManager.LIZ((SharePackage) aLambdaS641S0200000_31.l1, result);
        return Unit.INSTANCE;
    }
}
