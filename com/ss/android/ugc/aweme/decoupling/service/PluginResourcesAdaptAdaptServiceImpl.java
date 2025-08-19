package com.ss.android.ugc.aweme.decoupling.service;

import android.content.res.AssetManager;
import android.content.res.Resources;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class PluginResourcesAdaptAdaptServiceImpl implements TiktokSkinHelper.PluginResourcesAdaptService {
    public static volatile PluginResourcesAdaptAdaptServiceImpl LIZ;

    public static PluginResourcesAdaptAdaptServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (PluginResourcesAdaptAdaptServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PluginResourcesAdaptAdaptServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static TiktokSkinHelper.PluginResourcesAdaptService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(TiktokSkinHelper.PluginResourcesAdaptService.class, false);
        if (serviceFromMap != null) {
            return (TiktokSkinHelper.PluginResourcesAdaptService) serviceFromMap;
        }
        return LIZ();
    }

    @Override // com.ss.android.ugc.aweme.setting.TiktokSkinHelper.PluginResourcesAdaptService
    public final Resources getRealResources(Resources resources) {
        Resources realResources = OldPluginService.createIPluginServicebyMonsterPlugin(false).getRealResources(resources);
        Intrinsics.checkNotNullExpressionValue(realResources, "getRealResources(...)");
        return realResources;
    }

    @Override // com.ss.android.ugc.aweme.setting.TiktokSkinHelper.PluginResourcesAdaptService
    public final void supportAssetManager(AssetManager assetManager) {
        OldPluginService.createIPluginServicebyMonsterPlugin(false).supportAssetManager(assetManager);
    }
}
