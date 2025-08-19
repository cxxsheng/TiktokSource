package com.bytedance.minigame.merge.appbase.core;

import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.launchcache.meta.TrustExtra;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GameAppInfo implements IAppInfo {
    public static final Companion Companion = new Companion();
    public Boolean curIsLandscape;
    public final Lazy mUniqueId$delegate;
    public MetaInfo metaInfo;
    public Integer minigameType;
    public boolean notRecordRecentUseApps;
    public SchemaInfo schemeInfo;

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public boolean isInteractGame() {
        return false;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public boolean isLiveInteractTool() {
        return false;
    }

    public final Boolean getCurIsLandscape() {
        return this.curIsLandscape;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public MetaInfo getMetaInfo() {
        return this.metaInfo;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public SchemaInfo getSchemeInfo() {
        return this.schemeInfo;
    }

    public boolean isNotRecordRecentUseApps() {
        return this.notRecordRecentUseApps;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public String getUniqueId() {
        return getMUniqueId();
    }

    private final String getMUniqueId() {
        return (String) this.mUniqueId$delegate.getValue();
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public String getAppId() {
        SchemaInfo schemeInfo = getSchemeInfo();
        if (schemeInfo != null) {
            return schemeInfo.getAppId();
        }
        return null;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public String getAppName() {
        String str;
        MetaInfo metaInfo = getMetaInfo();
        if (metaInfo == null || (str = metaInfo.appName) == null) {
            return "";
        }
        return str;
    }

    public final String getAppSummary() {
        String str;
        MetaInfo metaInfo = getMetaInfo();
        if (metaInfo == null || (str = metaInfo.appDesc) == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public int getAuthPass() {
        MetaInfo metaInfo = getMetaInfo();
        if (metaInfo != null) {
            return metaInfo.getAuthPass();
        }
        return 0;
    }

    public String getDomains() {
        String strDomains;
        MetaInfo metaInfo = getMetaInfo();
        if (metaInfo == null || (strDomains = metaInfo.domains()) == null) {
            return "";
        }
        return strDomains;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public String getEntranceForm() {
        String entranceForm;
        SchemaInfo schemeInfo = getSchemeInfo();
        if (schemeInfo == null || (entranceForm = schemeInfo.getEntranceForm()) == null) {
            return "";
        }
        return entranceForm;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public String getExtJson() {
        MetaInfo metaInfo = getMetaInfo();
        if (metaInfo != null) {
            return metaInfo.mExtJson;
        }
        return null;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public String getExtraJson() {
        SchemaInfo schemeInfo = getSchemeInfo();
        if (schemeInfo != null) {
            return schemeInfo.getCustomField(MiPushMessage.KEY_EXTRA);
        }
        return null;
    }

    public int getGetFromType() {
        MetaInfo metaInfo = getMetaInfo();
        if (metaInfo != null) {
            return metaInfo.fromType;
        }
        return 0;
    }

    @Deprecated(message = "use isInnerApp instead")
    public int getInnertype() {
        MetaInfo metaInfo = getMetaInfo();
        if (metaInfo != null) {
            return metaInfo.getInnertype();
        }
        return 0;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public int getIsOpenLocation() {
        MetaInfo metaInfo = getMetaInfo();
        if (metaInfo != null) {
            return metaInfo.isOpenLocation;
        }
        return 0;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public String getIsOuter() {
        String strIsOuter;
        SchemaInfo schemeInfo = getSchemeInfo();
        if (schemeInfo == null || (strIsOuter = schemeInfo.isOuter()) == null) {
            return "";
        }
        return strIsOuter;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public String getLaunchFrom() {
        String launchFrom;
        SchemaInfo schemeInfo = getSchemeInfo();
        if (schemeInfo == null || (launchFrom = schemeInfo.getLaunchFrom()) == null) {
            return "";
        }
        return launchFrom;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public String getLoadingBg() {
        String str;
        MetaInfo metaInfo = getMetaInfo();
        if (metaInfo == null || (str = metaInfo.loadingBg) == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public String getLocation() {
        String location;
        SchemaInfo schemeInfo = getSchemeInfo();
        if (schemeInfo == null || (location = schemeInfo.getLocation()) == null) {
            return "";
        }
        return location;
    }

    public String getMinJssdk() {
        MetaInfo metaInfo = getMetaInfo();
        if (metaInfo != null) {
            return metaInfo.minJssdk;
        }
        return null;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public String getPrivacyPolicyUrl() {
        MetaInfo metaInfo = getMetaInfo();
        if (metaInfo != null) {
            return metaInfo.privacyPolicyUrl;
        }
        return null;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public String getScene() {
        String scene;
        SchemaInfo schemeInfo = getSchemeInfo();
        if (schemeInfo == null || (scene = schemeInfo.getScene()) == null) {
            return "";
        }
        return scene;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public int getShareLevel() {
        MetaInfo metaInfo = getMetaInfo();
        if (metaInfo != null) {
            return metaInfo.shareLevel();
        }
        return 0;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public String getShareTicket() {
        SchemaInfo schemeInfo = getSchemeInfo();
        if (schemeInfo != null) {
            return schemeInfo.getCustomField("shareTicket");
        }
        return null;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public String getSubScene() {
        SchemaInfo schemeInfo = getSchemeInfo();
        if (schemeInfo != null) {
            return schemeInfo.getCustomField("sub_scene");
        }
        return null;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public String getTechType() {
        return String.valueOf(getType());
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public String getToken() {
        SchemaInfo schemeInfo = getSchemeInfo();
        if (schemeInfo != null) {
            return schemeInfo.getToken();
        }
        return null;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public String getTtId() {
        String str;
        MetaInfo metaInfo = getMetaInfo();
        if (metaInfo == null || (str = metaInfo.ttId) == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public String getVersion() {
        String str;
        MetaInfo metaInfo = getMetaInfo();
        if (metaInfo == null || (str = metaInfo.version) == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public long getVersionCode() {
        MetaInfo metaInfo = getMetaInfo();
        if (metaInfo != null) {
            return metaInfo.versionCode;
        }
        return 0L;
    }

    public int getVersionState() {
        MetaInfo metaInfo = getMetaInfo();
        if (metaInfo != null) {
            return metaInfo.versionState();
        }
        return 0;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public SchemaInfo.VersionType getVersionType() {
        SchemaInfo.VersionType versionType;
        SchemaInfo schemeInfo = getSchemeInfo();
        if (schemeInfo == null || (versionType = schemeInfo.getVersionType()) == null) {
            return SchemaInfo.VersionType.current;
        }
        return versionType;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public boolean isAudit() {
        SchemaInfo schemeInfo = getSchemeInfo();
        if (schemeInfo != null) {
            return schemeInfo.isAudit();
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public boolean isCloudNormalGame() {
        if (getMiniGameType() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public boolean isInnerApp() {
        MetaInfo metaInfo = getMetaInfo();
        if (metaInfo == null || metaInfo.getInnertype() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public boolean isLocalDev() {
        SchemaInfo schemeInfo = getSchemeInfo();
        if (schemeInfo != null) {
            return schemeInfo.isLocalDev();
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public boolean isLocalTest() {
        SchemaInfo schemeInfo = getSchemeInfo();
        if (schemeInfo != null) {
            return schemeInfo.isLocalTest();
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public boolean isPreview() {
        SchemaInfo schemeInfo = getSchemeInfo();
        if (schemeInfo != null) {
            return schemeInfo.isPreviewVersion();
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public String getBdpLog() {
        String customField;
        SchemaInfo schemeInfo = getSchemeInfo();
        if (schemeInfo == null || (customField = schemeInfo.getCustomField("bdp_log")) == null) {
            return "";
        }
        return customField;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public String getIndustry() {
        TrustExtra trustExtra;
        String industry;
        MetaInfo metaInfo = getMetaInfo();
        if (metaInfo == null || (trustExtra = metaInfo.trustExtra()) == null || (industry = trustExtra.getIndustry()) == null) {
            return "";
        }
        return industry;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public String getLaunchType() {
        String customField;
        SchemaInfo schemeInfo = getSchemeInfo();
        if (schemeInfo == null || (customField = schemeInfo.getCustomField("launchType")) == null) {
            return "";
        }
        return customField;
    }

    public int getState() {
        Integer numValueOf;
        MetaInfo metaInfo = getMetaInfo();
        if (metaInfo != null) {
            numValueOf = Integer.valueOf(metaInfo.state());
        } else {
            numValueOf = null;
        }
        Intrinsics.checkNotNull(numValueOf);
        return numValueOf.intValue();
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    @Deprecated(message = "to be delete")
    public boolean isGame() {
        SchemaInfo.Host host;
        SchemaInfo schemeInfo = getSchemeInfo();
        if (schemeInfo != null) {
            host = schemeInfo.getHost();
        } else {
            host = null;
        }
        if (host == SchemaInfo.Host.MICROGAME) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public boolean isLandScape() {
        MetaInfo metaInfo;
        Boolean boolValueOf = this.curIsLandscape;
        if (boolValueOf != null || ((metaInfo = getMetaInfo()) != null && (boolValueOf = Boolean.valueOf(metaInfo.isLandScape)) != null)) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public boolean isPlayableGame() {
        SchemaInfo schemeInfo = getSchemeInfo();
        if (schemeInfo == null || schemeInfo.getTechType() != 30) {
            return false;
        }
        return true;
    }

    public GameAppInfo() {
        Boolean boolValueOf;
        MetaInfo metaInfo = getMetaInfo();
        if (metaInfo != null) {
            boolValueOf = Boolean.valueOf(metaInfo.isLandScape);
        } else {
            boolValueOf = null;
        }
        this.curIsLandscape = boolValueOf;
        this.mUniqueId$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(318));
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public String getIcon() {
        String customField;
        String str;
        MetaInfo metaInfo = getMetaInfo();
        if (metaInfo == null || (str = metaInfo.icon) == null || str.length() == 0) {
            SchemaInfo schemeInfo = getSchemeInfo();
            if (schemeInfo == null || (customField = schemeInfo.getCustomField("icon")) == null) {
                return "";
            }
            return customField;
        }
        return str;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public int getType() {
        int i;
        int techType;
        MetaInfo metaInfo = getMetaInfo();
        if (metaInfo != null) {
            i = metaInfo.mixType;
        } else {
            i = -1;
        }
        if (getMetaInfo() != null && i > 0 && i < 3) {
            return 2;
        }
        SchemaInfo schemeInfo = getSchemeInfo();
        if (schemeInfo != null) {
            techType = schemeInfo.getTechType();
        } else {
            techType = 0;
        }
        MetaInfo metaInfo2 = getMetaInfo();
        if (metaInfo2 != null) {
            return metaInfo2.type;
        }
        return techType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appId=");
        sb.append(getAppId());
        sb.append(" appName=");
        sb.append(getAppName());
        sb.append(" version=");
        sb.append(getVersion());
        sb.append('(');
        sb.append(getVersionCode());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public String getGameEngineType() {
        if (!isSCGame() || getMetaInfo() == null) {
            return LiveAudienceAvatarConfig.DEFAULT;
        }
        IBdpScGameService iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
        MetaInfo metaInfo = getMetaInfo();
        Intrinsics.checkNotNull(metaInfo);
        int engineCode = iBdpScGameService.getEngineCode(metaInfo);
        if (engineCode != 1001 && engineCode != 1002) {
            if (engineCode != 2001) {
                if (engineCode != 3001) {
                    if (engineCode != 4001) {
                        if (engineCode != 5001) {
                            return LiveAudienceAvatarConfig.DEFAULT;
                        }
                        return "GodotWebGL";
                    }
                    return "UnrealEngine";
                }
                return "UnityWebGL";
            }
            return "UnityInstantGame";
        }
        return "Unity";
    }

    public int getMiniGameType() {
        Integer num = this.minigameType;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            return num.intValue();
        }
        if (getMetaInfo() == null) {
            return 0;
        }
        IBdpInfraGameService iBdpInfraGameService = (IBdpInfraGameService) BdpManager.getInst().getService(IBdpInfraGameService.class);
        boolean zIsSCGame = isSCGame();
        MetaInfo metaInfo = getMetaInfo();
        Intrinsics.checkNotNull(metaInfo);
        Integer numValueOf = Integer.valueOf(iBdpInfraGameService.getMiniGameType(zIsSCGame, metaInfo.appId, getMetaInfo()));
        this.minigameType = numValueOf;
        Intrinsics.checkNotNull(numValueOf);
        return numValueOf.intValue();
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public boolean isSCGame() {
        if (getMetaInfo() == null) {
            BdpLogger.i("AppInfo", "isSCGame, call invalid, metaInfo is null");
        }
        MetaInfo metaInfo = getMetaInfo();
        if (metaInfo != null && metaInfo.mixType > 0) {
            MetaInfo metaInfo2 = getMetaInfo();
            if (metaInfo2 != null && metaInfo2.mixType == 3) {
                return true;
            }
            MetaInfo metaInfo3 = getMetaInfo();
            if (metaInfo3 != null && metaInfo3.mixType == 4) {
                return true;
            }
            return false;
        }
        SchemaInfo schemeInfo = getSchemeInfo();
        if (schemeInfo != null && schemeInfo.getTechType() == 7) {
            return true;
        }
        return false;
    }

    public final void setCurIsLandscape(Boolean bool) {
        this.curIsLandscape = bool;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public void setMetaInfo(MetaInfo metaInfo) {
        this.metaInfo = metaInfo;
    }

    @Override // com.bytedance.bdp.appbase.core.IAppInfo
    public void setSchemeInfo(SchemaInfo schemaInfo) {
        this.schemeInfo = schemaInfo;
    }
}
