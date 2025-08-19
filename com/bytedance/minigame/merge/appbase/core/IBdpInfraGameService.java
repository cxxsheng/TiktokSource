package com.bytedance.minigame.merge.appbase.core;

import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes4.dex */
public interface IBdpInfraGameService extends IBdpService {
    int getEngineCode();

    int getMiniGameType(boolean z, String str, MetaInfo metaInfo);

    int getTechType(SchemaInfo schemaInfo);
}
