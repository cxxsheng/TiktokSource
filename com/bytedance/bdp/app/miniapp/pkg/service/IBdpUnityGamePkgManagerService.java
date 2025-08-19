package com.bytedance.bdp.app.miniapp.pkg.service;

import X.C472360IXn;
import android.content.Context;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public interface IBdpUnityGamePkgManagerService extends IBdpService {
    Chain<MiniAppFileDao> refresh(Context context, SchemaInfo schemaInfo, boolean z, TriggerType triggerType, MiniAppMetaInfo miniAppMetaInfo, Function0<Unit> function0, Function0<Unit> function02);

    void startSilenceUpdateUcGame(Context context, List<C472360IXn> list, ExtraParams extraParams, PreloadTask.PreloadStateListener preloadStateListener);
}
