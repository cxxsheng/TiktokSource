package com.ss.android.ugc.aweme.miniapp_api.settings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("bdp_preload_miniapp_jsb_opt")
/* loaded from: classes.dex */
public final class PreloadMiniAppJSBOpt {

    @Group(isDefault = true, value = "未优化")
    public static final int DISABLE = 0;
    public static final PreloadMiniAppJSBOpt INSTANCE = new PreloadMiniAppJSBOpt();

    @Group("优化")
    public static final int OPT = 1;
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((PreloadMiniAppJSBOpt$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.miniapp_api.settings.PreloadMiniAppJSBOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "bdp_preload_miniapp_jsb_opt", 31744, 0));
        }
    });

    private final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }

    @JvmStatic
    public static final boolean opt() {
        if (INSTANCE.getValue() == OPT) {
            return true;
        }
        return false;
    }
}
