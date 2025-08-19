package com.ss.android.ugc.aweme.comment.keyboard.utils;

import X.AbstractC1049720dJX;
import X.AbstractC1053660dPt;
import X.C082000Ch;
import X.C0JX0;
import X.C0QME;
import X.C0QUG;
import X.C1044620dBJ;
import X.C1049780dJd;
import X.C1052020dNF;
import X.C1052230dNa;
import X.C1055130dSG;
import X.C1055690dTA;
import X.C1061330dcG;
import X.C1748690vUu;
import X.C21327918Ru;
import X.C432270GqU;
import X.InterfaceC1049520dJD;
import X.InterfaceC1055600dT1;
import X.InterfaceC1061360dcJ;
import android.content.Context;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.ImagesPreviewConfig;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.ImageEditParams;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.comment.model.ImageSource;
import com.ss.android.ugc.aweme.comment.model.VideoModel;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.experiment.CommentMultiImageCountSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbumDSL;
import com.ss.android.ugc.aweme.services.composer.flow.result.CommentAlbumFlowResult;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS106S1200000_24;
import kotlin.jvm.internal.ALambdaS10S0120000_24;
import kotlin.jvm.internal.ALambdaS1S0011000_38;
import kotlin.jvm.internal.ALambdaS1S0321000_24;
import kotlin.jvm.internal.ALambdaS22S2000000_12;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS71S0201000_20;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ImagesOpenAlbumUtils {
    public static final ImagesOpenAlbumUtils LIZ = new ImagesOpenAlbumUtils();
    public static PublishNoLandingStack LIZIZ;

    public static boolean LIZ(C1055690dTA inputContext) {
        InputFunctionConfig inputFunctionConfig;
        CommentRoot<?> commentRoot;
        String str;
        String str2;
        String str3;
        Aweme awemeLIZIZ;
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Boolean boolValueOf = Boolean.valueOf(inputContext.o);
        if ((!C0QME.LIZ() && !Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) || (((inputFunctionConfig = inputContext.A) != null && inputFunctionConfig.isMultiImageDisabled()) || ((commentRoot = inputContext.d) != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null && C1044620dBJ.LJJJ(awemeLIZIZ)))) {
            return false;
        }
        CommentRoot<?> commentRoot2 = inputContext.d;
        String str4 = null;
        if (commentRoot2 != null) {
            str = commentRoot2.LIZIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "8478")) {
            CommentRoot<?> commentRoot3 = inputContext.d;
            if (commentRoot3 != null) {
                str2 = commentRoot3.LIZIZ;
            } else {
                str2 = null;
            }
            if (!Intrinsics.areEqual(str2, "101")) {
                CommentRoot<?> commentRoot4 = inputContext.d;
                if (commentRoot4 != null) {
                    str3 = commentRoot4.LIZIZ;
                } else {
                    str3 = null;
                }
                if (!Intrinsics.areEqual(str3, "1203")) {
                    CommentRoot<?> commentRoot5 = inputContext.d;
                    if (commentRoot5 != null) {
                        str4 = commentRoot5.LIZIZ;
                    }
                    if (!Intrinsics.areEqual(str4, "1501")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void LJIIIIZZ(C1061330dcG param) {
        final boolean z;
        Context context;
        final boolean z2;
        CommentRoot<?> commentRootLJIIJJI;
        Intrinsics.checkNotNullParameter(param, "param");
        final InterfaceC1061360dcJ interfaceC1061360dcJ = param.LIZ;
        final InputFunctionConfig inputFunctionConfig = param.LIZIZ;
        final String str = param.LIZJ;
        InterfaceC1055600dT1 interfaceC1055600dT1 = param.LIZLLL;
        final CommentColorMode commentColorMode = param.LJ;
        if (param.LJFF && inputFunctionConfig != null && inputFunctionConfig.isImageLivePhotoEnable()) {
            z = true;
        } else {
            z = false;
        }
        if (interfaceC1061360dcJ != null && (context = interfaceC1061360dcJ.getContext()) != null) {
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            asyncServiceAsyncSpi.withDialog(context);
            asyncServiceAsyncSpi.execute(new ALambdaS497S0200000_24(context, interfaceC1055600dT1, 48));
            if (!C1049780dJd.LIZ() || (commentRootLJIIJJI = interfaceC1061360dcJ.LJIIJJI()) == null || !C1052020dNF.LJIILJJIL(commentRootLJIIJJI) || (inputFunctionConfig != null && inputFunctionConfig.isUploadVideoDisabled())) {
                z2 = false;
            } else {
                z2 = true;
            }
            Hive.INSTANCE.loadService(IExternalService.class).addOnSuccess(new C432270GqU(context, CreationDslKt.creation(new Function1<Creation, Unit>() { // from class: com.ss.android.ugc.aweme.comment.keyboard.utils.ImagesOpenAlbumUtils$openAlbumWithCameraComposer$creation$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Creation creation) {
                    Creation creation2 = creation;
                    Intrinsics.checkNotNullParameter(creation2, "$this$creation");
                    creation2.setAlbum(CreationDslKt.album(AFLambdaS371S0000000_16.get$arr$(79)));
                    creation2.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS10S0120000_24(z2, z, commentColorMode, 2)));
                    creation2.setFlowConfig(CreationDslKt.flowConfig(new ALambdaS22S2000000_12("comment_ui_tag_single", "comment_flow_control_single", 4)));
                    creation2.setBizData(CreationDslKt.bizData(new ImagesOpenAlbumUtils$getBizData$1("cmt_upload", str, interfaceC1061360dcJ, z, inputFunctionConfig)));
                    return Unit.INSTANCE;
                }
            }))).LIZJ();
        }
    }

    public static void LJII(C1061330dcG param) {
        final boolean z;
        boolean z2;
        String str;
        final boolean z3;
        int i;
        int iLIZ;
        AbstractC1049720dJX abstractC1049720dJX;
        C1055690dTA c1055690dTA;
        InterfaceC1049520dJD interfaceC1049520dJD;
        C1055130dSG c1055130dSGYd;
        CommentInputParam commentInputParam;
        BravoInputConfig bravoInputConfig;
        ImagesPreviewConfig imagesPreviewConfig;
        C1055690dTA c1055690dTA2;
        InputContent inputContentLJI;
        List<ImageModel> list;
        CommentRoot<?> commentRootLJIIJJI;
        AbstractC1049720dJX abstractC1049720dJX2;
        AbstractC1049720dJX abstractC1049720dJX3;
        Intrinsics.checkNotNullParameter(param, "param");
        final InterfaceC1061360dcJ cmtContext = param.LIZ;
        final InputFunctionConfig inputFunctionConfig = param.LIZIZ;
        final String str2 = param.LIZJ;
        InterfaceC1055600dT1 callback = param.LIZLLL;
        final CommentColorMode commentColorMode = param.LJ;
        if (param.LJFF && inputFunctionConfig != null && inputFunctionConfig.isImageLivePhotoEnable()) {
            z = true;
        } else {
            z = false;
        }
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if ((cmtContext instanceof C1055690dTA) && (abstractC1049720dJX3 = (AbstractC1049720dJX) cmtContext) != null && abstractC1049720dJX3.o) {
            z2 = true;
        } else {
            z2 = false;
        }
        final String str3 = "cmt_evaluation_image";
        if (z2) {
            str = "cmt_evaluation_image";
        } else {
            str = "cmt_upload";
        }
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(cmtContext.getContext());
        asyncServiceAsyncSpi.execute(new ALambdaS106S1200000_24(cmtContext, str, callback, 0));
        Context context = cmtContext.getContext();
        if (context == null) {
            return;
        }
        if (!C1049780dJd.LIZ() || (commentRootLJIIJJI = cmtContext.LJIIJJI()) == null || !C1052020dNF.LJIILJJIL(commentRootLJIIJJI) || ((inputFunctionConfig != null && inputFunctionConfig.isUploadVideoDisabled()) || ((cmtContext instanceof C1055690dTA) && (abstractC1049720dJX2 = (AbstractC1049720dJX) cmtContext) != null && abstractC1049720dJX2.o))) {
            z3 = false;
        } else {
            z3 = true;
        }
        final ArrayList arrayList = new ArrayList();
        boolean z4 = cmtContext instanceof C1055690dTA;
        if (z4 && (c1055690dTA2 = (C1055690dTA) cmtContext) != null && (inputContentLJI = c1055690dTA2.LJI()) != null && (list = inputContentLJI.LJFF) != null) {
            i = 0;
            for (ImageModel imageModel : list) {
                if (!imageModel.isEdited()) {
                    String fileLocalUriPath = imageModel.getFileLocalUriPath();
                    if (fileLocalUriPath == null) {
                        fileLocalUriPath = "";
                    }
                    arrayList.add(fileLocalUriPath);
                }
                if (imageModel.getSources() == ImageSource.CAMERA || imageModel.getSources() == ImageSource.SCREENSHOT || imageModel.isEdited()) {
                    i++;
                }
            }
        } else {
            i = 0;
        }
        if (z4 && (c1055690dTA = (C1055690dTA) cmtContext) != null && (interfaceC1049520dJD = c1055690dTA.B) != null && (c1055130dSGYd = interfaceC1049520dJD.yd()) != null && (commentInputParam = c1055130dSGYd.h) != null && (bravoInputConfig = commentInputParam.LJIIJ) != null && (imagesPreviewConfig = bravoInputConfig.getImagesPreviewConfig()) != null) {
            iLIZ = imagesPreviewConfig.getMaxCount();
        } else {
            iLIZ = CommentMultiImageCountSetting.LIZ();
        }
        final int iMin = Math.min(iLIZ, CommentMultiImageCountSetting.LIZ()) - i;
        if (!z4 || (abstractC1049720dJX = (AbstractC1049720dJX) cmtContext) == null || !abstractC1049720dJX.o) {
            str3 = "cmt_upload";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openAlbumComposer preselectedPathsCnt=");
        sb.append(arrayList.size());
        sb.append(", notInAlbumImageCnt=");
        sb.append(i);
        sb.append(", maxCnt=");
        sb.append(iMin);
        C1052230dNa.LIZJ(StringBuilderCache.release(sb));
        Hive.INSTANCE.loadService(IExternalService.class).addOnSuccess(new C432270GqU(context, CreationDslKt.creation(new Function1<Creation, Unit>() { // from class: com.ss.android.ugc.aweme.comment.keyboard.utils.ImagesOpenAlbumUtils$openAlbumComposer$creation$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Creation creation) {
                Creation creation2 = creation;
                Intrinsics.checkNotNullParameter(creation2, "$this$creation");
                creation2.setAlbum(CreationDslKt.album(new ALambdaS900S0100000_16((ArrayList) arrayList, (ArrayList<C0QUG>) 230)));
                creation2.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS1S0321000_24(z3, z, iMin, arrayList, inputFunctionConfig, commentColorMode, 1)));
                creation2.setFlowConfig(CreationDslKt.flowConfig(new ALambdaS22S2000000_12("CommentFlowControlUIAlbum", "CommentFlowControlNextService", 4)));
                creation2.setBizData(CreationDslKt.bizData(new ImagesOpenAlbumUtils$getBizData$1(str3, str2, cmtContext, z, inputFunctionConfig)));
                return Unit.INSTANCE;
            }
        }))).LIZJ();
    }

    public static VideoModel LJI(InputContent inputContent, MediaModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        String fileLocalUriPath = model.getFileLocalUriPath();
        if (fileLocalUriPath == null) {
            return null;
        }
        VideoModel videoModel = new VideoModel();
        videoModel.setUrlList(CollectionsKt__CollectionsKt.arrayListOf(C1044620dBJ.LJFF(fileLocalUriPath)));
        videoModel.setCoverPath(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().getMediaCover(model));
        videoModel.setDuration(model.getDuration());
        if (inputContent != null) {
            InputContent.LJI(inputContent, null, null, videoModel, null, null, null, 123);
        }
        return videoModel;
    }

    public final ImageModel LIZJ(AbstractC1053660dPt abstractC1053660dPt, C0JX0 c0jx0, ImageSource imageSource, String str) {
        boolean z;
        String strLJ = C21327918Ru.LJ();
        File file = new File(strLJ);
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str.hashCode());
        sb.append('_');
        sb.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(".jpg");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(".mp4");
        String strRelease3 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strLJ);
        sb4.append(strRelease3);
        String absolutePath = new File(StringBuilderCache.release(sb4)).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(strLJ);
        sb5.append(strRelease2);
        String absolutePath2 = new File(StringBuilderCache.release(sb5)).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        LivePhotoExportModel livePhotoExportModelDecodeLivePhoto = c0jx0.decodeLivePhoto(str, absolutePath, absolutePath2, true);
        if (livePhotoExportModelDecodeLivePhoto != null) {
            MediaModel imageModel = livePhotoExportModelDecodeLivePhoto.getImageModel();
            if (C082000Ch.LIZ == 1) {
                z = true;
            } else {
                z = false;
            }
            ImageModel imageModelLIZIZ = LIZIZ(this, abstractC1053660dPt, imageModel, imageSource, !z, null, null, 48);
            imageModelLIZIZ.setFileLocalUriPath(str);
            MediaModel videoModel = livePhotoExportModelDecodeLivePhoto.getVideoModel();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("convertLiveToUrlModel: liveUrl=");
            sb6.append(videoModel.getFileLocalUriPath());
            sb6.append(", duration=");
            sb6.append(videoModel.getDuration());
            C1052230dNa.LIZJ(StringBuilderCache.release(sb6));
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsKt.arrayListOf(videoModel.getFileLocalUriPath()));
            imageModelLIZIZ.setLiveVideo(urlModel);
            imageModelLIZIZ.setLiveProgress(0);
            imageModelLIZIZ.setLiveDuration(Long.valueOf(livePhotoExportModelDecodeLivePhoto.getVideoModel().getDuration()));
            imageModelLIZIZ.setLiveOriginContentUrl(str);
            C21327918Ru.LIZIZ = true;
            return imageModelLIZIZ;
        }
        return null;
    }

    public static void LIZLLL(PageAlbumDSL pageAlbumDSL, boolean z, Boolean bool, int i, boolean z2) {
        Intrinsics.checkNotNullParameter(pageAlbumDSL, "<this>");
        pageAlbumDSL.basic(new ALambdaS1S0011000_38(i, z, 0));
        if (z2) {
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool2) && IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().isDeviceSupportLivePhoto(bool2)) {
                pageAlbumDSL.feature(AFLambdaS382S0000000_24.get$arr$(44));
            }
        }
    }

    public final ImageModel LJ(AbstractC1053660dPt cmtContext, InputContent inputContent, MediaModel model, ImageSource imageSource, CommentAlbumFlowResult commentAlbumFlowResult) {
        String liveVideoPath;
        String functions;
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(imageSource, "imageSource");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleImageResult: localUriPath: ");
        sb.append(model.getFileLocalUriPath());
        sb.append(", w/h=");
        sb.append(model.getWidth());
        sb.append('/');
        sb.append(model.getHeight());
        C1052230dNa.LIZJ(StringBuilderCache.release(sb));
        String fileLocalUriPath = model.getFileLocalUriPath();
        String shootPicCmt = null;
        if (fileLocalUriPath == null) {
            return null;
        }
        if (FileAdapterUtils.LJIIZILJ(fileLocalUriPath, true)) {
            DuxToast.showText(cmtContext.getContext(), R.string.__res_0x7f1109c9);
            return null;
        }
        if (commentAlbumFlowResult != null) {
            liveVideoPath = commentAlbumFlowResult.getLiveVideoPath();
        } else {
            liveVideoPath = null;
        }
        ImageModel imageModelLIZIZ = LIZIZ(this, cmtContext, model, imageSource, false, liveVideoPath, null, 40);
        if (commentAlbumFlowResult != null) {
            functions = commentAlbumFlowResult.getFunctions();
        } else {
            functions = null;
        }
        imageModelLIZIZ.setEditParams(new ImageEditParams(false, false, false, false, functions));
        if (commentAlbumFlowResult != null) {
            shootPicCmt = commentAlbumFlowResult.getShootPicCmt();
        }
        imageModelLIZIZ.setShootPicCmt(shootPicCmt);
        if (inputContent != null) {
            InputContent.LJI(inputContent, null, CollectionsKt__CollectionsKt.mutableListOf(imageModelLIZIZ), null, null, null, null, 125);
        }
        return imageModelLIZIZ;
    }

    public static List LJFF(AbstractC1053660dPt cmtContext, InputContent inputContent, List mediaModelList, ImageSource imageSource, CommentAlbumFlowResult commentAlbumFlowResult, Function2 function2) {
        List<ImageModel> list;
        List<ImageModel> list2;
        List<ImageModel> list3;
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(mediaModelList, "mediaModelList");
        Intrinsics.checkNotNullParameter(imageSource, "imageSource");
        ArrayList arrayList = new ArrayList();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Iterator it = mediaModelList.iterator();
        int i = 0;
        boolean z = false;
        while (true) {
            String liveVideoPath = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            MediaModel mediaModel = (MediaModel) next;
            if (FileAdapterUtils.LJIIZILJ(mediaModel.getFileLocalUriPath(), true)) {
                z = true;
            } else if (mediaModel.getFileLocalUriPath() != null) {
                ImagesOpenAlbumUtils imagesOpenAlbumUtils = LIZ;
                if (commentAlbumFlowResult != null) {
                    liveVideoPath = commentAlbumFlowResult.getLiveVideoPath();
                }
                arrayList.add(LIZIZ(imagesOpenAlbumUtils, cmtContext, mediaModel, imageSource, false, liveVideoPath, new ALambdaS71S0201000_20(countDownLatch, (CountDownLatch) function2, (Function2<? super Integer, ? super ImageModel, Unit>) i, 0), 8));
            }
            i = i2;
        }
        if (z) {
            DuxToast.showText(cmtContext.getContext(), R.string.__res_0x7f1109c9);
        }
        if (imageSource == ImageSource.CAMERA) {
            if (inputContent != null) {
                list2 = inputContent.LJFF;
            } else {
                list2 = null;
            }
            if (C1748690vUu.LIZIZ(list2)) {
                if (inputContent != null && (list3 = inputContent.LJFF) != null) {
                    list3.addAll(arrayList);
                }
                countDownLatch.countDown();
                if (inputContent == null) {
                    return null;
                }
                return inputContent.LJFF;
            }
        }
        if (imageSource == ImageSource.PICTURE) {
            if (inputContent != null) {
                list = inputContent.LJFF;
            } else {
                list = null;
            }
            if (C1748690vUu.LIZIZ(list)) {
                if (inputContent != null) {
                    List<ImageModel> list4 = inputContent.LJFF;
                    if (list4 != null) {
                        CollectionsKt__MutableCollectionsKt.removeAll((List) list4, (Function1) AFLambdaS382S0000000_24.get$arr$(45));
                    }
                    List<ImageModel> list5 = inputContent.LJFF;
                    if (list5 != null) {
                        list5.addAll(0, arrayList);
                    }
                }
                countDownLatch.countDown();
                if (inputContent == null) {
                    return null;
                }
                return inputContent.LJFF;
            }
        }
        if (inputContent != null) {
            InputContent.LJI(inputContent, null, arrayList, null, null, null, null, 125);
        }
        countDownLatch.countDown();
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.comment.model.ImageModel LIZIZ(com.ss.android.ugc.aweme.comment.keyboard.utils.ImagesOpenAlbumUtils r11, final X.AbstractC1053660dPt r12, com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r13, final com.ss.android.ugc.aweme.comment.model.ImageSource r14, boolean r15, java.lang.String r16, kotlin.jvm.functions.Function1 r17, int r18) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.utils.ImagesOpenAlbumUtils.LIZIZ(com.ss.android.ugc.aweme.comment.keyboard.utils.ImagesOpenAlbumUtils, X.0dPt, com.ss.android.ugc.aweme.mediachoose.helper.MediaModel, com.ss.android.ugc.aweme.comment.model.ImageSource, boolean, java.lang.String, kotlin.jvm.functions.Function1, int):com.ss.android.ugc.aweme.comment.model.ImageModel");
    }
}
