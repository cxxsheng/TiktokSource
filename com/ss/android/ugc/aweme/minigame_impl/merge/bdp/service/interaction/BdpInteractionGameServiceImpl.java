package com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.interaction;

import android.app.Application;
import com.bytedance.bdp.appbase.settings.BdpAppSettings;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.interaction.game.api.container.IMergeInteractionAppService;
import com.bytedance.interaction.game.api.service.InteractionServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.ss.android.ugc.aweme.minigame_impl.merge.abtest.experiment.StartMicroGameNoMainAB;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpInteractionGameServiceImpl implements BdpBaseGameService {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(441));

    @Override // com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService
    public final boolean isInGameEngineChangeConfig(String str) {
        JSONObject jSONObject = (JSONObject) this.a.getValue();
        if (jSONObject != null && jSONObject.optJSONObject(str) != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService
    public final boolean isInteractionGame(String str) {
        IMergeInteractionAppService iMergeInteractionAppService;
        if (str == null || (iMergeInteractionAppService = (IMergeInteractionAppService) InteractionServiceManager.INSTANCE.getService(IMergeInteractionAppService.class)) == null) {
            return false;
        }
        return iMergeInteractionAppService.isInteractionGame(str);
    }

    @Override // com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService
    public final void registerInteractionGame(String str) {
        IMergeInteractionAppService iMergeInteractionAppService;
        if (str != null && (iMergeInteractionAppService = (IMergeInteractionAppService) InteractionServiceManager.INSTANCE.getService(IMergeInteractionAppService.class)) != null) {
            iMergeInteractionAppService.registerGame(str);
        }
    }

    @Override // com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService
    public final JSONObject createInteractionGameConfig(String str) {
        JSONObject settingJson;
        JSONObject jSONObjectOptJSONObject;
        Iterator<String> itKeys;
        if (str == null || ((Boolean) StartMicroGameNoMainAB.LIZ.getValue()).booleanValue()) {
            return null;
        }
        BdpAppSettings.Companion companion = BdpAppSettings.Companion;
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication(...)");
        JSONObject settings = companion.get(hostApplication, "com.bytedance.bdp.app.minigame").getSettings("custom_game_config");
        if (settings != null && (jSONObjectOptJSONObject = settings.optJSONObject("lgame")) != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                if (next.equals(str) && jSONObjectOptJSONObject2 != null) {
                    return jSONObjectOptJSONObject2;
                }
            }
        }
        BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
        if (bdpHostSettingService != null && (settingJson = bdpHostSettingService.getSettingJson("mg_host_ab_config")) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("interactive_");
            sb.append(str);
            JSONObject jSONObjectOptJSONObject3 = settingJson.optJSONObject(StringBuilderCache.release(sb));
            if (jSONObjectOptJSONObject3 != null) {
                return jSONObjectOptJSONObject3;
            }
        }
        return null;
    }

    @Override // com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService
    public final int getGameTechType(int i, String str) {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        if (str != null && (jSONObject = (JSONObject) this.a.getValue()) != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) != null) {
            return jSONObjectOptJSONObject.optInt("tech_type", i);
        }
        return i;
    }

    @Override // com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService
    public final long getGameEngineMinVersion(int i, String str) {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        if (str == null || (jSONObject = (JSONObject) this.a.getValue()) == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) == null || jSONObjectOptJSONObject.optInt("tech_type", -1) != i) {
            return -1L;
        }
        return jSONObjectOptJSONObject.optLong("min_version_code", -1L);
    }
}
