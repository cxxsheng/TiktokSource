package com.bytedance.iesgurd.model;

import X.C1559740qa9;
import X.C1559840qaJ;
import X.C1559850qaK;
import X.C1560190qas;
import X.C1560340qb7;
import X.C1560390qbC;
import android.util.Pair;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.iesgurd.core.EventSubType;
import com.bytedance.iesgurd.core.ReqType;
import com.bytedance.iesgurd.meta.ChannelMeta;
import com.bytedance.iesgurd.meta.PrepareMeta;
import com.bytedance.iesgurd.meta.PrepareMetaManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class RequestBodyUpdate extends RequestBodyBase {
    public static final C1559840qaJ Companion = new Object() { // from class: X.0qaJ
    };
    public static final ConcurrentHashMap<String, Boolean> checkDirFinish = new ConcurrentHashMap<>();

    @SerializedName("deployments")
    public Map<String, DeploymentsData> deployments;

    @SerializedName("local")
    public final Map<String, Map<String, LocalData>> local;

    public static final class LocalData {

        @SerializedName("available_meta_id")
        public Long availableMetaId;

        @SerializedName("forbidden")
        public Integer forbidden;

        @SerializedName("hash_version")
        public String hashVersion = "";

        @SerializedName("prepare_meta_id")
        public Long prepareMetaId;

        public final Long getAvailableMetaId() {
            return this.availableMetaId;
        }

        public final Integer getForbidden() {
            return this.forbidden;
        }

        public final String getHashVersion() {
            return this.hashVersion;
        }

        public final Long getPrepareMetaId() {
            return this.prepareMetaId;
        }

        public final void setAvailableMetaId(Long l) {
            this.availableMetaId = l;
        }

        public final void setForbidden(Integer num) {
            this.forbidden = num;
        }

        public final void setHashVersion(String str) {
            this.hashVersion = str;
        }

        public final void setPrepareMetaId(Long l) {
            this.prepareMetaId = l;
        }
    }

    public final Map<String, DeploymentsData> getDeployments() {
        return this.deployments;
    }

    public final void initCustom() {
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        initCustom(CollectionsKt___CollectionsKt.toList(geckoGlobalManagerInst.getAccessKeyDirs().keySet()), null, null);
    }

    public final Map<String, Map<String, Long>> getLocalVersions() {
        HashMap map = new HashMap();
        for (Map.Entry<String, Map<String, LocalData>> entry : this.local.entrySet()) {
            map.put(entry.getKey(), new HashMap());
            for (Map.Entry<String, LocalData> entry2 : entry.getValue().entrySet()) {
                Long availableMetaId = entry2.getValue().getAvailableMetaId();
                if (availableMetaId != null) {
                    long jLongValue = availableMetaId.longValue();
                    Object obj = map.get(entry.getKey());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    ((Map) obj).put(entry2.getKey(), Long.valueOf(jLongValue));
                }
            }
        }
        return map;
    }

    public final Map<String, List<Pair<String, Long>>> getRequestMap() {
        HashMap map = new HashMap();
        for (Map.Entry<String, Map<String, LocalData>> entry : this.local.entrySet()) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, LocalData> entry2 : entry.getValue().entrySet()) {
                Long availableMetaId = entry2.getValue().getAvailableMetaId();
                if (availableMetaId != null) {
                    arrayList.add(new Pair(entry2.getKey(), Long.valueOf(availableMetaId.longValue())));
                }
            }
            map.put(entry.getKey(), CollectionsKt___CollectionsKt.toList(arrayList));
        }
        return MapsKt__MapsKt.toMap(map);
    }

    public final String getSortedDeployments() {
        String sortString;
        StringBuilder sb = new StringBuilder();
        for (String str : CollectionsKt___CollectionsKt.sorted(this.deployments.keySet())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append('-');
            DeploymentsData deploymentsData = this.deployments.get(str);
            if (deploymentsData != null) {
                sortString = deploymentsData.getSortString();
            } else {
                sortString = null;
            }
            sb2.append(sortString);
            sb.append(StringBuilderCache.release(sb2));
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
        return string;
    }

    public final void initLocalVersionByDeployments() {
        List<String> channels;
        boolean z;
        List<String> listLIZJ = C1560390qbC.LJIIIIZZ.LIZJ();
        for (String str : this.deployments.keySet()) {
            if (listLIZJ == null || !listLIZJ.contains(str)) {
                HashMap map = new HashMap();
                DeploymentsData deploymentsData = this.deployments.get(str);
                if (deploymentsData != null && (channels = deploymentsData.getChannels()) != null) {
                    for (String str2 : channels) {
                        LocalData localData = new LocalData();
                        PrepareMeta prepareMetaLIZIZ = PrepareMetaManager.LIZIZ(str, str2);
                        if (prepareMetaLIZIZ != null) {
                            localData.setPrepareMetaId(Long.valueOf(prepareMetaLIZIZ.getVersion()));
                            localData.setHashVersion(prepareMetaLIZIZ.getHashVersion());
                            z = true;
                        } else {
                            z = false;
                        }
                        ChannelMeta channelMetaLIZJ = C1560340qb7.LIZJ(str, str2);
                        if (channelMetaLIZJ != null && channelMetaLIZJ.getId() != null) {
                            localData.setAvailableMetaId(channelMetaLIZJ.getId());
                            if (channelMetaLIZJ.getForbidden()) {
                                localData.setForbidden(1);
                            }
                        } else if (z) {
                        }
                        map.put(str2, localData);
                    }
                }
                if (!map.isEmpty()) {
                    this.local.put(str, map);
                }
            }
        }
    }

    private final void initLocalVersion() {
        boolean z;
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        Map<String, String> accessKeyDirs = geckoGlobalManagerInst.getAccessKeyDirs();
        List<String> listLIZJ = C1560390qbC.LJIIIIZZ.LIZJ();
        for (String accessKey : accessKeyDirs.keySet()) {
            if (listLIZJ == null || !listLIZJ.contains(accessKey)) {
                HashMap map = new HashMap();
                Intrinsics.checkExpressionValueIsNotNull(accessKey, "accessKey");
                Map mapLIZ = PrepareMetaManager.LIZ(accessKey);
                if (mapLIZ != null) {
                    for (Map.Entry entry : mapLIZ.entrySet()) {
                        LocalData localData = new LocalData();
                        localData.setPrepareMetaId(Long.valueOf(((PrepareMeta) entry.getValue()).getVersion()));
                        localData.setHashVersion(((PrepareMeta) entry.getValue()).getHashVersion());
                        map.put(entry.getKey(), localData);
                    }
                }
                ConcurrentHashMap<String, Boolean> concurrentHashMap = checkDirFinish;
                Boolean bool = concurrentHashMap.get(accessKey);
                Boolean bool2 = Boolean.TRUE;
                if (!Intrinsics.areEqual(bool, bool2)) {
                    concurrentHashMap.put(accessKey, bool2);
                    z = true;
                } else {
                    z = false;
                }
                File file = new File(accessKeyDirs.get(accessKey), accessKey);
                Map map2 = (Map) ((ConcurrentHashMap) C1560340qb7.LIZJ).get(accessKey);
                if (map2 != null) {
                    for (Map.Entry entry2 : map2.entrySet()) {
                        String str = (String) entry2.getKey();
                        Long id = ((ChannelMeta) entry2.getValue()).getId();
                        if (id != null) {
                            long jLongValue = id.longValue();
                            if (z && !new File(new File(file, str), String.valueOf(jLongValue)).exists()) {
                                C1559850qaK.LIZIZ(EventSubType.META_CHECK_DIR_ERROR, accessKey, str, entry2.toString());
                                C1560340qb7.LJFF(accessKey, str);
                            } else {
                                LocalData localData2 = (LocalData) map.get(str);
                                if (localData2 == null) {
                                    localData2 = new LocalData();
                                    map.put(str, localData2);
                                }
                                localData2.setAvailableMetaId(Long.valueOf(jLongValue));
                                if (((ChannelMeta) entry2.getValue()).getForbidden()) {
                                    localData2.setForbidden(1);
                                }
                            }
                        }
                    }
                }
                if (!map.isEmpty()) {
                    this.local.put(accessKey, map);
                }
            }
        }
    }

    public final void setDeployments(Map<String, DeploymentsData> map) {
        this.deployments = map;
    }

    public final void initCustom(List<String> list) {
        initCustom(list, null, null);
    }

    public RequestBodyUpdate(ReqType reqType) {
        super(reqType);
        this.deployments = new HashMap();
        this.local = new HashMap();
        if (reqType != ReqType.BYTESYNC) {
            initLocalVersion();
        }
    }

    public final Long getLocalVersion(String str, String str2) {
        LocalData localData;
        Map<String, LocalData> map = this.local.get(str);
        if (map != null && (localData = map.get(str2)) != null) {
            return localData.getAvailableMetaId();
        }
        return null;
    }

    public final void initCustom(List<String> list, C1559740qa9 c1559740qa9, OptionCheckUpdateParams optionCheckUpdateParams) {
        String str;
        Map<String, Map<String, Object>> customParam;
        Map<String, Object> map;
        Map<String, String> map2;
        Set<String> set = C1560190qas.LIZ;
        Map<String, ConcurrentHashMap<String, String>> map3 = C1560190qas.LIZIZ;
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        GeckoGlobalConfig globalConfig = geckoGlobalManagerInst.getGlobalConfig();
        for (String str2 : list) {
            HashMap map4 = new HashMap();
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((ConcurrentHashMap) map3).get(str2);
            if (concurrentHashMap != null) {
                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                    map4.put(entry.getKey(), entry.getValue());
                }
            }
            CharSequence charSequence = (CharSequence) map4.get("business_version");
            if ((charSequence == null || charSequence.length() == 0) && globalConfig != null) {
                String appVersion = globalConfig.getAppVersion();
                Intrinsics.checkExpressionValueIsNotNull(appVersion, "globalConfig.appVersion");
                map4.put("business_version", appVersion);
            }
            if (c1559740qa9 != null) {
                str = c1559740qa9.LJI;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str2, str) && (map2 = c1559740qa9.LJIILJJIL) != null) {
                map4.putAll(map2);
            }
            if (optionCheckUpdateParams != null && (customParam = optionCheckUpdateParams.getCustomParam()) != null && (map = customParam.get(str2)) != null) {
                for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                    String key = entry2.getKey();
                    Intrinsics.checkExpressionValueIsNotNull(key, "it.key");
                    map4.put(key, entry2.getValue().toString());
                }
            }
            getCustom().put(str2, map4);
        }
    }
}
