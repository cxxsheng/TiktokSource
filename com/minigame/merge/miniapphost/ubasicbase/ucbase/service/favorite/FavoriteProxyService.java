package com.minigame.merge.miniapphost.ubasicbase.ucbase.service.favorite;

import X.C0JB5;
import X.C491900JAr;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;

/* loaded from: classes4.dex */
public abstract class FavoriteProxyService extends ContextService<BdpAppContext> {
    public abstract void dismissFavoriteGuide();

    public abstract void dismissFavoriteGuide(int i);

    public abstract void showFavoriteGuide(C491900JAr c491900JAr, C0JB5 c0jb5);

    public FavoriteProxyService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
