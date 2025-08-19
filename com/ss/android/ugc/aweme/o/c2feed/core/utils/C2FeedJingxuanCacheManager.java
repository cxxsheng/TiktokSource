package com.ss.android.ugc.aweme.o.c2feed.core.utils;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class C2FeedJingxuanCacheManager {
    public final String LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public final String LIZIZ() {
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

    /* JADX WARN: Removed duplicated region for block: B:36:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> LIZ() {
        /*
            r8 = this;
            kotlin.Lazy r0 = r8.LIZLLL
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r7 = 0
            if (r0 == 0) goto L9b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r8.LIZIZ()
            r1.append(r0)
            java.lang.String r0 = java.io.File.separator
            r1.append(r0)
            java.lang.String r0 = "c2_feed.pb"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.io.File r2 = new java.io.File
            r2.<init>(r0)
            boolean r0 = r2.exists()
            if (r0 != 0) goto L34
            r2 = r7
        L34:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "get cached feed from pb file = "
            r1.append(r0)
            if (r2 == 0) goto L4f
            java.lang.String r0 = r2.getAbsolutePath()
        L43:
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.System.currentTimeMillis()
            if (r2 == 0) goto L90
            goto L51
        L4f:
            r0 = r7
            goto L43
        L51:
            java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L79
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L79
            com.squareup.wire.ProtoAdapter<com.ss.android.ugc.aweme.feed.model.FeedItemList> r0 = com.ss.android.ugc.aweme.feed.model.FeedItemList.ADAPTER     // Catch: java.lang.Throwable -> L76
            java.lang.Object r5 = r0.decode(r6)     // Catch: java.lang.Throwable -> L76
            com.ss.android.ugc.aweme.feed.model.FeedItemList r5 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r5     // Catch: java.lang.Throwable -> L76
            if (r5 == 0) goto L8d
            java.util.List r0 = r5.getItems()     // Catch: java.lang.Throwable -> L74
            if (r0 == 0) goto L8d
            java.util.List r0 = r5.getItems()     // Catch: java.lang.Throwable -> L74
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L74
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L74
            if (r0 > 0) goto L92
            goto L8d
        L74:
            r4 = move-exception
            goto L7c
        L76:
            r4 = move-exception
            r5 = r7
            goto L7c
        L79:
            r4 = move-exception
            r6 = r7
            r5 = r7
        L7c:
            java.lang.String r3 = "c.s.a.u.aw.o.c2.co.ut.C2FeedJingxuanCacheManager"
            java.lang.String r2 = "gcacpbfe"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L88
            goto L92
        L88:
            r0 = move-exception
            com.ss.android.ugc.aweme.utils.FileUtils.LIZIZ(r6)
            throw r0
        L8d:
            com.ss.android.ugc.aweme.utils.FileUtils.LIZIZ(r6)
        L90:
            r5 = r7
            goto L95
        L92:
            com.ss.android.ugc.aweme.utils.FileUtils.LIZIZ(r6)
        L95:
            if (r5 == 0) goto L9b
            java.util.List r7 = r5.getItems()
        L9b:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedJingxuanCacheManager.LIZ():java.util.List");
    }

    public C2FeedJingxuanCacheManager(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = eventType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c2_feed_cache_count_key_");
        sb.append(eventType);
        this.LIZIZ = StringBuilderCache.release(sb);
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 646));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 492));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r10) throws java.io.IOException {
        /*
            r9 = this;
            java.lang.String r0 = "feedList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.ss.android.ugc.aweme.feed.model.FeedItemList r7 = new com.ss.android.ugc.aweme.feed.model.FeedItemList
            r7.<init>()
            r7.setItems(r10)
            r10.size()
            java.util.List r0 = r7.getItems()
            r8 = 1
            r6 = 0
            if (r0 == 0) goto Lb9
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lb9
            java.lang.System.currentTimeMillis()
            kotlin.Lazy r0 = r9.LIZJ
            java.lang.Object r1 = r0.getValue()
            com.bytedance.keva.Keva r1 = (com.bytedance.keva.Keva) r1
            java.lang.String r0 = r9.LIZIZ
            r1.storeInt(r0, r6)
            java.lang.String r2 = r9.LIZIZ()
            int r0 = r2.length()
            if (r0 == 0) goto Lb9
            java.io.File r1 = new java.io.File
            r1.<init>(r2)
            boolean r0 = r1.exists()
            if (r0 != 0) goto L46
            r1.mkdirs()
        L46:
            java.io.File r2 = new java.io.File
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r9.LIZIZ()
            r1.append(r0)
            java.lang.String r0 = java.io.File.separator
            r1.append(r0)
            java.lang.String r0 = "c2_feed.pb"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            boolean r0 = r2.exists()
            java.lang.String r5 = "c.s.a.u.aw.o.c2.co.ut.C2FeedJingxuanCacheManager"
            java.lang.String r4 = "1"
            if (r0 != 0) goto L7b
            r2.createNewFile()     // Catch: java.lang.Exception -> L72
            goto L7b
        L72:
            r2 = move-exception
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "cfi"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r0, r1, r4)
            goto L94
        L7b:
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L88
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L88
            com.squareup.wire.ProtoAdapter<com.ss.android.ugc.aweme.feed.model.FeedItemList> r0 = com.ss.android.ugc.aweme.feed.model.FeedItemList.ADAPTER     // Catch: java.lang.Throwable -> L86
            r0.encode(r3, r7)     // Catch: java.lang.Throwable -> L86
            goto L96
        L86:
            r2 = move-exception
            goto L8a
        L88:
            r2 = move-exception
            r3 = 0
        L8a:
            java.lang.String r1 = "capbfe"
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r1, r0, r4)     // Catch: java.lang.Throwable -> Lb4
            com.ss.android.ugc.aweme.utils.FileUtils.LIZIZ(r3)
        L94:
            r8 = 0
            goto Lb0
        L96:
            com.ss.android.ugc.aweme.utils.FileUtils.LIZIZ(r3)
            kotlin.Lazy r0 = r9.LIZJ
            java.lang.Object r2 = r0.getValue()
            com.bytedance.keva.Keva r2 = (com.bytedance.keva.Keva) r2
            java.lang.String r1 = r9.LIZIZ
            java.util.List r0 = r7.getItems()
            if (r0 == 0) goto Lad
            int r6 = r0.size()
        Lad:
            r2.storeInt(r1, r6)
        Lb0:
            java.lang.System.currentTimeMillis()
            return r8
        Lb4:
            r0 = move-exception
            com.ss.android.ugc.aweme.utils.FileUtils.LIZIZ(r3)
            throw r0
        Lb9:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedJingxuanCacheManager.LIZJ(java.util.List):boolean");
    }
}
