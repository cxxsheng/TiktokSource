package com.bytedance.minigame.preload;

import X.C472290IXg;
import X.C472300IXh;
import android.content.Context;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngine;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS172S0400000_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final class UnityGamePackageRefresher {
    public static final UnityGamePackageRefresher INSTANCE = new UnityGamePackageRefresher();
    public static final List<IUcPackageRefresher> refreshers;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(UnityWebGlPackageRefresher.INSTANCE);
        arrayList.add(UnityNativePackageRefresher.INSTANCE);
        refreshers = arrayList;
    }

    public final Chain<Unit> switchEngineType(MiniAppFileDao miniAppFileDao, Function0<Unit> function0, Function0<Unit> function02) {
        IBdpScGameService iBdpScGameService;
        C472300IXh c472300IXhLIZIZ = C472290IXg.LIZIZ(miniAppFileDao);
        Chain<Unit> chainNeed = need(miniAppFileDao, c472300IXhLIZIZ, function0, function02);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchEngineType gameEngine: ");
        sb.append(c472300IXhLIZIZ.LIZIZ);
        sb.append(" gameEngineVersion: ");
        sb.append(c472300IXhLIZIZ.LIZJ);
        BdpLogger.i("UnityGamePackageRefresher", StringBuilderCache.release(sb));
        if (c472300IXhLIZIZ.LIZIZ == GameEngine.UnityWebGL && (iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)) != null && iBdpScGameService.enablePreloadBlock()) {
            return chainNeed;
        }
        chainNeed.start();
        return Chain.Companion.simple(null);
    }

    public final Chain<Unit> need(MiniAppFileDao fileDao, C472300IXh gameEngineInfo, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(gameEngineInfo, "gameEngineInfo");
        for (IUcPackageRefresher iUcPackageRefresher : refreshers) {
            if (iUcPackageRefresher.need(fileDao, gameEngineInfo)) {
                return iUcPackageRefresher.refresh(fileDao, gameEngineInfo, function0, function02);
            }
        }
        return Chain.Companion.simple(null);
    }

    public final Chain<MiniAppFileDao> refresh(Context context, SchemaInfo schema, boolean z, TriggerType triggerType, MiniAppMetaInfo miniAppMetaInfo, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        Chain map = chainCreate.join(new ALambdaS172S0400000_11(miniAppMetaInfo, context, schema, triggerType, 23)).map(new ALambdaS331S0300000_11(context, (Context) schema, (SchemaInfo) objectRef, (Ref.ObjectRef<MiniAppFileDao>) 141));
        map.trace("preload download packages");
        map.postOnIO();
        return map.join(new ALambdaS587S0200000_11(function0, function02, (Function0<Unit>) 141)).map(new ALambdaS948S0100000_11(objectRef, (Ref.ObjectRef<MiniAppFileDao>) 304));
    }
}
