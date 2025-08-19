package com.ss.android.ugc.aweme.shortvideo.ui.creationflow;

import X.AbstractC695140R8j;
import X.C01ZR;
import X.C0R1T;
import X.C0R5C;
import X.C0R5D;
import X.C0R8N;
import X.C0R8O;
import X.C0R8P;
import X.C0R9I;
import X.C0RXB;
import X.C0RXF;
import X.C0RXI;
import X.C0RXK;
import X.C0RXM;
import X.C0TKI;
import X.C0TO8;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C676810QZw;
import X.C695120R8h;
import X.C695130R8i;
import X.C695150R8k;
import X.C695160R8l;
import X.C695170R8m;
import X.C701330RWe;
import X.C701490RWu;
import X.C701620RXh;
import X.C701690RXo;
import X.C701920RYl;
import X.C702460RaD;
import X.C702490RaG;
import X.C702560RaN;
import X.C702680RaZ;
import X.C755540Tdd;
import X.C756630TfO;
import X.C756900Tfp;
import X.InterfaceC1393240mFb;
import X.InterfaceC690370Qvo;
import X.InterfaceC690940Qwj;
import X.InterfaceC739700StB;
import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import com.ss.android.ugc.aweme.draft.model.DefaultSelectStickerPoi;
import com.ss.android.ugc.aweme.draft.model.DraftEditTransferModel;
import com.ss.android.ugc.aweme.effect.AIEffectCaptionModel;
import com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.familiar.EditUiConfig;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.familiar.QuickPublishBtnConfig;
import com.ss.android.ugc.aweme.flow.RefactorStage;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.ktv.ReverberationData;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.property.EnterInfiniSafeSwitch;
import com.ss.android.ugc.aweme.services.composer.IntentExtKt;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.ClientCherEffectParam;
import com.ss.android.ugc.aweme.shortvideo.DuetContext;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.RetakeVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.AnchorNoteModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraEffectFrameItem;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraMentionUserModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordScene;
import com.ss.android.ugc.aweme.shortvideo.model.StickerPoiUtilsKt;
import com.ss.android.ugc.aweme.shortvideo.model.StoryFestivalModel;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.StickerPoi;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.ui.creationflow.RecordStage;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import com.ss.android.ugc.aweme.tools.extension.Scene;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.tools.utils.EnterOldEditPageMarker;
import com.ss.android.ugc.tools.utils.InterceptEnterOldEditPage;
import com.ss.ugc.aweme.creative.AspectRatioData;
import com.ss.ugc.aweme.creative.DemonstrationContent;
import com.ss.ugc.aweme.creative.EditInsertPropParam;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.live.LiveModel;
import com.xiaomi.mipush.sdk.Constants;
import dmt.av.video.SingleImageCoverBitmapData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class RecordStage extends RefactorStage {
    public final Unit LIZ(final AbstractC695140R8j pageAction, final InterfaceC690370Qvo interfaceC690370Qvo) {
        ExtraEffectFrameItem firstFrameWithEffect;
        Map<String, AVMusic> mapInvoke;
        Intrinsics.checkNotNullParameter(pageAction, "pageAction");
        AVMusic aVMusic = null;
        if (pageAction instanceof C695130R8i) {
            C695130R8i c695130R8i = (C695130R8i) pageAction;
            C0RXF c0rxf = c695130R8i.LIZIZ;
            c695130R8i.LIZ.s0(new C0RXI(c0rxf.LIZ, LIZIZ(c0rxf, c695130R8i.LIZJ, null)));
            return Unit.INSTANCE;
        }
        if (pageAction instanceof C695150R8k) {
            C695150R8k c695150R8k = (C695150R8k) pageAction;
            C0RXF c0rxf2 = c695150R8k.LIZIZ;
            c695150R8k.LIZ.s0(new C0RXK(c0rxf2.LIZ, LIZIZ(c0rxf2, c695150R8k.LIZJ, null)));
            return Unit.INSTANCE;
        }
        if (pageAction instanceof C695120R8h) {
            C695120R8h c695120R8h = (C695120R8h) pageAction;
            C0RXF c0rxf3 = c695120R8h.LIZ;
            final ShortVideoContext shortVideoContext = c0rxf3.LIZLLL;
            final Activity activity = c0rxf3.LIZ;
            final Intent intentLIZIZ = LIZIZ(c0rxf3, c695120R8h.LIZIZ, c695120R8h.LIZLLL);
            Function0<Map<String, AVMusic>> function0 = c695120R8h.LIZJ;
            if (RecordScene.LJIIIIZZ(shortVideoContext.LIZLLL()) == null) {
                FamiliarRecordPageUtil familiarRecordPageUtil = FamiliarRecordPageUtil.LIZJ;
                int i = shortVideoContext.x2;
                familiarRecordPageUtil.getClass();
                if (FamiliarRecordPageUtil.LJIIIIZZ(i) && (mapInvoke = function0.invoke()) != null && (true ^ mapInvoke.isEmpty())) {
                    ShortVideoSegments shortVideoSegmentsLIZLLL = shortVideoContext.LIZLLL();
                    if (shortVideoSegmentsLIZLLL != null) {
                        Iterator<TimeSpeedModelExtension> it = shortVideoSegmentsLIZLLL.iterator();
                        while (it.hasNext()) {
                            TimeSpeedModelExtension next = it.next();
                            if (next.isBusiSticker()) {
                                break;
                            }
                            if (aVMusic == null && next.getStickerId() != null && mapInvoke.get(next.getStickerId()) != null) {
                                aVMusic = mapInvoke.get(next.getStickerId());
                            }
                        }
                        intentLIZIZ.putExtra("extra_auto_edit_music_object", aVMusic);
                    } else {
                        intentLIZIZ.putExtra("extra_auto_edit_music_object", aVMusic);
                    }
                }
            }
            ExtractFramesModel extractFramesModel = shortVideoContext.b.B;
            if (extractFramesModel != null && (firstFrameWithEffect = extractFramesModel.getFirstFrameWithEffect()) != null) {
                String path = firstFrameWithEffect.getPath();
                if (path == null) {
                    path = new String();
                }
                intentLIZIZ.putExtra("key_choose_media_item_cover_bitmap_data", (Parcelable) new SingleImageCoverBitmapData(path, firstFrameWithEffect.getWidth(), -1, System.currentTimeMillis(), firstFrameWithEffect.getMimeType(), firstFrameWithEffect.getWidth(), firstFrameWithEffect.getHeight(), firstFrameWithEffect.getPath(), LiveAudienceAvatarConfig.DEFAULT, null));
            }
            IntentExtKt.handleCreationEditCallback(intentLIZIZ);
            final long longExtra = intentLIZIZ.getLongExtra("extra_start_enter_edit_page", System.currentTimeMillis());
            if (shortVideoContext.LJJIIJ()) {
                C2268221DjV.LIZ().LJFF().LIZJ(new InterfaceC739700StB() { // from class: X.0R8n
                    @Override // X.InterfaceC739700StB
                    public final void onFail() {
                        C423330Gc4 c423330Gc4 = C423330Gc4.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fetch failed, msg=");
                        sb.append("fetch resource failed");
                        C1G59.LIZJ(c423330Gc4, StringBuilderCache.release(sb));
                        LIZ(null);
                    }

                    @Override // X.InterfaceC739700StB
                    public final void LIZ(ReverberationData reverberationData) {
                        intentLIZIZ.putExtra("tuning_reverberation_data", reverberationData);
                        RecordStage recordStage = this;
                        ShortVideoContext shortVideoContext2 = shortVideoContext;
                        Activity activity2 = activity;
                        Intent intent = intentLIZIZ;
                        recordStage.getClass();
                        RecordStage.LIZLLL(shortVideoContext2, activity2, intent, null);
                        InterfaceC690370Qvo interfaceC690370Qvo2 = interfaceC690370Qvo;
                        if (interfaceC690370Qvo2 != null) {
                            C0R8X c0r8x = (C0R8X) interfaceC690370Qvo2;
                            c0r8x.LIZ.dismiss();
                            c0r8x.LIZIZ.dispose();
                        }
                        C0RXM c0rxm = C0RXM.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("tool_performance_start_edit_activity | nodeName: preLinkTotalTimeCost, cpt_dur_ms:");
                        sb.append(System.currentTimeMillis() - longExtra);
                        C1G59.LIZJ(c0rxm, StringBuilderCache.release(sb));
                    }
                });
            } else {
                C0RXM c0rxm = C0RXM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tool_performance_start_edit_activity |  nodeName: preLinkTotalTimeCost, cpt_dur_ms:");
                sb.append(System.currentTimeMillis() - longExtra);
                C1G59.LIZJ(c0rxm, StringBuilderCache.release(sb));
                LIZLLL(shortVideoContext, activity, intentLIZIZ, c695120R8h.LIZLLL);
            }
            return Unit.INSTANCE;
        }
        if (pageAction instanceof C695160R8l) {
            C695160R8l c695160R8l = (C695160R8l) pageAction;
            ShortVideoContext shortVideoContext2 = c695160R8l.LIZJ;
            Activity activity2 = c695160R8l.LIZ;
            Intent intentLIZJ = LIZJ(shortVideoContext2, c695160R8l.LIZIZ, c695160R8l.LIZLLL, null, null);
            IntentExtKt.handleCreationEditCallback(intentLIZJ);
            String absolutePath = shortVideoContext2.b.j.sv().getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            String absolutePath2 = shortVideoContext2.b.j.M4().getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
            MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = shortVideoContext2.b.C.e;
            EditPreviewInfo editPreviewInfoLIZ = C701920RYl.LIZ(shortVideoContext2, multiEditVideoStatusRecordData, absolutePath, absolutePath2, null);
            Intrinsics.checkNotNullExpressionValue(editPreviewInfoLIZ, "buildEditPreviewInfo(...)");
            intentLIZJ.putExtra("extra_edit_preview_info", (Parcelable) editPreviewInfoLIZ);
            if (multiEditVideoStatusRecordData != null) {
                intentLIZJ.putExtra("extra_multi_edit_video_data", (Parcelable) multiEditVideoStatusRecordData);
                multiEditVideoStatusRecordData.setMultiEditRetake(true);
            }
            if (shortVideoContext2.b.C.h) {
                C0R9I.LIZIZ("enter infini edit page from: old record single logic");
                new InfiniComposerRecordVideoBuilder(intentLIZJ.getLongExtra("extra_start_enter_edit_page", System.currentTimeMillis()), -1).LIZLLL(activity2, intentLIZJ, shortVideoContext2);
            } else {
                Lazy lazy = EnterOldEditPageMarker.LIZ;
                EnterOldEditPageMarker.LIZJ("RecordPageAction#EditByRetakeAction", new IllegalStateException("EditByRetakeAction"));
                C756900Tfp.LIZ().LJFF(activity2, intentLIZJ);
            }
            activity2.overridePendingTransition(0, 0);
            return Unit.INSTANCE;
        }
        if (pageAction instanceof C0R8O) {
            C2268221DjV.LIZ().LJJLJLI().finishVideoRecordNewActivityCompat(((C0R8O) pageAction).LIZ);
            return Unit.INSTANCE;
        }
        if (pageAction instanceof C0R8P) {
            C0R8P c0r8p = (C0R8P) pageAction;
            ((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZLLL(c0r8p.LIZ, c0r8p.LIZIZ);
            return Unit.INSTANCE;
        }
        if (pageAction instanceof C695170R8m) {
            pageAction.getClass();
            Lazy lazy2 = SCreationConfig.LIZ;
            SCreationConfig.LJIIIZ();
            SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(false);
            if (singleCreativeCallScope.getEnable()) {
                singleCreativeCallScope.getCallResult().setValue(null);
            }
            if (singleCreativeCallScope.getEnable()) {
                if (singleCreativeCallScope.getCallResult().getValue() != null) {
                    return Unit.INSTANCE;
                }
                "single_creation , singleCreationRecordEditMerge call value is null !!!".toString();
                throw new IllegalStateException("single_creation , singleCreationRecordEditMerge call value is null !!!");
            }
            singleCreativeCallScope.getCallResult();
            throw null;
        }
        if (pageAction instanceof C0R8N) {
            return Unit.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static Intent LIZIZ(C0RXF argument, InterfaceC690940Qwj interfaceC690940Qwj, RecordRatioApiComponent recordRatioApiComponent) {
        boolean z;
        int i;
        boolean z2;
        Intrinsics.checkNotNullParameter(argument, "argument");
        argument.getClass();
        Intent intent = argument.LJ;
        int intExtra = intent.getIntExtra("friend_label", 0);
        C0R5C c0r5c = argument.LIZIZ;
        ShortVideoContext shortVideoContext = argument.LIZLLL;
        AVMusicWaveBean aVMusicWaveBean = argument.LJI;
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = argument.LJII;
        long j = argument.LIZJ;
        int i2 = argument.LJFF;
        String str = argument.LJIIIIZZ;
        String str2 = argument.LJIIIZ;
        boolean z3 = argument.LJIIJ;
        String str3 = shortVideoContext.b.s.r;
        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            shortVideoContext.b.s.r = intent.getStringExtra("duet_origin");
        }
        DuetContext duetContext = shortVideoContext.b.s;
        if (duetContext != null) {
            duetContext.f12349t = false;
        }
        if (duetContext != null) {
            duetContext.u = 0;
        }
        Intent intentLIZJ = LIZJ(shortVideoContext, c0r5c, i2, interfaceC690940Qwj, recordRatioApiComponent);
        intentLIZJ.putExtra("friend_label", intExtra);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", System.currentTimeMillis() - j);
            jSONObject.put("type", "record");
            jSONObject.put("abParam", true);
            TerminalMonitor.monitorDuration("type_av_record_concat_time", new JSONObject().put("duration", 0), jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.cre31.rec80", "buedint2barg3", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (aVMusicWaveBean != null) {
            intentLIZJ.putExtra("music_wave_data", aVMusicWaveBean);
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new RecordStage$buildEditIntentByArgument$2(shortVideoContext, null), 3, null);
        if (multiEditVideoStatusRecordData != null) {
            ShortVideoSegments shortVideoSegmentsLIZLLL = shortVideoContext.LIZLLL();
            Intrinsics.checkNotNullExpressionValue(shortVideoSegmentsLIZLLL, "getAllShootingSegments(...)");
            if (shortVideoContext.b.k) {
                multiEditVideoStatusRecordData.editSegments = shortVideoSegmentsLIZLLL;
                multiEditVideoStatusRecordData.setMultiEditRetake(true);
                RetakeVideoContext retakeVideoContext = shortVideoContext.b.C;
                if (retakeVideoContext != null && retakeVideoContext.g) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    intentLIZJ.putExtra("enable_music_path_check", false);
                    intentLIZJ.putExtra("extra_retake_from_advanced", true);
                }
            } else {
                multiEditVideoStatusRecordData.originalSegments = shortVideoSegmentsLIZLLL;
                multiEditVideoStatusRecordData.setMultiEditRetake(false);
                multiEditVideoStatusRecordData.recordMusic = C701690RXo.LJ().LIZ;
                multiEditVideoStatusRecordData.originalMusicStart = shortVideoContext.b.f12347t;
            }
            intentLIZJ.putExtra("extra_multi_edit_video_data", (Parcelable) multiEditVideoStatusRecordData);
        } else {
            intentLIZJ.putExtra("extra_record_data_error", true);
        }
        if (recordRatioApiComponent != null) {
            if (recordRatioApiComponent.M40() == Ratio.RATIO_3_TO_4) {
                i = 34;
            } else {
                i = 916;
            }
            intentLIZJ.putExtra("extra_record_ratio", i);
        }
        intentLIZJ.putExtra("extra_record_to_edit_frame_optimize", z3);
        EditPreviewInfo editPreviewInfoLIZ = C701920RYl.LIZ(shortVideoContext, multiEditVideoStatusRecordData, str, str2, null);
        Intrinsics.checkNotNull(editPreviewInfoLIZ, "null cannot be cast to non-null type android.os.Parcelable");
        intentLIZJ.putExtra("extra_edit_preview_info", (Parcelable) editPreviewInfoLIZ);
        RuntimeBehaviorManager.LIZ.getClass();
        if (RuntimeBehaviorManager.LJ && !RuntimeBehaviorManager.LIZJ) {
            RuntimeBehaviorManager.LJ = false;
            RuntimeBehaviorManager.LJIIIIZZ("record_success");
        }
        intentLIZJ.putExtra("extra_edit_start_activity_time", System.currentTimeMillis());
        return intentLIZJ;
    }

    public static void LIZLLL(ShortVideoContext shortVideoContext, Activity activity, Intent intent, RecordRatioApiComponent recordRatioApiComponent) {
        IntentExtKt.putComposerCreationData(intent, shortVideoContext.U6);
        IntentExtKt.handleCreationEditCallback(intent);
        AnchorNoteModel anchorNoteModel = null;
        C0TKI.LIZ(shortVideoContext, AnchorStage.ON_RECORD, "mix", null);
        AnchorNoteModel anchorNoteModelLJ = shortVideoContext.LJ();
        if (anchorNoteModelLJ instanceof Parcelable) {
            anchorNoteModel = anchorNoteModelLJ;
        }
        intent.putExtra("anchor_monitor_model", (Parcelable) anchorNoteModel);
        intent.putExtra("extra_edit_start_activity_time", System.currentTimeMillis());
        AVExternalServiceImpl.LIZ().publishService().anchorMonitoringMob(shortVideoContext.F, shortVideoContext.getEditReportModel().getEnterFrom(), shortVideoContext.getEditReportModel().getShootWay(), shortVideoContext.L0, shortVideoContext.k4, shortVideoContext.P, shortVideoContext.getEditReportModel().getNonCommerceAnchor(), "exit_record");
        if (shortVideoContext.l4) {
            if ((EnterInfiniSafeSwitch.LIZ() & 16) != 0) {
                C0R9I.LIZIZ("enter infini edit page from: old record single logic");
                new InfiniComposerRecordVideoBuilder(intent.getLongExtra("extra_start_enter_edit_page", System.currentTimeMillis()), -1).LIZLLL(activity, intent, shortVideoContext);
                return;
            } else {
                if (!InterceptEnterOldEditPage.LIZ("RecordStage#fromOtherPlatformGotoEditPage")) {
                    return;
                }
                Lazy lazy = EnterOldEditPageMarker.LIZ;
                EnterOldEditPageMarker.LIZLLL(AFLambdaS371S0000000_16.get$arr$(319), "RecordStage#fromOtherPlatformGotoEditPage", new IllegalAccessException("RecordStageGotoEditPage"));
                C756900Tfp.LIZ().LJ(activity, intent);
                return;
            }
        }
        int i = shortVideoContext.x2;
        if (i != 15 && i != 2) {
            if (recordRatioApiComponent != null) {
                recordRatioApiComponent.Bn();
            }
            Keva keva = C0R1T.LIZ;
            C0R1T.LIZIZ(0, shortVideoContext.getEditReportModel().getShootWay());
            if (!intent.hasExtra("extra_request_code") || intent.getIntExtra("extra_request_code", -1) == -1) {
                intent.putExtra("extra_request_code", 12344);
            }
            C0R9I.LIZIZ("enter infini edit page from: old record multi logic");
            new InfiniComposerRecordVideoBuilder(intent.getLongExtra("extra_start_enter_edit_page", System.currentTimeMillis()), -1).LIZLLL(activity, intent, shortVideoContext);
            activity.overridePendingTransition(0, 0);
            return;
        }
        if (!intent.hasExtra("extra_request_code") || intent.getIntExtra("extra_request_code", -1) == -1) {
            intent.putExtra("extra_request_code", 12345);
        }
        C0R9I.LIZIZ("enter infini edit page from: old record single logic");
        new InfiniComposerRecordVideoBuilder(intent.getLongExtra("extra_start_enter_edit_page", System.currentTimeMillis()), -1).LIZLLL(activity, intent, shortVideoContext);
        activity.overridePendingTransition(0, 0);
        if (recordRatioApiComponent != null) {
            recordRatioApiComponent.Bn();
        }
        Keva keva2 = C0R1T.LIZ;
        C0R1T.LIZIZ(1, shortVideoContext.getEditReportModel().getShootWay());
    }

    public static Intent LIZJ(ShortVideoContext shortVideoContext, C0R5C c0r5c, int i, InterfaceC690940Qwj interfaceC690940Qwj, RecordRatioApiComponent recordRatioApiComponent) {
        DefaultSelectStickerPoi defaultSelectStickerPoi;
        String string;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        int i2;
        String musicId;
        Serializable serializable;
        int i3;
        InterfaceC1393240mFb interfaceC1393240mFbZ5;
        shortVideoContext.LJJJJ();
        Workspace workspace = shortVideoContext.b.j;
        ShortVideoSegments shortVideoSegmentsLIZLLL = shortVideoContext.LIZLLL();
        Intent intent = new Intent();
        intent.putExtra("tools_intent_session_start_time", System.currentTimeMillis());
        intent.putExtra("shoot_previous_page", shortVideoContext.b4);
        intent.putExtra("extra_plus_icon_type", shortVideoContext.d5);
        intent.putExtra("extra_camera_type", shortVideoContext.e5);
        intent.putExtra("workspace", workspace);
        if (shortVideoContext.LJJJ()) {
            intent.putExtra("music_start", shortVideoContext.b.f12347t);
        }
        intent.putExtra("extra_record_video_selected_filter_index", shortVideoContext.M4);
        intent.putExtra("extra_record_video_selected_filter_intensity", shortVideoContext.N4);
        intent.putExtra("com.ss.android.ugc.aweme.intent.extra.RECORD_FILTER", true);
        intent.putExtra("video_segment", C701490RWu.LIZIZ(shortVideoSegmentsLIZLLL));
        intent.putExtra("hard_encode", shortVideoContext.b.f);
        intent.putExtra("restore", shortVideoContext.b.a);
        intent.putExtra("camera", i);
        ShareContext shareContext = shortVideoContext.f12355O;
        if (shareContext != null) {
            intent.putExtra("extra_share_context", shareContext);
        }
        intent.putExtra("prop_search_params", shortVideoContext.T4);
        intent.putExtra("filter_lables", shortVideoContext.b.N.a.toString());
        intent.putExtra("filter_ids", shortVideoContext.b.N.b.toString());
        intent.putExtra("record_filter_enter_method", shortVideoContext.b.N.d.toString());
        intent.putExtra("smooth_skin_labels", shortVideoContext.b.N.e.toString());
        intent.putExtra("smooth_reshape_labels", shortVideoContext.b.N.f.toString());
        intent.putExtra("smooth_tanning_labels", shortVideoContext.b.N.h.toString());
        intent.putExtra("smooth_eyes_labels", shortVideoContext.b.N.g.toString());
        intent.putExtra("extra_aweme_speed", RecordScene.LJIIJJI(shortVideoSegmentsLIZLLL));
        intent.putExtra("extra_av_camera_ids", RecordScene.LIZJ(shortVideoSegmentsLIZLLL));
        intent.putExtra("extra_video_record_metadata", C01ZR.LIZJ(shortVideoContext.b.K));
        intent.putExtra("extra_is_change_speed", RecordScene.LJIILLIIL(shortVideoSegmentsLIZLLL));
        intent.putExtra("sticker_id", RecordScene.LJIIL(shortVideoSegmentsLIZLLL));
        intent.putExtra("provider", RecordScene.LJIIIZ(shortVideoSegmentsLIZLLL));
        intent.putExtra("zip_size", RecordScene.LJIIJ(shortVideoSegmentsLIZLLL));
        intent.putExtra("extra_key_sticker_tab_type_mob", RecordScene.LJIILL(shortVideoSegmentsLIZLLL));
        intent.putExtra("customized_prop_info", RecordScene.LJFF(shortVideoSegmentsLIZLLL));
        intent.putExtra("sticker_info", RecordScene.LJIILIIL(shortVideoSegmentsLIZLLL));
        intent.putExtra("extra_sticker_mention", RecordScene.LJIILJJIL(shortVideoSegmentsLIZLLL));
        int iLJI = shortVideoContext.G;
        if (iLJI == 0) {
            iLJI = RecordScene.LJI(shortVideoSegmentsLIZLLL);
        }
        intent.putExtra("edit_page_button_style", iLJI);
        intent.putExtra("creation_params_config", shortVideoContext.H);
        intent.putExtra("contribution_hot_spot", shortVideoContext.Z4);
        intent.putExtra("creation_id", shortVideoContext.F);
        Intrinsics.checkNotNull(shortVideoSegmentsLIZLLL);
        StickerPoi stickerPoiLIZ = StickerPoiUtilsKt.LIZ(shortVideoSegmentsLIZLLL);
        String mid = null;
        if (stickerPoiLIZ != null) {
            defaultSelectStickerPoi = new DefaultSelectStickerPoi(stickerPoiLIZ);
        } else {
            defaultSelectStickerPoi = null;
        }
        intent.putExtra("default_select_sticker_poi", defaultSelectStickerPoi);
        C702490RaG.LIZ(intent, new C702460RaD(shortVideoContext), Scene.RECORD, Scene.EDIT);
        intent.putExtra("max_duration", shortVideoContext.b.b);
        EditReportModel editReportModel = shortVideoContext.getEditReportModel();
        editReportModel.setContentType(UGCMonitor.TYPE_VIDEO);
        editReportModel.setContentSource("shoot");
        if (interfaceC690940Qwj != null && (interfaceC1393240mFbZ5 = interfaceC690940Qwj.z5()) != null) {
            String string2 = C2317371Fga.LIZ.getString(R.string.__res_0x7f110cfc);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            string = Integer.valueOf(interfaceC1393240mFbZ5.LJJIII(string2)).toString();
        } else {
            string = null;
        }
        editReportModel.setBeautify(string);
        if (recordRatioApiComponent != null) {
            if (recordRatioApiComponent.M40() == Ratio.RATIO_3_TO_4) {
                i3 = 34;
            } else {
                i3 = 916;
            }
            editReportModel.setShootRatio(Integer.valueOf(i3));
        }
        intent.putExtra("wav_form", (Serializable) shortVideoContext.c);
        intent.putExtra("origin", 1);
        intent.putExtra("task_id", shortVideoContext.V1);
        intent.putExtra("tag_id", shortVideoContext.v2);
        intent.putExtra("challenge_names", shortVideoContext.b2);
        if (!CollectionUtils.isEmpty(shortVideoContext.p2)) {
            List<TaskMentionedUser> list = shortVideoContext.p2;
            if (list instanceof Serializable) {
                serializable = (Serializable) list;
            } else {
                serializable = null;
            }
            intent.putExtra("task_mentioned_users", serializable);
        }
        intent.putExtra("shoot_mode", shortVideoContext.x2);
        intent.putExtra("duration_mode", shortVideoContext.b.x);
        intent.putExtra("record_mode", shortVideoContext.b.y);
        if (C701330RWe.LJJLIIIJJI(shortVideoContext)) {
            intent.putExtra("is_muted", false);
        } else if (shortVideoContext.LJLLLL()) {
            intent.putExtra("is_muted", shortVideoContext.isMuted());
        } else {
            if (shortVideoContext.isMuted() && shortVideoContext.b.y != 1) {
                z = true;
            } else {
                z = false;
            }
            intent.putExtra("is_muted", z);
        }
        intent.putExtra("music_origin", shortVideoContext.g);
        int i4 = shortVideoContext.l;
        if (i4 > -1) {
            intent.putExtra("music_rec_type", i4);
        }
        intent.putExtra("extract_model", shortVideoContext.b.B);
        intent.putExtra("micro_app_info", shortVideoContext.k4);
        intent.putExtra("enter_record_from_other_platform", shortVideoContext.l4);
        if (shortVideoContext.k4 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        intent.putExtra("back_to_main_after_publish", z2);
        C0R5D c0r5d = c0r5c.LIZ;
        intent.putExtra("extra_import_compile_cost_time", c0r5d.LIZ - c0r5d.LIZIZ);
        intent.putExtra("extra_start_enter_edit_page", c0r5c.LIZ.LIZIZ);
        String prePage = shortVideoContext.LJIILJJIL().getPrePage();
        if (prePage != null) {
            intent.putExtra("extra_perf_pre_page", prePage);
        }
        intent.putExtra("extra_start_enter_edit_reason", c0r5c.LIZ.LIZJ);
        StoryFestivalModel storyFestivalModel = shortVideoContext.u4;
        if (storyFestivalModel != null) {
            Intrinsics.checkNotNull(storyFestivalModel, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("story_festival_model", (Parcelable) storyFestivalModel);
        }
        C701920RYl.LIZJ(shortVideoContext);
        if (!C676810QZw.LIZ(shortVideoContext.x4)) {
            intent.putStringArrayListExtra("extra_ar_text", shortVideoContext.x4);
        }
        if (!C676810QZw.LIZ(shortVideoContext.C4)) {
            intent.putStringArrayListExtra("extra_sticker_text", shortVideoContext.C4);
        }
        if (!C676810QZw.LIZ(shortVideoContext.K4)) {
            intent.putIntegerArrayListExtra("extra_countdown_mode", shortVideoContext.K4);
        }
        ExtraMentionUserModel extraMentionUserModel = shortVideoContext.v4;
        if (extraMentionUserModel != null) {
            intent.putExtra("extra_mention_user_model", extraMentionUserModel);
        }
        intent.putExtra("im_entrance", shortVideoContext.I);
        intent.putExtra("finish_activity", shortVideoContext.f12354J);
        intent.putExtra("is_need_share_complete", shortVideoContext.K);
        intent.putExtra("aid", shortVideoContext.L);
        intent.putExtra("reply_user_uid", shortVideoContext.M);
        intent.putExtra("reply_comment_id", shortVideoContext.N);
        intent.putExtra("send_to_user_head", (Serializable) shortVideoContext.w4);
        intent.putExtra("conversation_show_name", shortVideoContext.v5);
        intent.putExtra("red_packet_open_msg_id", shortVideoContext.w5);
        intent.putExtra("conversation_id", shortVideoContext.t5);
        intent.putExtra("to_user_id", shortVideoContext.u5);
        ArrayList<AIEffectCaptionModel> arrayList = shortVideoContext.x5;
        if (arrayList != null && !arrayList.isEmpty()) {
            intent.putExtra("extra_ai_effect_text_sticker_model", shortVideoContext.x5);
        }
        DraftEditTransferModel draftEditTransferModel = shortVideoContext.E4;
        if (draftEditTransferModel != null) {
            Intrinsics.checkNotNull(draftEditTransferModel, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("extra_draft_transform_model", (Parcelable) draftEditTransferModel);
        }
        ClientCherEffectParam clientCherEffectParam = shortVideoContext.b.r;
        if (clientCherEffectParam != null) {
            Intrinsics.checkNotNull(clientCherEffectParam, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("extra_ve_cher_effect_param", (Parcelable) clientCherEffectParam);
        }
        StringBuilder sb = new StringBuilder();
        if (!C676810QZw.LIZ(shortVideoContext.P4)) {
            Iterator<String> it = shortVideoContext.P4.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                String next = it.next();
                if (!TextUtils.isEmpty(sb)) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.append(next);
            }
        }
        intent.putExtra("picture_source", sb.toString());
        intent.putExtra("contain_backgroundvideo", shortVideoContext.LIZ());
        shortVideoContext.O4 = 0;
        Iterator<TimeSpeedModelExtension> it2 = shortVideoSegmentsLIZLLL.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (true) {
            if (it2.hasNext()) {
                TimeSpeedModelExtension next2 = it2.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                if (!next2.isSupportRetake()) {
                    z3 = false;
                    break;
                }
            } else {
                z3 = true;
                break;
            }
        }
        intent.putExtra("support_retake", z3);
        intent.putExtra("comment_video_model", shortVideoContext.s);
        QuestionInfoModel questionInfoModel = shortVideoContext.f12359t;
        if (questionInfoModel != null) {
            intent.putExtra("extra_video_question_answer", questionInfoModel);
        }
        intent.putStringArrayListExtra("extra_camera_lens_info", RecordScene.LIZLLL(shortVideoSegmentsLIZLLL));
        if (shortVideoContext.x2 == 13) {
            AVUploadMiscInfoStruct aVUploadMiscInfoStruct = new AVUploadMiscInfoStruct();
            aVUploadMiscInfoStruct.greenScreen = 1;
            intent.putExtra("av_upload_struct", aVUploadMiscInfoStruct);
        }
        PublishExternalModel publishExternalModel = shortVideoContext.j5;
        if (publishExternalModel != null) {
            intent.putExtra("EXTRA_PUBLISH_EXTERNAL_MODEL", (Parcelable) publishExternalModel);
        }
        if (shortVideoContext.LJJIJ()) {
            LiveModel liveModel = new LiveModel("live_record", null, "", false, new ArrayList(), null, null, "", "", "", "", null, "", new LinkedHashMap(), "", null, 0, null, null, null, 0, 0, null, null);
            liveModel.setLiveType("live_duet");
            intent.putExtra("live_publish_model", (Parcelable) liveModel);
            intent.putExtra("extra_enter_from_live", true);
        }
        intent.putExtra("extra_is_simple_shoot_mode", shortVideoContext.a5);
        AspectRatioData aspectRatioData = shortVideoContext.l5;
        if (!(aspectRatioData instanceof Parcelable)) {
            aspectRatioData = null;
        }
        intent.putExtra("extra_aspect_ratio_data", (Parcelable) aspectRatioData);
        intent.putExtra("from_prop_effect_id", shortVideoContext.m5);
        intent.putExtra("from_customized_id", shortVideoContext.n5);
        intent.putExtra("from_prop_effect_parent_id", shortVideoContext.o5);
        boolean zAreEqual = Intrinsics.areEqual(C0RXB.LIZ(shortVideoContext, shortVideoSegmentsLIZLLL), Boolean.TRUE);
        String str2 = ProfileManager.VERSION;
        if (!zAreEqual) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        intent.putExtra("is_default_prop", str);
        intent.putExtra("is_default_content", shortVideoContext.q5);
        intent.putExtra("is_from_diy_prop", shortVideoContext.r5);
        intent.putExtra("extra_audio_aec_delay_time", shortVideoContext.D5);
        intent.putExtra("extra_current_zoom_value", shortVideoContext.E5);
        if (!shortVideoContext.R4) {
            str2 = "0";
        }
        intent.putExtra("aigc_sync_effect_mode", str2);
        intent.putExtra("aigc_sync_effect_photo_path", shortVideoContext.S4);
        intent.putExtra("recommend_sticker_according_to_music_id", (String) null);
        MultiSegmentPropExtra multiSegmentPropExtra = shortVideoContext.S5;
        if (!(multiSegmentPropExtra instanceof Parcelable)) {
            multiSegmentPropExtra = null;
        }
        intent.putExtra("extra_multi_segment_prop_clips_info", (Parcelable) multiSegmentPropExtra);
        String str3 = shortVideoContext.C;
        if (str3 != null) {
            intent.putExtra("dynamic_record_activity_info", str3);
        }
        String str4 = shortVideoContext.D;
        if (str4 != null) {
            intent.putExtra("dynamic_record_activity_id", str4);
        }
        String str5 = shortVideoContext.E;
        if (str5 != null) {
            intent.putExtra("dynamic_record_schema_mode_id", str5);
        }
        intent.putExtra("enter_from_sing_song_and_is_image_beat", shortVideoContext.q4);
        intent.putExtra("groot_sticker_model", shortVideoContext.Y5);
        intent.putExtra("live_notice_struct", (Serializable) shortVideoContext.v);
        intent.putExtra("smart_scan_params", shortVideoContext.Z5);
        intent.putExtra("smart_scan_camera_recognition", shortVideoContext.c6);
        intent.putExtra("smart_scan_record_treated_as_groot_data", shortVideoContext.d6);
        intent.putExtra("record_groot_data", shortVideoContext.b6);
        C701330RWe.LJJJJZ(intent, shortVideoContext);
        C702680RaZ.LJIIJ(intent, shortVideoContext.getSocialData());
        C702680RaZ.LJII(intent, shortVideoContext.L0);
        C702680RaZ.LJIIIZ(intent, shortVideoContext.k5);
        C702560RaN.LJIJJLI(intent, C0TO8.LIZIZ(shortVideoContext));
        C702560RaN.LJIJI(intent, C701620RXh.LIZ(shortVideoContext, shortVideoSegmentsLIZLLL));
        C702560RaN.LJJIIZ(intent, shortVideoContext.LJJIFFI());
        C702560RaN.LJJIII(intent, C701620RXh.LIZLLL(shortVideoContext));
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
        C702560RaN.LJIJJ(intent, C701620RXh.LIZIZ(shortVideoContext, shortVideoSegmentsLIZLLL));
        C702560RaN.LJJIIJZLJL(intent, shortVideoContext.LJIJJ());
        if (shortVideoContext.P3 == null) {
            shortVideoContext.P3 = new EditGameModel();
        }
        C702560RaN.LJJ(intent, shortVideoContext.P3);
        PublishModel publishModel = shortVideoContext.getPublishModel();
        Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
        C702560RaN.LJJIIJ(intent, new C755540Tdd(publishModel).LIZIZ(shortVideoContext));
        EditUiConfig editUiConfig = new EditUiConfig();
        QuickPublishBtnConfig quickPublishBtnConfig = new QuickPublishBtnConfig();
        if (shortVideoContext.y5) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        quickPublishBtnConfig.setVisibility(i2);
        editUiConfig.setQuickPublishBtnConfig(quickPublishBtnConfig);
        intent.putExtra("extra_ui_config", editUiConfig);
        intent.putExtra("extra_audio_algorithm_data", (Parcelable) C701330RWe.LIZJ(shortVideoContext));
        IntentExtKt.putComposerCreationData(intent, shortVideoContext.U6);
        intent.putStringArrayListExtra("showed_effects_ids_in_record_page", shortVideoContext.V2);
        C701330RWe.LJJJJZI(intent, shortVideoContext);
        EditInsertPropParam editInsertPropParam = shortVideoContext.Y6;
        if (editInsertPropParam != null) {
            intent.putExtra("edit_page_insert_prop", (Parcelable) editInsertPropParam);
        }
        intent.putExtra("extra_edit_start_activity_time", System.currentTimeMillis());
        DemonstrationContent demonstrationContent = shortVideoContext.h7;
        if (demonstrationContent != null) {
            intent.putExtra("extra_demonstration_content", (Parcelable) demonstrationContent);
        }
        Double dValueOf = Double.valueOf(shortVideoContext.j7);
        if (dValueOf.doubleValue() >= 0.0d) {
            intent.putExtra("default_origin_voice_volume", dValueOf.doubleValue());
        }
        return intent;
    }
}
