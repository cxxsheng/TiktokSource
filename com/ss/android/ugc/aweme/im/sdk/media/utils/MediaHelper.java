package com.ss.android.ugc.aweme.im.sdk.media.utils;

import X.C0M6N;
import X.C1900090zR6;
import X.C555440Ljf;
import X.C560640Ls3;
import Y.ACallableS25S0110000_13;
import Y.ACallableS400S0100000_13;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.util.Log;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp;
import com.ss.android.ugc.aweme.im.abtest.ImMediaDataSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImMediaAlbumExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.input.photo.PhotoPermissionChecker;
import com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes6.dex */
public final class MediaHelper {
    public static final MediaHelper INSTANCE = new MediaHelper();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(331));
    public static int LIZIZ;
    public static int LIZJ;

    public static void LJII() {
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA_PERMISSION;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Media_Choose ");
        PhotoPermissionChecker.newInstance().getClass();
        sb.append(PhotoPermissionChecker.LIZLLL());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public static String LJ(Object obj) {
        String str;
        String str2;
        Pair pairLJFF = LJFF(obj);
        if (pairLJFF != null) {
            str = (String) pairLJFF.getFirst();
            str2 = (String) pairLJFF.getSecond();
        } else {
            str = null;
            str2 = null;
        }
        if (!ImMediaAlbumExperiment.LIZ()) {
            IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA_ALBUM;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ch.kb getAvailableMediaPath !isHitExp ");
            sb.append(str);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return str;
        }
        if (LJI(str2)) {
            return str2;
        }
        return str;
    }

    public static Pair LJFF(Object obj) {
        if (obj instanceof PhotoParam) {
            PhotoParam photoParam = (PhotoParam) obj;
            return new Pair(photoParam.getPath(), photoParam.getRelativePath());
        }
        if (obj instanceof VideoParam) {
            VideoParam videoParam = (VideoParam) obj;
            return new Pair(videoParam.getVideoPath(), videoParam.getRelativePath());
        }
        if (obj instanceof MediaModel) {
            MediaModel mediaModel = (MediaModel) obj;
            return new Pair(mediaModel.getFilePath(), mediaModel.getRelativePath());
        }
        return null;
    }

    public static boolean LJI(String str) {
        boolean z;
        if (ImMediaAlbumExperiment.LIZ() && str != null && StringsKt__StringsJVMKt.startsWith$default(str, "content://", false, 2, null)) {
            z = true;
        } else {
            z = false;
        }
        if (ImAlbumRefactorExp.LIZ()) {
            return z;
        }
        if (z && C1900090zR6.LIZ(str)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZLLL(java.lang.Object r3) {
        /*
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.service.model.PhotoParam
            r1 = 0
            if (r0 == 0) goto L44
            kotlin.Pair r1 = new kotlin.Pair
            com.ss.android.ugc.aweme.im.service.model.PhotoParam r3 = (com.ss.android.ugc.aweme.im.service.model.PhotoParam) r3
            java.lang.String r2 = r3.getPath()
            java.lang.String r0 = r3.getRelativePath()
            r1.<init>(r2, r0)
        L14:
            java.lang.Object r2 = r1.getFirst()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getSecond()
            java.lang.String r1 = (java.lang.String) r1
        L20:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImMediaAlbumExperiment.LIZ()
            if (r0 == 0) goto L2d
            boolean r0 = LJI(r1)
            if (r0 == 0) goto L2d
            r2 = r1
        L2d:
            boolean r0 = X.C1900090zR6.LJIILL(r2)
            if (r0 == 0) goto L43
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "file://"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L43:
            return r2
        L44:
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam
            if (r0 == 0) goto L58
            kotlin.Pair r1 = new kotlin.Pair
            com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam r3 = (com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam) r3
            java.lang.String r2 = r3.getVideoPath()
            java.lang.String r0 = r3.getRelativePath()
            r1.<init>(r2, r0)
            goto L14
        L58:
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.service.model.MediaModel
            if (r0 == 0) goto L83
            com.ss.android.ugc.aweme.im.service.model.MediaModel r3 = (com.ss.android.ugc.aweme.im.service.model.MediaModel) r3
            boolean r0 = r3.isVideo()
            if (r0 != 0) goto L7e
            java.lang.String r0 = r3.getThumbnail()
            if (r0 == 0) goto L70
            int r0 = r0.length()
            if (r0 != 0) goto L7e
        L70:
            java.lang.String r2 = r3.getFilePath()
        L74:
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r0 = r3.getRelativePath()
            r1.<init>(r2, r0)
            goto L14
        L7e:
            java.lang.String r2 = r3.getThumbnail()
            goto L74
        L83:
            r2 = r1
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper.LIZLLL(java.lang.Object):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x03b5 A[PHI: r5
      0x03b5: PHI (r5v16 java.lang.String) = (r5v13 java.lang.String), (r5v1 java.lang.String) binds: [B:55:0x036e, B:40:0x022a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getAvailableUploadPath(java.lang.Object r25, int r26) {
        /*
            Method dump skipped, instructions count: 973
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper.getAvailableUploadPath(java.lang.Object, int):java.lang.String");
    }

    public static void LIZIZ(RemoteImageView view, MediaModel mediaModel, int i, int i2, final C560640Ls3 c560640Ls3) {
        Bitmap.Config config;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        LIZIZ = i;
        LIZJ = i2;
        INSTANCE.getClass();
        final String strLIZLLL = LIZLLL(mediaModel);
        if (Intrinsics.areEqual(view.getTag(R.id.le__res_0x7f0a4da3), strLIZLLL)) {
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.MEDIA_CHOOSE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ch.kb bindImage by fresco availableShowPath ");
        sb.append(strLIZLLL);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (mediaModel.isGif()) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = Bitmap.Config.RGB_565;
        }
        view.setTag(R.id.le__res_0x7f0a4da3, strLIZLLL);
        C555440Ljf c555440Ljf = new C555440Ljf(view);
        c555440Ljf.LIZ.setConfig(config);
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJFF = i;
        frescoLoadParams.LJI = i2;
        frescoLoadParams.LIZLLL = strLIZLLL;
        String str2 = c560640Ls3.LJ;
        if (str2 == null) {
            str2 = "";
        }
        c555440Ljf.LIZ(str2);
        if (ImAlbumRefactorExp.LIZ()) {
            ImMediaDataSetting.LIZIZ();
            Pair<Integer, Integer> pairLIZ = C0M6N.LIZ(mediaModel);
            if (mediaModel.isVideo()) {
                str = "video/";
            } else {
                str = "image/";
            }
            c555440Ljf.LIZ.LJIL = str;
            c555440Ljf.LIZ.LJFF = pairLIZ.getFirst().intValue();
            c555440Ljf.LIZ.LJI = pairLIZ.getSecond().intValue();
        } else {
            FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
            frescoLoadParams2.LJFF = i;
            frescoLoadParams2.LJI = i;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        c555440Ljf.LIZIZ(new BaseControllerListener<ImageInfo>() { // from class: X.0Ls1
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str3, Throwable th) {
                MediaHelper.INSTANCE.getClass();
                MediaHelper.LJII();
                IMModuleTag iMModuleTag2 = IMModuleTag.MEDIA_CHOOSE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ch.kb MediaHelper bindImage path = ");
                sb2.append(strLIZLLL);
                sb2.append(", trace = ");
                sb2.append(Log.getStackTraceString(th));
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str3, Object obj, Animatable animatable) {
                long j;
                super.onFinalImageSet(str3, obj, animatable);
                C560640Ls3 c560640Ls32 = c560640Ls3;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                C560640Ls3 c560640Ls33 = c560640Ls3;
                if (c560640Ls33 != null) {
                    j = c560640Ls33.LIZJ;
                } else {
                    j = 0;
                }
                C560630Ls2.LIZ(c560640Ls32, jCurrentTimeMillis2, j);
            }
        });
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
    }

    public static void LIZJ(MediaHelper mediaHelper, RemoteImageView view, MediaModel mediaModel, int i, int i2, final C560640Ls3 c560640Ls3) {
        Bitmap bitmap;
        final Function2 function2 = null;
        mediaHelper.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        LIZIZ = i;
        LIZJ = i2;
        Object tag = view.getTag(50331648);
        if ((tag instanceof Bitmap) && (bitmap = (Bitmap) tag) != null) {
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
            view.setTag(50331648, null);
        }
        mediaModel.getEdited();
        INSTANCE.getClass();
        final String strLIZLLL = LIZLLL(mediaModel);
        IMModuleTag iMModuleTag = IMModuleTag.MEDIA_CHOOSE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ch.kb bindThumbnail by fresco availableShowPath ");
        sb.append(strLIZLLL);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C555440Ljf c555440Ljf = new C555440Ljf(view);
        c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
        c555440Ljf.LIZ.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0Ls0
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                MediaHelper.INSTANCE.getClass();
                MediaHelper.LJII();
                IMModuleTag iMModuleTag2 = IMModuleTag.MEDIA_CHOOSE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ch.kb MediaHelper bindThumbnail path = ");
                sb2.append(strLIZLLL);
                sb2.append(", trace = ");
                sb2.append(Log.getStackTraceString(th));
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                Function2<Throwable, String, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(th, "by fresco");
                }
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                long j;
                super.onFinalImageSet(str, obj, animatable);
                C560640Ls3 c560640Ls32 = c560640Ls3;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                C560640Ls3 c560640Ls33 = c560640Ls3;
                if (c560640Ls33 != null) {
                    j = c560640Ls33.LIZJ;
                } else {
                    j = 0;
                }
                C560630Ls2.LIZ(c560640Ls32, jCurrentTimeMillis2, j);
            }
        });
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJFF = i;
        frescoLoadParams.LJI = i2;
        c555440Ljf.LIZ("QuickChooseImageViewHolder");
        FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
        frescoLoadParams2.LIZLLL = strLIZLLL;
        ImFrescoHelper.loadFresco(frescoLoadParams2);
    }

    public static void LIZ(MediaHelper mediaHelper, MediaModel mediaModel, boolean z, boolean z2, Function1 function1, int i) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        mediaHelper.getClass();
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        if (mediaModel.isVideo()) {
            if (mediaModel.isResized()) {
                if (function1 != null) {
                    function1.invoke(mediaModel);
                    return;
                }
                return;
            } else {
                if (z) {
                    MediaLegalityCheckHelper.LIZLLL(mediaModel, z2);
                    if (function1 == null) {
                        return;
                    }
                    function1.invoke(mediaModel);
                    return;
                }
                final ALambdaS486S0200000_13 aLambdaS486S0200000_13 = new ALambdaS486S0200000_13(function1, (Function1<? super MediaModel, Unit>) mediaModel, (MediaModel) 101);
                if (!mediaModel.isVideo()) {
                    aLambdaS486S0200000_13.invoke(Boolean.TRUE);
                }
                ImTask.callInBackground("MediaLegalityCheckHelper_ensureVideoSizeInfo", new ACallableS25S0110000_13(mediaModel, z2, 5)).continueWith(new Continuation() { // from class: X.02eF
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        Function1<Boolean, Unit> function12 = aLambdaS486S0200000_13;
                        Object result = task.getResult();
                        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                        function12.invoke(result);
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                return;
            }
        }
        if (mediaModel.isImage()) {
            if (mediaModel.isResized()) {
                if (function1 == null) {
                    return;
                }
                function1.invoke(mediaModel);
                return;
            } else {
                if (z) {
                    MediaLegalityCheckHelper.LIZJ(mediaModel);
                    if (function1 == null) {
                        return;
                    }
                    function1.invoke(mediaModel);
                    return;
                }
                final ALambdaS538S0200000_13 aLambdaS538S0200000_13 = new ALambdaS538S0200000_13(function1, (Function1<? super MediaModel, Unit>) mediaModel, (MediaModel) 45);
                if (!mediaModel.isImage()) {
                    aLambdaS538S0200000_13.invoke();
                }
                ImTask.callInBackground("MediaLegalityCheckHelper_ensureImageSize", new ACallableS400S0100000_13(mediaModel, 18)).continueWith(new Continuation() { // from class: X.02gc
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        aLambdaS538S0200000_13.invoke();
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                return;
            }
        }
        if (function1 == null) {
            return;
        }
        function1.invoke(mediaModel);
    }
}
