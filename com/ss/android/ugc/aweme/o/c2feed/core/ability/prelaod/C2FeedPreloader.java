package com.ss.android.ugc.aweme.o.c2feed.core.ability.prelaod;

import X.AbstractC20207713vM;
import X.C13KQ;
import X.C13KR;
import X.C13S7;
import X.C20065013Wb;
import X.C21629519e6;
import X.C2226908hE;
import X.C2227308hI;
import X.InterfaceC942300aWH;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.photos.model.PhotoPreloadAction;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.experiment.C2FeedPhotosPreloadOpt;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.video.preload.IPreloader;
import com.ss.android.ugc.aweme.video.preload.PreloadType;
import com.ss.ugc.aweme.PlayProgressStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes36.dex */
public class C2FeedPreloader extends AbstractC20207713vM {
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(539));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, CameraPositionSearchWaitTime.DEFAULT));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 203));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 202));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 201));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(CameraPositionConfigMaxFrameSize.DEFAULT));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(767));

    @Override // X.AbstractC20207713vM
    public final void LIZIZ() {
        ((Collection) this.LJFF.getValue()).clear();
        ((Collection) this.LJI.getValue()).clear();
    }

    public final <T> Collection<T> LJI() {
        if (this.LIZIZ.LJI()) {
            return new LinkedHashSet();
        }
        return new ArrayList();
    }

    public final CoroutineDispatcher LJII() {
        if (this.LIZIZ.LJI()) {
            return (CoroutineDispatcher) this.LIZJ.getValue();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
    }

    @Override // X.AbstractC20207713vM
    public final void LIZ(LifecycleCoroutineScope lifecycleScope) {
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, LJII(), null, new C2FeedPreloader$cancelPreload$1(this, null), 2, null);
    }

    public final void LJIIJJI(LightenImageRequestBuilder lightenImageRequestBuilder) {
        Intrinsics.checkNotNullParameter(lightenImageRequestBuilder, "<this>");
        Bitmap.Config configLJFF = this.LIZIZ.LJFF();
        if (configLJFF != null) {
            lightenImageRequestBuilder.bitmapConfig(configLJFF);
        }
        if (this.LIZIZ.LJIIJJI()) {
            lightenImageRequestBuilder.LJJJJZI = true;
            lightenImageRequestBuilder.LJJJJJL = true;
        }
    }

    public final void LJIILLIIL(Collection<? extends C13KR> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ((Collection) this.LJI.getValue()).removeAll(list);
        if (IPadUIService.LIZ.getInstance().LJI().LIZ()) {
            Map map = (Map) this.LJIIIIZZ.getValue();
            CollectionsKt__MutableCollectionsKt.removeAll(map.entrySet(), new ALambdaS907S0100000_23(list, (Collection<? extends C13KR>) 437));
        }
    }

    public final void LJIIZILJ(Collection<? extends C13KR> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ((Collection) this.LJFF.getValue()).removeAll(list);
        if (IPadUIService.LIZ.getInstance().LJI().LIZ()) {
            Map map = (Map) this.LJII.getValue();
            CollectionsKt__MutableCollectionsKt.removeAll(map.entrySet(), new ALambdaS907S0100000_23(list, (Collection<? extends C13KR>) 438));
        }
    }

    public final void LJ(List list) {
        if (!IPadUIService.LIZ.getInstance().LJI().LIZ()) {
            return;
        }
        Map map = (Map) this.LJIIIIZZ.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (!list.contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            DataSource dataSource = (DataSource) ((Map.Entry) it.next()).getValue();
            if (dataSource != null && !dataSource.isClosed() && !dataSource.isFinished()) {
                dataSource.close();
            }
        }
    }

    public final void LJFF(List list) {
        if (!IPadUIService.LIZ.getInstance().LJI().LIZ()) {
            return;
        }
        Map map = (Map) this.LJII.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (!list.contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            DataSource dataSource = (DataSource) ((Map.Entry) it.next()).getValue();
            if (dataSource != null && !dataSource.isClosed() && !dataSource.isFinished()) {
                dataSource.close();
            }
        }
    }

    public void LJIIJ(InterfaceC942300aWH interfaceC942300aWH) {
        long j;
        PlayProgressStruct playProgressStruct;
        if (interfaceC942300aWH != null) {
            C20065013Wb c20065013Wb = null;
            if (!((Collection) this.LIZLLL.getValue()).contains(interfaceC942300aWH)) {
                ((Collection) this.LIZLLL.getValue()).add(interfaceC942300aWH);
                if (this.LIZIZ.LJIILL()) {
                    c20065013Wb = new C20065013Wb();
                    Aweme aweme = interfaceC942300aWH.getAweme();
                    if (aweme != null && (playProgressStruct = aweme.playProgress) != null) {
                        j = playProgressStruct.playProgress;
                    } else {
                        j = 0;
                    }
                    c20065013Wb.LIZ = j;
                }
                C13S7.LJIILIIL(interfaceC942300aWH.getAweme(), this.LIZIZ.LJIILJJIL() * 1024, PreloadType.Normal.INSTANCE, new IPreloader.TaskConfig(this.LIZIZ.LJIIJ()), c20065013Wb);
            }
        }
    }

    public void LJIILJJIL(C13KR c13kr) {
        if (c13kr != null && !((Collection) this.LJFF.getValue()).contains(c13kr)) {
            ((Collection) this.LJFF.getValue()).add(c13kr);
            if (!IPadUIService.LIZ.getInstance().LJI().LIZ()) {
                LJIIL(c13kr.LJIILIIL(), this.LIZIZ.LIZIZ().LIZIZ());
            } else {
                ((Map) this.LJII.getValue()).put(c13kr, LJIIL(c13kr.LJIILIIL(), this.LIZIZ.LIZIZ().LIZIZ()));
            }
        }
    }

    public void LJIILL(C13KQ c13kq) {
        long j;
        PlayProgressStruct playProgressStruct;
        if (c13kq != null) {
            C20065013Wb c20065013Wb = null;
            if (!((Collection) this.LJ.getValue()).contains(c13kq)) {
                ((Collection) this.LJ.getValue()).add(c13kq);
                if (this.LIZIZ.LJIILL()) {
                    c20065013Wb = new C20065013Wb();
                    Aweme awemeLJFF = c13kq.LJFF();
                    if (awemeLJFF != null && (playProgressStruct = awemeLJFF.playProgress) != null) {
                        j = playProgressStruct.playProgress;
                    } else {
                        j = 0;
                    }
                    c20065013Wb.LIZ = j;
                }
                C13S7.LJIILIIL(c13kq.LJFF(), this.LIZIZ.LJIILIIL() * 1024, PreloadType.Normal.INSTANCE, new IPreloader.TaskConfig(this.LIZIZ.LJIIJ()), c20065013Wb);
            }
        }
    }

    public void LJIILIIL(C13KR c13kr) {
        PhotoPreloadAction photoPreloadAction;
        if (c13kr != null && !((Collection) this.LJI.getValue()).contains(c13kr)) {
            ((Collection) this.LJI.getValue()).add(c13kr);
            if (((Boolean) C2FeedPhotosPreloadOpt.LIZIZ.getValue()).booleanValue() && (c13kr instanceof InterfaceC942300aWH)) {
                InterfaceC942300aWH interfaceC942300aWH = (InterfaceC942300aWH) c13kr;
                if (C21629519e6.LJJJIL(interfaceC942300aWH.getAweme())) {
                    int iIntValue = ((Number) C2FeedPhotosPreloadOpt.LIZ.getValue()).intValue();
                    if (iIntValue != 2 && iIntValue != 3 && iIntValue != 4) {
                        photoPreloadAction = PhotoPreloadAction.DEFAULT;
                    } else {
                        photoPreloadAction = PhotoPreloadAction.ONLY_DISK;
                    }
                    PhotosService.LIZIZ.LJJJJJ(AppContextManager.INSTANCE.getApplicationContext(), interfaceC942300aWH.getAweme(), photoPreloadAction);
                    return;
                }
            }
            if (!IPadUIService.LIZ.getInstance().LJI().LIZ()) {
                LJIIL(c13kr.LIZ(), this.LIZIZ.LIZIZ().LIZ());
            } else {
                ((Map) this.LJIIIIZZ.getValue()).put(c13kr, LJIIL(c13kr.LIZ(), this.LIZIZ.LIZIZ().LIZ()));
            }
        }
    }

    public final void LJIIIZ(List<? extends C2Model> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof C13KR) {
                arrayList.add(obj);
            }
        }
        Sequence<C13KR> sequenceTake = SequencesKt___SequencesKt.take(CollectionsKt___CollectionsKt.asSequence(arrayList), this.LIZIZ.LIZJ());
        if (IPadUIService.LIZ.getInstance().LJI().LIZ()) {
            Map map = (Map) this.LJII.getValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (!SequencesKt___SequencesKt.contains(sequenceTake, entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                DataSource dataSource = (DataSource) ((Map.Entry) it.next()).getValue();
                if (dataSource != null && !dataSource.isClosed() && !dataSource.isFinished()) {
                    dataSource.close();
                }
            }
        }
        if (IPadUIService.LIZ.getInstance().LJI().LIZ()) {
            Map map2 = (Map) this.LJIIIIZZ.getValue();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : map2.entrySet()) {
                if (!SequencesKt___SequencesKt.contains(sequenceTake, entry2.getKey())) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            Iterator it2 = linkedHashMap2.entrySet().iterator();
            while (it2.hasNext()) {
                DataSource dataSource2 = (DataSource) ((Map.Entry) it2.next()).getValue();
                if (dataSource2 != null && !dataSource2.isClosed() && !dataSource2.isFinished()) {
                    dataSource2.close();
                }
            }
        }
        for (C13KR c13kr : sequenceTake) {
            LJIILIIL(c13kr);
            LJIILJJIL(c13kr);
        }
    }

    public DataSource<CloseableReference<CloseableImage>> LJIIL(UrlModel urlModel, String str) {
        if (urlModel == null) {
            return null;
        }
        if (!IPadUIService.LIZ.getInstance().LJI().LIZ()) {
            C2226908hE c2226908hELIZ = C2227308hI.LIZ(urlModel);
            if (str != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hELIZ);
                lightenImageRequestBuilderLoad.callerId(this.LIZ);
                lightenImageRequestBuilderLoad.LJJIJ = CacheChoice.CUSTOM;
                lightenImageRequestBuilderLoad.LJJJJI = str;
                LJIIJJI(lightenImageRequestBuilderLoad);
                lightenImageRequestBuilderLoad.loadBitmap();
                return null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(c2226908hELIZ);
            lightenImageRequestBuilderLoad2.callerId(this.LIZ);
            LJIIJJI(lightenImageRequestBuilderLoad2);
            lightenImageRequestBuilderLoad2.loadBitmap();
            return null;
        }
        C2226908hE c2226908hELIZ2 = C2227308hI.LIZ(urlModel);
        List<String> list = c2226908hELIZ2.LIZIZ;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(c2226908hELIZ2.LIZIZ.get(0)));
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilderNewBuilder = ImageDecodeOptions.newBuilder();
        imageDecodeOptionsBuilderNewBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilderNewBuilder.build());
        if (str != null) {
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
            imageRequestBuilderNewBuilderWithSource.setCustomCacheName(str);
        }
        return Fresco.getImagePipeline().fetchDecodedImage(imageRequestBuilderNewBuilderWithSource.build(), this.LIZ);
    }

    public static List LJIJ(int i, int i2, List list) {
        try {
            return list.subList(i, i2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.c2.co.abi.pre190.c2f8", "safsubli", "java/lang/Exception", ProfileManager.VERSION);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    @Override // X.AbstractC20207713vM
    public final void LIZJ(LifecycleCoroutineScope lifecycleScope, int i, List list) {
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        if (list == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, LJII(), null, new C2FeedPreloader$performOnlyCoverPreload$1(this, list, i, null), 2, null);
    }

    public final void LJIIIIZZ(int i, int i2, List<? extends C2Model> list) {
        if (list == null) {
            return;
        }
        List<C2Model> listLJIJ = LJIJ(i, i2 + 1, list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJIJ) {
            if (obj instanceof C13KR) {
                arrayList.add(obj);
            }
        }
        LJFF(arrayList);
        LJ(arrayList);
        for (C2Model c2Model : listLJIJ) {
            if (c2Model instanceof C13KR) {
                C13KR c13kr = (C13KR) c2Model;
                LJIILIIL(c13kr);
                LJIILJJIL(c13kr);
            }
            if (this.LIZIZ.LJ() && (c2Model instanceof InterfaceC942300aWH)) {
                LJIIJ((InterfaceC942300aWH) c2Model);
            } else if (c2Model instanceof C13KQ) {
                LJIILL((C13KQ) c2Model);
            }
        }
        List<? extends C2Model> listLJIJ2 = LJIJ(i2, list.size(), list);
        LJIIIZ(listLJIJ2);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listLJIJ2) {
            if (obj2 instanceof C13KQ) {
                arrayList2.add(obj2);
            }
        }
        Iterator it = SequencesKt___SequencesKt.take(CollectionsKt___CollectionsKt.asSequence(arrayList2), this.LIZIZ.LJIIL()).iterator();
        while (it.hasNext()) {
            LJIILL((C13KQ) it.next());
        }
    }

    @Override // X.AbstractC20207713vM
    public final void LIZLLL(LifecycleCoroutineScope lifecycleScope, int i, int i2, List<? extends C2Model> list) {
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        if (list == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, LJII(), null, new C2FeedPreloader$performPreload$1(this, i2, list, i, null), 2, null);
    }
}
