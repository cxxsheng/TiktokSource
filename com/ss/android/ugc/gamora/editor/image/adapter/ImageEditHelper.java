package com.ss.android.ugc.gamora.editor.image.adapter;

import X.C0SD4;
import X.C0SD5;
import X.C0SD9;
import X.C0SDA;
import X.C0SDK;
import X.C0SDR;
import X.C0SDU;
import X.C0SFO;
import X.C0THS;
import X.C2268221DjV;
import X.C23659098s;
import X.C542850LAq;
import X.C548980LYf;
import X.C721660SCj;
import X.C721710SCo;
import X.C733290Siq;
import X.C734120SkB;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.images.ImageSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.vesdk.VEImageCacheManager;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes10.dex */
public final class ImageEditHelper implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int n = 0;
    public final VideoPublishEditModel a;
    public final Function1<FilterBean, Float> b;
    public final CoroutineScope c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public boolean g;
    public C548980LYf h;
    public final Mutex i;
    public final Previews j;
    public final Mutex k;
    public C0SD9 l;

    /* renamed from: m, reason: collision with root package name */
    public Job f13844m;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final C0SDA LJFF() {
        return (C0SDA) this.f.getValue();
    }

    public final int LJII() {
        return ((Number) this.d.getValue()).intValue();
    }

    /* loaded from: classes6.dex */
    public final class Previews {
        public final Map<String, Preview> LIZ = new LinkedHashMap();
        public final ConcurrentHashMap<String, Pair<Integer, Integer>> LIZIZ = new ConcurrentHashMap<>();
        public final Mutex LIZJ = MutexKt.Mutex$default(false, 1, null);

        public final class Preview extends MutableLiveData<Bitmap> {
            public final ImageEditBean a;
            public String b;
            public Job c;
            public final /* synthetic */ Previews d;

            @Override // androidx.lifecycle.LiveData
            public final void onInactive() {
                ImageEditHelper imageEditHelper = ImageEditHelper.this;
                new ALambdaS538S0200000_13(imageEditHelper, this, 56);
                imageEditHelper.getClass();
                int i = C721710SCo.LIZJ;
                Bitmap value = getValue();
                if (value != null) {
                    value.recycle();
                }
                setValue(null);
            }

            public final void LIZ() {
                ImageEditHelper imageEditHelper = ImageEditHelper.this;
                new ALambdaS538S0200000_13(imageEditHelper, this, 53);
                imageEditHelper.getClass();
                int i = C721710SCo.LIZJ;
                if (getValue() == null && this.c == null) {
                    if (this.b != null) {
                        this.b = null;
                    }
                } else {
                    this.b = null;
                    Job job = this.c;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    this.c = null;
                    LIZIZ(true);
                }
            }

            @Override // androidx.lifecycle.LiveData
            public final void onActive() {
                LIZIZ(false);
                Previews previews = this.d;
                ImageEditBean imageEditBean = this.a;
                List<ImageEditBean> imageAlbumItems = ImageEditHelper.this.a.getImageAlbumData().getImageAlbumItems();
                Integer numValueOf = Integer.valueOf(imageAlbumItems.indexOf(imageEditBean));
                if (numValueOf.intValue() >= 0 && 1 != 0 && numValueOf.intValue() == imageAlbumItems.size() - 1) {
                    previews.LIZ(imageAlbumItems.get(0), null).LIZIZ(false);
                }
            }

            public final void LIZIZ(boolean z) {
                if ((getValue() == null || z) && this.c == null) {
                    Previews previews = this.d;
                    ImageEditHelper imageEditHelper = ImageEditHelper.this;
                    Job job = null;
                    Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(imageEditHelper.c, null, null, new ImageEditHelper$Previews$Preview$loadBitmap$1(imageEditHelper, this, previews, null), 3, null);
                    if (jobLaunch$default.isActive()) {
                        job = jobLaunch$default;
                    }
                    this.c = job;
                }
            }

            public Preview(Previews previews, ImageEditBean imageBean, Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(imageBean, "imageBean");
                this.d = previews;
                this.a = imageBean;
                if (bitmap != null) {
                    if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
                        setValue(bitmap);
                        return;
                    } else {
                        postValue(bitmap);
                        return;
                    }
                }
                LIZIZ(false);
            }
        }

        public Previews() {
        }

        public final void LIZIZ(Preview preview, Bitmap bitmap) {
            ImageEditHelper imageEditHelper = ImageEditHelper.this;
            new ALambdaS538S0200000_13(imageEditHelper, preview, 59);
            imageEditHelper.getClass();
            int i = C721710SCo.LIZJ;
            BuildersKt__Builders_commonKt.launch$default(ImageEditHelper.this.c, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ImageEditHelper$Previews$saveBitmap$2(preview, ImageEditHelper.this, this, bitmap, null), 2, null);
        }

        public static boolean LIZJ(String str, Bitmap bitmap) {
            Object objCreateFailure;
            if (!bitmap.isRecycled()) {
                try {
                    File file = new File(str);
                    if (!file.exists()) {
                        File parentFile = file.getParentFile();
                        if (parentFile != null) {
                            parentFile.mkdirs();
                        }
                        file.createNewFile();
                    }
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                    Throwable th = null;
                    try {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 85, bufferedOutputStream);
                        bufferedOutputStream.flush();
                        CloseableKt.closeFinally(bufferedOutputStream, null);
                        objCreateFailure = Boolean.TRUE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th2) {
                        try {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.ga.ed.ima.ada.ima42", "wrbit", "java/lang/Throwable", ProfileManager.VERSION);
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                th = th3;
                                th = th2;
                                CloseableKt.closeFinally(bufferedOutputStream, th);
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    }
                } catch (Throwable th5) {
                    CatcherTrace.reportThrowable(th5, "c.s.a.u.ga.ed.ima.ada.ima42", "wrbit", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th5);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Boolean bool = Boolean.FALSE;
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = bool;
                }
                if (((Boolean) objCreateFailure).booleanValue()) {
                    return true;
                }
                return false;
            }
            return false;
        }

        public final Preview LIZ(ImageEditBean imageEditBean, Bitmap bitmap) {
            ImageEditHelper.this.getClass();
            String strLJIIIIZZ = ImageEditHelper.LJIIIIZZ(imageEditBean);
            Preview preview = (Preview) ((LinkedHashMap) this.LIZ).get(strLJIIIIZZ);
            if (preview != null && !Intrinsics.areEqual(preview.a, imageEditBean)) {
                ImageEditHelper imageEditHelper = ImageEditHelper.this;
                new ALambdaS538S0200000_13(imageEditHelper, imageEditBean, 57);
                imageEditHelper.getClass();
                int i = C721710SCo.LIZJ;
                this.LIZ.remove(strLJIIIIZZ);
            }
            Preview preview2 = (Preview) ((LinkedHashMap) this.LIZ).get(strLJIIIIZZ);
            if (preview2 == null) {
                Preview preview3 = new Preview(this, imageEditBean, bitmap);
                ImageEditHelper imageEditHelper2 = ImageEditHelper.this;
                new ALambdaS538S0200000_13(imageEditHelper2, imageEditBean, 58);
                imageEditHelper2.getClass();
                int i2 = C721710SCo.LIZJ;
                this.LIZ.put(strLJIIIIZZ, preview3);
                return preview3;
            }
            return preview2;
        }
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditHelper[");
        C548980LYf c548980LYf = this.h;
        if (c548980LYf != null) {
            obj = c548980LYf.LIZ;
        } else {
            obj = null;
        }
        sb.append(obj);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final void LJIIJJI() {
        List<ImageEditBean> imageAlbumItems;
        ImageAlbumData imageAlbumData = this.a.getImageAlbumData();
        if (imageAlbumData != null && (imageAlbumItems = imageAlbumData.getImageAlbumItems()) != null) {
            Iterator<T> it = imageAlbumItems.iterator();
            while (it.hasNext()) {
                ((ImageEditBean) it.next()).setSyntheticData(null);
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        CoroutineScopeKt.cancel$default(this.c, "ON_DESTROY", null, 2, null);
        LJFF().destory();
        String creationId = this.a.getEditContextModel().getCreationId();
        if (creationId != null) {
            try {
                C0SDU.LJ(LJFF(), creationId);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.ima.ada.ima80", "odes", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static String LJI(String str) {
        return CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.takeLast(StringsKt__StringsKt.split$default((CharSequence) str, new char[]{'/'}, false, 0, 6, (Object) null), 2), "/", null, null, 0, null, null, 62, null);
    }

    public static String LJIIIIZZ(ImageEditBean imageEditBean) {
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(!TextUtils.isEmpty(imageEditBean.getOriginalImageInfo().getOriginPath())), imageEditBean.getOriginalImageInfo().getOriginPath());
        String originFilePathBeforeCheck = imageEditBean.getOriginalImageInfo().getOriginFilePathBeforeCheck();
        if (objLIZ == null) {
            objLIZ = originFilePathBeforeCheck;
        }
        return (String) objLIZ;
    }

    public final String LIZLLL(ImageEditBean imageEditBean) {
        StringBuilder sb = new StringBuilder("ImageEditBean[");
        Integer numValueOf = Integer.valueOf(this.a.getImageAlbumData().getImageAlbumItems().indexOf(imageEditBean));
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("], path: ");
        sb.append(LJI(imageEditBean.getEditPath()));
        return sb.toString();
    }

    public final void LJIIJ(String str) {
        C0THS c0ths = C0THS.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(' ');
        sb.append(str);
        sb.append(", work in ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        String strRelease = StringBuilderCache.release(sb);
        c0ths.getClass();
        C0THS.LJIIL("imageCompileCacheOpti", strRelease);
    }

    public static boolean LJ(ImageEditBean imageEditBean) {
        if (imageEditBean.getHdrInfo().getEnableHDRNet() || imageEditBean.getFilterInfo().getFilterId().length() > 0) {
            return true;
        }
        ArrayList<ImageStickerItemModel> stickers = imageEditBean.getStickerInfo().getStickers();
        if (!(stickers instanceof Collection) || !stickers.isEmpty()) {
            Iterator<ImageStickerItemModel> it = stickers.iterator();
            while (it.hasNext()) {
                ImageStickerItemModel next = it.next();
                if (next.getType() == 0 || next.getType() == 11 || next.getType() == 23) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void LJIIIZ(ImageEditHelper imageEditHelper) {
        ImageEditBean imageEditBean;
        Previews previews = imageEditHelper.j;
        Collection collectionValues = ((LinkedHashMap) previews.LIZ).values();
        ImageEditHelper imageEditHelper2 = ImageEditHelper.this;
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            ImageEditBean imageEditBean2 = ((Previews.Preview) obj).a;
            C548980LYf c548980LYf = imageEditHelper2.h;
            if (c548980LYf != null) {
                imageEditBean = c548980LYf.LIZIZ;
            } else {
                imageEditBean = null;
            }
            if (!Intrinsics.areEqual(imageEditBean2, imageEditBean)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Previews.Preview) it.next()).LIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    public final C0SD9 LIZ(String str) {
        VEImageCacheManager vEImageCacheManagerLJIIIIZZ;
        ?? EmptyList;
        List<ImageEditBean> imageAlbumItems;
        C0SD4 c0sd4 = new C0SD4();
        Boolean bool = Boolean.TRUE;
        c0sd4.LIZ = bool;
        c0sd4.LIZIZ = new C0SD5();
        c0sd4.LIZJ = bool;
        c0sd4.LJ = Boolean.FALSE;
        c0sd4.LJI = true;
        c0sd4.LJII = true;
        if (str == null) {
            vEImageCacheManagerLJIIIIZZ = null;
        } else {
            vEImageCacheManagerLJIIIIZZ = C0SDU.LJIIIIZZ(str);
            if (vEImageCacheManagerLJIIIIZZ == null) {
                ImageAlbumData imageAlbumData = this.a.getImageAlbumData();
                if (imageAlbumData != null && (imageAlbumItems = imageAlbumData.getImageAlbumItems()) != null) {
                    EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageAlbumItems, 10));
                    for (ImageEditBean imageEditBean : imageAlbumItems) {
                        String originFilePath = imageEditBean.getOriginalImageInfo().getOriginFilePath();
                        if (originFilePath == null) {
                            originFilePath = imageEditBean.getOriginalImageInfo().getOriginPath();
                        }
                        EmptyList.add(originFilePath);
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                C0SDU.LIZJ(str, EmptyList);
                vEImageCacheManagerLJIIIIZZ = C0SDU.LJIIIIZZ(str);
            }
        }
        c0sd4.LJIIJ = vEImageCacheManagerLJIIIIZZ;
        return c0sd4.LIZ();
    }

    public final void LIZJ(ImageEditBean imageEditBean) {
        float f;
        float f2;
        float f3;
        String strRelease;
        File parentFile;
        imageEditBean.setSyntheticData(null);
        C0SDA imageEditor = LJFF();
        int i = this.a.mVideoCanvasHeight;
        Intrinsics.checkNotNullParameter(imageEditor, "imageEditor");
        int i2 = 0;
        C721660SCj c721660SCjLJJJJJL = imageEditor.LJJJJJL(false, false);
        float f4 = 1.0f;
        if (c721660SCjLJJJJJL != null) {
            f = c721660SCjLJJJJJL.LJI;
            f4 = c721660SCjLJJJJJL.LJII;
        } else {
            f = 1.0f;
        }
        if (f4 > f) {
            f3 = i;
            f2 = (f / f4) * f3;
        } else {
            f2 = i;
            f3 = (f4 / f) * f2;
        }
        C0SDR c0sdr = C0SDR.LIZ;
        String creationId = this.a.getEditContextModel().getCreationId();
        Intrinsics.checkNotNull(creationId);
        synchronized (c0sdr) {
            Intrinsics.checkNotNullParameter(creationId, "creationId");
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String strSubstring = string.substring(0, 6);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            File fileLIZLLL = C2268221DjV.LIZ().LJLL().LJ(creationId).LIZLLL(DraftResourceType.SYNTHETIC_DATA);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fileLIZLLL);
            sb.append("/IMG_");
            sb.append(strSubstring);
            sb.append('_');
            sb.append(C542850LAq.LJII(".jpg"));
            strRelease = StringBuilderCache.release(sb);
        }
        File file = new File(strRelease);
        File parentFile2 = file.getParentFile();
        if (parentFile2 != null && !parentFile2.exists() && (parentFile = file.getParentFile()) != null) {
            parentFile.mkdirs();
        }
        int iLJJJLIIL = LJFF().LJJJLIIL(strRelease, false, false);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("path:");
        sb2.append(strRelease);
        sb2.append(", result: ");
        sb2.append(iLJJJLIIL);
        LJIIJ(StringBuilderCache.release(sb2));
        if (iLJJJLIIL == 0) {
            if (C0SDK.LIZIZ(imageEditBean)) {
                i2 = 2;
            }
            imageEditBean.setSyntheticData(new ImageSyntheticData(strRelease, f2, f3, f, f4, i2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ImageEditHelper(VideoPublishEditModel editModel, LifecycleOwner lifecycleOwner, Function1<? super FilterBean, Float> getStoreIntensity) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(getStoreIntensity, "getStoreIntensity");
        this.a = editModel;
        this.b = getStoreIntensity;
        this.c = CoroutineScopeKt.plus(CoroutineScopeKt.MainScope(), Dispatchers.getMain().getImmediate());
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(367));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(366));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 750));
        this.g = true;
        this.i = MutexKt.Mutex$default(false, 1, null);
        this.j = new Previews();
        lifecycleOwner.getLifecycle().addObserver(this);
        this.k = MutexKt.Mutex$default(false, 1, null);
    }

    public static void LJIIL(C0SD9 c0sd9, C0SFO c0sfo, int i, boolean z) {
        C733290Siq c733290Siq = c0sfo.LIZ;
        c0sd9.LJIL(i, c733290Siq.LIZ, c733290Siq.LIZIZ);
        if (z) {
            c0sd9.LJJIIJ(i, c0sfo.LIZ.LJIIIIZZ);
        }
        c0sd9.LJ(i, -c0sfo.LIZ.LJII);
        c0sd9.LIZIZ(i, c0sfo.LIZIZ.getSubLayer());
    }

    public static ImageStickerItemModel LJIILIIL(ImageStickerItemModel imageStickerItemModel, C721660SCj c721660SCj, int i, int i2) {
        if (Math.abs(imageStickerItemModel.getOffsetX()) >= 1.0f && Math.abs(imageStickerItemModel.getOffsetY()) >= 1.0f) {
            float f = 2;
            Pair[] pairArr = {new Pair(Float.valueOf(imageStickerItemModel.getOffsetX() - (imageStickerItemModel.getWidth() / f)), Float.valueOf(imageStickerItemModel.getOffsetY() - (imageStickerItemModel.getHeight() / f))), new Pair(Float.valueOf(imageStickerItemModel.getOffsetX() + (imageStickerItemModel.getWidth() / f)), Float.valueOf(imageStickerItemModel.getOffsetY() - (imageStickerItemModel.getHeight() / f))), new Pair(Float.valueOf(imageStickerItemModel.getOffsetX() - (imageStickerItemModel.getWidth() / f)), Float.valueOf(imageStickerItemModel.getOffsetY() + (imageStickerItemModel.getHeight() / f))), new Pair(Float.valueOf(imageStickerItemModel.getOffsetX() + (imageStickerItemModel.getWidth() / f)), Float.valueOf(imageStickerItemModel.getOffsetY() + (imageStickerItemModel.getHeight() / f)))};
            int i3 = 0;
            do {
                Pair pair = pairArr[i3];
                double dFloatValue = ((Number) pair.getFirst()).floatValue();
                if (0.0d <= dFloatValue && dFloatValue <= 1.0d) {
                    double dFloatValue2 = ((Number) pair.getSecond()).floatValue();
                    if (0.0d <= dFloatValue2 && dFloatValue2 <= 1.0d) {
                    }
                }
                i3++;
            } while (i3 < 4);
            float f2 = c721660SCj.LJI;
            float f3 = c721660SCj.LJII;
            return C734120SkB.LJ(imageStickerItemModel, (imageStickerItemModel.getWidth() * 1.0f) / f2, (imageStickerItemModel.getHeight() * 1.0f) / f3, ((imageStickerItemModel.getOffsetX() - ((i - f2) * 0.5f)) * 1.0f) / f2, ((imageStickerItemModel.getOffsetY() - ((i2 - f3) * 0.5f)) * 1.0f) / f3);
        }
        return imageStickerItemModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0270  */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, X.0SCj] */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, X.0SCj] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.C0SD9 r26, com.ss.android.ugc.aweme.images.ImageEditBean r27, int r28, int r29, kotlin.coroutines.Continuation<? super android.graphics.Bitmap> r30) {
        /*
            Method dump skipped, instructions count: 639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper.LIZIZ(X.0SD9, com.ss.android.ugc.aweme.images.ImageEditBean, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
