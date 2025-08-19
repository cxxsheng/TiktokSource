package com.bytedance.bdp.app.miniapp.reader.host;

import X.C1096570eX6;
import X.C2222881BsZ;
import X.C2223351BtK;
import X.C2223361BtL;
import X.C2223371BtM;
import X.InterfaceC2223401BtP;
import X.InterfaceC473280IaR;
import Y.AComparatorS65S0000000_11;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.security.SensitiveService;
import com.bytedance.bdp.app.miniapp.reader.domain.model.raw.Chapter;
import com.bytedance.bdp.app.miniapp.reader.domain.storage.IDataStorage;
import com.bytedance.bdp.app.miniapp.reader.util.ReaderEventUtil;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.reader.model.NovelDataApiResult;
import com.tt.miniapp.storage.kv.AbsKVStorage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS0S1100300_47;
import kotlin.jvm.internal.ALambdaS0S1200300_47;
import kotlin.jvm.internal.ALambdaS221S1100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class ReaderDataStorageService extends ContextService<BdpAppContext> implements IDataStorage {
    public static final C2223371BtM Companion = new Object() { // from class: X.1BtM
    };
    public final BdpAppContext a;
    public final ConcurrentHashMap<String, AbsKVStorage> b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final Lazy h;
    public final Set<String> i;
    public final Set<String> j;
    public final long k;
    public final long l;

    /* renamed from: m, reason: collision with root package name */
    public final long f7418m;
    public InterfaceC473280IaR mListener;
    public final Lazy n;
    public ConcurrentHashMap<String, Long> runningDetectTask;

    public final BdpAppContext getContext() {
        return this.a;
    }

    public final String getLRU_CONTENT_RECENTLY_USED_KEY() {
        return this.c;
    }

    public final String getSDK_STORAGE_BOOK_IDS_KEY() {
        return this.d;
    }

    public final String getSDK_STORAGE_SIZE_SUM_KEY() {
        return this.f;
    }

    public final Set<String> getSdkStorageBookIds() {
        return this.i;
    }

    public final String getUSER_STORAGE_BOOK_IDS_KEY() {
        return this.e;
    }

    public final String getUSER_STORAGE_SIZE_SUM_KEY() {
        return this.g;
    }

    public final Set<String> getUserStorageBookIds() {
        return this.j;
    }

    public final C2223361BtL LIZIZ() {
        return (C2223361BtL) this.h.getValue();
    }

    public final SensitiveService getSensitiveService() {
        return (SensitiveService) this.n.getValue();
    }

    public final synchronized long calculateSdkStorageSizeSum() {
        long j;
        long currentSize;
        Iterator<String> it = this.i.iterator();
        j = 0;
        while (it.hasNext()) {
            AbsKVStorage orCreateKVStorage = getOrCreateKVStorage("sdk", it.next());
            if (orCreateKVStorage != null) {
                currentSize = orCreateKVStorage.getCurrentSize();
            } else {
                currentSize = 0;
            }
            j += currentSize;
        }
        return j;
    }

    public final synchronized long calculateUserStorageSizeSum() {
        long j;
        long currentSize;
        Iterator<String> it = this.j.iterator();
        j = 0;
        while (it.hasNext()) {
            AbsKVStorage orCreateKVStorage = getOrCreateKVStorage("user", it.next());
            if (orCreateKVStorage != null) {
                currentSize = orCreateKVStorage.getCurrentSize();
            } else {
                currentSize = 0;
            }
            j += currentSize;
        }
        return j;
    }

    public final synchronized void LJ() {
        JSONArray jSONArray = new JSONArray();
        for (String str : this.i) {
            if (true ^ StringsKt__StringsKt.isBlank(str)) {
                jSONArray.put(str);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("submitSdkStorageBookIds: ");
        sb.append(jSONArray);
        BdpLogger.i("ReaderDataStorageService", StringBuilderCache.release(sb));
        LIZIZ().setValue(this.d, jSONArray.toString(), "sdk_storage_book_ids");
    }

    public final synchronized void LJFF() {
        JSONArray jSONArray = new JSONArray();
        for (String str : this.j) {
            if (true ^ StringsKt__StringsKt.isBlank(str)) {
                jSONArray.put(str);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("submitUserStorageBookIds: ");
        sb.append(jSONArray);
        BdpLogger.i("ReaderDataStorageService", StringBuilderCache.release(sb));
        LIZIZ().setValue(this.e, jSONArray.toString(), "user_storage_book_ids");
    }

    public final void registerListener(InterfaceC473280IaR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mListener = listener;
    }

    @Deprecated(message = "尽量别用，有性能问题")
    public List<C2222881BsZ> getChapterMeta(String bookId) {
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.bdp.app.miniapp.reader.domain.storage.IDataStorage
    public boolean checkSwitch(IDataStorage.SwitchType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        String value = LIZIZ().getValue(type.getKey());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checking switch type=");
        sb.append(type);
        sb.append(", res=");
        sb.append(value);
        BdpLogger.i("ReaderDataStorageService", StringBuilderCache.release(sb));
        return Intrinsics.areEqual(value, "true");
    }

    public final Map<String, Long> getContentRecentlyUsed(AbsKVStorage storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        String value = storage.getValue(this.c);
        if (value != null) {
            JsonUtils.Companion companion = JsonUtils.Companion;
            companion.forEachJSONObject(companion.safeToJsonArray(value), new Function2<Integer, JSONObject, Unit>() { // from class: com.bytedance.bdp.app.miniapp.reader.host.ReaderDataStorageService$getContentRecentlyUsed$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, JSONObject jSONObject) {
                    num.intValue();
                    JSONObject jsonObject = jSONObject;
                    Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                    String key = jsonObject.optString("key", "");
                    String strOptString = jsonObject.optString("timestamp", "");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(\"timestamp\", \"\")");
                    Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strOptString);
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    if ((!StringsKt__StringsKt.isBlank(key)) && longOrNull != null) {
                        linkedHashMap.put(key, longOrNull);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReaderDataStorageService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = new ConcurrentHashMap<>();
        this.c = "__lru_content_recently_used__";
        this.d = "__sdk_storages_book_ids__";
        this.e = "__user_storages_book_ids__";
        this.f = "__sdk_storage_size_sum__";
        this.g = "__user_storage_size_sum__";
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(25));
        this.i = new LinkedHashSet();
        this.j = new LinkedHashSet();
        Lazy lazy = ReaderSettingsHelper.LIZ;
        this.k = ((Number) ReaderSettingsHelper.LIZ.getValue()).longValue();
        this.l = ((Number) ReaderSettingsHelper.LIZIZ.getValue()).longValue();
        this.f7418m = ((Number) ReaderSettingsHelper.LIZJ.getValue()).longValue();
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(122));
        this.runningDetectTask = new ConcurrentHashMap<>();
        String value = LIZIZ().getValue("__sdk_storages_book_ids__");
        if (value != null) {
            try {
                JSONArray jSONArraySafeToJsonArray = JsonUtils.Companion.safeToJsonArray(value);
                int length = jSONArraySafeToJsonArray.length();
                for (int i = 0; i < length; i++) {
                    String bookId = jSONArraySafeToJsonArray.optString(i);
                    Intrinsics.checkNotNullExpressionValue(bookId, "bookId");
                    if (!StringsKt__StringsKt.isBlank(bookId)) {
                        this.i.add(bookId);
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.hos.rea3", "<i", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        String value2 = LIZIZ().getValue(this.e);
        if (value2 != null) {
            try {
                JSONArray jSONArraySafeToJsonArray2 = JsonUtils.Companion.safeToJsonArray(value2);
                int length2 = jSONArraySafeToJsonArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    String bookId2 = jSONArraySafeToJsonArray2.optString(i2);
                    Intrinsics.checkNotNullExpressionValue(bookId2, "bookId");
                    if (!StringsKt__StringsKt.isBlank(bookId2)) {
                        this.j.add(bookId2);
                    }
                }
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.rea1.hos.rea3", "<i", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public final synchronized void sdkBookLru(C2223361BtL c2223361BtL) {
        if (c2223361BtL.getCurrentSize() <= this.l) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentSize=");
            sb.append(c2223361BtL.getCurrentSize());
            sb.append(" not meet the limit=");
            sb.append(this.l);
            sb.append(", return");
            BdpLogger.i("ReaderDataStorageService", StringBuilderCache.release(sb));
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<String, Long> contentRecentlyUsed = getContentRecentlyUsed(c2223361BtL);
        for (Pair pair : CollectionsKt___CollectionsKt.sortedWith(MapsKt___MapsKt.toList(contentRecentlyUsed), new Comparator() { // from class: X.02Bn
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues((Long) ((Pair) t2).getSecond(), (Long) ((Pair) t3).getSecond());
            }
        })) {
            if (c2223361BtL.getCurrentSize() > this.l) {
                c2223361BtL.remove((String) pair.getFirst());
                contentRecentlyUsed.remove(pair.getFirst());
            } else {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                updateContentRecentlyUsed(c2223361BtL, contentRecentlyUsed);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("book lru done, use time ");
                sb2.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
                sb2.append(", currentSize=");
                sb2.append(c2223361BtL.getCurrentSize());
                sb2.append(" / limit=");
                sb2.append(this.l);
                BdpLogger.i("ReaderDataStorageService", StringBuilderCache.release(sb2));
                return;
            }
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        updateContentRecentlyUsed(c2223361BtL, contentRecentlyUsed);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("book lru done (all removed), use time ");
        sb3.append(jCurrentTimeMillis3 - jCurrentTimeMillis);
        sb3.append(", currentSize=");
        sb3.append(c2223361BtL.getCurrentSize());
        sb3.append(" / limit=");
        sb3.append(this.l);
        BdpLogger.i("ReaderDataStorageService", StringBuilderCache.release(sb3));
    }

    public List<C1096570eX6> getAttachment(String bookId, String chapterId) {
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final String generateDetectTaskKey(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('-');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public Integer getIndexByChapterId(String bookId, String chapterId) {
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        AbsKVStorage orCreateKVStorage = getOrCreateKVStorage("sdk", bookId);
        Integer intOrNull = null;
        if (orCreateKVStorage == null || StringsKt__StringsKt.isBlank(chapterId)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("__content_id_");
        sb.append(chapterId);
        String value = orCreateKVStorage.getValue(StringBuilderCache.release(sb));
        if (value != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(value);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("query content meta index of contentId=");
        sb2.append(chapterId);
        sb2.append(" is ");
        sb2.append(intOrNull);
        BdpLogger.i("ReaderDataStorageService", StringBuilderCache.release(sb2));
        return intOrNull;
    }

    public final void updateContentRecentlyUsed(AbsKVStorage storage, Map<String, Long> map) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(map, "map");
        JSONArray jSONArray = new JSONArray();
        try {
            for (Map.Entry<String, Long> entry : map.entrySet()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", entry.getKey());
                jSONObject.put("timestamp", entry.getValue().longValue());
                jSONArray.put(jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.hos.rea3", "ucon2rec27use2", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("ReaderDataStorageService", e);
        }
        storage.setValue(this.c, jSONArray.toString(), "lru_content_recently_used");
    }

    public static boolean LIZLLL(String str, String str2) {
        if (!CollectionsKt___CollectionsKt.contains((List) ReaderSettingsHelper.LJIIIZ.getValue(), str) && !CollectionsKt___CollectionsKt.contains((List) ReaderSettingsHelper.LJIIIIZZ.getValue(), str2)) {
            if (!CollectionsKt___CollectionsKt.contains((List) ReaderSettingsHelper.LJIIJJI.getValue(), str) && !CollectionsKt___CollectionsKt.contains((List) ReaderSettingsHelper.LJIIJ.getValue(), str2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("shouldDetectWords: no list hit, appId=");
                sb.append(str);
                sb.append(", bookId=");
                sb.append(str2);
                sb.append(", return ");
                Lazy lazy = ReaderSettingsHelper.LJII;
                sb.append(((Boolean) lazy.getValue()).booleanValue());
                BdpLogger.i("ReaderDataStorageService", StringBuilderCache.release(sb));
                return ((Boolean) lazy.getValue()).booleanValue();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("shouldDetectWords: hit black list, appId=");
            sb2.append(str);
            sb2.append(", bookId=");
            sb2.append(str2);
            sb2.append(", return true");
            BdpLogger.i("ReaderDataStorageService", StringBuilderCache.release(sb2));
            return true;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("shouldDetectWords: hit white list, appId=");
        sb3.append(str);
        sb3.append(", bookId=");
        sb3.append(str2);
        sb3.append(", return false");
        BdpLogger.i("ReaderDataStorageService", StringBuilderCache.release(sb3));
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<com.bytedance.bdp.app.miniapp.reader.domain.model.raw.Chapter.LockState, java.lang.Integer> LIZ(java.lang.String r26, java.lang.String r27) {
        /*
            r25 = this;
            long r13 = java.lang.System.currentTimeMillis()
            com.bytedance.bdp.app.miniapp.reader.domain.model.raw.Chapter$LockState r1 = com.bytedance.bdp.app.miniapp.reader.domain.model.raw.Chapter.LockState.UNKNOWN
            java.lang.String r0 = "user"
            r2 = r26
            r9 = r25
            com.tt.miniapp.storage.kv.AbsKVStorage r6 = r9.getOrCreateKVStorage(r0, r2)
            r5 = 1
            r0 = 0
            if (r6 == 0) goto L96
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r3 = "__user_contents_status_"
            r4.append(r3)
            r8 = r27
            r4.append(r8)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            java.lang.String r7 = r6.getValue(r3)
            if (r7 == 0) goto L96
            java.lang.Object[] r6 = new java.lang.Object[r5]
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r3 = "getContent: "
            r4.append(r3)
            r4.append(r8)
            java.lang.String r3 = " userContentsMetaJsonRaw="
            r4.append(r3)
            r4.append(r7)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            r6[r0] = r3
            java.lang.String r3 = "ReaderDataStorageService"
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r3, r6)
            com.bytedance.bdp.bdpbase.util.JsonUtils$Companion r3 = com.bytedance.bdp.bdpbase.util.JsonUtils.Companion
            org.json.JSONObject r10 = r3.safeToJsonObj(r7)
            if (r10 == 0) goto L96
            java.lang.String r4 = "status"
            r3 = -1
            int r4 = r10.optInt(r4, r3)
            if (r4 == 0) goto L93
            if (r4 == r5) goto L90
            r3 = 3
            if (r4 != r3) goto L6f
            com.bytedance.bdp.app.miniapp.reader.domain.model.raw.Chapter$LockState r1 = com.bytedance.bdp.app.miniapp.reader.domain.model.raw.Chapter.LockState.FREE_WORDS_LOCK
            java.lang.String r3 = "freeWords"
            int r3 = r10.optInt(r3, r0)
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r0)
        L6f:
            boolean r3 = com.bytedance.bdp.app.miniapp.reader.host.ReaderSettingsHelper.LIZIZ()
            if (r3 == 0) goto L87
            long r15 = java.lang.System.currentTimeMillis()
            long r11 = r15 - r13
            kotlin.jvm.internal.ALambdaS0S1200300_47 r8 = new kotlin.jvm.internal.ALambdaS0S1200300_47
            r18 = 1
            r17 = r2
            r8.<init>(r9, r10, r11, r13, r15, r17, r18)
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.postIOQuickly(r8)
        L87:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            return r0
        L90:
            com.bytedance.bdp.app.miniapp.reader.domain.model.raw.Chapter$LockState r1 = com.bytedance.bdp.app.miniapp.reader.domain.model.raw.Chapter.LockState.LOCKED
            goto L6f
        L93:
            com.bytedance.bdp.app.miniapp.reader.domain.model.raw.Chapter$LockState r1 = com.bytedance.bdp.app.miniapp.reader.domain.model.raw.Chapter.LockState.UNLOCKED
            goto L6f
        L96:
            boolean r3 = com.bytedance.bdp.app.miniapp.reader.host.ReaderSettingsHelper.LIZIZ()
            if (r3 == 0) goto L87
            long r21 = java.lang.System.currentTimeMillis()
            long r17 = r21 - r13
            kotlin.jvm.internal.ALambdaS0S1100300_47 r15 = new kotlin.jvm.internal.ALambdaS0S1100300_47
            r24 = 6
            r16 = r9
            r19 = r13
            r23 = r2
            r15.<init>(r16, r17, r19, r21, r23, r24)
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.postIOQuickly(r15)
            goto L87
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.reader.host.ReaderDataStorageService.LIZ(java.lang.String, java.lang.String):kotlin.Pair");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.String] */
    @Override // com.bytedance.bdp.app.miniapp.reader.domain.storage.IDataStorage
    public C2222881BsZ getChapterMetaById(String bookId, String chapterId) {
        int i;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            i = "sdk";
            AbsKVStorage orCreateKVStorage = getOrCreateKVStorage("sdk", bookId);
            try {
                if (orCreateKVStorage != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("__content_id_");
                    sb.append(chapterId);
                    String value = orCreateKVStorage.getValue(StringBuilderCache.release(sb));
                    if (value != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(value)) != null) {
                        C2222881BsZ chapterMetaByIndex = getChapterMetaByIndex(bookId, intOrNull.intValue());
                        if (ReaderSettingsHelper.LIZIZ()) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            BdpPool.postIOQuickly(new ALambdaS0S1200300_47(this, chapterMetaByIndex, jCurrentTimeMillis2 - jCurrentTimeMillis, jCurrentTimeMillis, jCurrentTimeMillis2, bookId, 0));
                        }
                        return chapterMetaByIndex;
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("query contentIndex for bookId=");
                sb2.append(bookId);
                sb2.append(", chapterId=");
                sb2.append(chapterId);
                sb2.append(" is null");
                BdpLogger.e("ReaderDataStorageService", StringBuilderCache.release(sb2));
                if (ReaderSettingsHelper.LIZIZ()) {
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    BdpPool.postIOQuickly(new ALambdaS0S1100300_47(this, jCurrentTimeMillis3 - jCurrentTimeMillis, jCurrentTimeMillis, jCurrentTimeMillis3, bookId, 0));
                }
                return null;
            } catch (JSONException e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.hos.rea3", "gcha5met1bid", "org/json/JSONException", ProfileManager.VERSION);
                Object[] objArr = new Object[i];
                objArr[0] = e;
                BdpLogger.e("ReaderDataStorageService", objArr);
                if (ReaderSettingsHelper.LIZIZ()) {
                    long jCurrentTimeMillis4 = System.currentTimeMillis();
                    BdpPool.postIOQuickly(new ALambdaS0S1100300_47(this, jCurrentTimeMillis4 - jCurrentTimeMillis, jCurrentTimeMillis, jCurrentTimeMillis4, bookId, 1));
                }
                return null;
            }
        } catch (JSONException e2) {
            e = e2;
            i = 1;
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.reader.domain.storage.IDataStorage
    public C2222881BsZ getChapterMetaByIndex(String bookId, int i) {
        JSONObject jSONObjectSafeToJsonObj;
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        AbsKVStorage orCreateKVStorage = getOrCreateKVStorage("sdk", bookId);
        if (orCreateKVStorage != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("__content_index_");
            sb.append(i);
            String value = orCreateKVStorage.getValue(StringBuilderCache.release(sb));
            if (value != null && (jSONObjectSafeToJsonObj = JsonUtils.Companion.safeToJsonObj(value)) != null) {
                String strOptString = jSONObjectSafeToJsonObj.optString("contentId");
                Intrinsics.checkNotNullExpressionValue(strOptString, "jo.optString(\"contentId\")");
                String strOptString2 = jSONObjectSafeToJsonObj.optString("type");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "jo.optString(\"type\")");
                String strOptString3 = jSONObjectSafeToJsonObj.optString("formatType");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "jo.optString(\"formatType\")");
                String strOptString4 = jSONObjectSafeToJsonObj.optString("volumeId");
                Intrinsics.checkNotNullExpressionValue(strOptString4, "jo.optString(\"volumeId\")");
                String strOptString5 = jSONObjectSafeToJsonObj.optString("name");
                Intrinsics.checkNotNullExpressionValue(strOptString5, "jo.optString(\"name\")");
                return new C2222881BsZ(strOptString, strOptString2, strOptString3, strOptString4, bookId, strOptString5, jSONObjectSafeToJsonObj.optInt("totalWordCnt"), i, jSONObjectSafeToJsonObj);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("query meta for bookId=");
        sb2.append(bookId);
        sb2.append(", contentIndex=");
        sb2.append(i);
        sb2.append(" is null");
        BdpLogger.e("ReaderDataStorageService", StringBuilderCache.release(sb2));
        return null;
    }

    public final AbsKVStorage getOrCreateKVStorage(String cacheType, String bookId) {
        String appId;
        AbsKVStorage absKVStorage;
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cacheType);
        sb.append('_');
        sb.append(bookId);
        String strRelease = StringBuilderCache.release(sb);
        if (!this.b.containsKey(strRelease) || (absKVStorage = this.b.get(strRelease)) == null) {
            if (Intrinsics.areEqual(cacheType, "sdk")) {
                if (this.i.add(bookId)) {
                    LJ();
                }
                C2223361BtL c2223361BtL = new C2223361BtL(bookId);
                this.b.put(strRelease, c2223361BtL);
                return c2223361BtL;
            }
            if (!Intrinsics.areEqual(cacheType, "user") || (appId = this.a.getAppInfo().getAppId()) == null) {
                return null;
            }
            if ((!StringsKt__StringsKt.isBlank(bookId)) && this.j.add(bookId)) {
                LJFF();
            }
            C2223351BtK c2223351BtK = new C2223351BtK(bookId, appId);
            this.b.put(strRelease, c2223351BtK);
            return c2223351BtK;
        }
        return absKVStorage;
    }

    @Override // com.bytedance.bdp.app.miniapp.reader.domain.storage.IDataStorage
    public Chapter getContent(final String bookId, String chapterId) {
        String value;
        final JSONObject jSONObjectSafeToJsonObj;
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        BdpPool.postIOQuickly(new ALambdaS221S1100000_47(this, bookId, 7));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            C2222881BsZ chapterMetaById = getChapterMetaById(bookId, chapterId);
            if (chapterMetaById == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getContent: ");
                sb.append(chapterId);
                sb.append(" chapterMeta is null");
                BdpLogger.e("ReaderDataStorageService", StringBuilderCache.release(sb));
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (ReaderSettingsHelper.LIZIZ()) {
                    BdpPool.postIOQuickly(new ALambdaS0S1100300_47(this, jCurrentTimeMillis2 - jCurrentTimeMillis, jCurrentTimeMillis, jCurrentTimeMillis2, bookId, 5));
                }
                return null;
            }
            Pair<Chapter.LockState, Integer> pairLIZ = LIZ(bookId, chapterId);
            Chapter.LockState first = pairLIZ.getFirst();
            int iIntValue = pairLIZ.getSecond().intValue();
            if (Intrinsics.areEqual(chapterMetaById.LIZIZ, "volume")) {
                first = Chapter.LockState.UNLOCKED;
            }
            AbsKVStorage orCreateKVStorage = getOrCreateKVStorage("sdk", bookId);
            if (orCreateKVStorage != null && (value = orCreateKVStorage.getValue(String.valueOf(chapterId))) != null && (jSONObjectSafeToJsonObj = JsonUtils.Companion.safeToJsonObj(value)) != null) {
                int iOptInt = jSONObjectSafeToJsonObj.optInt("endingTopOffset");
                int iOptInt2 = jSONObjectSafeToJsonObj.optInt("endingBottomOffset");
                String endingText = jSONObjectSafeToJsonObj.optString("endingText");
                JSONObject jSONObjectOptJSONObject = jSONObjectSafeToJsonObj.optJSONObject("contentDetail");
                if (jSONObjectOptJSONObject == null) {
                    BdpLogger.e("ReaderDataStorageService", "getContent: detailJo is null");
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    if (ReaderSettingsHelper.LIZIZ()) {
                        BdpPool.postIOQuickly(new ALambdaS0S1100300_47(this, jCurrentTimeMillis3 - jCurrentTimeMillis, jCurrentTimeMillis, jCurrentTimeMillis3, bookId, 3));
                    }
                    return null;
                }
                String title = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_TITLE);
                String content = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_CONTENT);
                String coverImgUrl = jSONObjectOptJSONObject.optString("coverImg");
                final long jCurrentTimeMillis4 = System.currentTimeMillis();
                AbsKVStorage orCreateKVStorage2 = getOrCreateKVStorage("sdk", bookId);
                if (orCreateKVStorage2 == null) {
                    return null;
                }
                Map<String, Long> contentRecentlyUsed = getContentRecentlyUsed(orCreateKVStorage2);
                contentRecentlyUsed.put(String.valueOf(chapterId), Long.valueOf(jCurrentTimeMillis));
                updateContentRecentlyUsed(orCreateKVStorage2, contentRecentlyUsed);
                orCreateKVStorage2.setValue("__timestamp__", String.valueOf(jCurrentTimeMillis), "timestamp");
                final long jCurrentTimeMillis5 = System.currentTimeMillis();
                if (ReaderSettingsHelper.LIZIZ()) {
                    final long j = jCurrentTimeMillis5 - jCurrentTimeMillis;
                    final long j2 = jCurrentTimeMillis5 - jCurrentTimeMillis4;
                    try {
                        BdpPool.postIOQuickly(new Function0<Unit>() { // from class: com.bytedance.bdp.app.miniapp.reader.host.ReaderDataStorageService.getContent.5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                ReaderEventUtil.LIZIZ(ReaderDataStorageService.this.getAppContext(), "sdk", "contentDetail", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectSafeToJsonObj).length(), j, j2, "read", true, jCurrentTimeMillis, jCurrentTimeMillis4, jCurrentTimeMillis5, ReaderDataStorageService.this.calculateSdkStorageSizeSum(), 0L, 0L, bookId);
                                return Unit.INSTANCE;
                            }
                        });
                    } catch (JSONException e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.hos.rea3", "gcon2", "org/json/JSONException", ProfileManager.VERSION);
                        BdpLogger.e("ReaderDataStorageService", e);
                        long jCurrentTimeMillis6 = System.currentTimeMillis();
                        if (ReaderSettingsHelper.LIZIZ()) {
                            BdpPool.postIOQuickly(new ALambdaS0S1100300_47(this, jCurrentTimeMillis6 - jCurrentTimeMillis, jCurrentTimeMillis, jCurrentTimeMillis6, bookId, 4));
                        }
                        return null;
                    }
                }
                String str = chapterMetaById.LIZ;
                Intrinsics.checkNotNullExpressionValue(title, "title");
                Intrinsics.checkNotNullExpressionValue(content, "content");
                Intrinsics.checkNotNullExpressionValue(coverImgUrl, "coverImgUrl");
                Intrinsics.checkNotNullExpressionValue(endingText, "endingText");
                return new Chapter(str, title, content, chapterMetaById, first, iIntValue, coverImgUrl, iOptInt, iOptInt2, endingText);
            }
            BdpLogger.e("ReaderDataStorageService", "getContent: contentJo is null");
            long jCurrentTimeMillis7 = System.currentTimeMillis();
            if (ReaderSettingsHelper.LIZIZ()) {
                BdpPool.postIOQuickly(new ALambdaS0S1100300_47(this, jCurrentTimeMillis7 - jCurrentTimeMillis, jCurrentTimeMillis, jCurrentTimeMillis7, bookId, 2));
            }
            return null;
        } catch (JSONException e2) {
            e = e2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003e A[PHI: r0
      0x003e: PHI (r0v6 java.lang.String) = (r0v24 java.lang.String), (r0v25 java.lang.String) binds: [B:4:0x0021, B:6:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.bdp.app.miniapp.reader.domain.storage.IDataStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.C2222881BsZ getNextChapterMetaById(java.lang.String r34, java.lang.String r35) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.reader.host.ReaderDataStorageService.getNextChapterMetaById(java.lang.String, java.lang.String):X.1BsZ");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003e A[PHI: r0
      0x003e: PHI (r0v6 java.lang.String) = (r0v24 java.lang.String), (r0v25 java.lang.String) binds: [B:4:0x0021, B:6:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.bdp.app.miniapp.reader.domain.storage.IDataStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.C2222881BsZ getPreviousChapterMetaById(java.lang.String r34, java.lang.String r35) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.reader.host.ReaderDataStorageService.getPreviousChapterMetaById(java.lang.String, java.lang.String):X.1BsZ");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void totalLruIfSumReachLimit(String str, List<String> list) {
        InterfaceC2223401BtP interfaceC2223401BtP;
        String strLIZ;
        InterfaceC2223401BtP interfaceC2223401BtP2;
        String strLIZ2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Intrinsics.areEqual(str, "sdk")) {
            long jCalculateSdkStorageSizeSum = calculateSdkStorageSizeSum();
            if (jCalculateSdkStorageSizeSum > this.k) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sdkStorageBookIds=");
                sb.append(this.i);
                BdpLogger.i("ReaderDataStorageService", StringBuilderCache.release(sb));
                Set<String> set = this.i;
                ArrayList arrayList = new ArrayList();
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    AbsKVStorage orCreateKVStorage = getOrCreateKVStorage(str, it.next());
                    if (orCreateKVStorage != null) {
                        arrayList.add(orCreateKVStorage);
                    }
                }
                for (AbsKVStorage absKVStorage : CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS65S0000000_11(0))) {
                    if (jCalculateSdkStorageSizeSum > this.k) {
                        if ((absKVStorage instanceof InterfaceC2223401BtP) && (interfaceC2223401BtP2 = (InterfaceC2223401BtP) absKVStorage) != null && (strLIZ2 = interfaceC2223401BtP2.LIZ()) != null && (!StringsKt__StringsKt.isBlank(strLIZ2)) && !list.contains(strLIZ2)) {
                            jCalculateSdkStorageSizeSum = RangesKt___RangesKt.coerceAtLeast(jCalculateSdkStorageSizeSum - absKVStorage.getCurrentSize(), 0L);
                            absKVStorage.clear();
                            this.i.remove(strLIZ2);
                        }
                    } else {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("sdk total lru done, use ");
                        sb2.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
                        sb2.append(", current totalSize=");
                        sb2.append(jCalculateSdkStorageSizeSum);
                        sb2.append(" / limit=");
                        sb2.append(this.k);
                        BdpLogger.i("ReaderDataStorageService", StringBuilderCache.release(sb2));
                        LJ();
                        return;
                    }
                }
                BdpLogger.i("ReaderDataStorageService", "sdk total lru done (all removed), use " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", current totalSize=" + jCalculateSdkStorageSizeSum + " / limit=" + this.k);
                LJ();
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("sdk total lru escaped, current totalSize=");
                sb3.append(jCalculateSdkStorageSizeSum);
                sb3.append(" / limit=");
                sb3.append(this.k);
                BdpLogger.i("ReaderDataStorageService", StringBuilderCache.release(sb3));
            }
        } else if (Intrinsics.areEqual(str, "user")) {
            long jCalculateUserStorageSizeSum = calculateUserStorageSizeSum();
            if (jCalculateUserStorageSizeSum > this.f7418m) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("userStorageBookIds=");
                sb4.append(this.j);
                BdpLogger.i("ReaderDataStorageService", StringBuilderCache.release(sb4));
                Set<String> set2 = this.j;
                ArrayList arrayList2 = new ArrayList();
                Iterator<String> it2 = set2.iterator();
                while (it2.hasNext()) {
                    AbsKVStorage orCreateKVStorage2 = getOrCreateKVStorage(str, it2.next());
                    if (orCreateKVStorage2 != null) {
                        arrayList2.add(orCreateKVStorage2);
                    }
                }
                for (AbsKVStorage absKVStorage2 : CollectionsKt___CollectionsKt.sortedWith(arrayList2, new AComparatorS65S0000000_11(1))) {
                    if (jCalculateUserStorageSizeSum > this.f7418m) {
                        if ((absKVStorage2 instanceof InterfaceC2223401BtP) && (interfaceC2223401BtP = (InterfaceC2223401BtP) absKVStorage2) != null && (strLIZ = interfaceC2223401BtP.LIZ()) != null && (!StringsKt__StringsKt.isBlank(strLIZ)) && !list.contains(strLIZ)) {
                            jCalculateUserStorageSizeSum = RangesKt___RangesKt.coerceAtLeast(jCalculateUserStorageSizeSum - absKVStorage2.getCurrentSize(), 0L);
                            absKVStorage2.clear();
                            this.j.remove(strLIZ);
                        }
                    } else {
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("user total lru done, use ");
                        sb5.append(jCurrentTimeMillis3 - jCurrentTimeMillis);
                        sb5.append(", current totalSize=");
                        sb5.append(jCalculateUserStorageSizeSum);
                        sb5.append(" / limit=");
                        sb5.append(this.f7418m);
                        BdpLogger.i("ReaderDataStorageService", StringBuilderCache.release(sb5));
                        LJFF();
                        return;
                    }
                }
                BdpLogger.i("ReaderDataStorageService", "user total lru done (all removed), use " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", current totalSize=" + jCalculateUserStorageSizeSum + " / limit=" + this.f7418m);
                LJFF();
            } else {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("user total lru escaped, current totalSize=");
                sb6.append(jCalculateUserStorageSizeSum);
                sb6.append(" / limit=");
                sb6.append(this.f7418m);
                BdpLogger.i("ReaderDataStorageService", StringBuilderCache.release(sb6));
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final NovelDataApiResult deleteNovelData(String cacheType, String bookId, String dataType, String key) {
        AbsKVStorage orCreateKVStorage;
        AbsKVStorage orCreateKVStorage2;
        AbsKVStorage orCreateKVStorage3;
        AbsKVStorage orCreateKVStorage4;
        AbsKVStorage orCreateKVStorage5;
        AbsKVStorage orCreateKVStorage6;
        AbsKVStorage orCreateKVStorage7;
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteNovelData: cacheType: ");
        sb.append(cacheType);
        sb.append(", bookId: ");
        sb.append(bookId);
        sb.append(", dataType: ");
        sb.append(dataType);
        sb.append(", key: ");
        sb.append(key);
        BdpLogger.i("ReaderDataStorageService", StringBuilderCache.release(sb));
        try {
            switch (dataType.hashCode()) {
                case -1244517786:
                    if (dataType.equals("userBookStatus") && (orCreateKVStorage = getOrCreateKVStorage(cacheType, bookId)) != null) {
                        orCreateKVStorage.remove(key);
                        break;
                    }
                    break;
                case -769574358:
                    if (dataType.equals("contentDetail") && (orCreateKVStorage2 = getOrCreateKVStorage(cacheType, bookId)) != null) {
                        orCreateKVStorage2.remove(key);
                        break;
                    }
                    break;
                case -567321830:
                    if (dataType.equals("contents") && (orCreateKVStorage3 = getOrCreateKVStorage(cacheType, bookId)) != null) {
                        orCreateKVStorage3.remove(key);
                        break;
                    }
                    break;
                case -484993961:
                    if (dataType.equals("userContentsStatus") && (orCreateKVStorage4 = getOrCreateKVStorage(cacheType, bookId)) != null) {
                        orCreateKVStorage4.remove(key);
                        break;
                    }
                    break;
                case 112680:
                    if (dataType.equals("raw") && (orCreateKVStorage5 = getOrCreateKVStorage(cacheType, bookId)) != null) {
                        orCreateKVStorage5.remove(key);
                        break;
                    }
                    break;
                case 3029737:
                    if (dataType.equals("book") && (orCreateKVStorage6 = getOrCreateKVStorage(cacheType, bookId)) != null) {
                        orCreateKVStorage6.remove(key);
                        break;
                    }
                    break;
                case 666702094:
                    if (dataType.equals("userSettings") && (orCreateKVStorage7 = getOrCreateKVStorage(cacheType, "")) != null) {
                        orCreateKVStorage7.remove(key);
                        break;
                    }
                    break;
            }
            return new NovelDataApiResult(0, "success", null);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.hos.rea3", "delnovd", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("ReaderDataStorageService", e);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            return new NovelDataApiResult(4, message, null);
        }
    }

    public final NovelDataApiResult LIZJ(int i, int i2, String str, String str2, String str3) throws JSONException {
        try {
            IntRange intRangeUntil = RangesKt___RangesKt.until(i, i2 + i);
            JSONArray jSONArray = new JSONArray();
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                AbsKVStorage orCreateKVStorage = getOrCreateKVStorage(str, str2);
                if (orCreateKVStorage != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("__content_index_");
                    sb.append(iNextInt);
                    String value = orCreateKVStorage.getValue(StringBuilderCache.release(sb));
                    if (value != null) {
                        jSONArray.put(new JSONObject(value));
                    }
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(str3, jSONArray.toString());
            return new NovelDataApiResult(0, "success", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.hos.rea3", "reacon2fmava", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("ReaderDataStorageService", e);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            return new NovelDataApiResult(4, message, null);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0152, code lost:
    
        if (r19.equals("userBookStatus") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0163, code lost:
    
        if (r19.equals("contentDetail") != false) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016b A[Catch: JSONException -> 0x019c, TryCatch #0 {JSONException -> 0x019c, blocks: (B:7:0x006e, B:63:0x0165, B:65:0x016b, B:68:0x0176, B:70:0x017c, B:72:0x0184, B:74:0x018c, B:76:0x0192, B:12:0x0080, B:14:0x0088, B:16:0x0091, B:18:0x0097, B:20:0x009f, B:22:0x00a7, B:24:0x00ad, B:26:0x00b6, B:29:0x00c0, B:31:0x00c8, B:33:0x00d7, B:35:0x00dd, B:37:0x00e6, B:39:0x00fc, B:41:0x0104, B:43:0x010c, B:45:0x0112, B:47:0x011c, B:49:0x0125, B:51:0x012d, B:54:0x013e, B:56:0x0143, B:58:0x014c, B:61:0x015d, B:60:0x0154), top: B:86:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0176 A[Catch: JSONException -> 0x019c, TryCatch #0 {JSONException -> 0x019c, blocks: (B:7:0x006e, B:63:0x0165, B:65:0x016b, B:68:0x0176, B:70:0x017c, B:72:0x0184, B:74:0x018c, B:76:0x0192, B:12:0x0080, B:14:0x0088, B:16:0x0091, B:18:0x0097, B:20:0x009f, B:22:0x00a7, B:24:0x00ad, B:26:0x00b6, B:29:0x00c0, B:31:0x00c8, B:33:0x00d7, B:35:0x00dd, B:37:0x00e6, B:39:0x00fc, B:41:0x0104, B:43:0x010c, B:45:0x0112, B:47:0x011c, B:49:0x0125, B:51:0x012d, B:54:0x013e, B:56:0x0143, B:58:0x014c, B:61:0x015d, B:60:0x0154), top: B:86:0x0069 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.tt.miniapp.reader.model.NovelDataApiResult readNovelData(java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, org.json.JSONObject r21) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.reader.host.ReaderDataStorageService.readNovelData(java.lang.String, java.lang.String, java.lang.String, java.lang.String, org.json.JSONObject):com.tt.miniapp.reader.model.NovelDataApiResult");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0305 A[Catch: JSONException -> 0x036f, TryCatch #4 {JSONException -> 0x036f, blocks: (B:88:0x02fb, B:90:0x0305, B:92:0x0311, B:94:0x0317, B:96:0x031d, B:99:0x0324, B:101:0x032a, B:103:0x0330, B:106:0x0337, B:108:0x033d, B:110:0x0342, B:104:0x0332, B:97:0x0320, B:111:0x035a, B:71:0x026c, B:76:0x02a6, B:78:0x02bf, B:81:0x02c8, B:83:0x02d1, B:85:0x02d7, B:87:0x02e1, B:113:0x0365), top: B:129:0x00a4 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0320 A[Catch: JSONException -> 0x036f, PHI: r0
      0x0320: PHI (r0v100 long) = (r0v99 long), (r0v102 long) binds: [B:93:0x0315, B:95:0x031b] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {JSONException -> 0x036f, blocks: (B:88:0x02fb, B:90:0x0305, B:92:0x0311, B:94:0x0317, B:96:0x031d, B:99:0x0324, B:101:0x032a, B:103:0x0330, B:106:0x0337, B:108:0x033d, B:110:0x0342, B:104:0x0332, B:97:0x0320, B:111:0x035a, B:71:0x026c, B:76:0x02a6, B:78:0x02bf, B:81:0x02c8, B:83:0x02d1, B:85:0x02d7, B:87:0x02e1, B:113:0x0365), top: B:129:0x00a4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.tt.miniapp.reader.model.NovelDataApiResult writeNovelData(final java.lang.String r42, final java.lang.String r43, final java.lang.String r44, java.lang.String r45, org.json.JSONObject r46, org.json.JSONObject r47) {
        /*
            Method dump skipped, instructions count: 952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.reader.host.ReaderDataStorageService.writeNovelData(java.lang.String, java.lang.String, java.lang.String, java.lang.String, org.json.JSONObject, org.json.JSONObject):com.tt.miniapp.reader.model.NovelDataApiResult");
    }
}
