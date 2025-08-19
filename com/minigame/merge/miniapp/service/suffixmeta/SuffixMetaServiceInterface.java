package com.minigame.merge.miniapp.service.suffixmeta;

import X.C0J1S;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaEntity;

/* loaded from: classes4.dex */
public abstract class SuffixMetaServiceInterface extends ContextService<BdpAppContext> {
    public abstract SuffixMetaEntity get();

    public abstract SuffixMetaEntity get(boolean z);

    public abstract SuffixMetaEntity getOrNull(boolean z);

    public abstract void getRemoteImmediately(C0J1S c0j1s);

    public abstract void removeLocalCache(SuffixMetaEntity.PROPERTY property, boolean z);

    public abstract void requestSuffixMeta();

    public abstract void subscribe(C0J1S c0j1s);

    public abstract void unsubscribe(C0J1S c0j1s);

    public SuffixMetaServiceInterface(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
