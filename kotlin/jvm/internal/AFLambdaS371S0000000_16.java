package kotlin.jvm.internal;

import X.AbstractC716790RxK;
import X.AnonymousClass0436;
import X.C0CXS;
import X.C0G77;
import X.C0G78;
import X.C0GHI;
import X.C0GW1;
import X.C0QNS;
import X.C0QRA;
import X.C0QSQ;
import X.C0QUF;
import X.C0QZ3;
import X.C0QZO;
import X.C0QZV;
import X.C0QZW;
import X.C0QZX;
import X.C0R1X;
import X.C0R30;
import X.C0R6N;
import X.C0R76;
import X.C0RAC;
import X.C0RAE;
import X.C0RAP;
import X.C0RAT;
import X.C0RBL;
import X.C0RBX;
import X.C0REA;
import X.C0RHF;
import X.C0RHL;
import X.C0RHY;
import X.C0RLK;
import X.C0ROK;
import X.C0RPX;
import X.C0RQX;
import X.C0RR2;
import X.C0RV0;
import X.C0TRM;
import X.C1339120kqJ;
import X.C1390150mAc;
import X.C162900d6;
import X.C163000d7;
import X.C1823420xRR;
import X.C1G59;
import X.C2268221DjV;
import X.C2269431DlS;
import X.C2274301DtJ;
import X.C2293811Ejg;
import X.C2316808vj;
import X.C2352701GwT;
import X.C2381311I3q;
import X.C268930AZc;
import X.C320750Cb0;
import X.C417920GKd;
import X.C418540GMn;
import X.C435301fw;
import X.C532860KoL;
import X.C674500QQz;
import X.C676610QZc;
import X.C676990QaE;
import X.C678570Qcm;
import X.C679540QeL;
import X.C680840QgR;
import X.C680850QgS;
import X.C680980Qgf;
import X.C681080Qgp;
import X.C682450Qj2;
import X.C683270QkM;
import X.C683890QlM;
import X.C683990QlW;
import X.C684430QmE;
import X.C685650QoC;
import X.C687130Qqa;
import X.C687490QrA;
import X.C687690QrU;
import X.C691690Qxw;
import X.C692380Qz3;
import X.C693630R2o;
import X.C693740R2z;
import X.C694830R7e;
import X.C695500R9t;
import X.C695620RAf;
import X.C697470RHi;
import X.C697490RHk;
import X.C697550RHq;
import X.C698470RLe;
import X.C699590RPm;
import X.C699720RPz;
import X.C700060RRh;
import X.C700480RSx;
import X.C700880RUl;
import X.C701160RVn;
import X.C702850Raq;
import X.C702900Rav;
import X.C704590Rde;
import X.C705190Rec;
import X.C705740RfV;
import X.C706030Rfy;
import X.C716760RxH;
import X.C721060SAb;
import X.C722200SEl;
import X.C733290Siq;
import X.C756220Tej;
import X.C776220UQf;
import X.InterfaceC383470Ety;
import X.InterfaceC681350QhG;
import X.InterfaceC683730Ql6;
import X.InterfaceC684500QmL;
import X.InterfaceC685160QnP;
import X.InterfaceC685240QnX;
import X.InterfaceC685800QoR;
import X.InterfaceC685810QoS;
import X.InterfaceC688950QtW;
import X.InterfaceC690730QwO;
import X.InterfaceC690860Qwb;
import X.InterfaceC690940Qwj;
import X.InterfaceC692890Qzs;
import X.InterfaceC700170RRs;
import X.InterfaceC700400RSp;
import X.InterfaceC705870Rfi;
import X.InterfaceC705880Rfj;
import X.InterfaceC730710Seg;
import android.animation.Animator;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.session.event.SessionContextChangeEvent;
import com.bytedance.creativex.recorder.sticker.core.StickerCoreApiExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.AssetMediaType;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.jedi.arch.State;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.album.als.search.SearchPageStatus;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo;
import com.ss.android.ugc.aweme.album.model.ChooseMediaState;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedMobEventHelper;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.comment.experiment.AlbumColumnCountExperiment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.property.ToolPreLoadEditPublishConfig;
import com.ss.android.ugc.aweme.property.ToolsPreloadConfig;
import com.ss.android.ugc.aweme.property.bytebench.SaliencyCutoutConfig;
import com.ss.android.ugc.aweme.property.bytebench.SaliencyCutoutConfigHelper;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.composer.album.AlbumComposerCompat;
import com.ss.android.ugc.aweme.services.composer.album.AlbumImageRatio;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.camera.CameraPromptDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraEffectDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraEncodeSettingDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraFilterDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraToolbarDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PagePerformanceCameraCompatDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.ToolbarConfigUIDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.UIAdjustDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.EffectPanelCategory;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.OutputResolution;
import com.ss.android.ugc.aweme.services.composer.performance.ScheduleType;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.CategoryEffectFetchByPageExperiment;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoState;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobEventHelper;
import com.ss.android.ugc.aweme.shortvideo.dylite.data.DyliteShootConfigs$LowQualityType;
import com.ss.android.ugc.aweme.shortvideo.live.LiveTabMobHelper;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.scan.history.ScanHistoryModel;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.scan.result.CommonScanItem;
import com.ss.android.ugc.aweme.shortvideo.sticker.AsyncAIEffectUtils;
import com.ss.android.ugc.aweme.shortvideo.ui.EffectTrackEvent;
import com.ss.android.ugc.aweme.shortvideo.ui.SensorHandler;
import com.ss.android.ugc.aweme.shortvideo.ui.StickerPoi;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.SupportRecordComponentsLoadOnDemand;
import com.ss.android.ugc.aweme.shortvideo.ui.task.ITask;
import com.ss.android.ugc.aweme.shortvideo.ui.task.RecordTaskManager;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.shortvideo.util.performance.EffectIconPrefetchTask;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraEffectAutoExpandSettings;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraFilterSwipeSwitchSettings;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.StickerMusicFetcherImpl;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.sticker.presenter.handler.FetchUserStickerHandler;
import com.ss.android.ugc.aweme.sticker.presenter.handler.SlowMotionStickerHandler;
import com.ss.android.ugc.aweme.sticker.preset.EffectIconLoaderEarlyManager;
import com.ss.android.ugc.aweme.sticker.preset.presetOpti.StickerPresetOptimizeKeva;
import com.ss.android.ugc.aweme.sticker.text2.edit.DTextStickerEditViewModelV2;
import com.ss.android.ugc.aweme.sticker.types.DiyPropParser;
import com.ss.android.ugc.aweme.sticker.types.DiyPropUploadPicHandler;
import com.ss.android.ugc.aweme.sticker.types.DiyPropUploadVideoHandler;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder;
import com.ss.android.ugc.aweme.story.newinteract.RecordHandsFreeState;
import com.ss.android.ugc.aweme.story.shootvideo.IMShootConfig;
import com.ss.android.ugc.aweme.teen.creation.edit.gesture.EditGestureViewModel;
import com.ss.android.ugc.aweme.tools.infini.thirdpart.InfiniChapterComponent;
import com.ss.android.ugc.aweme.tools.mvtemplate.net.ImageResponse;
import com.ss.android.ugc.aweme.tools.mvtemplate.net.VideoResponse;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.gamora.editor.canvas.EditPhotoCanvasViewModel;
import com.ss.android.ugc.gamora.editor.corner.EditCornerState;
import com.ss.android.ugc.gamora.editor.corner.EditCornerViewModel;
import com.ss.android.ugc.gamora.editor.filter.indicator.EditFilterIndicatorState;
import com.ss.android.ugc.gamora.editor.filter.indicator.EditFilterIndicatorViewModel;
import com.ss.android.ugc.gamora.editor.story.BirthdayBlessViewModel;
import com.ss.android.ugc.gamora.editor.story.EnhanceAddTextState;
import com.ss.android.ugc.gamora.editor.story.EnhanceAddTextViewModel;
import com.ss.android.ugc.gamora.editor.text.content.TextContentViewModel;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerEditViewModel;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtag.edit.HashTagStickerEditViewModel;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.mention.edit.MentionStickerEditViewModel;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.edit.PoiStickerEditViewModel;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMusic;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.SimpleMusic;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class AFLambdaS371S0000000_16 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(570);
    public final int $t;

    public static AFLambdaS371S0000000_16 get$arr$(int i) {
        AFLambdaS371S0000000_16 aFLambdaS371S0000000_16 = (AFLambdaS371S0000000_16) arr$.get(i);
        if (aFLambdaS371S0000000_16 != null) {
            return aFLambdaS371S0000000_16;
        }
        arr$.compareAndSet(i, null, new AFLambdaS371S0000000_16(i));
        return (AFLambdaS371S0000000_16) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return invoke$99(this, obj);
            case 100:
                return invoke$100(this, obj);
            case 101:
                return invoke$101(this, obj);
            case 102:
                return invoke$102(this, obj);
            case 103:
                return invoke$103(this, obj);
            case 104:
                return invoke$104(this, obj);
            case 105:
                return invoke$105(this, obj);
            case 106:
                return invoke$106(this, obj);
            case 107:
                return invoke$107(this, obj);
            case 108:
                return invoke$108(this, obj);
            case 109:
                return invoke$109(this, obj);
            case 110:
                return invoke$110(this, obj);
            case 111:
                return invoke$111(this, obj);
            case 112:
                return invoke$112(this, obj);
            case 113:
                return invoke$113(this, obj);
            case 114:
                return invoke$114(this, obj);
            case 115:
                return invoke$115(this, obj);
            case 116:
                return invoke$116(this, obj);
            case 117:
                return invoke$117(this, obj);
            case 118:
                return invoke$118(this, obj);
            case 119:
                return invoke$119(this, obj);
            case 120:
                return invoke$120(this, obj);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj);
            case 122:
                return invoke$122(this, obj);
            case 123:
                return invoke$123(this, obj);
            case 124:
                return invoke$124(this, obj);
            case 125:
                return invoke$125(this, obj);
            case 126:
                return invoke$126(this, obj);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this, obj);
            case 128:
                return invoke$128(this, obj);
            case 129:
                return invoke$129(this, obj);
            case 130:
                return invoke$130(this, obj);
            case 131:
                return invoke$131(this, obj);
            case 132:
                return invoke$132(this, obj);
            case 133:
                return invoke$133(this, obj);
            case 134:
                return invoke$134(this, obj);
            case 135:
                return invoke$135(this, obj);
            case 136:
                return invoke$136(this, obj);
            case 137:
                return invoke$137(this, obj);
            case 138:
                return invoke$138(this, obj);
            case 139:
                return invoke$139(this, obj);
            case 140:
                return invoke$140(this, obj);
            case 141:
                return invoke$141(this, obj);
            case 142:
                return invoke$142(this, obj);
            case 143:
                return invoke$143(this, obj);
            case 144:
                return invoke$144(this, obj);
            case 145:
                return invoke$145(this, obj);
            case 146:
                return invoke$146(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this, obj);
            case 148:
                return invoke$148(this, obj);
            case 149:
                return invoke$149(this, obj);
            case 150:
                return invoke$150(this, obj);
            case 151:
                return invoke$151(this, obj);
            case 152:
                return invoke$152(this, obj);
            case 153:
                return invoke$153(this, obj);
            case 154:
                return invoke$154(this, obj);
            case 155:
                return invoke$155(this, obj);
            case 156:
                return invoke$156(this, obj);
            case 157:
                return invoke$157(this, obj);
            case 158:
                return invoke$158(this, obj);
            case 159:
                return invoke$159(this, obj);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this, obj);
            case 161:
                return invoke$161(this, obj);
            case 162:
                return invoke$162(this, obj);
            case 163:
                return invoke$163(this, obj);
            case 164:
                return invoke$164(this, obj);
            case 165:
                return invoke$165(this, obj);
            case 166:
                return invoke$166(this, obj);
            case 167:
                return invoke$167(this, obj);
            case 168:
                return invoke$168(this, obj);
            case 169:
                return invoke$169(this, obj);
            case 170:
                return invoke$170(this, obj);
            case 171:
                return invoke$171(this, obj);
            case 172:
                return invoke$172(this, obj);
            case 173:
                return invoke$173(this, obj);
            case 174:
                return invoke$174(this, obj);
            case 175:
                return invoke$175(this, obj);
            case 176:
                return invoke$176(this, obj);
            case 177:
                return invoke$177(this, obj);
            case 178:
                return invoke$178(this, obj);
            case 179:
                return invoke$179(this, obj);
            case 180:
                return invoke$180(this, obj);
            case 181:
                return invoke$181(this, obj);
            case 182:
                return invoke$182(this, obj);
            case 183:
                return invoke$183(this, obj);
            case 184:
                return invoke$184(this, obj);
            case 185:
                return invoke$185(this, obj);
            case 186:
                return invoke$186(this, obj);
            case 187:
                return invoke$187(this, obj);
            case 188:
                return invoke$188(this, obj);
            case 189:
                return invoke$189(this, obj);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this, obj);
            case 191:
                return invoke$191(this, obj);
            case 192:
                return invoke$192(this, obj);
            case 193:
                return invoke$193(this, obj);
            case 194:
                return invoke$194(this, obj);
            case 195:
                return invoke$195(this, obj);
            case 196:
                return invoke$196(this, obj);
            case 197:
                return invoke$197(this, obj);
            case 198:
                return invoke$198(this, obj);
            case 199:
                return invoke$199(this, obj);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this, obj);
            case 201:
                return invoke$201(this, obj);
            case 202:
                return invoke$202(this, obj);
            case 203:
                return invoke$203(this, obj);
            case 204:
                return invoke$204(this, obj);
            case 205:
                return invoke$205(this, obj);
            case 206:
                return invoke$206(this, obj);
            case 207:
                return invoke$207(this, obj);
            case 208:
                return invoke$208(this, obj);
            case 209:
                return invoke$209(this, obj);
            case 210:
                return invoke$210(this, obj);
            case 211:
                return invoke$211(this, obj);
            case 212:
                return invoke$212(this, obj);
            case 213:
                return invoke$213(this, obj);
            case 214:
                return invoke$214(this, obj);
            case 215:
                return invoke$215(this, obj);
            case 216:
                return invoke$216(this, obj);
            case 217:
                return invoke$217(this, obj);
            case 218:
                return invoke$218(this, obj);
            case 219:
                return invoke$219(this, obj);
            case 220:
                return invoke$220(this, obj);
            case 221:
                return invoke$221(this, obj);
            case 222:
                return invoke$222(this, obj);
            case 223:
                return invoke$223(this, obj);
            case 224:
                return invoke$224(this, obj);
            case 225:
                return invoke$225(this, obj);
            case 226:
                return invoke$226(this, obj);
            case 227:
                return invoke$227(this, obj);
            case 228:
                return invoke$228(this, obj);
            case 229:
                return invoke$229(this, obj);
            case 230:
                return invoke$230(this, obj);
            case 231:
                return invoke$231(this, obj);
            case 232:
                return invoke$232(this, obj);
            case 233:
                return invoke$233(this, obj);
            case 234:
                return invoke$234(this, obj);
            case 235:
                return invoke$235(this, obj);
            case 236:
                return invoke$236(this, obj);
            case 237:
                return invoke$237(this, obj);
            case 238:
                return invoke$238(this, obj);
            case 239:
                return invoke$239(this, obj);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this, obj);
            case 241:
                return invoke$241(this, obj);
            case 242:
                return invoke$242(this, obj);
            case 243:
                return invoke$243(this, obj);
            case 244:
                return invoke$244(this, obj);
            case 245:
                return invoke$245(this, obj);
            case 246:
                return invoke$246(this, obj);
            case 247:
                return invoke$247(this, obj);
            case 248:
                return invoke$248(this, obj);
            case 249:
                return invoke$249(this, obj);
            case 250:
                return invoke$250(this, obj);
            case 251:
                return invoke$251(this, obj);
            case 252:
                return invoke$252(this, obj);
            case 253:
                return invoke$253(this, obj);
            case 254:
                return invoke$254(this, obj);
            case 255:
                return invoke$255(this, obj);
            case 256:
                return invoke$256(this, obj);
            case 257:
                return invoke$257(this, obj);
            case 258:
                return invoke$258(this, obj);
            case 259:
                return invoke$259(this, obj);
            case 260:
                return invoke$260(this, obj);
            case 261:
                return invoke$261(this, obj);
            case 262:
                return invoke$262(this, obj);
            case 263:
                return invoke$263(this, obj);
            case 264:
                return invoke$264(this, obj);
            case 265:
                return invoke$265(this, obj);
            case 266:
                return invoke$266(this, obj);
            case 267:
                return invoke$267(this, obj);
            case 268:
                return invoke$268(this, obj);
            case 269:
                return invoke$269(this, obj);
            case 270:
                return invoke$270(this, obj);
            case 271:
                return invoke$271(this, obj);
            case 272:
                return invoke$272(this, obj);
            case 273:
                return invoke$273(this, obj);
            case 274:
                return invoke$274(this, obj);
            case 275:
                return invoke$275(this, obj);
            case 276:
                return invoke$276(this, obj);
            case 277:
                return invoke$277(this, obj);
            case 278:
                return invoke$278(this, obj);
            case 279:
                return invoke$279(this, obj);
            case 280:
                return invoke$280(this, obj);
            case 281:
                return invoke$281(this, obj);
            case 282:
                return invoke$282(this, obj);
            case 283:
                return invoke$283(this, obj);
            case 284:
                return invoke$284(this, obj);
            case 285:
                return invoke$285(this, obj);
            case 286:
                return invoke$286(this, obj);
            case 287:
                return invoke$287(this, obj);
            case 288:
                return invoke$288(this, obj);
            case 289:
                return invoke$289(this, obj);
            case 290:
                return invoke$290(this, obj);
            case 291:
                return invoke$291(this, obj);
            case 292:
                return invoke$292(this, obj);
            case 293:
                return invoke$293(this, obj);
            case 294:
                return invoke$294(this, obj);
            case 295:
                return invoke$295(this, obj);
            case 296:
                return invoke$296(this, obj);
            case 297:
                return invoke$297(this, obj);
            case 298:
                return invoke$298(this, obj);
            case 299:
                return invoke$299(this, obj);
            case 300:
                return invoke$300(this, obj);
            case 301:
                return invoke$301(this, obj);
            case 302:
                return invoke$302(this, obj);
            case 303:
                return invoke$303(this, obj);
            case 304:
                return invoke$304(this, obj);
            case 305:
                return invoke$305(this, obj);
            case 306:
                return invoke$306(this, obj);
            case 307:
                return invoke$307(this, obj);
            case 308:
                return invoke$308(this, obj);
            case 309:
                return invoke$309(this, obj);
            case 310:
                return invoke$310(this, obj);
            case 311:
                return invoke$311(this, obj);
            case 312:
                return invoke$312(this, obj);
            case 313:
                return invoke$313(this, obj);
            case 314:
                return invoke$314(this, obj);
            case 315:
                return invoke$315(this, obj);
            case 316:
                return invoke$316(this, obj);
            case 317:
                return invoke$317(this, obj);
            case 318:
                return invoke$318(this, obj);
            case 319:
                return invoke$319(this, obj);
            case 320:
                return invoke$320(this, obj);
            case 321:
                return invoke$321(this, obj);
            case 322:
                return invoke$322(this, obj);
            case 323:
                return invoke$323(this, obj);
            case 324:
                return invoke$324(this, obj);
            case 325:
                return invoke$325(this, obj);
            case 326:
                return invoke$326(this, obj);
            case 327:
                return invoke$327(this, obj);
            case 328:
                return invoke$328(this, obj);
            case 329:
                return invoke$329(this, obj);
            case 330:
                return invoke$330(this, obj);
            case 331:
                return invoke$331(this, obj);
            case 332:
                return invoke$332(this, obj);
            case 333:
                return invoke$333(this, obj);
            case 334:
                return invoke$334(this, obj);
            case 335:
                return invoke$335(this, obj);
            case 336:
                return invoke$336(this, obj);
            case 337:
                return invoke$337(this, obj);
            case 338:
                return invoke$338(this, obj);
            case 339:
                return invoke$339(this, obj);
            case 340:
                return invoke$340(this, obj);
            case 341:
                return invoke$341(this, obj);
            case 342:
                return invoke$342(this, obj);
            case 343:
                return invoke$343(this, obj);
            case 344:
                return invoke$344(this, obj);
            case 345:
                return invoke$345(this, obj);
            case 346:
                return invoke$346(this, obj);
            case 347:
                return invoke$347(this, obj);
            case 348:
                return invoke$348(this, obj);
            case 349:
                return invoke$349(this, obj);
            case 350:
                return invoke$350(this, obj);
            case 351:
                return invoke$351(this, obj);
            case 352:
                return invoke$352(this, obj);
            case 353:
                return invoke$353(this, obj);
            case 354:
                return invoke$354(this, obj);
            case 355:
                return invoke$355(this, obj);
            case 356:
                return invoke$356(this, obj);
            case 357:
                return invoke$357(this, obj);
            case 358:
                return invoke$358(this, obj);
            case 359:
                return invoke$359(this, obj);
            case 360:
                return invoke$360(this, obj);
            case 361:
                return invoke$361(this, obj);
            case 362:
                return invoke$362(this, obj);
            case 363:
                return invoke$363(this, obj);
            case 364:
                return invoke$364(this, obj);
            case 365:
                return invoke$365(this, obj);
            case 366:
                return invoke$366(this, obj);
            case 367:
                return invoke$367(this, obj);
            case 368:
                return invoke$368(this, obj);
            case 369:
                return invoke$369(this, obj);
            case 370:
                return invoke$370(this, obj);
            case 371:
                return invoke$371(this, obj);
            case 372:
                return invoke$372(this, obj);
            case 373:
                return invoke$373(this, obj);
            case 374:
                return invoke$374(this, obj);
            case 375:
                return invoke$375(this, obj);
            case 376:
                return invoke$376(this, obj);
            case 377:
                return invoke$377(this, obj);
            case 378:
                return invoke$378(this, obj);
            case 379:
                return invoke$379(this, obj);
            case 380:
                return invoke$380(this, obj);
            case 381:
                return invoke$381(this, obj);
            case 382:
                return invoke$382(this, obj);
            case 383:
                return invoke$383(this, obj);
            case 384:
                return invoke$384(this, obj);
            case 385:
                return invoke$385(this, obj);
            case 386:
                return invoke$386(this, obj);
            case 387:
                return invoke$387(this, obj);
            case 388:
                return invoke$388(this, obj);
            case 389:
                return invoke$389(this, obj);
            case 390:
                return invoke$390(this, obj);
            case 391:
                return invoke$391(this, obj);
            case 392:
                return invoke$392(this, obj);
            case 393:
                return invoke$393(this, obj);
            case 394:
                return invoke$394(this, obj);
            case 395:
                return invoke$395(this, obj);
            case 396:
                return invoke$396(this, obj);
            case 397:
                return invoke$397(this, obj);
            case 398:
                return invoke$398(this, obj);
            case 399:
                return invoke$399(this, obj);
            case 400:
                return invoke$400(this, obj);
            case 401:
                return invoke$401(this, obj);
            case 402:
                return invoke$402(this, obj);
            case 403:
                return invoke$403(this, obj);
            case 404:
                return invoke$404(this, obj);
            case 405:
                return invoke$405(this, obj);
            case 406:
                return invoke$406(this, obj);
            case 407:
                return invoke$407(this, obj);
            case 408:
                return invoke$408(this, obj);
            case 409:
                return invoke$409(this, obj);
            case 410:
                return invoke$410(this, obj);
            case 411:
                return invoke$411(this, obj);
            case 412:
                return invoke$412(this, obj);
            case 413:
                return invoke$413(this, obj);
            case 414:
                return invoke$414(this, obj);
            case 415:
                return invoke$415(this, obj);
            case 416:
                return invoke$416(this, obj);
            case 417:
                return invoke$417(this, obj);
            case 418:
                return invoke$418(this, obj);
            case 419:
                return invoke$419(this, obj);
            case 420:
                return invoke$420(this, obj);
            case 421:
                return invoke$421(this, obj);
            case 422:
                return invoke$422(this, obj);
            case 423:
                return invoke$423(this, obj);
            case 424:
                return invoke$424(this, obj);
            case 425:
                return invoke$425(this, obj);
            case 426:
                return invoke$426(this, obj);
            case 427:
                return invoke$427(this, obj);
            case 428:
                return invoke$428(this, obj);
            case 429:
                return invoke$429(this, obj);
            case 430:
                return invoke$430(this, obj);
            case 431:
                return invoke$431(this, obj);
            case 432:
                return invoke$432(this, obj);
            case 433:
                return invoke$433(this, obj);
            case 434:
                return invoke$434(this, obj);
            case 435:
                return invoke$435(this, obj);
            case 436:
                return invoke$436(this, obj);
            case 437:
                return invoke$437(this, obj);
            case 438:
                return invoke$438(this, obj);
            case 439:
                return invoke$439(this, obj);
            case 440:
                return invoke$440(this, obj);
            case 441:
                return invoke$441(this, obj);
            case 442:
                return invoke$442(this, obj);
            case 443:
                return invoke$443(this, obj);
            case 444:
                return invoke$444(this, obj);
            case 445:
                return invoke$445(this, obj);
            case 446:
                return invoke$446(this, obj);
            case 447:
                return invoke$447(this, obj);
            case 448:
                return invoke$448(this, obj);
            case 449:
                return invoke$449(this, obj);
            case 450:
                return invoke$450(this, obj);
            case 451:
                return invoke$451(this, obj);
            case 452:
                return invoke$452(this, obj);
            case 453:
                return invoke$453(this, obj);
            case 454:
                return invoke$454(this, obj);
            case 455:
                return invoke$455(this, obj);
            case 456:
                return invoke$456(this, obj);
            case 457:
                return invoke$457(this, obj);
            case 458:
                return invoke$458(this, obj);
            case 459:
                return invoke$459(this, obj);
            case 460:
                return invoke$460(this, obj);
            case 461:
                return invoke$461(this, obj);
            case 462:
                return invoke$462(this, obj);
            case 463:
                return invoke$463(this, obj);
            case 464:
                return invoke$464(this, obj);
            case 465:
                return invoke$465(this, obj);
            case 466:
                return invoke$466(this, obj);
            case 467:
                return invoke$467(this, obj);
            case 468:
                return invoke$468(this, obj);
            case 469:
                return invoke$469(this, obj);
            case 470:
                return invoke$470(this, obj);
            case 471:
                return invoke$471(this, obj);
            case 472:
                return invoke$472(this, obj);
            case 473:
                return invoke$473(this, obj);
            case 474:
                return invoke$474(this, obj);
            case 475:
                return invoke$475(this, obj);
            case 476:
                return invoke$476(this, obj);
            case 477:
                return invoke$477(this, obj);
            case 478:
                return invoke$478(this, obj);
            case 479:
                return invoke$479(this, obj);
            case 480:
                return invoke$480(this, obj);
            case 481:
                return invoke$481(this, obj);
            case 482:
                return invoke$482(this, obj);
            case 483:
                return invoke$483(this, obj);
            case 484:
                return invoke$484(this, obj);
            case 485:
                return invoke$485(this, obj);
            case 486:
                return invoke$486(this, obj);
            case 487:
                return invoke$487(this, obj);
            case 488:
                return invoke$488(this, obj);
            case 489:
                return invoke$489(this, obj);
            case 490:
                return invoke$490(this, obj);
            case 491:
                return invoke$491(this, obj);
            case 492:
                return invoke$492(this, obj);
            case 493:
                return invoke$493(this, obj);
            case 494:
                return invoke$494(this, obj);
            case 495:
                return invoke$495(this, obj);
            case 496:
                return invoke$496(this, obj);
            case 497:
                return invoke$497(this, obj);
            case 498:
                return invoke$498(this, obj);
            case 499:
                return invoke$499(this, obj);
            case LivePhotoEditExperiments.DEFAULT /* 500 */:
                return invoke$500(this, obj);
            case 501:
                return invoke$501(this, obj);
            case 502:
                return invoke$502(this, obj);
            case 503:
                return invoke$503(this, obj);
            case com.vivo.push.BuildConfig.VERSION_CODE /* 504 */:
                return invoke$504(this, obj);
            case 505:
                return invoke$505(this, obj);
            case 506:
                return invoke$506(this, obj);
            case 507:
                return invoke$507(this, obj);
            case 508:
                return invoke$508(this, obj);
            case 509:
                return invoke$509(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR /* 510 */:
                return invoke$510(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME /* 511 */:
                return invoke$511(this, obj);
            case 512:
                return invoke$512(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID /* 513 */:
                return invoke$513(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE /* 514 */:
                return invoke$514(this, obj);
            case 515:
                return invoke$515(this, obj);
            case 516:
                return invoke$516(this, obj);
            case 517:
                return invoke$517(this, obj);
            case 518:
                return invoke$518(this, obj);
            case 519:
                return invoke$519(this, obj);
            case 520:
                return invoke$520(this, obj);
            case 521:
                return invoke$521(this, obj);
            case 522:
                return invoke$522(this, obj);
            case 523:
                return invoke$523(this, obj);
            case 524:
                return invoke$524(this, obj);
            case 525:
                return invoke$525(this, obj);
            case 526:
                return invoke$526(this, obj);
            case 527:
                return invoke$527(this, obj);
            case 528:
                return invoke$528(this, obj);
            case 529:
                return invoke$529(this, obj);
            case 530:
                return invoke$530(this, obj);
            case 531:
                return invoke$531(this, obj);
            case 532:
                return invoke$532(this, obj);
            case 533:
                return invoke$533(this, obj);
            case 534:
                return invoke$534(this, obj);
            case 535:
                return invoke$535(this, obj);
            case 536:
                return invoke$536(this, obj);
            case 537:
                return invoke$537(this, obj);
            case 538:
                return invoke$538(this, obj);
            case 539:
                return invoke$539(this, obj);
            case 540:
                return invoke$540(this, obj);
            case 541:
                return invoke$541(this, obj);
            case 542:
                return invoke$542(this, obj);
            case 543:
                return invoke$543(this, obj);
            case 544:
                return invoke$544(this, obj);
            case 545:
                return invoke$545(this, obj);
            case 546:
                return invoke$546(this, obj);
            case 547:
                return invoke$547(this, obj);
            case 548:
                return invoke$548(this, obj);
            case 549:
                return invoke$549(this, obj);
            case 550:
                return invoke$550(this, obj);
            case 551:
                return invoke$551(this, obj);
            case 552:
                return invoke$552(this, obj);
            case 553:
                return invoke$553(this, obj);
            case 554:
                return invoke$554(this, obj);
            case 555:
                return invoke$555(this, obj);
            case 556:
                return invoke$556(this, obj);
            case 557:
                return invoke$557(this, obj);
            case 558:
                return invoke$558(this, obj);
            case 559:
                return invoke$559(this, obj);
            case 560:
                return invoke$560(this, obj);
            case 561:
                return invoke$561(this, obj);
            case 562:
                return invoke$562(this, obj);
            case 563:
                return invoke$563(this, obj);
            case 564:
                return invoke$564(this, obj);
            case 565:
                return invoke$565(this, obj);
            case 566:
                return invoke$566(this, obj);
            case 567:
                return invoke$567(this, obj);
            case 568:
                return invoke$568(this, obj);
            case 569:
                return invoke$569(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS371S0000000_16(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        return (String) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        State it = (State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        ((Boolean) obj).booleanValue();
        return "composer1";
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C733290Siq it = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C733290Siq it = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC700170RRs it = (InterfaceC700170RRs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C0RBL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setRequestCode(10004);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC688950QtW flashMobStickerApi = (InterfaceC688950QtW) obj;
        Intrinsics.checkNotNullParameter(flashMobStickerApi, "flashMobStickerApi");
        flashMobStickerApi.Lf(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EditStickerAdaptApi it = (EditStickerAdaptApi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.ZS0(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC690860Qwb it = (InterfaceC690860Qwb) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.applyBeauty();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC700170RRs it = (InterfaceC700170RRs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof FetchUserStickerHandler);
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C676990QaE it = (C676990QaE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Bundle bundle = (Bundle) obj;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putBoolean("key_photo_select_show_gif", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C2381311I3q build = (C2381311I3q) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC705870Rfi finish = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(finish, "$this$finish");
        finish.param("use_cache", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC705870Rfi monitor = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(monitor, "$this$monitor");
        monitor.param("glcache_failed", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC705870Rfi finish = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(finish, "$this$finish");
        finish.param("use_cache", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setMusicRecType(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof DuxAccountActionButton);
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC705870Rfi finish = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(finish, "$this$finish");
        finish.param("use_cache", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC705870Rfi finish = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(finish, "$this$finish");
        finish.param("use_cache", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC705870Rfi finish = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(finish, "$this$finish");
        finish.param("use_cache", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC705870Rfi monitor = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(monitor, "$this$monitor");
        monitor.param("glcache_failed", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC705870Rfi finish = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(finish, "$this$finish");
        finish.param("use_cache", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC705870Rfi monitor = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(monitor, "$this$monitor");
        monitor.param("glcache_failed", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new EditToolbarViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof DuxAccountActionButton);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Bundle bundle = (Bundle) obj;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putBoolean("key_photo_select_show_gif", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Bundle bundle = (Bundle) obj;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putBoolean("key_photo_select_show_gif", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof DuxAccountActionButton);
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC692890Qzs it = (InterfaceC692890Qzs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.tw0(C685650QoC.class);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC685160QnP aspectRatioApiComponent = (InterfaceC685160QnP) obj;
        Intrinsics.checkNotNullParameter(aspectRatioApiComponent, "aspectRatioApiComponent");
        aspectRatioApiComponent.enable(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC730710Seg it = (InterfaceC730710Seg) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.ZS0(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC692890Qzs recordControlApi = (InterfaceC692890Qzs) obj;
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        recordControlApi.tw0(C684430QmE.class);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC685240QnX speedApiComponent = (InterfaceC685240QnX) obj;
        Intrinsics.checkNotNullParameter(speedApiComponent, "speedApiComponent");
        speedApiComponent.tc1(0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof DuxAccountActionButton);
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC688950QtW flashMobStickerApi = (InterfaceC688950QtW) obj;
        Intrinsics.checkNotNullParameter(flashMobStickerApi, "flashMobStickerApi");
        flashMobStickerApi.Lf(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC730710Seg it = (InterfaceC730710Seg) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.ZS0(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC690860Qwb it = (InterfaceC690860Qwb) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.applyBeauty();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C680980Qgf setState = (C680980Qgf) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C680980Qgf.LIZ(setState, null, false, null, 5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C680840QgR setState = (C680840QgR) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C680840QgR.LIZ(setState, 0, true, false, 11);
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C680840QgR setState = (C680840QgR) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C680840QgR.LIZ(setState, 0, false, false, 11);
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C680840QgR setState = (C680840QgR) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C680840QgR.LIZ(setState, 0, true, false, 11);
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C680840QgR setState = (C680840QgR) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C680840QgR.LIZ(setState, 0, true, false, 10);
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("type", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("type", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EffectTrackEvent it = (EffectTrackEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.needReportInEdit());
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EffectTrackEvent it = (EffectTrackEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.needReportInPublish());
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            return "composer1";
        }
        return "beautifynew1";
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        SessionContextChangeEvent it = (SessionContextChangeEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof SessionContextChangeEvent.DidChange);
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        DyliteShootConfigs$LowQualityType it = (DyliteShootConfigs$LowQualityType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return AnonymousClass0436.LIZLLL(parent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return AnonymousClass0436.LIZLLL(parent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EditStickerAdaptApi it = (EditStickerAdaptApi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.ZS0(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0RAC it = (C0RAC) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C0RAE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        TimeSpeedModelExtension it = (TimeSpeedModelExtension) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (StickerPoi) it.getFromRecordExtras("extra_key_sticker_poi");
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC705870Rfi monitor = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(monitor, "$this$monitor");
        monitor.finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC705870Rfi monitor = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(monitor, "$this$monitor");
        monitor.finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC705870Rfi monitor = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(monitor, "$this$monitor");
        monitor.LIZ(null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C695500R9t it = (C695500R9t) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0RAC it = (C0RAC) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C0RAE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        SessionContextChangeEvent it = (SessionContextChangeEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof SessionContextChangeEvent.DidChange);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0RAP it = (C0RAP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C695620RAf(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0RAC it = (C0RAC) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C0RAE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C695500R9t it = (C695500R9t) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C695500R9t it = (C695500R9t) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        VEVideoEncodeSettings.Builder it = (VEVideoEncodeSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setSupportHwEnc(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        CameraComponentModel it = (CameraComponentModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        CameraComponentModel it = (CameraComponentModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        CameraComponentModel it = (CameraComponentModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        CameraComponentModel cameraComponentModel = (CameraComponentModel) obj;
        Intrinsics.checkNotNullParameter(cameraComponentModel, "cameraComponentModel");
        return Boolean.valueOf(!cameraComponentModel.k);
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC700170RRs it = (InterfaceC700170RRs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C697490RHk);
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Intrinsics.checkNotNullParameter((C683990QlW) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC688950QtW flashMobStickerApi = (InterfaceC688950QtW) obj;
        Intrinsics.checkNotNullParameter(flashMobStickerApi, "flashMobStickerApi");
        flashMobStickerApi.Lf(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC730710Seg it = (InterfaceC730710Seg) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.ZS0(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC690860Qwb it = (InterfaceC690860Qwb) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.applyBeauty();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC692890Qzs recordControlApi = (InterfaceC692890Qzs) obj;
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        recordControlApi.tw0(C684430QmE.class);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC690940Qwj beautyApi = (InterfaceC690940Qwj) obj;
        Intrinsics.checkNotNullParameter(beautyApi, "beautyApi");
        beautyApi.VZ("record");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC684500QmL it = (InterfaceC684500QmL) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.Yj0(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC685160QnP it = (InterfaceC685160QnP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.enable(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC681350QhG maskApiComponent = (InterfaceC681350QhG) obj;
        Intrinsics.checkNotNullParameter(maskApiComponent, "maskApiComponent");
        maskApiComponent.Q51(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC690940Qwj beautyApi = (InterfaceC690940Qwj) obj;
        Intrinsics.checkNotNullParameter(beautyApi, "beautyApi");
        beautyApi.VZ("record");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC730710Seg it = (InterfaceC730710Seg) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.ZS0(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC685160QnP aspectRatioApiComponent = (InterfaceC685160QnP) obj;
        Intrinsics.checkNotNullParameter(aspectRatioApiComponent, "aspectRatioApiComponent");
        aspectRatioApiComponent.enable(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC685800QoR tabRootApi = (InterfaceC685800QoR) obj;
        Intrinsics.checkNotNullParameter(tabRootApi, "tabRootApi");
        tabRootApi.Ng0(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC692890Qzs recordControlApi = (InterfaceC692890Qzs) obj;
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        recordControlApi.tw0(C684430QmE.class);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC685240QnX speedApiComponent = (InterfaceC685240QnX) obj;
        Intrinsics.checkNotNullParameter(speedApiComponent, "speedApiComponent");
        speedApiComponent.Mo(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC685240QnX speedApiComponent = (InterfaceC685240QnX) obj;
        Intrinsics.checkNotNullParameter(speedApiComponent, "speedApiComponent");
        speedApiComponent.tc1(0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC692890Qzs it = (InterfaceC692890Qzs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.tw0(C685650QoC.class);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC685160QnP aspectRatioApiComponent = (InterfaceC685160QnP) obj;
        Intrinsics.checkNotNullParameter(aspectRatioApiComponent, "aspectRatioApiComponent");
        aspectRatioApiComponent.enable(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC730710Seg it = (InterfaceC730710Seg) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.ZS0(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0R1X.LIZ((Effect) obj, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("use_fragment", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0R76 it = (C0R76) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = C162900d6.LIZ;
        it.LIZJ = C162900d6.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC730710Seg it = (InterfaceC730710Seg) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.ZS0(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC683730Ql6 commentStickerComponent = (InterfaceC683730Ql6) obj;
        Intrinsics.checkNotNullParameter(commentStickerComponent, "commentStickerComponent");
        commentStickerComponent.LIZ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0RAP it = (C0RAP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C0RAT(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setAutoLoadMusicId("");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("activity_on_resume", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("activity_on_resume", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("activity_on_resume", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("activity_on_start", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("activity_on_start", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("activity_on_start", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        PagePerformanceCameraCompatDSL performance = (PagePerformanceCameraCompatDSL) obj;
        Intrinsics.checkNotNullParameter(performance, "$this$performance");
        performance.setCreateLazyAttachTiming(ScheduleType.CAMERA_FRAME_AVAILABLE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        FeatureCameraToolbarDSL toolbar = (FeatureCameraToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        toolbar.setForceExpand(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setMusicRecType(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        MusicModel music = (MusicModel) obj;
        Intrinsics.checkNotNullParameter(music, "music");
        StickerMusicFetcherImpl.LIZJ(music);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        MusicModel music = (MusicModel) obj;
        Intrinsics.checkNotNullParameter(music, "music");
        StickerMusicFetcherImpl.LIZJ(music);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        AsyncAIEffectUtils asyncAIEffectUtils = AsyncAIEffectUtils.LIZ;
        AsyncAIEffectUtils.LJIIIIZZ = iIntValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        return Boolean.valueOf(C0R1X.LIZ((Effect) obj, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        return Boolean.valueOf(DiyPropParser.LIZJ((Effect) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Effect effect = (Effect) obj;
        Intrinsics.checkNotNullParameter(effect, "effect");
        return C697470RHi.LIZLLL(effect);
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC700170RRs it = (InterfaceC700170RRs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C697490RHk);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C705740RfV featurePool = (C705740RfV) obj;
        Intrinsics.checkNotNullParameter(featurePool, "$this$featurePool");
        featurePool.LIZ(0, "use_effect");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(C0RQX.LJII(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Effect effect = (Effect) obj;
        if (effect != null) {
            return C418540GMn.LJIIJ(effect);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String recId = it.getRecId();
        if (recId == null) {
            return "0";
        }
        return recId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC700170RRs it = (InterfaceC700170RRs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C532860KoL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0R1X.LIZ((Effect) obj, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        RecordStickerLogicComponent it = (RecordStickerLogicComponent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.G3.setDirectNextApply(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0R1X.LIZ((Effect) obj, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Lifecycle it = (Lifecycle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new DTextStickerEditViewModelV2(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0G78 it = (C0G78) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C692380Qz3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC700170RRs it = (InterfaceC700170RRs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof SlowMotionStickerHandler);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        FeatureCameraToolbarDSL toolbar = (FeatureCameraToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        toolbar.setForceExpand(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC685240QnX speedApiComponent = (InterfaceC685240QnX) obj;
        Intrinsics.checkNotNullParameter(speedApiComponent, "speedApiComponent");
        speedApiComponent.Mo(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C2274301DtJ config = (C2274301DtJ) obj;
        Intrinsics.checkNotNullParameter(config, "$this$config");
        config.LIZIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new EditGestureViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Bundle bundle = (Bundle) obj;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putBoolean("key_photo_select_show_gif", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        FeatureCameraToolbarDSL toolbar = (FeatureCameraToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        toolbar.setForceExpand(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Bundle it = (Bundle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.putBoolean("key_av_album_default_single", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("error_code", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC690940Qwj beautyApi = (InterfaceC690940Qwj) obj;
        Intrinsics.checkNotNullParameter(beautyApi, "beautyApi");
        beautyApi.VZ("live");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC690940Qwj beautyApi = (InterfaceC690940Qwj) obj;
        Intrinsics.checkNotNullParameter(beautyApi, "beautyApi");
        beautyApi.p(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC688950QtW flashMobStickerApi = (InterfaceC688950QtW) obj;
        Intrinsics.checkNotNullParameter(flashMobStickerApi, "flashMobStickerApi");
        flashMobStickerApi.Lf(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC730710Seg it = (InterfaceC730710Seg) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.ZS0(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC685160QnP aspectRatioApiComponent = (InterfaceC685160QnP) obj;
        Intrinsics.checkNotNullParameter(aspectRatioApiComponent, "aspectRatioApiComponent");
        aspectRatioApiComponent.enable(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC690860Qwb it = (InterfaceC690860Qwb) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.applyBeauty();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC700170RRs it = (InterfaceC700170RRs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C701160RVn);
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("event_status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new ImageResponse(-1, null, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new VideoResponse(-1, null, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new EditPhotoCanvasViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new EditCornerViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new EditFilterIndicatorViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new com.ss.android.ugc.gamora.editor.gesture.EditGestureViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new BirthdayBlessViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new EnhanceAddTextViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new TextContentViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new EditToolbarViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new EditToolbarViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Lazy lazy = AlbumLivePhotoRepo.LIZ;
        AlbumLivePhotoRepo.LIZJ = (Effect) obj;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new FlashMobStickerEditViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new HashTagStickerEditViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new MentionStickerEditViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new PoiStickerEditViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC730710Seg it = (InterfaceC730710Seg) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.ZS0(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC688950QtW flashMobStickerApi = (InterfaceC688950QtW) obj;
        Intrinsics.checkNotNullParameter(flashMobStickerApi, "flashMobStickerApi");
        flashMobStickerApi.Lf(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC730710Seg it = (InterfaceC730710Seg) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.ZS0(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setAutoLoadMusicId("");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setMusicRecType(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC730710Seg it = (InterfaceC730710Seg) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.ZS0(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC700170RRs it = (InterfaceC700170RRs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof DiyPropUploadPicHandler);
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC700170RRs it = (InterfaceC700170RRs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof DiyPropUploadVideoHandler);
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC700170RRs it = (InterfaceC700170RRs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C699590RPm);
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC700170RRs it = (InterfaceC700170RRs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C0ROK);
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC700170RRs it = (InterfaceC700170RRs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C0RHY);
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC700170RRs it = (InterfaceC700170RRs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C0RLK);
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC700170RRs it = (InterfaceC700170RRs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C0R6N);
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC700170RRs it = (InterfaceC700170RRs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C0RHY);
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return AnonymousClass0436.LIZLLL(parent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C268930AZc.LIZIZ("MiniGameAnchorServiceImpl", "openPlatform showRankDialogError", null);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("error_code", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Bitmap it = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C2293811Ejg.LIZ(it, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("error_code", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        MyMediaModel newestMediaModel = (MyMediaModel) obj;
        Intrinsics.checkNotNullParameter(newestMediaModel, "newestMediaModel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("error_code", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        MyMediaModel newestMediaModel = (MyMediaModel) obj;
        Intrinsics.checkNotNullParameter(newestMediaModel, "newestMediaModel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C702850Raq data = (C702850Raq) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        return Boolean.valueOf(data.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("open_beauty", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC700170RRs it = (InterfaceC700170RRs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C0RLK);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Bundle it = (Bundle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.putBoolean("key_av_album_default_single", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Bundle albumBundle = (Bundle) obj;
        Intrinsics.checkNotNullParameter(albumBundle, "albumBundle");
        albumBundle.putBoolean("key_photo_select_show_gif", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Bundle it = (Bundle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.putBoolean("key_av_album_default_single", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Bundle it = (Bundle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.putBoolean("key_av_album_default_single", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC700170RRs it = (InterfaceC700170RRs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C0RLK);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C2274301DtJ config = (C2274301DtJ) obj;
        Intrinsics.checkNotNullParameter(config, "$this$config");
        config.LIZIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C705740RfV featurePool = (C705740RfV) obj;
        Intrinsics.checkNotNullParameter(featurePool, "$this$featurePool");
        featurePool.LIZ(1, "edit_is_advance_edit");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C705740RfV featurePool = (C705740RfV) obj;
        Intrinsics.checkNotNullParameter(featurePool, "$this$featurePool");
        featurePool.LIZ(0, "edit_is_advance_edit");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0RAP it = (C0RAP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C705190Rec.LIZ(0, it, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Throwable th = (Throwable) obj;
        C268930AZc.LIZIZ("subscribeFail", String.valueOf(th.getMessage()), th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        TextView setLeftTextAttrs = (TextView) obj;
        Intrinsics.checkNotNullParameter(setLeftTextAttrs, "$this$setLeftTextAttrs");
        setLeftTextAttrs.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(setLeftTextAttrs.getResources(), R.color.TextPrimary));
        setLeftTextAttrs.setTextSize(1, 15.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        DmtTextView it = (DmtTextView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setTypeface(Typeface.defaultFromStyle(1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        DmtTextView it = (DmtTextView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setTypeface(Typeface.defaultFromStyle(1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC690940Qwj beautyApi = (InterfaceC690940Qwj) obj;
        Intrinsics.checkNotNullParameter(beautyApi, "beautyApi");
        if (C0RR2.LIZ) {
            beautyApi.td();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "enter_video_shoot_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        VEVideoEncodeSettings.Builder it = (VEVideoEncodeSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setMaxCacheDuration(-1);
        it.setKeyFrameDuration(-1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC690940Qwj it = (InterfaceC690940Qwj) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2316808vj.LIZ(true, new ALambdaS847S0100000_16(it, 334));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(pathStart, "click_next", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        long jCurrentTimeMillis = System.currentTimeMillis();
        pathStart.step("click_next", Long.valueOf(jCurrentTimeMillis));
        pathStart.param("click_next", jCurrentTimeMillis);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(pathStart, "start_activity", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        VESize it = (VESize) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.height);
        sb.append('x');
        sb.append(it.width);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        FeatureCameraToolbarDSL toolbar = (FeatureCameraToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        Boolean bool = Boolean.TRUE;
        toolbar.setForceExpand(bool);
        toolbar.setForceAllTextNotDisappear(bool);
        toolbar.setForceContentDescUnder(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        FeatureCameraToolbarDSL toolbar = (FeatureCameraToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        Boolean bool = Boolean.TRUE;
        toolbar.setForceExpand(bool);
        toolbar.setForceAllTextNotDisappear(bool);
        toolbar.setForceContentDescUnder(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        if (!C0RHF.LIZ((String) obj) && CategoryEffectFetchByPageExperiment.support()) {
            return new C1823420xRR();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        MediaModel it = (MediaModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String lngLatStr = it.getLngLatStr();
        Intrinsics.checkNotNullExpressionValue(lngLatStr, "getLngLatStr(...)");
        return lngLatStr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        if (!C0RHF.LIZ((String) obj) && CategoryEffectFetchByPageExperiment.support()) {
            return new C1823420xRR();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        ToolbarConfigUIDSL configUI = (ToolbarConfigUIDSL) obj;
        Intrinsics.checkNotNullParameter(configUI, "$this$configUI");
        configUI.setConfigName("switching");
        configUI.setItemVisible(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        ToolbarConfigUIDSL configUI = (ToolbarConfigUIDSL) obj;
        Intrinsics.checkNotNullParameter(configUI, "$this$configUI");
        configUI.setConfigName("flash");
        configUI.setItemNameRes(Integer.valueOf(R.string.__res_0x7f1177e6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        FeatureCameraToolbarDSL toolbar = (FeatureCameraToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        toolbar.configUI(get$arr$(150));
        toolbar.configUI(get$arr$(151));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC685810QoS it = (InterfaceC685810QoS) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.IH0().k4();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC688950QtW flashMobSticker = (InterfaceC688950QtW) obj;
        Intrinsics.checkNotNullParameter(flashMobSticker, "flashMobSticker");
        flashMobSticker.Lf(true);
        flashMobSticker.OT();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C681080Qgp setState = (C681080Qgp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C681080Qgp.LIZ(setState, null, true, true, null, false, 57);
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C681080Qgp setState = (C681080Qgp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C681080Qgp.LIZ(setState, null, false, true, null, false, 57);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C681080Qgp setState = (C681080Qgp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C681080Qgp.LIZ(setState, null, true, false, null, false, 57);
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C681080Qgp setState = (C681080Qgp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C681080Qgp.LIZ(setState, CollectionsKt__CollectionsKt.emptyList(), false, true, null, false, 56);
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C681080Qgp setState = (C681080Qgp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C681080Qgp.LIZ(setState, null, false, false, null, false, 31);
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C681080Qgp setState = (C681080Qgp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C681080Qgp.LIZ(setState, null, false, false, null, true, 31);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("success ");
        sb.append((BaseResponse) obj);
        C417920GKd.LJI("aigcUgcFusionFeedback", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C680850QgS setState = (C680850QgS) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C680850QgS.LIZ(setState, new Pair(Boolean.FALSE, null), null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C680850QgS setState = (C680850QgS) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C680850QgS.LIZ(setState, new Pair(Boolean.FALSE, null), null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(pathStart, "album_first_frame_start", null, 2, null);
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(pathStart, "to_upload_activity", null, 2, null);
        pathStart.param("start_type", "start_activity");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "load_beauty_component_start", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_beauty_first_frame", new ALambdaS900S0100000_16((C0QNS) obj, 415));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        CutVideoState setState = (CutVideoState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.quitEvent, new JediUnitEvent());
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) throws JSONException {
        JSONObject creativeMobEvent = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.put("tab_name", "mp_homepage");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        CutVideoState setState = (CutVideoState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new JediUnitEvent(), setState.nextEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC700400RSp duetLayoutApi = (InterfaceC700400RSp) obj;
        Intrinsics.checkNotNullParameter(duetLayoutApi, "duetLayoutApi");
        duetLayoutApi.LT(C1390150mAc.LIZIZ(C700480RSx.LJ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set memory data error ");
        sb.append((Throwable) obj);
        C268930AZc.LIZIZ("MemoryContextService", StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        MediaModel mediaModel = (MediaModel) obj;
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        String lngLatStr = mediaModel.getLngLatStr();
        Intrinsics.checkNotNullExpressionValue(lngLatStr, "getLngLatStr(...)");
        return lngLatStr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C676610QZc setState = (C676610QZc) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C676610QZc.LIZ(setState, new UIEvent(Boolean.TRUE), null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC688950QtW flashMobStickerApi = (InterfaceC688950QtW) obj;
        Intrinsics.checkNotNullParameter(flashMobStickerApi, "flashMobStickerApi");
        flashMobStickerApi.Lf(false);
        flashMobStickerApi.OT();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(MiPushCommandMessage.KEY_REASON, LiveTabMobHelper.LIZIZ);
        creativeMobEvent.appendParam("shoot_way", LiveTabMobHelper.LIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) throws JSONException {
        JSONObject creativeMobEvent = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.put("tab_name", "mp_homepage");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        MediaModel mediaModel = (MediaModel) obj;
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        String lngLatStr = mediaModel.getLngLatStr();
        Intrinsics.checkNotNullExpressionValue(lngLatStr, "getLngLatStr(...)");
        return lngLatStr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.count$default(path, "flip_camera_count", 0, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        CameraComponentModel cameraComponentModel = (CameraComponentModel) obj;
        Intrinsics.checkNotNullParameter(cameraComponentModel, "cameraComponentModel");
        C704590Rde.LIZIZ = cameraComponentModel.LIZIZ().isEmpty();
        return Integer.valueOf(C704590Rde.LIZIZ() ? 1 : 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(pathStart, "album_first_frame_start", null, 2, null);
        pathStart.param("start_type", "click_upload");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C687130Qqa setState = (C687130Qqa) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C687130Qqa.LIZ(setState, null, null, null, new UIEvent(Unit.INSTANCE), null, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Map.Entry it = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(C687490QrA.LIZ((CameraShootMode) it.getKey()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(entry, "entry");
        return Boolean.valueOf(C687490QrA.LIZ((CameraShootMode) entry.getKey()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC690940Qwj beautyApi = (InterfaceC690940Qwj) obj;
        Intrinsics.checkNotNullParameter(beautyApi, "beautyApi");
        if (C0RR2.LIZ) {
            beautyApi.td();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC690730QwO it = (InterfaceC690730QwO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.Lg();
        it.R7(3, false);
        it.s9(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC685240QnX speedApiComponent = (InterfaceC685240QnX) obj;
        Intrinsics.checkNotNullParameter(speedApiComponent, "speedApiComponent");
        if (C2268221DjV.LIZ().LJIJJLI().getSpeedPanelOpen(false)) {
            speedApiComponent.Mo(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC685810QoS musicRootApi = (InterfaceC685810QoS) obj;
        Intrinsics.checkNotNullParameter(musicRootApi, "musicRootApi");
        musicRootApi.IH0().LIZ(Boolean.FALSE, null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0RHL stickerApi = (C0RHL) obj;
        Intrinsics.checkNotNullParameter(stickerApi, "stickerApi");
        StickerCoreApiExtensionsKt.LIZIZ(stickerApi);
        C700060RRh.LJIIIIZZ(stickerApi, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC688950QtW flashMobStickerApi = (InterfaceC688950QtW) obj;
        Intrinsics.checkNotNullParameter(flashMobStickerApi, "flashMobStickerApi");
        flashMobStickerApi.Lf(true);
        flashMobStickerApi.OT();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC685810QoS it = (InterfaceC685810QoS) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.IH0().k4();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC688950QtW flashMobSticker = (InterfaceC688950QtW) obj;
        Intrinsics.checkNotNullParameter(flashMobSticker, "flashMobSticker");
        flashMobSticker.Lf(true);
        flashMobSticker.OT();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C2274301DtJ config = (C2274301DtJ) obj;
        Intrinsics.checkNotNullParameter(config, "$this$config");
        config.getClass();
        config.LIZ = SupportRecordComponentsLoadOnDemand.LIZ();
        config.LIZJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_4k_enable", Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "record_all_component_create_start", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "record_all_component_create_end", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C2274301DtJ config = (C2274301DtJ) obj;
        Intrinsics.checkNotNullParameter(config, "$this$config");
        config.getClass();
        config.LIZ = SupportRecordComponentsLoadOnDemand.LIZ();
        config.LIZJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        final Function0 action = (Function0) obj;
        Intrinsics.checkNotNullParameter(action, "action");
        boolean z = C163000d7.LIZ;
        if (C163000d7.LIZ) {
            RecordTaskManager.LIZ(new ITask() { // from class: X.0RPd
                @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
                public final boolean directlyRun() {
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
                public final void run() {
                    action.invoke();
                }
            });
        } else {
            action.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("use_fragment", true);
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "activity_on_create", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("use_fragment", true);
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "activity_on_create", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        pathStart.param("use_fragment", true);
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(pathStart, "activity_on_create", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("use_fragment", true);
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "activity_on_create", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("use_fragment", true);
        path.step("activity_on_resume", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("use_fragment", true);
        path.step("activity_on_resume", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("use_fragment", true);
        path.step("activity_on_resume", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("use_fragment", true);
        path.step("activity_on_start", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("use_fragment", true);
        path.step("activity_on_start", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("use_fragment", true);
        path.step("activity_on_start", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upgrade fail, error: ");
        sb.append((Throwable) obj);
        C268930AZc.LIZIZ("MemoryContextService", StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "record_scene_create_end", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "activity_resume_end", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "activity_resume_end", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "activity_resume_end", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "activity_on_create", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "activity_on_resume", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_post_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Asset asset = new Asset();
        asset.setAsset_id_(UUID.randomUUID().toString());
        asset.setMedia_type_(AssetMediaType.kAssetTypeImage);
        asset.setSource_(it);
        return asset;
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "activity_resume_end", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "first_do_frame_end", null, 2, null);
        path.pathEnd();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "activity_on_create", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "activity_on_resume", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC688950QtW flashMobSticker = (InterfaceC688950QtW) obj;
        Intrinsics.checkNotNullParameter(flashMobSticker, "flashMobSticker");
        flashMobSticker.Lf(true);
        flashMobSticker.OT();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Map mark = (Map) obj;
        Intrinsics.checkNotNullParameter(mark, "$this$mark");
        mark.put("isFromOtherPlatform", "true");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C2274301DtJ config = (C2274301DtJ) obj;
        Intrinsics.checkNotNullParameter(config, "$this$config");
        config.getClass();
        config.LIZ = SupportRecordComponentsLoadOnDemand.LIZ();
        config.LIZJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("view_set_surface", Long.valueOf(System.currentTimeMillis()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("verecord_init_start", Long.valueOf(System.currentTimeMillis()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("camera_start_preview", Long.valueOf(System.currentTimeMillis()));
        path.param("param_inner_start_camera_preview", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("verecord_init_end", Long.valueOf(System.currentTimeMillis()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "apply_effect_start", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_post_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        pathStart.step("click_next", Long.valueOf(System.currentTimeMillis()));
        pathStart.param("is_social_camera", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("creation_created", Long.valueOf(System.currentTimeMillis()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("keyboard_show", Long.valueOf(System.currentTimeMillis()));
        path.pathEnd();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("nav_edit", Long.valueOf(System.currentTimeMillis()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        pathStart.step("click_next", Long.valueOf(System.currentTimeMillis()));
        pathStart.param("is_social_camera", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("sticker_env_ready", Long.valueOf(System.currentTimeMillis()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0RBX aigcSyncStickerComponent = (C0RBX) obj;
        Intrinsics.checkNotNullParameter(aigcSyncStickerComponent, "aigcSyncStickerComponent");
        aigcSyncStickerComponent.oT0();
        aigcSyncStickerComponent.Fz0(false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        final Runnable runnable = (Runnable) obj;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        RecordTaskManager.LIZIZ(new ITask() { // from class: X.0RP5
            @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
            public final boolean directlyRun() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
            public final void run() {
                runnable.run();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC705880Rfj multiMonitor = (InterfaceC705880Rfj) obj;
        Intrinsics.checkNotNullParameter(multiMonitor, "$this$multiMonitor");
        multiMonitor.LIZ("tool_perf_record_apply_slide_panel_prop", "on_stop");
        multiMonitor.LIZ("tool_perf_record_open_prop_slide_panel", "on_stop");
        multiMonitor.LIZ("tool_perf_record_open_album", "on_stop");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "load_music_resource_start", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "load_effect_resource_start", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC705880Rfj multiMonitor = (InterfaceC705880Rfj) obj;
        Intrinsics.checkNotNullParameter(multiMonitor, "$this$multiMonitor");
        multiMonitor.step("tool_perf_record_open_prop_slide_panel", "download_prop_finish", null);
        multiMonitor.step("tool_perf_record_apply_slide_panel_prop", "start_effect_apply", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "load_effect_component_start", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("is_pre_load", ProfileManager.VERSION);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.finishFlag("add_param_flag__1");
        path.pathEndWait("effect_first_frame_end");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC705880Rfj multiMonitor = (InterfaceC705880Rfj) obj;
        Intrinsics.checkNotNullParameter(multiMonitor, "$this$multiMonitor");
        multiMonitor.LIZ("tool_perf_record_open_prop_slide_panel", "cancel_reason_close_panel");
        multiMonitor.LIZ("tool_perf_record_apply_slide_panel_prop", "close_panel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC705880Rfj multiMonitor = (InterfaceC705880Rfj) obj;
        Intrinsics.checkNotNullParameter(multiMonitor, "$this$multiMonitor");
        multiMonitor.LIZ("tool_perf_record_open_prop_slide_panel", "cancel_reason_close_panel");
        multiMonitor.LIZ("tool_perf_record_apply_slide_panel_prop", "close_panel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        RecordHandsFreeState setState = (RecordHandsFreeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, setState.isSelected, false, new C693740R2z());
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        RecordHandsFreeState setState = (RecordHandsFreeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C1G59.LIZJ(C1339120kqJ.LIZIZ, "ZAG-D RecordHandsFreeComponent-onHandsFree: select");
        return setState.copy(setState.isRecording, true, false, new C693740R2z());
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        RecordHandsFreeState setState = (RecordHandsFreeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.isRecording, false, true, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        RecordHandsFreeState setState = (RecordHandsFreeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.isRecording, false, false, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        RecordHandsFreeState setState = (RecordHandsFreeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(true, false, false, new C0R30());
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Triple triple = (Triple) obj;
        Intrinsics.checkNotNullParameter(triple, "triple");
        return new Pair(triple.getSecond(), triple.getThird());
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        FeatureCameraToolbarDSL toolbar = (FeatureCameraToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        toolbar.setForceExpand(Boolean.TRUE);
        toolbar.setForceDisableToolbarItems(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"aiargument", "flash_mob", "microphone"}));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        CameraPromptDSL cameraPrompt = (CameraPromptDSL) obj;
        Intrinsics.checkNotNullParameter(cameraPrompt, "$this$cameraPrompt");
        Boolean bool = Boolean.TRUE;
        cameraPrompt.setDisableFamiliarBegForStayPrompt(bool);
        cameraPrompt.setDisableRecordPunishedPrompt(bool);
        cameraPrompt.setDisablePunishedStatus(bool);
        cameraPrompt.setLivePhotoRepoNamePrex("im_");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        UIAdjustDSL uiAdjust = (UIAdjustDSL) obj;
        Intrinsics.checkNotNullParameter(uiAdjust, "$this$uiAdjust");
        Boolean bool = Boolean.TRUE;
        uiAdjust.setShowBottomTabImStyle(bool);
        uiAdjust.setNeedShowQuickShootTopTab(Boolean.FALSE);
        uiAdjust.setLandingQuickShootMode(bool);
        uiAdjust.setForbidSchemeIcon(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        FeatureCameraEncodeSettingDSL encodeSetting = (FeatureCameraEncodeSettingDSL) obj;
        Intrinsics.checkNotNullParameter(encodeSetting, "$this$encodeSetting");
        encodeSetting.setConfigRecordBitrate(Float.valueOf(1.2f));
        encodeSetting.setConfigResolution(OutputResolution.Resolution_720P);
        IMLog.i("IMShootUtils, configRecordBitrate and Resolution");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        FeatureCameraEffectDSL effect = (FeatureCameraEffectDSL) obj;
        Intrinsics.checkNotNullParameter(effect, "$this$effect");
        effect.setEnable((EnableMode) IMShootConfig.LIZIZ.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        if (!C0RHF.LIZ((String) obj) && CategoryEffectFetchByPageExperiment.support()) {
            return new C1823420xRR();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(Unit.class, null, new AbstractC716790RxK<Unit>() { // from class: X.0Qyq
            @Override // X.AbstractC716790RxK
            public final Unit LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return Unit.INSTANCE;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "tool_bar_component_create_start", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C683890QlM setState = (C683890QlM) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C683890QlM(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C683890QlM setState = (C683890QlM) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C683890QlM(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "activity_resume_end", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "ve_editor_prepare", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniPreviewBitmap: get bitmap fail when onPlayerPrepared , cause of ");
        sb.append((Throwable) obj);
        C1G59.LJI(infiniFramework, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0QZ3 it = (C0QZ3) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1B1B1B"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", "ai_chat");
        creativeMobEvent.appendParam("enter_from", "ai_chat");
        creativeMobEvent.appendParam("button_type", "click_picture");
        creativeMobEvent.builder();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0QZO setState = (C0QZO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0QZO.LIZ(setState, null, null, null, null, new UIEvent(Boolean.FALSE), 15);
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0QZO setState = (C0QZO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0QZO.LIZ(setState, null, null, null, null, new UIEvent(Boolean.TRUE), 15);
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0QZO setState = (C0QZO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0QZO.LIZ(setState, null, null, null, null, new UIEvent(Boolean.TRUE), 15);
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0QZO setState = (C0QZO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0QZO.LIZ(setState, new C0QSQ(0), null, null, null, null, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Bundle bundle = (Bundle) obj;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        FragmentBundleDataDelegateKt.put(bundle, "extra_perf_pre_page", "video_edit_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C2352701GwT setState = (C2352701GwT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2352701GwT.LIZ(setState, null, null, null, false, null, 0, 0L, true, null, null, 1919);
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C2352701GwT setState = (C2352701GwT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2352701GwT.LIZ(setState, null, null, null, false, null, 0, 0L, false, new C693630R2o(Boolean.TRUE), null, 1791);
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C2352701GwT setState = (C2352701GwT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2352701GwT.LIZ(setState, null, null, null, false, new C693630R2o(Boolean.FALSE), 0, 0L, false, null, null, 2031);
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C2352701GwT setState = (C2352701GwT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2352701GwT.LIZ(setState, null, null, null, false, new C693630R2o(Boolean.TRUE), 0, 0L, false, null, null, 2031);
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C2352701GwT setState = (C2352701GwT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2352701GwT.LIZ(setState, null, null, null, false, new C693630R2o(Boolean.FALSE), 0, 0L, false, null, null, 2031);
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C2352701GwT setState = (C2352701GwT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2352701GwT.LIZ(setState, null, null, null, false, new C693630R2o(Boolean.TRUE), 0, 0L, false, null, null, 2031);
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C679540QeL setState = (C679540QeL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C679540QeL.LIZ(setState, null, new JediBooleanEvent(false), 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C679540QeL setState = (C679540QeL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C679540QeL.LIZ(setState, null, new JediBooleanEvent(true), 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C691690Qxw setState = (C691690Qxw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C691690Qxw.LIZ(setState, null, null, new JediBooleanEvent(false), null, null, null, null, null, null, null, null, null, 8187);
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C691690Qxw setState = (C691690Qxw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C691690Qxw.LIZ(setState, null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, null, 8183);
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C691690Qxw setState = (C691690Qxw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C691690Qxw.LIZ(setState, null, null, null, null, null, null, null, null, null, null, null, new JediBooleanEvent(false), 4095);
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C691690Qxw setState = (C691690Qxw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C691690Qxw.LIZ(setState, null, null, null, null, null, null, null, null, null, null, null, new JediBooleanEvent(false), 4095);
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C691690Qxw setState = (C691690Qxw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C691690Qxw.LIZ(setState, null, null, new JediBooleanEvent(false), null, null, null, null, null, null, null, null, null, 8187);
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C691690Qxw setState = (C691690Qxw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C691690Qxw.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.FALSE, null, null, null, 7935);
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C691690Qxw setState = (C691690Qxw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C691690Qxw.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.TRUE, null, null, null, 7935);
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C691690Qxw setState = (C691690Qxw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C691690Qxw.LIZ(setState, null, null, new JediBooleanEvent(true), null, null, null, null, null, null, null, null, null, 8187);
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "activity_on_resume", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "activity_on_start", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0QZ3 it = (C0QZ3) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1b1b1b"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        ToolbarConfigUIDSL configUI = (ToolbarConfigUIDSL) obj;
        Intrinsics.checkNotNullParameter(configUI, "$this$configUI");
        configUI.setConfigName("switching");
        configUI.setItemVisible(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC690940Qwj beautyApi = (InterfaceC690940Qwj) obj;
        Intrinsics.checkNotNullParameter(beautyApi, "beautyApi");
        if (C0RR2.LIZ) {
            beautyApi.td();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ImageResponse imageResponse = new ImageResponse();
        imageResponse.setThrowable(it);
        imageResponse.setStatus_code(-1);
        return imageResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ImageResponse imageResponse = new ImageResponse();
        imageResponse.setThrowable(it);
        imageResponse.setStatus_code(-1);
        return imageResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        ToolbarConfigUIDSL configUI = (ToolbarConfigUIDSL) obj;
        Intrinsics.checkNotNullParameter(configUI, "$this$configUI");
        configUI.setConfigName("flash");
        configUI.setItemNameRes(Integer.valueOf(R.string.__res_0x7f1177e6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        VideoResponse videoResponse = new VideoResponse();
        videoResponse.setThrowable(it);
        videoResponse.setStatus_code(-1);
        return videoResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        pathStart.step("click_next", Long.valueOf(System.currentTimeMillis()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(pathStart, "click_next", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        long jCurrentTimeMillis = System.currentTimeMillis();
        pathStart.step("click_next", Long.valueOf(jCurrentTimeMillis));
        pathStart.param("click_next", jCurrentTimeMillis);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        pathStart.step("click_next", Long.valueOf(System.currentTimeMillis()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        VideoSegment it = (VideoSegment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.g);
        sb.append('*');
        sb.append(it.h);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("action_type", "shoot");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        FeatureCameraToolbarDSL toolbar = (FeatureCameraToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        toolbar.configUI(get$arr$(48));
        toolbar.configUI(get$arr$(49));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "activity_resume_end", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EditCornerState setState = (EditCornerState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.cornerVisible, setState.topMargin, setState.bottomMargin, new C0R30());
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EditFilterIndicatorState setStateImmediate = (EditFilterIndicatorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.isAutoUse, setStateImmediate.isShowPrompt, setStateImmediate.currentFilter, new C693740R2z());
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        FeatureCameraToolbarDSL toolbar = (FeatureCameraToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        Boolean bool = Boolean.TRUE;
        toolbar.setForceExpand(bool);
        toolbar.setForceAllTextNotDisappear(bool);
        toolbar.setForceContentDescUnder(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EditFilterIndicatorState setStateImmediate = (EditFilterIndicatorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.isAutoUse, setStateImmediate.isShowPrompt, setStateImmediate.currentFilter, new C0R30());
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "ve_editor_prepare", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EnhanceAddTextState setState = (EnhanceAddTextState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C693740R2z(), setState.interruptOnceEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EnhanceAddTextState setState = (EnhanceAddTextState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C0R30(), setState.interruptOnceEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC688950QtW flashMobStickerApi = (InterfaceC688950QtW) obj;
        Intrinsics.checkNotNullParameter(flashMobStickerApi, "flashMobStickerApi");
        flashMobStickerApi.Lf(true);
        flashMobStickerApi.OT();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        InterfaceC688950QtW flashMobStickerApi = (InterfaceC688950QtW) obj;
        Intrinsics.checkNotNullParameter(flashMobStickerApi, "flashMobStickerApi");
        flashMobStickerApi.Lf(true);
        flashMobStickerApi.OT();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "bottom_tab_component_create_end", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "bottom_tab_component_create_start", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "music_entrance_show", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RecommendMusic recommendMusic = new RecommendMusic();
        recommendMusic.setStatus_code(-1);
        return recommendMusic;
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SimpleMusic simpleMusic = new SimpleMusic();
        simpleMusic.setStatus_code(-1);
        return simpleMusic;
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RecommendMusic recommendMusic = new RecommendMusic();
        recommendMusic.setStatus_code(-1);
        return recommendMusic;
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SimpleMusic simpleMusic = new SimpleMusic();
        simpleMusic.setStatus_code(-1);
        return simpleMusic;
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("stage", "start");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("stage", "success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("stage", "partial");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("stage", "partial");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(pathStart, "album_first_frame_start", null, 2, null);
        pathStart.param("start_type", "auto_open_album");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(pathStart, "album_first_frame_start", null, 2, null);
        pathStart.param("start_type", "click_upload");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C682450Qj2 setState = (C682450Qj2) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C682450Qj2.LIZ(setState, null, null, null, false, true, 15);
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C682450Qj2 setState = (C682450Qj2) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C682450Qj2.LIZ(setState, setState.LIZ, null, null, false, false, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("stage", "start");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("stage", "success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("stage", "partial");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("stage", "partial");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(pathStart, "album_first_frame_start", null, 2, null);
        pathStart.param("start_type", "click_upload");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C706030Rfy setState = (C706030Rfy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        JediUnitEvent jediUnitEvent = new JediUnitEvent();
        MutableLiveData<Triple<Integer, Integer, Intent>> onActivityResult = setState.LIZIZ;
        boolean z = setState.LIZJ;
        setState.getClass();
        Intrinsics.checkNotNullParameter(onActivityResult, "onActivityResult");
        return new C706030Rfy(jediUnitEvent, onActivityResult, z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C694830R7e setState = (C694830R7e) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C694830R7e.LIZ(setState, false, null, null, null, null, null, null, 254);
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C694830R7e setState = (C694830R7e) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C694830R7e.LIZ(setState, true, null, null, null, null, null, null, 254);
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "tool_bar_component_create_end", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        boolean z;
        C702900Rav it = (C702900Rav) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LJ != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("has_load_livephoto_tab", ProfileManager.VERSION);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C776220UQf.LIZ()) {
            RouteOutCertDataHelper.INSTANCE.removeNotifiedRouteOutCertId("107843842");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("has_load_all_tab", ProfileManager.VERSION);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("has_load_photo_tab", ProfileManager.VERSION);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("has_load_recommend_tab", ProfileManager.VERSION);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("has_load_video_tab", ProfileManager.VERSION);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(VideoImageMixedMobEventHelper.LIZLLL());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        TextView setLeftTextAttrs = (TextView) obj;
        Intrinsics.checkNotNullParameter(setLeftTextAttrs, "$this$setLeftTextAttrs");
        setLeftTextAttrs.setTypeface(Typeface.defaultFromStyle(0));
        setLeftTextAttrs.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        TextView setRightTextAttrs = (TextView) obj;
        Intrinsics.checkNotNullParameter(setRightTextAttrs, "$this$setRightTextAttrs");
        setRightTextAttrs.setTypeface(Typeface.defaultFromStyle(0));
        setRightTextAttrs.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF04498D"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "enter_video_shoot_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        FeatureCameraToolbarDSL toolbar = (FeatureCameraToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        Boolean bool = Boolean.TRUE;
        toolbar.setForceExpand(bool);
        toolbar.setForceContentDescUnder(bool);
        toolbar.setForceAllTextNotDisappear(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        TextView setLeftTextAttrs = (TextView) obj;
        Intrinsics.checkNotNullParameter(setLeftTextAttrs, "$this$setLeftTextAttrs");
        setLeftTextAttrs.setTypeface(Typeface.defaultFromStyle(0));
        setLeftTextAttrs.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(setLeftTextAttrs.getResources(), R.color.TextReverse));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        TextView setLeftTextAttrs = (TextView) obj;
        Intrinsics.checkNotNullParameter(setLeftTextAttrs, "$this$setLeftTextAttrs");
        setLeftTextAttrs.setTypeface(Typeface.defaultFromStyle(0));
        setLeftTextAttrs.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(setLeftTextAttrs.getResources(), R.color.TextReverse));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        TextView setRightTextAttrs = (TextView) obj;
        Intrinsics.checkNotNullParameter(setRightTextAttrs, "$this$setRightTextAttrs");
        setRightTextAttrs.setTypeface(Typeface.defaultFromStyle(0));
        setRightTextAttrs.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(setRightTextAttrs.getResources(), R.color.__res_0x7f0601f4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on title check fail, error: ");
        sb.append((Throwable) obj);
        C268930AZc.LIZIZ("ExplainCardTitleEditorDialog", StringBuilderCache.release(sb), null);
        ToastUtil.centerToast(R.string.__res_0x7f11a8e4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AVMusic aVMusic = (AVMusic) it.getFirst();
        aVMusic.path = (String) it.getSecond();
        aVMusic.duration = C721060SAb.LIZ((AVMusic) it.getFirst(), (String) it.getSecond());
        aVMusic.setMusicPriority(-20);
        return aVMusic;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        if (((Boolean) ToolPreLoadEditPublishConfig.LIZJ.getValue()).booleanValue()) {
            ToolsLogUtil.i(C0GHI.LIZIZ, "PublishPreConfigTask start preload AB");
            C2268221DjV.LIZ().LJJLIIIJLJLI().LJI();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C683270QkM AllInOneRecordControlProgressComponent = (C683270QkM) obj;
        Intrinsics.checkNotNullParameter(AllInOneRecordControlProgressComponent, "$this$AllInOneRecordControlProgressComponent");
        boolean z = false;
        AllInOneRecordControlProgressComponent.LIZ = 0;
        AllInOneRecordControlProgressComponent.LJIILIIL = R.layout.__res_0x7f0d2e82;
        if (ToolsPreloadConfig.LIZIZ(false, false) && C687690QrU.LIZJ()) {
            z = true;
        }
        AllInOneRecordControlProgressComponent.LJIILJJIL = z;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C683270QkM AllInOneRecordControlProgressComponent = (C683270QkM) obj;
        Intrinsics.checkNotNullParameter(AllInOneRecordControlProgressComponent, "$this$AllInOneRecordControlProgressComponent");
        boolean z = false;
        AllInOneRecordControlProgressComponent.LIZ = 0;
        AllInOneRecordControlProgressComponent.LJIILIIL = R.layout.__res_0x7f0d2e82;
        if (ToolsPreloadConfig.LIZIZ(false, false) && C687690QrU.LIZJ()) {
            z = true;
        }
        AllInOneRecordControlProgressComponent.LJIILJJIL = z;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C676610QZc setState = (C676610QZc) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        float f = 5;
        return C676610QZc.LIZ(setState, null, new Pair(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C676610QZc setState = (C676610QZc) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C676610QZc.LIZ(setState, null, new Pair(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 33, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 0), 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Bundle bundle = (Bundle) obj;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putBoolean("key_photo_select_show_gif", false);
        bundle.putBoolean("key_choose_cover_distinguish_direction", true);
        bundle.putInt("key_choose_cover_landscape_min_w", 800);
        bundle.putInt("key_choose_cover_landscape_min_h", 448);
        bundle.putInt("key_choose_cover_portrait_min_w", 640);
        bundle.putInt("key_choose_cover_portrait_min_h", 854);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(15);
        album.setColumnCount(3);
        album.setMaterialSource("upload_entrance");
        album.setRequestCode(101);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Bundle bundle = (Bundle) obj;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putBoolean("key_photo_select_show_gif", false);
        bundle.putBoolean("key_choose_cover_distinguish_direction", true);
        bundle.putInt("key_choose_cover_landscape_min_w", 800);
        bundle.putInt("key_choose_cover_landscape_min_h", 448);
        bundle.putInt("key_choose_cover_portrait_min_w", 640);
        bundle.putInt("key_choose_cover_portrait_min_h", 854);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0QUF setState = (C0QUF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0QUF.LIZ(setState, null, SearchPageStatus.DEFAULT_STATUS_PAGE, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, 4194301);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0QUF setState = (C0QUF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0QUF.LIZ(setState, null, null, null, null, null, null, null, null, null, false, null, null, null, new JediUnitEvent(), null, null, null, null, null, null, null, null, 4186111);
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(TuplesKt.to("creation_id", ScanMobHelper.LJFF), TuplesKt.to("enter_from", ScanMobHelper.LIZIZ()), TuplesKt.to("shoot_way", "reality"), TuplesKt.to("content_type", "reality")));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", ScanMobHelper.LIZIZ())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
        EnsureManager.ensureNotReachHere(throwable, "load visual search failed");
        C697550RHq c697550RHq = C697550RHq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load search failed e=");
        sb.append(throwable.getMessage());
        c697550RHq.e("Scan-Route", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        C697550RHq c697550RHq = C697550RHq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load search failed e=");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        c697550RHq.e("Scan-Route", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
        EnsureManager.ensureNotReachHere(throwable, "load visual search failed");
        C697550RHq c697550RHq = C697550RHq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load search failed e=");
        sb.append(throwable.getMessage());
        c697550RHq.e("Scan-Route", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        C697550RHq c697550RHq = C697550RHq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load search failed e=");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        c697550RHq.e("Scan-Route", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0QUF setState = (C0QUF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0QUF.LIZ(setState, null, null, null, null, null, null, null, null, null, false, null, null, null, null, new JediUnitEvent(), null, null, null, null, null, null, null, 4177919);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0QUF setState = (C0QUF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        SearchPageStatus searchPageStatus = SearchPageStatus.DEFAULT_STATUS_PAGE;
        Boolean bool = Boolean.FALSE;
        return C0QUF.LIZ(setState, null, searchPageStatus, null, null, null, null, bool, null, null, false, null, null, null, null, null, null, null, null, null, bool, null, null, 3669949);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0QUF setState = (C0QUF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0QUF.LIZ(setState, null, SearchPageStatus.DEFAULT_STATUS_PAGE, null, null, null, null, Boolean.TRUE, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, 4194237);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0QUF postState = (C0QUF) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C0QUF.LIZ(postState, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, 2097151);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0QUF setState = (C0QUF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0QUF.LIZ(setState, null, SearchPageStatus.DEFAULT_STATUS_PAGE, null, null, null, null, Boolean.TRUE, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, 4194237);
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        FeatureCameraToolbarDSL toolbar = (FeatureCameraToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        toolbar.setExposedCount(C0REA.LIZ().LIZ());
        List<String> listLIZJ = C0REA.LIZ().LIZJ();
        if (listLIZJ == null) {
            listLIZJ = C0REA.LIZ;
        }
        toolbar.setPositionAndEnableList(listLIZJ);
        List<String> listLIZIZ = C0REA.LIZ().LIZIZ();
        if (listLIZIZ == null) {
            listLIZIZ = C0REA.LIZIZ;
        }
        toolbar.setPermanentSectionConfig(listLIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String musicPath = (String) obj;
        Intrinsics.checkNotNullParameter(musicPath, "musicPath");
        String strLJFF = C2268221DjV.LIZ().LJLJLLL().LJFF(musicPath);
        if (!new File(strLJFF).exists()) {
            return "";
        }
        return strLJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get text poster url fail, error: ");
        sb.append((Throwable) obj);
        C268930AZc.LIZIZ("AnchorShelfContextService", StringBuilderCache.release(sb), null);
        ToastUtil.centerToast(R.string.__res_0x7f11a6a5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C683270QkM AllInOneRecordControlProgressComponent = (C683270QkM) obj;
        Intrinsics.checkNotNullParameter(AllInOneRecordControlProgressComponent, "$this$AllInOneRecordControlProgressComponent");
        boolean z = false;
        AllInOneRecordControlProgressComponent.LIZ = 0;
        AllInOneRecordControlProgressComponent.LJIILIIL = R.layout.__res_0x7f0d2e82;
        if (ToolsPreloadConfig.LIZIZ(false, false) && C687690QrU.LIZJ()) {
            z = true;
        }
        AllInOneRecordControlProgressComponent.LJIILJJIL = z;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(15);
        album.setImageRatio(new AlbumImageRatio(com.ss.android.ugc.aweme.setting.AlbumImageRatio.INSTANCE.getRatioValue(), null));
        album.setColumnCount(3);
        album.setRequestCode(RequestToken.SELECTOR_OPERATION_CHOOSE_COVER.getUniqueCode());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Bundle bundle = (Bundle) obj;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putBoolean("key_photo_select_show_gif", false);
        bundle.putBoolean("key_choose_cover_distinguish_direction", true);
        bundle.putInt("key_choose_cover_landscape_min_w", 800);
        bundle.putInt("key_choose_cover_landscape_min_h", 448);
        bundle.putInt("key_choose_cover_portrait_min_w", 640);
        bundle.putInt("key_choose_cover_portrait_min_h", 854);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C691690Qxw setState = (C691690Qxw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C691690Qxw.LIZ(setState, null, new C693630R2o(null), new JediBooleanEvent(false), null, null, null, null, null, null, null, null, null, 8185);
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C691690Qxw setState = (C691690Qxw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C691690Qxw.LIZ(setState, null, new C693630R2o(null), new JediBooleanEvent(false), null, null, null, null, null, null, null, null, null, 8185);
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0QZV setState = (C0QZV) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0QZV.LIZ(setState, CollectionsKt__CollectionsKt.emptyList(), null, null, new C0QZW(CollectionsKt__CollectionsKt.emptyList()), new C0QZX(null), null, false, 0, 0, null, 1998);
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) throws Throwable {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(it.getContext()), R.layout.__res_0x7f0d1e1e, it, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new BaseStickerViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) throws Throwable {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(it.getContext()), R.layout.__res_0x7f0d1e20, it, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new BaseStickerViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        Object obj2 = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch preset data fail, error: ");
        if (obj2 == null) {
            obj2 = "null";
        }
        sb.append(obj2);
        C268930AZc.LIZIZ("AnchorShelfContextService", StringBuilderCache.release(sb), null);
        ToastUtil.centerToast(R.string.__res_0x7f11a6a5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        Integer numValueOf = Integer.valueOf(((Number) AlbumColumnCountExperiment.LIZ.getValue()).intValue());
        if (numValueOf.intValue() > 3) {
            album.setColumnCount(Integer.valueOf(numValueOf.intValue()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        List data = (List) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(data, 10));
        Iterator it = data.iterator();
        while (it.hasNext()) {
            arrayList.add(((C700880RUl) it.next()).LIZJ);
        }
        String strJoin = TextUtils.join(";", arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(data, 10));
        Iterator it2 = data.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C700880RUl) it2.next()).LIZLLL);
        }
        String strJoin2 = TextUtils.join(";", arrayList2);
        C756220Tej.LIZ(27, strJoin);
        C756220Tej.LIZ(7, strJoin);
        C756220Tej.LIZ(28, strJoin2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = StickPointMobEventHelper.LIZ();
        eventMapBuilderLIZ.appendParam("enter_from", "clip_edit_page");
        eventMapBuilderLIZ.appendParam("shoot_way", StickPointMobEventHelper.LIZ);
        String str2 = "";
        if (!Intrinsics.areEqual(StickPointMobEventHelper.LIZ, "comment_reply")) {
            str = "";
        } else {
            str = StickPointMobEventHelper.LIZLLL;
        }
        eventMapBuilderLIZ.appendParam("reply_comment_id", str);
        if (Intrinsics.areEqual(StickPointMobEventHelper.LIZ, "comment_reply")) {
            str2 = StickPointMobEventHelper.LJ;
        }
        eventMapBuilderLIZ.appendParam("reply_user_id", str2);
        Intrinsics.checkNotNull(eventMapBuilderLIZ);
        C0TRM.LJIILLIIL(null, eventMapBuilderLIZ);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        ArrayList arrayList;
        List<ScanHistoryModel> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList2 = new ArrayList();
        for (ScanHistoryModel scanHistoryModel : it) {
            Intrinsics.checkNotNullParameter(scanHistoryModel, "<this>");
            String id = scanHistoryModel.getId();
            long timestamp = scanHistoryModel.getTimestamp();
            String srcImage = scanHistoryModel.getSrcImage();
            List<CommonScanItem> crops = scanHistoryModel.getCrops();
            if (crops != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(crops, 10));
                Iterator<T> it2 = crops.iterator();
                while (it2.hasNext()) {
                    arrayList.add(C698470RLe.LIZ((CommonScanItem) it2.next()));
                }
            } else {
                arrayList = null;
            }
            arrayList2.add(new ScanHistory(id, timestamp, srcImage, arrayList, null));
        }
        return arrayList2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        FeatureCameraFilterDSL filter = (FeatureCameraFilterDSL) obj;
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        filter.setPanel("richangxiangji");
        filter.setDefaultIntensity(Float.valueOf(1.0f));
        Lazy lazy = SocialCameraFilterSwipeSwitchSettings.LIZ;
        filter.setSwipeSwitch(Boolean.valueOf(((Boolean) lazy.getValue()).booleanValue()));
        filter.setSwipeToNone(Boolean.valueOf(((Boolean) lazy.getValue()).booleanValue()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        List<Effect> effects;
        Object next;
        CategoryEffectModel categoryEffectModel = (CategoryEffectModel) ((LiveDataWrapper) obj).LIZ;
        if (categoryEffectModel != null && (effects = categoryEffectModel.getEffects()) != null) {
            Iterator<T> it = effects.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (!C0RQX.LJJJJIZL((Effect) next)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Effect effect = (Effect) next;
            if (effect != null) {
                Lazy lazy = StickerPresetOptimizeKeva.LIZ;
                String stickerId = effect.getEffectId();
                Intrinsics.checkNotNullParameter(stickerId, "stickerId");
                ((Keva) StickerPresetOptimizeKeva.LIZ.getValue()).storeString("sticker_preset_last_sticker_id", stickerId);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Integer] */
    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        int iSaliencyCutoutType;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            SaliencyCutoutConfig saliencyCutoutConfigLIZIZ = SaliencyCutoutConfigHelper.LIZIZ();
            if (saliencyCutoutConfigLIZIZ != null) {
                iSaliencyCutoutType = saliencyCutoutConfigLIZIZ.saliencyCutoutType();
            } else {
                iSaliencyCutoutType = 0;
            }
            callResult.value = Integer.valueOf(iSaliencyCutoutType);
        }
        creativeMobEvent.appendParam("custom_cutout_model_type", SaliencyCutoutConfigHelper.LIZJ(((Number) callScope.getCallResult().value).intValue()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Integer] */
    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        int iSaliencyCutoutType;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            SaliencyCutoutConfig saliencyCutoutConfigLIZIZ = SaliencyCutoutConfigHelper.LIZIZ();
            if (saliencyCutoutConfigLIZIZ != null) {
                iSaliencyCutoutType = saliencyCutoutConfigLIZIZ.saliencyCutoutType();
            } else {
                iSaliencyCutoutType = 0;
            }
            callResult.value = Integer.valueOf(iSaliencyCutoutType);
        }
        creativeMobEvent.appendParam("custom_cutout_model_type", SaliencyCutoutConfigHelper.LIZJ(((Number) callScope.getCallResult().value).intValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        CategoryEffectModel categoryEffectModel;
        String categoryKey;
        List<Effect> effects;
        Effect effectLIZJ;
        PanelInfoModel panelInfoModel = (PanelInfoModel) obj;
        if (EffectIconLoaderEarlyManager.LIZLLL && (categoryEffectModel = panelInfoModel.getCategoryEffectModel()) != null && (categoryKey = categoryEffectModel.getCategoryKey()) != null && categoryKey.length() != 0 && categoryEffectModel != null && (effects = categoryEffectModel.getEffects()) != null && (effectLIZJ = C0RV0.LIZJ(effects)) != null) {
            String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) effectLIZJ.getIconUrl().getUrlList());
            Lazy<Keva> lazy = EffectIconPrefetchTask.LIZJ;
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            Fresco.getImagePipeline().prefetchToBitmapCache(C678570Qcm.LIZIZ(uri), null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$379(kotlin.jvm.internal.AFLambdaS371S0000000_16 r4, java.lang.Object r5) {
        /*
            X.0Rfi r5 = (X.InterfaceC705870Rfi) r5
            java.lang.String r0 = "$this$finish"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.performance.ipm.EnablePIEMFpsMonitor.LIZ()
            if (r0 == 0) goto L10
            r5.LIZJ()
        L10:
            X.1IKs r0 = r5.getInfo()
            r4 = 0
            if (r0 == 0) goto L53
            java.util.List<X.0Rfm> r0 = r0.LIZIZ
            if (r0 == 0) goto L53
            java.util.Iterator r3 = r0.iterator()
        L1f:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L51
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.0Rfm r0 = (X.C705910Rfm) r0
            java.lang.String r1 = r0.LIZ
            java.lang.String r0 = "panel_enter_method"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1f
        L36:
            X.0Rfm r2 = (X.C705910Rfm) r2
            if (r2 == 0) goto L53
            java.lang.String r1 = r2.LIZIZ
        L3c:
            java.lang.String r0 = "click_tap"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4e
            java.lang.String r0 = "download_prop_finish"
            r5.step(r0, r4)
            java.lang.String r0 = "apply_prop_finish"
            r5.step(r0, r4)
        L4e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L51:
            r2 = r4
            goto L36
        L53:
            r1 = r4
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS371S0000000_16.invoke$379(kotlin.jvm.internal.AFLambdaS371S0000000_16, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0RPX recordStickerLogicComponent = (C0RPX) obj;
        Intrinsics.checkNotNullParameter(recordStickerLogicComponent, "$this$recordStickerLogicComponent");
        C0G77 c0g77 = new C0G77("teen-mode-default", false, false, false, 0, null, false, null, 0, null, null, null, false, null, false, false, false, 0, false, false, false, 0, 0, false, null, 0, null, null, null, null, false, -2, 3);
        recordStickerLogicComponent.getClass();
        recordStickerLogicComponent.LJFF = c0g77;
        Lazy lazy = SensorHandler.LIZ;
        recordStickerLogicComponent.LJII = null;
        recordStickerLogicComponent.LJIIIIZZ = new C699720RPz();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0RPX DynamicStickerCoreLogicComponent = (C0RPX) obj;
        Intrinsics.checkNotNullParameter(DynamicStickerCoreLogicComponent, "$this$DynamicStickerCoreLogicComponent");
        C0G77 c0g77 = new C0G77("xssticker", false, false, false, 0, null, false, null, 0, null, null, null, false, null, false, false, false, 0, false, false, false, 0, 0, false, null, 0, null, null, null, null, false, -1034, 3);
        DynamicStickerCoreLogicComponent.getClass();
        DynamicStickerCoreLogicComponent.LJFF = c0g77;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        ChooseMediaState setState = (ChooseMediaState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new ChooseMediaState(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, UserPublishActiveness.INVALID_VALUE, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0RPX DemoStickerCoreLogicComponent = (C0RPX) obj;
        Intrinsics.checkNotNullParameter(DemoStickerCoreLogicComponent, "$this$DemoStickerCoreLogicComponent");
        C0G77 c0g77 = new C0G77("xssticker", false, false, false, 0, null, false, null, 0, null, null, null, false, null, false, false, false, 0, false, false, false, 0, 0, false, null, 0, null, null, null, null, false, -10, 3);
        DemoStickerCoreLogicComponent.getClass();
        DemoStickerCoreLogicComponent.LJFF = c0g77;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0RPX DemoStickerCoreLogicComponent = (C0RPX) obj;
        Intrinsics.checkNotNullParameter(DemoStickerCoreLogicComponent, "$this$DemoStickerCoreLogicComponent");
        C0G77 c0g77 = new C0G77("xssticker", false, false, false, 0, null, false, null, 0, null, null, null, false, null, false, false, false, 0, false, false, false, 0, 0, false, null, 0, null, null, null, null, false, -10, 3);
        DemoStickerCoreLogicComponent.getClass();
        DemoStickerCoreLogicComponent.LJFF = c0g77;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        C0CXS c0cxsLIZ;
        List<C435301fw> listLIZ;
        Map<String, String> mapEmptyMap;
        FeatureCameraEffectDSL effect = (FeatureCameraEffectDSL) obj;
        Intrinsics.checkNotNullParameter(effect, "$this$effect");
        effect.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        Boolean bool = Boolean.TRUE;
        effect.setRecordOverStickerPanel(bool);
        effect.setDisableAutoSwitchCamera(bool);
        C0CXS c0cxsLIZ2 = C320750Cb0.LIZ();
        if (c0cxsLIZ2 != null) {
            effect.setSlideCategory(c0cxsLIZ2.LIZJ());
            List<EffectPanelCategory> list = C320750Cb0.LIZIZ;
            if ((list == null || ((ArrayList) list).isEmpty()) && (c0cxsLIZ = C320750Cb0.LIZ()) != null && (listLIZ = c0cxsLIZ.LIZ()) != null) {
                for (C435301fw c435301fw : listLIZ) {
                    if (c435301fw.LIZ() != null && c435301fw.LIZIZ() != null) {
                        ((ArrayList) C320750Cb0.LIZIZ).add(new EffectPanelCategory(c435301fw.LIZ(), c435301fw.LIZIZ()));
                    }
                }
            }
            effect.setPanelCategoryList(C320750Cb0.LIZIZ);
            C0CXS c0cxsLIZ3 = C320750Cb0.LIZ();
            if (c0cxsLIZ3 == null || (mapEmptyMap = c0cxsLIZ3.LIZIZ()) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            effect.setPanelCategoryParams(mapEmptyMap);
        }
        effect.setAutoOpenSlideSlipPanelOnEnter(Boolean.valueOf(((Boolean) SocialCameraEffectAutoExpandSettings.LIZ.getValue()).booleanValue()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$385(kotlin.jvm.internal.AFLambdaS371S0000000_16 r4, java.lang.Object r5) {
        /*
            X.0Rfi r5 = (X.InterfaceC705870Rfi) r5
            java.lang.String r0 = "$this$finish"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.performance.ipm.EnablePIEMFpsMonitor.LIZ()
            if (r0 == 0) goto L10
            r5.LIZJ()
        L10:
            X.1IKs r0 = r5.getInfo()
            r4 = 0
            if (r0 == 0) goto L8a
            java.util.List<X.0Rfm> r0 = r0.LIZIZ
            if (r0 == 0) goto L8a
            java.util.Iterator r3 = r0.iterator()
        L1f:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L88
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.0Rfm r0 = (X.C705910Rfm) r0
            java.lang.String r1 = r0.LIZ
            java.lang.String r0 = "panel_enter_method"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1f
        L36:
            X.0Rfm r2 = (X.C705910Rfm) r2
            if (r2 == 0) goto L8a
            java.lang.String r1 = r2.LIZIZ
        L3c:
            java.lang.String r0 = "click_tap"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L77
            X.1IKs r0 = r5.getInfo()
            if (r0 == 0) goto L86
            java.util.List<X.0Rfm> r0 = r0.LIZIZ
            if (r0 == 0) goto L86
            java.util.Iterator r3 = r0.iterator()
        L52:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L84
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.0Rfm r0 = (X.C705910Rfm) r0
            java.lang.String r1 = r0.LIZ
            java.lang.String r0 = "record_with_effect"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L52
        L69:
            X.0Rfm r2 = (X.C705910Rfm) r2
            if (r2 == 0) goto L86
            java.lang.String r1 = r2.LIZIZ
        L6f:
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L81
        L77:
            java.lang.String r0 = "download_prop_finish"
            r5.step(r0, r4)
            java.lang.String r0 = "apply_prop_finish"
            r5.step(r0, r4)
        L81:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L84:
            r2 = r4
            goto L69
        L86:
            r1 = r4
            goto L6f
        L88:
            r2 = r4
            goto L36
        L8a:
            r1 = r4
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS371S0000000_16.invoke$385(kotlin.jvm.internal.AFLambdaS371S0000000_16, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(C722200SEl.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC383470Ety.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC383470Ety.class, C722200SEl.class, new ALambdaS489S0200000_16(new C0GW1(), attach, 380));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("register component ");
        sb2.append(InfiniChapterComponent.class.getName());
        sb2.append(" api ");
        sb2.append(InterfaceC383470Ety.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb2));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC383470Ety.class, InfiniChapterComponent.class, new ALambdaS482S0200000_9(new C0GW1(), attach, 255));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("register component ");
        sb3.append(C0QRA.class.getName());
        sb3.append(" api ");
        sb3.append(InterfaceC383470Ety.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb3));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC383470Ety.class, C0QRA.class, new ALambdaS489S0200000_16(new C0GW1(), attach, 381));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("register component ");
        sb4.append(C674500QQz.class.getName());
        sb4.append(" api ");
        sb4.append(InterfaceC383470Ety.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb4));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC383470Ety.class, C674500QQz.class, new ALambdaS489S0200000_16(new C0GW1(), attach, 382));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        ChooseMediaState setState = (ChooseMediaState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.selectMediaState, setState.unSelectMediaState, setState.previewMediaState, setState.changeLivePhotoState, setState.changeSlotLivePhotoState, setState.openedChooseMediaPage, setState.photoMediaList, setState.videoMediaList, setState.allMediaList, setState.previewNextBtnState, setState.previewNextBtnClickState, setState.previewNextBtnMediaState, setState.previewDockerState, setState.previewDockerInitMediaList, setState.previewDockerAddMediaState, setState.previewDockerDelMediaState, setState.previewDockerSwapState, setState.previewSwapState, setState.previewSmartBtnState, setState.previewSmartBtnClickState, setState.mixVideoSelectState, setState.previewSmartBtnMediaState, setState.permissionState, setState.firstFrameState, setState.showDialogState, setState.previewNoteBtnMediaState, new JediUnitEvent(), setState.unSelectMultipleMediaState, setState.previewDockerDelMultipleMediaState, setState.editMediaModelState, setState.originPicState);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        ChooseMediaState setState = (ChooseMediaState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.selectMediaState, setState.unSelectMediaState, setState.previewMediaState, setState.changeLivePhotoState, setState.changeSlotLivePhotoState, setState.openedChooseMediaPage, setState.photoMediaList, setState.videoMediaList, setState.allMediaList, setState.previewNextBtnState, new JediUnitEvent(), setState.previewNextBtnMediaState, setState.previewDockerState, setState.previewDockerInitMediaList, setState.previewDockerAddMediaState, setState.previewDockerDelMediaState, setState.previewDockerSwapState, setState.previewSwapState, setState.previewSmartBtnState, setState.previewSmartBtnClickState, setState.mixVideoSelectState, setState.previewSmartBtnMediaState, setState.permissionState, setState.firstFrameState, setState.showDialogState, setState.previewNoteBtnMediaState, setState.previewNoteBtnClickState, setState.unSelectMultipleMediaState, setState.previewDockerDelMultipleMediaState, setState.editMediaModelState, setState.originPicState);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        ChooseMediaState setState = (ChooseMediaState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.selectMediaState, setState.unSelectMediaState, setState.previewMediaState, setState.changeLivePhotoState, setState.changeSlotLivePhotoState, setState.openedChooseMediaPage, setState.photoMediaList, setState.videoMediaList, setState.allMediaList, setState.previewNextBtnState, setState.previewNextBtnClickState, setState.previewNextBtnMediaState, setState.previewDockerState, setState.previewDockerInitMediaList, setState.previewDockerAddMediaState, setState.previewDockerDelMediaState, setState.previewDockerSwapState, setState.previewSwapState, setState.previewSmartBtnState, new JediUnitEvent(), setState.mixVideoSelectState, setState.previewSmartBtnMediaState, setState.permissionState, setState.firstFrameState, setState.showDialogState, setState.previewNoteBtnMediaState, setState.previewNoteBtnClickState, setState.unSelectMultipleMediaState, setState.previewDockerDelMultipleMediaState, setState.editMediaModelState, setState.originPicState);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        ChooseMediaState setState = (ChooseMediaState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (setState.getShowDialogState().peekContent().booleanValue()) {
            return setState.copy(setState.selectMediaState, setState.unSelectMediaState, setState.previewMediaState, setState.changeLivePhotoState, setState.changeSlotLivePhotoState, setState.openedChooseMediaPage, setState.photoMediaList, setState.videoMediaList, setState.allMediaList, setState.previewNextBtnState, setState.previewNextBtnClickState, setState.previewNextBtnMediaState, setState.previewDockerState, setState.previewDockerInitMediaList, setState.previewDockerAddMediaState, setState.previewDockerDelMediaState, setState.previewDockerSwapState, setState.previewSwapState, setState.previewSmartBtnState, setState.previewSmartBtnClickState, setState.mixVideoSelectState, setState.previewSmartBtnMediaState, setState.permissionState, setState.firstFrameState, new JediBooleanEvent(false), setState.previewNoteBtnMediaState, setState.previewNoteBtnClickState, setState.unSelectMultipleMediaState, setState.previewDockerDelMultipleMediaState, setState.editMediaModelState, setState.originPicState);
        }
        return setState;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        ChooseMediaState setState = (ChooseMediaState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (!setState.getShowDialogState().peekContent().booleanValue()) {
            return setState.copy(setState.selectMediaState, setState.unSelectMediaState, setState.previewMediaState, setState.changeLivePhotoState, setState.changeSlotLivePhotoState, setState.openedChooseMediaPage, setState.photoMediaList, setState.videoMediaList, setState.allMediaList, setState.previewNextBtnState, setState.previewNextBtnClickState, setState.previewNextBtnMediaState, setState.previewDockerState, setState.previewDockerInitMediaList, setState.previewDockerAddMediaState, setState.previewDockerDelMediaState, setState.previewDockerSwapState, setState.previewSwapState, setState.previewSmartBtnState, setState.previewSmartBtnClickState, setState.mixVideoSelectState, setState.previewSmartBtnMediaState, setState.permissionState, setState.firstFrameState, new JediBooleanEvent(true), setState.previewNoteBtnMediaState, setState.previewNoteBtnClickState, setState.unSelectMultipleMediaState, setState.previewDockerDelMultipleMediaState, setState.editMediaModelState, setState.originPicState);
        }
        return setState;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        ChooseMediaState setState = (ChooseMediaState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (setState.getOriginPicState().peekContent().booleanValue()) {
            return setState.copy(setState.selectMediaState, setState.unSelectMediaState, setState.previewMediaState, setState.changeLivePhotoState, setState.changeSlotLivePhotoState, setState.openedChooseMediaPage, setState.photoMediaList, setState.videoMediaList, setState.allMediaList, setState.previewNextBtnState, setState.previewNextBtnClickState, setState.previewNextBtnMediaState, setState.previewDockerState, setState.previewDockerInitMediaList, setState.previewDockerAddMediaState, setState.previewDockerDelMediaState, setState.previewDockerSwapState, setState.previewSwapState, setState.previewSmartBtnState, setState.previewSmartBtnClickState, setState.mixVideoSelectState, setState.previewSmartBtnMediaState, setState.permissionState, setState.firstFrameState, setState.showDialogState, setState.previewNoteBtnMediaState, setState.previewNoteBtnClickState, setState.unSelectMultipleMediaState, setState.previewDockerDelMultipleMediaState, setState.editMediaModelState, new JediBooleanEvent(false));
        }
        return setState;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS371S0000000_16 aFLambdaS371S0000000_16, Object obj) {
        ChooseMediaState setState = (ChooseMediaState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (!setState.getOriginPicState().peekContent().booleanValue()) {
            return setState.copy(setState.selectMediaState, setState.unSelectMediaState, setState.previewMediaState, setState.changeLivePhotoState, setState.changeSlotLivePhotoState, setState.openedChooseMediaPage, setState.photoMediaList, setState.videoMediaList, setState.allMediaList, setState.previewNextBtnState, setState.previewNextBtnClickState, setState.previewNextBtnMediaState, setState.previewDockerState, setState.previewDockerInitMediaList, setState.previewDockerAddMediaState, setState.previewDockerDelMediaState, setState.previewDockerSwapState, setState.previewSwapState, setState.previewSmartBtnState, setState.previewSmartBtnClickState, setState.mixVideoSelectState, setState.previewSmartBtnMediaState, setState.permissionState, setState.firstFrameState, setState.showDialogState, setState.previewNoteBtnMediaState, setState.previewNoteBtnClickState, setState.unSelectMultipleMediaState, setState.previewDockerDelMultipleMediaState, setState.editMediaModelState, new JediBooleanEvent(true));
        }
        return setState;
    }
}
