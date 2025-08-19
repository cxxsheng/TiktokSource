package com.bytedance.android.shopping.mall.homepage.opt;

import X.C0N86;
import X.InterfaceC583550Mnu;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;

/* loaded from: classes7.dex */
public final class MallDrainageOpt {
    public static final Lazy<ArrayList<String>> LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(308));
    public static String LJI;
    public final Map<String, Object> LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public MallDrainageOpt() {
        throw null;
    }

    public MallDrainageOpt(Map map) {
        Object obj;
        Map map2;
        this.LIZ = map;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(310));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(309));
        try {
            Object obj2 = map.get("mall_lynx_config");
            if ((obj2 instanceof Map) && (map2 = (Map) obj2) != null) {
                obj = map2.get("gyl_pin_to_top_native");
            } else {
                obj = null;
            }
            this.LIZIZ = obj instanceof String ? (String) obj : null;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.op.MallDrainageOpt", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LIZ(ECHybridListEngine eCHybridListEngine) {
        String str;
        if (this.LIZJ) {
            return;
        }
        this.LIZJ = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC583550Mnu interfaceC583550Mnu = (InterfaceC583550Mnu) eCHybridListEngine.getAbility(InterfaceC583550Mnu.class);
        if (interfaceC583550Mnu != null) {
            interfaceC583550Mnu.LIZIZ("favorite_section", 0, true, null);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        Object obj = this.LIZ.get("delivery_session_id");
        if ((obj instanceof String) && (str = (String) obj) != null && str.length() != 0) {
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("request_show_start_time", Long.valueOf(jCurrentTimeMillis)), TuplesKt.to("request_show_end_time", Long.valueOf(jCurrentTimeMillis2)));
            C0N86 c0n86 = (C0N86) this.LIZLLL.getValue();
            if (c0n86 != null) {
                c0n86.LIZIZ(str, mapMapOf, true);
            }
        }
    }
}
