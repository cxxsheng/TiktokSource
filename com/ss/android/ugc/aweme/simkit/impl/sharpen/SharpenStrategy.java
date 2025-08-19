package com.ss.android.ugc.aweme.simkit.impl.sharpen;

import X.C13NR;
import X.C13NU;
import X.C930150aCg;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.model.SimPlayerSharpenConfig;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class SharpenStrategy implements C13NR {
    public static final Lazy<SharpenStrategy> LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(984));
    public volatile long LIZ;
    public volatile float LIZLLL;
    public volatile int LJFF;
    public final SimPlayerSharpenConfig LJI;
    public final Queue<C930150aCg> LJII;
    public final Map<String, Boolean> LJIIIIZZ;
    public final Lazy LJIIIZ;
    public volatile double LIZIZ = 0.2d;
    public final LinkedList<Boolean> LIZJ = new LinkedList<>();
    public final Object LJ = new Object();

    public SharpenStrategy() {
        SimPlayerSharpenConfig sharpenConfig = PlayerSettingCenter.INSTANCE.getSharpenConfig();
        this.LJI = sharpenConfig == null ? new SimPlayerSharpenConfig() : sharpenConfig;
        this.LJII = new ConcurrentLinkedQueue();
        Map<String, Boolean> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap<String, Boolean>() { // from class: com.ss.android.ugc.aweme.simkit.impl.sharpen.SharpenStrategy$openSharpenIdSet$1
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
                if (size() > 200) {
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
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        this.LJIIIIZZ = mapSynchronizedMap;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 776));
    }

    @Override // X.C13NR
    public final int LIZ(String str, boolean z, long j, int i, String str2, float f, int i2, int i3, int i4) {
        if (!((Boolean) this.LJIIIZ.getValue()).booleanValue()) {
            return 1;
        }
        if (TextUtils.isEmpty(str)) {
            return 8;
        }
        SimPlayerSharpenConfig simPlayerSharpenConfig = this.LJI;
        if (!simPlayerSharpenConfig.enable) {
            return 0;
        }
        if (z) {
            if (!simPlayerSharpenConfig.enableDash) {
                return 4;
            }
        } else {
            if (C13NU.LIZ(i, i3, i4, str2) == 0) {
                return 5;
            }
            if (!SimPlayerSharpenConfig.belowDurationThreshold(this.LJI, i, str2, i3, i4, j)) {
                return 6;
            }
            if (f > 1.0f && !SimPlayerSharpenConfig.enableHorizontalVideoSharpen(this.LJI)) {
                return 7;
            }
            if (TextUtils.isEmpty(str)) {
                return 8;
            }
            if (!SimPlayerSharpenConfig.belowFpsThreshold(this.LJI, i2)) {
                return 9;
            }
        }
        if (!this.LJI.enable) {
            return 0;
        }
        while (true) {
            Object objPoll = ((ConcurrentLinkedQueue) this.LJII).poll();
            if (objPoll == null) {
                break;
            }
            if (this.LJIIIIZZ.containsKey(((C930150aCg) objPoll).LIZ)) {
                synchronized (this.LJ) {
                    this.LIZJ.offer(Boolean.valueOf(((C930150aCg) objPoll).LIZIZ));
                    if (this.LIZJ.size() > 10) {
                        this.LIZJ.removeFirst();
                    }
                    Iterator<Boolean> it = this.LIZJ.iterator();
                    int i5 = 0;
                    int i6 = 0;
                    while (it.hasNext()) {
                        if (it.next().booleanValue()) {
                            i6++;
                        } else {
                            i5++;
                        }
                    }
                    int i7 = i5 + i6;
                    if (i7 > 0) {
                        this.LIZLLL = (i6 * 1.0f) / i7;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updatePlayTime pendingPlayTimeMsg ");
                    sb.append(objPoll);
                    sb.append(" referSharpenCnt ");
                    sb.append(this.LIZJ);
                    sb.append(" currentPercent ");
                    sb.append(this.LIZLLL);
                    StringBuilderCache.release(sb);
                }
            }
        }
        int i8 = this.LJI.closeSpFromBegin;
        if (i8 > 0 && this.LJFF < i8) {
            return 2;
        }
        if (this.LIZIZ < this.LJI.batteryPercent) {
            return 1;
        }
        int i9 = 100;
        if (100 != 100) {
            if (100 != 3) {
                if (100 != 100) {
                    return 100;
                }
                Map<String, Boolean> map = this.LJIIIIZZ;
                Intrinsics.checkNotNull(str);
                map.put(str, Boolean.TRUE);
                return i9;
            }
            Map<String, Boolean> map2 = this.LJIIIIZZ;
            Intrinsics.checkNotNull(str);
            map2.put(str, Boolean.FALSE);
            return i9;
        }
        if (this.LJI.vvPercent < 1.0d && this.LIZLLL >= this.LJI.vvPercent) {
            i9 = 3;
            Map<String, Boolean> map22 = this.LJIIIIZZ;
            Intrinsics.checkNotNull(str);
            map22.put(str, Boolean.FALSE);
            return i9;
        }
        i9 = 100;
        Map<String, Boolean> map3 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(str);
        map3.put(str, Boolean.TRUE);
        return i9;
    }
}
