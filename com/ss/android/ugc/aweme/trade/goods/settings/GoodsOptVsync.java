package com.ss.android.ugc.aweme.trade.goods.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("goods_detail_opt_vsync")
/* loaded from: classes.dex */
public final class GoodsOptVsync {

    @Group(isDefault = true, value = "对照组")
    public static final Map<String, Boolean> LIZ = MapsKt__MapsKt.emptyMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((GoodsOptVsync$value$2) new Function0<Map<String, ? extends Boolean>>() { // from class: com.ss.android.ugc.aweme.trade.goods.settings.GoodsOptVsync$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends Boolean> invoke() {
            Object objCreateFailure;
            try {
                ABManager aBManager = ABManager.getInstance();
                objCreateFailure = GoodsOptVsync.LIZ;
                Map map = (Map) aBManager.getValueSafely(true, "goods_detail_opt_vsync", 31744, Map.class, objCreateFailure);
                if (map != null) {
                    objCreateFailure = map;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.set1.GoodsOptVsync$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            return (Map) objCreateFailure;
        }
    });

    @JvmStatic
    public static final boolean LIZ(String str) {
        Map map;
        if ((str != null && str.length() == 0) || (map = (Map) LIZIZ.getValue()) == null) {
            return false;
        }
        return Intrinsics.areEqual(map.get(str), Boolean.TRUE);
    }
}
