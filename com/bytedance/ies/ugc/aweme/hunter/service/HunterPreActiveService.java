package com.bytedance.ies.ugc.aweme.hunter.service;

import X.C1532150pre;
import X.C1540780q5Z;
import X.C1560330qb6;
import X.C1561820qdV;
import X.C1561850qdY;
import X.C1561860qdZ;
import X.C1565560qjX;
import X.C208800kV;
import android.content.Context;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.ies.hunter.preload.IHunterPreActiveBaseService;
import com.bytedance.ies.hunter.preload.PreActiveItem;
import com.bytedance.ies.ugc.aweme.hunter.service.HunterPreActiveService;
import com.bytedance.ies.ugc.aweme.hunter.settings.HunterPreActiveCommon;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class HunterPreActiveService implements IHunterPreActiveService {
    public static final String LIZIZ;
    public static final Lazy<Context> LIZJ;
    public static final Map<String, Boolean> LIZLLL;
    public static final Map<String, Boolean> LJ;
    public static final Map<String, String> LJFF;
    public static volatile HunterPreActiveService LJI;

    public static HunterPreActiveService LIZIZ() {
        if (LJI == null) {
            synchronized (HunterPreActiveService.class) {
                if (LJI == null) {
                    LJI = new HunterPreActiveService();
                }
            }
        }
        return LJI;
    }

    static {
        Intrinsics.checkNotNullExpressionValue(Keva.getRepo("crossPlatformStorageItem"), "getRepo(...)");
        C1532150pre c1532150pre = C1532150pre.LJ;
        String strLIZ = c1532150pre.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getGeckoAccessKey(...)");
        LIZIZ = strLIZ;
        String strLIZIZ = c1532150pre.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getLiveGeckoAccessKey(...)");
        C1565560qjX.LIZ();
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(176));
        LIZLLL = new LinkedHashMap();
        LJ = new LinkedHashMap();
        LJFF = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("douyin", strLIZ), TuplesKt.to("live", strLIZIZ), TuplesKt.to("ug", "5732db7721bbec6f51a3dde6714837a2"));
    }

    @Override // com.bytedance.ies.ugc.aweme.hunter.service.IHunterPreActiveService
    public final void LIZ(final String position, String str, List<PreActiveItem> list) throws JSONException {
        String str2;
        String str3;
        List<PreActiveItem> arrayList = list;
        Intrinsics.checkNotNullParameter(position, "position");
        if (Intrinsics.areEqual(((C1561860qdZ) HunterPreActiveCommon.LIZIZ.getValue()).LIZIZ(), Boolean.TRUE)) {
            IHunterPreActiveBaseService.LIZ.getClass();
            C1561820qdV.LIZIZ.LIZ(position, str, arrayList);
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && !C208800kV.LIZ) {
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            PreActiveItem[] valueByFieldName = C1561850qdY.LIZ.getValueByFieldName(position);
            if (valueByFieldName != null && valueByFieldName.length != 0) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, valueByFieldName);
            }
            final ArrayList arrayList2 = new ArrayList();
            String reason = "";
            for (Object obj : arrayList) {
                PreActiveItem preActiveItem = (PreActiveItem) obj;
                String channelName = preActiveItem.getChannelName();
                if (channelName != null && Intrinsics.areEqual(preActiveItem.getPositionIdStr(), str)) {
                    if (Intrinsics.areEqual(preActiveItem.getAction(), "active") && Intrinsics.areEqual(((LinkedHashMap) LIZLLL).get(channelName), Boolean.TRUE)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(reason);
                        sb.append(channelName);
                        sb.append("已触发过Active；");
                        reason = StringBuilderCache.release(sb);
                    } else {
                        String str4 = LJFF.get(preActiveItem.getDeployType());
                        if (str4 == null) {
                            str4 = LIZIZ;
                        }
                        if (!Intrinsics.areEqual(preActiveItem.getDeployType(), "ug")) {
                            C1532150pre.LJ.getClass();
                            str2 = "offlineX";
                        } else {
                            str2 = "luckycat_gecko_root_dir";
                        }
                        if (Intrinsics.areEqual(preActiveItem.getAction(), "download")) {
                            if (!Intrinsics.areEqual(((LinkedHashMap) LJ).get(channelName), Boolean.TRUE)) {
                                Intrinsics.checkNotNull(str2);
                                try {
                                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(LIZJ.getValue());
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(str2);
                                    sb2.append(File.separator);
                                    sb2.append(str4);
                                    File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, StringBuilderCache.release(sb2));
                                    if (file.exists()) {
                                        File file2 = new File(file.getAbsolutePath(), channelName);
                                        if (!file2.exists() || C1540780q5Z.LIZIZ(file2) == null) {
                                        }
                                    }
                                } catch (Error e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.se.hun13", "chisgecexi2", "java/lang/Error", ProfileManager.VERSION);
                                }
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(reason);
                            sb3.append(channelName);
                            Map<String, Boolean> map = LJ;
                            Object obj2 = ((LinkedHashMap) map).get(channelName);
                            Boolean bool = Boolean.TRUE;
                            if (Intrinsics.areEqual(obj2, bool)) {
                                str3 = "已触发过Download";
                            } else {
                                str3 = "本地已存在";
                            }
                            sb3.append(str3);
                            sb3.append((char) 65307);
                            reason = StringBuilderCache.release(sb3);
                            map.put(channelName, bool);
                        }
                        arrayList2.add(obj);
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return;
            }
            final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                Intrinsics.checkNotNull(Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0qdW
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        HunterPreActiveService hunterPreActiveService = this.a;
                        String str5 = position;
                        List<PreActiveItem> list2 = arrayList2;
                        long j = jCurrentTimeMillis;
                        long j2 = jCurrentTimeMillis2;
                        hunterPreActiveService.getClass();
                        HunterPreActiveService.LIZJ(j, list2, j2, str5);
                    }
                }));
            } else {
                LIZJ(jCurrentTimeMillis, arrayList2, jCurrentTimeMillis2, position);
            }
        }
    }

    public static void LIZJ(long j, List list, long j2, String str) throws JSONException {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PreActiveItem preActiveItem = (PreActiveItem) it.next();
            String channelName = preActiveItem.getChannelName();
            if (channelName != null) {
                String action = preActiveItem.getAction();
                if (action == null) {
                    action = "active";
                }
                String positionIdStr = preActiveItem.getPositionIdStr();
                String str2 = LJFF.get(preActiveItem.getDeployType());
                if (str2 == null) {
                    str2 = LIZIZ;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("position", str);
                jSONObject.put("channel_name", channelName);
                jSONObject.put("action", action);
                jSONObject.put("position_id_str", positionIdStr);
                jSONObject.put("main_thread_duration", j2);
                if (Intrinsics.areEqual(action, "active")) {
                    LIZLLL.put(channelName, Boolean.TRUE);
                    C1560330qb6.LJIIIIZZ(j, str2, channelName);
                } else {
                    Map<String, Boolean> map = LIZLLL;
                    Boolean bool = Boolean.TRUE;
                    map.put(channelName, bool);
                    C1560330qb6.LJIIIIZZ(j, str2, channelName);
                    LJ.put(channelName, bool);
                    OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
                    optionCheckUpdateParams.setChannelUpdatePriority(3);
                    optionCheckUpdateParams.setEnableThrottle(false);
                    optionCheckUpdateParams.setListener(new GeckoUpdateListener() { // from class: X.0q5U
                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onActivateSuccess(UpdatePackage updatePackage) {
                            super.onActivateSuccess(updatePackage);
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onDownloadSuccess(UpdatePackage updatePackage) {
                            super.onDownloadSuccess(updatePackage);
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onActivateFail(UpdatePackage updatePackage, Throwable th) {
                            super.onActivateFail(updatePackage, th);
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onDownloadFail(UpdatePackage updatePackage, Throwable th) {
                            super.onDownloadFail(updatePackage, th);
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onUpdateFailed(UpdatePackage updatePackage, Throwable th) {
                            super.onUpdateFailed(updatePackage, th);
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onUpdateSuccess(UpdatePackage updatePackage, long j3) {
                            super.onUpdateSuccess(updatePackage, j3);
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onDownloadProgress(UpdatePackage updatePackage, long j3, long j4) {
                            super.onDownloadProgress(updatePackage, j3, j4);
                        }
                    });
                    GeckoClient geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(str2);
                    if (geckoClientFromRegister != null) {
                        geckoClientFromRegister.checkUpdateMulti((String) null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(str2, CollectionsKt__CollectionsJVMKt.listOf(new CheckRequestBodyModel.TargetChannel(channelName)))), optionCheckUpdateParams);
                    }
                }
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("hunter_resource_active", jSONObject, "com.bytedance.ies.ugc.aweme.hunter.service.HunterPreActiveService", "com.bytedance.ies.ugc.aweme.hunter.service.HunterPreActiveService", "realPreActive", "(Ljava/lang/String;Ljava/util/List;JJ)V", "0");
            }
        }
    }
}
