package com.bytedance.android.window.shop.home.tab.tabplugin;

import X.C612140Nsv;
import X.InterfaceC607970NmC;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class ECWindowJsbPlugin implements InterfaceC607970NmC {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 752));

    public abstract List<C612140Nsv> LIZIZ();

    public void LJ() {
    }

    public void LJFF() {
    }

    @Override // X.InterfaceC607970NmC
    public void LIZ() {
        for (C612140Nsv c612140Nsv : (List) this.a.getValue()) {
            ECLiveHybridUtil.unregisterJsEventSubscriber(c612140Nsv.LIZ, c612140Nsv.LIZIZ);
        }
        LJFF();
    }

    @Override // X.InterfaceC607970NmC
    public void LIZJ() {
        for (C612140Nsv c612140Nsv : (List) this.a.getValue()) {
            ECLiveHybridUtil.registerJsEventSubscriber(c612140Nsv.LIZ, c612140Nsv.LIZIZ);
        }
        LJ();
    }

    public static boolean LJI(String secAuthorId, JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        return LIZLLL("sec_author_id", secAuthorId, true, jsonObject);
    }

    public static boolean LIZLLL(String key, String expected, boolean z, JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(expected, "expected");
        String strOptString = jsonObject.optString(key, "");
        if (z && Intrinsics.areEqual(strOptString, "")) {
            return true;
        }
        return Intrinsics.areEqual(strOptString, expected);
    }
}
