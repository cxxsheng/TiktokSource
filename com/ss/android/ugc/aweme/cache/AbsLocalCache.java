package com.ss.android.ugc.aweme.cache;

import X.C163P;
import X.C2317371Fga;
import X.C756610TfM;
import Y.AComparatorS820S0100000_44;
import android.os.Looper;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.cache.AbsLocalCache;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.video.bean.CacheDeleteReason;
import com.ss.android.ugc.aweme.video.bean.CacheDeleteReasonKt;
import com.ss.android.ugc.aweme.video.experiment.PublishImageCacheFileExistsCheckSwitch;
import com.ss.android.ugc.aweme.video.util.AppInstalledTime;
import com.ss.android.ugc.aweme.video.util.DeletedCacheRecordManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.AFLambdaS464S0000000_50;
import kotlin.jvm.internal.ALambdaS124S1000000_29;
import kotlin.jvm.internal.ALambdaS194S1100000_18;
import kotlin.jvm.internal.ALambdaS323S0300000_50;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes47.dex */
public abstract class AbsLocalCache {
    public static final /* synthetic */ int LJII = 0;
    public long LIZJ;
    public boolean LJ;
    public final Map<String, LocalUrlModel> LIZ = new LinkedHashMap();
    public final List<LocalUrlModel> LIZIZ = new ArrayList();
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS124S1000000_29("aweme_local_image", 3));
    public final Set<String> LJFF = Collections.synchronizedSet(new LinkedHashSet());
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(436));

    public abstract long LIZLLL();

    public abstract long LJ();

    public final void LJFF() {
        LJIILIIL(new ALambdaS881S0100000_50(this, 123), false, false);
    }

    public final synchronized void LJIILLIIL() {
        long j = this.LIZJ;
        long jLJ = LJ();
        if (1 <= jLJ && jLJ < j) {
            LJIILL(this.LIZJ - LJ());
        }
    }

    public final synchronized void LJIIZILJ() {
        String json = GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, this.LIZ);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        LJIILIIL(new ALambdaS194S1100000_18(this, json, 0), false, true);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbsLocalCache(count=");
        sb.append(((ArrayList) this.LIZIZ).size());
        sb.append(", totalSize=");
        sb.append(this.LIZJ);
        sb.append(", ids=");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(((LinkedHashMap) this.LIZ).keySet(), null, null, null, 0, null, null, 63, null));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final synchronized void LIZIZ() {
        Collection<LocalUrlModel> collectionValues;
        Object objCreateFailure;
        if (!this.LJ) {
            this.LJ = true;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Map<String, LocalUrlModel> mapLJIIJ = LJIIJ();
            if (mapLJIIJ != null && (collectionValues = mapLJIIJ.values()) != null) {
                for (LocalUrlModel localUrlModel : collectionValues) {
                    if (LJI(localUrlModel)) {
                        arrayList.add(localUrlModel);
                    } else {
                        try {
                            objCreateFailure = Boolean.valueOf(new File(localUrlModel.getPath()).exists());
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ca.abs19", "ensini2", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                            objCreateFailure = Boolean.FALSE;
                        }
                        if (((Boolean) objCreateFailure).booleanValue()) {
                            arrayList2.add(localUrlModel);
                        } else {
                            arrayList3.add(localUrlModel);
                        }
                    }
                }
            }
            LJIIJJI(arrayList, CacheDeleteReason.INVALID_CACHE_TIME_EXCEED);
            DeletedCacheRecordManager deletedCacheRecordManager = (DeletedCacheRecordManager) this.LJI.getValue();
            if (deletedCacheRecordManager != null) {
                deletedCacheRecordManager.putRecords(SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(arrayList3), AFLambdaS410S0000000_50.get$arr$(51)))), CacheDeleteReason.INVALID_CACHE_LOCAL_FILE_NOT_EXIST.getUniqueName());
            }
            Iterator it = CollectionsKt___CollectionsKt.sortedWith(arrayList2, new AComparatorS820S0100000_44(AFLambdaS464S0000000_50.get$arr$(1), 2)).iterator();
            while (it.hasNext()) {
                LJIIIZ((LocalUrlModel) it.next());
            }
            LJIILLIIL();
            LJIIZILJ();
        }
    }

    public final Map<String, LocalUrlModel> LJIIJ() {
        Object objCreateFailure;
        boolean z;
        Object obj = null;
        try {
            String string = ((Keva) this.LIZLLL.getValue()).getString("extra_data", "{}");
            LJII("readFromRepo: " + string);
            boolean z2 = false;
            if (string != null) {
                if (string.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    z2 = true;
                }
            }
            if (!z2) {
                objCreateFailure = null;
            } else {
                objCreateFailure = (Map) C2317371Fga.LIZIZ.fromJson(string, new TypeToken<Map<String, ? extends LocalUrlModel>>() { // from class: X.0zzj
                }.getType());
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ca.abs19", "reafrep5", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            String message = "readFromRepo failed: " + thM1869exceptionOrNullimpl;
            Intrinsics.checkNotNullParameter(message, "message");
            ToolsLogUtil.e(C756610TfM.LIZIZ, "LocalImageCache", message);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Map) obj;
    }

    public static void LJII(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ToolsLogUtil.i(C756610TfM.LIZIZ, "LocalImageCache", message);
    }

    public final boolean LJI(LocalUrlModel localUrlModel) {
        if (System.currentTimeMillis() - localUrlModel.getCreateTime() > LIZLLL()) {
            return true;
        }
        return false;
    }

    public static int LIZ(String str) {
        Object objCreateFailure;
        if (str == null) {
            return 8;
        }
        try {
            objCreateFailure = new File(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ca.abs19", "chfival", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        File file = (File) objCreateFailure;
        if (file != null && file.exists()) {
            if (file.length() <= 0) {
                return 10;
            }
            return 0;
        }
        return 9;
    }

    public final synchronized void LJIIIIZZ(LocalUrlModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LJIILIIL(new ALambdaS537S0200000_12(this, model, 22), true, false);
        } else if (LJI(model)) {
            CacheDeleteReason cacheDeleteReason = CacheDeleteReason.INVALID_CACHE_TIME_EXCEED;
            DeletedCacheRecordManager deletedCacheRecordManager = (DeletedCacheRecordManager) this.LJI.getValue();
            if (deletedCacheRecordManager != null) {
                deletedCacheRecordManager.putRecord(model.getId(), cacheDeleteReason.getUniqueName());
            }
            LJIILIIL(new ALambdaS323S0300000_50(this, model, cacheDeleteReason, 3), false, true);
        } else {
            LIZIZ();
            if (LJIIIZ(model)) {
                LJIIZILJ();
                LJIILLIIL();
            }
        }
    }

    public final boolean LJIIIZ(LocalUrlModel localUrlModel) {
        String id = localUrlModel.getId();
        if (id != null && id.length() > 0 && localUrlModel.getFileSize() > 0 && !this.LIZ.containsKey(localUrlModel.getId())) {
            this.LIZ.put(localUrlModel.getId(), localUrlModel);
            ((ArrayList) this.LIZIZ).add(localUrlModel);
            this.LIZJ += localUrlModel.getFileSize();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("putInternal, id=");
            sb.append(localUrlModel.getId());
            sb.append(", fileSize:");
            sb.append(localUrlModel.getFileSize());
            sb.append(", totalSize:");
            sb.append(this.LIZJ);
            sb.append(", filePath: ");
            sb.append(localUrlModel.getPath());
            LJII(StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }

    public final synchronized long LJIILL(long j) {
        long fileSize;
        LIZIZ();
        ArrayList arrayList = new ArrayList();
        fileSize = 0;
        for (int i = 0; fileSize < j && i < ((ArrayList) this.LIZIZ).size(); i++) {
            LocalUrlModel localUrlModel = (LocalUrlModel) ((ArrayList) this.LIZIZ).get(i);
            arrayList.add(localUrlModel);
            fileSize += localUrlModel.getFileSize();
            this.LIZJ -= localUrlModel.getFileSize();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LocalUrlModel localUrlModel2 = (LocalUrlModel) it.next();
            ((ArrayList) this.LIZIZ).remove(localUrlModel2);
            TypeIntrinsics.asMutableMap(this.LIZ).remove(localUrlModel2.getId());
        }
        LJIIZILJ();
        LJIIJJI(arrayList, CacheDeleteReason.INNER_SLIM_CACHE);
        return fileSize;
    }

    public final void LJIIJJI(Collection<LocalUrlModel> collection, CacheDeleteReason cacheDeleteReason) {
        if (!((ArrayList) collection).isEmpty()) {
            DeletedCacheRecordManager deletedCacheRecordManager = (DeletedCacheRecordManager) this.LJI.getValue();
            if (deletedCacheRecordManager != null) {
                deletedCacheRecordManager.putRecords(SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(collection), AFLambdaS410S0000000_50.get$arr$(52)))), cacheDeleteReason.getUniqueName());
            }
            LJIILIIL(new ALambdaS323S0300000_50((Collection) collection, (Collection<LocalUrlModel>) this, (AbsLocalCache) cacheDeleteReason, (CacheDeleteReason) 4), false, true);
        }
    }

    public final void LJIIL(LocalUrlModel localUrlModel, CacheDeleteReason cacheDeleteReason) {
        TypeIntrinsics.asMutableMap(this.LIZ).remove(localUrlModel.getId());
        ((ArrayList) this.LIZIZ).remove(localUrlModel);
        this.LIZJ -= localUrlModel.getFileSize();
        DeletedCacheRecordManager deletedCacheRecordManager = (DeletedCacheRecordManager) this.LJI.getValue();
        if (deletedCacheRecordManager != null) {
            deletedCacheRecordManager.putRecord(localUrlModel.getId(), cacheDeleteReason.getUniqueName());
        }
        LJIILIIL(new ALambdaS323S0300000_50(this, localUrlModel, cacheDeleteReason, 3), false, true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeInternal, model: ");
        sb.append(localUrlModel);
        LJII(StringBuilderCache.release(sb));
    }

    public final void LJIILIIL(final Function0 action, final boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!z2 && !Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            if (z) {
                synchronized (this) {
                    action.invoke();
                }
                return;
            } else {
                action.invoke();
                return;
            }
        }
        Task.BACKGROUND_EXECUTOR.execute(new Runnable() { // from class: X.18HI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z) {
                    AbsLocalCache absLocalCache = this;
                    Function0<Unit> function0 = action;
                    synchronized (absLocalCache) {
                        function0.invoke();
                    }
                    return;
                }
                action.invoke();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Object] */
    public final synchronized LocalUrlModel LIZJ(final String scene, final String id, ImageUrlStruct imageUrlStruct) {
        final Ref.ObjectRef objectRef;
        boolean z;
        T record;
        String str;
        boolean z2;
        Integer numValueOf;
        boolean z3;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(id, "id");
        objectRef = new Ref.ObjectRef();
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (id.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        Integer numValueOf2 = null;
        if (!z) {
            if (!this.LJ) {
                objectRef.element = null;
                intRef.element = 12;
                LJIILIIL(new ALambdaS881S0100000_50(this, 122), true, false);
            } else {
                LIZIZ();
                ?? r0 = ((LinkedHashMap) this.LIZ).get(id);
                objectRef.element = r0;
                if (r0 != 0) {
                    if (LJI((LocalUrlModel) r0)) {
                        LJIIL((LocalUrlModel) objectRef.element, CacheDeleteReason.INVALID_CACHE_TIME_EXCEED);
                        intRef.element = 7;
                        objectRef.element = null;
                    }
                    if (intRef.element == 0 && objectRef.element != 0 && PublishImageCacheFileExistsCheckSwitch.INSTANCE.isOpen()) {
                        int iLIZ = LIZ(((LocalUrlModel) objectRef.element).getPath());
                        intRef.element = iLIZ;
                        if (iLIZ != 0) {
                            LJIIL((LocalUrlModel) objectRef.element, CacheDeleteReasonKt.mapErrorCode2CacheDeleteReason(iLIZ));
                            objectRef.element = null;
                        }
                    }
                } else {
                    intRef.element = 2;
                }
                DeletedCacheRecordManager deletedCacheRecordManager = (DeletedCacheRecordManager) this.LJI.getValue();
                if (deletedCacheRecordManager != null) {
                    record = deletedCacheRecordManager.getRecord(id);
                } else {
                    record = 0;
                }
                objectRef2.element = record;
            }
        } else {
            intRef.element = 4;
            objectRef.element = null;
        }
        CreativeMonitorExperiment.LJII("get_local_video_cache_error", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.cache.AbsLocalCache$get$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                boolean z4;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("from", "image_cache");
                creativeMobEvent.appendParam("source_id", id);
                if (objectRef.element != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                creativeMobEvent.appendParam("hit_cache", Boolean.valueOf(z4));
                creativeMobEvent.appendParam("error_code", intRef.element);
                creativeMobEvent.appendParam("no_cache_reason", objectRef2.element);
                creativeMobEvent.appendParam("use_scene", scene);
                creativeMobEvent.appendParam("apk_installed_duration", AppInstalledTime.INSTANCE.getTime());
                return Unit.INSTANCE;
            }
        });
        if (imageUrlStruct != null) {
            str = imageUrlStruct.uri;
        } else {
            str = null;
        }
        int i = intRef.element;
        String str2 = (String) objectRef2.element;
        if (objectRef.element != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z2);
        StringBuilder sb = StringBuilderCache.get();
        if (imageUrlStruct != null) {
            numValueOf = Integer.valueOf(imageUrlStruct.width);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append('x');
        if (imageUrlStruct != null) {
            numValueOf2 = Integer.valueOf(imageUrlStruct.height);
        }
        sb.append(numValueOf2);
        C163P.LIZ(scene, "image_cache", null, id, null, false, str, i, str2, boolValueOf, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getCache, id=");
        sb2.append(id);
        sb2.append(", isSuccess=");
        if (objectRef.element != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        sb2.append(z3);
        sb2.append(", errorCode=");
        sb2.append(intRef.element);
        sb2.append(", noCacheReason=");
        sb2.append((String) objectRef2.element);
        LJII(StringBuilderCache.release(sb2));
        return (LocalUrlModel) objectRef.element;
    }
}
