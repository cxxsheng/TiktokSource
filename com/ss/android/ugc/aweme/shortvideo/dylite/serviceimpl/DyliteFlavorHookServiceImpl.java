package com.ss.android.ugc.aweme.shortvideo.dylite.serviceimpl;

import X.AbstractC687310Qqs;
import X.C0G77;
import X.C0G78;
import X.C0G87;
import X.C0GDR;
import X.C0GHI;
import X.C0OAG;
import X.C0R14;
import X.C0RGA;
import X.C0RHL;
import X.C0RP8;
import X.C0RQJ;
import X.C0S0P;
import X.C1G59;
import X.C697650RIa;
import X.C700060RRh;
import X.C701400RWl;
import X.C701480RWt;
import X.InterfaceC1357870lKY;
import X.InterfaceC682220Qif;
import X.InterfaceC690230Qva;
import X.InterfaceC699710RPy;
import X.InterfaceC701430RWo;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.external.ui.EditConfig;
import com.ss.android.ugc.aweme.services.external.ui.ShareConfig;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.dylite.data.DyliteShootConfigs$LowQualityType;
import com.ss.android.ugc.aweme.shortvideo.dylite.data.LvLiteRedpackExtraData;
import com.ss.android.ugc.aweme.shortvideo.dylite.record.stickerdock.DyliteDockBarBubbleHooker;
import com.ss.android.ugc.aweme.shortvideo.dylite.theme.ThemeMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LowQualityModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.StickerRecordComponentOptimizeConfig;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.android.ugc.gamora.recorder.dockbar.v2.RecordDockBarSceneV2;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creative.DyLiteParams;
import com.ss.ugc.aweme.creative.LiteVideoDiaryModel;
import com.ss.ugc.aweme.creative.RapidRedPacketModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS171S0400000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class DyliteFlavorHookServiceImpl implements InterfaceC699710RPy {
    public boolean LIZ = true;

    @Override // X.InterfaceC699710RPy
    public final boolean LJJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC699710RPy
    public final boolean LJIJI(Effect effect) {
        return C701400RWl.LJFF(effect);
    }

    @Override // X.InterfaceC699710RPy
    public final AbstractC687310Qqs LIZ(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        return new C0R14(diContainer);
    }

    @Override // X.InterfaceC699710RPy
    public final boolean LJFF(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        return C701400RWl.LIZIZ(shortVideoContext);
    }

    @Override // X.InterfaceC699710RPy
    public final boolean LJIIIIZZ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        return !C701400RWl.LIZLLL(shortVideoContext);
    }

    @Override // X.InterfaceC699710RPy
    public final C0RGA LJIILJJIL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        final C0S0P c0s0pLIZ = C697650RIa.LIZ(activity);
        return new C0RGA() { // from class: X.0RGS
            public Effect LIZ;

            @Override // X.C0RGA
            public final boolean LIZ(Effect effect) {
                C0RGR c0rgr;
                String effectId;
                if (!C207800kL.LIZ() || (c0rgr = (C0RGR) c0s0pLIZ.LIZJ(C0RGR.class)) == null) {
                    return false;
                }
                if (c0rgr.isCancel()) {
                    Effect effect2 = this.LIZ;
                    String effectId2 = null;
                    if (effect2 != null) {
                        effectId = effect2.getEffectId();
                    } else {
                        effectId = null;
                    }
                    if (effect != null) {
                        effectId2 = effect.getEffectId();
                    }
                    if (Intrinsics.areEqual(effectId, effectId2)) {
                        return true;
                    }
                }
                this.LIZ = effect;
                return false;
            }
        };
    }

    @Override // X.InterfaceC699710RPy
    public final boolean LJIJJ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        return !C701400RWl.LIZIZ(shortVideoContext);
    }

    @Override // X.InterfaceC699710RPy
    public final void LJIL(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        ThemeMobHelper.LIZJ(shortVideoContext);
    }

    @Override // X.InterfaceC699710RPy
    public final boolean LJJIFFI(ShortVideoContext shortVideoContext) {
        if (shortVideoContext == null || !C701400RWl.LIZIZ(shortVideoContext)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC699710RPy
    public final boolean LIZIZ(BaseShortVideoContext baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "baseShortVideoContext");
        if ((baseShortVideoContext instanceof VideoPublishEditModel) && ((VideoPublishEditModel) baseShortVideoContext).isRapidRedPacketVideo()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC699710RPy
    public final InterfaceC682220Qif LIZJ(Scene scene) {
        RecordDockBarSceneV2 recordDockBarSceneV2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!(scene instanceof RecordDockBarSceneV2) || (recordDockBarSceneV2 = (RecordDockBarSceneV2) scene) == null) {
            return null;
        }
        return new DyliteDockBarBubbleHooker(recordDockBarSceneV2);
    }

    @Override // X.InterfaceC699710RPy
    public final boolean LJIIIZ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (!shortVideoContext.LJJIZ() && !C701400RWl.LIZIZ(shortVideoContext)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC699710RPy
    public final boolean LJIJJLI(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (C701400RWl.LIZIZ(shortVideoContext)) {
            return false;
        }
        DyLiteParams dyLiteParams = shortVideoContext.x6;
        if (dyLiteParams != null && Intrinsics.areEqual(dyLiteParams.isThemeRecord(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC699710RPy
    public final String LJIJ(int i) {
        DyliteShootConfigs$LowQualityType.Companion.getClass();
        DyliteShootConfigs$LowQualityType[] dyliteShootConfigs$LowQualityTypeArrValues = DyliteShootConfigs$LowQualityType.values();
        ArrayList arrayList = new ArrayList();
        for (DyliteShootConfigs$LowQualityType dyliteShootConfigs$LowQualityType : dyliteShootConfigs$LowQualityTypeArrValues) {
            if ((dyliteShootConfigs$LowQualityType.getMaskBit() & i) == dyliteShootConfigs$LowQualityType.getMaskBit()) {
                arrayList.add(dyliteShootConfigs$LowQualityType);
            }
        }
        return DyliteShootConfigs$LowQualityType.Companion.LIZ(arrayList);
    }

    @Override // X.InterfaceC699710RPy
    public final boolean LJII(ShortVideoContext shortVideoContext, Effect effect) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if ((!C701400RWl.LJFF(effect) || !C701400RWl.LIZIZ(shortVideoContext)) && !C701400RWl.LIZ(shortVideoContext)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC699710RPy
    public final String LJIILL(ShortVideoContext shortVideoContext, String enterMethod) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (shortVideoContext.f6 == null) {
            shortVideoContext.f6 = new RapidRedPacketModel();
        }
        if (shortVideoContext.f6.getAutoShowRedPacket()) {
            return "redpacket_auto";
        }
        return enterMethod;
    }

    @Override // X.InterfaceC699710RPy
    public final boolean LJI(String str, boolean z) {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (!(currentActivity instanceof FragmentActivity)) {
            currentActivity = null;
        }
        if (currentActivity == null || currentActivity.isDestroyed() || currentActivity.isFinishing()) {
            return true;
        }
        return !C701400RWl.LIZJ(str, z);
    }

    @Override // X.InterfaceC699710RPy
    public final void LJIIJJI(VideoPublishEditModel args, LinkedHashMap<String, String> fieldMap) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        EditReportModel editReportModel = args.getEditReportModel();
        Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
        LJIILIIL(editReportModel, args.redPackGameModel, args, args.lowQualityModel, args.getChallengeTaskKey(), args.isPrivate(), fieldMap);
    }

    @Override // X.InterfaceC699710RPy
    public final void LJIIL(final ObjectContainer diContainer, C0RP8 operationSession) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(operationSession, "operationSession");
        if (!C701400RWl.LIZIZ((ShortVideoContext) diContainer.LJII(null, ShortVideoContext.class))) {
            operationSession.LIZ(new C0G78(diContainer) { // from class: X.0RQo
                public final ObjectContainer LIZ;

                {
                    Intrinsics.checkNotNullParameter(diContainer, "diContainer");
                    this.LIZ = diContainer;
                }

                @Override // X.C0G78
                public final boolean LIZ(Effect sticker, String category) {
                    DyLiteParams dyLiteParams;
                    Intrinsics.checkNotNullParameter(category, "category");
                    Intrinsics.checkNotNullParameter(sticker, "sticker");
                    String effect_id = null;
                    ShortVideoContext shortVideoContext = (ShortVideoContext) this.LIZ.LJIILIIL(null, ShortVideoContext.class);
                    if (shortVideoContext != null && (dyLiteParams = shortVideoContext.x6) != null && Intrinsics.areEqual(dyLiteParams.isThemeRecord(), Boolean.TRUE)) {
                        return false;
                    }
                    C0RHL c0rhl = (C0RHL) this.LIZ.LJII(null, C0RHL.class);
                    Object objLJII = this.LIZ.LJII(null, ShortVideoContext.class);
                    Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
                    if (C701400RWl.LIZIZ((InterfaceC701430RWo) objLJII)) {
                        return C701400RWl.LJFF(sticker);
                    }
                    if (!C701400RWl.LJFF(sticker)) {
                        return false;
                    }
                    String effect_id2 = sticker.getEffect_id();
                    Effect value = c0rhl.TF0().getValue();
                    if (value != null) {
                        effect_id = value.getEffect_id();
                    }
                    if (Intrinsics.areEqual(effect_id2, effect_id)) {
                        return false;
                    }
                    return true;
                }
            });
        }
    }

    @Override // X.InterfaceC699710RPy
    public final void LJ(ShortVideoContext videoContext, EditConfig editConfig) {
        boolean z;
        Intrinsics.checkNotNullParameter(videoContext, "videoContext");
        Intrinsics.checkNotNullParameter(editConfig, "editConfig");
        if (videoContext.f6 == null) {
            videoContext.f6 = new RapidRedPacketModel();
        }
        RapidRedPacketModel rapidRedPacketModel = videoContext.f6;
        Integer liteActivityRedPacketType = editConfig.getLiteActivityRedPacketType();
        boolean z2 = false;
        if (liteActivityRedPacketType != null && liteActivityRedPacketType.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        rapidRedPacketModel.setRedPack(z);
        if (videoContext.f6 == null) {
            videoContext.f6 = new RapidRedPacketModel();
        }
        RapidRedPacketModel rapidRedPacketModel2 = videoContext.f6;
        String taskKey = editConfig.getTaskKey();
        if (taskKey == null) {
            taskKey = "";
        }
        rapidRedPacketModel2.setChallengeTaskKey(taskKey);
        Integer liteActivityRedPacketType2 = editConfig.getLiteActivityRedPacketType();
        if (liteActivityRedPacketType2 != null && liteActivityRedPacketType2.intValue() == 1) {
            z2 = true;
        }
        videoContext.g6 = z2;
        videoContext.i6 = editConfig.getTaskName();
        videoContext.h6 = editConfig.getTaskId();
        String activityMobJson = editConfig.getActivityMobJson();
        if (activityMobJson != null) {
            videoContext.getEditReportModel().setActivityMobJson(activityMobJson);
        }
        String activityExtraJson = editConfig.getActivityExtraJson();
        if (activityExtraJson != null) {
            videoContext.getEditReportModel().setActivityExtraJson(activityExtraJson);
        }
    }

    @Override // X.InterfaceC699710RPy
    public final void LJJI(EditConfig editConfig, ShareConfig shareConfig) {
        String string;
        int i;
        Intrinsics.checkNotNullParameter(editConfig, "editConfig");
        Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
        String str = shareConfig.getShareContext().mExtras;
        if (str == null) {
            return;
        }
        try {
            Object objOpt = new JSONObject(str).opt("lite_jianying_red_pack");
            if (objOpt != null) {
                string = objOpt.toString();
            } else {
                string = null;
            }
            LvLiteRedpackExtraData lvLiteRedpackExtraData = (LvLiteRedpackExtraData) CreativeNetworkFactory.LIZLLL().fromJson(string, LvLiteRedpackExtraData.class);
            if (lvLiteRedpackExtraData == null) {
                return;
            }
            String shootWay = lvLiteRedpackExtraData.getShootWay();
            if (shootWay != null) {
                editConfig.setShootway(shootWay);
            }
            String activityExtraJson = lvLiteRedpackExtraData.getActivityExtraJson();
            if (activityExtraJson != null) {
                editConfig.setActivityExtraJson(activityExtraJson);
            }
            String activityMobJson = lvLiteRedpackExtraData.getActivityMobJson();
            if (activityMobJson != null) {
                editConfig.setActivityMobJson(activityMobJson);
            }
            String taskName = lvLiteRedpackExtraData.getTaskName();
            if (taskName != null) {
                editConfig.setTaskName(taskName);
            }
            String taskId = lvLiteRedpackExtraData.getTaskId();
            if (taskId != null) {
                editConfig.setTaskId(taskId);
            }
            String taskKey = lvLiteRedpackExtraData.getTaskKey();
            if (taskKey != null) {
                editConfig.setTaskKey(taskKey);
            }
            if (C701400RWl.LJ(lvLiteRedpackExtraData.getShootWay())) {
                if (Intrinsics.areEqual(lvLiteRedpackExtraData.isShowRedPackSticker(), ProfileManager.VERSION)) {
                    i = 1;
                } else {
                    i = 0;
                }
                editConfig.setLiteActivityRedPacketType(i);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.dyl1.ser3.dyl7", "hoshened", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.InterfaceC699710RPy
    public final void LJIIJ(final Activity activity, View rootView, final VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(model, "model");
        TimonTransmit.android_view_View_post(rootView, new Runnable() { // from class: X.0RWm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if ("ug_millionaire_weekends_challenge".equals(model.getEditReportModel().getShootWay())) {
                    VideoPublishEditModel videoPublishEditModel = model;
                    if (videoPublishEditModel.isShowRedPackSticker && videoPublishEditModel.redPackGameModel.getPublishTimes() < model.redPackGameModel.getLimitTimes()) {
                        if (model.redPackGameModel.isRedPack()) {
                            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1126f9, activity.getApplication());
                        } else {
                            if (model.redPackGameModel.getStickerType() != 2) {
                                return;
                            }
                            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1126f8, activity.getApplication());
                        }
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC699710RPy
    public final void LJIIZILJ(FragmentActivity activity, EventMapBuilder builder, ShortVideoContext shortVideoContext) {
        Effect effect;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        builder.appendParam("task_id", shortVideoContext.h6);
        builder.appendParam("task_name", shortVideoContext.i6);
        Intent intent = activity.getIntent();
        if (intent != null) {
            effect = (Effect) intent.getParcelableExtra("first_sticker");
        } else {
            effect = null;
        }
        if (C701400RWl.LJFF(effect)) {
            builder.appendParam("prop_type", "video_redpacket");
        }
    }

    @Override // X.InterfaceC699710RPy
    public final void LIZLLL(ShortVideoContext shortVideoContext, Intent data, int i) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(data, "data");
        if (i != 1 && i != 2) {
            shortVideoContext.h6 = data.getStringExtra("rapid_task_id");
            shortVideoContext.i6 = data.getStringExtra("rapid_task_name");
            shortVideoContext.j6 = data.getStringExtra("dylite_open_album");
            String stringExtra = data.getStringExtra("is_show_red_pack_sticker");
            if (C701400RWl.LJ(shortVideoContext.getEditReportModel().getShootWay())) {
                if (TextUtils.isEmpty(stringExtra) || Intrinsics.areEqual(ProfileManager.VERSION, stringExtra)) {
                    shortVideoContext.g6 = true;
                    return;
                }
                return;
            }
            return;
        }
        shortVideoContext.g6 = false;
    }

    @Override // X.InterfaceC699710RPy
    public final C0G87 LJIILLIIL(final ObjectContainer objectContainer, final AppCompatActivity activity, final C0G77 configure, final InterfaceC1357870lKY musicFetcher, final C0GDR effectPlatform, final List<? extends EffectCategoryModel> defaultCategories) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(musicFetcher, "musicFetcher");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(defaultCategories, "defaultCategories");
        final ALambdaS171S0400000_9 aLambdaS171S0400000_9 = new ALambdaS171S0400000_9(objectContainer, (ObjectContainer) effectPlatform, (C0GDR) configure, (C0G77) defaultCategories, (List<? extends EffectCategoryModel>) 3);
        final C701480RWt c701480RWt = new C701480RWt(true, false);
        return new C0G87(objectContainer, activity, configure, musicFetcher, effectPlatform, defaultCategories, aLambdaS171S0400000_9, c701480RWt) { // from class: X.0G89
            public final Function2<String, C0G6J, Unit> LJIILIIL;

            @Override // X.C0G87
            public final C0G6K LIZ(C0G77 configure2, C0GDR effectPlatform2, InterfaceC1357870lKY musicFetcher2, List defaultCategories2) {
                Intrinsics.checkNotNullParameter(configure2, "configure");
                Intrinsics.checkNotNullParameter(effectPlatform2, "effectPlatform");
                Intrinsics.checkNotNullParameter(musicFetcher2, "musicFetcher");
                Intrinsics.checkNotNullParameter(defaultCategories2, "defaultCategories");
                C0G6K c0g6kLIZ = super.LIZ(configure2, effectPlatform2, musicFetcher2, defaultCategories2);
                Intrinsics.checkNotNull(c0g6kLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.repository.DefaultStickerRepositoryFactory");
                Function2<String, C0G6J, Unit> function2 = this.LJIILIIL;
                if (function2 != null) {
                    function2.invoke(configure2.LIZ, c0g6kLIZ);
                }
                return c0g6kLIZ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(configure, "configure");
                Intrinsics.checkNotNullParameter(musicFetcher, "musicFetcher");
                Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
                Intrinsics.checkNotNullParameter(defaultCategories, "defaultCategories");
                this.LJIILIIL = aLambdaS171S0400000_9;
            }
        };
    }

    @Override // X.InterfaceC699710RPy
    public final void LJIILIIL(EditReportModel editReportModel, RapidRedPacketModel rapidRedPacketModel, InterfaceC701430RWo rapidShootData, LowQualityModel lowQualityModel, String str, int i, LinkedHashMap<String, String> fieldMap) {
        int i2;
        String str2;
        Intrinsics.checkNotNullParameter(editReportModel, "editReportModel");
        Intrinsics.checkNotNullParameter(rapidShootData, "rapidShootData");
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        String str3 = ProfileManager.VERSION;
        if (rapidRedPacketModel != null) {
            if (rapidRedPacketModel.isRedPack() && i != 1) {
                if (!rapidRedPacketModel.isRedPack()) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                fieldMap.put("is_red_pack", str2);
                fieldMap.put("actual_award_num", String.valueOf(rapidRedPacketModel.getActualAwardNum()));
            }
            fieldMap.put("is_lite_red_pack_prop", String.valueOf(rapidRedPacketModel.getGoldStickerFrom()));
            C1G59.LJIILJJIL(C0GHI.LIZIZ, "RED_PACKET:create/aweme", "goldStickerFrom:" + rapidRedPacketModel.getGoldStickerFrom() + " isPrivate:" + i + " is_red_pack:" + rapidRedPacketModel.isRedPack() + " actual_award_num:" + rapidRedPacketModel.getActualAwardNum());
            if (TextUtils.isEmpty(rapidRedPacketModel.getChallengeTaskKey()) && str != null && !TextUtils.isEmpty(str)) {
                rapidRedPacketModel.setChallengeTaskKey(str);
            }
        }
        if (Intrinsics.areEqual("publish_challenge_page", str)) {
            fieldMap.put("publish_task_key", "publish_challenge_page");
        } else if (C701400RWl.LJ(editReportModel.getShootWay()) && rapidRedPacketModel != null) {
            fieldMap.put("publish_task_key", rapidRedPacketModel.getChallengeTaskKey());
            fieldMap.put("task_key", rapidRedPacketModel.getChallengeTaskKey());
        }
        fieldMap.put("lite_red_pack_tab_type", "0");
        String shootWay = editReportModel.getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        fieldMap.put(Scene.SCENE_SERVICE, shootWay);
        if (editReportModel.getActivityMobJson() != null) {
            try {
                String strOptString = new JSONObject(editReportModel.getActivityMobJson()).optString("task_id");
                if ((strOptString != null && strOptString.length() != 0) || (!Intrinsics.areEqual(editReportModel.getShootWay(), "task_platform") && !Intrinsics.areEqual(editReportModel.getShootWay(), "challenge"))) {
                    fieldMap.put("task_id", strOptString);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.dyl1.ser3.dyl7", "omakpubp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (rapidRedPacketModel != null) {
            if (rapidRedPacketModel.isRedPack() && i != 1) {
                Keva.getRepo("red_effect_repo").storeString("has_publish_red_packet_sticker_video_" + rapidRedPacketModel.getStickerId(), String.valueOf(System.currentTimeMillis()));
                fieldMap.put("minimum_award_num", String.valueOf(rapidRedPacketModel.getMinimumAwardNum()));
                fieldMap.put("limit_award_num", String.valueOf(rapidRedPacketModel.getLimitAwardNum()));
                fieldMap.put("coefficient", String.valueOf(rapidRedPacketModel.getCoefficient()));
            }
            if (!TextUtils.isEmpty(rapidRedPacketModel.getChallengeTaskKey())) {
                fieldMap.put("challenge_task_key", rapidRedPacketModel.getChallengeTaskKey());
            }
        }
        if (C701400RWl.LIZLLL(rapidShootData) && lowQualityModel != null) {
            int types = lowQualityModel.getTypes();
            if ((types & 1) == 1) {
                i2 = 1;
            } else {
                i2 = 2;
                if ((types & 2) != 2) {
                    if ((types & 4) == 4) {
                        i2 = 3;
                    } else {
                        i2 = 0;
                    }
                }
            }
            fieldMap.put("exception_type", String.valueOf(i2));
        }
        if (C701400RWl.LJ(editReportModel.getShootWay())) {
            if (!rapidShootData.getRapidIsShowRedPackSticker()) {
                str3 = "0";
            }
            fieldMap.put("is_show_red_pack_sticker", str3);
        }
        LiteVideoDiaryModel liteVideoDiaryModel = editReportModel.getLiteVideoDiaryModel();
        if (liteVideoDiaryModel != null) {
            String themeId = liteVideoDiaryModel.getThemeId();
            String str4 = GeckoXAdapter.INVALID_BUCKET_ID;
            if (themeId != null) {
                String themeId2 = liteVideoDiaryModel.getThemeId();
                Intrinsics.checkNotNull(themeId2);
                if (themeId2.length() > 0 && !Intrinsics.areEqual(liteVideoDiaryModel.getThemeId(), "0")) {
                    String themeId3 = liteVideoDiaryModel.getThemeId();
                    if (themeId3 == null) {
                        themeId3 = GeckoXAdapter.INVALID_BUCKET_ID;
                    }
                    fieldMap.put("diary_theme_id", themeId3);
                }
            }
            String diaryType = liteVideoDiaryModel.getDiaryType();
            if (diaryType != null) {
                str4 = diaryType;
            }
            fieldMap.put("diary_type", str4);
        }
    }

    @Override // X.InterfaceC699710RPy
    public final void LJJII(AppCompatActivity activity, ShortVideoContext shortVideoContext, Effect effect, C0RHL stickerApiComponent, C0RQJ reUsePinStickerCallBack, boolean z, Bundle bundle, EffectListResponse effectListResponse, ObjectContainer objectContainer) {
        boolean z2;
        C0OAG c0oag;
        CameraComposer camera;
        InterfaceC690230Qva interfaceC690230Qva;
        ObjectContainer objectContainer2;
        boolean z3 = z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(stickerApiComponent, "stickerApiComponent");
        Intrinsics.checkNotNullParameter(reUsePinStickerCallBack, "reUsePinStickerCallBack");
        boolean z4 = false;
        if (C701400RWl.LJFF(effect) && C701400RWl.LIZIZ(shortVideoContext)) {
            z2 = true;
        } else {
            z2 = false;
        }
        C0S0P c0s0pLIZ = C697650RIa.LIZ(activity);
        if (!StickerRecordComponentOptimizeConfig.LIZIZ(shortVideoContext) || objectContainer == null || (interfaceC690230Qva = (InterfaceC690230Qva) objectContainer.LJIILIIL(null, InterfaceC690230Qva.class)) == null || (objectContainer2 = interfaceC690230Qva.getObjectContainer()) == null || (c0oag = (C0OAG) objectContainer2.LJIILIIL(null, C0OAG.class)) == null) {
            c0oag = (C0OAG) c0s0pLIZ.LIZJ(C0OAG.class);
        }
        if (z2) {
            C700060RRh.LJFF(stickerApiComponent, CollectionsKt__CollectionsJVMKt.listOf(effect), true, z3, null, 2, reUsePinStickerCallBack, null, true, bundle, effectListResponse, 3480);
        } else {
            Creation creation = shortVideoContext.U6;
            if (creation != null && (camera = creation.getCamera()) != null && camera.getEffect() != null) {
                z4 = true;
            }
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(effect);
            if (!z4) {
                z3 = true;
            }
            C700060RRh.LJFF(stickerApiComponent, listListOf, true, z3, null, 0, reUsePinStickerCallBack, null, true, bundle, effectListResponse, 3512);
        }
        if (c0oag != null) {
            c0oag.H7();
        }
    }
}
