package com.bytedance.ies.ugc.aweme.horizon.photo;

import X.C01A2;
import X.C01VX;
import X.C1225960htn;
import X.C1259950imc;
import X.C1326000kV9;
import X.C1660490tCe;
import X.C1664500tJ7;
import X.C1664950tJq;
import X.C1667410tNo;
import X.C1892360zEd;
import X.C1893840zH1;
import X.C21629519e6;
import X.C2226908hE;
import X.C3113012m;
import X.InterfaceC1665140tK9;
import X.InterfaceC20076613aD;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoFirstLaunchOptAB2;
import com.bytedance.ies.ugc.aweme.photos.model.PhotoPreloadAction;
import com.bytedance.lighten.core.ImageRequestType;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.horizon.experiment.SlidesPreloadSetting;
import com.ss.android.ugc.aweme.horizon.model.HorizonModelHelper;
import com.ss.android.ugc.aweme.horizon.utils.CommonHorizonUtils;
import com.ss.android.ugc.aweme.horizon.utils.HorizonPhotoUrlSelector;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest.IMPicInlineSdkPayload;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS8S0302000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes28.dex */
public final class SlidesPhotosLoader {
    public static final SlidesPhotosLoader LIZ = new SlidesPhotosLoader();
    public static final C1225960htn<String> LIZIZ = new C1225960htn<>(50);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(17));

    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2226908hE LIZ(com.ss.ugc.aweme.ImageUrlStruct r5) {
        /*
            if (r5 == 0) goto L57
            kotlin.Lazy r0 = com.bytedance.ies.ugc.aweme.horizon.photo.SlidesPhotosLoader.LIZJ
            java.lang.Object r2 = r0.getValue()
            com.ss.android.ugc.aweme.services.video.IAVPublishService r2 = (com.ss.android.ugc.aweme.services.video.IAVPublishService) r2
            java.lang.String r1 = "photo/slides_photos_loader"
            java.lang.String r0 = r5.uri
            java.lang.String r2 = r2.getLocalImagePath(r1, r0, r5)
            if (r2 == 0) goto L54
            int r0 = r2.length()
            r4 = 1
            r3 = 0
            if (r0 <= 0) goto L54
            r0 = 1
            if (r0 == 0) goto L54
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "file://"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r2 == 0) goto L54
            java.util.List<java.lang.String> r1 = r5.urlList
            if (r1 == 0) goto L4d
            boolean r0 = r1.isEmpty()
            r4 = r4 ^ r0
            if (r4 == 0) goto L4d
            java.util.List r1 = kotlin.collections.CollectionsKt.toMutableList(r1)
            if (r1 == 0) goto L4d
            r1.set(r3, r2)
        L45:
            X.08hE r2 = new X.08hE
            java.lang.String r0 = r5.uri
            r2.<init>(r0, r1)
            return r2
        L4d:
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r2)
            if (r1 == 0) goto L54
            goto L45
        L54:
            java.util.List<java.lang.String> r1 = r5.urlList
            goto L45
        L57:
            X.08hE r2 = new X.08hE
            java.lang.String r1 = ""
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r2.<init>(r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.horizon.photo.SlidesPhotosLoader.LIZ(com.ss.ugc.aweme.ImageUrlStruct):X.08hE");
    }

    public static boolean LIZIZ(Context context, ImageUrlStruct imageUrlStruct) {
        String str;
        List<String> list;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zHasKey = false;
        if (PhotoFirstLaunchOptAB2.LIZ().getNoCheckImageDownload()) {
            return false;
        }
        System.currentTimeMillis();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(LIZ(imageUrlStruct));
        lightenImageRequestBuilderLoad.with(context);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.LIZ();
        BaseImageUrlModel baseImageUrlModel = lightenImageRequestBuilderLoad.LJJJI;
        if (baseImageUrlModel != null && (list = baseImageUrlModel.LIZ) != null) {
            str = (String) CollectionsKt___CollectionsKt.getOrNull(list, 0);
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            CrashlyticsWrapper.logExcludePoorDevice("SlidesPhotosLoader", " isImageDownloaded uri is null ");
            return false;
        }
        try {
            zHasKey = ImagePipelineFactory.getInstance().getMainFileCache().hasKey(DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(ImageRequest.fromUri(str), null));
            return zHasKey;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hor.pho.sli39", "isimdow3", "java/lang/NullPointerException", ProfileManager.VERSION);
            return zHasKey;
        }
    }

    public static void LIZJ(Context context, ImageUrlStruct imageUrlStruct, SmartImageView imageView, Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (imageUrlStruct == null) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(LIZ(imageUrlStruct));
        lightenImageRequestBuilderLoad.with(context);
        if (function1 != null) {
            Intrinsics.checkNotNull(lightenImageRequestBuilderLoad);
            function1.invoke(lightenImageRequestBuilderLoad);
        }
        lightenImageRequestBuilderLoad.callerId("slides");
        lightenImageRequestBuilderLoad.into(imageView);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.display(null);
    }

    public static void LJIIIIZZ(int i, int i2, Aweme aweme, Context context) {
        int size;
        if (context == null || aweme == null || !C21629519e6.LJJJIL(aweme)) {
            return;
        }
        if (C1660490tCe.LJFF(aweme, i) && !PhotoFirstLaunchOptAB2.LIZ().getSlidesPreload()) {
            return;
        }
        List listLJFF = HorizonPhotoUrlSelector.LJFF(aweme);
        int i3 = i2 + i;
        if (listLJFF != null) {
            size = listLJFF.size();
        } else {
            size = 0;
        }
        final ALambdaS8S0302000_33 aLambdaS8S0302000_33 = new ALambdaS8S0302000_33(i, RangesKt___RangesKt.coerceAtMost(i3, size), (int) listLJFF, (List<ImageUrlStruct>) aweme, (Aweme) context, (Context) 1);
        if (Fresco.hasBeenInitialized()) {
            aLambdaS8S0302000_33.invoke();
        } else {
            C1893840zH1.LIZ.add(new InterfaceC1665140tK9() { // from class: X.0tK1
                @Override // X.InterfaceC1665140tK9
                public final void hasInited() {
                    aLambdaS8S0302000_33.invoke();
                }
            });
        }
    }

    public static void LIZLLL(final int i, final int i2, final Aweme aweme, final Context context, final PhotoPreloadAction preloadAction) {
        ImageUrlStruct imageUrlStruct;
        Intrinsics.checkNotNullParameter(preloadAction, "preloadAction");
        if (context != null && aweme != null && C21629519e6.LJJJIL(aweme)) {
            if (!C1664950tJq.LJI() && !C21629519e6.LJJJLIIL(aweme)) {
                return;
            }
            if (C21629519e6.LJJJJZI(aweme)) {
                List<ImageUrlStruct> list = aweme.images;
                if (list != null) {
                    imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0);
                } else {
                    imageUrlStruct = null;
                }
                LJI(context, imageUrlStruct, aweme, true, IMPicInlineSdkPayload.DEFAULT, preloadAction, 0);
                return;
            }
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: com.bytedance.ies.ugc.aweme.horizon.photo.SlidesPhotosLoader$preload$1
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:40:0x00b9 A[PHI: r6
                  0x00b9: PHI (r6v1 java.util.List<com.ss.ugc.aweme.ImageUrlStruct>) = 
                  (r6v8 java.util.List<com.ss.ugc.aweme.ImageUrlStruct>)
                  (r6v5 java.util.List<com.ss.ugc.aweme.ImageUrlStruct>)
                  (r6v9 java.util.List<com.ss.ugc.aweme.ImageUrlStruct>)
                  (r6v10 java.util.List<com.ss.ugc.aweme.ImageUrlStruct>)
                  (r6v11 java.util.List<com.ss.ugc.aweme.ImageUrlStruct>)
                 binds: [B:71:0x0135, B:55:0x00f2, B:36:0x0095, B:38:0x0099, B:39:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:43:0x00cb  */
                /* JADX WARN: Removed duplicated region for block: B:62:0x011d  */
                /* JADX WARN: Removed duplicated region for block: B:65:0x0123  */
                /* JADX WARN: Removed duplicated region for block: B:68:0x012d  */
                /* JADX WARN: Removed duplicated region for block: B:73:0x0138  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 330
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.horizon.photo.SlidesPhotosLoader$preload$1.run():void");
                }
            });
        }
    }

    public static void LJ(Context context, ImageUrlStruct imageUrlStruct, Aweme aweme, PhotoPreloadAction photoPreloadAction, int i) {
        boolean zLJFF;
        boolean z;
        List<String> list;
        if (imageUrlStruct == null) {
            return;
        }
        C2226908hE c2226908hELIZ = LIZ(imageUrlStruct);
        if (aweme != null) {
            zLJFF = C1667410tNo.LJFF(aweme);
        } else {
            zLJFF = false;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hELIZ);
        lightenImageRequestBuilderLoad.with(context);
        lightenImageRequestBuilderLoad.callerId("slides_pre");
        boolean z2 = true;
        if (!C3113012m.LIZ && photoPreloadAction != PhotoPreloadAction.PREFETCH_CACHE) {
            z = false;
        } else {
            z = true;
        }
        lightenImageRequestBuilderLoad.LJJJJJL = z;
        lightenImageRequestBuilderLoad.LJJJJZI = true;
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        CommonHorizonUtils.INSTANCE.getClass();
        int iLJFF = CommonHorizonUtils.LJFF(imageUrlStruct, zLJFF, true);
        if (iLJFF > 0) {
            lightenImageRequestBuilderLoad.LJJJJZ = new C1664500tJ7(iLJFF);
        }
        if (photoPreloadAction != PhotoPreloadAction.MAIN_MEMORY) {
            z2 = false;
        }
        lightenImageRequestBuilderLoad.LJJJLL = z2;
        C1664950tJq.LIZ(i, lightenImageRequestBuilderLoad, aweme);
        if (photoPreloadAction == PhotoPreloadAction.ONLY_DISK) {
            C1892360zEd c1892360zEdLIZ = lightenImageRequestBuilderLoad.LIZ();
            if (Lighten.LIZLLL && c1892360zEdLIZ != null) {
                c1892360zEdLIZ.LJJJLIIL = ImageRequestType.PREFETCH_DISK;
                Lighten.LIZ.prefetchToDiskCache(c1892360zEdLIZ);
            }
        } else {
            lightenImageRequestBuilderLoad.loadBitmap();
        }
        BaseImageUrlModel baseImageUrlModel = lightenImageRequestBuilderLoad.LJJJI;
        if (baseImageUrlModel != null && (list = baseImageUrlModel.LIZ) != null) {
            CollectionsKt___CollectionsKt.getOrNull(list, 0);
        }
    }

    public static void LJII(int i, int i2, Aweme aweme, Context context, PhotoPreloadAction photoPreloadAction) {
        int size;
        ImageUrlStruct imageUrlStruct;
        boolean z;
        String nickname;
        User author;
        List listLJFF = HorizonPhotoUrlSelector.LJFF(aweme);
        int i3 = i2 + i;
        if (listLJFF != null) {
            size = listLJFF.size();
        } else {
            size = 0;
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i3, size);
        for (int i4 = i; i4 < iCoerceAtMost; i4++) {
            if (listLJFF != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(listLJFF, i4)) != null) {
                if (photoPreloadAction != PhotoPreloadAction.FORCE_LOAD && photoPreloadAction != PhotoPreloadAction.MAIN_MEMORY) {
                    z = false;
                } else {
                    z = true;
                }
                if (C1660490tCe.LJIIIIZZ(imageUrlStruct) && (z || !LIZIZ(context, imageUrlStruct))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preloadImage ");
                    if (aweme != null && (author = aweme.getAuthor()) != null) {
                        nickname = author.getNickname();
                    } else {
                        nickname = null;
                    }
                    sb.append(nickname);
                    sb.append(" position:");
                    sb.append(i4);
                    sb.append(" clipType:");
                    sb.append(imageUrlStruct.clipType);
                    sb.append(" uri: ");
                    sb.append(imageUrlStruct.uri);
                    StringBuilderCache.release(sb);
                    LJ(context, imageUrlStruct, aweme, photoPreloadAction, i);
                }
                if (C1660490tCe.LJI(imageUrlStruct) && SlidesPreloadSetting.LIZJ) {
                    LJI(context, imageUrlStruct, aweme, SlidesPreloadSetting.LIZ().getPreloadCover(), SlidesPreloadSetting.LIZ().getVideoPreloadSize(), photoPreloadAction, i);
                }
            }
        }
    }

    public static void LJI(Context context, ImageUrlStruct imageUrlStruct, Aweme aweme, boolean z, int i, PhotoPreloadAction photoPreloadAction, int i2) {
        if (imageUrlStruct == null) {
            return;
        }
        if (z) {
            LJ(context, imageUrlStruct, aweme, photoPreloadAction, i2);
        }
        InterfaceC20076613aD interfaceC20076613aDLIZLLL = HorizonModelHelper.LIZLLL(imageUrlStruct);
        if (!(interfaceC20076613aDLIZLLL instanceof C1326000kV9) && i > 0) {
            C01VX.LIZ().getPreLoader().preload(CollectionsKt__CollectionsKt.mutableListOf(interfaceC20076613aDLIZLLL), i);
        }
    }

    public final void LJIIIZ(Context context, List<? extends Aweme> list, int i, int i2, int i3, int i4, Function1<? super Aweme, Boolean> valid) {
        boolean z;
        int i5;
        Intrinsics.checkNotNullParameter(valid, "valid");
        if (list == null) {
            return;
        }
        if (!C1259950imc.LJJIIZI && C01A2.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (z) {
            numValueOf = 0;
        }
        Integer numValueOf2 = Integer.valueOf(i3);
        if (z) {
            numValueOf2 = 1;
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i + numValueOf2.intValue(), list.size());
        for (int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i - numValueOf.intValue(), 0); iCoerceAtLeast < iCoerceAtMost; iCoerceAtLeast++) {
            Aweme aweme = list.get(iCoerceAtLeast);
            String aid = aweme.getAid();
            if (aid != null && aid.length() != 0 && valid.invoke(aweme).booleanValue()) {
                C1225960htn<String> c1225960htn = LIZIZ;
                if (c1225960htn.LIZ.get(aweme.getAid()) == null) {
                    c1225960htn.LIZ(aweme.getAid());
                    if (z) {
                        i5 = 1;
                    } else {
                        i5 = i4;
                    }
                    PhotoPreloadAction photoPreloadAction = PhotoPreloadAction.DEFAULT;
                    getClass();
                    LIZLLL(0, i5, aweme, context, photoPreloadAction);
                }
            }
        }
    }
}
