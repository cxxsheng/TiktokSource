package com.bytedance.iesgurd.meta;

import X.C1352100lBF;
import X.C1557510qWY;
import X.C1559850qaK;
import X.C1560440qbH;
import X.C1560560qbT;
import X.InterfaceC1560510qbO;
import com.bytedance.geckox.AppSettingsManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.Resources;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.iesgurd.core.BlockType;
import com.bytedance.iesgurd.core.ReqType;
import com.bytedance.iesgurd.model.DeploymentsData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class PrepareMeta {

    @SerializedName("access_key")
    public String accessKey;
    public boolean alwaysOnDemand;
    public String apiVersion;
    public BlockType blockType;

    @SerializedName("channel_name")
    public String channel;
    public File destDir;

    @SerializedName("download_delay")
    public final long downloadDelay;
    public File downloadFile;

    @SerializedName("package")
    public PrepareMetaPackage fullPackage;
    public String fullPatchStr;

    @SerializedName("group_name")
    public String groupName;

    @SerializedName("groups")
    public List<String> groups;

    @SerializedName("hash_version")
    public String hashVersion;
    public boolean ignoreBlockList;
    public boolean ignoreStorage;
    public boolean inQueue;
    public boolean isRetry;
    public boolean isSingleFile;
    public long localVersion;
    public long localVersionOld;
    public String logId;
    public ReqType metaReqType;

    @SerializedName("need_app_log")
    public final boolean needAppLog;
    public int notUsePatchReason;
    public long odlCDNReceivedBytes;
    public long odlDuration;
    public String odlFallbackReason;
    public long odlP2PReceivedBytes;
    public String odlUseUrl;
    public boolean onDemand;

    @SerializedName("on_demand")
    public final int onDemandEnum;
    public long originCDNDuration;
    public long originCDNReceivedBytes;
    public UpdatePackage pack;

    @SerializedName("patch")
    public PrepareMetaPackage patch;
    public String preTriggerChannel;
    public ReqType reqType;

    @SerializedName("resource_type")
    public final String resourceType;
    public C1560440qbH statisticModel;
    public long timeAddQueue;
    public long timeUpdateStart;
    public InterfaceC1560510qbO updateBuffer;
    public int updatePriority;
    public boolean updateWithPatch;
    public File updatingDir;

    @SerializedName("use_pcdn")
    public final boolean usePcdn;

    @SerializedName("use_zstd")
    public boolean useZstd;
    public long version;

    public final String getAccessKey() {
        return this.accessKey;
    }

    public final boolean getAlwaysOnDemand() {
        return this.alwaysOnDemand;
    }

    public final String getApiVersion() {
        return this.apiVersion;
    }

    public final BlockType getBlockType() {
        return this.blockType;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final long getDownloadDelay() {
        return this.downloadDelay;
    }

    public final PrepareMetaPackage getFullPackage() {
        return this.fullPackage;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final List<String> getGroups() {
        return this.groups;
    }

    public final String getHashVersion() {
        return this.hashVersion;
    }

    public final boolean getIgnoreBlockList() {
        return this.ignoreBlockList;
    }

    public final boolean getIgnoreStorage() {
        return this.ignoreStorage;
    }

    public final boolean getInQueue() {
        return this.inQueue;
    }

    public final long getLocalVersion() {
        return this.localVersion;
    }

    public final long getLocalVersionOld() {
        return this.localVersionOld;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final boolean getNeedAppLog() {
        return this.needAppLog;
    }

    public final int getNotUsePatchReason() {
        return this.notUsePatchReason;
    }

    public final boolean getOnDemand() {
        return this.onDemand;
    }

    public final PrepareMetaPackage getPatch() {
        return this.patch;
    }

    public final String getPreTriggerChannel() {
        return this.preTriggerChannel;
    }

    public final ReqType getReqType() {
        return this.reqType;
    }

    public final C1560440qbH getStatisticModel() {
        return this.statisticModel;
    }

    public final long getTimeAddQueue() {
        return this.timeAddQueue;
    }

    public final long getTimeUpdateStart() {
        return this.timeUpdateStart;
    }

    public final InterfaceC1560510qbO getUpdateBuffer() {
        return this.updateBuffer;
    }

    public final int getUpdatePriority() {
        return this.updatePriority;
    }

    public final boolean getUpdateWithPatch() {
        return this.updateWithPatch;
    }

    public final boolean getUsePcdn() {
        return this.usePcdn;
    }

    public final boolean getUseZstd() {
        return this.useZstd;
    }

    public final boolean isRetry() {
        return this.isRetry;
    }

    public final boolean isSingleFile() {
        return this.isSingleFile;
    }

    public final void ignoreBlocks() {
        this.ignoreStorage = true;
        this.ignoreBlockList = true;
    }

    public final File getDestDir() {
        File file = this.destDir;
        if (file == null) {
            Intrinsics.throwUninitializedPropertyAccessException("destDir");
        }
        return file;
    }

    public final File getDownloadFile() {
        File file = this.downloadFile;
        if (file == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadFile");
        }
        return file;
    }

    public final UpdatePackage getPack() {
        UpdatePackage updatePackage = this.pack;
        if (updatePackage == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pack");
        }
        return updatePackage;
    }

    public final File getUpdatingDir() {
        File file = this.updatingDir;
        if (file == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updatingDir");
        }
        return file;
    }

    public final long getVersion() {
        PrepareMetaPackage prepareMetaPackage = this.fullPackage;
        if (prepareMetaPackage != null) {
            return prepareMetaPackage.getId();
        }
        return this.version;
    }

    public final PrepareMetaPackage getPackage() {
        PrepareMetaPackage prepareMetaPackage;
        if (!this.updateWithPatch ? (prepareMetaPackage = this.fullPackage) == null : (prepareMetaPackage = this.patch) == null) {
            Intrinsics.throwNpe();
        }
        return prepareMetaPackage;
    }

    private final void uploadPrepareMeta() throws JSONException {
        UltraUpdateResource ultraUpdateResource;
        JSONObject jSONObject = new JSONObject();
        putCommonData(jSONObject);
        if (this.usePcdn) {
            jSONObject.put("use_pcdn", 1);
        }
        PrepareMetaPackage prepareMetaPackage = this.fullPackage;
        if (prepareMetaPackage != null && (ultraUpdateResource = prepareMetaPackage.getUltraUpdateResource()) != null) {
            jSONObject.put("ultra_update_resource", ultraUpdateResource.toString());
        }
        C1559850qaK.LIZJ("geckosdk_prepare_meta_stats", jSONObject);
    }

    public final boolean checkOnDemandWhenUpdate() {
        updateOnDemandBySettings();
        if (!this.onDemand) {
            return false;
        }
        String str = this.accessKey;
        String str2 = this.channel;
        if (!this.alwaysOnDemand && C1557510qWY.LIZIZ(str, str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('-');
            sb.append(str2);
            sb.append(" used, do update");
            GeckoLogger.LIZ(StringBuilderCache.release(sb));
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.accessKey);
        sb.append('-');
        sb.append(this.channel);
        sb.append('-');
        sb.append(getVersion());
        sb.append('-');
        sb.append(this.fullPatchStr);
        return StringBuilderCache.release(sb);
    }

    public PrepareMeta() {
        this.accessKey = "";
        this.channel = "";
        this.resourceType = "";
        this.useZstd = true;
        this.hashVersion = "";
        ReqType reqType = ReqType.NONE;
        this.metaReqType = reqType;
        this.reqType = reqType;
        this.updatePriority = -1;
        this.fullPatchStr = "full";
        this.odlUseUrl = "";
        this.odlDuration = -1L;
        this.odlP2PReceivedBytes = -1L;
        this.odlCDNReceivedBytes = -1L;
        this.originCDNDuration = -1L;
        this.originCDNReceivedBytes = -1L;
    }

    private final boolean isOccasionUpdate() {
        ReqType reqType = this.reqType;
        if (reqType != ReqType.POLLING && reqType != ReqType.QUEUE) {
            return false;
        }
        Map<String, Map<String, DeploymentsData>> map = C1352100lBF.LIZ;
        synchronized (map) {
            Iterator it = ((HashMap) map).values().iterator();
            while (it.hasNext()) {
                DeploymentsData deploymentsData = (DeploymentsData) ((Map) it.next()).get(getAccessKey());
                if (deploymentsData != null && deploymentsData.isHit(getGroups(), getChannel())) {
                    return true;
                }
            }
            return false;
        }
    }

    private final void updateOnDemandBySettings() {
        Map<String, Resources> mapLIZIZ;
        Resources resources;
        AppSettingsManager appSettingsManagerInst = AppSettingsManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(appSettingsManagerInst, "AppSettingsManager.inst()");
        AppSettingsManager.IGeckoAppSettings geckoAppSettings = appSettingsManagerInst.getGeckoAppSettings();
        if (geckoAppSettings != null && geckoAppSettings.LIZJ() != 0 && (mapLIZIZ = geckoAppSettings.LIZIZ()) != null && !mapLIZIZ.isEmpty() && (resources = geckoAppSettings.LIZIZ().get(this.accessKey)) != null) {
            if ((resources.getChannels() == null && resources.getGroups() == null) || !resources.isHit$geckox_noasanRelease(this.groups, this.channel)) {
                return;
            }
            if (geckoAppSettings.LIZJ() == 1) {
                this.onDemand = true;
            } else {
                if (geckoAppSettings.LIZJ() != 2) {
                    return;
                }
                this.onDemand = true;
                this.alwaysOnDemand = true;
            }
        }
    }

    public final String checkValid() {
        String str;
        String str2 = this.accessKey;
        if (str2 != null && str2.length() != 0 && (str = this.channel) != null && str.length() != 0 && getVersion() > 0) {
            PrepareMetaPackage prepareMetaPackage = this.fullPackage;
            if (prepareMetaPackage != null && !prepareMetaPackage.checkValid()) {
                return String.valueOf(this.fullPackage);
            }
            PrepareMetaPackage prepareMetaPackage2 = this.patch;
            if (prepareMetaPackage2 != null && !prepareMetaPackage2.checkValid()) {
                return String.valueOf(this.patch);
            }
            return null;
        }
        return toString();
    }

    public final void upload() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        putCommonData(jSONObject);
        jSONObject.put("time_update_start", this.timeUpdateStart);
        jSONObject.put("dur_wait_download", this.timeUpdateStart - this.timeAddQueue);
        jSONObject.put("meta_req_type", this.metaReqType.getType());
        long j = this.localVersionOld;
        if (j != 0) {
            jSONObject.put("local_version_old", j);
        }
        int i = this.notUsePatchReason;
        if (i != 0) {
            jSONObject.put("not_use_patch_reason", i);
        }
        Long lValueOf = null;
        if (this.updateWithPatch) {
            PrepareMetaPackage prepareMetaPackage = this.patch;
            if (prepareMetaPackage != null) {
                lValueOf = Long.valueOf(prepareMetaPackage.getLength());
            }
            jSONObject.put("package_size", lValueOf);
        } else {
            PrepareMetaPackage prepareMetaPackage2 = this.fullPackage;
            if (prepareMetaPackage2 != null) {
                lValueOf = Long.valueOf(prepareMetaPackage2.getLength());
            }
            jSONObject.put("package_size", lValueOf);
        }
        C1560440qbH c1560440qbH = this.statisticModel;
        if (c1560440qbH != null) {
            jSONObject.put("update_result", !c1560440qbH.LIZ ? 1 : 0);
            long j2 = c1560440qbH.LIZIZ;
            if (j2 > 0) {
                jSONObject.put("dur_total", j2);
            }
            long j3 = c1560440qbH.LIZJ;
            if (j3 > 0) {
                jSONObject.put("dur_last_stage", j3);
            }
            long j4 = c1560440qbH.LIZLLL;
            if (j4 > 0) {
                jSONObject.put("dur_download", j4);
            }
            long j5 = c1560440qbH.LJ;
            if (j5 > 0) {
                jSONObject.put("dur_download_last_time", j5);
            }
            long j6 = c1560440qbH.LJFF;
            if (j6 > 0) {
                jSONObject.put("dur_active", j6);
            }
            long j7 = c1560440qbH.LJI;
            if (j7 > 0) {
                jSONObject.put("dur_unzip", j7);
            }
            long j8 = c1560440qbH.LJII;
            if (j8 > 0) {
                jSONObject.put("dur_decompress_zstd", j8);
            }
            long j9 = c1560440qbH.LJIIIIZZ;
            if (j9 > 0) {
                jSONObject.put("dur_bytepatch", j9);
            }
            long j10 = c1560440qbH.LJIIIZ;
            if (j10 > 0) {
                jSONObject.put("dur_zip_patch", j10);
            }
            for (C1560560qbT c1560560qbT : ((HashMap) c1560440qbH.LJIIJ).values()) {
                c1560560qbT.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c1560560qbT.LJI);
                sb.append("result");
                jSONObject.put(StringBuilderCache.release(sb), !c1560560qbT.LIZ ? 1 : 0);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c1560560qbT.LJI);
                sb2.append("url");
                jSONObject.put(StringBuilderCache.release(sb2), c1560560qbT.LIZLLL);
                String str = c1560560qbT.LIZJ;
                if (str != null && str.length() != 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(c1560560qbT.LJI);
                    sb3.append("err_msg");
                    jSONObject.put(StringBuilderCache.release(sb3), c1560560qbT.LIZJ);
                }
                if (c1560560qbT.LIZIZ != 0) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(c1560560qbT.LJI);
                    sb4.append("err_code");
                    jSONObject.put(StringBuilderCache.release(sb4), c1560560qbT.LIZIZ);
                }
                if (c1560560qbT.LJ > 0) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(c1560560qbT.LJI);
                    sb5.append("download_failed_times");
                    jSONObject.put(StringBuilderCache.release(sb5), c1560560qbT.LJ);
                }
            }
        }
        String str2 = this.preTriggerChannel;
        if (str2 != null) {
            jSONObject.put("pre_trigger_channel", str2);
        }
        if (this.isRetry) {
            jSONObject.put("is_retry", 1);
        }
        if (this.usePcdn) {
            jSONObject.put("should_use_odl", 1);
            String str3 = this.odlFallbackReason;
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("odl_fallback_reason", str3);
            jSONObject.put("odl_use_url", this.odlUseUrl);
            jSONObject.put("odl_duration", this.odlDuration);
            jSONObject.put("odl_p2p_received_bytes", this.odlP2PReceivedBytes);
            jSONObject.put("odl_cdn_received_bytes", this.odlCDNReceivedBytes);
            jSONObject.put("origin_cdn_duration", this.originCDNDuration);
            jSONObject.put("origin_cdn_received_bytes", this.originCDNReceivedBytes);
        }
        C1559850qaK.LIZJ("geckosdk_update_aggr_stats", jSONObject);
    }

    public final void setAccessKey(String str) {
        this.accessKey = str;
    }

    public final void setAlwaysOnDemand(boolean z) {
        this.alwaysOnDemand = z;
    }

    public final void setApiVersion(String str) {
        this.apiVersion = str;
    }

    public final void setBlockType(BlockType blockType) {
        this.blockType = blockType;
    }

    public final void setChannel(String str) {
        this.channel = str;
    }

    public final void setDestDir(File file) {
        this.destDir = file;
    }

    public final void setDownloadFile(File file) {
        this.downloadFile = file;
    }

    public final void setFullPackage(PrepareMetaPackage prepareMetaPackage) {
        this.fullPackage = prepareMetaPackage;
    }

    public final void setGroupName(String str) {
        this.groupName = str;
    }

    public final void setGroups(List<String> list) {
        this.groups = list;
    }

    public final void setHashVersion(String str) {
        this.hashVersion = str;
    }

    public final void setInQueue(boolean z) {
        this.inQueue = z;
    }

    public final void setLocalVersion(long j) {
        this.localVersion = j;
    }

    public final void setLocalVersionOld(long j) {
        this.localVersionOld = j;
    }

    public final void setLogId(String str) {
        this.logId = str;
    }

    public final void setNotUsePatchReason(int i) {
        this.notUsePatchReason = i;
    }

    public final void setOnDemand(boolean z) {
        this.onDemand = z;
    }

    public final void setPack(UpdatePackage updatePackage) {
        this.pack = updatePackage;
    }

    public final void setPatch(PrepareMetaPackage prepareMetaPackage) {
        this.patch = prepareMetaPackage;
    }

    public final void setPreTriggerChannel(String str) {
        this.preTriggerChannel = str;
    }

    public final void setReqType(ReqType reqType) {
        this.reqType = reqType;
    }

    public final void setRetry(boolean z) {
        this.isRetry = z;
    }

    public final void setSingleFile(boolean z) {
        this.isSingleFile = z;
    }

    public final void setStatisticModel(C1560440qbH c1560440qbH) {
        this.statisticModel = c1560440qbH;
    }

    public final void setTimeAddQueue(long j) {
        this.timeAddQueue = j;
    }

    public final void setTimeUpdateStart(long j) {
        this.timeUpdateStart = j;
    }

    public final void setUpdateBuffer(InterfaceC1560510qbO interfaceC1560510qbO) {
        this.updateBuffer = interfaceC1560510qbO;
    }

    public final void setUpdatePriority(int i) {
        this.updatePriority = i;
    }

    public final void setUpdatingDir(File file) {
        this.updatingDir = file;
    }

    public final void setUseZstd(boolean z) {
        this.useZstd = z;
    }

    public final void setVersion(long j) {
        this.version = j;
    }

    public final void setUpdateWithPatch(boolean z) {
        String str;
        if (z) {
            str = "patch";
        } else {
            str = "full";
        }
        this.fullPatchStr = str;
        this.updateWithPatch = z;
    }

    private final void putCommonData(JSONObject jSONObject) throws JSONException {
        jSONObject.put("access_key", this.accessKey);
        jSONObject.put("channel", this.channel);
        jSONObject.put("req_type", this.reqType.getType());
        jSONObject.put("id", getVersion());
        jSONObject.put("is_zstd", this.useZstd ? 1 : 0);
        jSONObject.put("api_version", this.apiVersion);
        jSONObject.put("update_priority", this.updatePriority);
        jSONObject.put("hash_version", this.hashVersion);
        if (this.isSingleFile) {
            jSONObject.put("is_single_file", 1);
        }
        String str = this.groupName;
        if (str != null) {
            jSONObject.put("group_name", str);
        }
        String str2 = this.logId;
        if (str2 != null && str2.length() != 0) {
            jSONObject.put("x_tt_logid", this.logId);
        }
        long j = this.localVersion;
        if (j != 0) {
            jSONObject.put("local_version", j);
        }
        PrepareMetaPackage prepareMetaPackage = this.patch;
        if (prepareMetaPackage != null) {
            jSONObject.put("patch_id", prepareMetaPackage.getId());
        }
        BlockType blockType = this.blockType;
        if (blockType != null) {
            jSONObject.put("block_type", blockType.getType());
        }
        long j2 = this.downloadDelay;
        if (j2 > 0) {
            jSONObject.put("download_delay", j2);
        }
        List<String> list = this.groups;
        if (list != null) {
            jSONObject.put("groups", list.toString());
        }
    }

    public final void initByRequest(ReqType reqType) {
        Long lValueOf;
        this.pack = new UpdatePackage(this.accessKey, this.channel, getVersion());
        this.reqType = reqType;
        this.metaReqType = reqType;
        this.isSingleFile = Intrinsics.areEqual(this.resourceType, "UNCOMPRESSED_SINGLE_FILE");
        int i = this.onDemandEnum;
        if (i == 1) {
            this.onDemand = true;
        } else if (i == 2) {
            this.onDemand = true;
            this.alwaysOnDemand = true;
        }
        if (this.needAppLog) {
            updateBlockType(false);
            uploadPrepareMeta();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepare_meta: ");
        sb.append(this.accessKey);
        sb.append('-');
        sb.append(this.channel);
        sb.append('-');
        sb.append(getVersion());
        sb.append('-');
        sb.append(this.groups);
        sb.append('-');
        sb.append(this.blockType);
        sb.append('-');
        PrepareMetaPackage prepareMetaPackage = this.patch;
        if (prepareMetaPackage != null) {
            lValueOf = Long.valueOf(prepareMetaPackage.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append('-');
        sb.append("delay:");
        sb.append(this.downloadDelay);
        sb.append("-onDemandEnum:");
        sb.append(this.onDemandEnum);
        sb.append("-onDemand:");
        sb.append(this.onDemand);
        sb.append("-alwaysOnDemand:");
        sb.append(this.alwaysOnDemand);
        sb.append(']');
        GeckoLogger.LIZ(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateBlockType(boolean r12) {
        /*
            r11 = this;
            com.bytedance.iesgurd.core.BlockType r2 = r11.blockType
            r0 = 0
            r11.blockType = r0
            boolean r0 = r11.checkOnDemandWhenUpdate()
            if (r0 == 0) goto L42
            com.bytedance.iesgurd.core.BlockType r0 = com.bytedance.iesgurd.core.BlockType.LAZY_UPDATE
            r11.blockType = r0
        Lf:
            if (r12 == 0) goto L41
            com.bytedance.iesgurd.core.BlockType r0 = r11.blockType
            if (r0 == r2) goto L41
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r11.accessKey
            r1.append(r0)
            r0 = 95
            r1.append(r0)
            java.lang.String r0 = r11.channel
            r1.append(r0)
            java.lang.String r0 = " block type from "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = " to "
            r1.append(r0)
            com.bytedance.iesgurd.core.BlockType r0 = r11.blockType
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.geckox.logger.GeckoLogger.LIZ(r0)
        L41:
            return
        L42:
            java.util.Map<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.geckox.policy.meta.MetaDataItemNew>> r0 = X.C1560330qb6.LIZ
            long r6 = java.lang.System.currentTimeMillis()
            java.lang.String r3 = r11.getAccessKey()
            com.bytedance.geckox.AppSettingsManager r1 = com.bytedance.geckox.AppSettingsManager.inst()
            java.lang.String r0 = "AppSettingsManager.inst()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            java.util.Map r0 = r1.getCleanGroupMap()
            if (r0 == 0) goto L91
            java.lang.Object r5 = r0.get(r3)
            if (r5 == 0) goto L91
            java.util.concurrent.ConcurrentHashMap r4 = X.C1560330qb6.LJ(r3)
            if (r4 == 0) goto L91
            java.lang.String r1 = r11.getChannel()
            java.util.List r0 = r11.getGroups()
            if (r0 == 0) goto Lba
            boolean r0 = r0.contains(r5)
            if (r0 == 0) goto Lba
            java.lang.Object r0 = r4.get(r1)
            if (r0 != 0) goto L9d
            com.bytedance.geckox.policy.meta.MetaDataItemNew r5 = new com.bytedance.geckox.policy.meta.MetaDataItemNew
            r9 = 0
            r8 = 1
            r5.<init>(r6, r8, r9)
            r4.put(r1, r5)
            java.util.Map<java.lang.String, java.lang.Boolean> r1 = X.C1560330qb6.LIZJ
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            r1.put(r3, r0)
        L91:
            boolean r0 = r11.isOccasionUpdate()
            if (r0 == 0) goto Lcd
            com.bytedance.iesgurd.core.BlockType r0 = com.bytedance.iesgurd.core.BlockType.OCCASION_UPDATE
            r11.blockType = r0
            goto Lf
        L9d:
            boolean r0 = r11.getInQueue()
            if (r0 != 0) goto L91
            java.lang.Object r0 = r4.get(r1)
            if (r0 != 0) goto Lac
            kotlin.jvm.internal.Intrinsics.throwNpe()
        Lac:
            com.bytedance.geckox.policy.meta.MetaDataItemNew r0 = (com.bytedance.geckox.policy.meta.MetaDataItemNew) r0
            boolean r0 = r0.getAllowUpdate()
            if (r0 != 0) goto L91
            com.bytedance.iesgurd.core.BlockType r0 = com.bytedance.iesgurd.core.BlockType.CLEAN_BLOCKLIST
            r11.blockType = r0
            goto Lf
        Lba:
            java.lang.Object r0 = r4.get(r1)
            if (r0 == 0) goto L91
            r4.remove(r1)
            java.util.Map<java.lang.String, java.lang.Boolean> r1 = X.C1560330qb6.LIZJ
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            r1.put(r3, r0)
            goto L91
        Lcd:
            boolean r0 = X.C1560380qbB.LIZ(r11)
            if (r0 != 0) goto Lf
            com.bytedance.iesgurd.core.BlockType r0 = com.bytedance.iesgurd.core.BlockType.LOW_STORAGE
            r11.blockType = r0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.iesgurd.meta.PrepareMeta.updateBlockType(boolean):void");
    }

    public PrepareMeta(String str, String str2) {
        this.accessKey = "";
        this.channel = "";
        this.resourceType = "";
        this.useZstd = true;
        this.hashVersion = "";
        ReqType reqType = ReqType.NONE;
        this.metaReqType = reqType;
        this.reqType = reqType;
        this.updatePriority = -1;
        this.fullPatchStr = "full";
        this.odlUseUrl = "";
        this.odlDuration = -1L;
        this.odlP2PReceivedBytes = -1L;
        this.odlCDNReceivedBytes = -1L;
        this.originCDNDuration = -1L;
        this.originCDNReceivedBytes = -1L;
        this.channel = str2;
        this.accessKey = str;
        this.pack = new UpdatePackage(str, str2, 0L);
    }
}
