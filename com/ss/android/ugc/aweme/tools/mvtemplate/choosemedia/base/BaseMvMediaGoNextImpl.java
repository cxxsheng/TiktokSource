package com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.base;

import X.AnonymousClass0154;
import X.C11HA;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C619602Nb;
import X.C699860RQn;
import X.C701330RWe;
import X.C701500RWv;
import X.C701690RXo;
import X.C701930RYm;
import X.C702560RaN;
import X.C702680RaZ;
import X.C708300Rjd;
import X.C708310Rje;
import X.C708630RkA;
import X.C755540Tdd;
import X.C756220Tej;
import X.InterfaceC679930Qey;
import X.InterfaceC708140RjN;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.mvtheme.BirthdayBlessMvParam;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo;
import com.ss.android.ugc.aweme.services.composer.IntentExtKt;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.smartvideo.MvMobData;
import com.ss.android.ugc.aweme.tools.cutsamemv.imuse.TemplateMonitor;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.MvMediaRgbaModeGoNextImpl;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.EnterOldEditPageMarker;
import com.ss.android.ugc.tools.utils.InterceptEnterOldEditPage;
import com.ss.ugc.aweme.creative.PublishModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class BaseMvMediaGoNextImpl implements InterfaceC708140RjN {
    public final FragmentActivity a;
    public final MvThemeData b;
    public final List<? extends AVChallenge> c;
    public final ShortVideoContext d;
    public final Bundle e;
    public boolean f;
    public long g;
    public long h;
    public ArrayList<MediaModel> i;
    public InterfaceC679930Qey j;
    public final Lazy k;

    public boolean LIZLLL() {
        return true;
    }

    @Override // X.InterfaceC708140RjN
    public void LIZ(MvCreateVideoData videoData) {
        Intrinsics.checkNotNullParameter(videoData, "videoData");
        this.g = System.currentTimeMillis();
        if (!LIZLLL()) {
            return;
        }
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        if (this.b.l) {
            creativeStyleProgressBuilder.LIZ.LIZJ = this.a.getString(R.string.__res_0x7f1100cc);
        } else {
            creativeStyleProgressBuilder.LIZ.LIZJ = this.a.getString(R.string.__res_0x7f11837e);
        }
        InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(this.a, 1511, creativeStyleProgressBuilder);
        interfaceC679930QeyLIZ.show();
        this.j = interfaceC679930QeyLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    public void LIZJ(MvCreateVideoData videoData, List<MvSourceItemInfo> mediaLogInfos) {
        String effectId;
        String effectId2;
        String resourceId;
        boolean z;
        EditMusicModel editMusicModel;
        int i;
        String appId;
        int i2;
        String str;
        Intrinsics.checkNotNullParameter(videoData, "videoData");
        Intrinsics.checkNotNullParameter(mediaLogInfos, "mediaLogInfos");
        if (C708630RkA.LIZIZ(videoData).isEmpty()) {
            FragmentActivity fragmentActivity = this.a;
            CreativeStyleToastFactory.LIZJ(fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f114db4));
            return;
        }
        boolean z2 = 0;
        if (this.f) {
            if (this instanceof MvMediaRgbaModeGoNextImpl) {
                i2 = 2;
                str = "rgba";
            } else {
                i2 = 1;
                str = "image";
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.g;
            String strLIZJ = this.b.LIZJ();
            boolean z3 = this.b.l;
            if (videoData.getImageCount() != 0 && strLIZJ != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", jCurrentTimeMillis);
                    jSONObject.put("pictureCount", videoData.getImageCount());
                    jSONObject.put("needServer", z3);
                    jSONObject.put("shot_mv_pic_gen_mode", i2);
                    jSONObject.put("mvID", strLIZJ);
                    TerminalMonitor.monitorStatusRate("aweme_mv_generate_duration", 0, jSONObject);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.mv.ut.mvm", "moloati", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            CreativeMonitorExperiment.LJII("upload_event_next", new ALambdaS141S1100000_16(this, str, 64));
        }
        ArrayList<String> srcSelectMediaList = videoData.srcSelectMediaList;
        Intrinsics.checkNotNullExpressionValue(srcSelectMediaList, "srcSelectMediaList");
        ShortVideoContext shortVideoContext = this.d;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        String str2 = shortVideoContext.F;
        String string = null;
        if (str2 != null) {
            MicroAppModel microAppModel = shortVideoContext.k4;
            if (microAppModel != null) {
                appId = microAppModel.getAppId();
            } else {
                appId = "";
            }
            C2317371Fga.LJII.LJJJJJL().LJFF(str2, new C11HA(appId, false, false, 0L, 0L, false, 60), null);
        }
        Effect effect = this.b.a;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        C756220Tej.LIZ(2, effectId);
        Effect effect2 = this.b.a;
        if (effect2 != null) {
            effectId2 = effect2.getEffectId();
        } else {
            effectId2 = null;
        }
        C756220Tej.LIZ(7, effectId2);
        Effect effect3 = this.b.a;
        if (effect3 != null) {
            resourceId = effect3.getResourceId();
        } else {
            resourceId = null;
        }
        C756220Tej.LIZ(6, resourceId);
        MvThemeData selectMvData = this.b;
        List<? extends AVChallenge> list = this.c;
        ShortVideoContext shortVideoContext2 = this.d;
        long j = this.g;
        Intrinsics.checkNotNullParameter(selectMvData, "selectMvData");
        Intrinsics.checkNotNullParameter(shortVideoContext2, "shortVideoContext");
        Intent intent = new Intent();
        intent.putExtra("tools_intent_session_start_time", System.currentTimeMillis());
        AVUploadMiscInfoStruct aVUploadMiscInfoStruct = new AVUploadMiscInfoStruct();
        if (!TextUtils.isEmpty(selectMvData.LIZJ())) {
            aVUploadMiscInfoStruct.mvThemeId = selectMvData.LIZJ();
            Effect effect4 = selectMvData.a;
            if (effect4 != null) {
                aVUploadMiscInfoStruct.welfareActivityId = C699860RQn.LJII(effect4.getExtra(), "welfare_activity_id");
            }
            if (!C619602Nb.LIZ(selectMvData.LIZLLL())) {
                EditMusicModel editMusicModel2 = new EditMusicModel();
                editMusicModel2.setFirstStickerMusicIds(GsonProtectorUtils.toJson(new Gson(), selectMvData.LIZLLL()));
                C702560RaN.LJJIFFI(intent, editMusicModel2);
            }
            if (TextUtils.equals(selectMvData.LIZJ(), shortVideoContext2.t4)) {
                intent.putExtra("extra_bind_mv_id", shortVideoContext2.t4);
            }
        }
        if (selectMvData.A) {
            aVUploadMiscInfoStruct.mvThemeId = selectMvData.y;
            aVUploadMiscInfoStruct.mvName = selectMvData.LJ();
            aVUploadMiscInfoStruct.mvType = 12;
        }
        intent.putExtra("av_upload_struct", aVUploadMiscInfoStruct);
        BirthdayBlessMvParam birthdayBlessMvParam = selectMvData.v;
        if (birthdayBlessMvParam != null) {
            intent.putExtra("key_birthday_bless_mv_param", birthdayBlessMvParam);
        }
        intent.putExtra("key_mv_theme_data", videoData);
        intent.putExtra("key_mv_theme_enter", true);
        intent.putExtra("shoot_previous_page", shortVideoContext2.b4);
        if (videoData.isRedPacketMv) {
            z2 = 0;
            intent.putExtra("red_packet_video_info", (Parcelable) new RedPacketInfo(false, null, null, null, null, null, null, null, null, false, null, false, null));
        }
        C708300Rjd c708300RjdLIZ = C708310Rje.LIZ();
        EditPreviewInfo editPreviewInfoLIZ = new C701930RYm(c708300RjdLIZ.LIZ, c708300RjdLIZ.LIZIZ).LIZ(videoData);
        Intrinsics.checkNotNull(editPreviewInfoLIZ, "null cannot be cast to non-null type android.os.Parcelable");
        intent.putExtra("extra_edit_preview_info", (Parcelable) editPreviewInfoLIZ);
        intent.putExtra("creation_id", shortVideoContext2.F);
        intent.putExtra("origin", (int) z2);
        intent.putExtra("task_id", shortVideoContext2.V1);
        intent.putExtra("tag_id", shortVideoContext2.v2);
        intent.putExtra("comment_video_model", shortVideoContext2.s);
        QuestionInfoModel questionInfoModel = shortVideoContext2.f12359t;
        if (questionInfoModel != null) {
            intent.putExtra("extra_video_question_answer", questionInfoModel);
        }
        intent.putExtra("extra_start_enter_edit_page", j);
        if (C701690RXo.LJ().LIZ != null) {
            z = true;
        } else {
            z = false;
        }
        intent.putExtra("extra_mv_save_original_music", z);
        intent.putExtra("shoot_mode", shortVideoContext2.x2);
        if (videoData.mvType != 1 && shortVideoContext2.getMusicPath() != null) {
            intent.putExtra("extra_av_music_path_mv", shortVideoContext2.getMusicPath());
            intent.putExtra("extra_av_music_id_mv", shortVideoContext2.d);
        }
        EditReportModel editReportModel = shortVideoContext2.getEditReportModel();
        editReportModel.setContentType("mv");
        editReportModel.setContentSource("upload");
        PublishExternalModel publishExternalModel = shortVideoContext2.j5;
        if (publishExternalModel != null) {
            Intrinsics.checkNotNull(publishExternalModel, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("EXTRA_PUBLISH_EXTERNAL_MODEL", (Parcelable) publishExternalModel);
        }
        if (TextUtils.equals(shortVideoContext2.getEditReportModel().getEnterFrom(), "douplus")) {
            intent.putExtra("extra_mention_user_model", shortVideoContext2.v4);
        }
        intent.putExtra("extra_classics_mv_mode", true);
        intent.putExtra("extra_classics_mv_mode_resolution", AnonymousClass0154.LIZ().LIZIZ() ? 1 : 0);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mediaLogInfos, 10));
        int i3 = 0;
        for (Object obj : mediaLogInfos) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            MvSourceItemInfo mvSourceItemInfo = (MvSourceItemInfo) obj;
            arrayList.add(new ImportVideoInfo(mvSourceItemInfo.getWidth(), mvSourceItemInfo.getHeight(), z2, z2, String.valueOf(i3), 0L, 0L, null, null, null, null, z2, 1.0f, mvSourceItemInfo.getSource(), mvSourceItemInfo.getPhotoPath(), z2));
            i3 = i4;
        }
        intent.putParcelableArrayListExtra("extra_import_video_info_list", arrayList);
        intent.putExtra("live_notice_struct", (Serializable) shortVideoContext2.v);
        C701330RWe.LJJJJZ(intent, shortVideoContext2);
        intent.putExtra("poi_data_in_tools_line", shortVideoContext2.Q);
        if (!C619602Nb.LIZ(selectMvData.LIZLLL())) {
            editMusicModel = new EditMusicModel();
            editMusicModel.setFirstStickerMusicIds(GsonProtectorUtils.toJson(new Gson(), selectMvData.LIZLLL()));
        } else {
            editMusicModel = null;
        }
        C702560RaN.LJJIFFI(intent, editMusicModel);
        C702680RaZ.LJII(intent, shortVideoContext2.L0);
        C702680RaZ.LJIIIZ(intent, shortVideoContext2.k5);
        C702560RaN.LJJIIZ(intent, shortVideoContext2.LJJIFFI());
        EditChallengeModel editChallengeModel = new EditChallengeModel();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(C701500RWv.LIZ(shortVideoContext2));
        if (list != null && !list.isEmpty()) {
            arrayList2.addAll(list);
        }
        editChallengeModel.setChallengeList(arrayList2);
        editChallengeModel.setChallengeCenter(shortVideoContext2.P0);
        C702560RaN.LJIJJ(intent, editChallengeModel);
        PublishModel publishModel = shortVideoContext2.getPublishModel();
        Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
        C755540Tdd c755540Tdd = new C755540Tdd(publishModel);
        c755540Tdd.LIZJ(null, shortVideoContext2.b2);
        c755540Tdd.LJFF(shortVideoContext2.p2);
        c755540Tdd.LIZLLL(shortVideoContext2.s);
        C702560RaN.LJJIIJ(intent, c755540Tdd.LIZ());
        IntentExtKt.putComposerCreationData(intent, shortVideoContext2.U6);
        if (AnonymousClass0154.LIZ().LIZIZ()) {
            i = 1;
        } else {
            i = 0;
        }
        videoData.resRatio = i;
        String str3 = shortVideoContext2.e6;
        if (str3 != null) {
            intent.putExtra("extra_mv_entrance", str3);
        }
        Bundle bundle = this.e;
        if (bundle != null) {
            MvMobData mvMobData = new MvMobData(null, null, null, null, null, null);
            mvMobData.setMvSource(bundle.getString("mv_source"));
            mvMobData.setMvTab(bundle.getString("mv_tab"));
            mvMobData.setMvLocation(Integer.valueOf(bundle.getInt("mv_location")));
            mvMobData.setMvRequestId(bundle.getString("mv_request_id"));
            intent.putExtra("mv_mob_data", (Serializable) mvMobData);
            intent.putExtra("shoot_way", bundle.getString("shoot_way"));
        }
        Bundle bundle2 = this.b.w;
        if (bundle2 != null) {
            intent.putExtras(bundle2);
            if (InterceptEnterOldEditPage.LIZ("BaseMvMediaGoNextImpl#gotoEditPageOld")) {
                C2268221DjV.LIZ().LJIIZILJ().ce().LJIILLIIL(this.a, intent);
                C2268221DjV.LIZ().LJIIZILJ().LJJJJLL(this.a, intent, "BaseMvMediaGoNextImpl#gotoEditPageOld");
            }
        } else if (InterceptEnterOldEditPage.LIZ("BaseMvMediaGoNextImpl#gotoEditPageOld")) {
            Lazy lazy = EnterOldEditPageMarker.LIZ;
            EnterOldEditPageMarker.LIZJ("BaseMvMediaGoNextImpl#gotoEditPageOld", new IllegalAccessException("startVideoEditActivity"));
            C2268221DjV.LIZ().LJIIZILJ().LJJIJIIJI(this.a, intent);
        }
        this.f = z2;
        TemplateMonitor templateMonitor = TemplateMonitor.LIZ;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - this.g;
        ArrayList<MediaModel> arrayList3 = this.i;
        String mvId = videoData.mvId;
        Intrinsics.checkNotNullExpressionValue(mvId, "mvId");
        Bundle bundle3 = this.e;
        if (bundle3 != null) {
            string = bundle3.getString("mv_tab");
        }
        templateMonitor.LJII(true, jCurrentTimeMillis2, arrayList3, mvId, string, Integer.valueOf((int) z2), "");
    }

    public BaseMvMediaGoNextImpl(Bundle bundle, FragmentActivity activity, ShortVideoContext shortVideoContext, MvThemeData selectMvData, List list) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(selectMvData, "selectMvData");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.a = activity;
        this.b = selectMvData;
        this.c = list;
        this.d = shortVideoContext;
        this.e = bundle;
        this.f = true;
        this.j = CreativeStyleProgressFactory.LIZ(activity, 1511, new CreativeStyleProgressBuilder());
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(798));
    }
}
