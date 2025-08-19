package com.ss.android.ugc.aweme.draft.model;

import X.C0GFS;
import X.C0QW5;
import X.C0SKL;
import X.C0TO9;
import X.C0TSD;
import X.C1FEY;
import X.C1G59;
import X.C2268221DjV;
import X.C420520GUd;
import X.C426340Ggv;
import X.C676810QZw;
import X.C701330RWe;
import X.C701970RYq;
import X.C730780Sen;
import X.C750150TNy;
import X.C751320TSl;
import X.C751490TTc;
import X.C751650TTs;
import X.InterfaceC751350TSo;
import Y.ACallableS113S0200000_18;
import Y.AConsumerS97S0100000_9;
import Y.AFunctionS451S0100000_18;
import Y.AOSubscribeS32S1000000_9;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.draft.DraftFileChecker;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.effect.EffectListModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvNetFileBean;
import com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.services.effect.IEffectService;
import com.ss.android.ugc.aweme.setting.EnableDebugDraftFailed;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoImageMixFastImportData;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.staticimage.StaticImageVideoContext;
import com.ss.android.ugc.aweme.sticker.SavePhotoStickerInfo;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.CutSameModel;
import com.ss.ugc.aweme.creative.EditVideoSegmentData;
import com.ss.ugc.aweme.creative.ImportModel;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS19S1101000_17;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class AwemeDraftExtension {
    public static final boolean LJIJ(int i) {
        return i == 1056 || i == 1053 || i == 1052;
    }

    public static final EditPreviewInfo LJIIIZ(AwemeDraft awemeDraft) {
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        return LJIIJ(awemeDraft, true);
    }

    public static final boolean LJIILL(AwemeDraft awemeDraft) {
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordDataLJLJI;
        ArrayList<TimeSpeedModelExtension> arrayList;
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        C750150TNy c750150TNyLJJJJI = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI == null || (multiEditVideoStatusRecordDataLJLJI = c750150TNyLJJJJI.LJLJI()) == null || (arrayList = multiEditVideoStatusRecordDataLJLJI.originalSegments) == null || !C701330RWe.LJIILLIIL(arrayList)) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIZILJ(AwemeDraft awemeDraft) {
        AwemeDraftModel awemeDraftModelLJJIJ;
        if (awemeDraft == null || (awemeDraftModelLJJIJ = awemeDraft.LJJIJ()) == null || awemeDraftModelLJJIJ.getLivePhotoDraftModel() == null) {
            return false;
        }
        return true;
    }

    public static final boolean LJIJI(AwemeDraft awemeDraft) {
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        if (!LJIIL(awemeDraft).isEmpty()) {
            return true;
        }
        return false;
    }

    public static final String LJIJJ(AwemeDraft awemeDraft) {
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1FEY.LIZJ);
        sb.append(DigestUtils.md5Hex(LJIILIIL(awemeDraft)));
        return StringBuilderCache.release(sb);
    }

    public static final String LIZ(AwemeDraft awemeDraft) {
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        EditPreviewInfo editPreviewInfoLJIIIZ = LJIIIZ(awemeDraft);
        if (editPreviewInfoLJIIIZ != null) {
            StringBuilder sb = new StringBuilder();
            Iterator<T> it = editPreviewInfoLJIIIZ.getVideoList().iterator();
            while (it.hasNext()) {
                sb.append(((EditVideoSegment) it.next()).getVideoPath());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return "";
    }

    public static final CutSameEditData LJII(AwemeDraft awemeDraft) {
        CutSameModel cutsame;
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        AwemeDraftModel awemeDraftModelLJJIJ = awemeDraft.LJJIJ();
        if (awemeDraftModelLJJIJ != null && (cutsame = awemeDraftModelLJJIJ.getCutsame()) != null) {
            return LJJIII(cutsame);
        }
        C750150TNy c750150TNyLJJJJI = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI != null) {
            return c750150TNyLJJJJI.LJJIIJ();
        }
        return null;
    }

    public static final boolean LJIILLIIL(AwemeDraft awemeDraft) {
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        if (awemeDraft.LJJIJ() != null) {
            ImportModel importModel = awemeDraft.LJJIJ().getImport();
            if (importModel != null && importModel.getFrom() == 0) {
                return true;
            }
            return false;
        }
        C750150TNy c750150TNyLJJJJI = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI != null && c750150TNyLJJJJI.LJJL() == 0) {
            return true;
        }
        return false;
    }

    public static final Bitmap LIZJ(Bitmap bitmap) {
        int iRoundToInt;
        if (bitmap == null) {
            return null;
        }
        if (bitmap.getByteCount() >= 8294400 && (iRoundToInt = MathKt__MathJVMKt.roundToInt(Math.ceil(Math.ceil(bitmap.getByteCount() / 8294400) / 2.0f))) > 1) {
            try {
                float f = iRoundToInt;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, MathKt__MathJVMKt.roundToInt(bitmap.getWidth() / f), MathKt__MathJVMKt.roundToInt(bitmap.getHeight() / f), true);
                Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dr.mo.awe40", "com3ifnee1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return bitmap;
    }

    public static final List<String> LJIIIIZZ(AwemeDraft awemeDraft) {
        List<StickerItemModel> list;
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        if (awemeDraft.LLJILLL()) {
            ArrayList arrayList = new ArrayList();
            if (awemeDraft.LJJLIIIIJ() instanceof InfiniProjectData) {
                InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
                Intrinsics.checkNotNull(infiniProjectDraftDataLJJLIIIIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData");
                Iterator<T> it = ((InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ).getPackData().iterator();
                while (it.hasNext()) {
                    InfoStickerModel infoStickerModel = ((InfiniPackData) it.next()).getStickerData().getInfoStickerModel();
                    if (infoStickerModel != null && (list = infoStickerModel.stickers) != null) {
                        for (StickerItemModel stickerItemModel : list) {
                            if (stickerItemModel.isUseNewTextTemplate) {
                                String stickerId = stickerItemModel.stickerId;
                                Intrinsics.checkNotNullExpressionValue(stickerId, "stickerId");
                                arrayList.add(stickerId);
                            }
                        }
                    }
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final List<EditVideoSegment> LJIIJJI(AwemeDraft awemeDraft) {
        List<DraftVideoSegment> listLLJLLL;
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        C750150TNy c750150TNyLJJJJI = awemeDraft.LJJJJI();
        ArrayList arrayList = null;
        if (c750150TNyLJJJJI != null && c750150TNyLJJJJI.LLFII() != null) {
            C750150TNy c750150TNyLJJJJI2 = awemeDraft.LJJJJI();
            if (c750150TNyLJJJJI2 == null) {
                return null;
            }
            return c750150TNyLJJJJI2.LLFII();
        }
        C750150TNy c750150TNyLJJJJI3 = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI3 != null && (listLLJLLL = c750150TNyLJJJJI3.LLJLLL()) != null && !listLLJLLL.isEmpty()) {
            arrayList = new ArrayList();
            Iterator<DraftVideoSegment> it = listLLJLLL.iterator();
            while (it.hasNext()) {
                arrayList.add(EditPageModelExtension.LJII(it.next()));
            }
            awemeDraft.LLLLLLLLLL(arrayList);
        }
        return arrayList;
    }

    public static final List<String> LJIIL(AwemeDraft awemeDraft) {
        List<StickerItemModel> list;
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        if (awemeDraft.LLJILLL()) {
            ArrayList arrayList = new ArrayList();
            if (awemeDraft.LJJLIIIIJ() instanceof InfiniProjectData) {
                InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
                Intrinsics.checkNotNull(infiniProjectDraftDataLJJLIIIIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData");
                Iterator<T> it = ((InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ).getPackData().iterator();
                while (it.hasNext()) {
                    InfoStickerModel infoStickerModel = ((InfiniPackData) it.next()).getStickerData().getInfoStickerModel();
                    if (infoStickerModel != null && (list = infoStickerModel.stickers) != null) {
                        for (StickerItemModel stickerItemModel : list) {
                            if (stickerItemModel.isTextTemplateSticker() && !stickerItemModel.inPixelTemplate && !stickerItemModel.isUseNewTextTemplate) {
                                String stickerId = stickerItemModel.stickerId;
                                Intrinsics.checkNotNullExpressionValue(stickerId, "stickerId");
                                arrayList.add(stickerId);
                            }
                        }
                    }
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJIILIIL(com.ss.android.ugc.aweme.draft.model.AwemeDraft r3) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData r0 = r3.LJJLJLI()
            if (r0 == 0) goto L61
            com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData r0 = r0.curMultiEditVideoRecordData
            if (r0 == 0) goto L61
            com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData r0 = r3.LJJLJLI()
            com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData r0 = r0.curMultiEditVideoRecordData
            java.lang.String r2 = r0.concatVideo
            java.lang.String r0 = "concatVideo"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L61
        L22:
            boolean r0 = r3.LLJILJIL()
            if (r0 == 0) goto L41
            java.lang.String r0 = r3.LJJIII()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L3d
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r0 = r0.toString()
            r3.LLL(r0)
        L3d:
            java.lang.String r2 = r3.LJJIII()
        L41:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[getUniqueName]: creation id = "
            r1.append(r0)
            java.lang.String r0 = r3.LJJIII()
            r1.append(r0)
            java.lang.String r0 = "   uniqueName = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.draft.DraftMonitorLog.LIZIZ(r0)
            return r2
        L61:
            com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo r0 = LJIIIZ(r3)
            if (r0 == 0) goto L78
            java.util.List r1 = r0.getVideoList()
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment r0 = (com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment) r0
            java.lang.String r2 = r0.getVideoPath()
            if (r2 != 0) goto L22
        L78:
            java.lang.String r2 = ""
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension.LJIILIIL(com.ss.android.ugc.aweme.draft.model.AwemeDraft):java.lang.String");
    }

    public static final boolean LJIILJJIL(AwemeDraft awemeDraft) {
        List<ImageEditBean> imageAlbumItems;
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        if (awemeDraft.LJJL() != null && (imageAlbumItems = awemeDraft.LJJL().getImageAlbumItems()) != null && !imageAlbumItems.isEmpty()) {
            List<ImageEditBean> imageAlbumItems2 = awemeDraft.LJJL().getImageAlbumItems();
            if (!(imageAlbumItems2 instanceof Collection) || !imageAlbumItems2.isEmpty()) {
                Iterator<T> it = imageAlbumItems2.iterator();
                while (it.hasNext()) {
                    if (((ImageEditBean) it.next()).getImageTemplateInfo() != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final EditVideoSegment LJJIIJ(EditVideoSegmentData editVideoSegmentData) {
        VideoFileInfo videoFileInfo;
        VideoCutInfo videoCutInfo = null;
        if (editVideoSegmentData.getVideoFileInfo() == null) {
            if (editVideoSegmentData.getVideoFileInfo() == null) {
                VEUtils.VEVideoFileInfo videoFileInfo2 = VEUtils.getVideoFileInfo(editVideoSegmentData.getVideoPath());
                if (videoFileInfo2 == null) {
                    return null;
                }
                int i = videoFileInfo2.width;
                int i2 = videoFileInfo2.height;
                long j = videoFileInfo2.duration;
                int i3 = videoFileInfo2.fps;
                videoFileInfo = new VideoFileInfo(i, i2, j, i3, videoFileInfo2.bitrate, videoFileInfo2.codec, -1, -1, i3, false, 0, 0);
            } else {
                videoFileInfo = editVideoSegmentData.getVideoFileInfo();
                if (videoFileInfo == null) {
                    return null;
                }
            }
        } else {
            videoFileInfo = null;
        }
        String videoPath = editVideoSegmentData.getVideoPath();
        String audioPath = editVideoSegmentData.getAudioPath();
        VideoFileInfo videoFileInfo3 = editVideoSegmentData.getVideoFileInfo();
        if (videoFileInfo3 == null) {
            Intrinsics.checkNotNull(videoFileInfo);
            videoFileInfo3 = videoFileInfo;
        }
        EditVideoSegment editVideoSegment = new EditVideoSegment(videoPath, audioPath, videoFileInfo3);
        com.ss.ugc.aweme.common.VideoCutInfo videoCutInfo2 = editVideoSegmentData.getVideoCutInfo();
        if (videoCutInfo2 != null) {
            videoCutInfo = new VideoCutInfo(videoCutInfo2.getStart(), videoCutInfo2.getEnd(), videoCutInfo2.getSpeed(), videoCutInfo2.getRotate());
        }
        editVideoSegment.setVideoCutInfo(videoCutInfo);
        return editVideoSegment;
    }

    public static final CutSameEditData LJJIII(CutSameModel cutSameModel) {
        List mutableList;
        boolean zBooleanValue;
        long jLongValue;
        int iIntValue;
        long jLongValue2;
        Intrinsics.checkNotNullParameter(cutSameModel, "<this>");
        Iterator<T> it = cutSameModel.getSrcVideoDataList().iterator();
        int iIntValue2 = 0;
        boolean z = false;
        while (it.hasNext()) {
            if (LJJIIJ((EditVideoSegmentData) it.next()) == null) {
                z = true;
            }
        }
        String concatFilePath = cutSameModel.getConcatFilePath();
        String conactWorkspaceId = cutSameModel.getConactWorkspaceId();
        List<String> editTexts = cutSameModel.getEditTexts();
        List<String> originTextlist = cutSameModel.getOriginTextlist();
        String cutSameId = cutSameModel.getCutSameId();
        String musicId = cutSameModel.getMusicId();
        if (!cutSameModel.getSrcVideoDataList().isEmpty() && !z) {
            List<EditVideoSegmentData> srcVideoDataList = cutSameModel.getSrcVideoDataList();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(srcVideoDataList, 10));
            Iterator<T> it2 = srcVideoDataList.iterator();
            while (it2.hasNext()) {
                EditVideoSegment editVideoSegmentLJJIIJ = LJJIIJ((EditVideoSegmentData) it2.next());
                Intrinsics.checkNotNull(editVideoSegmentLJJIIJ);
                arrayList.add(editVideoSegmentLJJIIJ);
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        } else {
            mutableList = null;
        }
        boolean zIsH5 = cutSameModel.isH5();
        Boolean boolIsMusicBeatTemplate = cutSameModel.isMusicBeatTemplate();
        if (boolIsMusicBeatTemplate != null) {
            zBooleanValue = boolIsMusicBeatTemplate.booleanValue();
        } else {
            zBooleanValue = false;
        }
        String musicBeatTemplateSyncType = cutSameModel.getMusicBeatTemplateSyncType();
        Long musicBeatTemplateSyncDuration = cutSameModel.getMusicBeatTemplateSyncDuration();
        if (musicBeatTemplateSyncDuration != null) {
            jLongValue = musicBeatTemplateSyncDuration.longValue();
        } else {
            jLongValue = 0;
        }
        Integer musicBeatTemplateMaterialCnt = cutSameModel.getMusicBeatTemplateMaterialCnt();
        if (musicBeatTemplateMaterialCnt != null) {
            iIntValue = musicBeatTemplateMaterialCnt.intValue();
        } else {
            iIntValue = 0;
        }
        Integer musicBeatTemplateMaterialUse = cutSameModel.getMusicBeatTemplateMaterialUse();
        if (musicBeatTemplateMaterialUse != null) {
            iIntValue2 = musicBeatTemplateMaterialUse.intValue();
        }
        Long musicBeatTemplateDurationUse = cutSameModel.getMusicBeatTemplateDurationUse();
        if (musicBeatTemplateDurationUse != null) {
            jLongValue2 = musicBeatTemplateDurationUse.longValue();
        } else {
            jLongValue2 = 0;
        }
        return new CutSameEditData(concatFilePath, conactWorkspaceId, originTextlist, editTexts, cutSameId, musicId, mutableList, zIsH5, null, null, zBooleanValue, musicBeatTemplateSyncType, jLongValue, iIntValue, iIntValue2, jLongValue2, false, cutSameModel.getCutSameLokiId());
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.ugc.aweme.creative.CutSameModel LIZLLL(com.ss.android.ugc.aweme.draft.model.CutSameEditData r25) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension.LIZLLL(com.ss.android.ugc.aweme.draft.model.CutSameEditData):com.ss.ugc.aweme.creative.CutSameModel");
    }

    public static final FilteredHashSet LIZIZ(AwemeDraft awemeDraft) {
        List<String> capturedPhotoPaths;
        EffectTextModel effectTextModel;
        StickerItemModel textSticker;
        String str;
        InfiniProjectData infiniProjectData;
        String str2;
        List<StickerItemModel> listEmptyList;
        List<StickerItemModel> list;
        String str3;
        String coverPath;
        List listFilterNotNull;
        List listFilterNotNull2;
        List listFilterNotNull3;
        ArrayList<EffectPointModel> arrayListLIZ;
        List listFilterNotNull4;
        String urlKey;
        UrlModel urlModel;
        String strLJIIL;
        String filterFolder;
        String strLJJIJLIJ;
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        FilteredHashSet filteredHashSet = new FilteredHashSet((AwemeDraftExtension$cleanerWhiteSet$1) new Function1<String, Boolean>() { // from class: com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension$cleanerWhiteSet$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(String str4) {
                String path = str4;
                Intrinsics.checkNotNullParameter(path, "path");
                return Boolean.valueOf(!StringsKt__StringsKt.isBlank(path));
            }
        });
        filteredHashSet.add(C751650TTs.LIZ(awemeDraft));
        C750150TNy c750150TNyLJJJJI = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI != null && (strLJJIJLIJ = c750150TNyLJJJJI.LJJIJLIJ()) != null) {
            filteredHashSet.add(strLJJIJLIJ);
        }
        if (awemeDraft.LJJJJJL() != 0 && (filterFolder = AVServiceImpl.LIZ().getFilterService().getFilter(awemeDraft.LJJJJJL()).getFilterFolder()) != null) {
            filteredHashSet.add(filterFolder);
        }
        String strLJJJJZ = awemeDraft.LJJJJZ();
        if (strLJJJJZ != null) {
            filteredHashSet.add(strLJJJJZ);
        }
        C0TO9 c0to9LJJIJL = awemeDraft.LJJIJL();
        if (c0to9LJJIJL != null && (strLJIIL = c0to9LJJIJL.LJIIL()) != null) {
            filteredHashSet.add(strLJIIL);
        }
        String strLJJZZI = awemeDraft.LJJZZI();
        if (strLJJZZI != null && strLJJZZI.length() > 0) {
            filteredHashSet.add(strLJJZZI);
        }
        String strLJJZZI2 = awemeDraft.LJJZZI();
        if (strLJJZZI2 != null && strLJJZZI2.length() > 0 && StringsKt__StringsJVMKt.startsWith$default(strLJJZZI2, "http", false, 2, null)) {
            C730780Sen c730780Sen = C730780Sen.LIZ;
            AVMusic aVMusicLJJZ = awemeDraft.LJJZ();
            if (aVMusicLJJZ != null && (urlModel = aVMusicLJJZ.playUrl) != null) {
                urlKey = urlModel.getUrlKey();
            } else {
                urlKey = null;
            }
            String strLJFF = c730780Sen.LJFF(strLJJZZI2, urlKey);
            if (strLJFF != null && !StringsKt__StringsKt.isBlank(strLJFF)) {
                filteredHashSet.add(strLJFF);
            }
        }
        EffectListModel effectListModelLJJJI = awemeDraft.LJJJI();
        if (effectListModelLJJJI != null && (arrayListLIZ = effectListModelLJJJI.LIZ()) != null && (listFilterNotNull4 = CollectionsKt___CollectionsKt.filterNotNull(arrayListLIZ)) != null) {
            Iterator it = listFilterNotNull4.iterator();
            while (it.hasNext()) {
                String resDir = ((EffectPointModel) it.next()).getResDir();
                if (resDir != null) {
                    filteredHashSet.add(resDir);
                }
            }
        }
        String strLLIILII = awemeDraft.LLIILII();
        if (strLLIILII != null) {
            filteredHashSet.add(strLLIILII);
        }
        MvCreateVideoData mvCreateVideoDataLJLI = awemeDraft.LJLI();
        if (mvCreateVideoDataLJLI != null) {
            ArrayList<String> arrayList = mvCreateVideoDataLJLI.selectMediaList;
            if (arrayList != null && (listFilterNotNull3 = CollectionsKt___CollectionsKt.filterNotNull(arrayList)) != null) {
                Iterator it2 = listFilterNotNull3.iterator();
                while (it2.hasNext()) {
                    filteredHashSet.add(it2.next());
                }
            }
            ArrayList<String> arrayList2 = mvCreateVideoDataLJLI.localAlgorithmMaterials;
            if (arrayList2 != null && (listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(arrayList2)) != null) {
                Iterator it3 = listFilterNotNull2.iterator();
                while (it3.hasNext()) {
                    filteredHashSet.add(it3.next());
                }
            }
            String str4 = mvCreateVideoDataLJLI.videoCoverImgPath;
            if (str4 != null) {
                filteredHashSet.add(str4);
            }
            String str5 = mvCreateVideoDataLJLI.mvResUnzipPath;
            if (str5 != null) {
                filteredHashSet.add(str5);
            }
            ArrayList<MvNetFileBean> arrayList3 = mvCreateVideoDataLJLI.newMaskFileData;
            if (arrayList3 != null) {
                Iterator<MvNetFileBean> it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    filteredHashSet.add(it4.next().getFilePath());
                }
            }
            ArrayList<MvSourceItemInfo> arrayList4 = mvCreateVideoDataLJLI.sourceItemList;
            if (arrayList4 != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList4)) != null) {
                Iterator it5 = listFilterNotNull.iterator();
                while (it5.hasNext()) {
                    filteredHashSet.add(((MvSourceItemInfo) it5.next()).getSource());
                }
            }
        }
        VideoImageMixFastImportData videoImageMixFastImportDataLLIILZL = awemeDraft.LLIILZL();
        if (videoImageMixFastImportDataLLIILZL != null && (coverPath = videoImageMixFastImportDataLLIILZL.getCoverPath()) != null) {
            filteredHashSet.add(coverPath);
        }
        HashSet hashSet = new HashSet();
        EditPreviewInfo editPreviewInfoLJIIJ = LJIIJ(awemeDraft, false);
        if (editPreviewInfoLJIIJ != null) {
            String draftDir = editPreviewInfoLJIIJ.getDraftDir();
            if (draftDir.length() > 0) {
                hashSet.add(draftDir);
            }
            for (EditVideoSegment editVideoSegment : editPreviewInfoLJIIJ.getVideoList()) {
                String videoPath = editVideoSegment.getVideoPath();
                if (videoPath.length() > 0) {
                    hashSet.add(videoPath);
                    String strMd5Hex = DigestUtils.md5Hex(videoPath);
                    if (strMd5Hex != null && strMd5Hex.length() == 0) {
                        hashSet.add(strMd5Hex);
                    }
                }
                String audioPath = editVideoSegment.getAudioPath();
                if (audioPath != null && audioPath.length() != 0) {
                    hashSet.add(audioPath);
                }
            }
            String[] reverseVideoArray = editPreviewInfoLJIIJ.getReverseVideoArray();
            if (reverseVideoArray != null) {
                for (String str6 : reverseVideoArray) {
                    if (str6.length() > 0) {
                        hashSet.add(str6);
                    }
                }
            }
            String[] reverseAudioArray = editPreviewInfoLJIIJ.getReverseAudioArray();
            if (reverseAudioArray != null) {
                for (String str7 : reverseAudioArray) {
                    if (str7.length() > 0) {
                        hashSet.add(str7);
                    }
                }
            }
            String[] tempVideoArray = editPreviewInfoLJIIJ.getTempVideoArray();
            if (tempVideoArray != null) {
                for (String str8 : tempVideoArray) {
                    if (str8.length() > 0) {
                        hashSet.add(str8);
                    }
                }
            }
        }
        filteredHashSet.addAll(hashSet);
        InfoStickerModel infoStickerModelLJJLIIIJ = awemeDraft.LJJLIIIJ();
        if (infoStickerModelLJJLIIIJ != null && (list = infoStickerModelLJJLIIIJ.stickers) != null) {
            for (StickerItemModel stickerItemModel : list) {
                if (stickerItemModel != null && (str3 = stickerItemModel.path) != null && str3.length() > 0) {
                    filteredHashSet.add(str3);
                }
            }
        }
        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
        if ((infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) != null) {
            List<InfiniPackData> packData = infiniProjectData.getPackData();
            ArrayList arrayList5 = new ArrayList();
            Iterator<T> it6 = packData.iterator();
            while (it6.hasNext()) {
                InfoStickerModel infoStickerModel = ((InfiniPackData) it6.next()).getStickerData().getInfoStickerModel();
                if (infoStickerModel == null || (listEmptyList = infoStickerModel.stickers) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList5, listEmptyList);
            }
            Iterator it7 = arrayList5.iterator();
            while (it7.hasNext()) {
                StickerItemModel stickerItemModel2 = (StickerItemModel) it7.next();
                if (stickerItemModel2 != null && (str2 = stickerItemModel2.path) != null && str2.length() > 0) {
                    filteredHashSet.add(str2);
                }
            }
        }
        CoverPublishModel coverPublishModelLJJII = awemeDraft.LJJII();
        if (coverPublishModelLJJII != null && (effectTextModel = coverPublishModelLJJII.getEffectTextModel()) != null && (textSticker = effectTextModel.getTextSticker()) != null && (str = textSticker.path) != null && str.length() > 0) {
            filteredHashSet.add(str);
        }
        String str9 = C420520GUd.LIZ;
        List<TimeSpeedModelExtension> listLIZ = C420520GUd.LIZ(awemeDraft);
        if (listLIZ != null) {
            for (TimeSpeedModelExtension timeSpeedModelExtension : listLIZ) {
                SavePhotoStickerInfo savePhotoStickerInfo = timeSpeedModelExtension.getSavePhotoStickerInfo();
                if (savePhotoStickerInfo != null) {
                    capturedPhotoPaths = savePhotoStickerInfo.getCapturedPhotoPaths();
                } else {
                    capturedPhotoPaths = null;
                }
                if (!C676810QZw.LIZ(capturedPhotoPaths)) {
                    String str10 = C420520GUd.LIZ;
                    String strLJJIII = awemeDraft.LJJIII();
                    String stickerId = timeSpeedModelExtension.getStickerId();
                    Intrinsics.checkNotNullExpressionValue(stickerId, "getStickerId(...)");
                    String strLIZIZ = C420520GUd.LIZIZ(strLJJIII, stickerId);
                    if (!TextUtils.isEmpty(strLIZIZ)) {
                        filteredHashSet.add(strLIZIZ);
                    }
                }
            }
        }
        return filteredHashSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJI(com.ss.android.ugc.aweme.draft.model.AwemeDraft r7) {
        /*
            Method dump skipped, instructions count: 654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension.LJI(com.ss.android.ugc.aweme.draft.model.AwemeDraft):java.lang.String");
    }

    public static Observable LJIL(AwemeDraft awemeDraft, String str) {
        Observable observableCreate = Observable.create(new AOSubscribeS32S1000000_9(str, 1));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Observable observableFlatMap = observableCreate.flatMap(new AFunctionS451S0100000_18(new ALambdaS19S1101000_17(str, -1, awemeDraft, 1), 1));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }

    public static final void LJJ(AwemeDraft awemeDraft, InterfaceC751350TSo interfaceC751350TSo) {
        Observable.create(new AwemeDraftExtension$loadInfiniCover$1(awemeDraft)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS902S0100000_18(interfaceC751350TSo, 15), 15), new AConsumerS97S0100000_9((Function1) new ALambdaS902S0100000_18(interfaceC751350TSo, 16), 15));
    }

    public static final String LJ(String str, VEUtils.Resolution resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        if (str == null) {
            return null;
        }
        if (StringsKt__StringsJVMKt.endsWith$default(str, ".rgba", false, 2, null)) {
            String strReplace$default = StringsKt__StringsJVMKt.replace$default(str, ".rgba", ".jpg", false, 4, (Object) null);
            int iConvertRGBAToIMG = VEUtils.ConvertRGBAToIMG(str, strReplace$default, resolution, VEUtils.ImgType.Img_jpeg);
            if (iConvertRGBAToIMG != 0) {
                C0GFS c0gfs = C0GFS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadThumbCoverV2 failed, reason: live photo convert result is ");
                sb.append(iConvertRGBAToIMG);
                sb.append(" , oldFilePath:");
                sb.append(str);
                sb.append(" , newFilePath:");
                sb.append(strReplace$default);
                sb.append(" , resolution:");
                sb.append(resolution);
                C1G59.LJI(c0gfs, StringBuilderCache.release(sb));
            } else {
                return strReplace$default;
            }
        }
        return str;
    }

    public static final Bitmap LJIJJLI(int i, String str) {
        if (str == null) {
            return null;
        }
        if (i == -1) {
            return LIZJ(FileAdapterUtils.LIZLLL(str, null));
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        FileAdapterUtils.LIZLLL(str, options);
        options.inJustDecodeBounds = false;
        options.inSampleSize = options.outWidth / i;
        Bitmap bitmapLIZLLL = FileAdapterUtils.LIZLLL(str, options);
        if (bitmapLIZLLL == null) {
            return null;
        }
        C0QW5 c0qw5LIZLLL = FileMetaInfoQueryManager.LIZLLL(14, str, false);
        int i2 = options.outWidth;
        if (i == i2) {
            return LIZJ(bitmapLIZLLL);
        }
        float f = (options.outHeight * 1.0f) / i2;
        float f2 = i;
        int i3 = (int) (f * f2);
        float f3 = c0qw5LIZLLL.LJ;
        Matrix matrix = new Matrix();
        int width = bitmapLIZLLL.getWidth();
        int height = bitmapLIZLLL.getHeight();
        if (width != i || height != i3) {
            matrix.setScale(f2 / width, i3 / height);
        }
        matrix.setRotate(f3);
        return LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapLIZLLL, 0, 0, width, height, matrix, true));
    }

    public static final void LJJII(final AwemeDraft awemeDraft, final IEffectService.OnVideoCoverCallback onVideoCoverCallback) {
        EditPreviewInfo editPreviewInfoLJIIIZ = LJIIIZ(awemeDraft);
        if (editPreviewInfoLJIIIZ == null) {
            onVideoCoverCallback.onGetVideoCoverFailed(-2);
            return;
        }
        ArrayList arrayList = new ArrayList();
        EffectListModel effectListModelLJJJI = awemeDraft.LJJJI();
        if (effectListModelLJJJI != null) {
            ArrayList<EffectPointModel> arrayListLIZ = effectListModelLJJJI.LIZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLIZ, "getEffectPointModels(...)");
            arrayList.addAll(arrayListLIZ);
        }
        boolean zEquals = TextUtils.equals(String.valueOf(awemeDraft.LJJJ()), ProfileManager.VERSION);
        Intrinsics.checkNotNull(AVServiceImpl.LIZ().getFilterService().getFilter(awemeDraft.LJJJJJL()).getFilterFolder());
        if (awemeDraft.LJJJJLI() != -1.0f) {
            awemeDraft.LJJJJLI();
        }
        C751490TTc.LIZ((int) (awemeDraft.LJJIIJ() * 1000), zEquals, editPreviewInfoLJIIIZ, null, new IEffectService.OnVideoCoverCallback() { // from class: X.0TST
            @Override // com.ss.android.ugc.aweme.services.effect.IEffectService.OnVideoCoverCallback
            public final void onGetVideoCoverSuccess(Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                CoverPublishModel coverPublishModelLJJII = awemeDraft.LJJII();
                if (coverPublishModelLJJII != null) {
                    bitmap = coverPublishModelLJJII.getEffectTextModel().mergeCoverText(bitmap);
                }
                Task.call(new ACallableS113S0200000_18(bitmap, onVideoCoverCallback, 0), Task.UI_THREAD_EXECUTOR);
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x003b A[PHI: r1
              0x003b: PHI (r1v3 java.lang.String) = (r1v2 java.lang.String), (r1v9 java.lang.String) binds: [B:17:0x0039, B:11:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.ss.android.ugc.aweme.services.effect.IEffectService.OnVideoCoverCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onGetVideoCoverFailed(final int r5) throws java.lang.Throwable {
                /*
                    r4 = this;
                    com.ss.android.ugc.aweme.draft.model.AwemeDraft r2 = r1
                    com.ss.android.ugc.aweme.services.effect.IEffectService$OnVideoCoverCallback r3 = r2
                    X.0GFS r1 = X.C0GFS.LIZIZ
                    java.lang.String r0 = "loadThumbCoverV2 failed. loadThumbCoverBySource()"
                    X.C1G59.LJI(r1, r0)
                    boolean r0 = r2.LLJJJ()
                    if (r0 == 0) goto L68
                    com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData r0 = r2.LJLI()
                    if (r0 == 0) goto L29
                    java.util.ArrayList<com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo> r0 = r0.sourceItemList
                    if (r0 == 0) goto L29
                    java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
                    com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo r0 = (com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo) r0
                    if (r0 == 0) goto L29
                    java.lang.String r1 = r0.getPhotoPath()
                    if (r1 != 0) goto L3b
                L29:
                    com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData r0 = r2.LJLI()
                    if (r0 == 0) goto L81
                    java.util.ArrayList<java.lang.String> r0 = r0.selectMediaList
                    if (r0 == 0) goto L81
                    java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r0)
                    java.lang.String r1 = (java.lang.String) r1
                L39:
                    if (r1 == 0) goto L81
                L3b:
                    boolean r0 = com.ss.android.ugc.aweme.utils.FileUtils.LIZ(r1)
                    if (r0 == 0) goto L81
                    X.0Gkz r0 = new X.0Gkz
                    r0.<init>()
                    io.reactivex.Single r1 = io.reactivex.Single.create(r0)
                    io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
                    io.reactivex.Single r1 = r1.subscribeOn(r0)
                    io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
                    io.reactivex.Single r2 = r1.observeOn(r0)
                    com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension$loadThumbCoverBySource$2 r1 = new com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension$loadThumbCoverBySource$2
                    r1.<init>()
                    X.0TSU r0 = new X.0TSU
                    r0.<init>(r1)
                    r2.subscribe(r0)
                    return
                L68:
                    com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo r0 = com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension.LJIIIZ(r2)
                    if (r0 == 0) goto L81
                    java.util.List r0 = r0.getVideoList()
                    if (r0 == 0) goto L81
                    java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
                    com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment r0 = (com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment) r0
                    if (r0 == 0) goto L81
                    java.lang.String r1 = r0.getVideoPath()
                    goto L39
                L81:
                    r3.onGetVideoCoverFailed(r5)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0TST.onGetVideoCoverFailed(int):void");
            }
        });
    }

    public static final Pair LJFF(int i, AwemeDraft awemeDraft) {
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        if (EnableDebugDraftFailed.isPublishCancelFailed() && i == 4) {
            return new Pair(-1000, "mock load failed!");
        }
        if (EnableDebugDraftFailed.isPublishErrorFailed() && i == 6) {
            return new Pair(-1000, "mock load failed!");
        }
        if (awemeDraft.LLJILLL()) {
            C426340Ggv c426340GgvLIZIZ = C2268221DjV.LIZ().LJIJI().LIZIZ(awemeDraft, new DraftLoadFrom(i, false));
            return new Pair(Integer.valueOf(c426340GgvLIZIZ.LIZ), c426340GgvLIZIZ.LIZJ);
        }
        if (EnableDebugDraftFailed.isNormalLoadFailed() && i != 1) {
            return new Pair(-1000, "mock load failed!");
        }
        if (EnableDebugDraftFailed.isNormalSaveFailed() && i == 1) {
            return new Pair(-1000, "mock save failed!");
        }
        C0TSD c0tsdLIZJ = DraftFileChecker.LIZJ(i, awemeDraft);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check file validity: resultcode: ");
        sb.append(c0tsdLIZJ.LIZ);
        sb.append(", errorPath: ");
        sb.append(c0tsdLIZJ.LIZLLL);
        DraftMonitorLog.LIZ(StringBuilderCache.release(sb));
        return new Pair(Integer.valueOf(c0tsdLIZJ.LIZ), c0tsdLIZJ.LIZLLL);
    }

    public static final EditPreviewInfo LJIIJ(AwemeDraft awemeDraft, boolean z) {
        EditPreviewInfo editPreviewInfoLLFFF;
        VideoFileInfo videoFileInfo;
        C0SKL c0sklLLFF;
        List<DraftVideoSegment> listLLJLLL;
        List<DraftVideoSegment> arrayList;
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        C750150TNy c750150TNyLJJJJI = awemeDraft.LJJJJI();
        EditPreviewInfo editPreviewInfoLIZ = null;
        if (c750150TNyLJJJJI != null) {
            editPreviewInfoLLFFF = c750150TNyLJJJJI.LLFFF();
        } else {
            editPreviewInfoLLFFF = null;
        }
        if (editPreviewInfoLLFFF != null) {
            C750150TNy c750150TNyLJJJJI2 = awemeDraft.LJJJJI();
            if (c750150TNyLJJJJI2 != null) {
                editPreviewInfoLIZ = c750150TNyLJJJJI2.LLFFF();
            }
            List<EditVideoSegment> listLJIIJJI = LJIIJJI(awemeDraft);
            if (listLJIIJJI != null && !listLJIIJJI.isEmpty()) {
                List<EditVideoSegment> listLJIIJJI2 = LJIIJJI(awemeDraft);
                Intrinsics.checkNotNull(listLJIIJJI2);
                int size = listLJIIJJI2.size();
                Intrinsics.checkNotNull(editPreviewInfoLIZ);
                if (size < editPreviewInfoLIZ.getVideoList().size()) {
                    return editPreviewInfoLIZ;
                }
                int size2 = editPreviewInfoLIZ.getVideoList().size();
                for (int i = 0; i < size2; i++) {
                    if (!new File(editPreviewInfoLIZ.getVideoList().get(i).getVideoPath()).exists()) {
                        List<EditVideoSegment> videoList = editPreviewInfoLIZ.getVideoList();
                        List<EditVideoSegment> listLJIIJJI3 = LJIIJJI(awemeDraft);
                        Intrinsics.checkNotNull(listLJIIJJI3);
                        videoList.set(i, listLJIIJJI3.get(i));
                    }
                }
            }
            awemeDraft.LLLLLLLLL(editPreviewInfoLIZ);
            return editPreviewInfoLIZ;
        }
        C750150TNy c750150TNyLJJJJI3 = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI3 != null && (c0sklLLFF = c750150TNyLJJJJI3.LLFF()) != null) {
            C750150TNy c750150TNyLJJJJI4 = awemeDraft.LJJJJI();
            if (c750150TNyLJJJJI4 != null && c750150TNyLJJJJI4.LLJLLL() != null) {
                C750150TNy c750150TNyLJJJJI5 = awemeDraft.LJJJJI();
                if (c750150TNyLJJJJI5 != null) {
                    listLLJLLL = c750150TNyLJJJJI5.LLJLLL();
                } else {
                    listLLJLLL = null;
                }
                Intrinsics.checkNotNull(listLLJLLL);
                if (!listLLJLLL.isEmpty() && !new File(c0sklLLFF.LIZJ().get(0).getVideoPath()).exists()) {
                    C750150TNy c750150TNyLJJJJI6 = awemeDraft.LJJJJI();
                    if (c750150TNyLJJJJI6 == null || (arrayList = c750150TNyLJJJJI6.LLJLLL()) == null) {
                        arrayList = new ArrayList<>();
                    }
                    c0sklLLFF.LIZLLL(arrayList);
                    DraftMonitorLog.LIZIZ("draftOpt==>getDraftPreviewConfigure,using copy video videoSegment");
                }
            }
            EditPreviewInfo editPreviewInfoLIZ2 = new C701970RYq(c0sklLLFF.LIZIZ(), c0sklLLFF.LIZ(), 12).LIZ(EditPageModelExtension.LJII(c0sklLLFF.LIZJ().get(0)));
            String strLIZJ = c0sklLLFF.LIZJ().get(0).LIZJ();
            if (strLIZJ != null) {
                editPreviewInfoLIZ2.setReverseVideoArray(new String[]{strLIZJ});
            }
            String strLIZ = c0sklLLFF.LIZJ().get(0).LIZ();
            if (strLIZ != null && StringsKt__StringsJVMKt.endsWith$default(strLIZ, "reverse.wav", false, 2, null)) {
                editPreviewInfoLIZ2.setReverseAudioArray(new String[]{strLIZ});
            }
            String strLJI = c0sklLLFF.LIZJ().get(0).LJI();
            if (strLJI != null) {
                editPreviewInfoLIZ2.setTempVideoArray(new String[]{strLJI});
            }
            editPreviewInfoLIZ = editPreviewInfoLIZ2;
        } else if (awemeDraft.LLIL() != null) {
            String strLLIL = awemeDraft.LLIL();
            Intrinsics.checkNotNullExpressionValue(strLLIL, "getVideoPath(...)");
            String strLLILLJJLI = awemeDraft.LLILLJJLI();
            if (z) {
                videoFileInfo = EditPageModelExtension.LJIIL(awemeDraft.LLIL());
            } else {
                videoFileInfo = new VideoFileInfo(0, 0, 0L, 0, 0, -1, -1, -1, 0, false, 0, 0);
            }
            editPreviewInfoLIZ = new C701970RYq(0, 0, 15).LIZ(new EditVideoSegment(strLLIL, strLLILLJJLI, videoFileInfo));
            if (!TextUtils.isEmpty(awemeDraft.LJLLJ())) {
                editPreviewInfoLIZ.setReverseVideoArray(new String[]{awemeDraft.LJLLJ()});
            }
        }
        awemeDraft.LLLLLLLLL(editPreviewInfoLIZ);
        return editPreviewInfoLIZ;
    }

    public static final void LJJI(AwemeDraft awemeDraft, int i, IEffectService.OnVideoCoverCallback callback) {
        List<ImageEditBean> imageAlbumItems;
        ImageEditBean imageEditBean;
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final C751320TSl c751320TSl = new C751320TSl(awemeDraft, callback);
        if (FileUtils.LIZ(awemeDraft.LLIILII())) {
            String strLLIILII = awemeDraft.LLIILII();
            Observable observableCreate = Observable.create(new AOSubscribeS32S1000000_9(strLLIILII, 1));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            Observable observableFlatMap = observableCreate.flatMap(new AFunctionS451S0100000_18(new ALambdaS19S1101000_17(strLLIILII, i, awemeDraft, 1), 1));
            Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
            observableFlatMap.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS902S0100000_18(c751320TSl, 26), 15), new AConsumerS97S0100000_9((Function1) new ALambdaS902S0100000_18(c751320TSl, 27), 15));
            return;
        }
        if (awemeDraft.LLJILLL()) {
            LJJ(awemeDraft, new InterfaceC751350TSo() { // from class: X.0TSn
                @Override // X.InterfaceC751350TSo
                public final void LIZ() {
                }

                @Override // X.InterfaceC750720TQd
                public final void onGetVideoCoverFailed(int i2) {
                    c751320TSl.onGetVideoCoverFailed(i2);
                }

                @Override // X.InterfaceC750720TQd
                public final void LIZIZ(C427880GjP coverResult) {
                    Intrinsics.checkNotNullParameter(coverResult, "coverResult");
                    Bitmap bitmap = coverResult.LIZIZ;
                    if (bitmap != null) {
                        c751320TSl.onGetVideoCoverSuccess(bitmap);
                    }
                }
            });
            return;
        }
        String strLLIILII2 = null;
        if (awemeDraft.LLJILJILJ()) {
            ImageAlbumData imageAlbumDataLJJL = awemeDraft.LJJL();
            if (imageAlbumDataLJJL != null && (imageAlbumItems = imageAlbumDataLJJL.getImageAlbumItems()) != null && (imageEditBean = imageAlbumItems.get(0)) != null) {
                strLLIILII2 = imageEditBean.getEditPath();
            }
            LJIL(awemeDraft, strLLIILII2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS902S0100000_18((IEffectService.OnVideoCoverCallback) c751320TSl, 13), 15), new AConsumerS97S0100000_9((Function1) new ALambdaS902S0100000_18((IEffectService.OnVideoCoverCallback) c751320TSl, 14), 15));
            return;
        }
        if (awemeDraft.LLJJJ()) {
            MvCreateVideoData mvCreateVideoDataLJLI = awemeDraft.LJLI();
            if (mvCreateVideoDataLJLI != null) {
                strLLIILII2 = mvCreateVideoDataLJLI.videoCoverImgPath;
            }
            LJIL(awemeDraft, strLLIILII2).onErrorReturn(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(awemeDraft, 19), 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS902S0100000_18((IEffectService.OnVideoCoverCallback) c751320TSl, 20), 15), new AConsumerS97S0100000_9((Function1) new ALambdaS902S0100000_18((IEffectService.OnVideoCoverCallback) c751320TSl, 21), 15));
            return;
        }
        if (awemeDraft.LLJJJJJIL().booleanValue()) {
            LJIL(awemeDraft, awemeDraft.LL()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS902S0100000_18((IEffectService.OnVideoCoverCallback) c751320TSl, 22), 15), new AConsumerS97S0100000_9((Function1) new ALambdaS902S0100000_18((IEffectService.OnVideoCoverCallback) c751320TSl, 23), 15));
            return;
        }
        if (awemeDraft.LLJJIJIIJIL()) {
            LJIL(awemeDraft, awemeDraft.LJJLJ()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS902S0100000_18((IEffectService.OnVideoCoverCallback) c751320TSl, 17), 15), new AConsumerS97S0100000_9((Function1) new ALambdaS902S0100000_18((IEffectService.OnVideoCoverCallback) c751320TSl, 18), 15));
            return;
        }
        if (awemeDraft.LLJILJIL() && awemeDraft.LLJJIJI()) {
            VideoImageMixFastImportData videoImageMixFastImportDataLLIILZL = awemeDraft.LLIILZL();
            if (videoImageMixFastImportDataLLIILZL != null) {
                strLLIILII2 = videoImageMixFastImportDataLLIILZL.getCoverPath();
            }
            LJIL(awemeDraft, strLLIILII2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS902S0100000_18((IEffectService.OnVideoCoverCallback) c751320TSl, 29), 15), new AConsumerS97S0100000_9((Function1) new ALambdaS902S0100000_18((IEffectService.OnVideoCoverCallback) c751320TSl, 30), 15));
            return;
        }
        if (!awemeDraft.LLJJL() && awemeDraft.LJIJJ() == null) {
            LJJII(awemeDraft, callback);
            return;
        }
        if (awemeDraft.LLJJL()) {
            StaticImageVideoContext staticImageVideoContextLLFF = awemeDraft.LLFF();
            if (staticImageVideoContextLLFF != null) {
                strLLIILII2 = staticImageVideoContextLLFF.getImagePath();
            }
        } else if (awemeDraft.LJIJJ() != null) {
            CanvasVideoData canvasVideoDataLJIJJ = awemeDraft.LJIJJ();
            if (canvasVideoDataLJIJJ != null) {
                strLLIILII2 = canvasVideoDataLJIJJ.firstPath();
            }
        } else {
            strLLIILII2 = awemeDraft.LLIILII();
        }
        LJIL(awemeDraft, strLLIILII2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS902S0100000_18((IEffectService.OnVideoCoverCallback) c751320TSl, 24), 15), new AConsumerS97S0100000_9((Function1) new ALambdaS902S0100000_18((IEffectService.OnVideoCoverCallback) c751320TSl, 25), 15));
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJJIFFI(com.ss.android.ugc.aweme.draft.model.AwemeDraft r7, X.InterfaceC750720TQd r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension.LJJIFFI(com.ss.android.ugc.aweme.draft.model.AwemeDraft, X.0TQd, boolean):void");
    }
}
