package com.ss.android.ugc.aweme.feed.cache.goldhouse;

import X.C13WO;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.DataManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DataManager {
    public static final DataManager LIZ = new DataManager();
    public static final List<Aweme> LIZIZ = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static int LJFF;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS325S0000000_27.get$arr$(831));
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS325S0000000_27.get$arr$(830));
        LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS325S0000000_27.get$arr$(829));
        TimeUnit.MINUTES.toMillis(1L);
    }

    public static void LIZ() {
        Lazy lazy = LIZJ;
        if (((Keva) lazy.getValue()).getLong("cache_time", 0L) > 0) {
            C13WO.LIZ("clean force");
            ((Keva) lazy.getValue()).clear();
            File fileLIZIZ = LIZIZ("gold_house_cached_video_source_maps", false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveSourceIDToMap, id:");
            sb.append("");
            sb.append(", filePath:");
            sb.append("");
            sb.append(", append:");
            sb.append(false);
            sb.append(", fileName:");
            sb.append("gold_house_cached_video_source_maps");
            C13WO.LIZ(StringBuilderCache.release(sb));
            FilesKt__FileReadWriteKt.writeText$default(fileLIZIZ, "", null, 2, null);
            LJFF(false, false);
            ((Keva) lazy.getValue()).storeString("gold_house_user", "");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("store current userId:");
            sb2.append("");
            sb2.append(", when cache");
            C13WO.LIZ(StringBuilderCache.release(sb2));
            FilesKt__UtilsKt.deleteRecursively(LIZIZ("gold_house_feed_cache_json", false));
            FilesKt__UtilsKt.deleteRecursively(LIZIZ("gold_house_feed_cache_pb", false));
        }
    }

    public static Observable LJ(final int i) {
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0G4L
            public final /* synthetic */ boolean LIZIZ = true;

            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<FeedItemList> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                try {
                    it.onNext(DataManager.LIZ.LIZJ(i, null, this.LIZIZ));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.gol2.DataManager$getRemoteFeedOb$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    it.onError(e);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public static void LJFF(boolean z, boolean z2) {
        if (z2) {
            LJI("offline_mode_played_source_ids", z, z2);
        } else {
            LJI("gold_house_played_source_ids", z, false);
        }
    }

    public static File LIZIZ(String str, boolean z) {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(appContextManager.getApplicationContext()), "gold_house_cache");
        if (z) {
            file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(appContextManager.getApplicationContext()), "offline_mode_cache");
        }
        if (!file.exists()) {
            file.mkdir();
        }
        return new File(file, str);
    }

    public static void LJI(String str, boolean z, boolean z2) {
        File fileLIZIZ = LIZIZ(str, z2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveSourceID:");
        sb.append("");
        sb.append(", append:");
        sb.append(z);
        sb.append(", offline:");
        sb.append(z2);
        sb.append(", fileName:");
        sb.append(str);
        C13WO.LIZ(StringBuilderCache.release(sb));
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(',');
            FilesKt__FileReadWriteKt.appendText$default(fileLIZIZ, StringBuilderCache.release(sb2), null, 2, null);
            return;
        }
        FilesKt__FileReadWriteKt.writeText$default(fileLIZIZ, "", null, 2, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0169, code lost:
    
        if (r2.get(r14).getBitRate() == 0) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.feed.model.FeedItemList LIZJ(int r34, com.ss.android.ugc.aweme.feed.model.FeedItemList r35, boolean r36) {
        /*
            Method dump skipped, instructions count: 896
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cache.goldhouse.DataManager.LIZJ(int, com.ss.android.ugc.aweme.feed.model.FeedItemList, boolean):com.ss.android.ugc.aweme.feed.model.FeedItemList");
    }
}
