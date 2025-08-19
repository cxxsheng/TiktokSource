package com.ss.android.ugc.aweme.live.dsl;

import X.C2320431FlW;
import X.C2340401Gcd;
import com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.local_life_template_api.IGXEngineRegisterCenter;
import com.ss.android.ugc.aweme.local_life_template_api.IGXEngineTemplateEngine;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LiveLifeEngineHelper {
    public IGXEngineTemplateEngine LIZ;
    public IGXEngineRegisterCenter LIZIZ;

    public final void LIZJ() {
        if (this.LIZ == null) {
            C2320431FlW c2320431FlWLIZIZ = Hive.INSTANCE.loadService(IGXEngineTemplateEngine.class).LIZIZ(true);
            c2320431FlWLIZIZ.addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.1Flx
                @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
                public final void onSuccess(Object obj, String str) {
                    this.LIZ.LIZ = (IGXEngineTemplateEngine) obj;
                }
            });
            c2320431FlWLIZIZ.LIZJ();
        }
    }

    public final void LIZ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        final ALambdaS575S0200000_50 aLambdaS575S0200000_50 = new ALambdaS575S0200000_50(this, (LiveLifeEngineHelper) block, (Function0<Unit>) 39);
        ALog.i("DslContainerPluginChecker", "检查插件加载");
        PluginLoadTask plugin = Hive.INSTANCE.getPlugin("m.l.plugin.life_live_dsl");
        plugin.LIZ();
        plugin.LIZIZ(true);
        plugin.addOnSuccess(new PluginLoadSuccessCallback() { // from class: X.11Kl
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback
            public final void onSuccess(String str) {
                ALog.i("DslContainerPluginChecker", "插件加载成功");
                aLambdaS575S0200000_50.invoke();
            }
        }).addOnFail(new PluginLoadFailCallback() { // from class: X.11Kk
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final /* synthetic */ void onInternalFail(String str, Integer num, Throwable th) {
                PluginLoadFailCallback.CC.$default$onInternalFail(this, str, num, th);
            }

            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final void onFail(String str, int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("插件加载失败 ");
                sb.append(i);
                sb.append("  ");
                sb.append(str);
                ALog.i("DslContainerPluginChecker", StringBuilderCache.release(sb));
            }
        }).requireByUser("life_live_dsl_plugin");
    }

    public static boolean LIZIZ(int i) {
        Hive.INSTANCE.getClass();
        if (Hive.LIZJ("m.l.plugin.life_live_dsl")) {
            return true;
        }
        ALog.i("LiveLocalLifeDSLEngine", "尚未成功加载插件");
        C2340401Gcd.LIZ("live_life_dsl_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", "-90"), TuplesKt.to(MiPushCommandMessage.KEY_REASON, "plugin_not_ready"), TuplesKt.to("source_tyoe", String.valueOf(i))), true);
        return false;
    }
}
