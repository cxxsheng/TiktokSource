package com.minigame.merge.miniapp.business.ui;

import X.C0J9U;
import X.C472780IZd;
import X.C496360JRv;
import Y.ARunnableS10S0310000_11;
import android.app.Application;
import android.content.res.Resources;
import android.graphics.Rect;
import android.widget.ImageView;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.ResultCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.TitleBarService;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.minigame.merge.miniapp.business.ui.BdpTitleBarService;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class TitleBarServiceImpl extends TitleBarService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ui.TitleBarService
    public Rect getMenuButtonBoundingClientRect() throws Resources.NotFoundException {
        boolean zOptBoolean;
        ImageView gameCenter;
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        Resources resources = hostApplication.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f070783);
        int iLIZIZ = (int) C496360JRv.LIZIZ(32.0f);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.__res_0x7f07077d) * 2;
        AbsBdpTitleBar absGameTitleBar = ((BdpTitleBarService) getAppContext().getService(BdpTitleBarService.class)).getAbsGameTitleBar();
        int dimensionPixelSize3 = 0;
        if (absGameTitleBar != null) {
            dimensionPixelSize2 = absGameTitleBar.getCapsuleContainerHalfWidth() * 2;
            JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.MGL_BUGFIX_CONFIG.toString());
            if (jSONObjectLIZIZ != null) {
                zOptBoolean = jSONObjectLIZIZ.optBoolean("game_center_width_fix_disable", true);
            } else {
                zOptBoolean = true;
            }
            boolean gameCenterIconVisibility = absGameTitleBar.getGameCenterIconVisibility();
            if (!zOptBoolean ? gameCenterIconVisibility : !((gameCenter = absGameTitleBar.getGameCenter()) == null || gameCenter.getVisibility() != 0)) {
                dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.__res_0x7f070782) + absGameTitleBar.getSingleButtonWidth();
            }
        }
        int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.__res_0x7f070782);
        int iLJIIL = (C496360JRv.LJIIL(hostApplication, getAppContext().getAppInfo().isLandScape()) - dimensionPixelSize) + ((dimensionPixelSize - iLIZIZ) / 2);
        int i = iLIZIZ + iLJIIL;
        return new Rect(C496360JRv.LJIILLIIL((r1 - dimensionPixelSize2) - dimensionPixelSize3), C496360JRv.LJIILLIIL(iLJIIL), C496360JRv.LJIILLIIL(DevicesUtil.getScreenWidth(hostApplication) - dimensionPixelSize4), C496360JRv.LJIILLIIL(i));
    }

    public TitleBarServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ui.TitleBarService
    public void setMenuButtonVisibility(final boolean z) {
        C0J9U.LIZLLL(new Runnable() { // from class: X.0J5T
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0J5S state = ((BdpTitleBarService) this.b.getAppContext().getService(BdpTitleBarService.class)).getState();
                ((BdpTitleBarService) this.b.getAppContext().getService(BdpTitleBarService.class)).setState(new C0J5S(state.LIZ, z, state.LIZJ, state.LIZLLL));
            }
        }, true);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ui.TitleBarService
    public void showMorePanel(final ResultCallback resultCallback) {
        C0J9U.LIZLLL(new Runnable() { // from class: X.0J5U
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbsBdpTitleBar topTitleBar = ((BdpTitleBarService) this.b.getAppContext().getService(BdpTitleBarService.class)).getTopTitleBar();
                if (topTitleBar != null) {
                    topTitleBar.getMoreIcon().performClick();
                    resultCallback.onSucceed();
                } else {
                    resultCallback.onFailed(1, "Can't get title bar.");
                }
            }
        }, true);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ui.TitleBarService
    public void setRestartMenuVisibility(boolean z) {
        BdpPool.postMain(new ARunnableS10S0310000_11(this, ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getCurrentPageHideRestartMenuArrayMap(), getAppContext().getAppInfo(), z, 0));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ui.TitleBarService
    public void setShareMenuVisibility(boolean z) {
        BdpPool.postMain(new ARunnableS10S0310000_11(this, ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getCurrentPageHideShareMenuArrayMap(), getAppContext().getAppInfo(), z, 1));
    }
}
