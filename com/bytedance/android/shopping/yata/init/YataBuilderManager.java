package com.bytedance.android.shopping.yata.init;

import X.AbstractC352270Dkk;
import X.C0E65;
import X.C362120E1n;
import X.C363220E5t;
import X.C363330E6e;
import X.C363700E7p;
import X.InterfaceC282440AvP;
import X.InterfaceC363500E6v;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.local.api.buynow.IDebugShoppingService;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.view.render.delegate.YataSliceRenderInfo;
import com.bytedance.android.shopping.yata.frontier.YataFrontierManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS133S1100000_7;
import kotlin.jvm.internal.ALambdaS943S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public final class YataBuilderManager {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r0v21, types: [X.0AvO] */
    /* JADX WARN: Type inference failed for: r3v3, types: [T, X.0E65] */
    public static C363330E6e LIZ(String bizCode, AbstractC352270Dkk abilityProvider, YataSliceRenderInfo yataSliceRenderInfo, C363220E5t c363220E5t, Function1 function1) {
        IDebugShoppingService iDebugShoppingServiceDebugShopping;
        final Function2 function2LJFF;
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        Intrinsics.checkNotNullParameter(abilityProvider, "abilityProvider");
        YataLoader.LIZ();
        C363330E6e c363330E6e = new C363330E6e(bizCode, abilityProvider, yataSliceRenderInfo, c363220E5t, new ALambdaS133S1100000_7(function1, (Function1<? super C363700E7p, Unit>) bizCode, (String) 18));
        YaTaInstance yaTaInstance = c363330E6e.LIZ;
        InterfaceC363500E6v interfaceC363500E6v = null;
        interfaceC363500E6v = null;
        interfaceC363500E6v = null;
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            new ALambdaS943S0100000_6(objectRef, (Ref.ObjectRef<C0E65>) 17);
            IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
            if (eCLocalService != null && (iDebugShoppingServiceDebugShopping = eCLocalService.debugShopping()) != null && (function2LJFF = iDebugShoppingServiceDebugShopping.LJFF()) != null) {
                ?? c0e65 = new C0E65(yaTaInstance, new InterfaceC282440AvP() { // from class: X.0AvO
                    @Override // X.InterfaceC282440AvP
                    public final void LIZ(String eventName, Map<String, ? extends Object> map) {
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        function2LJFF.invoke(eventName, map);
                    }
                });
                objectRef.element = c0e65;
                interfaceC363500E6v = c0e65;
            }
            yaTaInstance.LJII = interfaceC363500E6v;
        }
        if (yaTaInstance.LJIILL.LJ && (Intrinsics.areEqual(bizCode, "yata_buynow") || Intrinsics.areEqual(bizCode, "yata_skubuy"))) {
            C362120E1n c362120E1n = new C362120E1n();
            Map<String, YataFrontierManager> map = YataFrontierManager.LJ;
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            if (linkedHashMap.get(c362120E1n.LJ) == null) {
                map.put(c362120E1n.LJ, new YataFrontierManager(c362120E1n));
            }
            YataFrontierManager yataFrontierManager = (YataFrontierManager) linkedHashMap.get(c362120E1n.LJ);
            if (yataFrontierManager != null) {
                yataFrontierManager.LIZ();
            }
        }
        return c363330E6e;
    }
}
