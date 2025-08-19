package com.ss.android.ugc.aweme.o.c2feed.core.utils;

import X.C0MDF;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public class C2FeedCommonCacheManager {
    public static final /* synthetic */ KProperty<Object>[] LJIIJ;
    public final String LIZ;
    public final C0MDF LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Lazy LJ;
    public volatile long LJFF;
    public volatile boolean LJI;
    public volatile boolean LJII;
    public volatile CopyOnWriteArrayList<Aweme> LJIIIIZZ;
    public final Object LJIIIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CacheFailedDetail {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CacheFailedDetail[] $VALUES;
        public static final CacheFailedDetail CACHE_EXPIRED;
        public static final CacheFailedDetail CACHE_NOT_ENOUGH;
        public static final CacheFailedDetail CACHE_VALUE_ERROR;
        public static final CacheFailedDetail FILE_NOT_EXIT;
        public static final CacheFailedDetail LOAD_TOO_SLOW;
        public static final CacheFailedDetail UN_KNOWN;
        public final String detail;

        public static EnumEntries<CacheFailedDetail> getEntries() {
            return $ENTRIES;
        }

        public final String getDetail() {
            return this.detail;
        }

        public static CacheFailedDetail[] values() {
            return (CacheFailedDetail[]) $VALUES.clone();
        }

        static {
            CacheFailedDetail cacheFailedDetail = new CacheFailedDetail("FILE_NOT_EXIT", 0, "file_not_exit");
            FILE_NOT_EXIT = cacheFailedDetail;
            CacheFailedDetail cacheFailedDetail2 = new CacheFailedDetail("CACHE_NOT_ENOUGH", 1, "cache_not_enough");
            CACHE_NOT_ENOUGH = cacheFailedDetail2;
            CacheFailedDetail cacheFailedDetail3 = new CacheFailedDetail("CACHE_EXPIRED", 2, "cache_expired");
            CACHE_EXPIRED = cacheFailedDetail3;
            CacheFailedDetail cacheFailedDetail4 = new CacheFailedDetail("LOAD_TOO_SLOW", 3, "load_too_slow");
            LOAD_TOO_SLOW = cacheFailedDetail4;
            CacheFailedDetail cacheFailedDetail5 = new CacheFailedDetail("CACHE_VALUE_ERROR", 4, "cache_value_error");
            CACHE_VALUE_ERROR = cacheFailedDetail5;
            CacheFailedDetail cacheFailedDetail6 = new CacheFailedDetail("UN_KNOWN", 5, "unknown");
            UN_KNOWN = cacheFailedDetail6;
            CacheFailedDetail[] cacheFailedDetailArr = {cacheFailedDetail, cacheFailedDetail2, cacheFailedDetail3, cacheFailedDetail4, cacheFailedDetail5, cacheFailedDetail6};
            $VALUES = cacheFailedDetailArr;
            $ENTRIES = EnumEntriesKt.enumEntries(cacheFailedDetailArr);
        }

        public static CacheFailedDetail valueOf(String str) {
            return (CacheFailedDetail) Enum.valueOf(CacheFailedDetail.class, str);
        }

        public CacheFailedDetail(String str, int i, String str2) {
            this.detail = str2;
        }
    }

    public final Keva LIZ() {
        return (Keva) this.LJ.getValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C2FeedCommonCacheManager.class, "uid", "getUid()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LJIIJ = new KProperty[]{mutablePropertyReference1Impl};
    }

    public final File LJFF() {
        File file = new File(LJI());
        if (!file.exists()) {
            return null;
        }
        return file;
    }

    public final String LJIIIIZZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append(LJIIIZ());
        return StringBuilderCache.release(sb);
    }

    public final boolean LJIILIIL() {
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZLLL);
        sb.append(LJIIIZ());
        return kevaLIZ.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final String LJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJII());
        sb.append(File.separator);
        sb.append(LJIIIZ());
        sb.append("c2_feed.pb");
        return StringBuilderCache.release(sb);
    }

    public final String LJII() {
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
        if (absolutePath != null && absolutePath.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(absolutePath);
            String str = File.separator;
            sb.append(str);
            sb.append("c2FeedCache");
            sb.append(str);
            sb.append("c2_cache_");
            sb.append(this.LIZ);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    public final String LJIIIZ() {
        String str;
        C0MDF c0mdf = this.LIZIZ;
        KProperty<Object> property = LJIIJ[0];
        c0mdf.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        if (c0mdf.LIZIZ) {
            str = c0mdf.LIZJ;
        } else {
            Function0<? extends T> function0 = c0mdf.LIZ;
            Intrinsics.checkNotNull(function0);
            ?? Invoke = function0.invoke();
            c0mdf.LIZJ = Invoke;
            str = Invoke;
        }
        return str;
    }

    public final boolean LJIIJ() {
        if (LIZ().getInt(LJIIIIZZ(), -1) <= 0 && LIZ().getInt(LJIIIIZZ(), -1) != -1) {
            return false;
        }
        return true;
    }

    public FeedItemList LIZLLL() {
        FileInputStream fileInputStream;
        FeedItemList feedItemListDecode;
        File fileLJFF = LJFF();
        if (fileLJFF != null) {
            fileLJFF.getAbsolutePath();
        }
        FeedItemList feedItemList = null;
        if (fileLJFF != null) {
            try {
                fileInputStream = new FileInputStream(fileLJFF);
                try {
                    feedItemListDecode = FeedItemList.ADAPTER.decode(fileInputStream);
                } catch (Throwable th) {
                    th = th;
                    feedItemListDecode = null;
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
                feedItemListDecode = null;
            }
            if (feedItemListDecode != null) {
                try {
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.c2.co.ut.c2f", "gcacpbfe", "java/lang/Throwable", ProfileManager.VERSION);
                        feedItemList = feedItemListDecode;
                        return feedItemList;
                    } finally {
                        FileUtils.LIZIZ(fileInputStream);
                    }
                }
                if (feedItemListDecode.getItems() != null) {
                    List<Aweme> items = feedItemListDecode.getItems();
                    Intrinsics.checkNotNull(items);
                    if (items.size() > 0) {
                        feedItemList = feedItemListDecode;
                    }
                }
            }
        }
        return feedItemList;
    }

    public CacheFailedDetail LIZIZ(long j) {
        if (LJFF() != null) {
            if (!LJIIJ()) {
                return CacheFailedDetail.CACHE_NOT_ENOUGH;
            }
            if (LJIIL(j)) {
                return CacheFailedDetail.CACHE_EXPIRED;
            }
            return CacheFailedDetail.UN_KNOWN;
        }
        return CacheFailedDetail.FILE_NOT_EXIT;
    }

    public boolean LJ(long j) {
        if (LJFF() != null && LJIIJ() && !LJIIL(j)) {
            return true;
        }
        return false;
    }

    public final boolean LJIIL(long j) {
        File fileLJFF;
        if (j <= 0 || (fileLJFF = LJFF()) == null) {
            return false;
        }
        if (System.currentTimeMillis() - fileLJFF.lastModified() < j) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILL(String secUid) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        C0MDF c0mdf = this.LIZIZ;
        KProperty<Object> property = LJIIJ[0];
        c0mdf.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        if (!c0mdf.LIZIZ) {
            c0mdf.LIZIZ = true;
            c0mdf.LIZ = null;
        }
        c0mdf.LIZJ = secUid;
    }

    public C2FeedCommonCacheManager(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = eventType;
        this.LIZIZ = new C0MDF(AFLambdaS305S0000000_9.get$arr$(330));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c2_feed_cache_count_key_");
        sb.append(eventType);
        this.LIZJ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("disable_c2_feed_disk_cache_");
        sb2.append(eventType);
        StringBuilderCache.release(sb2);
        this.LIZLLL = "is_form_api_preload";
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 645));
        this.LJFF = -1L;
        this.LJIIIZ = new Object();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(kotlin.coroutines.Continuation<? super java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager$getCacheValue$1
            if (r0 == 0) goto L4a
            r5 = r7
            com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager$getCacheValue$1 r5 = (com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager$getCacheValue$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4a
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L29
            if (r0 != r3) goto L50
            java.lang.Object r0 = r5.L$0
            com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager r0 = (com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager) r0
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r0.LJIIIIZZ
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r6.LJIIIIZZ
            if (r0 == 0) goto L33
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r6.LJIIIIZZ
            return r0
        L33:
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager$getCacheValue$2 r1 = new com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager$getCacheValue$2
            r0 = 0
            r1.<init>(r6, r0)
            r5.L$0 = r6
            r5.label = r3
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)
            if (r0 != r4) goto L48
            return r4
        L48:
            r0 = r6
            goto L26
        L4a:
            com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager$getCacheValue$1 r5 = new com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager$getCacheValue$1
            r5.<init>(r6, r7)
            goto L12
        L50:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a7 A[Catch: all -> 0x0111, TryCatch #1 {, blocks: (B:4:0x0007, B:9:0x000f, B:11:0x0016, B:13:0x001c, B:15:0x0022, B:16:0x0027, B:18:0x002d, B:20:0x0035, B:21:0x0038, B:23:0x004d, B:29:0x0069, B:31:0x0070, B:37:0x0091, B:38:0x0095, B:40:0x00a7, B:41:0x00c2, B:35:0x0083, B:27:0x005c, B:47:0x00e5, B:48:0x00ec, B:50:0x00f0, B:51:0x00f4, B:53:0x00fb, B:55:0x00ff, B:58:0x0106), top: B:66:0x0007, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager.LJIIJJI(kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean LJIILJJIL(int r10, com.ss.android.ugc.aweme.feed.model.FeedItemList r11, boolean r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager.LJIILJJIL(int, com.ss.android.ugc.aweme.feed.model.FeedItemList, boolean):boolean");
    }
}
