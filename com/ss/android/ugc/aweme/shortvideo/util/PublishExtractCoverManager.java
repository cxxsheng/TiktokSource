package com.ss.android.ugc.aweme.shortvideo.util;

import X.C0GHI;
import X.C0LAF;
import X.C0S7X;
import X.C1766520vxf;
import X.C1G59;
import X.C2268221DjV;
import X.C512230JwA;
import X.C750710TQc;
import X.C755610Tdk;
import X.C755660Tdp;
import X.C758310Ti6;
import X.C772280UBb;
import X.InterfaceC755650Tdo;
import Y.AConsumerS105S0100000_18;
import Y.AFunctionS451S0100000_18;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEImageTemplateEffectUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.PublishExtractCoverManager;
import com.ss.android.ugc.aweme.shortvideo.vechoosecover.crop.ChooseCoverVideoPlayerController;
import com.ss.android.ugc.aweme.shortvideo.widget.VEVideoPublishPreviewSurfaceView;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S2110100_17;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public final class PublishExtractCoverManager {
    public static volatile C755610Tdk LIZ;
    public static final C755660Tdp LIZIZ = new C755660Tdp();

    public static abstract class LoadCoverError extends Error {

        public static final class CanvasPhotoCoverCopyError extends LoadCoverError {
            public static final CanvasPhotoCoverCopyError INSTANCE = new CanvasPhotoCoverCopyError();

            public CanvasPhotoCoverCopyError() {
                super("Canvas封面复制失败", null);
            }
        }

        public static final class CoverSrcPathNotValidError extends LoadCoverError {
            public static final CoverSrcPathNotValidError INSTANCE = new CoverSrcPathNotValidError();

            public CoverSrcPathNotValidError() {
                super("封面源路径异常", null);
            }
        }

        public static final class CoverTargetPathNotValidError extends LoadCoverError {
            public static final CoverTargetPathNotValidError INSTANCE = new CoverTargetPathNotValidError();

            public CoverTargetPathNotValidError() {
                super("封面目标路径生成异常", null);
            }
        }

        public static final class MultiVideoCoverExtractError extends LoadCoverError {
            public static final MultiVideoCoverExtractError INSTANCE = new MultiVideoCoverExtractError();

            public MultiVideoCoverExtractError() {
                super("多段视频封面抽取失败", null);
            }
        }

        public static final class MultiVideoCoverSaveError extends LoadCoverError {
            public static final MultiVideoCoverSaveError INSTANCE = new MultiVideoCoverSaveError();

            public MultiVideoCoverSaveError() {
                super("多段视频封面保存失败", null);
            }
        }

        public static final class NewCoverEditCoverLoadError extends LoadCoverError {
            public static final NewCoverEditCoverLoadError INSTANCE = new NewCoverEditCoverLoadError();

            public NewCoverEditCoverLoadError() {
                super("新封面编辑页封面加载失败", null);
            }
        }

        public static final class PreLoadContextNullError extends LoadCoverError {
            public static final PreLoadContextNullError INSTANCE = new PreLoadContextNullError();

            public PreLoadContextNullError() {
                super("加载预合成context为null", null);
            }
        }

        public static final class PreLoadCoverPathEmptyError extends LoadCoverError {
            public static final PreLoadCoverPathEmptyError INSTANCE = new PreLoadCoverPathEmptyError();

            public PreLoadCoverPathEmptyError() {
                super("加载预合成路径为空", null);
            }
        }

        public static final class VECompileContextNullError extends LoadCoverError {
            public static final VECompileContextNullError INSTANCE = new VECompileContextNullError();

            public VECompileContextNullError() {
                super("VE合成context为null", null);
            }
        }

        public static final class VECompileFailedError extends LoadCoverError {
            public static final VECompileFailedError INSTANCE = new VECompileFailedError();

            public VECompileFailedError() {
                super("VE合成失败", null);
            }
        }

        public LoadCoverError(String str, DefaultConstructorMarker defaultConstructorMarker) {
            super(str);
        }
    }

    public static void LIZJ(String str) {
        ToolsLogUtil.i(C0GHI.LIZIZ, "PublishExtractCoverManager", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r2) {
        /*
            java.lang.String r0 = "editModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.ss.ugc.aweme.creative.NleCoverEditDraftModel r1 = r2.getNleCoverEditDraftModel()
            java.lang.String r0 = "getNleCoverEditDraftModel(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = X.C758310Ti6.LIZ(r1)
            if (r0 != 0) goto L64
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r2.getEditContextModel()
            java.lang.Boolean r1 = r0.isPublishExtractCoverNeedUsVe()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L64
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.publish.SkipExtractCoverPreLoadSwitch.LIZIZ
            java.lang.Object r0 = r1.getValue()
            com.ss.android.ugc.aweme.publish.PublishPagePreLoadCoverConfig r0 = (com.ss.android.ugc.aweme.publish.PublishPagePreLoadCoverConfig) r0
            boolean r0 = r0.getPreLoadSingleCanvas()
            if (r0 == 0) goto L46
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt.LJLIL(r2)
            if (r0 == 0) goto L46
            kotlin.jvm.internal.ALambdaS902S0100000_18 r1 = new kotlin.jvm.internal.ALambdaS902S0100000_18
            r0 = 390(0x186, float:5.47E-43)
            r1.<init>(r2, r0)
            X.0Tdk r0 = LIZLLL(r2, r1)
        L43:
            com.ss.android.ugc.aweme.shortvideo.util.PublishExtractCoverManager.LIZ = r0
            return
        L46:
            java.lang.Object r0 = r1.getValue()
            com.ss.android.ugc.aweme.publish.PublishPagePreLoadCoverConfig r0 = (com.ss.android.ugc.aweme.publish.PublishPagePreLoadCoverConfig) r0
            boolean r0 = r0.getPreLoadMultiVideo()
            if (r0 == 0) goto L64
            boolean r0 = r2.isMultiVideoEditNoPhoto()
            if (r0 == 0) goto L64
            kotlin.jvm.internal.ALambdaS902S0100000_18 r1 = new kotlin.jvm.internal.ALambdaS902S0100000_18
            r0 = 391(0x187, float:5.48E-43)
            r1.<init>(r2, r0)
            X.0Tdk r0 = LIZLLL(r2, r1)
            goto L43
        L64:
            r0 = 0
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.util.PublishExtractCoverManager.LJ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):void");
    }

    public static C755610Tdk LIZLLL(final VideoPublishEditModel videoPublishEditModel, Function1 function1) {
        LIZJ("preLoadCover");
        String creationId = videoPublishEditModel.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        C755610Tdk c755610Tdk = new C755610Tdk(creationId);
        Single.create(new SingleOnSubscribe() { // from class: X.0Gka
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<String> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                videoPublishEditModel.getEditContextModel().getCreationId();
                it.onSuccess(C0R9P.LIZ());
            }
        }).flatMap(new AFunctionS451S0100000_18(new ALambdaS893S0100000_9(function1, 583), 7)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(c755610Tdk, 392), 34), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(c755610Tdk, 393), 34));
        return c755610Tdk;
    }

    public static String LIZ(VideoPublishEditModel videoPublishEditModel, boolean z) {
        String coverImagePath;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.pub43", "gcovpat", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (videoPublishEditModel.isMvThemeVideoType()) {
            if (z && TextUtils.isEmpty(videoPublishEditModel.mvCreateVideoData.videoCoverImgPath)) {
                videoPublishEditModel.mvCreateVideoData.videoCoverImgPath = C2268221DjV.LIZ().LJLJL().LIZJ().LIZJ(videoPublishEditModel.getEditContextModel().getCreationId());
            }
            coverImagePath = videoPublishEditModel.mvCreateVideoData.videoCoverImgPath;
        } else if (videoPublishEditModel.isMultiVideoEditWithPhoto()) {
            if (z && TextUtils.isEmpty(videoPublishEditModel.multiEditVideoRecordData.coverImagePath)) {
                MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = videoPublishEditModel.multiEditVideoRecordData;
                String str = C0S7X.LIZ;
                videoPublishEditModel.getEditContextModel().getCreationId();
                multiEditVideoStatusRecordData.coverImagePath = C0S7X.LIZLLL();
            }
            coverImagePath = videoPublishEditModel.multiEditVideoRecordData.coverImagePath;
        } else if (videoPublishEditModel.isVideoImageMixFastImport()) {
            if (z && TextUtils.isEmpty(videoPublishEditModel.getVideoImageMixFastImportData().getCoverPath())) {
                videoPublishEditModel.getVideoImageMixFastImportData().setCoverPath(C2268221DjV.LIZ().LJLJL().LIZJ().LIZJ(videoPublishEditModel.getEditContextModel().getCreationId()));
            }
            coverImagePath = videoPublishEditModel.getVideoImageMixFastImportData().getCoverPath();
            if (coverImagePath == null) {
                coverImagePath = "";
            }
        } else {
            if (z) {
                videoPublishEditModel.generateVideoCoverPath(videoPublishEditModel.getEditContextModel().getCreationId());
            }
            coverImagePath = videoPublishEditModel.getPublishModel().getCoverImagePath();
            if (coverImagePath == null) {
                coverImagePath = "";
            }
        }
        if (!TextUtils.isEmpty(coverImagePath)) {
            Intrinsics.checkNotNull(coverImagePath);
            Context applicationContext = C2268221DjV.LIZIZ().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            if (!C0LAF.LIZLLL(applicationContext, coverImagePath)) {
                C1G59.LJII(C0GHI.LIZIZ, "cover_path_error", "PublishExtractCoverManager_".concat(coverImagePath));
            }
        }
        if (coverImagePath == null) {
            return "";
        }
        return coverImagePath;
    }

    public static void LIZIZ(FragmentActivity fragmentActivity, final VideoPublishEditModel editModel, final C750710TQc callback) {
        final int i;
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!editModel.getEditContextModel().isSkipEditExtractCover()) {
            return;
        }
        C755660Tdp c755660Tdp = LIZIZ;
        synchronized (c755660Tdp) {
            int i2 = c755660Tdp.LIZ;
            if (i2 >= 10000) {
                c755660Tdp.LIZ = -10000;
            } else {
                c755660Tdp.LIZ = i2 + 1;
            }
            i = c755660Tdp.LIZ;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        final long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC755650Tdo interfaceC755650Tdo = new InterfaceC755650Tdo() { // from class: X.0Tdh
            @Override // X.InterfaceC755650Tdo
            public final void LIZ(String path) {
                boolean z;
                Intrinsics.checkNotNullParameter(path, "path");
                C755660Tdp c755660Tdp2 = PublishExtractCoverManager.LIZIZ;
                int i3 = i;
                synchronized (c755660Tdp2) {
                    if (c755660Tdp2.LIZ == i3) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (!z) {
                    PublishExtractCoverManager.LIZJ("Token not match");
                    return;
                }
                callback.LIZ(path);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(objectRef.element);
                sb.append("-load-success(");
                sb.append(jCurrentTimeMillis2);
                sb.append(')');
                PublishExtractCoverManager.LIZJ(StringBuilderCache.release(sb));
                CreativeMonitorExperiment.LJII("publish_page_extract_cover", new ALambdaS1S2110100_17(true, objectRef.element, jCurrentTimeMillis2, (String) null, editModel, 1));
            }

            @Override // X.InterfaceC755650Tdo
            public final void LIZIZ(Throwable error) {
                boolean z;
                Intrinsics.checkNotNullParameter(error, "error");
                C755660Tdp c755660Tdp2 = PublishExtractCoverManager.LIZIZ;
                int i3 = i;
                synchronized (c755660Tdp2) {
                    if (c755660Tdp2.LIZ == i3) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (!z) {
                    PublishExtractCoverManager.LIZJ("Token not match");
                    return;
                }
                callback.LIZIZ(error);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load-fail$(");
                sb.append(error.getMessage());
                sb.append(')');
                PublishExtractCoverManager.LIZJ(StringBuilderCache.release(sb));
                CreativeMonitorExperiment.LJII("publish_page_extract_cover", new ALambdaS1S2110100_17(false, objectRef.element, System.currentTimeMillis() - jCurrentTimeMillis, error.getMessage(), editModel, 1));
            }
        };
        C755610Tdk c755610Tdk = LIZ;
        if (c755610Tdk != null && TextUtils.equals(c755610Tdk.LIZ, editModel.getEditContextModel().getCreationId()) && System.currentTimeMillis() <= c755610Tdk.LIZJ) {
            objectRef.element = "pre_loaded";
            C755610Tdk c755610Tdk2 = LIZ;
            if (c755610Tdk2 != null) {
                LIZJ("loadCoverByPreLoad");
                if (fragmentActivity == null) {
                    interfaceC755650Tdo.LIZIZ(LoadCoverError.PreLoadContextNullError.INSTANCE);
                } else {
                    ALambdaS491S0200000_18 aLambdaS491S0200000_18 = new ALambdaS491S0200000_18(interfaceC755650Tdo, editModel, 98);
                    if (c755610Tdk2.LIZIZ.getValue() == null) {
                        c755610Tdk2.LIZIZ.observe(fragmentActivity, new C512230JwA(new ALambdaS885S0100000_1(aLambdaS491S0200000_18, (Function1<? super Boolean, Unit>) 274)));
                    } else {
                        String value = c755610Tdk2.LIZIZ.getValue();
                        if (value == null) {
                            value = "";
                        }
                        aLambdaS491S0200000_18.invoke(value);
                    }
                }
            }
            LIZ = null;
            return;
        }
        NleCoverEditDraftModel nleCoverEditDraftModel = editModel.getNleCoverEditDraftModel();
        Intrinsics.checkNotNullExpressionValue(nleCoverEditDraftModel, "getNleCoverEditDraftModel(...)");
        if (C758310Ti6.LIZ(nleCoverEditDraftModel)) {
            objectRef.element = "new_cover_edit";
            LIZJ("loadNewCoverEditCover");
            editModel.setVideoCoverPath(editModel.getNleCoverEditDraftModel().getEditCoverPath());
            String videoCoverPath = editModel.getVideoCoverPath();
            if (videoCoverPath != null && videoCoverPath.length() > 0) {
                interfaceC755650Tdo.LIZ(videoCoverPath);
                return;
            } else {
                interfaceC755650Tdo.LIZIZ(LoadCoverError.NewCoverEditCoverLoadError.INSTANCE);
                return;
            }
        }
        if (Intrinsics.areEqual(editModel.getEditContextModel().isPublishExtractCoverNeedUsVe(), Boolean.TRUE)) {
            objectRef.element = "ve_compile";
            LIZJ("loadVeCompileCover");
            if (fragmentActivity == null) {
                interfaceC755650Tdo.LIZIZ(LoadCoverError.VECompileContextNullError.INSTANCE);
                return;
            }
            ChooseCoverVideoPlayerController chooseCoverVideoPlayerController = new ChooseCoverVideoPlayerController(ChooseCoverVideoPlayerController.InitFrom.COVER_GENERATOR);
            chooseCoverVideoPlayerController.LJ(fragmentActivity, fragmentActivity, editModel);
            chooseCoverVideoPlayerController.LJIIIZ().LIZJ(fragmentActivity, fragmentActivity, new VEVideoPublishPreviewSurfaceView(fragmentActivity));
            SlideImageTemplateModel slideImageTemplateModel = editModel.getSlideImageTemplateModel();
            if (slideImageTemplateModel != null && slideImageTemplateModel.getUseImageTemplate()) {
                C1766520vxf.LIZ.LIZ();
                NLEImageTemplateEffectUtil.LIZ(C772280UBb.LIZLLL);
            }
            chooseCoverVideoPlayerController.LJIIJ = new ALambdaS291S0300000_17(editModel, chooseCoverVideoPlayerController, interfaceC755650Tdo, 5);
            return;
        }
        if (VideoPublishEditModelExtKt.LJLIL(editModel)) {
            objectRef.element = "canvas_photo";
            Single.create(new SingleOnSubscribe() { // from class: X.0Tdj
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<String> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    PublishExtractCoverManager.LIZJ("createSingleCanvasPhotoCoverTask");
                    String strLIZ = PublishExtractCoverManager.LIZ(editModel, true);
                    if (TextUtils.isEmpty(strLIZ)) {
                        it.onError(PublishExtractCoverManager.LoadCoverError.CoverTargetPathNotValidError.INSTANCE);
                    } else {
                        editModel.grootStickerModel.setCurCoverPath(strLIZ);
                        it.onSuccess(strLIZ);
                    }
                }
            }).flatMap(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(editModel, 387), 7)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(interfaceC755650Tdo, 388), 34), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(interfaceC755650Tdo, 389), 34));
        } else {
            if (!editModel.isMultiVideoEditNoPhoto()) {
                return;
            }
            objectRef.element = "multi_video";
            Single.create(new SingleOnSubscribe() { // from class: X.0Tdi
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<String> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    PublishExtractCoverManager.LIZJ("createMultiVideoCoverTask");
                    String strLIZ = PublishExtractCoverManager.LIZ(editModel, true);
                    if (TextUtils.isEmpty(strLIZ)) {
                        it.onError(PublishExtractCoverManager.LoadCoverError.CoverTargetPathNotValidError.INSTANCE);
                    } else {
                        editModel.grootStickerModel.setCurCoverPath(strLIZ);
                        it.onSuccess(strLIZ);
                    }
                }
            }).flatMap(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(editModel, 384), 7)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(interfaceC755650Tdo, 385), 34), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(interfaceC755650Tdo, 386), 34));
        }
    }
}
