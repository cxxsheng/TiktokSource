package com.minigame.merge.miniapphost.game;

import X.C484670Iso;
import X.C485530IuC;
import X.InterfaceC1793130wea;
import X.InterfaceC1793660wfR;
import X.InterfaceC487020Iwb;
import X.InterfaceC489530J1o;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.minigame.merge.appbase.approute.contextservice.entity.NavigateToMiniAppEntity;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public abstract class IGameModuleManagerService extends ContextService<C484670Iso> {
    public abstract C485530IuC callMGNavTo(NavigateToMiniAppEntity navigateToMiniAppEntity);

    public abstract void coverByTransparentActivity(boolean z);

    public abstract AppBaseModule[] getDependAppBaseModule();

    public abstract InterfaceC489530J1o getGameActivity(FragmentActivity fragmentActivity, String str, boolean z);

    public abstract InterfaceC1793130wea getGameRecordManager();

    public abstract String getMarkConfig();

    public abstract InterfaceC1793660wfR getPreEditManager();

    public abstract void handleHostClientLoginResult(InterfaceC487020Iwb interfaceC487020Iwb);

    public abstract void initServiceMap(BdpAppContext bdpAppContext);

    public abstract void onGameInstall(JSONArray jSONArray);

    public abstract void onHide();

    public abstract void onPayStateChanged(String str);

    public abstract void onShow();

    public IGameModuleManagerService(C484670Iso c484670Iso) {
        super(c484670Iso);
    }
}
