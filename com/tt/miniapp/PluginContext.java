package com.tt.miniapp;

import X.C0IX7;
import X.C471770IVg;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.proto.plugin.PackageInfo;
import com.bytedance.unisus.uniservice.plugin.PluginGroup;
import com.bytedance.unisus.uniservice.plugin.PluginInfo;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS473S0000000_11;
import kotlin.jvm.internal.ALambdaS197S1200000_11;
import kotlin.jvm.internal.ALambdaS62S1000000_11;
import kotlin.jvm.internal.ALambdaS85S2100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final class PluginContext {
    public static final Companion Companion = new Companion();
    public final Map<String, PackageInfo> allPluginIds;
    public Function0<String> curUniqueId;
    public final ConcurrentHashMap<String, C0IX7> fileLoadInfo;
    public final PluginGroup pluginGroup;
    public final ConcurrentHashMap<String, C0IX7> uniqueIdFirstReadXPluginFile;

    public static final class Companion {
    }

    public final Chain<Throwable> waitServiceFileReady(String xPluginId) {
        Intrinsics.checkNotNullParameter(xPluginId, "xPluginId");
        return Chain.Companion.create().map(new ALambdaS85S2100000_11(this, xPluginId, "service.js", 14)).certain(AFLambdaS473S0000000_11.get$arr$(17));
    }

    public final Chain<AppConfig> loadXPluginConfig(String xPluginId, AbsentValue<AppConfig> absentValue) {
        Intrinsics.checkNotNullParameter(xPluginId, "xPluginId");
        Intrinsics.checkNotNullParameter(absentValue, "absentValue");
        return Chain.Companion.create().joinIfAbsent(absentValue, new ALambdaS85S2100000_11(this, xPluginId, "plugin.config.json", 13));
    }

    public final Chain<byte[][]> loadXPluginFileData(final String xPluginId, final C471770IVg[] files) {
        Intrinsics.checkNotNullParameter(xPluginId, "xPluginId");
        Intrinsics.checkNotNullParameter(files, "files");
        final PackageInfo packageInfo = this.allPluginIds.get(xPluginId);
        if (packageInfo == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadXPluginFileData meta not exist xPluginId:");
            sb.append(xPluginId);
            BdpLogger.e("PluginContext", StringBuilderCache.release(sb));
            return Chain.Companion.create(new ALambdaS62S1000000_11(xPluginId, 6));
        }
        final boolean zIsXPluginPkgExist = PluginManager.isXPluginPkgExist(packageInfo);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Chain<Object> chainCreate = Chain.Companion.create();
        if (!zIsXPluginPkgExist) {
            chainCreate.postOnIO();
        } else {
            chainCreate.postOnCPU();
        }
        return chainCreate.map(new Function2<Flow, Object, byte[][]>() { // from class: com.tt.miniapp.PluginContext.loadXPluginFileData.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Removed duplicated region for block: B:45:0x0115 A[DONT_GENERATE, FINALLY_INSNS] */
            /* JADX WARN: Type inference failed for: r11v5, types: [T, com.bytedance.unisus.uniservice.plugin.PluginInfo] */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ byte[][] invoke(com.bytedance.bdp.appbase.chain.Flow r15, java.lang.Object r16) {
                /*
                    Method dump skipped, instructions count: 332
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.PluginContext.AnonymousClass3.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }).certain(new ALambdaS197S1200000_11(objectRef, (Ref.ObjectRef<PluginInfo>) xPluginId, (String) files, (C471770IVg[]) 1));
    }

    public PluginContext(String appId, PackageInfo[] plugins, Map<String, PackageInfo> allPluginIds) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(plugins, "plugins");
        Intrinsics.checkNotNullParameter(allPluginIds, "allPluginIds");
        this.allPluginIds = allPluginIds;
        this.pluginGroup = new PluginGroup(appId, plugins);
        this.fileLoadInfo = new ConcurrentHashMap<>();
        this.uniqueIdFirstReadXPluginFile = new ConcurrentHashMap<>();
    }
}
