package com.tt.miniapp.titlemenu.item;

import android.graphics.drawable.Drawable;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.collect.BdpCollectService;
import com.bytedance.bdp.serviceapi.hostimpl.collect.BdpCollectShowInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes4.dex */
public abstract class BaseFavoriteMenuItem extends MenuItemAdapter<BdpAppContext> {
    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "collect";
    }

    @Override // com.tt.miniapp.titlemenu.item.MenuItemAdapter, com.tt.miniapp.titlemenu.BdpMenuItem
    public boolean isInteractOperation() {
        return true;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public void onItemClick() {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.titlemenu.item.BaseFavoriteMenuItem.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ((FavoriteService) BaseFavoriteMenuItem.this.getAppContext().getService(FavoriteService.class)).onClickFavoriteAction(BaseFavoriteMenuItem.this.getAppContext().getCurrentActivity(), true);
            }
        });
        dismissMenuDialog();
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public boolean isItemVisible() {
        return ((FavoriteService) getAppContext().getService(FavoriteService.class)).isDisplayFavoriteEnter(true);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public Drawable getIcon() {
        Drawable drawable = ResUtils.getDrawable(R.drawable.__res_0x7f08467a);
        if (!((FavoriteService) getAppContext().getService(FavoriteService.class)).isFavoriteCurrentMiniApp()) {
            return ResUtils.getDrawable(R.drawable.__res_0x7f08466a);
        }
        return drawable;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public String getLabel() {
        BdpCollectShowInfo bdpCollectShowInfo = ((BdpCollectService) BdpManager.getInst().getService(BdpCollectService.class)).getBdpCollectShowInfo(this.applicationContext, false);
        String collectText = bdpCollectShowInfo.getCollectText();
        String removeCollectText = bdpCollectShowInfo.getRemoveCollectText();
        if (((FavoriteService) getAppContext().getService(FavoriteService.class)).isFavoriteCurrentMiniApp()) {
            return removeCollectText;
        }
        return collectText;
    }

    public BaseFavoriteMenuItem(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
