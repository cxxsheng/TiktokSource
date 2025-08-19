package com.ss.android.ugc.aweme.wavepublish.teen;

import X.AbstractC745160T4t;
import X.AbstractC753930Tb2;
import X.C0R93;
import X.C0T41;
import X.C0T42;
import X.C0T4Z;
import X.C0TEP;
import X.C0TKQ;
import X.C20844016ah;
import X.C2317371Fga;
import X.C702660RaX;
import X.C745140T4r;
import X.C771520U8d;
import android.app.Application;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.publish.ImageSupportDynamicClipsDataSwitch;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.model.VideoCreation;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.CreateAwemeApi;
import com.ss.android.ugc.aweme.shortvideo.util.PublishClipsParamsBuilder;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameExtractorHelper;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.creative.AspectRatioData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS69S1000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class TeenCreateAwemeTask extends AbstractC753930Tb2 {
    @Override // X.AbstractC753930Tb2
    public final boolean LIZ(AbstractC745160T4t cause, WaveNode.CancelCallback callback) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return false;
    }

    public static final class HttpError extends Throwable {
        public final int errorCode;

        public final int getErrorCode() {
            return this.errorCode;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HttpError(SsResponse<? extends CreateBaseAwemeResponse> response) {
            super("HttpError");
            Intrinsics.checkNotNullParameter(response, "response");
            this.errorCode = response.code();
        }
    }

    public static final class NullExecuteError extends Throwable {
        public final int errorCode;

        public final int getErrorCode() {
            return this.errorCode;
        }

        public NullExecuteError() {
            super("NullExecuteError");
            this.errorCode = -3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        String aid;
        Object next;
        VideoCreation videoCreation;
        String str;
        String str2;
        String strValueOf;
        String strValueOf2;
        String str3;
        String str4;
        Object[] objArr;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            aid = null;
            objArr = 0;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof SynthetiseResult) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof SynthetiseResult)) {
            next = null;
        }
        SynthetiseResult synthetiseResult = (SynthetiseResult) next;
        Iterator<T> it2 = args.LIZ.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (next2 instanceof C0T41) {
                if (next2 != null) {
                    VideoPublishEditModel videoPublishEditModel = ((C0T41) next2).LIZ;
                    Iterator<T> it3 = args.LIZ.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Object next3 = it3.next();
                        if (next3 instanceof C745140T4r) {
                            if (next3 != null) {
                                C745140T4r c745140T4r = (C745140T4r) next3;
                                if (C0TKQ.LIZ(videoPublishEditModel)) {
                                    Iterator<T> it4 = args.LIZ.iterator();
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            break;
                                        }
                                        Object next4 = it4.next();
                                        if (next4 instanceof VideoCreation) {
                                            if (next4 != null) {
                                                videoCreation = (VideoCreation) next4;
                                            }
                                        }
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.model.VideoCreation");
                                }
                                Iterator<T> it5 = args.LIZ.iterator();
                                while (true) {
                                    if (!it5.hasNext()) {
                                        break;
                                    }
                                    Object next5 = it5.next();
                                    if (next5 instanceof C0T4Z) {
                                        if (next5 != null) {
                                            videoCreation = ((C0T4Z) next5).LIZ;
                                        }
                                    }
                                }
                                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.UploadTaskResult");
                                Application application = C2317371Fga.LIZ;
                                Intrinsics.checkNotNullExpressionValue(application, "application");
                                LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
                                linkedHashMap.put("is_teen_creation", ProfileManager.VERSION);
                                linkedHashMap.put("is_private", ProfileManager.VERSION);
                                String str5 = "0";
                                linkedHashMap.put("dont_share", "0");
                                linkedHashMap.put("video_hide_search", ProfileManager.VERSION);
                                linkedHashMap.put("video_id", videoCreation.getMaterialId());
                                linkedHashMap.put("video_width", String.valueOf(videoCreation.LJJZ()));
                                linkedHashMap.put("video_height", String.valueOf(videoCreation.LJJLL()));
                                String strLJJLJ = videoCreation.LJJLJ();
                                if (strLJJLJ != null) {
                                    linkedHashMap.put("video_cover_uri", strLJJLJ);
                                }
                                if (ImageSupportDynamicClipsDataSwitch.LIZ()) {
                                    linkedHashMap.put("clip_data", GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, PublishClipsParamsBuilder.CreateAweme.LIZ.LIZJ(new C0TEP(videoPublishEditModel, objArr == true ? 1 : 0, 2).LIZIZ(0), videoCreation)));
                                }
                                linkedHashMap.put("new_sdk", ProfileManager.VERSION);
                                Pair<Integer, Integer> pairLJJLIIIJ = MobUtilsKt.LJJLIIIJ(videoPublishEditModel);
                                int iIntValue = pairLJJLIIIJ.getFirst().intValue();
                                int iIntValue2 = pairLJJLIIIJ.getSecond().intValue();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(iIntValue);
                                String shootEnterFrom = "";
                                sb.append("");
                                linkedHashMap.put("video_cnt", StringBuilderCache.release(sb));
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(iIntValue2);
                                sb2.append("");
                                linkedHashMap.put("pic_cnt", StringBuilderCache.release(sb2));
                                if (iIntValue + iIntValue2 <= 1) {
                                    str = "0";
                                } else {
                                    str = ProfileManager.VERSION;
                                }
                                linkedHashMap.put("is_multi_content", str);
                                String editMusicFrom = videoPublishEditModel.getEditMusicModel().getEditMusicFrom();
                                if (editMusicFrom == null) {
                                    editMusicFrom = "";
                                }
                                linkedHashMap.put("music_edited_from", editMusicFrom);
                                if (!TextUtils.isEmpty(videoPublishEditModel.musicId)) {
                                    linkedHashMap.put("music_id", videoPublishEditModel.musicId);
                                } else if (!TextUtils.isEmpty(videoPublishEditModel.getEditMusicModel().getImportMusicId())) {
                                    linkedHashMap.put("music_id", videoPublishEditModel.getEditMusicModel().getImportMusicId());
                                }
                                linkedHashMap.put("music_begin_time", String.valueOf(videoPublishEditModel.mMusicStart));
                                linkedHashMap.put("music_end_time", String.valueOf(videoPublishEditModel.mMusicStart + videoPublishEditModel.getVideoLength()));
                                linkedHashMap.put("music_selected_from", videoPublishEditModel.getMusicOrigin());
                                if (!videoPublishEditModel.getEditMusicModel().getEnableMusicLoop()) {
                                    str2 = "0";
                                } else {
                                    str2 = ProfileManager.VERSION;
                                }
                                linkedHashMap.put("is_music_looped", str2);
                                if (videoPublishEditModel.isMusic() == 0) {
                                    strValueOf = "";
                                } else {
                                    strValueOf = String.valueOf((int) (videoPublishEditModel.musicVolume * 100));
                                }
                                linkedHashMap.put("music_volume", strValueOf);
                                if (!videoPublishEditModel.hasOriginalSound()) {
                                    strValueOf2 = "";
                                } else {
                                    strValueOf2 = String.valueOf((int) (videoPublishEditModel.voiceVolume * 100));
                                }
                                linkedHashMap.put("origin_volume", strValueOf2);
                                if (!TextUtils.isEmpty(videoPublishEditModel.getEditContextModel().getCreationId())) {
                                    linkedHashMap.put("creation_id", videoPublishEditModel.getEditContextModel().getCreationId());
                                }
                                linkedHashMap.put("location_permission", String.valueOf(C2317371Fga.LJI.checkLocationPermission()));
                                linkedHashMap.put("is_multi_video_upload", String.valueOf(videoPublishEditModel.getEditImportModel().isMultiVideoUpload()));
                                if (!videoPublishEditModel.fromDraft()) {
                                    str3 = "0";
                                } else {
                                    str3 = ProfileManager.VERSION;
                                }
                                linkedHashMap.put("is_draft", str3);
                                linkedHashMap.put("initial_privacy_status", "private");
                                if (!TextUtils.isEmpty(videoPublishEditModel.getEditPermissionModel().getDownloadType())) {
                                    linkedHashMap.put("download_type", videoPublishEditModel.getEditPermissionModel().getDownloadType());
                                }
                                if (!TextUtils.isEmpty(videoPublishEditModel.getEditPermissionModel().getDuetType())) {
                                    linkedHashMap.put("item_duet", videoPublishEditModel.getEditPermissionModel().getDuetType());
                                }
                                if (!TextUtils.isEmpty(videoPublishEditModel.getEditPermissionModel().getShareToDailyType())) {
                                    linkedHashMap.put("item_share", videoPublishEditModel.getEditPermissionModel().getShareToDailyType());
                                }
                                linkedHashMap.put("item_comment", String.valueOf(videoPublishEditModel.commentSettings()));
                                if (!videoPublishEditModel.isTextMode) {
                                    str4 = "0";
                                } else {
                                    str4 = ProfileManager.VERSION;
                                }
                                linkedHashMap.put("is_text_mode", str4);
                                int iLJIIZILJ = VideoPublishEditModelExtKt.LJIIZILJ(videoPublishEditModel);
                                if (iLJIIZILJ > 0) {
                                    linkedHashMap.put("aweme_type", String.valueOf(iLJIIZILJ));
                                }
                                if (videoPublishEditModel.isLongVideo()) {
                                    linkedHashMap.put("is_long_video", ProfileManager.VERSION);
                                }
                                if (videoPublishEditModel.getPublishModel().isFromShortCutPublish()) {
                                    str5 = ProfileManager.VERSION;
                                }
                                linkedHashMap.put("is_story", str5);
                                AspectRatioData aspectRatioData = videoPublishEditModel.aspectRatioContext;
                                if (aspectRatioData != null) {
                                    linkedHashMap.put("canvas_type", C702660RaX.LIZIZ(aspectRatioData.getAspectRatioRatioTag(), videoPublishEditModel));
                                    linkedHashMap.put("original_canvas_type", C702660RaX.LIZ(videoPublishEditModel.aspectRatioContext.getAspectRatioRatioTag()));
                                }
                                if (videoPublishEditModel.getEditReportModel().getShootEnterFrom() != null) {
                                    shootEnterFrom = videoPublishEditModel.getEditReportModel().getShootEnterFrom();
                                }
                                linkedHashMap.put("shoot_enter_from", shootEnterFrom);
                                if (!TextUtils.isEmpty(videoPublishEditModel.getEditReportModel().getShootWay())) {
                                    linkedHashMap.put("shoot_way", videoPublishEditModel.getEditReportModel().getShootWay());
                                }
                                if (synthetiseResult != null) {
                                    linkedHashMap.put("is_hard_code", String.valueOf(synthetiseResult.getReportHardEncode()));
                                    if (!TextUtils.isEmpty(synthetiseResult.cpuName)) {
                                        linkedHashMap.put("cpu_info", synthetiseResult.cpuName);
                                    }
                                    if (!TextUtils.isEmpty(synthetiseResult.gpuName)) {
                                        linkedHashMap.put("gpu_info", synthetiseResult.gpuName);
                                    }
                                    linkedHashMap.put("file_fps", String.valueOf(synthetiseResult.getFps()));
                                }
                                String strLIZLLL = UploadFrameExtractorHelper.LIZLLL(application, videoPublishEditModel);
                                if (!TextUtils.isEmpty(strLIZLLL)) {
                                    linkedHashMap.put("frame_check", strLIZLLL);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("frame_check = ");
                                    sb3.append(strLIZLLL);
                                    UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb3), false);
                                    CreativeMonitorExperiment.LJII("av_extra_frame_check", new ALambdaS69S1000000_18(strLIZLLL, 16));
                                }
                                try {
                                    ((C20844016ah) C2317371Fga.LJIILLIIL).getClass();
                                    Call<CreateAwemeResponse> callCreateAwemeApi = CreateAwemeApi.LIZ.createAwemeApi(linkedHashMap);
                                    if (callCreateAwemeApi != null) {
                                        SsResponse<CreateAwemeResponse> ssResponseExecute = callCreateAwemeApi.execute();
                                        if (ssResponseExecute != null) {
                                            if (ssResponseExecute.isSuccessful()) {
                                                CreateAwemeResponse createAwemeResponseBody = ssResponseExecute.body();
                                                createAwemeResponseBody.materialId = videoCreation.getMaterialId();
                                                createAwemeResponseBody.publishId = c745140T4r.LIZ;
                                                if (createAwemeResponseBody instanceof CreateAwemeResponse) {
                                                    CreateAwemeResponse createAwemeResponse = createAwemeResponseBody;
                                                    Aweme aweme = createAwemeResponse.aweme;
                                                    if (aweme != null) {
                                                        aid = aweme.getAid();
                                                    }
                                                    createAwemeResponse.itemAwemeId = aid;
                                                }
                                                ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(createAwemeResponseBody, false);
                                                return;
                                            }
                                            HttpError httpError = new HttpError(ssResponseExecute);
                                            ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(httpError.getErrorCode(), httpError);
                                            return;
                                        }
                                    }
                                    NullExecuteError nullExecuteError = new NullExecuteError();
                                    ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(nullExecuteError.getErrorCode(), nullExecuteError);
                                    return;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.te.tee86", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(C771520U8d.LIZIZ("create_aweme", e), e);
                                    return;
                                }
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.PublishId");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.EditModelContainer");
    }
}
