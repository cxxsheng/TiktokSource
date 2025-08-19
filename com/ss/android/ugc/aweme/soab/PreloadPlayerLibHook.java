package com.ss.android.ugc.aweme.soab;

import X.C1774090w9s;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.video.simplayer.IPreloadPlayerLibHook;
import java.util.Set;

/* loaded from: classes21.dex */
public final class PreloadPlayerLibHook implements IPreloadPlayerLibHook {
    @Override // com.ss.android.ugc.aweme.video.simplayer.IPreloadPlayerLibHook
    public void afterLibLoad() {
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IPreloadPlayerLibHook
    public void beforeLibLoad() {
        Set<String> set = C1774090w9s.LIZ;
        C1774090w9s.LIZJ(AppContextManager.INSTANCE.getApplicationContext());
    }
}
