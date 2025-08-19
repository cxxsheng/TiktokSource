package com.ss.android.ugc.aweme.shortvideo.edit.model;

import X.C1FEY;
import X.C720260S6z;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.draft.model.DraftVideoSegment;
import com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.VECherEffectParam;
import com.ss.android.vesdk.VEUtils;
import dmt.av.video.VEPreviewParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditPageModelExtension {
    public static final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1FEY.LIZJ);
        sb.append("fast_import/");
        sb.append(System.currentTimeMillis());
        sb.append('/');
        return StringBuilderCache.release(sb);
    }

    public static final int LIZJ(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        VideoFileInfo videoFileInfoLJFF = LJFF(videoPublishEditModel);
        if (videoFileInfoLJFF != null) {
            return videoFileInfoLJFF.getBitrate();
        }
        return 0;
    }

    public static final int LIZLLL(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        VideoFileInfo videoFileInfoLJFF = LJFF(videoPublishEditModel);
        if (videoFileInfoLJFF != null) {
            return videoFileInfoLJFF.getCodecType();
        }
        return -1;
    }

    public static final String LJ(VideoPublishEditModel videoPublishEditModel) {
        String resolution;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        VideoFileInfo videoFileInfoLJFF = LJFF(videoPublishEditModel);
        if (videoFileInfoLJFF == null || (resolution = videoFileInfoLJFF.getResolution()) == null) {
            return "";
        }
        return resolution;
    }

    public static final void LJI(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        CreativeMonitorExperiment.LJII("tool_performance_draft_save", new ALambdaS893S0100000_9(draft, 522));
    }

    public static final EditVideoSegment LJII(DraftVideoSegment draftVideoSegment) {
        Intrinsics.checkNotNullParameter(draftVideoSegment, "<this>");
        EditVideoSegment editVideoSegment = new EditVideoSegment(draftVideoSegment.getVideoPath(), draftVideoSegment.LIZ(), LJIIL(draftVideoSegment.getVideoPath()));
        editVideoSegment.setVideoCutInfo(new VideoCutInfo(draftVideoSegment.LJFF(), draftVideoSegment.LIZIZ(), draftVideoSegment.LJ(), draftVideoSegment.LIZLLL()));
        return editVideoSegment;
    }

    public static final VideoFileInfo LJIIJ(VEUtils.VEVideoFileInfo vEVideoFileInfo) {
        if (vEVideoFileInfo == null) {
            return null;
        }
        int i = vEVideoFileInfo.width;
        int i2 = vEVideoFileInfo.height;
        long j = vEVideoFileInfo.duration;
        int i3 = vEVideoFileInfo.fps;
        VideoFileInfo videoFileInfo = new VideoFileInfo(i, i2, j, i3, vEVideoFileInfo.bitrate, vEVideoFileInfo.codec, vEVideoFileInfo.keyFrameCount, -1, i3, false, 0, 0);
        videoFileInfo.setHDR(vEVideoFileInfo.bHDR);
        videoFileInfo.setColorSpace(vEVideoFileInfo.Color_Space);
        videoFileInfo.setBitDepth(vEVideoFileInfo.bitDepth);
        return videoFileInfo;
    }

    public static final VideoFileInfo LJIIL(String str) {
        if (str == null) {
            return new VideoFileInfo(0, 0, 0L, -100, 0, -1, -1, -1, -100, false, 0, 0);
        }
        VideoFileInfo videoFileInfoLJIIJ = LJIIJ(VEUtils.getVideoFileInfo(str));
        if (videoFileInfoLJIIJ == null) {
            return new VideoFileInfo(0, 0, 0L, -100, 0, -1, -1, -1, -100, false, 0, 0);
        }
        return videoFileInfoLJIIJ;
    }

    public static final EditVideoSegment LJIIIIZZ(VideoSegment videoSegment) {
        Intrinsics.checkNotNullParameter(videoSegment, "<this>");
        boolean z = videoSegment.B;
        String strLJI = videoSegment.LJI(false);
        Intrinsics.checkNotNullExpressionValue(strLJI, "getPath(...)");
        int i = videoSegment.g;
        int i2 = videoSegment.h;
        long j = videoSegment.c;
        int iLJFF = videoSegment.LJFF();
        EditVideoSegment editVideoSegment = new EditVideoSegment(strLJI, null, new VideoFileInfo(i, i2, j, iLJFF, videoSegment.LIZIZ(), -1, -1, -1, iLJFF, false, 0, 0));
        editVideoSegment.setVideoCutInfo(new VideoCutInfo(videoSegment.LJIIIIZZ(), videoSegment.LJ(), videoSegment.LJII(), videoSegment.k));
        editVideoSegment.setImage(z);
        return editVideoSegment;
    }

    public static final VideoFileInfo LJFF(VideoPublishEditModel videoPublishEditModel) {
        String strVideoPath;
        if (!videoPublishEditModel.isUploadVideo()) {
            if (videoPublishEditModel.getOriginalVideoInfo() == null && (strVideoPath = videoPublishEditModel.videoPath()) != null && strVideoPath.length() != 0) {
                videoPublishEditModel.setOriginalVideoInfo(LJIIJ(VEUtils.getVideoFileInfo(videoPublishEditModel.videoPath())));
            }
            return videoPublishEditModel.getOriginalVideoInfo();
        }
        ArrayList<ImportVideoInfo> arrayList = videoPublishEditModel.importInfoList;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList<ImportVideoInfo> arrayList2 = videoPublishEditModel.importInfoList;
            Intrinsics.checkNotNull(arrayList2);
            Iterator<ImportVideoInfo> it = arrayList2.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                ImportVideoInfo next = it.next();
                if (next.getBitRate() != 0 && next.getEncodeId() != 0 && next.getOriginFps() != 0) {
                    int videoWidth = next.getVideoWidth();
                    int videoHeight = next.getVideoHeight();
                    long duration = next.getDuration();
                    int originFps = next.getOriginFps();
                    return new VideoFileInfo(videoWidth, videoHeight, duration, originFps, next.getBitRate(), next.getEncodeId(), -1, -1, originFps, false, 0, 0);
                }
            }
            return null;
        }
        return null;
    }

    public static final Pair LIZ(VideoPublishEditModel videoPublishEditModel, List list) {
        int i;
        Pair pair = new Pair(-1, -1);
        Pair pair2 = new Pair(-1, -1);
        Pair pair3 = new Pair(-1, -1);
        Iterator it = list.iterator();
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            EditVideoSegment editVideoSegment = (EditVideoSegment) it.next();
            int width = editVideoSegment.getVideoFileInfo().getWidth();
            int height = editVideoSegment.getVideoFileInfo().getHeight();
            if (width > height) {
                pair3 = new Pair(Integer.valueOf(width), Integer.valueOf(height));
                z2 = true;
            } else if (height == width) {
                pair = new Pair(Integer.valueOf(width), Integer.valueOf(height));
                i2 = 1;
            } else {
                pair2 = new Pair(Integer.valueOf(width), Integer.valueOf(height));
                z = true;
            }
        }
        if (z) {
            i = i2 + 1;
        } else {
            i = i2;
        }
        if (z2) {
            i++;
        }
        videoPublishEditModel.aspectRatioNum = i;
        if (i >= 2) {
            if (z) {
                return pair2;
            }
            if (i2 == 0) {
                return pair3;
            }
            return pair;
        }
        return null;
    }

    public static final int LJIILIIL(EditPreviewInfo editPreviewInfo, boolean z) {
        Intrinsics.checkNotNullParameter(editPreviewInfo, "<this>");
        Iterator<EditVideoSegment> it = editPreviewInfo.getVideoList().iterator();
        int iIntValue = 0;
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (!FileAdapterUtils.LJIJ(it.next().getVideoPath(), false)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() >= 0) {
            iIntValue = numValueOf.intValue();
        }
        if (editPreviewInfo.getVideoList().get(iIntValue).getVideoFileInfo().getFps() == -100) {
            if (z) {
                return -100;
            }
            VEUtils.VEVideoFileInfo vEVideoFileInfoLIZIZ = C720260S6z.LIZIZ(editPreviewInfo.getVideoList().get(iIntValue).getVideoPath());
            if (vEVideoFileInfoLIZIZ != null) {
                List<EditVideoSegment> videoList = editPreviewInfo.getVideoList();
                EditVideoSegment editVideoSegment = editPreviewInfo.getVideoList().get(iIntValue);
                VideoFileInfo videoFileInfo = editPreviewInfo.getVideoList().get(iIntValue).getVideoFileInfo();
                videoList.set(iIntValue, EditVideoSegment.copy$default(editVideoSegment, null, null, videoFileInfo.copy(videoFileInfo.width, videoFileInfo.height, videoFileInfo.duration, vEVideoFileInfoLIZIZ.fps, videoFileInfo.bitrate, videoFileInfo.codecType, videoFileInfo.keyFrameCount, videoFileInfo.gop, videoFileInfo.fpsFloat, videoFileInfo.isHDR, videoFileInfo.colorSpace, videoFileInfo.bitDepth), null, 11, null));
            } else {
                editPreviewInfo.getVideoList().set(iIntValue, EditVideoSegment.copy$default(editPreviewInfo.getVideoList().get(iIntValue), null, null, new VideoFileInfo(editPreviewInfo.getVideoList().get(iIntValue).getVideoFileInfo().getWidth(), editPreviewInfo.getVideoList().get(iIntValue).getVideoFileInfo().getHeight(), editPreviewInfo.getVideoList().get(iIntValue).getVideoFileInfo().getDuration(), -100, 0, -1, -1, -1, -100, false, 0, 0), null, 11, null));
            }
        }
        return editPreviewInfo.getVideoList().get(iIntValue).getVideoFileInfo().getFps();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Triple<com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment, java.lang.Long, long[]> LJIIJJI(com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo r24, boolean r25, long r26) {
        /*
            r0 = r26
            java.lang.String r2 = "<this>"
            r4 = r24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            r2 = 2
            long[] r5 = new long[r2]
            r5 = {x00e2: FILL_ARRAY_DATA , data: [0, -1} // fill-array
            r13 = 1
            r15 = 0
            r17 = 0
            if (r25 == 0) goto L81
            java.lang.String[] r2 = r4.getReverseVideoArray()
            r7 = 0
            if (r2 == 0) goto L81
            r2 = r2[r15]
            if (r2 == 0) goto L81
            int r2 = r2.length()
            if (r2 == 0) goto L81
            com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment r6 = new com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment
            java.lang.String[] r2 = r4.getReverseVideoArray()
            if (r2 == 0) goto L30
            r7 = r2[r15]
        L30:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            r4 = 0
            com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo r14 = new com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo
            r3 = 0
            r21 = -1
            r22 = -1
            r23 = -1
            float r2 = (float) r3
            r16 = r15
            r19 = r3
            r20 = r15
            r24 = r2
            r25 = r15
            r26 = r15
            r27 = r15
            r14.<init>(r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r6.<init>(r7, r4, r14)
        L52:
            r5[r15] = r17
            com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo r4 = r6.getVideoCutInfo()
            if (r4 == 0) goto L78
            long r7 = r4.getEnd()
            long r2 = r4.getStart()
            long r7 = r7 - r2
            float r3 = (float) r7
            float r2 = r4.getSpeed()
            float r3 = r3 / r2
            long r2 = (long) r3
        L6a:
            long r17 = r17 + r2
            r5[r13] = r17
            kotlin.Triple r2 = new kotlin.Triple
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.<init>(r6, r0, r5)
            return r2
        L78:
            com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo r2 = r6.getVideoFileInfo()
            long r2 = r2.getDuration()
            goto L6a
        L81:
            java.util.List r2 = r4.getVideoList()
            int r9 = r2.size()
            r6 = 0
        L8a:
            if (r6 >= r9) goto Le0
            java.util.List r2 = r4.getVideoList()
            java.lang.Object r8 = r2.get(r6)
            com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment r8 = (com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment) r8
            com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo r12 = r8.getVideoCutInfo()
            if (r12 == 0) goto Ld7
            long r2 = r12.getEnd()
            long r10 = r12.getStart()
            long r2 = r2 - r10
            float r7 = (float) r2
            float r2 = r12.getSpeed()
            float r7 = r7 / r2
            long r2 = (long) r7
        Lac:
            long r2 = r2 + r17
            int r7 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r7 <= 0) goto Ld2
            long r0 = r0 - r17
            com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo r2 = r8.getVideoCutInfo()
            if (r2 == 0) goto Lc7
            float r3 = (float) r0
            float r0 = r2.getSpeed()
            float r3 = r3 * r0
            long r0 = r2.getStart()
            float r2 = (float) r0
            float r3 = r3 + r2
            long r0 = (long) r3
        Lc7:
            java.util.List r2 = r4.getVideoList()
            java.lang.Object r6 = r2.get(r6)
            com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment r6 = (com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment) r6
            goto L52
        Ld2:
            int r6 = r6 + 1
            r17 = r2
            goto L8a
        Ld7:
            com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo r2 = r8.getVideoFileInfo()
            long r2 = r2.getDuration()
            goto Lac
        Le0:
            r6 = 0
            goto Lc7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension.LJIIJJI(com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo, boolean, long):kotlin.Triple");
    }

    public static final VEPreviewParams LJIIIZ(VideoPublishEditModel videoPublishEditModel, int i, int i2) {
        boolean z;
        List<EditVideoSegment> videoList;
        List listFilterNotNull;
        int duration;
        VideoFileInfo videoFileInfo;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[toPreviewParams] shoot way = ");
        sb.append(videoPublishEditModel.getEditReportModel().getShootWay());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        VEPreviewParams vEPreviewParams = new VEPreviewParams();
        EditPreviewInfo previewInfo = videoPublishEditModel.getPreviewInfo();
        if (previewInfo != null) {
            int size = previewInfo.getVideoList().size();
            String[] strArr = new String[size];
            for (int i3 = 0; i3 < size; i3++) {
                strArr[i3] = "";
            }
            vEPreviewParams.mVideoPaths = strArr;
            String[] strArr2 = new String[size];
            for (int i4 = 0; i4 < size; i4++) {
                strArr2[i4] = "";
            }
            vEPreviewParams.mAudioPaths = strArr2;
            z = false;
            int i5 = 0;
            for (Object obj : previewInfo.getVideoList()) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                EditVideoSegment editVideoSegment = (EditVideoSegment) obj;
                vEPreviewParams.mVideoPaths[i5] = editVideoSegment.getVideoPath();
                vEPreviewParams.mAudioPaths[i5] = editVideoSegment.getAudioPath();
                VideoCutInfo videoCutInfo = editVideoSegment.getVideoCutInfo();
                if (videoCutInfo != null) {
                    if (vEPreviewParams.mSpeedArray == null) {
                        vEPreviewParams.mSpeedArray = new float[size];
                    }
                    if (vEPreviewParams.mRotateArray == null) {
                        vEPreviewParams.mRotateArray = new int[size];
                    }
                    if (vEPreviewParams.mVTrimIn == null) {
                        vEPreviewParams.mVTrimIn = new int[size];
                    }
                    if (vEPreviewParams.mVTrimOut == null) {
                        vEPreviewParams.mVTrimOut = new int[size];
                    }
                    vEPreviewParams.mSpeedArray[i5] = videoCutInfo.getSpeed();
                    vEPreviewParams.mRotateArray[i5] = videoCutInfo.getRotate();
                    vEPreviewParams.mVTrimIn[i5] = (int) videoCutInfo.getStart();
                    vEPreviewParams.mVTrimOut[i5] = (int) videoCutInfo.getEnd();
                    z = true;
                }
                i5 = i6;
            }
            vEPreviewParams.mSceneIn = (int) previewInfo.getSceneIn();
            vEPreviewParams.mSceneOut = (int) previewInfo.getSceneOut();
            vEPreviewParams.mPreviewWidth = previewInfo.getPreviewWidth();
            vEPreviewParams.mPreviewHeight = previewInfo.getPreviewHeight();
        } else {
            z = false;
        }
        if (videoPublishEditModel.isCanvas()) {
            int size2 = videoPublishEditModel.getPreviewInfo().getVideoList().size();
            if (!z) {
                int[] iArr = new int[size2];
                for (int i7 = 0; i7 < size2; i7++) {
                    iArr[i7] = 0;
                }
                vEPreviewParams.mVTrimIn = iArr;
                int[] iArr2 = new int[size2];
                for (int i8 = 0; i8 < size2; i8++) {
                    EditVideoSegment editVideoSegment2 = (EditVideoSegment) CollectionsKt___CollectionsKt.firstOrNull((List) videoPublishEditModel.getPreviewInfo().getVideoList());
                    if (editVideoSegment2 != null && (videoFileInfo = editVideoSegment2.getVideoFileInfo()) != null) {
                        duration = (int) videoFileInfo.getDuration();
                    } else {
                        duration = 10000;
                    }
                    iArr2[i8] = duration;
                }
                vEPreviewParams.mVTrimOut = iArr2;
            }
            float[] fArr = new float[size2];
            for (int i9 = 0; i9 < size2; i9++) {
                fArr[i9] = 1.0f;
            }
            vEPreviewParams.mSpeedArray = fArr;
        }
        vEPreviewParams.singleImageCoverBitmapData = videoPublishEditModel.singleImageCoverBitmapData;
        if (i != -1) {
            vEPreviewParams.mPageType = i;
        }
        if (i2 != -1) {
            vEPreviewParams.mFps = i2;
        }
        vEPreviewParams.mIsFromCut = videoPublishEditModel.getEditImportModel().getFromCut();
        vEPreviewParams.mWorkspace = videoPublishEditModel.workDir();
        vEPreviewParams.mCanvasWidth = videoPublishEditModel.mVideoCanvasWidth;
        vEPreviewParams.mCanvasHeight = videoPublishEditModel.mVideoCanvasHeight;
        vEPreviewParams.mVolume = videoPublishEditModel.voiceVolume;
        vEPreviewParams.mMusicVolume = videoPublishEditModel.musicVolume;
        vEPreviewParams.mMusicInPoint = videoPublishEditModel.mMusicStart;
        vEPreviewParams.mMusicOutPoint = videoPublishEditModel.mMusicEnd;
        vEPreviewParams.mMusicPath = videoPublishEditModel.getMusicPath();
        vEPreviewParams.mIsFastImport = videoPublishEditModel.isFastImport();
        vEPreviewParams.mClipSupportCut = videoPublishEditModel.clipSupportCut();
        vEPreviewParams.mEnableMusicSync = videoPublishEditModel.enableMusicSyncMode();
        vEPreviewParams.isMusicSyncMode = videoPublishEditModel.musicSyncMode();
        vEPreviewParams.mIsCutSameType = videoPublishEditModel.isCutSameVideoType();
        vEPreviewParams.mIsVideoImageMixFastImport = videoPublishEditModel.isVideoImageMixFastImport();
        vEPreviewParams.mIsFromDraft = videoPublishEditModel.fromDraft();
        vEPreviewParams.mVideoEditorType = videoPublishEditModel.getVideoEditorType();
        vEPreviewParams.mMvCreateVideoData = videoPublishEditModel.mvCreateVideoData;
        vEPreviewParams.setKtvRecordParam(videoPublishEditModel.ktvRecordParam);
        vEPreviewParams.mStaticImageVideoContext = videoPublishEditModel.getStaticImageVideoContext();
        if (videoPublishEditModel.isCanvas()) {
            vEPreviewParams.canvasVideoPreviewData = videoPublishEditModel.canvasVideoData;
        }
        vEPreviewParams.mRecordData = videoPublishEditModel.multiEditVideoRecordData;
        EditPreviewInfo previewInfo2 = videoPublishEditModel.getPreviewInfo();
        if (previewInfo2 != null) {
            videoList = previewInfo2.getVideoList();
        } else {
            videoList = null;
        }
        vEPreviewParams.setEditVideoSegments(videoList);
        if (videoPublishEditModel.veCherEffectParam != null) {
            String[] matrix = videoPublishEditModel.veCherEffectParam.getMatrix();
            double[] duration2 = videoPublishEditModel.veCherEffectParam.getDuration();
            boolean[] segUseCher = videoPublishEditModel.veCherEffectParam.getSegUseCher();
            Intrinsics.checkNotNull(segUseCher);
            vEPreviewParams.mVeCherEffectParam = new VECherEffectParam(matrix, duration2, segUseCher);
        }
        AudioEffectParam audioEffectParam = videoPublishEditModel.veAudioEffectParam;
        if (audioEffectParam != null) {
            vEPreviewParams.mVeAudioEffectParam = audioEffectParam;
        }
        if (videoPublishEditModel.isFastImport() || videoPublishEditModel.isCutSameVideoType()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[toPreviewParams]: creation id : ");
            sb2.append(videoPublishEditModel.getEditContextModel().getCreationId());
            sb2.append(" model.isFastImport = ");
            sb2.append(videoPublishEditModel.isFastImport());
            sb2.append(" or model.isCutSameVideoType = ");
            sb2.append(videoPublishEditModel.isCutSameVideoType());
            sb2.append(" set mAudioPaths to null");
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
            vEPreviewParams.mAudioPaths = null;
        }
        vEPreviewParams.audioAecDelayTime = videoPublishEditModel.audioAecDelayTime;
        SmartVideoModelSessionReference smartVideoModel = videoPublishEditModel.getSmartVideoModel();
        if (smartVideoModel != null) {
            vEPreviewParams.selectedTemplateStr = smartVideoModel.getSvSelectedTemplate();
            vEPreviewParams.smartVideoType = smartVideoModel.getSmartVideoType();
            vEPreviewParams.svExtra = smartVideoModel.getSvExtra();
            vEPreviewParams.selectedTemplateMediaItemList = smartVideoModel.getSvSelectedTemplateMediaItemList();
            vEPreviewParams.selectedTemplateTextItemListStr = smartVideoModel.getSvSelectedTemplateTextItemList();
        }
        vEPreviewParams.nleJson = videoPublishEditModel.getNleData();
        CutSameEditData cutSameEditData = videoPublishEditModel.getCutSameEditData();
        if (cutSameEditData != null) {
            vEPreviewParams.cutSameDynamicSlot = cutSameEditData.isDynamicSlot();
        }
        vEPreviewParams.editPageBeautyInfo = videoPublishEditModel.getBeautyModel().getEditPageBeautyInfo();
        vEPreviewParams.mMultiSegmentPropInfo = videoPublishEditModel.multiSegmentPropClipsInfo;
        vEPreviewParams.recordStickerIds = videoPublishEditModel.getStickers();
        vEPreviewParams.nleDraftPath = videoPublishEditModel.nleDraftPath;
        String[] strArr3 = vEPreviewParams.mAudioPaths;
        if (strArr3 != null && (listFilterNotNull = ArraysKt___ArraysKt.filterNotNull(strArr3)) != null && listFilterNotNull.isEmpty()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[toPreviewParams]: creation id : ");
            sb3.append(videoPublishEditModel.getEditContextModel().getCreationId());
            sb3.append(" audio is all null, set mAudioPaths to null");
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
            vEPreviewParams.mAudioPaths = null;
        }
        vEPreviewParams.mIsVideoRecordToEditFrameOptimized = videoPublishEditModel.getEditContextModel().getDontMergeVideoSegments();
        return vEPreviewParams;
    }
}
