package com.ss.android.ugc.aweme.profile.util;

import X.C10K4;
import X.C1892360zEd;
import X.C2226908hE;
import X.C2227308hI;
import android.net.Uri;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.PreloadType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.ProfileUnLoginPostGuide;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class PostCoverHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(579));

    @JvmStatic
    public static final ImageRequest LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C2226908hE c2226908hELIZJ = LIZJ(aweme);
        if (c2226908hELIZJ != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hELIZJ);
            lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT));
            C1892360zEd c1892360zEdLIZ = lightenImageRequestBuilderLoad.LIZ();
            BaseImageUrlModel baseImageUrlModel = c1892360zEdLIZ.LJJIZ;
            if (baseImageUrlModel != null && !baseImageUrlModel.LIZ()) {
                return ImageRequest.fromUri(Uri.parse((String) ((ArrayList) baseImageUrlModel.LIZ).get(0)));
            }
            return ImageRequest.fromUri(c1892360zEdLIZ.LIZ);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007f A[RETURN] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C2226908hE LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            boolean r0 = r5.isCopyRightLongVideo()
            if (r0 == 0) goto L15
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = X.C1695730u7U.LJIILJJIL(r5)
            boolean r0 = X.C1902270zUc.LIZ(r1)
            if (r0 == 0) goto L15
            X.08hE r0 = X.C2227308hI.LIZ(r1)
            return r0
        L15:
            com.ss.android.ugc.aweme.feed.model.Video r4 = r5.getVideo()
            r3 = 0
            if (r4 == 0) goto L115
            boolean r0 = r4.isCallback()
            if (r0 == 0) goto L115
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r4.getResetCover()
            if (r0 == 0) goto L31
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r4.getResetCover()
            X.08hE r0 = X.C2227308hI.LIZ(r0)
            return r0
        L31:
            boolean r0 = r5.isMeteor()
            if (r0 == 0) goto L44
            android.util.Pair r0 = X.C1902270zUc.LIZIZ(r4)
            java.lang.Object r0 = r0.second
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = (com.ss.android.ugc.aweme.base.model.UrlModel) r0
            X.08hE r0 = X.C2227308hI.LIZ(r0)
            return r0
        L44:
            boolean r0 = r4.isUseStaticCover()
            r1 = 0
            if (r0 != 0) goto Ld5
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            boolean r0 = X.C2262241DZr.LIZ(r0)
            if (r0 == 0) goto Ld5
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.profile.util.PostCoverHelper.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r2 = r0.intValue()
            r0 = 1
            if (r2 == r0) goto Lb8
            r0 = 2
            if (r2 == r0) goto L80
            int r0 = X.C1893800zGx.LIZ
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r4.getDynamicCover()
            boolean r0 = X.C1893800zGx.LIZ(r0)
            if (r0 == 0) goto Ld5
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r4.getDynamicCover()
            X.08hE r2 = X.C2227308hI.LIZ(r0)
        L7d:
            if (r2 == 0) goto Ld5
            return r2
        L80:
            int r0 = X.C1893800zGx.LIZ
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r4.getAnimatedCover()
            boolean r0 = X.C1893800zGx.LIZ(r0)
            if (r0 == 0) goto L9d
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r4.getAnimatedCover()
            X.08hE r2 = X.C2227308hI.LIZ(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.String r0 = "6frames"
            LIZ(r2, r0)
            goto L7d
        L9d:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r4.getDynamicCover()
            boolean r0 = X.C1893800zGx.LIZ(r0)
            if (r0 == 0) goto Ld5
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r4.getDynamicCover()
            X.08hE r2 = X.C2227308hI.LIZ(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.String r0 = "9frames_test"
            LIZ(r2, r0)
            goto L7d
        Lb8:
            int r0 = X.C1893800zGx.LIZ
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r4.getDynamicCover()
            boolean r0 = X.C1893800zGx.LIZ(r0)
            if (r0 == 0) goto Ld5
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r4.getDynamicCover()
            X.08hE r2 = X.C2227308hI.LIZ(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.String r0 = "9frames"
            LIZ(r2, r0)
            goto L7d
        Ld5:
            android.util.Pair r0 = X.C1902270zUc.LIZJ(r4)
            java.lang.Object r0 = r0.second
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = (com.ss.android.ugc.aweme.base.model.UrlModel) r0
            boolean r0 = X.C1902270zUc.LIZ(r0)
            if (r0 != 0) goto Le4
            return r3
        Le4:
            boolean r0 = X.C21316618Nl.LIZ(r1, r5, r1)
            if (r0 != 0) goto Lf7
            android.util.Pair r0 = X.C1902270zUc.LIZJ(r4)
            java.lang.Object r0 = r0.second
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = (com.ss.android.ugc.aweme.base.model.UrlModel) r0
            X.08hE r0 = X.C2227308hI.LIZ(r0)
            return r0
        Lf7:
            boolean r0 = com.ss.android.ugc.aweme.profile.experiment.LandscapeHomepageCoverExperiment.LIZIZ()
            if (r0 == 0) goto L10c
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r4.getHorizonalBlurCover()
            if (r0 == 0) goto L10c
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r4.getHorizonalBlurCover()
            X.08hE r0 = X.C2227308hI.LIZ(r0)
            return r0
        L10c:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r4.getCover()
            X.08hE r0 = X.C2227308hI.LIZ(r0)
            return r0
        L115:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.util.PostCoverHelper.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme):X.08hE");
    }

    @JvmStatic
    public static final void LIZ(C2226908hE c2226908hE, String str) {
        String strRelease;
        if (!c2226908hE.LIZ()) {
            List<String> list = c2226908hE.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(list, "getUrls(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (String str2 : list) {
                Intrinsics.checkNotNull(str2);
                if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "?", false, 2, (Object) null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str2);
                    sb.append("&ilog=");
                    sb.append(str);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str2);
                    sb2.append("?ilog=");
                    sb2.append(str);
                    strRelease = StringBuilderCache.release(sb2);
                }
                arrayList.add(strRelease);
            }
            c2226908hE.LIZIZ = arrayList;
        }
    }

    public static void LIZLLL(FeedItemList feedItemList, int i, int i2) {
        ProfileUnLoginPostGuide unLoginGuide;
        ProfileUnLoginPostGuide unLoginGuide2;
        UrlModel coverUrlModel;
        ImageRequest imageRequestFromUri;
        Intrinsics.checkNotNullParameter(feedItemList, "feedItemList");
        if (i2 <= PreloadType.DEFAULT.getValue()) {
            return;
        }
        if (!AccountProxyService.userService().isLogin() && (unLoginGuide = feedItemList.getUnLoginGuide()) != null && unLoginGuide.getGuideLoginTipExist() && (unLoginGuide2 = feedItemList.getUnLoginGuide()) != null && (coverUrlModel = unLoginGuide2.getCoverUrlModel()) != null && i2 == PreloadType.PRELOAD_DISK.getValue()) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(coverUrlModel));
            lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT));
            C1892360zEd c1892360zEdLIZ = lightenImageRequestBuilderLoad.LIZ();
            BaseImageUrlModel baseImageUrlModel = c1892360zEdLIZ.LJJIZ;
            if (baseImageUrlModel != null && !baseImageUrlModel.LIZ()) {
                imageRequestFromUri = ImageRequest.fromUri(Uri.parse((String) ((ArrayList) baseImageUrlModel.LIZ).get(0)));
            } else {
                imageRequestFromUri = ImageRequest.fromUri(c1892360zEdLIZ.LIZ);
            }
            if (imageRequestFromUri != null) {
                Fresco.getImagePipeline().prefetchToDiskCache(imageRequestFromUri, null);
            }
        }
        List<Aweme> items = feedItemList.getItems();
        if (items != null && items.size() > 0) {
            int iMin = Math.min(items.size(), i);
            for (int i3 = 0; i3 < iMin; i3++) {
                if (i2 == PreloadType.PRELOAD_DISK.getValue()) {
                    Aweme aweme = items.get(i3);
                    Intrinsics.checkNotNullExpressionValue(aweme, "get(...)");
                    ImageRequest imageRequestLIZIZ = LIZIZ(aweme);
                    if (imageRequestLIZIZ != null) {
                        Fresco.getImagePipeline().prefetchToDiskCache(imageRequestLIZIZ, null);
                    }
                } else if (i2 == PreloadType.PRELOAD_BITMAP.getValue()) {
                    Aweme aweme2 = items.get(i3);
                    Intrinsics.checkNotNullExpressionValue(aweme2, "get(...)");
                    ImageRequest imageRequestLIZIZ2 = LIZIZ(aweme2);
                    if (imageRequestLIZIZ2 != null) {
                        Fresco.getImagePipeline().prefetchToBitmapCache(imageRequestLIZIZ2, null);
                    }
                } else if (i2 == PreloadType.DIRECT_LOAD_BITMAP.getValue()) {
                    Aweme aweme3 = items.get(i3);
                    Intrinsics.checkNotNullExpressionValue(aweme3, "get(...)");
                    C2226908hE c2226908hELIZJ = LIZJ(aweme3);
                    if (c2226908hELIZJ != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(c2226908hELIZJ);
                        lightenImageRequestBuilderLoad2.LIZLLL(C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT));
                        lightenImageRequestBuilderLoad2.LIZ();
                        lightenImageRequestBuilderLoad2.loadBitmap();
                    }
                }
            }
        }
    }
}
