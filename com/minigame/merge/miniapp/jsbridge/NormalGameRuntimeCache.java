package com.minigame.merge.miniapp.jsbridge;

import X.C472410IXs;
import X.C473130IaC;
import android.app.Application;
import android.content.Context;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS163S0110000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public final class NormalGameRuntimeCache {
    public static TMGRuntime LIZJ;
    public static final NormalGameRuntimeCache LIZ = new NormalGameRuntimeCache();
    public static final String[] LIZIZ = {"wasmcode/", "wasmcode-android/", "data-package/"};
    public static final Object LIZLLL = new Object();
    public static final AtomicBoolean LJ = new AtomicBoolean(false);
    public static boolean LJFF = true;
    public static boolean LJI = true;
    public static final Object LJII = new Object();
    public static final LinkedHashMap<String, TMGRuntime> LJIIIIZZ = new LinkedHashMap<>(0, 0.75f, true);
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(337));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(334));
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(335));
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(336));
    public static final Object LJIILIIL = new Object();

    public final int LIZLLL() {
        int size;
        LinkedHashMap<String, TMGRuntime> linkedHashMap = LJIIIIZZ;
        synchronized (linkedHashMap) {
            size = linkedHashMap.size();
        }
        return size;
    }

    public final TMGRuntime LIZIZ(BaseBundleModel baseBundleModel) {
        BdpLogger.i("NormalGameRuntimeCache", "#createIdleJsc");
        Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (baseBundleModel == null) {
            MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            miniAppBaseBundleManager.getClass();
            baseBundleModel = MiniAppBaseBundleManager.LIZJ(context, false);
        }
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return LIZJ(context, baseBundleModel, GameEngineType.LYNX_KRYPTON, false);
    }

    public final TMGRuntime LJII(BaseBundleModel baseBundleModel) {
        BdpLogger.i("NormalGameRuntimeCache", "#takeIdleJsRuntime");
        synchronized (LIZLLL) {
            TMGRuntime tMGRuntime = LIZJ;
            if (tMGRuntime != null && baseBundleModel != null && !LIZ.LIZ(tMGRuntime, baseBundleModel)) {
                tMGRuntime.release();
                LIZJ = null;
                return null;
            }
            LIZJ = null;
            return tMGRuntime;
        }
    }

    public final boolean LJ(SchemaInfo schemaInfo) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        if (LIZJ != null) {
            return true;
        }
        LinkedHashMap<String, TMGRuntime> linkedHashMap = LJIIIIZZ;
        synchronized (linkedHashMap) {
            Iterator<Map.Entry<String, TMGRuntime>> it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                String key = it.next().getKey();
                Intrinsics.checkNotNullExpressionValue(key, "entry.next().key");
                String str = key;
                if (StringsKt__StringsJVMKt.startsWith$default(str, schemaInfo.getAppId(), false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(str, schemaInfo.getVersionType().name(), false, 2, null)) {
                    return true;
                }
            }
            return false;
        }
    }

    public final void LJI(SchemaInfo schemaInfo) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#preloadPackage (start) schema=");
        sb.append(schemaInfo);
        BdpLogger.i("NormalGameRuntimeCache", StringBuilderCache.release(sb));
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        chainCreate.lock(LJIILIIL);
        Chain map = chainCreate.join(new ALambdaS948S0100000_11(schemaInfo, 422)).asList(AFLambdaS424S0000000_11.get$arr$(155)).eachJoin(new ALambdaS948S0100000_11(schemaInfo, 423)).map(AFLambdaS424S0000000_11.get$arr$(156));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(157);
        map.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hp1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).start();
    }

    public final boolean LIZ(TMGRuntime tMGRuntime, BaseBundleModel baseBundleModel) {
        return Intrinsics.areEqual(C473130IaC.LIZ(tMGRuntime.baseBundle), C473130IaC.LIZ(baseBundleModel));
    }

    public final void LJFF(BaseBundleModel baseBundleModel, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#preloadIdleJsc jsc start hasTakeRuntime:");
        AtomicBoolean atomicBoolean = LJ;
        sb.append(atomicBoolean.get());
        BdpLogger.i("NormalGameRuntimeCache", StringBuilderCache.release(sb));
        if (atomicBoolean.get()) {
            return;
        }
        synchronized (LIZLLL) {
            TMGRuntime tMGRuntime = LIZJ;
            if (tMGRuntime != null) {
                if (baseBundleModel == null || LIZ.LIZ(tMGRuntime, baseBundleModel)) {
                    return;
                }
            } else {
                tMGRuntime = null;
            }
            LIZJ = LIZ.LIZIZ(baseBundleModel);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#preloadIdleJsc (suc) jsc=");
            sb2.append(LIZJ);
            BdpLogger.i("NormalGameRuntimeCache", StringBuilderCache.release(sb2));
            if (tMGRuntime != null) {
                tMGRuntime.release();
            }
        }
    }

    @JvmStatic
    public static final TMGRuntime LIZJ(Context context, BaseBundleModel baseBundleModel, GameEngineType gameEngineType, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createRuntime bundleVersion:");
        sb.append(C473130IaC.LIZ(baseBundleModel));
        BdpLogger.i("NormalGameRuntimeCache", StringBuilderCache.release(sb));
        Lazy<Boolean> lazy = TMGRuntime.LJJIJ;
        TMGRuntime tMGRuntimeLIZ = C472410IXs.LIZ(context, baseBundleModel, gameEngineType, z, false, false, LiveAudienceAvatarConfig.DEFAULT);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        chainCreate.join(new ALambdaS948S0100000_11(tMGRuntimeLIZ, 418)).map(new ALambdaS163S0110000_11(tMGRuntimeLIZ, false, 5)).certain(new ALambdaS998S0100000_11(tMGRuntimeLIZ, 36)).start();
        return tMGRuntimeLIZ;
    }
}
