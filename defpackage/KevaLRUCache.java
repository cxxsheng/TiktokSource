package defpackage;

import X.C1921370zzQ;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class KevaLRUCache {
    public static final Keva LIZ;
    public static final int LIZIZ;
    public static final AnonymousClass1 LIZJ;
    public static final ReentrantLock LIZLLL;

    /* renamed from: KevaLRUCache$1, reason: invalid class name */
    public static final class AnonymousClass1 extends LinkedHashMap<String, String> {
        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<String, String>> entrySet() {
            return getEntries();
        }

        public /* bridge */ Set<Map.Entry<String, String>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<String> getKeys() {
            return super.keySet();
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<String> getValues() {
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
        public final /* bridge */ Collection<String> values() {
            return getValues();
        }

        public AnonymousClass1() {
            super(8, 0.75f, true);
        }

        public /* bridge */ boolean containsKey(String str) {
            return super.containsKey((Object) str);
        }

        public /* bridge */ boolean containsValue(String str) {
            return super.containsValue((Object) str);
        }

        public /* bridge */ String get(String str) {
            return (String) super.get((Object) str);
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
            if (!(obj instanceof String)) {
                return false;
            }
            return containsValue((String) obj);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ String get(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            return get((String) obj);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ String remove(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            return remove((String) obj);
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
        public boolean removeEldestEntry(Map.Entry<String, String> eldest) {
            Intrinsics.checkNotNullParameter(eldest, "eldest");
            if (size() > KevaLRUCache.LIZIZ) {
                return true;
            }
            return false;
        }

        public /* bridge */ String remove(String str) {
            return (String) super.remove((Object) str);
        }

        public /* bridge */ String getOrDefault(String str, String str2) {
            return (String) super.getOrDefault((Object) str, str2);
        }

        public /* bridge */ boolean remove(String str, String str2) {
            return super.remove((Object) str, (Object) str2);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            if (!(obj instanceof String)) {
                return obj2;
            }
            return getOrDefault((String) obj, (String) obj2);
        }

        public final /* bridge */ String getOrDefault(Object obj, String str) {
            if (!(obj instanceof String)) {
                return str;
            }
            return getOrDefault((String) obj, str);
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if (!(obj instanceof String) || !(obj2 instanceof String)) {
                return false;
            }
            return remove((String) obj, (String) obj2);
        }
    }

    static {
        int iIntValue;
        ReentrantLock reentrantLock = new ReentrantLock();
        LIZLLL = reentrantLock;
        reentrantLock.lock();
        try {
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("gamecp_game_apk_md5", 1);
            Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
            LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
            Integer numLJIIIIZZ = C1921370zzQ.LIZ.getValue().LJIIIIZZ();
            if (numLJIIIIZZ != null && numLJIIIIZZ.intValue() > 0) {
                iIntValue = numLJIIIIZZ.intValue();
            } else {
                iIntValue = 32;
            }
            LIZIZ = iIntValue;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("kevaLruCache max size: ");
            sb.append(iIntValue);
            GameCPLogger.LIZJ("game_apk_md5_KevaLRUCache", StringBuilderCache.release(sb));
            LIZJ = new AnonymousClass1();
            GameCPLogger.LIZJ("game_apk_md5_KevaLRUCache", "KevaLRUCache init cache-----start");
            Map<String, ?> all = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getAll();
            Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                LIZJ.put(key, String.valueOf(value));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("key:");
                sb2.append(key);
                sb2.append("  value: ");
                sb2.append(value);
                GameCPLogger.LIZJ("game_apk_md5_KevaLRUCache", StringBuilderCache.release(sb2));
            }
            GameCPLogger.LIZJ("game_apk_md5_KevaLRUCache", "KevaLRUCache init cache------end");
        } finally {
            LIZLLL.unlock();
        }
    }

    public static String LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ReentrantLock reentrantLock = LIZLLL;
        reentrantLock.lock();
        try {
            AnonymousClass1 anonymousClass1 = LIZJ;
            String str = (String) anonymousClass1.get((Object) key);
            if (str != null) {
                anonymousClass1.put(key, str);
            } else {
                str = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("KevaLRUCache.get()  key:");
            sb.append(key);
            sb.append("  value: ");
            sb.append(str);
            GameCPLogger.LIZJ("game_apk_md5_KevaLRUCache", StringBuilderCache.release(sb));
            reentrantLock.unlock();
            return str;
        } catch (Throwable th) {
            try {
                GameCPLogger.e("game_apk_md5_KevaLRUCache", "KevaLRUCache.get() error", th);
                return null;
            } finally {
                LIZLLL.unlock();
            }
        }
    }

    public static void LIZJ(String str) {
        String str2 = (String) StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null).get(0);
        Set<String> setKeySet = LIZJ.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            String str3 = (String) obj;
            Intrinsics.checkNotNull(str3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append('_');
            if (StringsKt__StringsJVMKt.startsWith$default(str3, StringBuilderCache.release(sb), false, 2, null)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str4 = (String) it.next();
            LIZJ.remove((Object) str4);
            LIZ.erase(str4);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("KevaLRUCache.removeOldVersionMd5() remove key: ");
            sb2.append(str4);
            GameCPLogger.LIZJ("game_apk_md5_KevaLRUCache", StringBuilderCache.release(sb2));
        }
    }

    public static void LIZIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ReentrantLock reentrantLock = LIZLLL;
        reentrantLock.lock();
        try {
            AnonymousClass1 anonymousClass1 = LIZJ;
            if (anonymousClass1.size() >= LIZIZ) {
                Set<String> setKeySet = anonymousClass1.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                Object objFirst = CollectionsKt___CollectionsKt.first(setKeySet);
                Intrinsics.checkNotNullExpressionValue(objFirst, "first(...)");
                String str = (String) objFirst;
                anonymousClass1.remove((Object) str);
                LIZ.erase(str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("KevaLRUCache.put()  key:");
                sb.append(key);
                sb.append("  value:");
                sb.append(value);
                sb.append(", remove eldestKey:");
                sb.append(str);
                GameCPLogger.LIZJ("game_apk_md5_KevaLRUCache", StringBuilderCache.release(sb));
            }
            LIZJ(key);
            anonymousClass1.put(key, value);
            LIZ.storeString(key, value);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("KevaLRUCache.put() real put, key:");
            sb2.append(key);
            sb2.append("  value:");
            sb2.append(value);
            GameCPLogger.LIZJ("game_apk_md5_KevaLRUCache", StringBuilderCache.release(sb2));
            reentrantLock.unlock();
        } catch (Throwable th) {
            try {
                GameCPLogger.e("game_apk_md5_KevaLRUCache", "KevaLRUCache.put() error", th);
            } finally {
                LIZLLL.unlock();
            }
        }
    }
}
