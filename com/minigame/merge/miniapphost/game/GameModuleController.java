package com.minigame.merge.miniapphost.game;

import X.C0J2S;
import X.C484670Iso;
import X.C485530IuC;
import X.InterfaceC1793130wea;
import X.InterfaceC1793660wfR;
import X.InterfaceC487020Iwb;
import X.InterfaceC489530J1o;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.approute.contextservice.entity.NavigateToMiniAppEntity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public class GameModuleController extends IGameModuleManagerService {
    public volatile IGameModuleManagerService a;

    public boolean isGameModuleReady() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public InterfaceC1793130wea getGameRecordManager() {
        if (this.a == null) {
            return null;
        }
        return this.a.getGameRecordManager();
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public InterfaceC1793660wfR getPreEditManager() {
        if (this.a == null) {
            return null;
        }
        return this.a.getPreEditManager();
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public void onHide() {
        if (this.a == null) {
            return;
        }
        this.a.onHide();
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public void onShow() {
        if (this.a == null) {
            return;
        }
        this.a.onShow();
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public AppBaseModule[] getDependAppBaseModule() {
        if (this.a == null) {
            tryInit(getAppContext());
            if (this.a == null) {
                return null;
            }
        }
        return this.a.getDependAppBaseModule();
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public String getMarkConfig() {
        String markConfig;
        if (this.a == null || (markConfig = this.a.getMarkConfig()) == null) {
            return "";
        }
        return markConfig;
    }

    public GameModuleController(C484670Iso c484670Iso) {
        super(c484670Iso);
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public void coverByTransparentActivity(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.coverByTransparentActivity(z);
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public void handleHostClientLoginResult(InterfaceC487020Iwb interfaceC487020Iwb) {
        if (this.a == null) {
            return;
        }
        this.a.handleHostClientLoginResult(interfaceC487020Iwb);
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public void onGameInstall(JSONArray jSONArray) {
        if (this.a == null) {
            return;
        }
        this.a.onGameInstall(jSONArray);
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public void onPayStateChanged(String str) {
        if (this.a == null) {
            return;
        }
        this.a.onPayStateChanged(str);
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public C485530IuC callMGNavTo(NavigateToMiniAppEntity navigateToMiniAppEntity) {
        if (this.a == null) {
            return new C485530IuC(false, "getImpl() fail");
        }
        return this.a.callMGNavTo(navigateToMiniAppEntity);
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public void initServiceMap(BdpAppContext bdpAppContext) {
        if (this.a == null) {
            tryInit(getAppContext());
            if (this.a == null) {
                return;
            }
        }
        this.a.initServiceMap(bdpAppContext);
    }

    public synchronized void tryInit(C484670Iso c484670Iso) {
        if (this.a == null) {
            try {
                this.a = (IGameModuleManagerService) C0J2S.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.minigame.merge.miniapp.GameModuleManagerServiceImpl"), IGameModuleManagerService.class, C484670Iso.class, c484670Iso);
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.gam.gam157", "trin", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                BdpLogger.logOrThrow("GameModuleController", e);
            }
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void stateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onShow();
        } else {
            if (event != Lifecycle.Event.ON_STOP) {
                return;
            }
            onHide();
        }
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public InterfaceC489530J1o getGameActivity(FragmentActivity fragmentActivity, String str, boolean z) {
        if (this.a == null) {
            return null;
        }
        return this.a.getGameActivity(fragmentActivity, str, z);
    }
}
