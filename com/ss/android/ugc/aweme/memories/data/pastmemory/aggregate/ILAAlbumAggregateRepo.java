package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate;

import X.C1388360m7j;
import X.C1776050wD2;
import X.C1776240wDL;
import X.C23659098s;
import X.C2387109Gw;
import X.C676990QaE;
import X.C677000QaF;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.AssetMediaType;
import com.bytedance.ilasdk.jni.Moment;
import com.bytedance.ilasdk.jni.MomentVector;
import com.bytedance.ilasdk.jni.ScanResult;
import com.bytedance.ilasdk.jni.StringVector;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKExt;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes24.dex */
public final class ILAAlbumAggregateRepo {
    public static final ILAAlbumAggregateRepo LIZ = new ILAAlbumAggregateRepo();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(747));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(748));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(749));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(750));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(751));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(312));
    public static final Map<String, C2387109Gw> LJII = Collections.synchronizedMap(new HashMap());
    public static final Map<String, C2387109Gw> LJIIIIZZ = Collections.synchronizedMap(new HashMap());
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(784));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(752));
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(311));

    public static Lifecycle LIZJ() {
        return ProcessLifecycleOwner.Companion.get().getLifecycle();
    }

    public static MutableSharedFlow LIZLLL() {
        return (MutableSharedFlow) LJFF.getValue();
    }

    public static MutableSharedFlow LJ() {
        return (MutableSharedFlow) LJI.getValue();
    }

    static {
        ILASDKInitializer.LIZ.LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LIZIZ(kotlin.coroutines.Continuation r7) {
        /*
            androidx.lifecycle.Lifecycle r0 = LIZJ()
            androidx.lifecycle.Lifecycle$State r0 = r0.getCurrentState()
            androidx.lifecycle.Lifecycle$State r3 = androidx.lifecycle.Lifecycle.State.STARTED
            int r0 = r0.compareTo(r3)
            if (r0 < 0) goto L13
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L13:
            androidx.lifecycle.Lifecycle r2 = LIZJ()
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.MainCoroutineDispatcher r5 = r0.getImmediate()
            kotlin.coroutines.CoroutineContext r0 = r7.getContext()
            boolean r4 = r5.isDispatchNeeded(r0)
            if (r4 != 0) goto L3e
            androidx.lifecycle.Lifecycle$State r1 = r2.getCurrentState()
            androidx.lifecycle.Lifecycle$State r0 = androidx.lifecycle.Lifecycle.State.DESTROYED
            if (r1 == r0) goto L4e
            androidx.lifecycle.Lifecycle$State r0 = r2.getCurrentState()
            int r0 = r0.compareTo(r3)
            if (r0 < 0) goto L3e
        L3b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3e:
            com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateRepo$ensureStart$$inlined$withStarted$1 r6 = new com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateRepo$ensureStart$$inlined$withStarted$1
            r6.<init>()
            java.lang.Object r1 = androidx.lifecycle.WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(r2, r3, r4, r5, r6, r7)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L3b
            return r1
        L4e:
            androidx.lifecycle.LifecycleDestroyedException r0 = new androidx.lifecycle.LifecycleDestroyedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateRepo.LIZIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static boolean LIZ(Asset asset) {
        boolean z;
        Intrinsics.checkNotNullParameter(asset, "<this>");
        boolean zBooleanValue = false;
        if (asset.getWidth_() > 0 && asset.getHeight_() > 0) {
            Lazy lazy = ILASDKExt.LIZ;
            MyMediaModel myMediaModel = new MyMediaModel(DataTransferHelperKt.LJFF(asset.getAsset_id_()));
            myMediaModel.setWidth(asset.getWidth_());
            myMediaModel.setHeight(asset.getHeight_());
            if (asset.getMedia_type_() == AssetMediaType.kAssetTypeVideo) {
                z = true;
            } else {
                z = false;
            }
            Object objLIZ = C23659098s.LIZ(Boolean.valueOf(z), 4);
            if (objLIZ == null) {
                objLIZ = 1;
            }
            myMediaModel.setType(((Number) objLIZ).intValue());
            myMediaModel.setDate(asset.getCreate_time_ms_());
            myMediaModel.setDuration(asset.getDuration_ms_());
            myMediaModel.setLatitude(asset.getLatitude_());
            myMediaModel.setLongitude(asset.getLongitude_());
            String source_ = asset.getSource_();
            Intrinsics.checkNotNullExpressionValue(source_, "getSource_(...)");
            myMediaModel.setFileLocalUriPath(source_);
            try {
                zBooleanValue = ((Boolean) BuildersKt__BuildersKt.runBlocking$default(null, new ILAAlbumAggregateRepo$checkValid$valid$1(asset, myMediaModel, null), 1, null)).booleanValue();
                return zBooleanValue;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem1.dat.pas.agg.ila4", "chval", "java/lang/Throwable", ProfileManager.VERSION);
                C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ILAAlbumAggregateRepo asset legal error: ");
                sb.append(th.getMessage());
                c1776240wDL.LJ(StringBuilderCache.release(sb));
            }
        }
        return zBooleanValue;
    }

    public static C2387109Gw LJFF(C676990QaE aggregationInfo) {
        Intrinsics.checkNotNullParameter(aggregationInfo, "aggregationInfo");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ILASDKImpl iLASDKImpl = C1776050wD2.LIZ;
        iLASDKImpl.getClass();
        MomentVector momentVectorLJIIIZ = iLASDKImpl.LJIIIZ(aggregationInfo.LJI, C677000QaF.LIZJ(aggregationInfo), false);
        ArrayList arrayList = new ArrayList();
        Iterator<Moment> it = momentVectorLJIIIZ.iterator();
        while (it.hasNext()) {
            Moment next = it.next();
            StringVector asset_ids_ = next.getAsset_ids_();
            Intrinsics.checkNotNullExpressionValue(asset_ids_, "getAsset_ids_(...)");
            ArrayList arrayList2 = new ArrayList();
            Iterator<String> it2 = asset_ids_.iterator();
            while (it2.hasNext()) {
                String next2 = it2.next();
                Asset asset = (Asset) next.getAsset_map_().get((Object) next2);
                if (asset != null) {
                    ScanResult scanResult = (ScanResult) next.getScan_map_().get((Object) next2);
                    LIZ.getClass();
                    Object objLIZ = C23659098s.LIZ(Boolean.valueOf(LIZ(asset)), new C1388360m7j(asset, scanResult));
                    if (objLIZ != null) {
                        arrayList2.add(objLIZ);
                    }
                }
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList2);
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(arrayList);
        MemoriesPlayerMob.LJIIZILJ(aggregationInfo, System.currentTimeMillis() - jCurrentTimeMillis, true);
        C2387109Gw c2387109Gw = new C2387109Gw(aggregationInfo, copyOnWriteArrayList);
        Map<String, C2387109Gw> albumCache = LJII;
        Intrinsics.checkNotNullExpressionValue(albumCache, "albumCache");
        albumCache.put(aggregationInfo.LJI, c2387109Gw);
        C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ILAAlbumAggregateRepo:queryFromDB] key:");
        sb.append(aggregationInfo.LJI);
        sb.append(" cost:");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append(" album size:");
        sb.append(copyOnWriteArrayList.size());
        c1776240wDL.LJIIJ(StringBuilderCache.release(sb));
        return c2387109Gw;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(X.C676990QaE r15, com.bytedance.ilasdk.jni.AssetVector r16, long r17, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateRepo.LJI(X.0QaE, com.bytedance.ilasdk.jni.AssetVector, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
