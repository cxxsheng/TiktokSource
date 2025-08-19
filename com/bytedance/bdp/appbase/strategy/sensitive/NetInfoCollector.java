package com.bytedance.bdp.appbase.strategy.sensitive;

import X.C0JS5;
import X.C475450Idw;
import android.webkit.ValueCallback;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class NetInfoCollector {
    public static ValueCallback<String> LJI;
    public static String LIZ = "";
    public static final NetInfoCollector$netRecords$1 LIZIZ = new NetInfoCollector$netRecords$1();
    public static final HashSet<String> LIZJ = SetsKt__SetsKt.hashSetOf(".ttf", ".otf", ".ttc", ".woff", ".woff2");
    public static final HashSet<String> LIZLLL = SetsKt__SetsKt.hashSetOf("https://mon.zijieapi.com", "https://mon.snssdk.com");
    public static final HashSet<String> LJ = SetsKt__SetsKt.hashSetOf("jpg", "jpeg", "png", "gif", LiveAudienceAvatarConfig.V2, "svg", "avif", "apng");
    public static final HashSet<String> LJFF = new HashSet<>();
    public static final ReentrantReadWriteLock LJII = new ReentrantReadWriteLock();
    public static final AtomicBoolean LJIIIIZZ = new AtomicBoolean(false);
    public static final AtomicBoolean LJIIIZ = new AtomicBoolean(false);
    public static int LJIIJ = 100;

    public enum NetType {
        API,
        IMAGE,
        VIDEO,
        H5IMAGE,
        PREVIEWIMAGE
    }

    public static void LIZIZ(C475450Idw c475450Idw) {
        int readHoldCount;
        HashSet<String> hashSet = LJFF;
        if (hashSet.isEmpty()) {
            return;
        }
        HashSet hashSet2 = new HashSet();
        ReentrantReadWriteLock.ReadLock lock = LJII.readLock();
        lock.lock();
        try {
            int i = 0;
            if (!hashSet.isEmpty()) {
                Set<String> setKeySet = c475450Idw.LIZIZ.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "record.images.keys");
                hashSet2.addAll(CollectionsKt___CollectionsKt.intersect(hashSet, setKeySet));
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("图片素材通缉令命中: ");
                    sb.append(str);
                    BdpLogger.i("NetInfoCollector", StringBuilderCache.release(sb));
                    ValueCallback<String> valueCallback = LJI;
                    if (valueCallback != null) {
                        valueCallback.onReceiveValue(str);
                    }
                }
            }
            lock.unlock();
            if (!hashSet2.isEmpty()) {
                ReentrantReadWriteLock reentrantReadWriteLock = LJII;
                ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock.readLock();
                if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                    readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                    for (int i2 = 0; i2 < readHoldCount; i2++) {
                        lock2.unlock();
                    }
                } else {
                    readHoldCount = 0;
                }
                ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                writeLock.lock();
                try {
                    LJFF.removeAll(hashSet2);
                } finally {
                    while (i < readHoldCount) {
                        lock2.lock();
                        i++;
                    }
                    writeLock.unlock();
                }
            }
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    public static void LIZ(NetType netType, String url, String str) {
        Intrinsics.checkNotNullParameter(netType, "netType");
        Intrinsics.checkNotNullParameter(url, "url");
        if ((!LJIIIIZZ.get() || netType != NetType.IMAGE) && !LJIIIZ.get()) {
            return;
        }
        NetInfoCollector$netRecords$1 netInfoCollector$netRecords$1 = LIZIZ;
        synchronized (netInfoCollector$netRecords$1) {
            String str2 = LIZ;
            Object c475450Idw = netInfoCollector$netRecords$1.get((Object) str2);
            if (c475450Idw == null) {
                c475450Idw = new C475450Idw(LIZ);
                netInfoCollector$netRecords$1.put(str2, c475450Idw);
            }
            C475450Idw c475450Idw2 = (C475450Idw) c475450Idw;
            int i = C0JS5.LIZ[netType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                HashMap<String, String> map = c475450Idw2.LIZLLL;
                                if (str == null) {
                                    str = "";
                                }
                                map.put(url, str);
                            }
                        } else {
                            HashSet<String> hashSet = LIZLLL;
                            if (!(hashSet instanceof Collection) || !hashSet.isEmpty()) {
                                Iterator<String> it = hashSet.iterator();
                                while (it.hasNext()) {
                                    if (StringsKt__StringsJVMKt.startsWith$default(url, it.next(), false, 2, null)) {
                                        return;
                                    }
                                }
                            }
                            HashMap<String, String> map2 = c475450Idw2.LIZJ;
                            if (str == null) {
                                str = "";
                            }
                            map2.put(url, str);
                        }
                    } else {
                        HashMap<String, String> map3 = c475450Idw2.LIZIZ;
                        if (str == null) {
                            str = "";
                        }
                        map3.put(url, str);
                        LIZIZ(c475450Idw2);
                    }
                } else {
                    if (!LJ.contains(StringsKt__StringsKt.substringBefore$default(StringsKt__StringsKt.substringAfterLast$default(url, '.', (String) null, 2, (Object) null), '?', (String) null, 2, (Object) null))) {
                        return;
                    }
                    HashMap<String, String> map4 = c475450Idw2.LIZIZ;
                    if (str == null) {
                        str = "";
                    }
                    map4.put(url, str);
                    LIZIZ(c475450Idw2);
                }
            } else {
                if (!StringsKt__StringsJVMKt.startsWith$default(url, "https://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(url, "http://", false, 2, null)) {
                    return;
                }
                if (LIZJ.contains(StringsKt__StringsKt.substringBefore$default(StringsKt__StringsKt.substringAfterLast$default(url, '.', (String) null, 2, (Object) null), '?', (String) null, 2, (Object) null))) {
                    return;
                }
                HashMap<String, String> map5 = c475450Idw2.LIZIZ;
                if (str == null) {
                    str = "";
                }
                map5.put(url, str);
                LIZIZ(c475450Idw2);
            }
        }
    }
}
