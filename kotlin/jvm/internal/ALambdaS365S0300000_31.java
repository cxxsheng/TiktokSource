package kotlin.jvm.internal;

import X.C1002310c54;
import X.C1015280cPz;
import X.C1520520pYt;
import X.C1521440paN;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.locallife.host.share.pdp.bulletservcie.CardType;
import com.bytedance.locallife.host.share.pdp.bulletservcie.LifeImShareInfoManager;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ALambdaS365S0300000_31 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS365S0300000_31(C1521440paN c1521440paN, C1521440paN c1521440paN2, Ref.ObjectRef<String> objectRef, CallContext callContext) {
        super(3);
        this.$t = callContext;
        this.l2 = c1521440paN;
        this.l1 = c1521440paN2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS365S0300000_31(CardType cardType, CardType cardType2, SharePackage sharePackage, Function1<? super SharePackage, Unit> function1) {
        super(3);
        this.$t = function1;
        this.l0 = cardType;
        this.l2 = cardType2;
        this.l1 = sharePackage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS365S0300000_31(com.ss.android.ugc.aweme.poi.share.bulletservcie.CardType cardType, com.ss.android.ugc.aweme.poi.share.bulletservcie.CardType cardType2, SharePackage sharePackage, Function1<? super SharePackage, Unit> function1) {
        super(3);
        this.$t = function1;
        this.l0 = cardType;
        this.l2 = cardType2;
        this.l1 = sharePackage;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS365S0300000_31 aLambdaS365S0300000_31, Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        String sessionId = (String) obj2;
        String result = (String) obj3;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(result, "result");
        ConcurrentHashMap<String, String> concurrentHashMap = LifeImShareInfoManager.LIZ.get((CardType) aLambdaS365S0300000_31.l0);
        if (concurrentHashMap != null) {
            concurrentHashMap.put(sessionId, result);
        }
        LifeImShareInfoManager.LIZ((SharePackage) aLambdaS365S0300000_31.l2, result);
        ((Function1) aLambdaS365S0300000_31.l1).invoke((SharePackage) aLambdaS365S0300000_31.l2);
        if (result.length() == 0) {
            int value = ((CardType) aLambdaS365S0300000_31.l0).getValue();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("msg_type", value);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1015280cPz.LIZJ("poi_bullet_message_retry_failure_retry", mapBuilder);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS365S0300000_31 aLambdaS365S0300000_31, Object obj, Object obj2, Object obj3) {
        HashMap map = (HashMap) obj;
        final boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        final JSONObject jSONObject = (JSONObject) obj3;
        C1521440paN c1521440paN = (C1521440paN) aLambdaS365S0300000_31.l2;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS365S0300000_31.l1;
        final CallContext callContext = (CallContext) aLambdaS365S0300000_31.l0;
        if (map != null) {
            HashMap<String, HashMap<String, String>> map2 = C1520520pYt.LIZ.LIZ;
            Object obj4 = objectRef.element;
            String str = "";
            if (obj4 == null) {
                obj4 = "";
            }
            map2.put(obj4, map);
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("web_url", callContext.getUrl());
            String str2 = (String) objectRef.element;
            if (str2 != null) {
                str = str2;
            }
            eventJsonBuilderNewBuilder.addValuePair("host", str);
            eventJsonBuilderNewBuilder.addValuePair("stage", "open_jsb_list");
            eventJsonBuilderNewBuilder.addValuePair("bridge_list", map.toString());
            TerminalMonitor.monitorStatusRate("open_jsb_OpenConfigList_invoke", 0, eventJsonBuilderNewBuilder.build());
        }
        c1521440paN.b.post(new Runnable() { // from class: X.0paM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str3;
                CallContext callContext2 = callContext;
                if (zBooleanValue) {
                    str3 = "openConfigSuccess";
                } else {
                    str3 = "openConfigError";
                }
                callContext2.sendJsEvent(str3, jSONObject);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS365S0300000_31 aLambdaS365S0300000_31, Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        String sessionId = (String) obj2;
        String result = (String) obj3;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(result, "result");
        ConcurrentHashMap<String, String> concurrentHashMap = com.ss.android.ugc.aweme.poi.share.bulletservcie.LifeImShareInfoManager.LIZ.get((com.ss.android.ugc.aweme.poi.share.bulletservcie.CardType) aLambdaS365S0300000_31.l0);
        if (concurrentHashMap != null) {
            concurrentHashMap.put(sessionId, result);
        }
        com.ss.android.ugc.aweme.poi.share.bulletservcie.LifeImShareInfoManager.LIZ((SharePackage) aLambdaS365S0300000_31.l2, result);
        ((Function1) aLambdaS365S0300000_31.l1).invoke((SharePackage) aLambdaS365S0300000_31.l2);
        if (result.length() == 0) {
            int value = ((com.ss.android.ugc.aweme.poi.share.bulletservcie.CardType) aLambdaS365S0300000_31.l0).getValue();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("msg_type", value);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("poi_bullet_message_retry_failure_retry", mapBuilder);
        }
        return Unit.INSTANCE;
    }
}
