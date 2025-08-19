package com.bytedance.bdp.app.miniapp.pkg.plugin;

import X.InterfaceC471810IVk;
import android.content.Context;
import com.bytedance.bdp.app.miniapp.pkg.app.PkgFileData;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.AppPluginPreloadHandler$preloadUpdate$stateListener$1;
import com.tt.miniapp.AppPluginPreloadHandler$silenceUpdate$stateListener$1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS109S1300000_11;
import kotlin.jvm.internal.ALambdaS142S1000000_11;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS48S1400000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PluginSources {
    public static final PluginSources LIZ = new PluginSources();
    public static final Object LIZIZ = new Object();
    public static final ConcurrentHashMap<String, PluginFileDao> LIZJ = new ConcurrentHashMap<>();

    @JvmStatic
    public static final Map<String, PluginFileDao> getAllCachedPluginFileDao() {
        HashMap map;
        ConcurrentHashMap<String, PluginFileDao> concurrentHashMap = LIZJ;
        synchronized (concurrentHashMap) {
            map = new HashMap(concurrentHashMap);
        }
        return map;
    }

    @JvmStatic
    public static final PluginFileDao getFileDao(String pluginName) {
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        return LIZJ.get(pluginName);
    }

    @JvmStatic
    public static final Chain<PkgFileData> LIZIZ(PluginFileDao fileDao, String pageUrl) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        return Chain.Companion.create().join(new ALambdaS230S1100000_11(pageUrl, fileDao, 44));
    }

    @JvmStatic
    public static final Chain<List<PkgFileData>> LIZ(PluginFileDao fileDao, String startPageUrl) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(startPageUrl, "startPageUrl");
        if (PluginFileManager.getPluginName(startPageUrl) == null) {
            Chain.Companion companion = Chain.Companion;
            List listEmptyList = Collections.emptyList();
            Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList<PkgFileData>()");
            return companion.simple(listEmptyList);
        }
        return fileDao.loadAppConfig().join(new ALambdaS230S1100000_11(startPageUrl, fileDao, 42));
    }

    @JvmStatic
    public static final void LJFF(Context context, AppPluginPreloadHandler$silenceUpdate$stateListener$1 appPluginPreloadHandler$silenceUpdate$stateListener$1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        chainCreate.map(AFLambdaS424S0000000_11.get$arr$(59)).asList(AFLambdaS424S0000000_11.get$arr$(60)).eachJoin(new ALambdaS587S0200000_11(context, appPluginPreloadHandler$silenceUpdate$stateListener$1, 55)).start();
    }

    @JvmStatic
    public static final Chain<List<PkgFileData>> LIZJ(PluginFileDao fileDao, String startPageUrl) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(startPageUrl, "startPageUrl");
        if (PluginFileManager.getPluginName(startPageUrl) == null) {
            return Chain.Companion.simple(new ArrayList());
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnOWN();
        return chainCreate.asMulti().appendJoin(new ALambdaS230S1100000_11(fileDao, startPageUrl, 45)).appendJoin(new ALambdaS230S1100000_11(fileDao, startPageUrl, 46)).combine(AFLambdaS424S0000000_11.get$arr$(58));
    }

    @JvmStatic
    public static final Chain<PluginFileDao> loadFileDaoAndCached(Context context, String pluginName, TriggerType triggerType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        PluginFileDao pluginFileDao = LIZJ.get(pluginName);
        if (pluginFileDao != null) {
            return Chain.Companion.simple(pluginFileDao);
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.lock(pluginName);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get plugin:");
        sb.append(pluginName);
        sb.append(" locked");
        chainCreate.trace(StringBuilderCache.release(sb));
        Chain<N> map = chainCreate.map(new ALambdaS142S1000000_11(pluginName, 16));
        map.postOnOWN();
        Chain chainNullJoin = map.nullJoin(new ALambdaS180S1200000_11(pluginName, context, triggerType, 22));
        chainNullJoin.trace("check file dao if not exist, request from net");
        Chain<PluginFileDao> chainNullJoin2 = chainNullJoin.nullJoin(new ALambdaS180S1200000_11(context, pluginName, triggerType, 23));
        chainNullJoin2.unlock(pluginName);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("get plugin:");
        sb2.append(pluginName);
        sb2.append(" unlocked");
        chainNullJoin2.trace(StringBuilderCache.release(sb2));
        return chainNullJoin2;
    }

    @JvmStatic
    public static final void LIZLLL(Context context, String pluginName, SchemaInfo schemaInfo, TriggerType triggerType, AppPluginPreloadHandler$preloadUpdate$stateListener$1 appPluginPreloadHandler$preloadUpdate$stateListener$1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        LIZ.getClass();
        LJ(context, pluginName, schemaInfo, triggerType, appPluginPreloadHandler$preloadUpdate$stateListener$1).start();
    }

    public static Chain LJ(Context context, String str, SchemaInfo schemaInfo, TriggerType triggerType, InterfaceC471810IVk interfaceC471810IVk) {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO(0L);
        Chain map = chainCreate.join(new ALambdaS109S1300000_11(interfaceC471810IVk, str, context, triggerType, 5)).map(new ALambdaS48S1400000_11(context, interfaceC471810IVk, str, schemaInfo, triggerType, 1)).join(new ALambdaS230S1100000_11(str, context, 48)).map(new ALambdaS180S1200000_11(interfaceC471810IVk, str, schemaInfo, 25));
        final ALambdaS230S1100000_11 aLambdaS230S1100000_11 = new ALambdaS230S1100000_11(interfaceC471810IVk, str, 49);
        return map.catchJava(Throwable.class, new ICnCall() { // from class: X.0HoI
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aLambdaS230S1100000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }
}
