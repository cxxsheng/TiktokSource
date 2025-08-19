package com.bytedance.ies.hunter.preload;

import X.C1540780q5Z;
import X.C1560330qb6;
import X.C1561860qdZ;
import X.C1561920qdf;
import X.InterfaceC1561840qdX;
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
import com.bytedance.geckox.policy.meta.MetaDataItemNew;
import com.bytedance.ies.hunter.preload.HunterPreActiveBaseService;
import com.bytedance.ies.hunter.preload.PreActiveResultStatus;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class HunterPreActiveBaseService implements IHunterPreActiveBaseService {
    public static String LIZIZ;
    public static final Map<String, Boolean> LIZJ;
    public static final Map<String, Boolean> LIZLLL;
    public static volatile HunterPreActiveBaseService LJ;

    public static HunterPreActiveBaseService LIZIZ() {
        if (LJ == null) {
            synchronized (HunterPreActiveBaseService.class) {
                if (LJ == null) {
                    LJ = new HunterPreActiveBaseService();
                }
            }
        }
        return LJ;
    }

    static {
        Intrinsics.checkNotNullExpressionValue(Keva.getRepo("crossPlatformStorageItem"), "getRepo(CROSS_PLATFORM_STORAGE_ITEM_REPOSITORY)");
        LIZJ = new LinkedHashMap();
        LIZLLL = new LinkedHashMap();
    }

    public static void LIZLLL(JSONObject data, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!z) {
            if (!z2 || C1561920qdf.LIZLLL) {
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("hunter_resource_active_result", data, "com.bytedance.ies.hunter.preload.HunterPreActiveBaseService", "com.bytedance.ies.hunter.preload.HunterPreActiveBaseService", "reportResult", "(Lorg/json/JSONObject;ZZ)V", "0");
            }
        }
    }

    @Override // com.bytedance.ies.hunter.preload.IHunterPreActiveBaseService
    public final void LIZ(final String position, String str, List<PreActiveItem> list) throws JSONException {
        String strLIZIZ;
        String str2;
        String str3;
        String strLIZ;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        Map<String, String> mapLIZJ;
        PreActiveItem[] valueByFieldName;
        Function0<Unit> function0;
        List<PreActiveItem> arrayList = list;
        Intrinsics.checkNotNullParameter(position, "position");
        if (!C1561920qdf.LIZIZ && (function0 = C1561920qdf.LIZ) != null) {
            function0.invoke();
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && !C1561920qdf.LJI.LIZLLL) {
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            PreActiveBaseConfig preActiveBaseConfig = C1561920qdf.LJI.LJ;
            if (preActiveBaseConfig != null && (valueByFieldName = preActiveBaseConfig.getValueByFieldName(position)) != null && valueByFieldName.length != 0) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, valueByFieldName);
            }
            InterfaceC1561840qdX interfaceC1561840qdX = C1561920qdf.LJIIJ;
            String reason = "";
            if (interfaceC1561840qdX == null || (strLIZIZ = interfaceC1561840qdX.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            LIZIZ = strLIZIZ;
            final ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                PreActiveItem preActiveItem = (PreActiveItem) obj;
                String channelName = preActiveItem.getChannelName();
                if (channelName != null && Intrinsics.areEqual(preActiveItem.getPositionIdStr(), str)) {
                    if (Intrinsics.areEqual(preActiveItem.getAction(), "active") && Intrinsics.areEqual(((LinkedHashMap) LIZJ).get(channelName), Boolean.TRUE)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(reason);
                        sb.append(channelName);
                        sb.append("已触发过Active；");
                        reason = StringBuilderCache.release(sb);
                    } else {
                        InterfaceC1561840qdX interfaceC1561840qdX2 = C1561920qdf.LJIIJ;
                        if (interfaceC1561840qdX2 == null || (mapLIZJ = interfaceC1561840qdX2.LIZJ()) == null || (str2 = mapLIZJ.get(preActiveItem.getDeployType())) == null) {
                            str2 = LIZIZ;
                            Intrinsics.checkNotNull(str2, "null cannot be cast to non-null type kotlin.String");
                        }
                        if (Intrinsics.areEqual(preActiveItem.getAction(), "download")) {
                            if (!Intrinsics.areEqual(((LinkedHashMap) LIZLLL).get(channelName), Boolean.TRUE)) {
                                String deployType = preActiveItem.getDeployType();
                                InterfaceC1561840qdX interfaceC1561840qdX3 = C1561920qdf.LJIIJ;
                                if (interfaceC1561840qdX3 != null) {
                                    strLIZ = interfaceC1561840qdX3.LIZ(deployType);
                                } else {
                                    strLIZ = null;
                                }
                                try {
                                    Context context = C1561920qdf.LJFF;
                                    if (context != null) {
                                        fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
                                    } else {
                                        fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = null;
                                    }
                                    try {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(strLIZ);
                                        sb2.append(File.separator);
                                        sb2.append(str2);
                                        File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, StringBuilderCache.release(sb2));
                                        if (file.exists()) {
                                            File file2 = new File(file.getAbsolutePath(), channelName);
                                            if (!file2.exists() || C1540780q5Z.LIZIZ(file2) == null) {
                                            }
                                        }
                                    } catch (Error e) {
                                        e = e;
                                        CatcherTrace.reportThrowable(e, "c.b.ie.hu.pre1.HunterPreActiveBaseService", "chisgecexi2", "java/lang/Error", ProfileManager.VERSION);
                                        arrayList2.add(obj);
                                    }
                                } catch (Error e2) {
                                    e = e2;
                                }
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(reason);
                            sb3.append(channelName);
                            Map<String, Boolean> map = LIZLLL;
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
                if (C1561920qdf.LIZLLL) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("position", position);
                    jSONObject.put("position_id_str", str);
                    jSONObject.put("fail_reason", reason);
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("hunter_resource_active", jSONObject, "com.bytedance.ies.hunter.preload.HunterPreActiveBaseService", "com.bytedance.ies.hunter.preload.HunterPreActiveBaseService", "reportFail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("position", position);
                jSONObject2.put("position_id_str", str);
                jSONObject2.put("status", "failed");
                jSONObject2.put("error_msg", reason);
                LIZLLL(jSONObject2, false, true);
                return;
            }
            final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0qdT
                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        HunterPreActiveBaseService this$0 = this.a;
                        String position2 = position;
                        List activeItemList = arrayList2;
                        long j = jCurrentTimeMillis;
                        long j2 = jCurrentTimeMillis2;
                        String str4 = HunterPreActiveBaseService.LIZIZ;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(position2, "$position");
                        Intrinsics.checkNotNullParameter(activeItemList, "$activeItemList");
                        this$0.LIZJ(j, activeItemList, j2, position2);
                    }
                });
                return;
            } else {
                LIZJ(jCurrentTimeMillis, arrayList2, jCurrentTimeMillis2, position);
                return;
            }
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("position", position);
        jSONObject3.put("position_id_str", str);
        jSONObject3.put("error_msg", "positionIdStr is null or Settings Forbid HunterPreActive");
        LIZLLL(jSONObject3, false, false);
    }

    public final void LIZJ(final long j, List list, final long j2, final String str) throws JSONException {
        long jLongValue;
        String str2;
        Map<String, String> mapLIZJ;
        InterfaceC1561840qdX interfaceC1561840qdX;
        Long lLIZ;
        C1561860qdZ c1561860qdZ = C1561920qdf.LJI.LJFF;
        if (c1561860qdZ != null && (lLIZ = c1561860qdZ.LIZ()) != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PreActiveItem preActiveItem = (PreActiveItem) it.next();
            final String channelName = preActiveItem.getChannelName();
            if (channelName != null) {
                String action = preActiveItem.getAction();
                if (action == null) {
                    action = "active";
                }
                final String positionIdStr = preActiveItem.getPositionIdStr();
                String strLIZIZ = LIZIZ;
                if (strLIZIZ == null && ((interfaceC1561840qdX = C1561920qdf.LJIIJ) == null || (strLIZIZ = interfaceC1561840qdX.LIZIZ()) == null)) {
                    strLIZIZ = "";
                }
                LIZIZ = strLIZIZ;
                InterfaceC1561840qdX interfaceC1561840qdX2 = C1561920qdf.LJIIJ;
                if (interfaceC1561840qdX2 == null || (mapLIZJ = interfaceC1561840qdX2.LIZJ()) == null || (str2 = mapLIZJ.get(preActiveItem.getDeployType())) == null) {
                    str2 = LIZIZ;
                    Intrinsics.checkNotNull(str2, "null cannot be cast to non-null type kotlin.String");
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("position", str);
                jSONObject.put("channel_name", channelName);
                jSONObject.put("action", action);
                jSONObject.put("position_id_str", positionIdStr);
                jSONObject.put("main_thread_duration", j2);
                if (Intrinsics.areEqual(action, "active")) {
                    LIZJ.put(channelName, Boolean.TRUE);
                    C1560330qb6.LJIIIIZZ(j, str2, channelName);
                } else {
                    Map<String, Boolean> map = LIZJ;
                    Boolean bool = Boolean.TRUE;
                    map.put(channelName, bool);
                    C1560330qb6.LJIIIIZZ(j, str2, channelName);
                    LIZLLL.put(channelName, bool);
                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    channelName = channelName;
                    final String str3 = action;
                    final Function2<PreActiveResultStatus, String, Unit> function2 = new Function2<PreActiveResultStatus, String, Unit>() { // from class: com.bytedance.ies.hunter.preload.HunterPreActiveBaseService$realPreActive$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(PreActiveResultStatus preActiveResultStatus, String str4) throws JSONException {
                            PreActiveResultStatus status = preActiveResultStatus;
                            String str5 = str4;
                            Intrinsics.checkNotNullParameter(status, "status");
                            long jCurrentTimeMillis = System.currentTimeMillis() - j;
                            HunterPreActiveBaseService hunterPreActiveBaseService = this;
                            JSONObject jSONObject2 = new JSONObject();
                            String str6 = str;
                            String str7 = channelName;
                            String str8 = str3;
                            String str9 = positionIdStr;
                            long j3 = j2;
                            jSONObject2.put("position", str6);
                            jSONObject2.put("channel_name", str7);
                            jSONObject2.put("action", str8);
                            jSONObject2.put("position_id_str", str9);
                            jSONObject2.put("main_thread_duration", j3);
                            jSONObject2.put("channel_name", str7);
                            jSONObject2.put("status", status);
                            if (str5 == null) {
                                str5 = "";
                            }
                            jSONObject2.put("error_msg", str5);
                            jSONObject2.put("active_duration", jCurrentTimeMillis);
                            boolean z = booleanRef.element;
                            String str10 = HunterPreActiveBaseService.LIZIZ;
                            hunterPreActiveBaseService.getClass();
                            HunterPreActiveBaseService.LIZLLL(jSONObject2, z, false);
                            booleanRef.element = true;
                            return Unit.INSTANCE;
                        }
                    };
                    OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
                    optionCheckUpdateParams.setChannelUpdatePriority(3);
                    optionCheckUpdateParams.setEnableThrottle(false);
                    optionCheckUpdateParams.setListener(new GeckoUpdateListener() { // from class: X.0q5V
                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onActivateSuccess(UpdatePackage updatePackage) {
                            super.onActivateSuccess(updatePackage);
                            function2.invoke(PreActiveResultStatus.SUCCESS, null);
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onDownloadSuccess(UpdatePackage updatePackage) {
                            super.onDownloadSuccess(updatePackage);
                            function2.invoke(PreActiveResultStatus.SUCCESS, null);
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onActivateFail(UpdatePackage updatePackage, Throwable th) {
                            super.onActivateFail(updatePackage, th);
                            function2.invoke(PreActiveResultStatus.FAILED, String.valueOf(th));
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onDownloadFail(UpdatePackage updatePackage, Throwable th) {
                            super.onDownloadFail(updatePackage, th);
                            function2.invoke(PreActiveResultStatus.FAILED, String.valueOf(th));
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onUpdateFailed(UpdatePackage updatePackage, Throwable th) {
                            super.onUpdateFailed(updatePackage, th);
                            function2.invoke(PreActiveResultStatus.FAILED, String.valueOf(th));
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onUpdateSuccess(UpdatePackage updatePackage, long j3) {
                            super.onUpdateSuccess(updatePackage, j3);
                            function2.invoke(PreActiveResultStatus.SUCCESS, null);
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
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "HunterPreActiveBaseService_realPreActive");
                final String str4 = str2;
                final String str5 = channelName;
                final String str6 = action;
                transmitHandler.postDelayed(new Runnable() { // from class: X.0qdS
                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        HunterPreActiveBaseService this$0 = this.a;
                        String itemAccessKey = str4;
                        String channel = str5;
                        long j3 = j;
                        String position = str;
                        String action2 = str6;
                        String str7 = positionIdStr;
                        String str8 = HunterPreActiveBaseService.LIZIZ;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(itemAccessKey, "$itemAccessKey");
                        Intrinsics.checkNotNullParameter(channel, "$channel");
                        Intrinsics.checkNotNullParameter(position, "$position");
                        Intrinsics.checkNotNullParameter(action2, "$action");
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("position", position);
                        jSONObject2.put("channel_name", channel);
                        jSONObject2.put("action", action2);
                        jSONObject2.put("position_id_str", str7);
                        this$0.getClass();
                        ConcurrentHashMap concurrentHashMapLJ = C1560330qb6.LJ(itemAccessKey);
                        int i = 0;
                        if (concurrentHashMapLJ != null && concurrentHashMapLJ.get(channel) != null) {
                            Object obj = concurrentHashMapLJ.get(channel);
                            Intrinsics.checkNotNull(obj);
                            if (((MetaDataItemNew) obj).getLastReadTimeStamp() - j3 > 0) {
                                i = 1;
                            }
                            jSONObject2.put("is_use", i);
                            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("hunter_resource_active_used", jSONObject2, "com.bytedance.ies.hunter.preload.HunterPreActiveBaseService", "com.bytedance.ies.hunter.preload.HunterPreActiveBaseService", "reportUsed", "(Ljava/lang/String;Ljava/lang/String;JLorg/json/JSONObject;)V", "0");
                            return;
                        }
                        jSONObject2.put("is_use", 0);
                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("hunter_resource_active_used", jSONObject2, "com.bytedance.ies.hunter.preload.HunterPreActiveBaseService", "com.bytedance.ies.hunter.preload.HunterPreActiveBaseService", "reportUsed", "(Ljava/lang/String;Ljava/lang/String;JLorg/json/JSONObject;)V", "0");
                    }
                }, jLongValue);
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("hunter_resource_active", jSONObject, "com.bytedance.ies.hunter.preload.HunterPreActiveBaseService", "com.bytedance.ies.hunter.preload.HunterPreActiveBaseService", "realPreActive", "(Ljava/lang/String;Ljava/util/List;JJ)V", "0");
            }
        }
    }
}
