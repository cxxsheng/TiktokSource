package com.bytedance.ies.bullet.service.base;

import X.C1523160pd9;
import X.InterfaceC1534880pw3;
import android.net.Uri;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.settings.CommonConfig;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class IConditionCallKt {
    public static final boolean annieXWebcastPadFoldPopupHeightSwitch() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return commonConfig.LJIILL();
        }
        return false;
    }

    public static final boolean disablePopupPadAdapter() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return commonConfig.LJJIFFI();
        }
        return true;
    }

    public static final boolean enableALogMemoryLeakFix() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService == null || (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) == null || !bulletSettingsProvideBulletSettings.getEnableALogMemoryLeakFix()) {
            return false;
        }
        return true;
    }

    public static final boolean enableAnnieConvertJsonOpt() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            return bulletSettingsProvideBulletSettings.getEnableAnnieConvertJsonOpt();
        }
        return false;
    }

    public static final boolean enableAnnieXBridgeThreadOpt() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            return bulletSettingsProvideBulletSettings.getEnableAnnieXBridgeThreadOpt();
        }
        return true;
    }

    public static final boolean enableAnnieXEndToEndReport() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return commonConfig.LJJIJIIJIL();
        }
        return true;
    }

    public static final boolean enableAnnieXFixDownloadWorkerJSByCDN() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return commonConfig.LJJIJIL();
        }
        return true;
    }

    public static final boolean enableAnnieXLoadEngineExpFix() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return commonConfig.LJJJJZI();
        }
        return true;
    }

    public static final boolean enableAnnieXPadGPContainerMigration() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService == null || (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) == null || !bulletSettingsProvideBulletSettings.getEnableAnnieXPadGPContainerMigration()) {
            return false;
        }
        return true;
    }

    public static final boolean enableAnnieXWorkerMd5Check() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return commonConfig.LJJLIIIJLJLI();
        }
        return true;
    }

    public static final boolean enableAnnieXWorkerTaskInitImmediately() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return commonConfig.LJJLIIIJLLLLLLLZ();
        }
        return true;
    }

    public static final boolean enableAnnieXWorkerTaskInitOnce() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return commonConfig.LJJLIIJ();
        }
        return true;
    }

    public static final boolean enableArgusCsrfProtect() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            return bulletSettingsProvideBulletSettings.getEnableArgusCsrfProtect();
        }
        return false;
    }

    public static final boolean enableArgusFetchCdnConfigInternal() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            return bulletSettingsProvideBulletSettings.getEnableArgusFetchCdnConfigInternal();
        }
        return false;
    }

    public static final boolean enableBulletContextRelease() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return commonConfig.LJJZZI();
        }
        return true;
    }

    public static final boolean enableBulletSettingDelay() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService == null || (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) == null || !bulletSettingsProvideBulletSettings.getEnableBulletSettingDelay()) {
            return false;
        }
        return true;
    }

    public static final boolean enableCardBuilderPropsFix() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return commonConfig.LJLIL();
        }
        return true;
    }

    public static final boolean enableForestTemplateProvider() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            return bulletSettingsProvideBulletSettings.getEnableForestTemplateProvider();
        }
        return false;
    }

    public static final boolean enableGeckoLoaderSecure() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            return bulletSettingsProvideBulletSettings.getEnableGeckoLoaderSecure();
        }
        return false;
    }

    public static final boolean enableGlobalTemplateProvider() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            return bulletSettingsProvideBulletSettings.getEnableGlobalTemplateProvider();
        }
        return false;
    }

    public static final boolean enableJsbBridgeReleaseOpt() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            return bulletSettingsProvideBulletSettings.getEnableBridgeLeakFix();
        }
        return true;
    }

    public static final boolean enableJsonOpt() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            return bulletSettingsProvideBulletSettings.getEnableJsonOpt();
        }
        return false;
    }

    public static final boolean enableLynxAnimax() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return commonConfig.LLIIIILZ();
        }
        return true;
    }

    public static final boolean enableMixLogic() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            return bulletSettingsProvideBulletSettings.getEnableMixLogic();
        }
        return true;
    }

    public static final boolean enablePadCoreSceneSplitScreenFix() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService == null || (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) == null || !bulletSettingsProvideBulletSettings.getEnablePadCoreSceneSplitScreenFix()) {
            return false;
        }
        return true;
    }

    public static final boolean enableRedirectDefaultCache() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            return bulletSettingsProvideBulletSettings.getEnableRedirectDefaultCache();
        }
        return false;
    }

    public static final boolean enableReloadContextMerge() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            return bulletSettingsProvideBulletSettings.getEnableReloadContextMerge();
        }
        return false;
    }

    public static final boolean enableSchemaNotParseLoop() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return commonConfig.LLILZIL();
        }
        return true;
    }

    public static final boolean enableSecLinkReportEntry() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService == null || (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) == null || !bulletSettingsProvideBulletSettings.getEnableSecLinkReportEntry()) {
            return false;
        }
        return true;
    }

    public static final boolean enableViewAttachStack() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return commonConfig.LLILZLL();
        }
        return true;
    }

    public static final boolean enableWebStandard() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            return bulletSettingsProvideBulletSettings.getEnableWebStandard();
        }
        return false;
    }

    public static final boolean enableWebTokenAuthLogic() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService == null || (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) == null || !bulletSettingsProvideBulletSettings.getEnableWebTokenAuthLogic()) {
            return false;
        }
        return true;
    }

    public static final boolean enableXBridgeContextLeakFix() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            return bulletSettingsProvideBulletSettings.getEnableXBridgeContextLeakFix();
        }
        return false;
    }

    public static final int getBridgeContainerLeakValue() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            return bulletSettingsProvideBulletSettings.getEnableGlobalLayoutMemLeak();
        }
        return 1;
    }

    public static final boolean getBulletContextLeakFix() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            return bulletSettingsProvideBulletSettings.getEnableBulletContextLeakFix();
        }
        return false;
    }

    public static final C1523160pd9 getHybridSecureConfig() {
        C1523160pd9 c1523160pd9;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (c1523160pd9 = (C1523160pd9) iBulletSettingsService.obtainSettings(C1523160pd9.class)) != null) {
            return c1523160pd9;
        }
        return new C1523160pd9();
    }

    public static final boolean separateVMSdkLoad() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            return bulletSettingsProvideBulletSettings.getSeparateVMSdkLoad();
        }
        return false;
    }

    public static final List<String> annieFlowBlackList() {
        CommonConfig commonConfig;
        List<String> listLIZJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (listLIZJ = commonConfig.LIZJ()) != null) {
            return listLIZJ;
        }
        return new ArrayList();
    }

    public static final boolean annieFlowEnableUrlSessionId() {
        CommonConfig commonConfig;
        Boolean boolLIZ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLIZ = commonConfig.LIZ()) != null) {
            return boolLIZ.booleanValue();
        }
        return true;
    }

    public static final List<String> annieFlowWhiteList() {
        CommonConfig commonConfig;
        List<String> listLJFF;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (listLJFF = commonConfig.LJFF()) != null) {
            return listLJFF;
        }
        return new ArrayList();
    }

    public static final List<String> annieLiteBlackList() {
        CommonConfig commonConfig;
        List<String> listLJII;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (listLJII = commonConfig.LJII()) != null) {
            return listLJII;
        }
        return new ArrayList();
    }

    public static final List<String> annieLiteWhiteList() {
        CommonConfig commonConfig;
        List<String> listLJIIJJI;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (listLJIIJJI = commonConfig.LJIIJJI()) != null) {
            return listLJIIJJI;
        }
        return new ArrayList();
    }

    public static final boolean annieXFixActivityDynamicProps() {
        CommonConfig commonConfig;
        Boolean boolLIZIZ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLIZIZ = commonConfig.LIZIZ()) != null) {
            return boolLIZIZ.booleanValue();
        }
        return true;
    }

    public static final int annieXFlowCacheSize() {
        CommonConfig commonConfig;
        Integer numLIZLLL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (numLIZLLL = commonConfig.LIZLLL()) != null) {
            return numLIZLLL.intValue();
        }
        return 5;
    }

    public static final int annieXFlowReleaseInternal() {
        CommonConfig commonConfig;
        Integer numLJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (numLJ = commonConfig.LJ()) != null) {
            return numLJ.intValue();
        }
        return 10000;
    }

    public static final boolean annieXLiteExtraJSBFix() {
        CommonConfig commonConfig;
        Boolean boolLJIIIIZZ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJIIIIZZ = commonConfig.LJIIIIZZ()) != null) {
            return boolLJIIIIZZ.booleanValue();
        }
        return true;
    }

    public static final int annieXLitePageFixCloseAfterOpenInternal() {
        CommonConfig commonConfig;
        Integer numLJIIIZ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (numLJIIIZ = commonConfig.LJIIIZ()) != null) {
            return numLJIIIZ.intValue();
        }
        return 300;
    }

    public static final int annieXLitePageFixCloseAfterOpenSuccessInternal() {
        CommonConfig commonConfig;
        Integer numLJIIJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (numLJIIJ = commonConfig.LJIIJ()) != null) {
            return numLJIIJ.intValue();
        }
        return 300;
    }

    public static final int annieXLiveJSB2InstanceLimit() {
        CommonConfig commonConfig;
        Integer numLJIIL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (numLJIIL = commonConfig.LJIIL()) != null) {
            return numLJIIL.intValue();
        }
        return 0;
    }

    public static final int annieXStreamPrefetchChunkSize() {
        CommonConfig commonConfig;
        Integer numLJIILJJIL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (numLJIILJJIL = commonConfig.LJIILJJIL()) != null) {
            return numLJIILJJIL.intValue();
        }
        return 102400;
    }

    public static final boolean directToFlowOfFragment() {
        CommonConfig commonConfig;
        Boolean boolLJIJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJIJ = commonConfig.LJIJ()) != null) {
            return boolLJIJ.booleanValue();
        }
        return true;
    }

    public static final boolean disableActivityInfoRecordOpt() {
        CommonConfig commonConfig;
        Boolean boolLJIJI;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJIJI = commonConfig.LJIJI()) != null) {
            return boolLJIJI.booleanValue();
        }
        return false;
    }

    public static final boolean disableAddSessionId() {
        CommonConfig commonConfig;
        Boolean boolLJIJJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJIJJ = commonConfig.LJIJJ()) != null) {
            return boolLJIJJ.booleanValue();
        }
        return false;
    }

    public static final boolean disableAnnieXCardDetachE2EReport() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return Intrinsics.areEqual(commonConfig.LJIJJLI(), Boolean.TRUE);
        }
        return false;
    }

    public static final boolean disableAnnieXPopupPadAdapter() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return Intrinsics.areEqual(commonConfig.LJIL(), Boolean.TRUE);
        }
        return false;
    }

    public static final boolean disableBridgeContainerLeak() {
        CommonConfig commonConfig;
        Boolean boolLJJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJ = commonConfig.LJJ()) != null) {
            return boolLJJ.booleanValue();
        }
        return false;
    }

    public static final boolean disablePopupStatusBarParams() {
        CommonConfig commonConfig;
        Boolean boolLJJII;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJII = commonConfig.LJJII()) != null) {
            return boolLJJII.booleanValue();
        }
        return true;
    }

    public static final boolean disableTouchOutsizeA11yFocusFix() {
        CommonConfig commonConfig;
        Boolean boolLJJIII;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJIII = commonConfig.LJJIII()) != null) {
            return boolLJJIII.booleanValue();
        }
        return false;
    }

    public static final boolean enableAnnieXBidCache() {
        CommonConfig commonConfig;
        Boolean boolLJJIIJZLJL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJIIJZLJL = commonConfig.LJJIIJZLJL()) != null) {
            return boolLJJIIJZLJL.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXBulletFallback() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return Intrinsics.areEqual(commonConfig.LJJIIZ(), Boolean.TRUE);
        }
        return false;
    }

    public static final boolean enableAnnieXCardFixedLynxGroup() {
        CommonConfig commonConfig;
        Boolean boolLJJIIZI;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJIIZI = commonConfig.LJJIIZI()) != null) {
            return boolLJJIIZI.booleanValue();
        }
        return false;
    }

    public static final boolean enableAnnieXDialogHideAbleFix() {
        CommonConfig commonConfig;
        Boolean boolLJJIJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJIJ = commonConfig.LJJIJ()) != null) {
            return boolLJJIJ.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXDialogNestedScrollFix() {
        CommonConfig commonConfig;
        Boolean boolLJJIJIIJI;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJIJIIJI = commonConfig.LJJIJIIJI()) != null) {
            return boolLJJIJIIJI.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXFlowPage() {
        CommonConfig commonConfig;
        Boolean boolLJJIJL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJIJL = commonConfig.LJJIJL()) != null) {
            return boolLJJIJL.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXFlowPopup() {
        CommonConfig commonConfig;
        Boolean boolLJJIJLIJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJIJLIJ = commonConfig.LJJIJLIJ()) != null) {
            return boolLJJIJLIJ.booleanValue();
        }
        return true;
    }

    public static final List<String> enableAnnieXFlowSwitchWhiteList() {
        CommonConfig commonConfig;
        List<String> listLJJIL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (listLJJIL = commonConfig.LJJIL()) != null) {
            return listLJJIL;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final boolean enableAnnieXIgnoreJSB2Failure() {
        CommonConfig commonConfig;
        Boolean boolLJJIZ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJIZ = commonConfig.LJJIZ()) != null) {
            return boolLJJIZ.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXJsbParamInNumberAdapterFix() {
        CommonConfig commonConfig;
        Boolean boolLJJJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJJ = commonConfig.LJJJ()) != null) {
            return boolLJJJ.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXLitePage() {
        CommonConfig commonConfig;
        Boolean boolLJJJI;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJJI = commonConfig.LJJJI()) != null) {
            return boolLJJJI.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXLitePageClose() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return Intrinsics.areEqual(commonConfig.LJJJIL(), Boolean.TRUE);
        }
        return false;
    }

    public static final boolean enableAnnieXLiveBcmChainFix() {
        CommonConfig commonConfig;
        Boolean boolLJJJJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJJJ = commonConfig.LJJJJ()) != null) {
            return boolLJJJJ.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXLiveCompactMode() {
        CommonConfig commonConfig;
        Boolean boolLJJJJI;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJJJI = commonConfig.LJJJJI()) != null) {
            return boolLJJJJI.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXLiveDialogClickMaskCloseFix() {
        CommonConfig commonConfig;
        Boolean boolLJJJJIZL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJJJIZL = commonConfig.LJJJJIZL()) != null) {
            return boolLJJJJIZL.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXLiveJSBCodeFix() {
        CommonConfig commonConfig;
        Boolean boolLJJJJJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJJJJ = commonConfig.LJJJJJ()) != null) {
            return boolLJJJJJ.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXLiveLatchFix() {
        CommonConfig commonConfig;
        Boolean boolLJJJJJL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJJJJL = commonConfig.LJJJJJL()) != null) {
            return boolLJJJJJL.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXLiveLynxInitDataFix() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return Intrinsics.areEqual(commonConfig.LJJJJL(), Boolean.TRUE);
        }
        return false;
    }

    public static final boolean enableAnnieXLiveMethodFactoryFix() {
        CommonConfig commonConfig;
        Boolean boolLJJJJLI;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJJJLI = commonConfig.LJJJJLI()) != null) {
            return boolLJJJJLI.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXLiveMethodFactoryMapFix() {
        CommonConfig commonConfig;
        Boolean boolLJJJJLL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJJJLL = commonConfig.LJJJJLL()) != null) {
            return boolLJJJJLL.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXLiveTypeSchemaFieldFix() {
        CommonConfig commonConfig;
        Boolean boolLJJJJZ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJJJZ = commonConfig.LJJJJZ()) != null) {
            return boolLJJJJZ.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXOrientationEvent() {
        CommonConfig commonConfig;
        Boolean boolLJJJLIIL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJJLIIL = commonConfig.LJJJLIIL()) != null) {
            return boolLJJJLIIL.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXPadAdapterGravityFix() {
        CommonConfig commonConfig;
        Boolean boolLJJJLL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJJLL = commonConfig.LJJJLL()) != null) {
            return boolLJJJLL.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXPadOrFoldPopupHeightFix() {
        CommonConfig commonConfig;
        Boolean boolLJJJLZIJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJJLZIJ = commonConfig.LJJJLZIJ()) != null) {
            return boolLJJJLZIJ.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXPageSoftInputModeDefault() {
        CommonConfig commonConfig;
        Boolean boolLJJJZ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJJZ = commonConfig.LJJJZ()) != null) {
            return boolLJJJZ.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXPopupLoopMeasureFix() {
        CommonConfig commonConfig;
        Boolean boolLJJL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJL = commonConfig.LJJL()) != null) {
            return boolLJJL.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXRealScreenSizeFix() {
        CommonConfig commonConfig;
        Boolean boolLJJLI;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJLI = commonConfig.LJJLI()) != null) {
            return boolLJJLI.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXRedirectRts() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return Intrinsics.areEqual(commonConfig.LJJLIIIIJ(), Boolean.TRUE);
        }
        return false;
    }

    public static final boolean enableAnnieXVID() {
        CommonConfig commonConfig;
        Boolean boolLJJLIIIJILLIZJL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJLIIIJILLIZJL = commonConfig.LJJLIIIJILLIZJL()) != null) {
            return boolLJJLIIIJILLIZJL.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXWebKitKeyboardFix() {
        CommonConfig commonConfig;
        Boolean boolLJJLIIIJJI;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJLIIIJJI = commonConfig.LJJLIIIJJI()) != null) {
            return boolLJJLIIIJJI.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXWebcastInitDataThreadOpt() {
        CommonConfig commonConfig;
        Boolean boolLJJLIIIJJIZ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJLIIIJJIZ = commonConfig.LJJLIIIJJIZ()) != null) {
            return boolLJJLIIIJJIZ.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnnieXWebcastWebPopupSoftInputAdapter() {
        CommonConfig commonConfig;
        Boolean boolLJJLIIIJL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJLIIIJL = commonConfig.LJJLIIIJL()) != null) {
            return boolLJJLIIIJL.booleanValue();
        }
        return true;
    }

    public static final boolean enableAnniexFlowCancelFix() {
        CommonConfig commonConfig;
        Boolean boolLJJLIL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJLIL = commonConfig.LJJLIL()) != null) {
            return boolLJJLIL.booleanValue();
        }
        return true;
    }

    public static final boolean enableAttachEngineToUiThread() {
        CommonConfig commonConfig;
        Boolean boolLJIILLIIL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJIILLIIL = commonConfig.LJIILLIIL()) != null) {
            return boolLJIILLIIL.booleanValue();
        }
        return true;
    }

    public static final boolean enableBridgeCanRunInBackgroundFix() {
        CommonConfig commonConfig;
        Boolean boolLJJLJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJLJ = commonConfig.LJJLJ()) != null) {
            return boolLJJLJ.booleanValue();
        }
        return true;
    }

    public static final boolean enableBridgePreInit() {
        CommonConfig commonConfig;
        Boolean boolLJJLJLI;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJLJLI = commonConfig.LJJLJLI()) != null) {
            return boolLJJLJLI.booleanValue();
        }
        return false;
    }

    public static final boolean enableBridgeProviderRelease() {
        CommonConfig commonConfig;
        Boolean boolLJJLL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJLL = commonConfig.LJJLL()) != null) {
            return boolLJJLL.booleanValue();
        }
        return true;
    }

    public static final boolean enableBridgeReleaseCode() {
        CommonConfig commonConfig;
        Boolean boolLJJZ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJZ = commonConfig.LJJZ()) != null) {
            return boolLJJZ.booleanValue();
        }
        return true;
    }

    public static final boolean enableBulletPrerenderCallMonitor() {
        CommonConfig commonConfig;
        Boolean boolLJL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJL = commonConfig.LJL()) != null) {
            return boolLJL.booleanValue();
        }
        return true;
    }

    public static final boolean enableBulletPrerenderLynxPropsFix() {
        CommonConfig commonConfig;
        Boolean boolLJLI;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJLI = commonConfig.LJLI()) != null) {
            return boolLJLI.booleanValue();
        }
        return true;
    }

    public static final boolean enableCardAppendPropsFix() {
        CommonConfig commonConfig;
        Boolean boolLJLIIIL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJLIIIL = commonConfig.LJLIIIL()) != null) {
            return boolLJLIIIL.booleanValue();
        }
        return true;
    }

    public static final boolean enableCardBidParamRegister() {
        CommonConfig commonConfig;
        Boolean boolLJLIIL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJLIIL = commonConfig.LJLIIL()) != null) {
            return boolLJLIIL.booleanValue();
        }
        return true;
    }

    public static final boolean enableChangeLynxUrl() {
        CommonConfig commonConfig;
        Boolean boolLJLILLLLZI;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJLILLLLZI = commonConfig.LJLILLLLZI()) != null) {
            return boolLJLILLLLZI.booleanValue();
        }
        return true;
    }

    public static final boolean enableClearTopEventNewUrlFix() {
        CommonConfig commonConfig;
        Boolean boolLJLJI;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJLJI = commonConfig.LJLJI()) != null) {
            return boolLJLJI.booleanValue();
        }
        return true;
    }

    public static final boolean enableContextFreeLifeCycleFix() {
        CommonConfig commonConfig;
        Boolean boolLJLJJI;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJLJJI = commonConfig.LJLJJI()) != null) {
            return boolLJLJJI.booleanValue();
        }
        return true;
    }

    public static final boolean enableCopyDataBugfix() {
        CommonConfig commonConfig;
        Boolean boolLJLJJL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJLJJL = commonConfig.LJLJJL()) != null) {
            return boolLJLJJL.booleanValue();
        }
        return true;
    }

    public static final boolean enableDevicePropsRollBack() {
        CommonConfig commonConfig;
        Boolean boolLJLJJLL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJLJJLL = commonConfig.LJLJJLL()) != null) {
            return boolLJLJJLL.booleanValue();
        }
        return true;
    }

    public static final boolean enableDialogRestoreInstanceState() {
        CommonConfig commonConfig;
        Boolean boolLJLJL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJLJL = commonConfig.LJLJL()) != null) {
            return boolLJLJL.booleanValue();
        }
        return false;
    }

    public static final boolean enableDpToPxRoundToIntFix() {
        CommonConfig commonConfig;
        Boolean boolLJLJLJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJLJLJ = commonConfig.LJLJLJ()) != null) {
            return boolLJLJLJ.booleanValue();
        }
        return true;
    }

    public static final boolean enableDynamicLoadV8() {
        CommonConfig commonConfig;
        Boolean boolLJLJLLL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJLJLLL = commonConfig.LJLJLLL()) != null) {
            return boolLJLJLLL.booleanValue();
        }
        return true;
    }

    public static final boolean enableECStatefulMethodsFragmentSceneFix() {
        CommonConfig commonConfig;
        Boolean boolLJLL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJLL = commonConfig.LJLL()) != null) {
            return boolLJLL.booleanValue();
        }
        return true;
    }

    public static final boolean enableFixDestroyWithOutForestRelease() {
        CommonConfig commonConfig;
        Boolean boolLJLLI;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJLLI = commonConfig.LJLLI()) != null) {
            return boolLJLLI.booleanValue();
        }
        return true;
    }

    public static final boolean enableFixNeedOutAnimation() {
        CommonConfig commonConfig;
        Boolean boolLJLLILLLL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJLLILLLL = commonConfig.LJLLILLLL()) != null) {
            return boolLJLLILLLL.booleanValue();
        }
        return true;
    }

    public static final boolean enableFixedLynxGroup() {
        CommonConfig commonConfig;
        Boolean boolLJLLJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJLLJ = commonConfig.LJLLJ()) != null) {
            return boolLJLLJ.booleanValue();
        }
        return true;
    }

    public static final boolean enableFlowPageAnnieInitFix() {
        CommonConfig commonConfig;
        Boolean boolLJLLL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJLLL = commonConfig.LJLLL()) != null) {
            return boolLJLLL.booleanValue();
        }
        return true;
    }

    public static final boolean enableFlowPageCloseFix() {
        CommonConfig commonConfig;
        Boolean boolLJLLLL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJLLLL = commonConfig.LJLLLL()) != null) {
            return boolLJLLLL.booleanValue();
        }
        return true;
    }

    public static final boolean enableFlowPageContextFix() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return Intrinsics.areEqual(commonConfig.LJLLLLLL(), Boolean.TRUE);
        }
        return false;
    }

    public static final boolean enableFlowUpdateContext() {
        CommonConfig commonConfig;
        Boolean boolLJLZ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJLZ = commonConfig.LJLZ()) != null) {
            return boolLJLZ.booleanValue();
        }
        return true;
    }

    public static final boolean enableForceBindBulletPopupService() {
        CommonConfig commonConfig;
        Boolean boolLJZ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJZ = commonConfig.LJZ()) != null) {
            return boolLJZ.booleanValue();
        }
        return true;
    }

    public static final boolean enableHybridMultiCustomReport() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return Intrinsics.areEqual(commonConfig.LJZI(), Boolean.TRUE);
        }
        return false;
    }

    public static final boolean enableLitePageBidExpand() {
        CommonConfig commonConfig;
        Boolean boolLLD;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLD = commonConfig.LLD()) != null) {
            return boolLLD.booleanValue();
        }
        return true;
    }

    public static final boolean enableLitePageBridgeFix() {
        CommonConfig commonConfig;
        Boolean boolLLFF;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLFF = commonConfig.LLFF()) != null) {
            return boolLLFF.booleanValue();
        }
        return true;
    }

    public static final boolean enableLitePageBusinessBehavior() {
        CommonConfig commonConfig;
        Boolean boolLLFFF;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLFFF = commonConfig.LLFFF()) != null) {
            return boolLLFFF.booleanValue();
        }
        return true;
    }

    public static final boolean enableLitePageForestPreload() {
        CommonConfig commonConfig;
        Boolean boolLLFII;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLFII = commonConfig.LLFII()) != null) {
            return boolLLFII.booleanValue();
        }
        return true;
    }

    public static final boolean enableLitePageLiveInitFix() {
        CommonConfig commonConfig;
        Boolean boolLLFZ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLFZ = commonConfig.LLFZ()) != null) {
            return boolLLFZ.booleanValue();
        }
        return true;
    }

    public static final boolean enableLitePageRouterConfig() {
        CommonConfig commonConfig;
        Boolean boolLLI;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLI = commonConfig.LLI()) != null) {
            return boolLLI.booleanValue();
        }
        return true;
    }

    public static final boolean enableLiveMethodFactoryRegisterMonitor() {
        CommonConfig commonConfig;
        Boolean boolLLIFFJFJJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLIFFJFJJ = commonConfig.LLIFFJFJJ()) != null) {
            return boolLLIFFJFJJ.booleanValue();
        }
        return true;
    }

    public static final boolean enableLoadFailedOnUIThread() {
        CommonConfig commonConfig;
        Boolean boolLLII;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLII = commonConfig.LLII()) != null) {
            return boolLLII.booleanValue();
        }
        return true;
    }

    public static final boolean enableLynx100ErrorFix() {
        CommonConfig commonConfig;
        Boolean boolLLIIII;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLIIII = commonConfig.LLIIII()) != null) {
            return boolLLIIII.booleanValue();
        }
        return true;
    }

    public static final boolean enableLynxCardLifeCycleFix() {
        CommonConfig commonConfig;
        Boolean boolLLIIIJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLIIIJ = commonConfig.LLIIIJ()) != null) {
            return boolLLIIIJ.booleanValue();
        }
        return true;
    }

    public static final boolean enableLynxCardPrefetchWithBid() {
        CommonConfig commonConfig;
        Boolean boolLLIIIL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLIIIL = commonConfig.LLIIIL()) != null) {
            return boolLLIIIL.booleanValue();
        }
        return true;
    }

    public static final boolean enableLynxViewBuilderParamsFix() {
        CommonConfig commonConfig;
        Boolean boolLLIIIZ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLIIIZ = commonConfig.LLIIIZ()) != null) {
            return boolLLIIIZ.booleanValue();
        }
        return true;
    }

    public static final boolean enableOrientationGPFix() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return Intrinsics.areEqual(commonConfig.LLIIJI(), Boolean.TRUE);
        }
        return false;
    }

    public static final boolean enablePadAdapterChannelStyle() {
        CommonConfig commonConfig;
        Boolean boolLLIIJLIL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLIIJLIL = commonConfig.LLIIJLIL()) != null) {
            return boolLLIIJLIL.booleanValue();
        }
        return true;
    }

    public static final boolean enablePadAdapterUniformStyle() {
        CommonConfig commonConfig;
        Boolean boolLLIIL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLIIL = commonConfig.LLIIL()) != null) {
            return boolLLIIL.booleanValue();
        }
        return true;
    }

    public static final boolean enablePadUpdateFrameBottomFix() {
        CommonConfig commonConfig;
        Boolean boolLLIILII;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLIILII = commonConfig.LLIILII()) != null) {
            return boolLLIILII.booleanValue();
        }
        return true;
    }

    public static final boolean enablePiaUa() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return Intrinsics.areEqual(commonConfig.LLIIZ(), Boolean.TRUE);
        }
        return false;
    }

    public static final boolean enablePrefetchDataGlobalProps() {
        CommonConfig commonConfig;
        Boolean boolLLILII;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLILII = commonConfig.LLILII()) != null) {
            return boolLLILII.booleanValue();
        }
        return true;
    }

    public static final boolean enablePreloadBeforeLoad() {
        CommonConfig commonConfig;
        Boolean boolLLILLIZIL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLILLIZIL = commonConfig.LLILLIZIL()) != null) {
            return boolLLILLIZIL.booleanValue();
        }
        return true;
    }

    public static final boolean enableRemoveSamePageFix() {
        CommonConfig commonConfig;
        Boolean boolLLILLJJLI;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLILLJJLI = commonConfig.LLILLJJLI()) != null) {
            return boolLLILLJJLI.booleanValue();
        }
        return true;
    }

    public static final boolean enableSLMonitorJSBErrorParams() {
        CommonConfig commonConfig;
        Boolean boolLLILLL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLILLL = commonConfig.LLILLL()) != null) {
            return boolLLILLL.booleanValue();
        }
        return true;
    }

    public static final boolean enableSafeAreaHeight() {
        CommonConfig commonConfig;
        Boolean boolLLILZ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLILZ = commonConfig.LLILZ()) != null) {
            return boolLLILZ.booleanValue();
        }
        return false;
    }

    public static final boolean enableWebKitViewUpdateGlobalProps() {
        CommonConfig commonConfig;
        Boolean boolLLIZ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLIZ = commonConfig.LLIZ()) != null) {
            return boolLLIZ.booleanValue();
        }
        return true;
    }

    public static final boolean enableWebcastLitePageGlobalPropsFix() {
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            return Intrinsics.areEqual(commonConfig.LLIZLLLIL(), Boolean.TRUE);
        }
        return false;
    }

    public static final boolean enableWorkerEventReset() {
        CommonConfig commonConfig;
        Boolean boolLLJIJIL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLJIJIL = commonConfig.LLJIJIL()) != null) {
            return boolLLJIJIL.booleanValue();
        }
        return true;
    }

    public static final boolean enableXBridgeParamProxyEnhancement() {
        CommonConfig commonConfig;
        Boolean boolLLJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLJ = commonConfig.LLJ()) != null) {
            return boolLLJ.booleanValue();
        }
        return true;
    }

    public static final boolean enableXUploadImageUriFix() {
        CommonConfig commonConfig;
        Boolean boolLLJI;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLJI = commonConfig.LLJI()) != null) {
            return boolLLJI.booleanValue();
        }
        return true;
    }

    public static final boolean fixAnnieResourceLoad() {
        CommonConfig commonConfig;
        Boolean boolLLJILJIL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLJILJIL = commonConfig.LLJILJIL()) != null) {
            return boolLLJILJIL.booleanValue();
        }
        return true;
    }

    public static final boolean fixBridgeStorage() {
        CommonConfig commonConfig;
        Boolean boolLLJILJILJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLJILJILJ = commonConfig.LLJILJILJ()) != null) {
            return boolLLJILJILJ.booleanValue();
        }
        return true;
    }

    public static final boolean fixJsonLong2Double() {
        CommonConfig commonConfig;
        Boolean boolLLJILLL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLJILLL = commonConfig.LLJILLL()) != null) {
            return boolLLJILLL.booleanValue();
        }
        return true;
    }

    public static final boolean fixLynxKitViewLeak() {
        CommonConfig commonConfig;
        Boolean boolLLJJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLJJ = commonConfig.LLJJ()) != null) {
            return boolLLJJ.booleanValue();
        }
        return true;
    }

    public static final boolean fixLynxUrlOfHdt() {
        CommonConfig commonConfig;
        Boolean boolLLJJI;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLJJI = commonConfig.LLJJI()) != null) {
            return boolLLJJI.booleanValue();
        }
        return true;
    }

    public static final boolean fixMultiMediaQuery() {
        CommonConfig commonConfig;
        Boolean boolLLJJIII;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLJJIII = commonConfig.LLJJIII()) != null) {
            return boolLLJJIII.booleanValue();
        }
        return true;
    }

    public static final boolean fixPrefetchQueryObject() {
        CommonConfig commonConfig;
        Boolean boolLLJJIJI;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLJJIJI = commonConfig.LLJJIJI()) != null) {
            return boolLLJJIJI.booleanValue();
        }
        return true;
    }

    public static final List<String> getAnnieXLiveTokenParamAdaptionList() {
        CommonConfig commonConfig;
        List<String> listLJIILIIL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (listLJIILIIL = commonConfig.LJIILIIL()) != null) {
            return listLJIILIIL;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final boolean getEnableAnnieXUrlParamFix() {
        CommonConfig commonConfig;
        Boolean boolLJJLIIIJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLJJLIIIJ = commonConfig.LJJLIIIJ()) != null) {
            return boolLJJLIIIJ.booleanValue();
        }
        return true;
    }

    public static final boolean getEnableLitePageBidBehaviorOpt() {
        CommonConfig commonConfig;
        Boolean boolLL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLL = commonConfig.LL()) != null) {
            return boolLL.booleanValue();
        }
        return true;
    }

    public static final boolean getEnableLitePageBidOpt() {
        CommonConfig commonConfig;
        Boolean boolLLF;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLF = commonConfig.LLF()) != null) {
            return boolLLF.booleanValue();
        }
        return true;
    }

    public static final boolean latchSkipAuth() {
        CommonConfig commonConfig;
        Boolean boolLLJJJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLJJJ = commonConfig.LLJJJ()) != null) {
            return boolLLJJJ.booleanValue();
        }
        return true;
    }

    public static final boolean latchSkipBpea() {
        CommonConfig commonConfig;
        Boolean boolLLJJJIL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLJJJIL = commonConfig.LLJJJIL()) != null) {
            return boolLLJJJIL.booleanValue();
        }
        return true;
    }

    public static final boolean lokiJsbLogDropSwitch() {
        CommonConfig commonConfig;
        Boolean boolLLJJJJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLJJJJ = commonConfig.LLJJJJ()) != null) {
            return boolLLJJJJ.booleanValue();
        }
        return true;
    }

    public static final boolean lokiJsbOptSwitch() {
        CommonConfig commonConfig;
        Boolean boolLLJJJJJIL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLJJJJJIL = commonConfig.LLJJJJJIL()) != null) {
            return boolLLJJJJJIL.booleanValue();
        }
        return true;
    }

    public static final boolean mixJsbSwitch() {
        CommonConfig commonConfig;
        Boolean boolLLJL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLJL = commonConfig.LLJL()) != null) {
            return boolLLJL.booleanValue();
        }
        return true;
    }

    public static final boolean switchBridgeDownloadToDownloader() {
        CommonConfig commonConfig;
        Boolean boolLLJLL;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLJLL = commonConfig.LLJLL()) != null) {
            return boolLLJLL.booleanValue();
        }
        return true;
    }

    public static final boolean enableThirdPartyWebLogic4AnnieX(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        Integer value = new IntegerParam(schemaData, "web_domain_party", null).getValue();
        if (value == null || value.intValue() == 1) {
            return false;
        }
        return true;
    }

    public static final boolean enableThirdPartyWebUi(BulletContext bulletContext) {
        ISchemaData schemaData;
        Boolean value;
        if (bulletContext != null && (schemaData = bulletContext.getSchemaData()) != null && (value = new BooleanParam(schemaData, "enable_third_party_web_ui", Boolean.FALSE).getValue()) != null) {
            return value.booleanValue();
        }
        return false;
    }

    public static final void delayRunbulletSetting(Function0<Unit> update) {
        BulletSettings bulletSettingsProvideBulletSettings;
        InterfaceC1534880pw3 bulletSettingRunner;
        Intrinsics.checkNotNullParameter(update, "update");
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null && (bulletSettingRunner = bulletSettingsProvideBulletSettings.getBulletSettingRunner()) != null) {
            bulletSettingRunner.LIZ(update);
        }
    }

    public static final boolean enableThirdPartyWebLogic(BulletContext bulletContext) {
        ISchemaData schemaData;
        Integer value;
        if (bulletContext != null && (schemaData = bulletContext.getSchemaData()) != null && (value = new IntegerParam(schemaData, "web_domain_party", null).getValue()) != null && value.intValue() != 1) {
            return true;
        }
        return false;
    }

    public static final boolean shouldIgnoreHttpStatusCode(Integer num) {
        CommonConfig commonConfig;
        List<Integer> listLLJJIJIL;
        if (num == null) {
            return false;
        }
        int iIntValue = num.intValue();
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService == null || (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) == null || (listLLJJIJIL = commonConfig.LLJJIJIL()) == null) {
            return false;
        }
        return listLLJJIJIL.contains(Integer.valueOf(iIntValue));
    }

    public static final boolean enableOrientationOnLayoutChange(Uri uri) {
        List<String> listLLJLIL;
        CommonConfig commonConfig;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            listLLJLIL = commonConfig.LLJLIL();
        } else {
            listLLJLIL = null;
        }
        if (string.length() > 0 && listLLJLIL != null && !listLLJLIL.isEmpty()) {
            Iterator<T> it = listLLJLIL.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) it.next(), false, 2, (Object) null)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final boolean enablePadAdapterMigrationToUniformStyle(ISchemaData schemaData) {
        BulletSettings bulletSettingsProvideBulletSettings;
        List<String> padAdapterMigrationToUniformStyleWhiteList;
        BulletSettings bulletSettingsProvideBulletSettings2;
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        ServiceCenter.Companion companion = ServiceCenter.Companion;
        ISettingService iSettingService = (ISettingService) companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings2 = iSettingService.provideBulletSettings()) != null && bulletSettingsProvideBulletSettings2.getEnablePadAdapterMigrationToUniformStyle()) {
            return true;
        }
        String string = schemaData.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string, "schemaData.url.toString()");
        ISettingService iSettingService2 = (ISettingService) companion.instance().get(ISettingService.class);
        if (iSettingService2 != null && (bulletSettingsProvideBulletSettings = iSettingService2.provideBulletSettings()) != null && (padAdapterMigrationToUniformStyleWhiteList = bulletSettingsProvideBulletSettings.getPadAdapterMigrationToUniformStyleWhiteList()) != null) {
            Iterator<T> it = padAdapterMigrationToUniformStyleWhiteList.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) it.next(), false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean enablePadPopupMigrationToUniformStyle(ISchemaData schemaData) {
        BulletSettings bulletSettingsProvideBulletSettings;
        List<String> padPopupMigrationToUniformStyleWhiteList;
        BulletSettings bulletSettingsProvideBulletSettings2;
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        ServiceCenter.Companion companion = ServiceCenter.Companion;
        ISettingService iSettingService = (ISettingService) companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings2 = iSettingService.provideBulletSettings()) != null && bulletSettingsProvideBulletSettings2.getEnablePadPopupMigrationToUniformStyle()) {
            return true;
        }
        String string = schemaData.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string, "schemaData.url.toString()");
        ISettingService iSettingService2 = (ISettingService) companion.instance().get(ISettingService.class);
        if (iSettingService2 != null && (bulletSettingsProvideBulletSettings = iSettingService2.provideBulletSettings()) != null && (padPopupMigrationToUniformStyleWhiteList = bulletSettingsProvideBulletSettings.getPadPopupMigrationToUniformStyleWhiteList()) != null) {
            Iterator<T> it = padPopupMigrationToUniformStyleWhiteList.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) it.next(), false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }
}
