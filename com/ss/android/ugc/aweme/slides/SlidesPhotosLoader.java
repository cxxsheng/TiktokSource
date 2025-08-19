package com.ss.android.ugc.aweme.slides;

import X.C1225960htn;
import X.C1660490tCe;
import X.C3113012m;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.horizon.utils.HorizonPhotoUrlSelector;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes28.dex */
public final class SlidesPhotosLoader {
    public static final C1225960htn<String> LIZ = new C1225960htn<>(50);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(781));

    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2226908hE LIZ(com.ss.ugc.aweme.ImageUrlStruct r5) {
        /*
            if (r5 == 0) goto L56
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.slides.SlidesPhotosLoader.LIZIZ
            java.lang.Object r2 = r0.getValue()
            com.ss.android.ugc.aweme.services.video.IAVPublishService r2 = (com.ss.android.ugc.aweme.services.video.IAVPublishService) r2
            java.lang.String r1 = "slides/slides_photos_loader"
            java.lang.String r0 = r5.uri
            java.lang.String r2 = r2.getLocalImagePath(r1, r0, r5)
            if (r2 == 0) goto L53
            int r0 = r2.length()
            r4 = 1
            r3 = 0
            if (r0 <= 0) goto L53
            r0 = 1
            if (r0 == 0) goto L53
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "file://"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r2 == 0) goto L53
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
            if (r1 != 0) goto L45
        L53:
            java.util.List<java.lang.String> r1 = r5.urlList
            goto L45
        L56:
            X.08hE r2 = new X.08hE
            java.lang.String r1 = ""
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r2.<init>(r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.slides.SlidesPhotosLoader.LIZ(com.ss.ugc.aweme.ImageUrlStruct):X.08hE");
    }

    public static void LIZLLL(Context context, ImageUrlStruct imageUrlStruct) {
        List<String> list;
        if (imageUrlStruct == null) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(LIZ(imageUrlStruct));
        lightenImageRequestBuilderLoad.with(context);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.callerId("slides_pre");
        lightenImageRequestBuilderLoad.LJJJJJL = C3113012m.LIZ;
        lightenImageRequestBuilderLoad.LIZ();
        BaseImageUrlModel baseImageUrlModel = lightenImageRequestBuilderLoad.LJJJI;
        if (baseImageUrlModel != null && (list = baseImageUrlModel.LIZ) != null) {
            CollectionsKt___CollectionsKt.getOrNull(list, 0);
        }
        lightenImageRequestBuilderLoad.loadBitmap();
    }

    public static boolean LIZIZ(Context context, ImageUrlStruct imageUrlStruct) {
        String str;
        List<String> list;
        Intrinsics.checkNotNullParameter(context, "context");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(LIZ(imageUrlStruct));
        lightenImageRequestBuilderLoad.with(context);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.LIZ();
        BaseImageUrlModel baseImageUrlModel = lightenImageRequestBuilderLoad.LJJJI;
        boolean zHasKey = false;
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sli.sli39", "isimdow3", "java/lang/NullPointerException", ProfileManager.VERSION);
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
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        if (function1 != null) {
            Intrinsics.checkNotNull(lightenImageRequestBuilderLoad);
            function1.invoke(lightenImageRequestBuilderLoad);
        }
        lightenImageRequestBuilderLoad.callerId("slides");
        lightenImageRequestBuilderLoad.into(imageView);
        lightenImageRequestBuilderLoad.display(null);
    }

    public static void LJ(int i, int i2, Aweme aweme, Context context) {
        int size;
        ImageUrlStruct imageUrlStruct;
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
        while (i < iCoerceAtMost) {
            if (listLJFF != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(listLJFF, i)) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadInRange ");
                if (aweme != null && (author = aweme.getAuthor()) != null) {
                    nickname = author.getNickname();
                } else {
                    nickname = null;
                }
                sb.append(nickname);
                sb.append(" position:");
                sb.append(i);
                sb.append(" isImageClip:");
                sb.append(C1660490tCe.LJIIIIZZ(imageUrlStruct));
                StringBuilderCache.release(sb);
                if (C1660490tCe.LJIIIIZZ(imageUrlStruct) && !LIZIZ(context, imageUrlStruct)) {
                    LIZLLL(context, imageUrlStruct);
                }
            }
            i++;
        }
    }
}
