package com.minigame.merge.miniapphost.ubasicbase.ucbase.service.favorite;

import X.C0JB5;
import X.C491900JAr;
import android.app.Activity;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget;
import com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.ServiceCallback;

/* loaded from: classes4.dex */
public class FavoriteProxyServiceImpl extends FavoriteProxyService {
    public final UCFavoriteGuideWidget a;

    @Override // com.minigame.merge.miniapphost.ubasicbase.ucbase.service.favorite.FavoriteProxyService
    public void dismissFavoriteGuide() {
        dismissFavoriteGuide(0);
    }

    public FavoriteProxyServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.a = new UCFavoriteGuideWidget(bdpAppContext);
    }

    @Override // com.minigame.merge.miniapphost.ubasicbase.ucbase.service.favorite.FavoriteProxyService
    public void dismissFavoriteGuide(int i) {
        this.a.dismissFavoriteGuide(i);
    }

    @Override // com.minigame.merge.miniapphost.ubasicbase.ucbase.service.favorite.FavoriteProxyService
    public void showFavoriteGuide(C491900JAr c491900JAr, C0JB5 c0jb5) {
        this.a.registerCallback(new FavoriteGuideWidget.Callback() { // from class: X.0JAs
            @Override // com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget.Callback
            public final boolean isGame() {
                return true;
            }

            @Override // com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget.Callback
            public final Activity getActivity() {
                return this.LIZ.getAppContext().getCurrentActivity();
            }
        });
        this.a.show(c491900JAr, new ServiceCallback() { // from class: X.0JB2
            @Override // com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.ServiceCallback
            public final void callBack(SandboxJsonObject sandboxJsonObject) {
                if (sandboxJsonObject.getBoolean("isFavorited", false)) {
                    throw null;
                }
                throw null;
            }
        });
    }
}
