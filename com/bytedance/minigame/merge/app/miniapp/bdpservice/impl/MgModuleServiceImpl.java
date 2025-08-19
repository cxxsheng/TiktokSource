package com.bytedance.minigame.merge.app.miniapp.bdpservice.impl;

import X.C472780IZd;
import com.bytedance.aweme.open.commonbasic.BdpMgModuleService;
import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.bytedance.minigame.merge.app.miniapp.business.MiniAppModule;
import com.bytedance.minigame.merge.appbase.module.CommonCpApiModule;
import com.bytedance.minigame.merge.appbase.module.InteractGameCpApiModule;
import com.bytedance.minigame.merge.appbase.module.MiniGameBasicModule;
import com.bytedance.minigame.merge.appbase.module.MiniProgramCpApiModule;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MgModuleServiceImpl implements BdpMgModuleService {
    @Override // com.bytedance.aweme.open.commonbasic.BdpMgModuleService
    public List<AppBaseModule> getDefaultMgBaseModuleList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MiniGameBasicModule());
        return arrayList;
    }

    @Override // com.bytedance.aweme.open.commonbasic.BdpMgModuleService
    public List<AppBaseModule> getMiniGameExpandModuleList() {
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.MGL_MERGE_SONIC_GAME.toString());
        if (jSONObjectLIZLLL != null && !jSONObjectLIZLLL.optBoolean("open", true)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new InteractGameCpApiModule());
        arrayList.add(new MiniAppModule());
        arrayList.add(new MiniProgramCpApiModule());
        arrayList.add(new CommonCpApiModule());
        arrayList.add(new MiniGameBasicModule());
        return arrayList;
    }
}
