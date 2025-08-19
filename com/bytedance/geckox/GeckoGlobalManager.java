package com.bytedance.geckox;

import X.AbstractC1561250qca;
import X.AbstractRunnableC1560600qbX;
import X.C1352100lBF;
import X.C1531890prE;
import X.C1559830qaI;
import X.C1559850qaK;
import X.C1560190qas;
import X.C1560200qat;
import X.C1560340qb7;
import X.C1560390qbC;
import X.C1560430qbG;
import X.C1560780qbp;
import X.C1560800qbr;
import X.C1560820qbt;
import X.C1560830qbu;
import X.C1570170qqy;
import X.C436810Gxo;
import X.ExecutorC436800Gxn;
import android.content.Context;
import android.os.Handler;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.settings.IGeckoRegister;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.bytedance.geckox.utils.GeckoExecutors;
import com.bytedance.iesgurd.core.EventSubType;
import com.bytedance.iesgurd.core.ReqType;
import com.bytedance.iesgurd.model.DeploymentsData;
import com.bytedance.iesgurd.model.RequestBodyUpdate;
import com.bytedance.iesgurd.request.UpdateRequest;
import com.bytedance.iesgurd.settings.GlobalSettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.HandlerMethodProxy;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes26.dex */
public class GeckoGlobalManager {
    public static GeckoGlobalManager inst() {
        return C1560820qbt.LIZ;
    }

    public Map<String, String> getAccessKeyDirs() {
        AtomicBoolean atomicBoolean = C1560200qat.LIZ;
        return C1560200qat.LIZLLL;
    }

    public Context getContext() {
        AtomicBoolean atomicBoolean = C1560200qat.LIZ;
        return C1560200qat.LIZIZ();
    }

    public GeckoGlobalConfig getGlobalConfig() {
        C1560200qat.LJIIIZ.LIZ();
        return C1560200qat.LJFF;
    }

    public void resumeAllUpdate() {
        AtomicBoolean atomicBoolean = C1560200qat.LIZ;
        C1560200qat.LIZLLL();
    }

    public void syncGlobalSettings() {
        GlobalConfigSettings globalConfigSettings = GlobalSettingsManager.LIZ;
        ReqType reqType = ReqType.NORMAL;
        GlobalSettingsManager.LJII = null;
        GlobalSettingsManager.LIZLLL(reqType, false);
    }

    public GlobalConfigSettings getGlobalSettings() {
        C1560200qat.LJIIIZ.LIZ();
        if (C1560200qat.LIZJ.get()) {
            return GlobalSettingsManager.LIZ;
        }
        return null;
    }

    public boolean isGeckoEnable() {
        GlobalConfigSettings globalConfigSettings;
        GlobalConfigSettings.ReqMeta reqMeta;
        boolean z;
        C1560200qat.LJIIIZ.LIZ();
        if (C1560200qat.LIZJ.get() && (globalConfigSettings = GlobalSettingsManager.LIZ) != null && (reqMeta = globalConfigSettings.getReqMeta()) != null) {
            if (C1560200qat.LJI && reqMeta.getEnable()) {
                z = true;
            } else {
                z = false;
            }
            C1560200qat.LJI = z;
        }
        return C1560200qat.LJI;
    }

    public void init(GeckoGlobalConfig geckoGlobalConfig) {
        AtomicBoolean atomicBoolean = C1560200qat.LIZ;
        C1560200qat.LIZJ(geckoGlobalConfig);
    }

    public static void registerGeckoUpdateListener(GeckoUpdateListener geckoUpdateListener) {
        if (geckoUpdateListener != null) {
            ((CopyOnWriteArraySet) C1531890prE.LIZ).add(geckoUpdateListener);
        }
    }

    public static void unregisterGeckoUpdateListener(GeckoUpdateListener geckoUpdateListener) {
        if (geckoUpdateListener != null) {
            ((CopyOnWriteArraySet) C1531890prE.LIZ).remove(geckoUpdateListener);
        }
    }

    public void resetDeviceId(String str) {
        GeckoGlobalConfig geckoGlobalConfig;
        AtomicBoolean atomicBoolean = C1560200qat.LIZ;
        if (str.length() != 0 && (geckoGlobalConfig = C1560200qat.LJFF) != null) {
            geckoGlobalConfig.setDeviceId(str);
            C1560200qat.LJ.setDeviceId(str);
        }
    }

    public void addCustomValueParams(Map<String, Map<String, OptionCheckUpdateParams.CustomValue>> map) {
        Set<String> set = C1560190qas.LIZ;
        if (map != null) {
            for (Map.Entry<String, Map<String, OptionCheckUpdateParams.CustomValue>> entry : map.entrySet()) {
                Set<String> set2 = C1560190qas.LIZ;
                C1560190qas.LIZ(entry.getKey(), entry.getValue());
            }
        }
    }

    public void pauseAllUpdate(long... jArr) {
        C1560800qbr c1560800qbr = C1560200qat.LJIIIIZZ;
        if (c1560800qbr != null) {
            GeckoLogger.LIZ("gecko update pause");
            c1560800qbr.LIZ.set(true);
            if (jArr.length != 0) {
                C1560780qbp c1560780qbp = C1560830qbu.LIZ;
                Handler handler = c1560780qbp.LIZ.LIZ;
                if (handler != null) {
                    HandlerMethodProxy.removeMessages(handler, 8);
                }
                AbstractC1561250qca<Object> abstractC1561250qca = new AbstractC1561250qca<Object>() { // from class: X.0qbZ
                    @Override // X.AbstractC1561250qca
                    public final int LIZIZ() {
                        return 8;
                    }

                    @Override // X.AbstractC1561250qca
                    public final void LIZ() {
                        AtomicBoolean atomicBoolean = C1560200qat.LIZ;
                        C1560200qat.LIZLLL();
                    }
                };
                long j = jArr[0] * 1000;
                C1570170qqy c1570170qqy = c1560780qbp.LIZ;
                if (j < 0) {
                    c1570170qqy.getClass();
                } else {
                    c1570170qqy.LIZIZ(abstractC1561250qca, j, 0L);
                }
            }
        }
    }

    public void registerGecko(IGeckoRegister iGeckoRegister) {
        if (iGeckoRegister == null) {
            return;
        }
        C1560200qat.LJIIIZ.LIZ();
        if (!C1560200qat.LIZJ.get()) {
            GeckoLogger.LIZ("register gecko,global gecko has not been initialized");
            ((CopyOnWriteArrayList) C1560190qas.LIZJ).add(iGeckoRegister);
        } else {
            C1560190qas.LIZIZ(iGeckoRegister, true);
        }
    }

    public boolean triggerUpdateByOccasionLately(String str) {
        Map<String, DeploymentsData> map;
        if (!C1559830qaI.LIZIZ.get()) {
            Map<String, Map<String, DeploymentsData>> map2 = C1352100lBF.LIZ;
            synchronized (map2) {
            }
        } else {
            Map<String, Map<String, DeploymentsData>> map3 = C1352100lBF.LIZ;
            synchronized (map3) {
                Map map4 = (Map) ((HashMap) map3).get(str);
                if (map4 != null) {
                    map = MapsKt__MapsKt.toMap(map4);
                } else {
                    map = null;
                }
            }
            if (map != null) {
                RequestBodyUpdate requestBodyUpdate = new RequestBodyUpdate(ReqType.CUSTOM_REQUEST);
                requestBodyUpdate.initCustom();
                requestBodyUpdate.setDeployments(map);
                new UpdateRequest(requestBodyUpdate).LJFF();
                return true;
            }
        }
        return false;
    }

    public void cancelTriggerUpdate(String str) {
        if (str.length() != 0) {
            HashMap map = new HashMap();
            Map<String, Map<String, DeploymentsData>> map2 = C1352100lBF.LIZ;
            synchronized (map2) {
                if (((HashMap) map2).get(str) == null) {
                    return;
                }
                Object obj = ((HashMap) map2).get(str);
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    List<String> groups = ((DeploymentsData) entry.getValue()).getGroups();
                    if (groups != null) {
                        map.put(entry.getKey(), groups);
                    }
                }
                if (!map.isEmpty()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cancelTriggerUpdate: ");
                    sb.append(str);
                    GeckoLogger.LIZ(StringBuilderCache.release(sb));
                    ExecutorC436800Gxn executorC436800Gxn = (ExecutorC436800Gxn) GeckoExecutors.LIZJ.getValue();
                    ReqType reqType = ReqType.CUSTOM_REQUEST;
                    C436810Gxo c436810Gxo = executorC436800Gxn.b;
                    Iterator it = ((PriorityBlockingQueue) c436810Gxo.LIZ).iterator();
                    while (it.hasNext()) {
                        Runnable runnable = (Runnable) it.next();
                        if (runnable instanceof AbstractRunnableC1560600qbX) {
                            AbstractRunnableC1560600qbX abstractRunnableC1560600qbX = (AbstractRunnableC1560600qbX) runnable;
                            String str2 = abstractRunnableC1560600qbX.b.LIZIZ;
                            if (map.keySet().contains(str2)) {
                                String str3 = abstractRunnableC1560600qbX.b.LIZJ;
                                List list = (List) map.get(str2);
                                if (list != null && list.contains(str3) && reqType == abstractRunnableC1560600qbX.b.LIZ) {
                                    GeckoLogger.LIZ("cancel update task in queue");
                                    ((PriorityBlockingQueue) c436810Gxo.LIZ).remove(abstractRunnableC1560600qbX);
                                }
                            }
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    public void registerGecko(IGeckoRegister iGeckoRegister, int i) {
        registerGecko(iGeckoRegister);
    }

    public void registerPrefetchConfigs(String str, Map<String, List<String>> map) {
        ((ConcurrentHashMap) C1560390qbC.LIZ).put(str, map);
    }

    public void registerCustomParams(String str, Map<String, OptionCheckUpdateParams.CustomValue> map) {
        if (str != null && !str.isEmpty()) {
            C1560190qas.LIZ(str, map);
        }
    }

    public void registerAccessKey2DirOverride(String str, String str2) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C1560200qat.LIZLLL;
        String str3 = (String) concurrentHashMap.get(str);
        concurrentHashMap.put(str, str2);
        if (str3 != null && str3.length() != 0) {
            if (true ^ Intrinsics.areEqual(str3, str2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("registerAccessKey2DirOverride error for ak[");
                sb.append(str);
                sb.append("]: ");
                sb.append(str3);
                sb.append(", ");
                sb.append(str2);
                GeckoLogger.LIZ(StringBuilderCache.release(sb));
                EventSubType eventSubType = EventSubType.OVERRIDE_PATH;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("oldPath: ");
                sb2.append(str3);
                sb2.append(", newPath: ");
                sb2.append(str2);
                C1559850qaK.LIZ(eventSubType, StringBuilderCache.release(sb2), str);
                return;
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("registerAccessKey2DirOverride, accessKey: ");
        sb3.append(str);
        sb3.append(", root dir: ");
        sb3.append(str2);
        GeckoLogger.LIZ(StringBuilderCache.release(sb3));
    }

    public void registerAccessKey2Dir(String str, String str2) {
        AtomicBoolean atomicBoolean = C1560200qat.LIZ;
        if (str.length() != 0 && str2.length() != 0) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C1560200qat.LIZLLL;
            String str3 = (String) concurrentHashMap.get(str);
            if (str3 != null && str3.length() != 0) {
                if (!Intrinsics.areEqual(str3, str2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("oldPath: ");
                    sb.append(str3);
                    sb.append(", newPath: ");
                    sb.append(str2);
                    sb.append(", stackTrace: ");
                    sb.append(Log.getStackTraceString(new Throwable()));
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("registerAccessKey2Dir error for ak: ");
                    sb2.append(str);
                    sb2.append(", ");
                    sb2.append(strRelease);
                    GeckoLogger.LIZ(StringBuilderCache.release(sb2));
                    C1559850qaK.LIZ(EventSubType.DIFFERENT_PATH_FOR_AK, strRelease, str);
                    return;
                }
                return;
            }
            concurrentHashMap.put(str, str2);
            if (C1560200qat.LIZIZ.get()) {
                C1560340qb7.LIZLLL(str, str2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("gecko register root dir, accessKey:");
            sb3.append(str);
            sb3.append(", root dir:");
            sb3.append(str2);
            GeckoLogger.LIZ(StringBuilderCache.release(sb3));
            GeckoGlobalConfig geckoGlobalConfig = C1560200qat.LJFF;
            if (geckoGlobalConfig == null) {
                return;
            }
            Context context = geckoGlobalConfig.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "globalConfig!!.context");
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
            Intrinsics.checkExpressionValueIsNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "globalConfig!!.context.filesDir");
            String internal = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath();
            Intrinsics.checkExpressionValueIsNotNull(internal, "internal");
            if (StringsKt__StringsJVMKt.startsWith$default(str2, internal, false, 2, null)) {
                return;
            }
            new C1560430qbG(EventSubType.EXTERNAL_DIR, str, (String) null, (String) null, str2, 0L).LIZIZ();
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("gecko register failed, accessKey: ");
        sb4.append(str);
        sb4.append(", root dir: ");
        sb4.append(str2);
        GeckoLogger.LJFF(StringBuilderCache.release(sb4));
    }

    public void addLowStorageWhiteList(String str, String[] strArr, String[] strArr2) {
        C1560390qbC.LIZ(str, strArr, strArr2);
    }

    public void addSensitiveStorageBlockList(String str, String[] strArr, String[] strArr2) {
        C1560390qbC.LIZIZ(str, strArr, strArr2);
    }

    public void registerGeckoForPlugin(String str, String str2, Map<String, OptionCheckUpdateParams.CustomValue> map) {
        C1560190qas.LIZJ(str, str2, map);
    }

    public void registerChannelUpdateOccasion(String str, String str2, List<String> list) {
        if (str.length() != 0 && str2.length() != 0 && !list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register channel occasion: ");
            sb.append(str);
            sb.append(", ak: ");
            sb.append(str2);
            sb.append(", channels: ");
            sb.append(list);
            GeckoLogger.LIZ(StringBuilderCache.release(sb));
            Map<String, Map<String, DeploymentsData>> map = C1352100lBF.LIZ;
            synchronized (map) {
                Map map2 = (Map) ((HashMap) map).get(str);
                if (map2 == null) {
                    map2 = new HashMap();
                    ((HashMap) map).put(str, map2);
                }
                DeploymentsData deploymentsData = (DeploymentsData) map2.get(str2);
                if (deploymentsData == null) {
                    map2.put(str2, new DeploymentsData(null, list));
                    return;
                }
                if (deploymentsData.getChannels() == null) {
                    deploymentsData.setChannels(list);
                } else {
                    List<String> channels = deploymentsData.getChannels();
                    if (channels == null) {
                        Intrinsics.throwNpe();
                    }
                    Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(channels);
                    mutableSet.addAll(list);
                    deploymentsData.setChannels(CollectionsKt___CollectionsKt.toList(mutableSet));
                }
            }
        }
    }

    public void registerGroupUpdateOccasion(String str, String str2, List<String> list) {
        if (str.length() != 0 && str2.length() != 0 && !list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register group occasion: ");
            sb.append(str);
            sb.append(", ak: ");
            sb.append(str2);
            sb.append(", groups: ");
            sb.append(list);
            GeckoLogger.LIZ(StringBuilderCache.release(sb));
            Map<String, Map<String, DeploymentsData>> map = C1352100lBF.LIZ;
            synchronized (map) {
                Map map2 = (Map) ((HashMap) map).get(str);
                if (map2 == null) {
                    map2 = new HashMap();
                    ((HashMap) map).put(str, map2);
                }
                DeploymentsData deploymentsData = (DeploymentsData) map2.get(str2);
                if (deploymentsData == null) {
                    map2.put(str2, new DeploymentsData(list, null));
                    return;
                }
                if (deploymentsData.getGroups() == null) {
                    deploymentsData.setGroups(list);
                } else {
                    List<String> groups = deploymentsData.getGroups();
                    if (groups == null) {
                        Intrinsics.throwNpe();
                    }
                    Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(groups);
                    mutableSet.addAll(list);
                    deploymentsData.setGroups(CollectionsKt___CollectionsKt.toList(mutableSet));
                }
            }
        }
    }

    public void registerGecko(String str, String str2, Map<String, OptionCheckUpdateParams.CustomValue> map, int i) {
        C1560190qas.LIZJ(str, str2, map);
    }
}
