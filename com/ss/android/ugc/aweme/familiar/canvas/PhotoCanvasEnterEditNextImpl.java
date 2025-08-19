package com.ss.android.ugc.aweme.familiar.canvas;

import X.C03GF;
import X.C08VT;
import X.C0L96;
import X.C0R6P;
import X.C0RQX;
import X.C0RX0;
import X.C0RX1;
import X.C0RXB;
import X.C0RXM;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C420420GTt;
import X.C542850LAq;
import X.C689040Qtf;
import X.C699860RQn;
import X.C701370RWi;
import X.C701500RWv;
import X.C701970RYq;
import X.C702560RaN;
import X.C702680RaZ;
import X.C708410Rjo;
import X.C708420Rjp;
import X.C708550Rk2;
import X.C755540Tdd;
import X.C756600TfL;
import X.InterfaceC1393240mFb;
import X.InterfaceC497690JWy;
import X.InterfaceC690940Qwj;
import X.InterfaceC692890Qzs;
import X.InterfaceC765020Tsv;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.cutsame.util.Size;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.extra.UploadContentNextEvent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.familiar.canvas.PhotoCanvasEnterEditNextImpl;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.composer.IntentExtKt;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautyMetadata;
import com.ss.android.ugc.aweme.shortvideo.edit.ShootStageModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.sticker.CustomizedPropInfo;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.ugc.aweme.creative.BeautyModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.SourceStageCanvasSceneParams;
import com.tt.miniapphost.AppbrandHostConstants;
import dmt.av.video.SingleImageCoverBitmapData;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public final class PhotoCanvasEnterEditNextImpl {
    public final C0RX1 LIZ;
    public final SingleImageCoverBitmapData LIZIZ;
    public Size LIZJ;
    public final MutableLiveData<Unit> LIZLLL;
    public Disposable LJ;
    public final C0RX0 LJFF;
    public final List<C689040Qtf<Boolean>> LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(C0RX1 c0rx1, String path, float f, Pair<Integer, Integer> pair, SingleImageCoverBitmapData singleImageCoverBitmapData) {
        String string;
        String enName;
        String enterMethod;
        String string2;
        PhotoCanvasBackground photoCanvasBackgroundLIZIZ;
        InterfaceC1393240mFb interfaceC1393240mFbZ5;
        InterfaceC497690JWy accountService;
        Map<String, Object> mapLIZIZ;
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        C0RX0 c0rx0 = c0rx1.LIZ;
        ShortVideoContext shortVideoContext = c0rx0.LIZJ;
        boolean z = c0rx0.LIZLLL;
        Size limitResolution = this.LIZJ;
        if (limitResolution == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageSize");
            limitResolution = null;
        }
        MediaModel mediaModel = c0rx1.LJ;
        int[] displayResolution = mediaModel != null ? mediaModel.getDisplayResolution() : null;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(limitResolution, "limitResolution");
        String str = ProfileManager.VERSION;
        if (shortVideoContext != null) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            try {
                FileAdapterUtils.LIZLLL(path, options);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.wat8.vid100", "watsocan2", "java/lang/Exception", ProfileManager.VERSION);
                C756600TfL.LIZJ("[VideoQualityWatchDog:watchSourceCanvas] " + e.getMessage());
            }
            SourceStageCanvasSceneParams sourceStageCanvasSceneParamsLJII = VideoQualityWatchDog.LJII(shortVideoContext);
            sourceStageCanvasSceneParamsLJII.setRuntimeIsFromShoot(z);
            StringBuilder sb = new StringBuilder();
            sb.append(limitResolution.width);
            sb.append('*');
            sb.append(limitResolution.height);
            sourceStageCanvasSceneParamsLJII.setRuntimeLimitResolution(sb.toString());
            sourceStageCanvasSceneParamsLJII.setRuntimeScale(f);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(options.outWidth);
            sb2.append('*');
            sb2.append(options.outHeight);
            sourceStageCanvasSceneParamsLJII.setFileLastSelectResolution(sb2.toString());
            if (displayResolution != null && displayResolution.length == 2) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(displayResolution[0]);
                sb3.append('*');
                sb3.append(displayResolution[1]);
                sourceStageCanvasSceneParamsLJII.setRuntimeMediaInfoResolution(sb3.toString());
            }
        }
        if (!c0rx1.LIZ.LIZLLL) {
            ShortVideoContext shortVideoContext2 = this.LJFF.LIZJ;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (c0rx1.LJ != null && (mapLIZIZ = C2268221DjV.LIZ().LJJLIIIIJ().LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(c0rx1.LJ))) != null) {
                for (Map.Entry<String, Object> entry : mapLIZIZ.entrySet()) {
                    eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                }
            }
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "apply(...)");
            new UploadContentNextEvent(shortVideoContext2, "slideshow", "single_content", 1, 0, 0, eventMapBuilderNewBuilder, null, null, 400).LIZ();
        }
        String str2 = c0rx1.LIZIZ;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        boolean zIsLogin = (interfaceC765020TsvLIZ == null || (accountService = interfaceC765020TsvLIZ.getAccountService()) == null) ? false : accountService.isLogin();
        new C420420GTt(zIsLogin);
        if (zIsLogin) {
            WeakReference weakReference = new WeakReference(this.LIZ.LIZ.LIZ);
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(str2);
            ShortVideoContext shortVideoContext3 = this.LIZ.LIZ.LIZJ;
            new C708420Rjp(new C708410Rjo(null, weakReference, null, null, listListOf, shortVideoContext3.F, null, null, null, shortVideoContext3.getEditReportModel().getContentType(), 960)).LIZ(null);
        }
        c0rx1.LIZ.LJIILLIIL = CollectionsKt__CollectionsJVMKt.listOf(c0rx1.LIZIZ);
        C0RX0 param = c0rx1.LIZ;
        Intrinsics.checkNotNullParameter(param, "param");
        ShortVideoContext shortVideoContext4 = param.LIZJ;
        Intent intent = new Intent();
        intent.putExtra("tools_intent_session_start_time", System.currentTimeMillis());
        intent.putExtra("extract_model", shortVideoContext4.b.B);
        Serializable serializable = shortVideoContext4.f12355O;
        if (serializable != null) {
            intent.putExtra("extra_share_context", serializable);
        }
        intent.putExtra("extra_is_simple_shoot_mode", shortVideoContext4.a5);
        EditReportModel editReportModel = shortVideoContext4.getEditReportModel();
        if (shortVideoContext4.LJIIJJI().isOpen()) {
            editReportModel.setContentType("live_photo");
        } else {
            editReportModel.setContentType("slideshow");
        }
        editReportModel.setContentSource(param.LIZLLL ? "shoot" : "upload");
        InterfaceC690940Qwj interfaceC690940Qwj = param.LJIIIIZZ;
        if (interfaceC690940Qwj == null || (interfaceC1393240mFbZ5 = interfaceC690940Qwj.z5()) == null) {
            string = null;
        } else {
            String string3 = C2317371Fga.LIZ.getString(R.string.__res_0x7f110cfc);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            string = Integer.valueOf(interfaceC1393240mFbZ5.LJJIII(string3)).toString();
        }
        editReportModel.setBeautify(string);
        FaceStickerBean faceStickerBean = param.LJ;
        editReportModel.setPropReqId(faceStickerBean != null ? faceStickerBean.getRecId() : null);
        RecordRatioApiComponent recordRatioApiComponent = param.LJIIJ;
        if (recordRatioApiComponent != null) {
            editReportModel.setShootRatio(Integer.valueOf(recordRatioApiComponent.M40() == Ratio.RATIO_3_TO_4 ? 34 : 916));
        }
        intent.putExtra("extra_is_album_single_choice_mode", shortVideoContext4.c5);
        if (TextUtils.equals(shortVideoContext4.getEditReportModel().getEnterFrom(), "open_platform_share")) {
            Serializable serializable2 = shortVideoContext4.f12355O;
            if (serializable2 != null) {
                intent.putExtra("extra_share_context", serializable2);
            }
        } else if (TextUtils.equals(shortVideoContext4.getEditReportModel().getShootWay(), "album_tab_upload") || TextUtils.equals(shortVideoContext4.getEditReportModel().getShootWay(), "fast_shoot_more")) {
            intent.putExtra("auto_add_text", (String) null);
            intent.putExtra("media_width", 0);
            intent.putExtra("media_height", 0);
        }
        intent.putExtra("creation_id", shortVideoContext4.F);
        intent.putExtra("shoot_mode", shortVideoContext4.x2);
        intent.putExtra("origin", param.LIZLLL ? 1 : 0);
        intent.putExtra("task_id", shortVideoContext4.V1);
        intent.putExtra("tag_id", shortVideoContext4.v2);
        intent.putExtra("comment_video_model", shortVideoContext4.s);
        intent.putExtra("extra_video_question_answer", shortVideoContext4.f12359t);
        String prePage = shortVideoContext4.LJIILJJIL().getPrePage();
        if (prePage != null) {
            intent.putExtra("extra_perf_pre_page", prePage);
        }
        Long startTime = shortVideoContext4.LJIILJJIL().getStartTime();
        if (startTime != null) {
            intent.putExtra("extra_start_enter_edit_page", startTime.longValue());
        }
        intent.putExtra("extra_start_enter_edit_reason", "take_photo");
        intent.putExtra("image_filter_id_from_external", shortVideoContext4.C6);
        intent.putExtra("prop_search_params", shortVideoContext4.T4);
        FaceStickerBean faceStickerBean2 = param.LJ;
        if (faceStickerBean2 != null) {
            intent.putExtra("sticker_id", String.valueOf(faceStickerBean2.getStickerId()));
            String tabType = faceStickerBean2.getTabType();
            if (tabType == null) {
                tabType = "";
            }
            intent.putExtra("extra_key_sticker_tab_type_mob", tabType);
            String customizedPropId = faceStickerBean2.getCustomizedPropId();
            if (customizedPropId != null && (StringsKt__StringsKt.isBlank(customizedPropId) ^ true)) {
                CustomizedPropInfo customizedPropInfo = new CustomizedPropInfo();
                customizedPropInfo.setTemplatePropId(faceStickerBean2.getTemplatePropId());
                customizedPropInfo.setCustomizedPropId(faceStickerBean2.getCustomizedPropId());
                customizedPropInfo.setCustomizedPropIconPath(faceStickerBean2.getCustomizedPropIconPath());
                customizedPropInfo.setCustomizedPropPath(faceStickerBean2.getCustomizedPropPath());
                customizedPropInfo.setDiyType(faceStickerBean2.getDiyType());
                customizedPropInfo.setBusinessExtra(faceStickerBean2.getCustomizedBuzExtra());
                intent.putExtra("customized_prop_info", CollectionsKt__CollectionsKt.arrayListOf(customizedPropInfo));
            } else if (C0RQX.LJIJJ(faceStickerBean2)) {
                CustomizedPropInfo customizedPropInfo2 = new CustomizedPropInfo();
                customizedPropInfo2.setTemplatePropId(String.valueOf(faceStickerBean2.getStickerId()));
                customizedPropInfo2.setDiyType("template");
                intent.putExtra("customized_prop_info", CollectionsKt__CollectionsKt.arrayListOf(customizedPropInfo2));
            }
            String mentionUserInfo = faceStickerBean2.getMentionUserInfo();
            if (mentionUserInfo != null && mentionUserInfo.length() > 0) {
                intent.putStringArrayListExtra("extra_sticker_mention", CollectionsKt__CollectionsKt.arrayListOf(mentionUserInfo));
            }
            StickerInfo stickerInfo = new StickerInfo(faceStickerBean2.getPropSource(), faceStickerBean2.getGradeKey(), faceStickerBean2.getRecId(), faceStickerBean2.isMobileEffect(), false, null, true);
            stickerInfo.setMParentStickerId(faceStickerBean2.getParentId());
            stickerInfo.setImprPosition(String.valueOf(param.LJIIZILJ));
            stickerInfo.setMusicBeatSticker(C699860RQn.LJIJI(faceStickerBean2));
            stickerInfo.setWelfareActivityId(C699860RQn.LJII(faceStickerBean2.getExtra(), "welfare_activity_id"));
            stickerInfo.setGameTypeSticker(C699860RQn.LJIIJ(faceStickerBean2));
            stickerInfo.setTabType(faceStickerBean2.getTabType());
            Integer source = stickerInfo.getSource();
            stickerInfo.setOriginalSticker(source != null && source.intValue() == 1);
            stickerInfo.setAudioGraphOutput(C0R6P.LIZIZ(faceStickerBean2.getSdkExtra()));
            stickerInfo.setPropProvider(faceStickerBean2.getPropProvider());
            stickerInfo.setPropZipSize(faceStickerBean2.getPropZipSize());
            stickerInfo.setBizExtra(faceStickerBean2.getBizExtra());
            intent.putExtra("sticker_info", stickerInfo);
            intent.putExtra("provider", faceStickerBean2.getPropProvider());
            intent.putExtra("zip_size", faceStickerBean2.getPropZipSize());
        }
        String str3 = param.LJIILIIL;
        MusicModel musicModel = param.LJIIL;
        if (str3 != null && musicModel != null) {
            intent.putExtra(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str3);
            intent.putExtra("music_model", param.LJIIL);
            intent.putExtra("id", musicModel.getMusicId());
            if (!param.LIZLLL) {
                intent.putExtra("is_photo_mv_music", shortVideoContext4.v1);
            }
            intent.putExtra("key_need_clean_music_when_back", !param.LJIILJJIL);
        }
        intent.putExtra("workspace", shortVideoContext4.b.j);
        intent.putExtra("extra_request_code", 12346);
        intent.putExtra("from_prop_effect_id", shortVideoContext4.m5);
        intent.putExtra("from_customized_id", shortVideoContext4.n5);
        intent.putExtra("from_prop_effect_parent_id", shortVideoContext4.o5);
        FaceStickerBean faceStickerBean3 = param.LJ;
        if (faceStickerBean3 == null || !Intrinsics.areEqual(C0RXB.LIZIZ(shortVideoContext4, faceStickerBean3), Boolean.TRUE)) {
            str = "0";
        }
        intent.putExtra("is_default_prop", str);
        intent.putExtra("is_default_content", shortVideoContext4.q5);
        intent.putExtra("is_from_diy_prop", shortVideoContext4.r5);
        intent.putExtra("extra_plus_icon_type", shortVideoContext4.d5);
        BeautyModel beautyModel = new BeautyModel(null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, new ArrayList(), 0, 0, -1, new ArrayList(), null);
        beautyModel.setFaceBeauty(com.ss.android.ugc.aweme.property.BeautyModel.LIZ());
        BeautyMetadata beautyMetadata = param.LJI;
        if (beautyMetadata != null) {
            beautyModel.setBeautyMetaData(CollectionsKt__CollectionsKt.mutableListOf(beautyMetadata));
        }
        beautyModel.setBeautyType(shortVideoContext4.b.H);
        C702560RaN.LJIJI(intent, beautyModel);
        BeautifySegmentInfo beautifySegmentInfo = shortVideoContext4.T2;
        if (beautifySegmentInfo != null) {
            C702560RaN.LJJII(intent, beautifySegmentInfo);
        }
        intent.putExtra("face_beauty", com.ss.android.ugc.aweme.property.BeautyModel.LIZ());
        intent.putExtra("extra_av_camera_ids", String.valueOf(param.LIZJ.P2));
        FilterBean filterBean = param.LJII;
        if (filterBean == null || (enName = filterBean.getEnName()) == null) {
            enName = "";
        }
        intent.putExtra("filter_lables", enName);
        FilterBean filterBean2 = param.LJII;
        if (filterBean2 == null || (enterMethod = filterBean2.getEnterMethod()) == null) {
            enterMethod = "";
        }
        intent.putExtra("record_filter_enter_method", enterMethod);
        FilterBean filterBean3 = param.LJII;
        if (filterBean3 == null || (string2 = Integer.valueOf(filterBean3.getId()).toString()) == null) {
            string2 = "";
        }
        intent.putExtra("filter_ids", string2);
        intent.putExtra("contribution_hot_spot", shortVideoContext4.Z4);
        intent.putExtra("micro_app_info", shortVideoContext4.k4);
        intent.putExtra("enter_from_sing_song_and_is_image_beat", shortVideoContext4.q4);
        Parcelable parcelableLJIIJJI = param.LIZJ.LJIIJJI();
        if (parcelableLJIIJJI != null) {
            intent.putExtra("extra_live_photo_model", parcelableLJIIJJI);
        }
        intent.putExtra("groot_sticker_model", shortVideoContext4.Y5);
        intent.putExtra("shoot_previous_page", shortVideoContext4.b4);
        intent.putExtra("live_notice_struct", shortVideoContext4.v);
        intent.putExtra("smart_scan_params", shortVideoContext4.Z5);
        intent.putExtra("smart_scan_camera_recognition", shortVideoContext4.c6);
        intent.putExtra("smart_scan_record_treated_as_groot_data", shortVideoContext4.d6);
        intent.putExtra("record_groot_data", shortVideoContext4.b6);
        Parcelable parcelable = shortVideoContext4.j5;
        if (parcelable != null) {
            intent.putExtra("EXTRA_PUBLISH_EXTERNAL_MODEL", parcelable);
        }
        intent.putExtra("extra_ai_effect_text_sticker_model", shortVideoContext4.x5);
        BeautyModel beautyModel2 = new BeautyModel(null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, new ArrayList(), 0, 0, -1, new ArrayList(), null);
        beautyModel2.setFaceBeauty(com.ss.android.ugc.aweme.property.BeautyModel.LIZ());
        BeautyMetadata beautyMetadata2 = param.LJI;
        if (beautyMetadata2 != null) {
            beautyModel2.setBeautyMetaData(CollectionsKt__CollectionsKt.mutableListOf(beautyMetadata2));
        }
        beautyModel2.setBeautyType(shortVideoContext4.b.H);
        C702560RaN.LJIJI(intent, beautyModel2);
        intent.putExtra("poi_data_in_tools_line", shortVideoContext4.Q);
        C702680RaZ.LJII(intent, shortVideoContext4.L0);
        EditMusicModel editMusicModel = new EditMusicModel();
        if (str3 != null && musicModel != null) {
            String str4 = param.LJIILJJIL ? shortVideoContext4.g : "edit_page_auto_load";
            String json = GsonProtectorUtils.toJson(new Gson(), CollectionsKt__CollectionsJVMKt.listOf(musicModel.getMusicId()));
            editMusicModel.setPresetMusicSource(!param.LJIILJJIL ? 1 : 0);
            editMusicModel.setFirstStickerMusicIds(json);
            editMusicModel.setSelectedFrom(str4);
            editMusicModel.setDisableMusicModule(shortVideoContext4.B5);
            editMusicModel.setImportMusicId(shortVideoContext4.A5);
            editMusicModel.setMMusicRecType(shortVideoContext4.l);
        }
        editMusicModel.setUseMusicBeforeEdit(true);
        editMusicModel.setEnableMusicLoop(shortVideoContext4.b.E);
        if (shortVideoContext4.p != null && shortVideoContext4.q != null) {
            String musicId = musicModel != null ? musicModel.getMusicId() : null;
            Music music = shortVideoContext4.q;
            if (Intrinsics.areEqual(musicId, music != null ? music.getMid() : null)) {
                editMusicModel.setSingleSongMusic(shortVideoContext4.p);
                editMusicModel.setSingleSongMergedMusic(shortVideoContext4.q);
            }
        }
        if (!TextUtils.isEmpty(shortVideoContext4.r)) {
            editMusicModel.setSimilarMusicId(shortVideoContext4.r);
        }
        C702560RaN.LJJIFFI(intent, editMusicModel);
        EditChallengeModel editChallengeModel = new EditChallengeModel();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(C701500RWv.LIZ(shortVideoContext4));
        arrayList.addAll(C701500RWv.LIZJ(shortVideoContext4));
        List<AVChallenge> list = param.LJIIJJI;
        if (list != null && !((ArrayList) list).isEmpty()) {
            arrayList.addAll(param.LJIIJJI);
        }
        if (param.LJFF != null && (!r4.isEmpty())) {
            arrayList.addAll(param.LJFF);
        }
        editChallengeModel.setChallengeList(arrayList);
        editChallengeModel.setChallengeFromChallengePage(C701500RWv.LIZIZ(shortVideoContext4));
        editChallengeModel.setChallengeCenter(shortVideoContext4.P0);
        C702560RaN.LJIJJ(intent, editChallengeModel);
        C702560RaN.LJJIIJZLJL(intent, shortVideoContext4.LJIJJ());
        C702680RaZ.LJIIIZ(intent, shortVideoContext4.k5);
        C702680RaZ.LJIIJ(intent, shortVideoContext4.getSocialData());
        C702680RaZ.LJIIIIZZ(intent, shortVideoContext4.getEditReportModel());
        PublishModel publishModel = shortVideoContext4.getPublishModel();
        Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
        C702560RaN.LJJIIJ(intent, new C755540Tdd(publishModel).LIZIZ(shortVideoContext4));
        IntentExtKt.putComposerCreationData(intent, shortVideoContext4.U6);
        Parcelable parcelable2 = shortVideoContext4.h;
        if (parcelable2 != null) {
            Intrinsics.checkNotNull(parcelable2, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("extra_edit_page_slide_image_template", parcelable2);
        }
        Parcelable parcelable3 = shortVideoContext4.i;
        if (parcelable3 != null) {
            Intrinsics.checkNotNull(parcelable3, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("extra_edit_page_slide_generic_template", parcelable3);
        }
        Parcelable parcelable4 = shortVideoContext4.Y6;
        if (parcelable4 != null) {
            intent.putExtra("edit_page_insert_prop", parcelable4);
        }
        C701370RWi.LIZ(shortVideoContext4, intent, param.LIZLLL, param.LJ);
        if (singleImageCoverBitmapData != null) {
            intent.putExtra("key_choose_media_item_cover_bitmap_data", (Parcelable) singleImageCoverBitmapData);
        }
        C0RX0 c0rx02 = c0rx1.LIZ;
        ShortVideoContext shortVideoContext5 = c0rx02.LIZJ;
        int iMax = 5000;
        if (shortVideoContext5.d != null) {
            int i = shortVideoContext5.f;
            iMax = Math.max(Math.min((i <= 0 || Math.abs(shortVideoContext5.e - i) < 1000) ? shortVideoContext5.e : shortVideoContext5.f, 30000), 5000);
        } else {
            MusicModel musicModel2 = c0rx02.LJIIL;
            if (musicModel2 != null) {
                iMax = Math.max(Math.min(musicModel2.getDuration(), 30000), 5000);
            }
        }
        Size size = this.LIZJ;
        if (size == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageSize");
            size = null;
        }
        int i2 = size.width;
        Size size2 = this.LIZJ;
        if (size2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageSize");
            size2 = null;
        }
        long j = iMax;
        VideoFileInfo videoFileInfo = new VideoFileInfo(i2, size2.height, j, 30, 0, -1, -1, -1, 30, false, 0, 0);
        String strLIZ = C708550Rk2.LIZ("contact_video");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strLIZ);
        sb4.append(File.separator);
        sb4.append(C542850LAq.LJII(".mp4"));
        String strRelease = StringBuilderCache.release(sb4);
        Size size3 = this.LIZJ;
        if (size3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageSize");
            size3 = null;
        }
        int i3 = size3.width;
        Size size4 = this.LIZJ;
        if (size4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageSize");
            size4 = null;
        }
        Size size5 = null;
        Parcelable parcelableLIZ = new C701970RYq(i3, size4.height, 12).LIZ(new EditVideoSegment(strRelease, null, videoFileInfo));
        Intrinsics.checkNotNull(parcelableLIZ, "null cannot be cast to non-null type android.os.Parcelable");
        intent.putExtra("extra_edit_preview_info", parcelableLIZ);
        MediaModel mediaModel2 = c0rx1.LJ;
        if (mediaModel2 != null) {
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
            int[] displayResolution2 = mediaModel2.getDisplayResolution();
            arrayList2.add(new ImportVideoInfo(displayResolution2[0], displayResolution2[1], 0, 0, "0", mediaModel2.getDuration(), mediaModel2.getDuration(), null, null, null, null, 0, 1.0f, mediaModel2.getFileLocalUriPath(), null, false));
            intent.putParcelableArrayListExtra("extra_import_video_info_list", arrayList2);
        }
        if (pair.getFirst().intValue() == pair.getSecond().intValue()) {
            C0L96 c0l96 = PhotoCanvasBackground.Companion;
            int iIntValue = pair.getFirst().intValue();
            c0l96.getClass();
            photoCanvasBackgroundLIZIZ = C0L96.LIZ(iIntValue);
        } else {
            C0L96 c0l962 = PhotoCanvasBackground.Companion;
            int iIntValue2 = pair.getFirst().intValue();
            int iIntValue3 = pair.getSecond().intValue();
            c0l962.getClass();
            photoCanvasBackgroundLIZIZ = C0L96.LIZIZ(iIntValue2, iIntValue3);
        }
        List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(new CanvasSegment(path, 0L, j));
        int i4 = c0rx1.LJFF;
        Size size6 = this.LIZJ;
        if (size6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageSize");
            size6 = null;
        }
        int i5 = size6.width;
        Size size7 = this.LIZJ;
        if (size7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageSize");
        } else {
            size5 = size7;
        }
        int i6 = size5.height;
        ArrayList arrayList3 = new ArrayList();
        C0RX1 c0rx12 = this.LIZ;
        if (!Intrinsics.areEqual(c0rx12.LIZJ, c0rx12.LIZIZ)) {
            String str5 = this.LIZ.LIZJ;
            Intrinsics.checkNotNull(str5);
            arrayList3.add(str5);
        }
        CanvasVideoData canvasVideoData = new CanvasVideoData(listListOf2, photoCanvasBackgroundLIZIZ, new CanvasExtra(0, i4, i5, i6, iMax, 0.25f, 10.0f, false, null, null, null, new CanvasGesture(true, true, true, true, 2), arrayList3, CollectionsKt__CollectionsKt.emptyList(), null), null, false, null);
        if (c0rx1.LIZIZ.length() > 0) {
            canvasVideoData.setPhotoPath(CollectionsKt__CollectionsJVMKt.listOf(c0rx1.LIZIZ));
        }
        if (StringExtKt.isNotNullOrEmpty(c0rx1.LJIIIZ) && !intent.hasExtra("sticker_id")) {
            intent.putExtra("sticker_id", c0rx1.LJIIIZ);
        }
        if (f != 1.0f) {
            CanvasFilterParam canvasFilterParam = new CanvasFilterParam();
            canvasFilterParam.setScaleFactor(f);
            canvasFilterParam.setClipIndex(0);
            canvasVideoData.putTransform(canvasFilterParam);
        }
        c0rx1.LIZ.LIZJ.C3 = canvasVideoData;
        intent.putExtra("extra_photo_canvas_data", canvasVideoData);
        FragmentActivity fragmentActivity = c0rx1.LIZ.LIZ;
        Function1<Boolean, Unit> function1 = c0rx1.LJII;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        intent.putExtra("unmodifiable_publish_params", c0rx1.LIZ.LIZJ.k);
        InterfaceC692890Qzs interfaceC692890Qzs = c0rx1.LIZ.LJIIIZ;
        if (interfaceC692890Qzs == null || (((Boolean) interfaceC692890Qzs.d81().getValue()).booleanValue() && ((Boolean) interfaceC692890Qzs.xb0().getValue()).booleanValue())) {
            intent.putStringArrayListExtra("showed_effects_ids_in_record_page", c0rx1.LIZ.LIZJ.V2);
            intent.putExtra("extra_edit_start_activity_time", System.currentTimeMillis());
            LIZLLL(fragmentActivity, intent);
        } else {
            LIZ(new PhotoCanvasEnterEditNextImpl$onSuccess$4$1(interfaceC692890Qzs), interfaceC692890Qzs.d81(), fragmentActivity, intent);
            LIZ(new PhotoCanvasEnterEditNextImpl$onSuccess$4$2(interfaceC692890Qzs), interfaceC692890Qzs.xb0(), fragmentActivity, intent);
        }
    }

    public final Observable<Unit> LIZIZ() {
        Observable<Unit> observableObserveOn = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.familiar.canvas.PhotoCanvasEnterEditNextImpl$loadMusic$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Unit> e) {
                Intrinsics.checkNotNullParameter(e, "e");
                PhotoCanvasEnterEditNextImpl photoCanvasEnterEditNextImpl = this.LIZ;
                photoCanvasEnterEditNextImpl.LIZLLL.observe(photoCanvasEnterEditNextImpl.LIZ.LIZ.LIZ, new C03GF(new ALambdaS890S0100000_6(e, (ObservableEmitter<Unit>) 687)));
            }
        }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0220  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            Method dump skipped, instructions count: 592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.canvas.PhotoCanvasEnterEditNextImpl.LJFF():void");
    }

    public PhotoCanvasEnterEditNextImpl(C0RX1 param, SingleImageCoverBitmapData singleImageCoverBitmapData) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ = param;
        this.LIZIZ = singleImageCoverBitmapData;
        this.LIZLLL = new MutableLiveData<>();
        this.LJFF = param.LIZ;
        this.LJI = new ArrayList();
    }

    public final void LIZLLL(final FragmentActivity fragmentActivity, final Intent intent) {
        Lifecycle lifecycle;
        Lifecycle lifecycle2;
        Lifecycle.State currentState;
        LifecycleOwner lifecycleOwner = this.LJFF.LIZIZ;
        if (lifecycleOwner != null && (lifecycle2 = lifecycleOwner.getLifecycle()) != null && (currentState = lifecycle2.getCurrentState()) != null && currentState.isAtLeast(Lifecycle.State.RESUMED)) {
            LJ(fragmentActivity, intent);
            return;
        }
        LifecycleOwner lifecycleOwner2 = this.LJFF.LIZIZ;
        if (lifecycleOwner2 == null || (lifecycle = lifecycleOwner2.getLifecycle()) == null) {
            return;
        }
        lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0RX2
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner3, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                Lifecycle lifecycle3;
                LifecycleOwner lifecycleOwner3 = this.a.LJFF.LIZIZ;
                if (lifecycleOwner3 != null && (lifecycle3 = lifecycleOwner3.getLifecycle()) != null) {
                    lifecycle3.removeObserver(this);
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                Lifecycle lifecycle3;
                this.a.LJ(fragmentActivity, intent);
                LifecycleOwner lifecycleOwner3 = this.a.LJFF.LIZIZ;
                if (lifecycleOwner3 != null && (lifecycle3 = lifecycleOwner3.getLifecycle()) != null) {
                    lifecycle3.removeObserver(this);
                }
            }
        });
    }

    public final void LJ(FragmentActivity fragmentActivity, Intent intent) {
        long jLongValue;
        Long l;
        ShortVideoContext shortVideoContext = this.LJFF.LIZJ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (shortVideoContext != null) {
            shortVideoContext.LJJI().setAssembleIntentEndTime(jCurrentTimeMillis);
        }
        ShortVideoContext shortVideoContext2 = this.LJFF.LIZJ;
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (shortVideoContext2 != null) {
            ShootStageModel shootStageModelLJJI = shortVideoContext2.LJJI();
            if (shootStageModelLJJI.isParamValid()) {
                intent.putExtra("extra_shoot_stage_model", (Serializable) shootStageModelLJJI);
            }
        }
        AVPerformance.a.step("av_video_edit_first_frame", "goEditActivityStart");
        Bundle extras = intent.getExtras();
        Object obj = null;
        if (extras != null) {
            obj = extras.get("extra_start_enter_edit_page");
        }
        if ((obj instanceof Long) && (l = (Long) obj) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        C0RXM c0rxm = C0RXM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("photo_take | Total timeCost:");
        sb.append(System.currentTimeMillis() - jLongValue);
        C1G59.LIZJ(c0rxm, StringBuilderCache.release(sb));
        this.LIZ.LJIIIIZZ.invoke(intent);
        fragmentActivity.overridePendingTransition(R.anim.__res_0x7f01001f, R.anim.__res_0x7f01001f);
    }

    public final void LIZ(final Function1<? super Boolean, Unit> function1, final C689040Qtf<Boolean> c689040Qtf, final FragmentActivity fragmentActivity, final Intent intent) {
        if (c689040Qtf.getValue().booleanValue()) {
            return;
        }
        function1.invoke(Boolean.TRUE);
        ((ArrayList) this.LJI).add(c689040Qtf);
        c689040Qtf.observe(fragmentActivity, new C08VT<Boolean>() { // from class: X.0RKA
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                    c689040Qtf.LIZ(this);
                    ((ArrayList) this.LJI).remove(c689040Qtf);
                    PhotoCanvasEnterEditNextImpl photoCanvasEnterEditNextImpl = this;
                    Function1<Boolean, Unit> function12 = function1;
                    FragmentActivity fragmentActivity2 = fragmentActivity;
                    Intent intent2 = intent;
                    if (!(!((ArrayList) photoCanvasEnterEditNextImpl.LJI).isEmpty())) {
                        function12.invoke(Boolean.FALSE);
                        photoCanvasEnterEditNextImpl.LIZLLL(fragmentActivity2, intent2);
                    }
                }
            }
        });
    }
}
