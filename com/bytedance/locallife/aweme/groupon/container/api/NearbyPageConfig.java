package com.bytedance.locallife.aweme.groupon.container.api;

import X.C1002590c5W;
import X.C2401111IsM;
import X.C547560LSt;
import X.C972830bJW;
import X.C976390bPG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.struct.PoiHalfScreenFilterConfig;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.fence.GuideTypeModel;
import com.ss.android.ugc.aweme.fence.NearbyFenceResponse;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyPageConfig {
    public static final C976390bPG Companion = new C976390bPG();
    public static final C972830bJW<NearbyPageConfig> instanceHelper = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(71));
    public final Lazy cacheData$delegate;
    public Keva keva;
    public final NearbyPageType pageType;
    public NearbyFenceResponse response;
    public volatile ConfigDataWrapper rspConfigData;
    public boolean useFirst;

    @JvmStatic
    public static final NearbyPageConfig getInstance(NearbyPageType nearbyPageType) {
        Companion.getClass();
        return C976390bPG.LIZ(nearbyPageType);
    }

    public final NearbyPageType getPageType() {
        return this.pageType;
    }

    public static final C972830bJW<NearbyPageConfig> getInstanceHelper() {
        Companion.getClass();
        return instanceHelper;
    }

    private final ConfigDataWrapper getCacheData() {
        return (ConfigDataWrapper) this.cacheData$delegate.getValue();
    }

    public final void clearFirstGuide() {
        ConfigDataWrapper configDataDelegate = getConfigDataDelegate();
        if (configDataDelegate != null) {
            configDataDelegate.setNearbyFirstGuide(null);
        }
    }

    public final String diamondTransParam() {
        ConfigDataWrapper configDataDelegate = getConfigDataDelegate();
        if (configDataDelegate != null) {
            return configDataDelegate.getTransParam();
        }
        return null;
    }

    public final String nearbyCapsuleText() {
        ConfigDataWrapper configDataDelegate = getConfigDataDelegate();
        if (configDataDelegate != null) {
            return configDataDelegate.getNearbyCapsuleText();
        }
        return null;
    }

    public final GuideTypeModel nearbyDiamondOfflineGuide() {
        ConfigDataWrapper configDataDelegate = getConfigDataDelegate();
        if (configDataDelegate != null) {
            return configDataDelegate.getNearbyDiamondOfflineGuide();
        }
        return null;
    }

    public final GuideTypeModel nearbySecondGuide() {
        ConfigDataWrapper configDataDelegate = getConfigDataDelegate();
        if (configDataDelegate != null) {
            return configDataDelegate.getNearbySecondGuide();
        }
        return null;
    }

    private final ConfigDataWrapper getConfigDataDelegate() {
        if (C2401111IsM.LIZIZ.z7()) {
            ConfigDataWrapper configDataWrapper = this.rspConfigData;
            if (configDataWrapper == null) {
                return getCacheData();
            }
            return configDataWrapper;
        }
        return null;
    }

    public final boolean needRequestDiamond() {
        Boolean boolValueOf;
        if (this.pageType != NearbyPageType.TAB_NEARBY) {
            return true;
        }
        ConfigDataWrapper configDataDelegate = getConfigDataDelegate();
        if (configDataDelegate != null) {
            boolValueOf = Boolean.valueOf(configDataDelegate.getNeedSkipDiamond());
        } else {
            boolValueOf = null;
        }
        if (!C547560LSt.LIZLLL(boolValueOf, false)) {
            return true;
        }
        return false;
    }

    public final synchronized ConfigDataWrapper parseCache() {
        Object objCreateFailure;
        try {
            objCreateFailure = (ConfigDataWrapper) GsonUtil.getGson().fromJson(this.keva.getString("page_config", ""), ConfigDataWrapper.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.con.api.nea166", "paca", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            return (ConfigDataWrapper) objCreateFailure;
        }
        return null;
    }

    public final PoiHalfScreenFilterConfig poiHalfScreenFilterConfig() {
        String poiHalfScreenFilterConfig;
        Object objCreateFailure;
        ConfigDataWrapper configDataDelegate = getConfigDataDelegate();
        Object obj = null;
        if (configDataDelegate == null || (poiHalfScreenFilterConfig = configDataDelegate.getPoiHalfScreenFilterConfig()) == null) {
            return null;
        }
        try {
            objCreateFailure = (PoiHalfScreenFilterConfig) GsonUtil.getGson().fromJson(poiHalfScreenFilterConfig, PoiHalfScreenFilterConfig.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.con.api.nea166", "poiHalfScreenFilterConfig", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (PoiHalfScreenFilterConfig) obj;
    }

    public final synchronized GuideTypeModel nearbyFirstGuide() {
        GuideTypeModel nearbyFirstGuide;
        GuideTypeModel nearbySecondGuide;
        Boolean boolValueOf;
        ConfigDataWrapper configDataDelegate = getConfigDataDelegate();
        ConfigDataWrapper configDataWrapperCopy = null;
        String nearbyCapsuleText = null;
        if (configDataDelegate != null) {
            nearbyFirstGuide = configDataDelegate.getNearbyFirstGuide();
            if (nearbyFirstGuide != null && C2401111IsM.LIZIZ.z7()) {
                this.useFirst = true;
                ConfigDataWrapper configDataDelegate2 = getConfigDataDelegate();
                if (configDataDelegate2 != null) {
                    ConfigDataWrapper cacheData = getCacheData();
                    if (cacheData != null) {
                        nearbySecondGuide = cacheData.getNearbySecondGuide();
                    } else {
                        nearbySecondGuide = null;
                    }
                    ConfigDataWrapper cacheData2 = getCacheData();
                    if (cacheData2 != null) {
                        boolValueOf = Boolean.valueOf(cacheData2.getNeedSkipDiamond());
                    } else {
                        boolValueOf = null;
                    }
                    boolean zLIZLLL = C547560LSt.LIZLLL(boolValueOf, false);
                    ConfigDataWrapper cacheData3 = getCacheData();
                    if (cacheData3 != null) {
                        nearbyCapsuleText = cacheData3.getNearbyCapsuleText();
                    }
                    configDataWrapperCopy = configDataDelegate2.copy(null, nearbySecondGuide, zLIZLLL, nearbyCapsuleText, configDataDelegate2.transParam, configDataDelegate2.poiHalfScreenFilterConfig, configDataDelegate2.nearbyDiamondOfflineGuide);
                }
                this.keva.storeString("page_config", GsonProtectorUtils.toJson(GsonUtil.getGson(), configDataWrapperCopy));
            }
        } else {
            nearbyFirstGuide = null;
        }
        return nearbyFirstGuide;
    }

    public NearbyPageConfig(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.pageType = pageType;
        this.cacheData$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 91));
        this.keva = C1002590c5W.LIZJ(pageType, "nearby_tfe_page_config_new");
    }

    public final synchronized void doOnFenceResult(NearbyFenceResponse rsp) {
        ConfigDataWrapper configDataWrapper;
        Intrinsics.checkNotNullParameter(rsp, "rsp");
        this.response = rsp;
        if (C2401111IsM.LIZIZ.z7()) {
            ConfigDataWrapper.Companion.getClass();
            this.rspConfigData = new ConfigDataWrapper(rsp.LJLJJLL(), rsp.LJLJLLL(), rsp.LJLL(), rsp.LJLIL(), rsp.LJLZ(), rsp.LJLLJ(), rsp.LJLJJI());
            ConfigDataWrapper configDataWrapper2 = this.rspConfigData;
            ConfigDataWrapper configDataWrapperCopy = null;
            nearbyFirstGuide = null;
            GuideTypeModel nearbyFirstGuide = null;
            if (configDataWrapper2 != null) {
                if (!this.useFirst && (configDataWrapper = this.rspConfigData) != null) {
                    nearbyFirstGuide = configDataWrapper.getNearbyFirstGuide();
                }
                configDataWrapperCopy = configDataWrapper2.copy(nearbyFirstGuide, configDataWrapper2.nearbySecondGuide, configDataWrapper2.needSkipDiamond, configDataWrapper2.nearbyCapsuleText, configDataWrapper2.transParam, configDataWrapper2.poiHalfScreenFilterConfig, configDataWrapper2.nearbyDiamondOfflineGuide);
            }
            this.keva.storeString("page_config", GsonProtectorUtils.toJson(GsonUtil.getGson(), configDataWrapperCopy));
        }
    }
}
