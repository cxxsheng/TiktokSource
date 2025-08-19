package com.bytedance.bdp.app.miniapp.pkg.plugin;

import android.content.Context;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS197S1200000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PluginMetaLoader {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Chain LIZIZ(PluginMetaInfo pluginMetaInfo, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pluginMetaInfo, "pluginMetaInfo");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnAsync();
        return chainCreate.map(new ALambdaS587S0200000_11(pluginMetaInfo, context, 54));
    }

    @JvmStatic
    public static final Chain<PluginMetaInfo> LIZ(Context context, String pluginId, TriggerType triggerType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        if (pluginId.length() == 0) {
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.trace("pluginId is null");
            return chainCreate.map(AFLambdaS424S0000000_11.get$arr$(55));
        }
        Chain<Object> chainCreate2 = Chain.Companion.create();
        chainCreate2.trace("start request plugin meta");
        Chain chainFoldJoin = chainCreate2.map(new ALambdaS948S0100000_11(context, 122)).foldJoin(0, new ALambdaS197S1200000_11(context, pluginId, triggerType, 0));
        chainFoldJoin.trace("handle plugin meta result");
        return chainFoldJoin.map(new ALambdaS180S1200000_11(context, pluginId, triggerType, 21)).join(new ALambdaS948S0100000_11(context, 123));
    }
}
