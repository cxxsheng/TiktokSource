package com.ss.android.ugc.aweme.album.repo;

import X.AbstractC567930M9c;
import X.C099G;
import X.C0M81;
import X.C0M8U;
import X.C0M9M;
import X.C0MAW;
import X.C1G59;
import X.C2376091Ht6;
import X.C418110GKw;
import X.C567570M7s;
import X.C567650M8a;
import X.C567880M8x;
import Y.AConsumerS100S0100000_13;
import Y.AFunctionS446S0100000_13;
import androidx.collection.RenamedArraySet;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import com.bytedance.creativex.mediaimport.repository.api.MimeType;
import com.bytedance.creativex.mediaimport.repository.api.QueryParamFunctionsKt;
import com.bytedance.creativex.mediaimport.repository.api.UnaryOperator;
import com.bytedance.creativex.mediaimport.repository.internal.cursor.DefaultQueryParamsKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.repo.MediaRepoManager;
import com.ss.android.ugc.aweme.property.AlbumImportConfig;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS41S0100100_13;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes6.dex */
public final class MediaRepoManager implements ByteXGenericLifecycleObserver {
    public static QueryMediaTypes e = QueryMediaTypes.All;
    public static boolean f;
    public final QueryMediaTypes a;
    public final CompositeDisposable b;
    public final Lazy c;
    public final Lazy d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public static final class Companion {
        public static void LIZ() {
            C1G59.LJIILJJIL(C418110GKw.LIZIZ, "MediaRepoManager", "activity onDestroy() called, firstRenderCache clearCache() called");
            C567570M7s.LIZ.LIZ();
        }

        public static C0M9M LIZIZ(boolean z) {
            Set setLIZ = AlbumImportConfig.LIZ();
            AbstractC567930M9c abstractC567930M9cLIZ = null;
            if (z) {
                if (setLIZ.isEmpty()) {
                    return (C0M9M) DefaultQueryParamsKt.LIZIZ.getValue();
                }
                MimeType.Companion.getClass();
                RenamedArraySet renamedArraySetLIZ = C2376091Ht6.LIZ(true);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(renamedArraySetLIZ, 10));
                Iterator it = renamedArraySetLIZ.iterator();
                while (it.hasNext()) {
                    arrayList.add(((MimeType) it.next()).getMimeType());
                }
                Set<String> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList);
                mutableSet.addAll(setLIZ);
                for (String str : mutableSet) {
                    if (abstractC567930M9cLIZ != null) {
                        abstractC567930M9cLIZ = C0MAW.LIZ(abstractC567930M9cLIZ, QueryParamFunctionsKt.mimeType(str, UnaryOperator.EQUAL));
                    } else {
                        abstractC567930M9cLIZ = QueryParamFunctionsKt.mimeType(str, UnaryOperator.EQUAL);
                    }
                }
                return new C0M9M(MediaType.IMAGE, DefaultQueryParamsKt.LIZIZ(), abstractC567930M9cLIZ, ((C0M9M) DefaultQueryParamsKt.LIZIZ.getValue()).LIZLLL);
            }
            if (!z) {
                if (setLIZ.isEmpty()) {
                    return DefaultQueryParamsKt.LIZ();
                }
                MimeType.Companion.getClass();
                RenamedArraySet renamedArraySetLIZ2 = C2376091Ht6.LIZ(false);
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(renamedArraySetLIZ2, 10));
                Iterator it2 = renamedArraySetLIZ2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((MimeType) it2.next()).getMimeType());
                }
                Set<String> mutableSet2 = CollectionsKt___CollectionsKt.toMutableSet(arrayList2);
                mutableSet2.addAll(setLIZ);
                for (String str2 : mutableSet2) {
                    if (abstractC567930M9cLIZ != null) {
                        abstractC567930M9cLIZ = C0MAW.LIZ(abstractC567930M9cLIZ, QueryParamFunctionsKt.mimeType(str2, UnaryOperator.EQUAL));
                    } else {
                        abstractC567930M9cLIZ = QueryParamFunctionsKt.mimeType(str2, UnaryOperator.EQUAL);
                    }
                }
                return new C0M9M(MediaType.IMAGE, DefaultQueryParamsKt.LIZIZ(), abstractC567930M9cLIZ, DefaultQueryParamsKt.LIZ().LIZLLL);
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX WARN: Removed duplicated region for block: B:43:0x0115  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static X.C567880M8x LIZJ(final androidx.lifecycle.LifecycleOwner r8, com.ss.android.ugc.aweme.album.repo.QueryMediaTypes r9, boolean r10) {
            /*
                Method dump skipped, instructions count: 295
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.repo.MediaRepoManager.Companion.LIZJ(androidx.lifecycle.LifecycleOwner, com.ss.android.ugc.aweme.album.repo.QueryMediaTypes, boolean):X.0M8x");
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        C1G59.LJIILJJIL(C418110GKw.LIZIZ, "MediaRepoManager", "Scene onDestroy() called, release query resource");
        this.b.dispose();
        DefaultMediaCursorProviderObserver.LIZ.getClass();
    }

    public final void LIZ(MvChoosePhotoScene.C2430281 c2430281) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1G59.LJIILJJIL(C418110GKw.LIZIZ, "MediaRepoManager", "loadMediasGroupByFolderFirstRender start");
        C0M8U c0m8u = (C0M8U) this.d.getValue();
        Intrinsics.checkNotNullParameter(c0m8u, "<this>");
        c0m8u.iterator().LIZJ().idleToCacheIdle();
        Disposable disposableSubscribe = C567650M8a.LIZIZ(c0m8u.iterator().next(50), AFLambdaS356S0000000_4.get$arr$(177)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS41S0100100_13(jCurrentTimeMillis, c2430281, 0), 19), new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(c2430281, 63), 19));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.b.add(disposableSubscribe);
    }

    public final void LIZJ(C0M81 c0m81) {
        int intValue = ABManager.getInstance().getIntValue(true, "preload_album_data_count", 31744, 100);
        if (intValue <= 0) {
            return;
        }
        Disposable disposableSubscribe = C567650M8a.LIZIZ(((C0M8U) this.d.getValue()).iterator().next(intValue), (MediaRepoManager$preloadMediasGroup$1) new Function1<List<? extends C099G>, List<? extends MyMediaModel>>() { // from class: com.ss.android.ugc.aweme.album.repo.MediaRepoManager$preloadMediasGroup$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ List<? extends MyMediaModel> invoke(List<? extends C099G> list) {
                List<MyMediaModel> list2;
                List<? extends C099G> data = list;
                Intrinsics.checkNotNullParameter(data, "data");
                C099G c099g = (C099G) CollectionsKt___CollectionsKt.firstOrNull((List) data);
                if (c099g != null && (list2 = c099g.LIZIZ) != null) {
                    ArrayList arrayList = (ArrayList) list2;
                    if (arrayList.size() > 50) {
                        return arrayList.subList(0, 50);
                    }
                    return list2;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }).doOnSuccess(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 66), 19)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS41S0100100_13(System.currentTimeMillis(), c0m81, 2), 19), new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(c0m81, 67), 19));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.b.add(disposableSubscribe);
    }

    public final void LIZIZ(MvChoosePhotoScene.C2430271 c2430271) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        C1G59.LJIILJJIL(C418110GKw.LIZIZ, "MediaRepoManager", "loadMediasGroupByFolderObservable start");
        C0M8U c0m8u = (C0M8U) this.d.getValue();
        Intrinsics.checkNotNullParameter(c0m8u, "<this>");
        c0m8u.iterator().LIZJ().idleToCacheIdle();
        Disposable disposableSubscribe = C567650M8a.LIZ(c0m8u.LIZ(), (MediaRepoManager$loadMediasGroupByFolderObservable$1) new Function1<List<? extends C099G>, List<? extends MyMediaModel>>() { // from class: com.ss.android.ugc.aweme.album.repo.MediaRepoManager$loadMediasGroupByFolderObservable$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ List<? extends MyMediaModel> invoke(List<? extends C099G> list) {
                Integer numValueOf;
                List<MyMediaModel> list2;
                List<? extends C099G> data = list;
                Intrinsics.checkNotNullParameter(data, "data");
                C418110GKw c418110GKw = C418110GKw.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[loadMediasGroupByFolderObservable] to cache allList:");
                C099G c099g = (C099G) CollectionsKt___CollectionsKt.firstOrNull((List) data);
                if (c099g != null) {
                    numValueOf = Integer.valueOf(c099g.LIZ());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                C1G59.LJIILIIL(c418110GKw, StringBuilderCache.release(sb));
                C099G c099g2 = (C099G) CollectionsKt___CollectionsKt.firstOrNull((List) data);
                if (c099g2 != null && (list2 = c099g2.LIZIZ) != null) {
                    ArrayList arrayList = (ArrayList) list2;
                    return arrayList.subList(0, RangesKt___RangesKt.coerceAtMost(arrayList.size(), 50));
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }).subscribeOn(Schedulers.io()).map(new AFunctionS446S0100000_13(new ALambdaS897S0100000_13(intRef, 64), 10)).distinct(new AFunctionS446S0100000_13(AFLambdaS367S0000000_13.get$arr$(43), 10)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS41S0100100_13(jCurrentTimeMillis, c2430271, 1), 19), new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(c2430271, 65), 19));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.b.add(disposableSubscribe);
    }

    public MediaRepoManager(final LifecycleOwner lifecycleOwner, QueryMediaTypes mediaTypes, final boolean z) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(mediaTypes, "mediaTypes");
        this.a = mediaTypes;
        this.b = new CompositeDisposable();
        this.c = LazyKt__LazyJVMKt.lazy(new Function0<C567880M8x>() { // from class: com.ss.android.ugc.aweme.album.repo.MediaRepoManager$mediaRepositoryFactory$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C567880M8x invoke() {
                QueryMediaTypes queryMediaTypes = MediaRepoManager.e;
                QueryMediaTypes queryMediaTypes2 = this.this$0.a;
                if (queryMediaTypes != queryMediaTypes2 || MediaRepoManager.f != z) {
                    MediaRepoManager.e = queryMediaTypes2;
                    MediaRepoManager.f = z;
                    MediaRepoManager.Companion.LIZ();
                }
                C567880M8x c567880M8xLIZJ = MediaRepoManager.Companion.LIZJ(lifecycleOwner, this.this$0.a, z);
                AFLambdaS367S0000000_13 maxCursorSizeProvider = AFLambdaS367S0000000_13.get$arr$(44);
                Intrinsics.checkNotNullParameter(maxCursorSizeProvider, "maxCursorSizeProvider");
                c567880M8xLIZJ.LIZJ = maxCursorSizeProvider;
                return c567880M8xLIZJ;
            }
        });
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 73));
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS538S0200000_13(lifecycleOwner, this, 1));
    }
}
