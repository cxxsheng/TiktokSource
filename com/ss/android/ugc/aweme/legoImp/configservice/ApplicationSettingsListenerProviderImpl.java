package com.ss.android.ugc.aweme.legoImp.configservice;

import X.C14YV;
import X.C20298614Nx;
import X.C20298714Ny;
import Y.ACallableS219S0000000_19;
import bolts.Task;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.experiment.LiveInitOptNewAB;
import com.ss.android.ugc.aweme.global.config.settings.pojo.IESSettingsProxy;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.service.IApplicationSettingsListenerProviderService;
import com.ss.android.ugc.aweme.services.AwemeSettingsMainServiceAwemeSettingsMainServiceImpl;
import com.ss.android.ugc.aweme.setting.model.AwemeSettings;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes37.dex */
public class ApplicationSettingsListenerProviderImpl implements IApplicationSettingsListenerProviderService {
    public static volatile ApplicationSettingsListenerProviderImpl LIZ;

    public static ApplicationSettingsListenerProviderImpl LJ() {
        if (LIZ == null) {
            synchronized (ApplicationSettingsListenerProviderImpl.class) {
                if (LIZ == null) {
                    LIZ = new ApplicationSettingsListenerProviderImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IApplicationSettingsListenerProviderService
    public final void LIZ() {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.14Nx] */
    @Override // com.ss.android.ugc.aweme.service.IApplicationSettingsListenerProviderService
    public final C20298614Nx LIZIZ() {
        return new C20298714Ny() { // from class: X.14Nx
            @Override // X.C20298714Ny, com.ss.android.ugc.aweme.setting.SettingManager.SetSettingCallback
            public final void setServerSetting(AwemeSettings awemeSettings) {
                C1295040jhD c1295040jhDLLJJJJ;
                super.setServerSetting(awemeSettings);
                AwemeSettingsMainServiceAwemeSettingsMainServiceImpl.createAwemeSettingsMainServicebyMonsterPlugin(false).updateFlowDataSettings(awemeSettings);
                if (LiveOuterService.LLLLLLIL().LJJIZ()) {
                    c1295040jhDLLJJJJ = LiveOuterService.LLLLLLIL().LJLJJLL();
                } else if (LiveInitOptNewAB.LIZLLL()) {
                    c1295040jhDLLJJJJ = LiveOuterService.LLLLLLIL().LLLLLIL().LIZ();
                } else {
                    c1295040jhDLLJJJJ = LiveOuterService.LLLLLLIL().LLJJJJ();
                }
                if (c1295040jhDLLJJJJ != null) {
                    awemeSettings.getClass();
                    if (SettingsManager.getInstance().getBooleanValue("can_be_live_podcast", false)) {
                        C2322291FoW.LIZ.getClass();
                        C2322291FoW.LIZIZ = true;
                    }
                }
                LiveOuterService.LLLLLLIL().LJJJJLI();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IApplicationSettingsListenerProviderService
    public final List<C14YV> LIZJ() {
        return new ArrayList<C14YV>() { // from class: com.ss.android.ugc.aweme.legoImp.configservice.ApplicationSettingsListenerProviderImpl.1
            {
                add(AwemeSettingsMainServiceAwemeSettingsMainServiceImpl.createAwemeSettingsMainServicebyMonsterPlugin(false).getCommonSettingsWatcher());
                add(KevaSpAopHook.watcher());
                add(new C14YV() { // from class: X.0Vsr
                    @Override // X.C14YV
                    public final void change(IESSettingsProxy iESSettingsProxy) {
                        Task.callInBackground(new ACallableS219S0000000_19(5));
                    }
                });
            }
        };
    }

    public static IApplicationSettingsListenerProviderService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IApplicationSettingsListenerProviderService.class, false);
        if (serviceFromMap != null) {
            return (IApplicationSettingsListenerProviderService) serviceFromMap;
        }
        return LJ();
    }
}
