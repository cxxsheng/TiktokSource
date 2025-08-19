package com.bytedance.minigame;

import X.C472360IXn;
import android.content.Context;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask;
import com.bytedance.bdp.app.miniapp.pkg.service.IBdpUnityGamePkgManagerService;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.minigame.preload.UnityGamePackageRefresher;
import com.bytedance.minigame.preload.UnityGamePreloadManager;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpUnityGamePkgManagerService implements IBdpUnityGamePkgManagerService {
    @Override // com.bytedance.bdp.app.miniapp.pkg.service.IBdpUnityGamePkgManagerService
    public void startSilenceUpdateUcGame(Context context, List<C472360IXn> list, ExtraParams extraParams, PreloadTask.PreloadStateListener preloadStateListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        UnityGamePreloadManager.startSilenceUpdateUcGame(context, list, extraParams, preloadStateListener);
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.service.IBdpUnityGamePkgManagerService
    public Chain<MiniAppFileDao> refresh(Context context, SchemaInfo schema, boolean z, TriggerType triggerType, MiniAppMetaInfo miniAppMetaInfo, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        return UnityGamePackageRefresher.INSTANCE.refresh(context, schema, z, triggerType, miniAppMetaInfo, function0, function02);
    }
}
