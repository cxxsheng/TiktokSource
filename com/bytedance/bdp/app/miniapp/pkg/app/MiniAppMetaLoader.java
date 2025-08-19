package com.bytedance.bdp.app.miniapp.pkg.app;

import X.C0IX2;
import X.C593302Cy;
import X.C593402Cz;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaSource;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgAbTestHelper;
import com.bytedance.bdp.app.miniapp.pkg.requester.MiniAppMetaRequester;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.appbase.network.dns.NetAddressUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.netapi.apt.meta.service.BatchGameMetaParams;
import com.bytedance.bdp.netapi.apt.meta.service.BatchMetaParams;
import com.bytedance.bdp.serviceapi.defaults.ui.backuppage.BdpBackupPageService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppMetaLoader {
    public static final MiniAppMetaLoader LIZ = new MiniAppMetaLoader();

    @JvmStatic
    public static final long LIZIZ(Context context) {
        long j;
        Intrinsics.checkNotNullParameter(context, "context");
        int iOptInt = SettingsDAO.getInt(context, 0, Settings.BDP_PRELOAD_FREQUENCY_CONTROL, Settings.BdpPreloadFrequencyControl.META_EXPIRED_TIME);
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_preload_frequency_control");
        if (settingJson != null) {
            iOptInt = settingJson.optInt("meta_expired_time", iOptInt);
        }
        if (iOptInt > 0) {
            j = iOptInt;
        } else {
            j = SettingsDAO.getInt(context, 48, Settings.BDP_TTPKG_CONFIG, Settings.BdpTtPkgConfig.META_EXPIRE_TIME_HOUR) * 60 * 60;
        }
        return j * 1000;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long LIZJ(com.bytedance.bdp.bdpbase.schema.SchemaInfo r13) {
        /*
            java.lang.String r0 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "bdp_miniapp_version"
            org.json.JSONObject r1 = com.bytedance.bdp.appbase.settings.BdpInnerSettingsHelper.getMiniAppSettings(r0)
            r5 = -1
            if (r1 == 0) goto L90
            java.lang.String r0 = r13.getAppId()
            long r3 = r1.optLong(r0)
        L17:
            int r1 = r13.getTechType()
            r0 = 2
            r12 = 0
            r9 = 1
            if (r1 == r0) goto L77
            r0 = 7
            if (r1 == r0) goto L77
            r0 = 17
            if (r1 == r0) goto L77
            r0 = 30
            if (r1 == r0) goto L77
            r11 = 0
        L2c:
            r1 = -1
        L2e:
            r7 = r3
        L2f:
            java.lang.Object[] r10 = new java.lang.Object[r9]
            java.lang.StringBuilder r9 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "cloudVersion="
            r9.append(r0)
            r9.append(r1)
            java.lang.String r0 = ",settingVersion="
            r9.append(r0)
            r9.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r9)
            r10[r12] = r0
            java.lang.String r0 = "getMinAppVersion"
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r0, r10)
            long r1 = r13.getBdpMiniAppVersion()
            if (r11 == 0) goto L6e
            com.bytedance.bdp.bdpbase.manager.BdpManager r3 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService> r0 = com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r4 = r3.getService(r0)
            com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService r4 = (com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService) r4
            int r3 = r13.getTechType()
            java.lang.String r0 = r13.getAppId()
            long r5 = r4.getGameEngineMinVersion(r3, r0)
        L6e:
            long r0 = java.lang.Math.max(r1, r7)
            long r0 = java.lang.Math.max(r0, r5)
            return r0
        L77:
            r11 = 1
            java.lang.String r0 = r13.getAppId()
            org.json.JSONObject r1 = com.bytedance.bdp.app.miniapp.cloudsync.MiniAppCloudSync.getMpConfig(r0)
            if (r1 == 0) goto L2c
            java.lang.String r0 = "minVersion"
            long r1 = r1.optLong(r0)
            r7 = 0
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 <= 0) goto L2e
            r7 = r1
            goto L2f
        L90:
            r3 = -1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaLoader.LIZJ(com.bytedance.bdp.bdpbase.schema.SchemaInfo):long");
    }

    @JvmStatic
    public static final boolean LIZLLL(MiniAppMetaInfo metaInfo) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        String string;
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_preload_frequency_control");
        if (settings != null) {
            jSONArrayOptJSONArray = settings.optJSONArray("disable_cache_time_ranges");
        } else {
            jSONArrayOptJSONArray = null;
        }
        if (jSONArrayOptJSONArray == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isMetaRespTimeInInvalidRange: configArray:");
        sb.append(jSONArrayOptJSONArray);
        BdpLogger.d("MiniAppMetaLoader", StringBuilderCache.release(sb));
        if (jSONArrayOptJSONArray.length() == 0) {
            return false;
        }
        Iterable iterableUntil = RangesKt___RangesKt.until(0, jSONArrayOptJSONArray.length());
        if (!(iterableUntil instanceof Collection) || !((Collection) iterableUntil).isEmpty()) {
            Iterator<Integer> it = iterableUntil.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(((IntIterator) it).nextInt());
                if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("app_ids")) != null) {
                    long jOptLong = jSONObjectOptJSONObject.optLong("start_time");
                    long jOptLong2 = jSONObjectOptJSONObject.optLong("end_time");
                    IntRange intRangeUntil = RangesKt___RangesKt.until(0, jSONArrayOptJSONArray2.length());
                    ArrayList arrayList = new ArrayList();
                    Iterator<Integer> it2 = intRangeUntil.iterator();
                    while (it2.hasNext()) {
                        String strOptString = jSONArrayOptJSONArray2.optString(((IntIterator) it2).nextInt());
                        if (strOptString != null) {
                            arrayList.add(strOptString);
                        }
                    }
                    String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                    if (str != null) {
                        string = StringsKt__StringsKt.trim((CharSequence) str).toString();
                    } else {
                        string = null;
                    }
                    if (Intrinsics.areEqual(string, "*") || arrayList.contains(metaInfo.appId)) {
                        if (jOptLong > 0 && jOptLong2 > 0) {
                            long j = metaInfo.latestUpdateTimeStamp;
                            if (jOptLong <= j && jOptLong2 >= j) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @JvmStatic
    public static final ErrorCode.META checkMetaValid(Context context, MiniAppMetaInfo metaInfo) {
        boolean z;
        TriggerType triggerType;
        JSONArray jSONArrayOptJSONArray;
        String str;
        JSONObject jSONObject;
        String strOptString;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        if (C0IX2.LIZ(metaInfo)) {
            return null;
        }
        if (metaInfo.state() == 2) {
            ((BdpBackupPageService) BdpManager.getInst().getService(BdpBackupPageService.class)).saveMetaInfo(metaInfo.appName, metaInfo.icon);
            return ErrorCode.META.OFFLINE;
        }
        if (metaInfo.LJIIJJI() && Intrinsics.areEqual(metaInfo.LJJIJIIJIL.getValue(), "")) {
            return ErrorCode.META.LYNX_META_MISS_ENTRY_PAGE_PATH;
        }
        if (metaInfo.LJJJ.getValue() != null && ((str = (String) metaInfo.LJJJI.getValue()) == null || str.length() == 0 || (jSONObject = (JSONObject) metaInfo.LJJJ.getValue()) == null || (strOptString = jSONObject.optString("url")) == null || strOptString.length() == 0)) {
            return ErrorCode.META.META_XPLUGIN_PREVIEW_DATA_ERROR;
        }
        if (metaInfo.LJIIIIZZ().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Lazy lazy = PkgAbTestHelper.LIZ;
            if (PkgAbTestHelper.LIZ(metaInfo.LJIIIIZZ())) {
                return ErrorCode.META.META_BUILD_TAG_BLOCKED;
            }
            if (metaInfo.LJIIIIZZ().length() > 0) {
                String str2 = metaInfo.buildTagMinJssdkVersion;
                if (str2.length() > 0) {
                    try {
                        C593402Cz c593402CzLIZ = C593302Cy.LIZ(str2);
                        IBaseBundleVersionInfo currentVersionInfo = MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo();
                        if (currentVersionInfo.getUpdateVersionInt() < c593402CzLIZ.LIZ) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("build_tag min sdk invalid, target=");
                            sb.append(c593402CzLIZ.LIZ);
                            sb.append(", current=");
                            sb.append(currentVersionInfo.getUpdateVersionInt());
                            BdpLogger.e("MiniAppMetaLoader", StringBuilderCache.release(sb));
                            return ErrorCode.META.META_BUILD_TAG_MIN_JSSDK_LOW;
                        }
                    } catch (IllegalArgumentException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.ap.min46", "checkMetaValid", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                        BdpLogger.e("MiniAppMetaLoader", "build_tag sdk version invalid", e);
                    }
                }
            }
        }
        int iVersionState = metaInfo.versionState();
        if (iVersionState != 0) {
            if (iVersionState != 1) {
                if (iVersionState != 2) {
                    if (iVersionState != 4) {
                        if (iVersionState != 5) {
                            if (iVersionState != 6) {
                                return ErrorCode.META.META_VERSION_STATE_UNKNOWN;
                            }
                            return ErrorCode.META.FORCE_FALLBACK_TO_NOT_ONLINE;
                        }
                        return ErrorCode.META.NOT_ONLINE;
                    }
                    return ErrorCode.META.QRCODE_EXPIRED;
                }
                return ErrorCode.META.HOST_MISMATCH;
            }
            return ErrorCode.META.PERMISSION_DENY;
        }
        if (metaInfo.mixType > 0 || metaInfo.isScGame || (triggerType = metaInfo.triggerType) == TriggerType.jump_single || triggerType == TriggerType.jump_batch) {
            return null;
        }
        int i = metaInfo.type;
        if (i != 16 && i != 30 && i > 6) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("metaInfo.type:");
            sb2.append(metaInfo.type);
            BdpLogger.e("MiniAppMetaLoader", StringBuilderCache.release(sb2));
            return ErrorCode.META.TECH_TYPE_NOT_SUPPORT;
        }
        String str3 = metaInfo.minJssdk;
        if (str3.length() > 0) {
            try {
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.pk.ap.min46", "chjssdve", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("MiniAppMetaLoader", e2);
            }
            if (MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionInt() < C593302Cy.LIZ(str3.concat(".0")).LIZ) {
                return ErrorCode.META.INVALID_JS_SDK;
            }
        }
        if (metaInfo.getOriginData().has("packages")) {
            LIZ.getClass();
            if (metaInfo.getVersionType() != SchemaInfo.VersionType.preview || !metaInfo.localBuild) {
                return null;
            }
            JSONObject jSONObjectOptJSONObject = metaInfo.getOriginData().optJSONObject("packages");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "joPackages.keys()");
                while (itKeys.hasNext()) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(itKeys.next());
                    if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)) != null) {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i2 = 0; i2 < length; i2++) {
                            String strOptString2 = jSONArrayOptJSONArray.optString(i2, null);
                            if (strOptString2 != null && NetAddressUtil.isLanIp(Uri.parse(strOptString2).getHost()).booleanValue()) {
                            }
                        }
                    }
                }
                return null;
            }
        }
        BdpBaseGameService bdpBaseGameService = (BdpBaseGameService) BdpManager.getInst().getService(BdpBaseGameService.class);
        if ((bdpBaseGameService != null && bdpBaseGameService.isInteractionGame(metaInfo.appId)) || metaInfo.LJIIJJI()) {
            return null;
        }
        return ErrorCode.META.PARSE_DOWNLOAD_INFO_FAIL;
    }

    @JvmStatic
    public static final Chain<MiniAppMetaInfo> loadStartUpMeta(Context context, SchemaInfo schema, TriggerType triggerType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        return Chain.Companion.create().join(new ALambdaS331S0300000_11(schema, context, triggerType, 12)).nullJoin(new ALambdaS331S0300000_11(context, schema, triggerType, 13));
    }

    public static MiniAppMetaInfo LIZ(Context context, String appId, TriggerType triggerType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        if (MiniAppFileManager.getAppDir(context, appId).list() != null) {
            try {
                File metaFile = MiniAppFileManager.getMetaFile(context, appId, MiniAppFileManager.LIZLLL(context, appId), RequestType.normal);
                if (metaFile.exists()) {
                    return new MiniAppMetaInfo(new JSONObject(IOUtils.readString(metaFile.getAbsolutePath(), "utf-8")), triggerType, MetaSource.Local.INSTANCE);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.pk.ap.min46", "gloclatmet1", "java/lang/Throwable", ProfileManager.VERSION);
                if (BdpTrace.ENABLE) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("miniapp getLocalNewestMeta e:");
                    sb.append(Log.getStackTraceString(th));
                    BdpTrace.appendTrace(StringBuilderCache.release(sb), null);
                }
            }
        }
        return null;
    }

    @JvmStatic
    public static final Chain<MiniAppMetaInfo> loadUsableLocalMeta(Context context, String appId, TriggerType triggerType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("getLocalMetaOrMax");
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.priority(BdpTask.Priority.V_HIGH);
        chainCreate.runOnAsync(builder);
        Chain<N> map = chainCreate.map(new ALambdaS180S1200000_11(context, appId, triggerType, 11));
        map.trace("create local MiniAppFileDao");
        return map.join(new ALambdaS948S0100000_11(context, 101));
    }

    @JvmStatic
    public static final Chain<MiniAppMetaInfo> requestNewMetaAndSave(Context context, SchemaInfo schema, TriggerType triggerType) {
        Chain map;
        MiniAppMetaInfo miniAppMetaInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        if (DebugUtil.DEBUG && (miniAppMetaInfo = MiniAppSources.LIZ.get(schema.getAppId())) != null) {
            return Chain.Companion.simple(miniAppMetaInfo);
        }
        if (schema.getAppId().length() == 0) {
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.trace("miniapp requestNewMeta appId is null");
            map = chainCreate.map(AFLambdaS424S0000000_11.get$arr$(33));
        } else {
            if (BdpTrace.ENABLE) {
                BdpTrace.appendTrace("create requestNewMeta task", null);
            }
            Chain<MiniAppMetaInfo> chainRequestAnyMeta = new MiniAppMetaRequester(context, triggerType).requestAnyMeta(schema);
            chainRequestAnyMeta.trace("handle requestNewMeta result");
            map = chainRequestAnyMeta.map(AFLambdaS424S0000000_11.get$arr$(34));
        }
        return map.join(new ALambdaS331S0300000_11(triggerType, context, schema, 14));
    }

    @JvmStatic
    public static final Chain<List<MiniAppMetaInfo>> LJ(Context context, List<String> appList, TriggerType triggerType, boolean z) {
        Chain<List<MiniAppMetaInfo>> chainRequestMiniAppBatchMeta;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appList, "appList");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        if (appList.isEmpty()) {
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.trace("appList is empty");
            return chainCreate.map(AFLambdaS424S0000000_11.get$arr$(31));
        }
        String string = new JSONArray((Collection) appList).toString();
        Intrinsics.checkNotNullExpressionValue(string, "JSONArray(appList).toString()");
        MiniAppMetaRequester miniAppMetaRequester = new MiniAppMetaRequester(context, triggerType);
        if (z) {
            chainRequestMiniAppBatchMeta = miniAppMetaRequester.requestGameAppBatchMeta(new BatchGameMetaParams("current", string));
        } else {
            chainRequestMiniAppBatchMeta = miniAppMetaRequester.requestMiniAppBatchMeta(new BatchMetaParams("current", string));
        }
        chainRequestMiniAppBatchMeta.trace("handle requestNewBatchMeta result");
        return chainRequestMiniAppBatchMeta.asList((MiniAppMetaLoader$requestNewBatchMetaAndSave$chain$1) new Function2<Flow, List<? extends MiniAppMetaInfo>, List<? extends MiniAppMetaInfo>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaLoader$requestNewBatchMetaAndSave$chain$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends MiniAppMetaInfo> invoke(Flow flow, List<? extends MiniAppMetaInfo> list) {
                Flow asList = flow;
                List<? extends MiniAppMetaInfo> it = list;
                Intrinsics.checkNotNullParameter(asList, "$this$asList");
                Intrinsics.checkNotNullParameter(it, "it");
                return it;
            }
        }).eachJoin(new ALambdaS587S0200000_11(triggerType, context, 38));
    }
}
