package com.bytedance.ies.argus.repository;

import X.C1523170pdA;
import X.C1523800peB;
import X.C1524150pek;
import X.C1524400pf9;
import X.C1524410pfA;
import X.C1524420pfB;
import X.C1524430pfC;
import X.C1524490pfI;
import X.C1524510pfK;
import X.C403890Flo;
import X.InterfaceC1524380pf7;
import com.bytedance.ies.argus.base.ArgusEnv;
import com.bytedance.ies.argus.bean.ArgusContainerAspect;
import com.bytedance.ies.argus.bean.ArgusGlobalAspect;
import com.bytedance.ies.argus.bean.ArgusLynxViewAspect;
import com.bytedance.ies.argus.bean.ArgusWebViewAspect;
import com.bytedance.ies.argus.repository.ArgusConfigManager;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ArgusConfigManager {
    public static final Lazy<ArgusConfigManager> LJIIJJI = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS329S0000000_31.get$arr$(146));
    public boolean LIZ;
    public Integer LIZIZ;
    public Integer LJI;
    public C1523170pdA LJII;
    public C1524410pfA LJIIIIZZ;
    public C1524150pek LJIIIZ;
    public final Map<InterfaceC1524380pf7, Integer> LIZJ = new LinkedHashMap();
    public final C1524400pf9 LIZLLL = new C1524400pf9(LIZJ());
    public final C1524490pfI LJ = new BaseConfigProvider<C1524510pfK>(this) { // from class: X.0pfI
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(ArgusConfigManager.LIZJ());
            this.getClass();
        }

        @Override // com.bytedance.ies.argus.repository.BaseConfigProvider
        public final C1524510pfK LIZ(JSONObject data, C1524410pfA info) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(info, "info");
            return new C1524510pfK(data);
        }
    };
    public final C1524420pfB LJFF = new BaseConfigProvider<C1524430pfC>(this) { // from class: X.0pfB
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(ArgusConfigManager.LIZJ());
            this.getClass();
        }

        @Override // com.bytedance.ies.argus.repository.BaseConfigProvider
        public final C1524430pfC LIZ(JSONObject data, C1524410pfA info) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(info, "info");
            return new C1524430pfC(data.optBoolean("force_close_all", false), data.optJSONObject("aspect"), data.optJSONObject("strategy"), data.optJSONObject("plugin"));
        }
    };
    public int LJIIJ = -1;

    public static CoroutineScope LIZJ() {
        Lazy<ArgusEnv> lazy = ArgusEnv.LIZLLL;
        return C1523800peB.LIZ().LIZJ;
    }

    public final int LIZIZ() {
        int iLIZIZ;
        C403890Flo c403890FloLIZIZ;
        if (this.LJIIJ == -1) {
            C1524150pek c1524150pek = this.LJIIIZ;
            if (c1524150pek != null && (c403890FloLIZIZ = c1524150pek.LIZIZ()) != null) {
                iLIZIZ = c403890FloLIZIZ.LIZIZ();
            } else {
                iLIZIZ = 0;
            }
            this.LJIIJ = iLIZIZ;
        }
        return this.LJIIJ;
    }

    public final void LJ(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BuildersKt__Builders_commonKt.launch$default(LIZJ(), null, null, new ArgusConfigManager$updateFromSettings$1(data, this, null), 3, null);
    }

    public final boolean LIZ(InterfaceC1524380pf7 aspect) {
        Intrinsics.checkNotNullParameter(aspect, "aspect");
        Integer num = this.LIZIZ;
        if (num != null && num.intValue() == 0) {
            return true;
        }
        Integer num2 = (Integer) ((LinkedHashMap) this.LIZJ).get(aspect);
        if (num2 != null && num2.intValue() == 0) {
            return true;
        }
        return false;
    }

    public final void LIZLLL(JSONObject jSONObject) {
        boolean zOptBoolean;
        JSONObject jSONObjectOptJSONObject;
        Iterator<String> itKeys;
        InterfaceC1524380pf7 interfaceC1524380pf7;
        JSONObject jSONObjectOptJSONObject2;
        if (jSONObject != null) {
            zOptBoolean = jSONObject.optBoolean("force_close_all", false);
        } else {
            zOptBoolean = false;
        }
        this.LIZ = zOptBoolean;
        Integer numValueOf = null;
        if (jSONObject != null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("aspect")) != null) {
            jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("global");
        } else {
            jSONObjectOptJSONObject = null;
        }
        if (jSONObjectOptJSONObject != null) {
            numValueOf = Integer.valueOf(jSONObjectOptJSONObject.optInt("all", -1));
        }
        this.LIZIZ = numValueOf;
        if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(key, "key");
                InterfaceC1524380pf7[] interfaceC1524380pf7ArrValues = ArgusContainerAspect.values();
                int length = interfaceC1524380pf7ArrValues.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        interfaceC1524380pf7 = interfaceC1524380pf7ArrValues[i];
                        if (Intrinsics.areEqual(interfaceC1524380pf7.getStringValue(), key)) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        InterfaceC1524380pf7[] interfaceC1524380pf7ArrValues2 = ArgusWebViewAspect.values();
                        int length2 = interfaceC1524380pf7ArrValues2.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 < length2) {
                                interfaceC1524380pf7 = interfaceC1524380pf7ArrValues2[i2];
                                if (Intrinsics.areEqual(interfaceC1524380pf7.getStringValue(), key)) {
                                    break;
                                } else {
                                    i2++;
                                }
                            } else {
                                InterfaceC1524380pf7[] interfaceC1524380pf7ArrValues3 = ArgusLynxViewAspect.values();
                                int length3 = interfaceC1524380pf7ArrValues3.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 < length3) {
                                        interfaceC1524380pf7 = interfaceC1524380pf7ArrValues3[i3];
                                        if (Intrinsics.areEqual(interfaceC1524380pf7.getStringValue(), key)) {
                                            break;
                                        } else {
                                            i3++;
                                        }
                                    } else {
                                        InterfaceC1524380pf7[] interfaceC1524380pf7ArrValues4 = ArgusGlobalAspect.values();
                                        int length4 = interfaceC1524380pf7ArrValues4.length;
                                        for (int i4 = 0; i4 < length4; i4++) {
                                            interfaceC1524380pf7 = interfaceC1524380pf7ArrValues4[i4];
                                            if (!Intrinsics.areEqual(interfaceC1524380pf7.getStringValue(), key)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                this.LIZJ.put(interfaceC1524380pf7, Integer.valueOf(jSONObjectOptJSONObject.optInt(key, -1)));
            }
        }
    }
}
