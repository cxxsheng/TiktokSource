package com.bytedance.locallife.live.dsl;

import X.C2340411Gce;
import X.InterfaceC2320731Fm0;
import com.alibaba.gaiax.api.IGXRegisterCenter;
import com.alibaba.gaiax.api.IGXTemplateEngine;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS462S0000000_48;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LiveLifeEngineHelper {
    public IGXTemplateEngine LIZ;
    public IGXRegisterCenter LIZIZ;

    public final void LIZ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ALambdaS575S0200000_50 aLambdaS575S0200000_50 = new ALambdaS575S0200000_50(this, (LiveLifeEngineHelper) block, (Function0<Unit>) 22);
        LiveLifeSaaSUtil.LJ().i("DslContainerPluginChecker", "检查插件加载");
        ((InterfaceC2320731Fm0) LiveLifeSaaSUtil.LJIILJJIL.getValue()).LJ(new ALambdaS879S0100000_48(aLambdaS575S0200000_50, (Function0<Unit>) 25), AFLambdaS462S0000000_48.get$arr$(1));
    }

    public static boolean LIZIZ(int i) {
        if (((InterfaceC2320731Fm0) LiveLifeSaaSUtil.LJIILJJIL.getValue()).LIZ()) {
            return true;
        }
        LiveLifeSaaSUtil.LJ().i("LiveLocalLifeDSLEngine", "尚未成功加载插件");
        C2340411Gce.LIZ("live_life_dsl_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", "-90"), TuplesKt.to(MiPushCommandMessage.KEY_REASON, "plugin_not_ready"), TuplesKt.to("source_tyoe", String.valueOf(i))), true);
        return false;
    }
}
