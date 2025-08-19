package com.ss.android.ugc.aweme.video.local;

import X.C01Z8;
import X.C1FFQ;
import X.C1FMK;
import Y.ACallableS389S0100000_1;
import Y.ACallableS4S1000000_12;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.aweme.video.bean.CacheDeleteReason;
import com.ss.android.ugc.aweme.video.bean.CacheDeleteReasonKt;
import com.ss.android.ugc.aweme.video.experiment.PublishVideoCacheExpiredTimeOptSwitch;
import com.ss.android.ugc.aweme.video.experiment.PublishVideoCacheWriteOptSwitch;
import com.ss.android.ugc.aweme.video.util.DeletedCacheRecordManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes47.dex */
public final class LocalVideoCache {
    public volatile long LIZJ;
    public final Map<String, LocalVideoUrlModel> LIZ = Collections.synchronizedMap(new HashMap());
    public final List<String> LIZIZ = Collections.synchronizedList(new ArrayList());
    public final List<LocalVideoUrlModel> LIZLLL = Collections.synchronizedList(new ArrayList());
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(735));

    public static int LIZJ() {
        int iIntValue;
        try {
            iIntValue = C01Z8.LIZIZ.LIZ.getLocalVideoCacheMaxAge().intValue() * 60 * 1000;
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.loc1.loc43", "gcamaxage", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            iIntValue = 259200000;
        }
        C1FFQ.LIZIZ("[LocalVideoCache:get:cacheMaxAge] " + iIntValue);
        return iIntValue;
    }

    public static int LIZLLL() {
        int iIntValue;
        try {
            iIntValue = C01Z8.LIZIZ.LIZ.getLocalVideoCacheMaxLength().intValue() * 1024 * 1024;
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.loc1.loc43", "gcamaxlen", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            iIntValue = 157286400;
        }
        C1FFQ.LIZIZ("[LocalVideoCache:get:cacheMaxLength] " + iIntValue);
        return iIntValue;
    }

    public final LocalVideoUrlModel LIZIZ(String sourceId) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        if (TextUtils.isEmpty(sourceId)) {
            return null;
        }
        return this.LIZ.get(sourceId);
    }

    public final void LJII(Collection<? extends LocalVideoUrlModel> cacheList) {
        Intrinsics.checkNotNullParameter(cacheList, "cacheList");
        Iterator it = CollectionsKt___CollectionsKt.sortedWith(cacheList, new Comparator() { // from class: X.13T4
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                VideoUrlModel videoUrlModel = (VideoUrlModel) obj;
                VideoUrlModel videoUrlModel2 = (VideoUrlModel) obj2;
                if (videoUrlModel.getCreateTime() == videoUrlModel2.getCreateTime()) {
                    return 0;
                }
                if (videoUrlModel.getCreateTime() > videoUrlModel2.getCreateTime()) {
                    return 1;
                }
                return -1;
            }
        }).iterator();
        while (it.hasNext()) {
            LJI((LocalVideoUrlModel) it.next(), null);
        }
    }

    public final void LJFF(String clearScene) {
        Intrinsics.checkNotNullParameter(clearScene, "clearScene");
        List<LocalVideoUrlModel> cacheList = this.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(cacheList, "cacheList");
        List<String> list = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(cacheList), AFLambdaS410S0000000_50.get$arr$(92)), AFLambdaS410S0000000_50.get$arr$(93))));
        DeletedCacheRecordManager deletedCacheRecordManager = (DeletedCacheRecordManager) this.LJ.getValue();
        if (deletedCacheRecordManager != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(CacheDeleteReason.OUTER_DELETE_CACHE.getUniqueName());
            sb.append('_');
            sb.append(clearScene);
            deletedCacheRecordManager.putRecords(list, StringBuilderCache.release(sb));
        }
    }

    public final boolean LJIIIZ(long j) {
        long length;
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i = 0;
        while (j2 < j && i < this.LIZLLL.size()) {
            int i2 = i + 1;
            LocalVideoUrlModel localVideoUrlModel = this.LIZLLL.get(i);
            File file = new File(localVideoUrlModel.localPath);
            if (file.exists()) {
                length = file.length();
            } else {
                length = 0;
            }
            Intrinsics.checkNotNull(localVideoUrlModel);
            arrayList.add(localVideoUrlModel);
            j2 += length;
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("remove_cache_size", Long.valueOf(length));
            eventJsonBuilderNewBuilder.addValuePair("remove_cache_age", Long.valueOf(SystemClock.elapsedRealtime() - localVideoUrlModel.getCreateTime()));
            eventJsonBuilderNewBuilder.addValuePair("total_size", Long.valueOf(this.LIZJ));
            eventJsonBuilderNewBuilder.addValuePair("remove_reason", "slimCache");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("tools_remove_local_personal_video_cache", eventJsonBuilderNewBuilder.build(), "com.ss.android.ugc.aweme.video.local.LocalVideoCache", "com.ss.android.ugc.aweme.video.local.LocalVideoCache", "slimCache", "(J)Z", "0");
            this.LIZJ -= length;
            i = i2;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LocalVideoUrlModel localVideoUrlModel2 = (LocalVideoUrlModel) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[LocalVideoCache:slimCache] removeItem sourceId: ");
            sb.append(localVideoUrlModel2.getSourceId());
            sb.append(", localPath: ");
            sb.append(localVideoUrlModel2.localPath);
            C1FFQ.LIZIZ(StringBuilderCache.release(sb));
            String sourceId = localVideoUrlModel2.getSourceId();
            Intrinsics.checkNotNullExpressionValue(sourceId, "getSourceId(...)");
            LIZ(sourceId, localVideoUrlModel2.localPath, CacheDeleteReason.INNER_SLIM_CACHE, new ALambdaS522S0200000_50(this, localVideoUrlModel2, 57));
        }
        if (this.LIZJ <= j) {
            return false;
        }
        return true;
    }

    public static C1FMK LJ(LocalVideoUrlModel localVideoUrlModel) {
        if (localVideoUrlModel == null) {
            return new C1FMK(true, 2);
        }
        if (((Boolean) PublishVideoCacheExpiredTimeOptSwitch.LIZ.getValue()).booleanValue()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - localVideoUrlModel.createTime2 > LIZJ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[LocalVideoCache:isVideoCacheExpired] time expire, curRealTime: ");
                sb.append(jCurrentTimeMillis);
                sb.append(", createTime: ");
                sb.append(localVideoUrlModel.getCreateTime());
                sb.append(", maxAge: ");
                sb.append(LIZJ());
                C1FFQ.LIZ(StringBuilderCache.release(sb));
                return new C1FMK(true, 7);
            }
        } else {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - localVideoUrlModel.getCreateTime() > LIZJ()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[LocalVideoCache:isVideoCacheExpired] time expire, curRealTime: ");
                sb2.append(jElapsedRealtime);
                sb2.append(", createTime: ");
                sb2.append(localVideoUrlModel.getCreateTime());
                sb2.append(", maxAge: ");
                sb2.append(LIZJ());
                C1FFQ.LIZ(StringBuilderCache.release(sb2));
                return new C1FMK(true, 7);
            }
        }
        String str = localVideoUrlModel.localPath;
        if (str != null && str.length() != 0) {
            File file = new File(str);
            if (!file.exists()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[LocalVideoCache:isVideoCacheExpired] local file not exist, filePath: ");
                sb3.append(str);
                C1FFQ.LIZ(StringBuilderCache.release(sb3));
                return new C1FMK(true, 9);
            }
            long length = file.length();
            if (length <= 0) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[LocalVideoCache:isVideoCacheExpired] local file length invalid, filePath: ");
                sb4.append(str);
                sb4.append(", fileLength: ");
                sb4.append(length);
                C1FFQ.LIZ(StringBuilderCache.release(sb4));
                return new C1FMK(true, 10);
            }
            return new C1FMK(false, 0);
        }
        C1FFQ.LIZ("[LocalVideoCache:isVideoCacheExpired] local file path null");
        return new C1FMK(true, 8);
    }

    public final void LJI(final LocalVideoUrlModel model, final Function1<? super LocalVideoUrlModel, Unit> function1) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.getSourceId() == null) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.video.local.LocalVideoCache$put$action$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Function1<LocalVideoUrlModel, Unit> function12;
                boolean z;
                LocalVideoCache localVideoCache = this.a;
                LocalVideoUrlModel localVideoUrlModel = model;
                localVideoCache.getClass();
                C1FMK c1fmkLJ = LocalVideoCache.LJ(localVideoUrlModel);
                if (c1fmkLJ.LIZ) {
                    LocalVideoCache localVideoCache2 = this.a;
                    String sourceId = model.getSourceId();
                    Intrinsics.checkNotNullExpressionValue(sourceId, "getSourceId(...)");
                    localVideoCache2.LIZ(sourceId, model.localPath, CacheDeleteReasonKt.mapErrorCode2CacheDeleteReason(c1fmkLJ.LIZIZ), new ALambdaS934S0100000_50(model, 263));
                    return;
                }
                LocalVideoUrlModel localVideoUrlModel2 = model;
                boolean z2 = true;
                boolean z3 = false;
                if (!TextUtils.isEmpty(localVideoUrlModel2.localPath) && !TextUtils.isEmpty(localVideoUrlModel2.getSourceId())) {
                    LocalVideoUrlModel localVideoUrlModel3 = model;
                    LocalVideoCache localVideoCache3 = this.a;
                    File file = new File(localVideoUrlModel3.localPath);
                    if (file.exists()) {
                        long length = file.length();
                        localVideoCache3.getClass();
                        if (length < LocalVideoCache.LIZLLL()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            Map<String, LocalVideoUrlModel> map = localVideoCache3.LIZ;
                            Intrinsics.checkNotNullExpressionValue(map, "<get-publishVideos>(...)");
                            map.put(localVideoUrlModel3.getSourceId(), localVideoUrlModel3);
                            localVideoCache3.LIZLLL.add(localVideoUrlModel3);
                            localVideoCache3.LIZJ += length;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("[LocalVideoCache:put] totalCacheSize: ");
                            sb.append(localVideoCache3.LIZJ);
                            sb.append(", cacheFileSize: ");
                            sb.append(length);
                            sb.append(", cacheFilePath: ");
                            sb.append(localVideoUrlModel3.localPath);
                            C1FFQ.LIZIZ(StringBuilderCache.release(sb));
                            z3 = z2;
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[LocalVideoCache:put fail] totalCacheSize: ");
                            sb2.append(localVideoCache3.LIZJ);
                            sb2.append(", cacheFileSize: ");
                            sb2.append(length);
                            sb2.append(", cacheFilePath: ");
                            sb2.append(localVideoUrlModel3.localPath);
                            C1FFQ.LIZIZ(StringBuilderCache.release(sb2));
                            DeletedCacheRecordManager deletedCacheRecordManager = (DeletedCacheRecordManager) localVideoCache3.LJ.getValue();
                            if (deletedCacheRecordManager != null) {
                                deletedCacheRecordManager.putRecord(localVideoUrlModel3.getSourceId(), CacheDeleteReason.INNER_FILE_TOO_BIG.getUniqueName());
                            }
                            FileHelper.LJIJJ(localVideoUrlModel3.localPath);
                            z2 = false;
                            z3 = z2;
                        }
                    } else {
                        z2 = false;
                        z3 = z2;
                    }
                }
                LocalVideoCache localVideoCache4 = this.a;
                localVideoCache4.getClass();
                if (LocalVideoCache.LIZLLL() != 0 && localVideoCache4.LIZJ > LocalVideoCache.LIZLLL()) {
                    localVideoCache4.LJIIIZ(localVideoCache4.LIZJ - LocalVideoCache.LIZLLL());
                }
                if (z3 && (function12 = function1) != null) {
                    function12.invoke(model);
                }
            }
        };
        if (((Boolean) PublishVideoCacheWriteOptSwitch.LIZ.getValue()).booleanValue()) {
            runnable.run();
            return;
        }
        ALambdaS881S0100000_50 aLambdaS881S0100000_50 = new ALambdaS881S0100000_50(runnable, 352);
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            aLambdaS881S0100000_50.invoke();
        } else {
            Task.call(new ACallableS389S0100000_1(aLambdaS881S0100000_50, 25), Task.UI_THREAD_EXECUTOR);
        }
    }

    public final void LJIIIIZZ(final String sourceId, CacheDeleteReason reason, final Function2 function2) {
        final LocalVideoUrlModel localVideoUrlModel;
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!TextUtils.isEmpty(sourceId) && (localVideoUrlModel = this.LIZ.get(sourceId)) != null) {
            String sourceId2 = localVideoUrlModel.getSourceId();
            Intrinsics.checkNotNullExpressionValue(sourceId2, "getSourceId(...)");
            this.LIZJ -= LIZ(sourceId2, localVideoUrlModel.localPath, reason, new Function1<Long, Unit>() { // from class: com.ss.android.ugc.aweme.video.local.LocalVideoCache$remove$1$cacheLength$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                    long jLongValue = l.longValue();
                    this.this$0.LIZ.remove(sourceId);
                    this.this$0.LIZLLL.remove(localVideoUrlModel);
                    Function2<LocalVideoUrlModel, Long, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(localVideoUrlModel, Long.valueOf(jLongValue));
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final long LIZ(final String str, final String str2, CacheDeleteReason cacheDeleteReason, final Function1<? super Long, Unit> function1) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && !this.LIZIZ.contains(str)) {
            DeletedCacheRecordManager deletedCacheRecordManager = (DeletedCacheRecordManager) this.LJ.getValue();
            if (deletedCacheRecordManager != null) {
                deletedCacheRecordManager.putRecord(str, cacheDeleteReason.getUniqueName());
            }
            File file = new File(str2);
            if (file.exists()) {
                final long length = file.length();
                this.LIZIZ.add(str);
                Task.call(new ACallableS4S1000000_12(str2, 3), ThreadPoolHelper.getIOExecutor()).continueWith(new Continuation() { // from class: X.13pu
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        this.a.LIZIZ.remove(str);
                        function1.invoke(Long.valueOf(length));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[LocalVideoCache:deleteCacheFile] sourceId:");
                        sb.append(str);
                        sb.append(" filePath: ");
                        sb.append(str2);
                        C1FFQ.LIZIZ(StringBuilderCache.release(sb));
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                return length;
            }
            return 0L;
        }
        return 0L;
    }
}
