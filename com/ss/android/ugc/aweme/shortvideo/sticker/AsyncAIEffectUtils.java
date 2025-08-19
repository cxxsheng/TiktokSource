package com.ss.android.ugc.aweme.shortvideo.sticker;

import X.C0GE0;
import X.C0JX2;
import X.C0L8U;
import X.C0RQX;
import X.C0RZS;
import X.C1G59;
import X.C2268221DjV;
import X.C677850Qbc;
import X.C701500RWv;
import X.C701620RXh;
import X.C701690RXo;
import X.C702560RaN;
import X.C702680RaZ;
import X.C755540Tdd;
import X.InterfaceC687550QrG;
import X.InterfaceC697230RGk;
import X.InterfaceC701520RWx;
import X.InterfaceC765020Tsv;
import X.RunnableC701510RWw;
import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.creativex.recorder.sticker.core.StickerCoreApiExtensionsKt;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordScene;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerModule;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import com.ss.ugc.aweme.creative.PublishModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS425S0000000_12;
import kotlin.jvm.internal.ALambdaS141S1200000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class AsyncAIEffectUtils {
    public static String LJII;
    public static volatile int LJIIIIZZ;
    public static final AsyncAIEffectUtils LIZ = new AsyncAIEffectUtils();
    public static volatile String LIZIZ = "";
    public static volatile String LIZJ = "";
    public static String LIZLLL = "";
    public static String LJ = "";
    public static volatile String LJFF = "";
    public static String LJI = "";
    public static boolean LJIIIZ = true;
    public static final RunnableC701510RWw LJIIJ = RunnableC701510RWw.a;
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(434));

    public static boolean LJFF(ShortVideoContext shortVideoContext) {
        String shootWay;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        String shootWay2 = null;
        if (shortVideoContext != null && (editReportModel2 = shortVideoContext.getEditReportModel()) != null) {
            shootWay = editReportModel2.getShootWay();
        } else {
            shootWay = null;
        }
        if (!TextUtils.equals(shootWay, "duet")) {
            if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
                shootWay2 = editReportModel.getShootWay();
            }
            if (!TextUtils.equals(shootWay2, "duet_page")) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void LJ(AIGCStickerModel model, InterfaceC701520RWx interfaceC701520RWx) {
        Intrinsics.checkNotNullParameter(model, "model");
        Lazy lazy = LJIIJJI;
        if (!((C0JX2) lazy.getValue()).getLoadingActivityService().w7()) {
            if (interfaceC701520RWx != null) {
                interfaceC701520RWx.LIZ(false);
                return;
            }
            return;
        }
        if (model.getTaskStatus() == 3) {
            if (!((C0JX2) lazy.getValue()).getLoadingActivityService().w7()) {
                if (interfaceC701520RWx != null) {
                    interfaceC701520RWx.LIZ(false);
                    return;
                }
                return;
            } else {
                ((C0JX2) lazy.getValue()).getLoadingActivityService().x7();
                if (interfaceC701520RWx != null) {
                    interfaceC701520RWx.LIZ(true);
                }
            }
        } else {
            ((C0JX2) lazy.getValue()).getLoadingActivityService().t7();
        }
        LIZLLL = "";
        LJFF = "";
        LJI = "";
        LJ = "";
        LJII = null;
        LJIIIIZZ = 0;
        LIZIZ = "";
        LIZJ = "";
    }

    public static void LJI(Activity activity, String msg) {
        C0RZS c0rzsLJIILLIIL;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (activity == null) {
            activity = ActivityStack.getValidTopActivity();
        }
        if (LJIIIZ) {
            LJIIIZ = false;
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AsyncAIEffectUtils_showToast");
            transmitHandler.postDelayed(LJIIJ, PageSessionHandleDelay.DEFAULT);
            InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ != null && (c0rzsLJIILLIIL = interfaceC765020TsvLIZ.LJIILLIIL()) != null) {
                Intrinsics.checkNotNull(activity);
                if (c0rzsLJIILLIIL.isRecordActivity(activity)) {
                    Intrinsics.checkNotNull(activity);
                    C677850Qbc c677850Qbc = new C677850Qbc();
                    c677850Qbc.LIZ.LIZ = msg;
                    CreativeStyleToastFactory.LIZ(activity, c677850Qbc).show();
                }
            }
        }
    }

    public static void LIZLLL(AppCompatActivity appCompatActivity, Effect effect, String state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (effect == null || !C0RQX.LJIILL(effect)) {
            return;
        }
        ToolsExtKt.runInUIThread(new ALambdaS141S1200000_12(appCompatActivity, effect, state, 12));
    }

    public static Intent LIZJ(Effect effect, ObjectContainer objectContainer, ShortVideoContext shortVideoContext) {
        List<AVChallenge> listLIZ;
        String musicId;
        IStickerModule iStickerModule;
        FlashMobExtraData flashMobExtraData;
        InteractStickerStruct flashMobStruct;
        String recId;
        String effectId;
        Intent intent = new Intent();
        if (effect != null && (effectId = effect.getEffectId()) != null) {
            intent.putExtra("sticker_id", effectId);
        }
        if (shortVideoContext != null) {
            EditReportModel editReportModel = shortVideoContext.getEditReportModel();
            if (editReportModel != null) {
                intent.putExtra("shoot_way", editReportModel.getShootWay());
                intent.putExtra("shoot_enter_from", editReportModel.getShootEnterFrom());
                StickerInfo stickerInfo = new StickerInfo();
                stickerInfo.setImprPosition(editReportModel.getPropImprPosition());
                intent.putExtra("sticker_info", stickerInfo);
                intent.putExtra("prop_list", RecordScene.LJIIL(shortVideoContext.b.g));
                intent.putExtra("is_default_prop", editReportModel.isDefaultProp());
                intent.putExtra("prop_selected_from", editReportModel.getPropSelectedFrom());
                if (effect == null || (recId = effect.getRecId()) == null) {
                    recId = "0";
                }
                intent.putExtra("prop_req_id", recId);
            }
            CommerceModel commerceModel = shortVideoContext.L0;
            if (commerceModel != null) {
                intent.putExtra("EXTRA_PUBLISH_COMMERCE_MODEL", (Parcelable) commerceModel);
            }
            CommentVideoModel commentVideoModel = shortVideoContext.s;
            if (commentVideoModel != null) {
                intent.putExtra("comment_video_model", commentVideoModel);
            }
            if (C0L8U.LIZ()) {
                EditReportModel editReportModel2 = shortVideoContext.getEditReportModel();
                if (editReportModel2 != null && (flashMobStruct = editReportModel2.getFlashMobStruct()) != null) {
                    intent.putExtra("flash_mob_model", (Serializable) flashMobStruct);
                }
                EditReportModel editReportModel3 = shortVideoContext.getEditReportModel();
                if (editReportModel3 != null && (flashMobExtraData = editReportModel3.getFlashMobExtraData()) != null) {
                    intent.putExtra("flash_mob_extra_data", (Parcelable) flashMobExtraData);
                }
            }
            C702680RaZ.LJIIIIZZ(intent, shortVideoContext.getEditReportModel());
            String mid = null;
            if (objectContainer != null && (iStickerModule = (IStickerModule) objectContainer.LJIILIIL(null, InterfaceC697230RGk.class)) != null) {
                listLIZ = StickerCoreApiExtensionsKt.LIZ(iStickerModule);
            } else {
                listLIZ = null;
            }
            EditChallengeModel editChallengeModel = new EditChallengeModel();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(C701500RWv.LIZ(shortVideoContext));
            arrayList.addAll(C701500RWv.LIZJ(shortVideoContext));
            if (listLIZ != null && !listLIZ.isEmpty()) {
                arrayList.addAll(listLIZ);
            }
            editChallengeModel.setChallengeCenter(shortVideoContext.P0);
            editChallengeModel.setChallengeList(arrayList);
            editChallengeModel.setChallengeFromChallengePage(C701500RWv.LIZIZ(shortVideoContext));
            C702560RaN.LJIJJ(intent, editChallengeModel);
            PublishModel publishModel = shortVideoContext.getPublishModel();
            Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
            C755540Tdd c755540Tdd = new C755540Tdd(publishModel);
            c755540Tdd.LJ(shortVideoContext.k4);
            c755540Tdd.LIZJ(null, shortVideoContext.b2);
            c755540Tdd.LJFF(shortVideoContext.p2);
            c755540Tdd.LIZLLL(shortVideoContext.s);
            C702560RaN.LJJIIJ(intent, c755540Tdd.LIZ());
            ShortVideoSegments shortVideoSegmentsLIZLLL = shortVideoContext.LIZLLL();
            Intrinsics.checkNotNullExpressionValue(shortVideoSegmentsLIZLLL, "getAllShootingSegments(...)");
            EditMusicModel editMusicModelLIZJ = C701620RXh.LIZJ(shortVideoContext, shortVideoSegmentsLIZLLL);
            if (shortVideoContext.p != null && shortVideoContext.q != null) {
                AVMusic aVMusic = C701690RXo.LJ().LIZ;
                if (aVMusic != null) {
                    musicId = aVMusic.getMusicId();
                } else {
                    musicId = null;
                }
                Music music = shortVideoContext.q;
                if (music != null) {
                    mid = music.getMid();
                }
                if (Intrinsics.areEqual(musicId, mid)) {
                    editMusicModelLIZJ.setSingleSongMusic(shortVideoContext.p);
                    editMusicModelLIZJ.setSingleSongMergedMusic(shortVideoContext.q);
                }
            }
            C702560RaN.LJJIFFI(intent, editMusicModelLIZJ);
            intent.putExtra("workspace", shortVideoContext.b.j);
            if (shortVideoContext.LJJJ()) {
                intent.putExtra("music_start", shortVideoContext.b.f12347t);
            }
        }
        return intent;
    }

    public final int LIZ(Effect effect, Activity activity, ShortVideoContext shortVideoContext, InterfaceC687550QrG interfaceC687550QrG, boolean z, boolean z2) {
        Boolean bool;
        ICaptureSessionProtoService iCaptureSessionProtoServiceL0;
        IMediaController mediaController;
        ICaptureSessionProtoService iCaptureSessionProtoServiceL02;
        IEffectController effectController = null;
        if (effect == null || !C0RQX.LJIILL(effect)) {
            bool = Boolean.TRUE;
        } else {
            IExternalService.Companion companion = IExternalService.Companion;
            String currentAIGCTaskId = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).aigcStickerService().getCurrentAIGCTaskId();
            if (currentAIGCTaskId != null && IExternalService.Companion.getOrDefault$default(companion, null, 1, null).aigcStickerService().getAIGCTaskStatus(currentAIGCTaskId) == 1) {
                if (z) {
                    getClass();
                    LJI(activity, "已有效果生成中，生成后通知你");
                }
                C1G59.LJIILIIL(C0GE0.LIZIZ, "task is generate");
                bool = Boolean.FALSE;
            } else if (LJIIIIZZ == 1) {
                if (z) {
                    LJI(activity, "已有任务上传中，请稍后再试");
                }
                C1G59.LJIILIIL(C0GE0.LIZIZ, "task is start");
                bool = Boolean.FALSE;
            } else if (LJFF(shortVideoContext)) {
                if (z) {
                    LJI(activity, "该特效不支持合拍");
                }
                bool = Boolean.FALSE;
            } else {
                bool = null;
            }
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return -1;
        }
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            return 1;
        }
        if (bool == null) {
            if (z2) {
                LJIIIIZZ = 1;
                if (interfaceC687550QrG != null && (iCaptureSessionProtoServiceL02 = interfaceC687550QrG.l0()) != null) {
                    effectController = iCaptureSessionProtoServiceL02.getEffectController();
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("interface", "AIPropAsyncEvent");
                jSONObject.put("state", 1);
                jSONObject.put("body", new JSONObject().put("type", 0));
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                if (effectController != null) {
                    effectController.LIZJ(41, 41L, 0L, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                C1G59.LJIILIIL(C0GE0.LIZIZ, "send effect msg: take photo");
            }
            if (interfaceC687550QrG != null && (iCaptureSessionProtoServiceL0 = interfaceC687550QrG.l0()) != null && (mediaController = iCaptureSessionProtoServiceL0.getMediaController()) != null) {
                IMediaController.DefaultImpls.shotScreen$default(mediaController, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, false, true, false, AFLambdaS425S0000000_12.get$arr$(26), 20, null);
            }
            C1G59.LIZJ(C0GE0.LIZIZ, "need to jump loading page");
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }
}
