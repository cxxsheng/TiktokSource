package kotlin.jvm.internal;

import X.AbstractC1428660nAj;
import X.C1295704vQ;
import X.C1420210mx6;
import X.C1428770nAu;
import X.C1434190nJe;
import X.C1475110oNe;
import X.C1475130oNg;
import X.InterfaceC1428410nAK;
import X.InterfaceC1434220nJh;
import X.InterfaceC1481650oYC;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.UtilsKt;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.browser.jsbridge.state.BaseObservableState;
import com.bytedance.android.live.browser.jsbridge.state.StateObserver;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS24S2200000_30 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS24S2200000_30 aLambdaS24S2200000_30, Object obj) {
        List<Sticker> list = (List) obj;
        if (((LinkedHashMap) ((C1434190nJe) aLambdaS24S2200000_30.l3).LIZJ).get(aLambdaS24S2200000_30.s1) == null) {
            ((C1434190nJe) aLambdaS24S2200000_30.l3).LIZJ.put(aLambdaS24S2200000_30.s1, new LinkedHashMap());
        }
        Map map = (Map) ((LinkedHashMap) ((C1434190nJe) aLambdaS24S2200000_30.l3).LIZJ).get(aLambdaS24S2200000_30.s1);
        if (map != null) {
            String str = aLambdaS24S2200000_30.s0;
            Intrinsics.checkNotNull(list);
            map.put(str, list);
        }
        InterfaceC1434220nJh interfaceC1434220nJh = (InterfaceC1434220nJh) aLambdaS24S2200000_30.l2;
        if (interfaceC1434220nJh != null) {
            Intrinsics.checkNotNull(list);
            interfaceC1434220nJh.LIZ(list, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS24S2200000_30 aLambdaS24S2200000_30, Object obj) throws JSONException {
        IBaseUser iBaseUser = (IBaseUser) obj;
        String str = aLambdaS24S2200000_30.s1;
        if (Intrinsics.areEqual(str, MiPushMessage.KEY_CONTENT)) {
            if (iBaseUser.isVcdAdversaryContentAuthorized()) {
                C1420210mx6 c1420210mx6 = (C1420210mx6) aLambdaS24S2200000_30.l3;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status_code", -1);
                c1420210mx6.finishWithResult(jSONObject);
            } else {
                IUserService iUserService = (IUserService) ServiceManager.LJIIJ(IUserService.class);
                FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(((CallContext) aLambdaS24S2200000_30.l2).getContext());
                Intrinsics.checkNotNull(fragmentActivityLIZIZ);
                String str2 = aLambdaS24S2200000_30.s0;
                Intrinsics.checkNotNull(str2);
                iUserService.showVcdContentGrant(fragmentActivityLIZIZ, str2, "h5", ((C1420210mx6) aLambdaS24S2200000_30.l3).c);
            }
        } else if (Intrinsics.areEqual(str, "relation")) {
            if (iBaseUser.isVcdAdversaryRelationAuthorized()) {
                C1420210mx6 c1420210mx62 = (C1420210mx6) aLambdaS24S2200000_30.l3;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("status_code", -1);
                c1420210mx62.finishWithResult(jSONObject2);
            } else {
                IUserService iUserService2 = (IUserService) ServiceManager.LJIIJ(IUserService.class);
                FragmentActivity fragmentActivityLIZIZ2 = C1295704vQ.LIZIZ(((CallContext) aLambdaS24S2200000_30.l2).getContext());
                Intrinsics.checkNotNull(fragmentActivityLIZIZ2);
                String str3 = aLambdaS24S2200000_30.s0;
                Intrinsics.checkNotNull(str3);
                iUserService2.showVcdRelationshipGrant(fragmentActivityLIZIZ2, str3, "h5", ((C1420210mx6) aLambdaS24S2200000_30.l3).c);
            }
        } else {
            ((C1420210mx6) aLambdaS24S2200000_30.l3).finishWithFailure();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS24S2200000_30 r13, java.lang.Object r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS24S2200000_30.invoke$0(kotlin.jvm.internal.ALambdaS24S2200000_30, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS24S2200000_30 aLambdaS24S2200000_30, Object obj) throws JSONException {
        AbstractC1428660nAj abstractC1428660nAj;
        BaseObservableState baseObservableState;
        JsonElement jsonElementLJI = (JsonElement) obj;
        StateObserver stateObserver = (StateObserver) aLambdaS24S2200000_30.l3;
        String str = aLambdaS24S2200000_30.s0;
        stateObserver.getClass();
        final C1428770nAu c1428770nAu = StateObserver.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(stateObserver.LJ);
        sb.append(':');
        sb.append(str);
        final String key = StringBuilderCache.release(sb);
        c1428770nAu.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        c1428770nAu.LIZ.putIfAbsent(key, new AtomicInteger());
        AtomicInteger atomicInteger = c1428770nAu.LIZ.get(key);
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger();
            c1428770nAu.LIZ.put(key, atomicInteger);
        }
        atomicInteger.incrementAndGet();
        c1428770nAu.LIZJ.postDelayed(new Runnable() { // from class: X.0nAv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c1428770nAu.LIZIZ.decrementAndGet();
                AtomicInteger atomicInteger2 = c1428770nAu.LIZ.get(key);
                if (atomicInteger2 != null) {
                    atomicInteger2.decrementAndGet();
                }
            }
        }, 5000L);
        int iIncrementAndGet = c1428770nAu.LIZIZ.incrementAndGet();
        if (iIncrementAndGet > new SSettingKey<Integer>() { // from class: X.0nAw
        }.getValue().intValue()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("total_count", iIncrementAndGet);
            for (Map.Entry<String, AtomicInteger> entry : c1428770nAu.LIZ.entrySet()) {
                if (entry.getValue().get() > 0) {
                    jSONObject.put(entry.getKey(), entry.getValue().get());
                }
            }
            if (stateObserver.LJI) {
                InterfaceC1481650oYC interfaceC1481650oYC = stateObserver.LIZIZ;
                if (interfaceC1481650oYC == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lynxService");
                    interfaceC1481650oYC = null;
                }
                interfaceC1481650oYC.LJIILJJIL().LIZIZ(null, "hybrid_state_observe_monitor", stateObserver.LJ, null, null, jSONObject, null, 0);
            } else {
                InterfaceC1481650oYC interfaceC1481650oYC2 = stateObserver.LIZIZ;
                if (interfaceC1481650oYC2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lynxService");
                    interfaceC1481650oYC2 = null;
                }
                interfaceC1481650oYC2.LJIILJJIL().LIZ(null, "hybrid_state_observe_monitor", stateObserver.LJ, null, null, jSONObject, false);
            }
        }
        Function1<? super String, Unit> function1 = ((StateObserver) aLambdaS24S2200000_30.l3).LJFF;
        if (function1 != null) {
            JsonObject jsonObject = new JsonObject();
            InterfaceC1428410nAK interfaceC1428410nAK = (IStateObservingService.IObservableState) aLambdaS24S2200000_30.l2;
            String str2 = aLambdaS24S2200000_30.s1;
            String key2 = interfaceC1428410nAK.getKey();
            if (!(interfaceC1428410nAK instanceof BaseObservableState) || (baseObservableState = (BaseObservableState) interfaceC1428410nAK) == null || !baseObservableState.c) {
                if ((interfaceC1428410nAK instanceof AbstractC1428660nAj) && (abstractC1428660nAj = (AbstractC1428660nAj) interfaceC1428410nAK) != null) {
                    Intrinsics.checkNotNull(jsonElementLJI);
                    jsonElementLJI = abstractC1428660nAj.LJI(str2, jsonElementLJI);
                } else {
                    jsonElementLJI = null;
                }
            }
            jsonObject.add(key2, jsonElementLJI);
            function1.invoke(UtilsKt.LIZJ(jsonObject));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S2200000_30(C1434190nJe c1434190nJe, String str, String str2, InterfaceC1434220nJh interfaceC1434220nJh, int i) {
        super(1);
        this.$t = i;
        this.l3 = c1434190nJe;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = interfaceC1434220nJh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S2200000_30(C1475130oNg c1475130oNg, C1475110oNe c1475110oNe, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1475130oNg;
        this.l3 = c1475110oNe;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S2200000_30(StateObserver stateObserver, String str, IStateObservingService.IObservableState iObservableState, String str2, int i) {
        super(1);
        this.$t = i;
        this.l3 = stateObserver;
        this.s0 = str;
        this.l2 = iObservableState;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S2200000_30(String str, C1420210mx6 c1420210mx6, CallContext callContext, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.l3 = c1420210mx6;
        this.l2 = callContext;
        this.s0 = str2;
    }
}
