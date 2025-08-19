package com.ss.android.ugc.aweme.simkit.impl.superresolution;

import X.C01VX;
import X.C13N2;
import X.C13O1;
import X.C20041013Mv;
import X.C20041113Mw;
import X.C20041213Mx;
import X.C930130aCe;
import X.InterfaceC20040613Mr;
import X.InterfaceC20041313My;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.player.sdk.smart.ISmartServiceProvider;
import com.ss.android.ugc.aweme.simkit.ISimKitConfig;
import com.ss.android.ugc.aweme.simkit.SimKitService;
import com.ss.android.ugc.aweme.simkit.api.ICommonConfig;
import com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SuperResolutionStrategyV2 implements InterfaceC20040613Mr {
    public volatile long LIZ;
    public volatile float LIZLLL;
    public volatile int LJFF;
    public final Map<String, Boolean> LJIIIIZZ;
    public final LinkedList<Boolean> LJIIIZ;
    public volatile float LJIIJ;
    public final Object LJIIJJI;
    public final Map<String, Boolean> LJIIL;
    public final Map<String, C13O1> LJIILIIL;
    public final Lazy LJIILJJIL;
    public volatile long LJIILL;
    public volatile double LIZIZ = 0.2d;
    public final LinkedList<Boolean> LIZJ = new LinkedList<>();
    public final Object LJ = new Object();
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS338S0000000_40.get$arr$(842));
    public final Queue<C930130aCe> LJII = new ConcurrentLinkedQueue();

    @Override // X.InterfaceC20040613Mr
    public final /* synthetic */ void LIZIZ(SimVideoUrlModel simVideoUrlModel, C13O1 c13o1, boolean z) {
    }

    @Override // X.InterfaceC20040613Mr
    public final /* synthetic */ boolean LIZLLL() {
        return false;
    }

    @Override // X.InterfaceC20040613Mr
    public final void releaseTextureRender() {
        C20041013Mv c20041013MvLJII = LJII();
        if (c20041013MvLJII != null && c20041013MvLJII.LJJIIJ) {
            ISimPlayerService.Companion.get().releaseTextureRender();
            this.LJIILL = System.currentTimeMillis();
        }
    }

    public final C20041013Mv LJII() {
        ICommonConfig commonConfig;
        ICommonConfig commonConfig2;
        ISimKitConfig config = SimKitService.INSTANCE().getConfig();
        if (config != null && (commonConfig = config.getCommonConfig()) != null && Intrinsics.areEqual(commonConfig.isFirstColdBoot(), Boolean.TRUE)) {
            ISimKitConfig config2 = SimKitService.INSTANCE().getConfig();
            if (config2 != null && (commonConfig2 = config2.getCommonConfig()) != null) {
                return commonConfig2.getSuperResolutionStrategyConfigV2();
            }
            return null;
        }
        return (C20041013Mv) this.LJI.getValue();
    }

    public SuperResolutionStrategyV2() {
        Map<String, Boolean> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap<String, Boolean>() { // from class: com.ss.android.ugc.aweme.simkit.impl.superresolution.SuperResolutionStrategyV2$openSrIdSet$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, Boolean>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set<Map.Entry<String, Boolean>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<Boolean> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<Boolean> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(Boolean bool) {
                return super.containsValue((Object) bool);
            }

            public /* bridge */ Boolean get(String str) {
                return (Boolean) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (!(obj instanceof String)) {
                    return false;
                }
                return containsKey((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (!(obj instanceof Boolean)) {
                    return false;
                }
                return containsValue((Boolean) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, Boolean> entry) {
                if (size() > 200) {
                    return true;
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Boolean get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Boolean remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            public /* bridge */ Boolean remove(String str) {
                return (Boolean) super.remove((Object) str);
            }

            public /* bridge */ Boolean getOrDefault(String str, Boolean bool) {
                return (Boolean) super.getOrDefault((Object) str, (String) bool);
            }

            public /* bridge */ boolean remove(String str, Boolean bool) {
                return super.remove((Object) str, (Object) bool);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (!(obj instanceof String)) {
                    return obj2;
                }
                return getOrDefault((String) obj, (Boolean) obj2);
            }

            public final /* bridge */ Boolean getOrDefault(Object obj, Boolean bool) {
                if (!(obj instanceof String)) {
                    return bool;
                }
                return getOrDefault((String) obj, bool);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if (!(obj instanceof String) || !(obj2 instanceof Boolean)) {
                    return false;
                }
                return remove((String) obj, (Boolean) obj2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        this.LJIIIIZZ = mapSynchronizedMap;
        this.LJIIIZ = new LinkedList<>();
        this.LJIIJJI = new Object();
        Map<String, Boolean> mapSynchronizedMap2 = Collections.synchronizedMap(new LinkedHashMap<String, Boolean>() { // from class: com.ss.android.ugc.aweme.simkit.impl.superresolution.SuperResolutionStrategyV2$referLowerBrSrIdSet$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, Boolean>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set<Map.Entry<String, Boolean>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<Boolean> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<Boolean> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(Boolean bool) {
                return super.containsValue((Object) bool);
            }

            public /* bridge */ Boolean get(String str) {
                return (Boolean) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (!(obj instanceof String)) {
                    return false;
                }
                return containsKey((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (!(obj instanceof Boolean)) {
                    return false;
                }
                return containsValue((Boolean) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Boolean get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, Boolean> entry) {
                if (size() > 100) {
                    return true;
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Boolean remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            public /* bridge */ Boolean remove(String str) {
                return (Boolean) super.remove((Object) str);
            }

            public /* bridge */ Boolean getOrDefault(String str, Boolean bool) {
                return (Boolean) super.getOrDefault((Object) str, (String) bool);
            }

            public /* bridge */ boolean remove(String str, Boolean bool) {
                return super.remove((Object) str, (Object) bool);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (!(obj instanceof String)) {
                    return obj2;
                }
                return getOrDefault((String) obj, (Boolean) obj2);
            }

            public final /* bridge */ Boolean getOrDefault(Object obj, Boolean bool) {
                if (!(obj instanceof String)) {
                    return bool;
                }
                return getOrDefault((String) obj, bool);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if (!(obj instanceof String) || !(obj2 instanceof Boolean)) {
                    return false;
                }
                return remove((String) obj, (Boolean) obj2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap2, "synchronizedMap(...)");
        this.LJIIL = mapSynchronizedMap2;
        Map<String, C13O1> mapSynchronizedMap3 = Collections.synchronizedMap(new LinkedHashMap<String, C13O1>() { // from class: com.ss.android.ugc.aweme.simkit.impl.superresolution.SuperResolutionStrategyV2$lowerBrSrCache$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, C13O1>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set<Map.Entry<String, C13O1>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<C13O1> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<C13O1> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(C13O1 c13o1) {
                return super.containsValue((Object) c13o1);
            }

            public /* bridge */ C13O1 get(String str) {
                return (C13O1) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (!(obj instanceof String)) {
                    return false;
                }
                return containsKey((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (!(obj instanceof C13O1)) {
                    return false;
                }
                return containsValue((C13O1) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, C13O1> entry) {
                if (size() > 100) {
                    return true;
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ C13O1 get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ C13O1 remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            public /* bridge */ C13O1 remove(String str) {
                return (C13O1) super.remove((Object) str);
            }

            public /* bridge */ C13O1 getOrDefault(String str, C13O1 c13o1) {
                return (C13O1) super.getOrDefault((Object) str, (String) c13o1);
            }

            public /* bridge */ boolean remove(String str, C13O1 c13o1) {
                return super.remove((Object) str, (Object) c13o1);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (!(obj instanceof String)) {
                    return obj2;
                }
                return getOrDefault((String) obj, (C13O1) obj2);
            }

            public final /* bridge */ C13O1 getOrDefault(Object obj, C13O1 c13o1) {
                if (!(obj instanceof String)) {
                    return c13o1;
                }
                return getOrDefault((String) obj, c13o1);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if (!(obj instanceof String) || !(obj2 instanceof C13O1)) {
                    return false;
                }
                return remove((String) obj, (C13O1) obj2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap3, "synchronizedMap(...)");
        this.LJIILIIL = mapSynchronizedMap3;
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 777));
    }

    public final void LJIIIZ() {
        Boolean bool;
        while (true) {
            Object objPoll = ((ConcurrentLinkedQueue) this.LJII).poll();
            if (objPoll == null) {
                return;
            }
            C930130aCe c930130aCe = (C930130aCe) objPoll;
            int i = 0;
            if (this.LJIIL.containsKey(c930130aCe.LIZ) && (bool = this.LJIIL.get(c930130aCe.LIZ)) != null) {
                synchronized (this.LJIIJJI) {
                    this.LJIIIZ.offer(bool);
                    if (this.LJIIIZ.size() > 10) {
                        this.LJIIIZ.removeFirst();
                    }
                    Iterator<Boolean> it = this.LJIIIZ.iterator();
                    int i2 = 0;
                    int i3 = 0;
                    while (it.hasNext()) {
                        if (it.next().booleanValue()) {
                            i2++;
                        } else {
                            i3++;
                        }
                    }
                    int i4 = i3 + i2;
                    if (i4 > 0) {
                        this.LJIIJ = (i2 * 1.0f) / i4;
                    }
                }
            }
            if (this.LJIIIIZZ.containsKey(c930130aCe.LIZ) && c930130aCe.LIZLLL != -7892) {
                synchronized (this.LJ) {
                    this.LIZJ.offer(Boolean.valueOf(((C930130aCe) objPoll).LIZIZ));
                    if (this.LIZJ.size() > 10) {
                        this.LIZJ.removeFirst();
                    }
                    Iterator<Boolean> it2 = this.LIZJ.iterator();
                    int i5 = 0;
                    while (it2.hasNext()) {
                        if (it2.next().booleanValue()) {
                            i++;
                        } else {
                            i5++;
                        }
                    }
                    int i6 = i5 + i;
                    if (i6 > 0) {
                        this.LIZLLL = (i * 1.0f) / i6;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updatePlayTime pendingPlayTimeMsg ");
                    sb.append(objPoll);
                    sb.append(" referSrCnt ");
                    sb.append(this.LIZJ);
                    sb.append(" currentPercent ");
                    sb.append(this.LIZLLL);
                    StringBuilderCache.release(sb);
                }
            }
        }
    }

    public static LinkedTreeMap LJIIIIZZ(SimVideoUrlModel simVideoUrlModel) {
        String string;
        LinkedTreeMap linkedTreeMap = new LinkedTreeMap();
        if (simVideoUrlModel != null && !TextUtils.isEmpty(simVideoUrlModel.getMeta())) {
            try {
                JSONObject json = MetaInfo.from(simVideoUrlModel.getMeta()).getJson();
                if (json != null) {
                    string = JSONObjectProtectorUtils.getString(json, "vqs");
                } else {
                    string = null;
                }
                JSONArray jSONArray = new JSONArray(string);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    if (jSONObject != null) {
                        C20041213Mx c20041213Mx = new C20041213Mx();
                        c20041213Mx.LIZ = jSONObject.optInt("video_quality");
                        c20041213Mx.LIZIZ = (float) jSONObject.optDouble("quality_score");
                        c20041213Mx.LIZJ = (float) jSONObject.optDouble("quality_score_sr_1d5");
                        c20041213Mx.LIZLLL = (float) jSONObject.optDouble("quality_score_sr_2");
                        linkedTreeMap.put(Integer.valueOf(c20041213Mx.LIZ), c20041213Mx);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim2.im.sup2.sup4", "gviquascoma", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return linkedTreeMap;
    }

    public final int LJ(String str) {
        InterfaceC20041313My forceSuperResolutionListener;
        int i;
        ISmartServiceProvider iSmartServiceProvider;
        boolean z;
        boolean z2;
        float fFloatValue;
        float fFloatValue2;
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        if (playerSettingCenter.getEnableSrResultKeepForSameVideo() == 1 && str != null && Intrinsics.areEqual(this.LJIIIIZZ.get(str), Boolean.TRUE)) {
            LJIIIZ();
            return 100;
        }
        if (playerSettingCenter.getSrPredictMode() == 1 && (iSmartServiceProvider = C13N2.LIZ) != null && iSmartServiceProvider.getSmartSrPredictor() != null) {
            C13N2.LIZ.getSmartSrPredictor().getClass();
            if (!TextUtils.isEmpty(str)) {
                SmartService service = SmartServiceManager.LIZJ().getService("smart_super_resolution_predict");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("canUseSuperResolution ");
                sb.append(str);
                sb.append(" SmartService ");
                sb.append(service);
                sb.append(" enable ");
                if (service != null && service.enable()) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                StringBuilderCache.release(sb);
                if (service != null && service.enable()) {
                    SmartInputData smartInputData = new SmartInputData();
                    HashMap map = new HashMap();
                    map.put("source_id", str);
                    smartInputData.importantMap().putAll(map);
                    SmartOutputData smartOutputDataRunSync = service.runSync(smartInputData);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("canUseSuperResolution ");
                    sb2.append(str);
                    sb2.append(" SmartService enable result ");
                    sb2.append(smartOutputDataRunSync);
                    sb2.append(" success ");
                    if (smartOutputDataRunSync != null && smartOutputDataRunSync.success()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sb2.append(z2);
                    StringBuilderCache.release(sb2);
                    if (smartOutputDataRunSync != null && smartOutputDataRunSync.success()) {
                        if (smartOutputDataRunSync.getValue() != null) {
                            fFloatValue = smartOutputDataRunSync.getValue().floatValue();
                        } else {
                            fFloatValue = -1.0f;
                        }
                        Object extData = smartOutputDataRunSync.getExtData("threshold");
                        if (extData != null) {
                            fFloatValue2 = ((Float) extData).floatValue();
                        } else {
                            fFloatValue2 = 0.5f;
                        }
                        if (fFloatValue >= fFloatValue2) {
                            return 22;
                        }
                        return 100;
                    }
                }
            }
        }
        if (LJII() == null) {
            return 1;
        }
        if (this.LJIILL > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LJIILL;
            C20041013Mv c20041013MvLJII = LJII();
            if (c20041013MvLJII != null) {
                i = c20041013MvLJII.LJJIIJZLJL;
            } else {
                i = -1;
            }
            if (jCurrentTimeMillis < i * 1000) {
                return 19;
            }
        }
        this.LJIILL = 0L;
        LJIIIZ();
        int closeSrForFirstNVideos = playerSettingCenter.getCloseSrForFirstNVideos();
        if (closeSrForFirstNVideos > 0 && this.LJFF < closeSrForFirstNVideos) {
            return 16;
        }
        double d = this.LIZIZ;
        C20041013Mv c20041013MvLJII2 = LJII();
        Intrinsics.checkNotNull(c20041013MvLJII2);
        if (c20041013MvLJII2.LIZ < 0.0f) {
            c20041013MvLJII2.LIZ = playerSettingCenter.getSrBatteryPercentThresh();
        }
        if (d < c20041013MvLJII2.LIZ) {
            return 6;
        }
        C20041013Mv c20041013MvLJII3 = LJII();
        if (c20041013MvLJII3 != null && c20041013MvLJII3.LJIIJJI && (forceSuperResolutionListener = C01VX.LIZ().getConfig().getCommonConfig().getForceSuperResolutionListener()) != null && forceSuperResolutionListener.LIZ(str)) {
            Map<String, Boolean> map2 = this.LJIIIIZZ;
            Intrinsics.checkNotNull(str);
            map2.put(str, Boolean.TRUE);
        } else {
            C20041013Mv c20041013MvLJII4 = LJII();
            Intrinsics.checkNotNull(c20041013MvLJII4);
            if (c20041013MvLJII4.LIZIZ < 0.0f) {
                c20041013MvLJII4.LIZIZ = playerSettingCenter.getSrVideoTimePercentThresh();
            }
            float f = c20041013MvLJII4.LIZIZ;
            IPowerThermalTransmitter powerThermalTransmitter = ISimPlayerService.Companion.get().getPowerThermalTransmitter();
            Intrinsics.checkNotNull(powerThermalTransmitter);
            float fLJIIIZ = f * powerThermalTransmitter.LJIIIZ();
            if (fLJIIIZ < 1.0f && this.LIZLLL >= fLJIIIZ) {
                return 8;
            }
        }
        return 100;
    }

    public static float LJI(SimBitRate simBitRate, int i) {
        Intrinsics.checkNotNull(simBitRate);
        float qualityScore = simBitRate.getQualityScore();
        float srTimeParam = C01VX.LIZ().getConfig().getCommonConfig().getSrTimeParam();
        if (i == 100) {
            if (srTimeParam == 1.5f) {
                return simBitRate.getQualityScoreSr1d5();
            }
            if (srTimeParam != 2.0f) {
                return qualityScore;
            }
            return simBitRate.getQualityScoreSr2();
        }
        return qualityScore;
    }

    /* JADX WARN: Code restructure failed: missing block: B:169:0x03f4, code lost:
    
        if (r5 > r4) goto L170;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:295:0x077c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x07ab  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014c  */
    /* JADX WARN: Type inference failed for: r1v82, types: [T, X.13NP, X.13O1] */
    /* JADX WARN: Type inference failed for: r9v20, types: [T, X.13NP, X.13O1] */
    @Override // X.InterfaceC20040613Mr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C13O1 LIZ(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r33, java.util.List<? extends com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate> r34, X.C13OM r35, int r36, boolean r37, X.InterfaceC20040213Mn r38) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1992
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.simkit.impl.superresolution.SuperResolutionStrategyV2.LIZ(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel, java.util.List, X.13OM, int, boolean, X.13Mn):X.13O1");
    }

    @Override // X.InterfaceC20040613Mr
    public final C20041113Mw LIZJ(String str, SimVideoUrlModel simVideoUrlModel, boolean z, long j, int i, String str2, float f, int i2, int i3, int i4, int i5) {
        C20041113Mw c20041113Mw = new C20041113Mw();
        if (!((Boolean) this.LJIILJJIL.getValue()).booleanValue()) {
            c20041113Mw.LIZ = 1;
            return c20041113Mw;
        }
        if (TextUtils.isEmpty(str)) {
            c20041113Mw.LIZ = 15;
            return c20041113Mw;
        }
        C20041113Mw c20041113MwLJFF = LJFF(str, simVideoUrlModel, z, j, i, str2, f, i2, i3, i4, i5);
        if (c20041113MwLJFF.LIZ != 100) {
            return c20041113MwLJFF;
        }
        int iLJ = LJ(str);
        if (iLJ != 8) {
            if (iLJ == 100) {
                Map<String, Boolean> map = this.LJIIIIZZ;
                Intrinsics.checkNotNull(str);
                map.put(str, Boolean.TRUE);
            }
        } else {
            Map<String, Boolean> map2 = this.LJIIIIZZ;
            Intrinsics.checkNotNull(str);
            map2.put(str, Boolean.FALSE);
        }
        c20041113Mw.LIZ = iLJ;
        c20041113Mw.LIZIZ = c20041113MwLJFF.LIZIZ;
        c20041113Mw.LIZJ = c20041113MwLJFF.LIZJ;
        c20041113Mw.LIZLLL = c20041113MwLJFF.LIZLLL;
        c20041113Mw.LJ = c20041113MwLJFF.LJ;
        return c20041113Mw;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ae, code lost:
    
        if (r16 <= (r0.longValue() * 1000)) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x022c, code lost:
    
        r2.LIZ = 18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x022e, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0153, code lost:
    
        if (r16 < (r0.longValue() * 1000)) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0155, code lost:
    
        r5 = LJII();
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0159, code lost:
    
        if (r5 == null) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x015b, code lost:
    
        r6 = r5.LJ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x015d, code lost:
    
        if (r6 == null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x015f, code lost:
    
        r0 = r6.get(java.lang.Integer.valueOf(r18));
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0169, code lost:
    
        if (r0 == null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0172, code lost:
    
        if (r16 <= (r0.longValue() * 1000)) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0190, code lost:
    
        if (r16 < (r0.longValue() * 1000)) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0193, code lost:
    
        r0 = X.C13NU.LIZ(r18, r23, r24, r19);
        r1 = r5.LJFF;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0199, code lost:
    
        if (r1 == null) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x019b, code lost:
    
        r0 = r1.get(java.lang.Integer.valueOf(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01a5, code lost:
    
        if (r0 == null) goto L138;
     */
    /* JADX WARN: Removed duplicated region for block: B:124:0x020a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C20041113Mw LJFF(java.lang.String r13, com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r14, boolean r15, long r16, int r18, java.lang.String r19, float r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.simkit.impl.superresolution.SuperResolutionStrategyV2.LJFF(java.lang.String, com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel, boolean, long, int, java.lang.String, float, int, int, int, int):X.13Mw");
    }
}
