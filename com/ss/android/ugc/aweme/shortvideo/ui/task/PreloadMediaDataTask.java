package com.ss.android.ugc.aweme.shortvideo.ui.task;

import X.C1G59;
import X.C2268221DjV;
import X.C418110GKw;
import X.C678150Qc6;
import X.C678200QcB;
import X.C678590Qco;
import X.InterfaceC678670Qcw;
import Y.AConsumerS103S0100000_16;
import android.app.ActivityManager;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.facebook.cache.common.CacheKey;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.imagepipeline.cache.InstrumentedMemoryCache;
import com.facebook.imagepipeline.cache.MemoryCache;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbum;
import com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbum;
import com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl;
import com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControlMediaSource;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.performance.EnableOptimizeRecordAlbumPreload;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.ui.task.PreloadMediaDataTask;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PreloadMediaDataTask implements ITask, ByteXGenericLifecycleObserver {
    public final Scene a;
    public final LifecycleOwner b;
    public final FragmentActivity c;
    public final long d;
    public final ShortVideoContext e;
    public Disposable f;
    public Disposable g;
    public ArrayList<MediaModel> h;
    public ArrayList<MediaModel> i;
    public final int j;
    public final int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f12626m;
    public long n;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final boolean directlyRun() {
        return !((Boolean) EnableOptimizeRecordAlbumPreload.LIZ.getValue()).booleanValue();
    }

    public static int LIZIZ() {
        MemoryCache<CacheKey, CloseableImage> bitmapMemoryCache = Fresco.getImagePipeline().getBitmapMemoryCache();
        Intrinsics.checkNotNull(bitmapMemoryCache, "null cannot be cast to non-null type com.facebook.imagepipeline.cache.InstrumentedMemoryCache<@[FlexibleNullability] com.facebook.cache.common.CacheKey?, @[FlexibleNullability] com.facebook.imagepipeline.image.CloseableImage?>");
        MemoryCache delegate = ((InstrumentedMemoryCache) bitmapMemoryCache).getDelegate();
        Intrinsics.checkNotNull(delegate, "null cannot be cast to non-null type com.facebook.imagepipeline.cache.CountingMemoryCache<@[FlexibleNullability] com.facebook.cache.common.CacheKey?, @[FlexibleNullability] com.facebook.imagepipeline.image.CloseableImage?>");
        return ((CountingMemoryCache) delegate).getCount();
    }

    public final long LIZ() {
        Object systemService = this.c.getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem / this.j;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.g;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        C2268221DjV.LIZ().LIZJ().LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final void run() {
        CreativePermissionManager.LJJIIJ();
        if (!CreativePermissionManager.LJIIJJI(14, this.c)) {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(this, 749));
        } else {
            LJ();
        }
    }

    public final float LIZJ() {
        MemoryCache<CacheKey, CloseableImage> bitmapMemoryCache = Fresco.getImagePipeline().getBitmapMemoryCache();
        Intrinsics.checkNotNull(bitmapMemoryCache, "null cannot be cast to non-null type com.facebook.imagepipeline.cache.InstrumentedMemoryCache<@[FlexibleNullability] com.facebook.cache.common.CacheKey?, @[FlexibleNullability] com.facebook.imagepipeline.image.CloseableImage?>");
        Intrinsics.checkNotNull(((InstrumentedMemoryCache) bitmapMemoryCache).getDelegate(), "null cannot be cast to non-null type com.facebook.imagepipeline.cache.CountingMemoryCache<@[FlexibleNullability] com.facebook.cache.common.CacheKey?, @[FlexibleNullability] com.facebook.imagepipeline.image.CloseableImage?>");
        return (((CountingMemoryCache) r1).getSizeInBytes() * 1.0f) / this.j;
    }

    public final void LJ() {
        boolean zAreEqual;
        boolean z;
        Creation creation;
        FeatureConfig featureConfig;
        PageAlbum pageAlbum;
        BasicAlbum basic;
        BasicAlbumSelectControl selectControl;
        BasicAlbumSelectControlMediaSource mediaSource;
        ShortVideoContext shortVideoContext = this.e;
        boolean z2 = false;
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageAlbum = featureConfig.getPageAlbum()) != null && (basic = pageAlbum.getBasic()) != null && (selectControl = basic.getSelectControl()) != null && (mediaSource = selectControl.getMediaSource()) != null) {
            zAreEqual = Intrinsics.areEqual(mediaSource.getVideo(), Boolean.FALSE);
        } else {
            zAreEqual = false;
        }
        int intValue = ABManager.getInstance().getIntValue(true, "preload_album_data_count", 31744, 100);
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "remove_useless_preload_album_data", 31744, false);
        if (intValue > 0) {
            if (!booleanValue) {
                intValue = 40;
            }
            InterfaceC678670Qcw interfaceC678670QcwLIZJ = C2268221DjV.LIZ().LIZJ();
            C678150Qc6 c678150Qc6 = new C678150Qc6(3, intValue, 0);
            C678200QcB c678200QcB = C678200QcB.LIZ;
            this.f = interfaceC678670QcwLIZJ.LJFF(c678150Qc6, c678200QcB).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 747), 45), new AConsumerS103S0100000_16((Function1) AFLambdaS371S0000000_16.get$arr$(327), 45));
            if (!zAreEqual) {
                this.g = C2268221DjV.LIZ().LIZJ().LJFF(new C678150Qc6(4, intValue, 0), c678200QcB).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 748), 45), new AConsumerS103S0100000_16((Function1) AFLambdaS371S0000000_16.get$arr$(328), 45));
            }
        }
        if (!booleanValue) {
            FragmentActivity fragmentActivity = this.c;
            if ((fragmentActivity instanceof SCreationPreventionActivity) && ((SCreationPreventionActivity) fragmentActivity).Y3()) {
                z = true;
            } else {
                z = false;
            }
            Lazy lazy = SCreationConfig.LIZ;
            if (SCreationConfig.LIZ() && z) {
                z2 = true;
            }
            SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z2);
            if (singleCreativeCallScope.getEnable()) {
                singleCreativeCallScope.getCallResult().setValue(this.b);
            }
            if (!singleCreativeCallScope.getEnable()) {
                singleCreativeCallScope.getCallResult().setValue(this.c);
            }
            Object value = singleCreativeCallScope.getCallResult().getValue();
            if (value != null) {
                C2268221DjV.LIZ().LIZJ().LJI((LifecycleOwner) value, zAreEqual);
            } else {
                "single_creation , singleCreationActivityDecoupled call value is null !!!".toString();
                throw new IllegalStateException("single_creation , singleCreationActivityDecoupled call value is null !!!");
            }
        }
        C2268221DjV.LIZ().LIZJ().LIZLLL();
    }

    public final void LIZLLL(C678590Qco c678590Qco, int i) {
        final ArrayList<MediaModel> arrayList;
        if (LIZ() < 5) {
            C1G59.LIZLLL(C418110GKw.LIZIZ, "AlbumPrefetch", "isLowMemState() return true");
            return;
        }
        if (i == 3) {
            this.h = new ArrayList<>(c678590Qco.LIZIZ);
        } else if (i == 4) {
            this.i = new ArrayList<>(c678590Qco.LIZIZ);
        }
        final ArrayList<MediaModel> arrayList2 = this.h;
        if (arrayList2 == null || (arrayList = this.i) == null) {
            return;
        }
        if (!Fresco.hasBeenInitialized()) {
            C1G59.LIZLLL(C418110GKw.LIZIZ, "AlbumPrefetch", "initialize fresco");
            Fresco.initialize(this.c.getApplicationContext(), null, null);
        }
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0Qdm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C679200Qdn.LIZ) {
                    C1G59.LIZLLL(C418110GKw.LIZIZ, "AlbumPrefetch", "block trimLowMemory");
                } else {
                    C2317371Fga.LIZJ.getClass();
                    C1278880jH9.LIZ();
                    C418110GKw c418110GKw = C418110GKw.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("trimLowMemory() called, cache size = ");
                    sb.append(this.a.LIZJ());
                    sb.append(", count ");
                    this.a.getClass();
                    sb.append(PreloadMediaDataTask.LIZIZ());
                    C1G59.LIZLLL(c418110GKw, "AlbumPrefetch", StringBuilderCache.release(sb));
                }
                PreloadMediaDataTask preloadMediaDataTask = this.a;
                ArrayList<MediaModel> arrayList3 = arrayList2;
                ArrayList<MediaModel> arrayList4 = arrayList;
                preloadMediaDataTask.getClass();
                preloadMediaDataTask.n = System.currentTimeMillis();
                ArrayList arrayList5 = new ArrayList(preloadMediaDataTask.k);
                int i2 = preloadMediaDataTask.k;
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < i2; i5++) {
                    if (i3 < arrayList3.size() && i4 < arrayList4.size()) {
                        MediaModel mediaModel = arrayList3.get(i3);
                        MediaModel mediaModel2 = arrayList4.get(i4);
                        if (mediaModel.getModify() >= mediaModel2.getModify()) {
                            arrayList5.add(mediaModel);
                            i3++;
                        } else {
                            arrayList5.add(mediaModel2);
                            i4++;
                        }
                    } else if (i3 < arrayList3.size()) {
                        arrayList5.add(arrayList3.get(i3));
                        i3++;
                    } else {
                        if (i4 >= arrayList4.size()) {
                            break;
                        }
                        arrayList5.add(arrayList4.get(i4));
                        i4++;
                    }
                }
                if (!arrayList5.isEmpty()) {
                    preloadMediaDataTask.l = i3;
                    preloadMediaDataTask.f12626m = i4;
                    C679210Qdo c679210Qdo = new C679210Qdo(preloadMediaDataTask, preloadMediaDataTask.c, arrayList5.size());
                    for (int size = arrayList5.size() - 1; -1 < size; size--) {
                        InterfaceC678670Qcw interfaceC678670QcwLIZJ = C2268221DjV.LIZ().LIZJ();
                        boolean zIsVideoType = ((MediaModel) arrayList5.get(size)).isVideoType();
                        int width = ((MediaModel) arrayList5.get(size)).getWidth();
                        int height = ((MediaModel) arrayList5.get(size)).getHeight();
                        String fileLocalUriPath = ((MediaModel) arrayList5.get(size)).getFileLocalUriPath();
                        Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
                        interfaceC678670QcwLIZJ.LIZJ(zIsVideoType, width, height, fileLocalUriPath, c679210Qdo);
                    }
                }
            }
        });
    }

    public PreloadMediaDataTask(Scene scene, LifecycleOwner lifecycleOwner, FragmentActivity activity, long j, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = scene;
        this.b = lifecycleOwner;
        this.c = activity;
        this.d = j;
        this.e = shortVideoContext;
        lifecycleOwner.getLifecycle().addObserver(this);
        this.j = 1048576;
        this.k = 5;
    }
}
