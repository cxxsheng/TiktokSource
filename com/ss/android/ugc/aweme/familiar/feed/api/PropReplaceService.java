package com.ss.android.ugc.aweme.familiar.feed.api;

import android.view.View;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.common.PropReplaceServiceImpl;

/* loaded from: classes44.dex */
public final class PropReplaceService implements IPropReplaceService {
    public static final PropReplaceService INSTANCE = new PropReplaceService();
    public final /* synthetic */ IPropReplaceService $$delegate_0;

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPropReplaceService
    public boolean isExperimentEnable() {
        return this.$$delegate_0.isExperimentEnable();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPropReplaceService
    public String replace(String str) {
        return this.$$delegate_0.replace(str);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPropReplaceService
    public void replace(View view) {
        this.$$delegate_0.replace(view);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPropReplaceService
    public void replace(View view, int i) {
        this.$$delegate_0.replace(view, i);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPropReplaceService
    public void replace(View view, String str) {
        this.$$delegate_0.replace(view, str);
    }

    public PropReplaceService() {
        IPropReplaceService iPropReplaceServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPropReplaceService.class, false);
        if (serviceFromMap != null) {
            iPropReplaceServiceLIZ = (IPropReplaceService) serviceFromMap;
        } else {
            iPropReplaceServiceLIZ = PropReplaceServiceImpl.LIZ();
        }
        this.$$delegate_0 = iPropReplaceServiceLIZ;
    }
}
