package kotlin.jvm.internal;

import X.AbstractC413940G4v;
import X.C01ON;
import X.C0GHI;
import X.C0GK2;
import X.C0GNX;
import X.C0GOH;
import X.C0GPA;
import X.C0GPB;
import X.C0GT8;
import X.C0GU8;
import X.C0GV9;
import X.C0GW1;
import X.C0YA2;
import X.C1002310c54;
import X.C1098190eZi;
import X.C1120920fAN;
import X.C1339120kqJ;
import X.C1368740lc5;
import X.C1370950lfe;
import X.C1387700m6f;
import X.C1682500tm9;
import X.C1776250wDM;
import X.C1868270ybm;
import X.C1DWO;
import X.C1G59;
import X.C20778616Cn;
import X.C2268221DjV;
import X.C2269431DlS;
import X.C2306281F9b;
import X.C2317371Fga;
import X.C2318031Fhe;
import X.C406070FpK;
import X.C407400FrT;
import X.C409230FuQ;
import X.C409330Fua;
import X.C413930G4u;
import X.C414510G7a;
import X.C414520G7b;
import X.C414940G8r;
import X.C415320GAd;
import X.C415330GAe;
import X.C417920GKd;
import X.C419500GQf;
import X.C419530GQi;
import X.C420150GSs;
import X.C420420GTt;
import X.C421110GWk;
import X.C422040GZz;
import X.C422410Gaa;
import X.C424380Gdl;
import X.C424620Ge9;
import X.C425440GfT;
import X.C425890GgC;
import X.C426060GgT;
import X.C426470Gh8;
import X.C427880GjP;
import X.C429090GlM;
import X.C530450KkS;
import X.C545560LLb;
import X.C592102Cm;
import X.C693630R2o;
import X.C718060RzN;
import X.C737430SpW;
import X.C739390Ssg;
import X.C756860Tfl;
import X.C765500Tth;
import X.C996940bwP;
import X.InterfaceC409980Fvd;
import X.InterfaceC421460GXt;
import X.InterfaceC429780GmT;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import Y.AOSubscribeS762S0100000_9;
import Y.AOSubscribeS767S0100000_16;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.creativex.mediaimport.repository.api.IMediaItem;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.autotest.contextservice.AutoTestManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCBusinessMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcQueryType;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcPromptStruct;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo;
import com.ss.android.ugc.aweme.album.settings.DisableAIGCAlbumImageMinSizeCheck;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.draft.AIGCDraftServiceImpl$updateConsumed$1$1$1;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftDeleteFrom;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.detail_page_panel.api.DPPLongVideoResponse;
import com.ss.android.ugc.aweme.feed.detail_page_panel.api.DPPPlayletResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.sdk.core.SecUidOfIMUserManager;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.api.ImFamiliarUserList;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.inspire.ab.RecordInspireApiConfigSettings;
import com.ss.android.ugc.aweme.inspire.model.InspirationMaterialSource;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.miniluna.idl.share.ReportActionsResponse;
import com.ss.android.ugc.aweme.miniluna.idl.share.ShareItem;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.mute.mutebusiness.utils.MuteStoreUtils;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.pixelplastic.aigc.extension.AigcTemplateTosExtensionKt;
import com.ss.android.ugc.aweme.playlet.model.PlayletCinemaCardFeedStruct;
import com.ss.android.ugc.aweme.poi.content.manager.PoiCommentDraftManager$saveDraft$1$result$1$1;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorContentStruct;
import com.ss.android.ugc.aweme.poi.widget.RatingBar;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetWithReqParam;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.composer.album.AlbumComposerCompat;
import com.ss.android.ugc.aweme.services.composer.album.AlbumImageRatio;
import com.ss.android.ugc.aweme.services.composer.album.AlbumSelectSize;
import com.ss.android.ugc.aweme.services.composer.camera.CameraComposerDsl;
import com.ss.android.ugc.aweme.services.composer.camera.FeatureDsl;
import com.ss.android.ugc.aweme.services.composer.camera.ModeDsl;
import com.ss.android.ugc.aweme.services.composer.common.ActivityDsl;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.common.DataConfigDSL;
import com.ss.android.ugc.aweme.services.composer.edit.InfiniComposerDSL;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.services.composer.feature.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.services.external.draft.model.DeleteRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.DraftQueryFrom;
import com.ss.android.ugc.aweme.services.external.draft.model.InvisibleSaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.EditorHelperStatus;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.AIGCRetryControllerImpl;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl.TemplateQueryTaskListUtilKt$dealTemplateQueryFail$2$1$1$1;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.repository.SecretAccountRepo;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.callback.ShortVideoPublishCallback$queryDraftAsync$1$1$1$1;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CreationDataDraftExtKt$createTempDraftForSaveLocal$2$1$1;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumRecommendModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt$showDraftAfterCancel$1$1$1$1;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt$showOrHideDraftWhenError$1$1$1$1;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt$showOrHideDraftWhenError$1$1$2$1;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishedEditHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PrePublishHelper$createQueryOrSaveDraftSingle$1$1$draft$1$1$1;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishHelper$createSaveDraftSingle$1$1$1$1$1;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.CustomStickerList;
import com.ss.android.ugc.aweme.sticker.CustomStickerWrapper;
import com.ss.android.ugc.aweme.sticker.IMStickerList;
import com.ss.android.ugc.aweme.sticker.IMStickerListResponse;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectSearchModel;
import com.ss.android.ugc.aweme.sticker.repository.api.Error;
import com.ss.android.ugc.aweme.sticker.repository.api.Success;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.cutsamemv.helper.MobHelper;
import com.ss.android.ugc.aweme.tools.draft.monitor.DraftDBLog;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.MusicRestoreHandler$clearDraftMusic$2$1$1;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.ToolsUtilKt;
import com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.ActivityEventComponent;
import com.ss.android.ugc.aweme.tools.infini.exit.InfiniExitPageExtKt$updateDraftForReeditDuringPublish$1$1$1$1;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.virgo.VirgoServiceImpl;
import com.ss.android.ugc.aweme.wavepublish.infini.callbacks.InfiniPublishEndingTaskCallback$onError$2$1$1;
import com.ss.android.ugc.aweme.wavepublish.infini.callbacks.InfiniPublishEndingTaskCallback$updateDraftState$1$1$1;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.gamora.editor.music.MusicCheckHelper$updateDraft$1$1$1$1$1;
import com.ss.android.ugc.gamora.editor.text.draft.TextDraftComponent$saveOriginTextModel$1$1$1$1;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationScene;
import com.ss.android.ugc.gamora.recorder.inspire.InspireScene;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.DislikeEntityStructOpt;
import com.ss.ugc.aweme.DislikeStructOpt;
import com.ss.ugc.aweme.creative.CoCreatorModel;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.ss.ugc.effectplatform.model.net.QueryInfoStickerListModel;
import com.ss.ugc.effectplatform.model.net.QueryInfoStickerResponse;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class AFLambdaS362S0000000_9 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(635);
    public final int $t;

    public static AFLambdaS362S0000000_9 get$arr$(int i) {
        AFLambdaS362S0000000_9 aFLambdaS362S0000000_9 = (AFLambdaS362S0000000_9) arr$.get(i);
        if (aFLambdaS362S0000000_9 != null) {
            return aFLambdaS362S0000000_9;
        }
        arr$.compareAndSet(i, null, new AFLambdaS362S0000000_9(i));
        return (AFLambdaS362S0000000_9) arr$.get(i);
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
            case 570:
                return invoke$570(this, obj);
            case 571:
                return invoke$571(this, obj);
            case 572:
                return invoke$572(this, obj);
            case 573:
                return invoke$573(this, obj);
            case 574:
                return invoke$574(this, obj);
            case 575:
                return invoke$575(this, obj);
            case 576:
                return invoke$576(this, obj);
            case 577:
                return invoke$577(this, obj);
            case 578:
                return invoke$578(this, obj);
            case 579:
                return invoke$579(this, obj);
            case 580:
                return invoke$580(this, obj);
            case 581:
                return invoke$581(this, obj);
            case 582:
                return invoke$582(this, obj);
            case 583:
                return invoke$583(this, obj);
            case 584:
                return invoke$584(this, obj);
            case 585:
                return invoke$585(this, obj);
            case 586:
                return invoke$586(this, obj);
            case 587:
                return invoke$587(this, obj);
            case 588:
                return invoke$588(this, obj);
            case 589:
                return invoke$589(this, obj);
            case 590:
                return invoke$590(this, obj);
            case 591:
                return invoke$591(this, obj);
            case 592:
                return invoke$592(this, obj);
            case 593:
                return invoke$593(this, obj);
            case 594:
                return invoke$594(this, obj);
            case 595:
                return invoke$595(this, obj);
            case 596:
                return invoke$596(this, obj);
            case 597:
                return invoke$597(this, obj);
            case 598:
                return invoke$598(this, obj);
            case 599:
                return invoke$599(this, obj);
            case 600:
                return invoke$600(this, obj);
            case 601:
                return invoke$601(this, obj);
            case 602:
                return invoke$602(this, obj);
            case 603:
                return invoke$603(this, obj);
            case 604:
                return invoke$604(this, obj);
            case 605:
                return invoke$605(this, obj);
            case 606:
                return invoke$606(this, obj);
            case 607:
                return invoke$607(this, obj);
            case 608:
                return invoke$608(this, obj);
            case 609:
                return invoke$609(this, obj);
            case 610:
                return invoke$610(this, obj);
            case 611:
                return invoke$611(this, obj);
            case 612:
                return invoke$612(this, obj);
            case 613:
                return invoke$613(this, obj);
            case 614:
                return invoke$614(this, obj);
            case 615:
                return invoke$615(this, obj);
            case 616:
                return invoke$616(this, obj);
            case 617:
                return invoke$617(this, obj);
            case 618:
                return invoke$618(this, obj);
            case 619:
                return invoke$619(this, obj);
            case 620:
                return invoke$620(this, obj);
            case 621:
                return invoke$621(this, obj);
            case 622:
                return invoke$622(this, obj);
            case 623:
                return invoke$623(this, obj);
            case 624:
                return invoke$624(this, obj);
            case 625:
                return invoke$625(this, obj);
            case 626:
                return invoke$626(this, obj);
            case 627:
                return invoke$627(this, obj);
            case 628:
                return invoke$628(this, obj);
            case 629:
                return invoke$629(this, obj);
            case 630:
                return invoke$630(this, obj);
            case 631:
                return invoke$631(this, obj);
            case 632:
                return invoke$632(this, obj);
            case 633:
                return invoke$633(this, obj);
            case 634:
                return invoke$634(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS362S0000000_9(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        return C0YA2.LIZJ((Aweme) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        SecretAccountRepo.SecretAccountRepoBaseResponse it = (SecretAccountRepo.SecretAccountRepoBaseResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        return Boolean.valueOf(obj instanceof IMediaItem);
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        return Constants.ACCEPT_TIME_SEPARATOR_SP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        EnsureManager.ensureNotReachHere((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        EnsureManager.ensureNotReachHere((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Map res = (Map) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String collectionId;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (collectionId = aweme.getCollectionId()) == null) {
            return "";
        }
        return collectionId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String collectionId;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (collectionId = aweme.getCollectionId()) == null) {
            return "";
        }
        return collectionId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        VisibleSaveRequest visibleSave = (VisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(visibleSave, "$this$visibleSave");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        VisibleSaveRequest visibleSave = (VisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(visibleSave, "$this$visibleSave");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("album_upload");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        VisibleSaveRequest visibleSave = (VisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(visibleSave, "$this$visibleSave");
        visibleSave.setNotify(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        DataConfigDSL dataConfig = (DataConfigDSL) obj;
        Intrinsics.checkNotNullParameter(dataConfig, "$this$dataConfig");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        VisibleSaveRequest visibleSave = (VisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(visibleSave, "$this$visibleSave");
        visibleSave.setNotify(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof Boolean) {
            return (Boolean) it;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CrashlyticsWrapper.log(((Throwable) obj).toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        FeatureDsl feature = (FeatureDsl) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.setAlbumUiVisible(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        CrashlyticsWrapper.log(4, "popview", msg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("SelectMediaDelegate");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.setInitialTab("text");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Map res = (Map) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strLJ = AigcTemplateTosExtensionKt.LJ(it);
        if (strLJ == null) {
            return "";
        }
        return strLJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        PoiAnchorContentStruct it = (PoiAnchorContentStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getType());
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        PoiAnchorContentStruct it = (PoiAnchorContentStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getType());
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        PoiAnchorContentStruct it = (PoiAnchorContentStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getType());
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        PoiAnchorContentStruct it = (PoiAnchorContentStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getType());
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        DeleteRequest delete = (DeleteRequest) obj;
        Intrinsics.checkNotNullParameter(delete, "$this$delete");
        delete.setDeleteFrom(DraftDeleteFrom.POI_AUDIT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        final ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new JediSimpleViewHolder<C20778616Cn>(it) { // from class: X.0GoV
            @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(it, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(it.getContext()), R.layout.__res_0x7f0d294e, it, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
            public final void onBind(C20778616Cn c20778616Cn) throws Resources.NotFoundException {
                C20778616Cn item = c20778616Cn;
                Intrinsics.checkNotNullParameter(item, "item");
                C411310Fxm c411310Fxm = item.LIZ;
                if (c411310Fxm != null) {
                    FrescoHelper.LJIIJJI(c411310Fxm.LJFF().getAvatarThumb(), (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bcx));
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3zn_res_0x7f0ac267);
                    String string = this.itemView.getContext().getResources().getString(R.string.__res_0x7f113036);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{c411310Fxm.LJFF().getNickname()}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView.setText(str);
                    ((RatingBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yxo)).setStar(Float.parseFloat(c411310Fxm.LIZLLL()));
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fo3)).setText(C207494161h.LIZ(c411310Fxm.LIZIZ() * 1000));
                    C411300Fxl c411300FxlLJ = c411310Fxm.LJ();
                    if (c411300FxlLJ != null) {
                        if (TextUtils.isEmpty(c411300FxlLJ.LIZ())) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yvr).setVisibility(8);
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yvr).setVisibility(0);
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yvr)).setText(c411300FxlLJ.LIZ());
                        }
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        final ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new JediSimpleViewHolder<C20778616Cn>(it) { // from class: X.0GoX
            @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(it, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(it.getContext()), R.layout.__res_0x7f0d294c, it, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
            public final void onBind(C20778616Cn c20778616Cn) throws Resources.NotFoundException {
                C20778616Cn item = c20778616Cn;
                Intrinsics.checkNotNullParameter(item, "item");
                int i = item.LIZIZ;
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.count);
                String string = this.itemView.getContext().getResources().getString(R.string.__res_0x7f116a84);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        PoiAnchorContentStruct it = (PoiAnchorContentStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getType());
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Intrinsics.checkNotNullParameter((PandaNetWithReqParam) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        PandaNetWithReqParam callProfileApiV2 = (PandaNetWithReqParam) obj;
        Intrinsics.checkNotNullParameter(callProfileApiV2, "$this$callProfileApiV2");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String groupId;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (groupId = aweme.getGroupId()) == null) {
            return "";
        }
        return groupId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String groupId;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (groupId = aweme.getGroupId()) == null) {
            return "";
        }
        return groupId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String groupId;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (groupId = aweme.getGroupId()) == null) {
            return "";
        }
        return groupId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String groupId;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (groupId = aweme.getGroupId()) == null) {
            return "";
        }
        return groupId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Map res = (Map) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String groupId;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (groupId = aweme.getGroupId()) == null) {
            return "";
        }
        return groupId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String groupId;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (groupId = aweme.getGroupId()) == null) {
            return "";
        }
        return groupId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("ai_chat");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C421110GWk keyword = (C421110GWk) obj;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        return keyword.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setMusicRecType(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof InterfaceC421460GXt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setMusicRecType(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C409230FuQ flatCondition = (C409230FuQ) obj;
        Intrinsics.checkNotNullParameter(flatCondition, "$this$flatCondition");
        return flatCondition.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof InterfaceC421460GXt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GK2 stepConcurrentEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepConcurrentEndAndReport, "$this$stepConcurrentEndAndReport");
        stepConcurrentEndAndReport.param("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C409230FuQ flatCondition = (C409230FuQ) obj;
        Intrinsics.checkNotNullParameter(flatCondition, "$this$flatCondition");
        return flatCondition.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AICreationLoraImageCheckResult it = (AICreationLoraImageCheckResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.d;
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        VisibleSaveRequest visibleSave = (VisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(visibleSave, "$this$visibleSave");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setMusicRecType(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setMusicRecType(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Lazy lazy = AlbumLivePhotoRepo.LIZ;
        AlbumLivePhotoRepo.LIZJ = (Effect) obj;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setMusicRecType(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setMusicRecType(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setMusicRecType(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GK2 stepConcurrentEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepConcurrentEndAndReport, "$this$stepConcurrentEndAndReport");
        stepConcurrentEndAndReport.param("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GK2 stepConcurrentEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepConcurrentEndAndReport, "$this$stepConcurrentEndAndReport");
        stepConcurrentEndAndReport.param("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setMusicRecType(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        VisibleSaveRequest visibleSave = (VisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(visibleSave, "$this$visibleSave");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GK2 stepConcurrentEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepConcurrentEndAndReport, "$this$stepConcurrentEndAndReport");
        stepConcurrentEndAndReport.param("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", -2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", -2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GK2 stepConcurrentEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepConcurrentEndAndReport, "$this$stepConcurrentEndAndReport");
        stepConcurrentEndAndReport.param("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", -2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", -2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GK2 stepConcurrentEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepConcurrentEndAndReport, "$this$stepConcurrentEndAndReport");
        stepConcurrentEndAndReport.param("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", -2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", -2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GK2 stepConcurrentEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepConcurrentEndAndReport, "$this$stepConcurrentEndAndReport");
        stepConcurrentEndAndReport.param("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", -2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GK2 stepConcurrentEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepConcurrentEndAndReport, "$this$stepConcurrentEndAndReport");
        stepConcurrentEndAndReport.param("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Map res = (Map) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", -2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Lazy lazy = AlbumLivePhotoRepo.LIZ;
        AlbumLivePhotoRepo.LIZJ = (Effect) obj;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", -2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", -2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setMusicRecType(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GU8 it = (C0GU8) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.removeScene();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GU8 it = (C0GU8) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.t7();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setMusicRecType(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setMusicRecType(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setMusicRecType(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InvisibleSaveRequest invisibleSave = (InvisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(invisibleSave, "$this$invisibleSave");
        invisibleSave.setNotify(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AwemeDraft it = (AwemeDraft) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LLLLLLZ(52);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Disposable it = (Disposable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Disposable it = (Disposable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        VisibleSaveRequest visibleSave = (VisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(visibleSave, "$this$visibleSave");
        visibleSave.setNotify(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        VisibleSaveRequest visibleSave = (VisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(visibleSave, "$this$visibleSave");
        visibleSave.setNotify(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AwemeDraft it = (AwemeDraft) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LLLLLLZ(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        TimeSpeedModelExtension it = (TimeSpeedModelExtension) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        VisibleSaveRequest visibleSave = (VisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(visibleSave, "$this$visibleSave");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AwemeDraft it = (AwemeDraft) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LLLLLLZ(51);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AwemeDraft it = (AwemeDraft) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LLLLLLZ(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C1G59.LJI(C0GHI.LIZIZ, ((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C1G59.LIZJ(C530450KkS.LIZIZ, "EditComposerCompat -> prepareFontsSource: resume with success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C1G59.LIZJ(ToolsLogBusiness.ComposerScheme.LIZIZ, "EditComposerCompat -> prepareFontsSource: resume with success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C1G59.LIZJ(C530450KkS.LIZIZ, "VideoComposerAdapter -> prepareFontsSource: resume with success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Map res = (Map) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getEffectId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Function0 action = (Function0) obj;
        Intrinsics.checkNotNullParameter(action, "action");
        action.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        PanelInfoModel panelInfoModel = (PanelInfoModel) obj;
        Intrinsics.checkNotNullParameter(panelInfoModel, "panelInfoModel");
        return new Success(0, 0, panelInfoModel, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Error(0, null, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getEffectId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getEffectId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CKGenericTemplateRecommendData it = (CKGenericTemplateRecommendData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Success(0, 0, it, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Error(0, null, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C2306281F9b it = (C2306281F9b) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Success(0, 0, it, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Error(0, null, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        GenericTemplatePanelData it = (GenericTemplatePanelData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Success(0, 0, it, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Error(0, null, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), "清理资源文件成功");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), "清理临时文件成功");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Map res = (Map) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String name = ((File) obj).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Map res = (Map) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C429090GlM it = (C429090GlM) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C426470Gh8 it = (C426470Gh8) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C426470Gh8 handler = (C426470Gh8) obj;
        Intrinsics.checkNotNullParameter(handler, "handler");
        return handler.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GK2 stepConcurrentEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepConcurrentEndAndReport, "$this$stepConcurrentEndAndReport");
        stepConcurrentEndAndReport.param("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        EffectCategoryModel it = (EffectCategoryModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C1G59.LJIIIZ(C718060RzN.LIZIZ, (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C1G59.LJIIIZ(C718060RzN.LIZIZ, (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getEffect_id();
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getEffect_id();
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AigcProcessResponse it = (AigcProcessResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ToolsUtilKt.LJI("[AigcTemplateAsyncComponent] aiProcessAgainForSaveDraft callbackSuccess");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setImageTemplateSticker(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        VisibleSaveRequest visibleSave = (VisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(visibleSave, "$this$visibleSave");
        visibleSave.setNotify(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AwemeDraft it = (AwemeDraft) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InvisibleSaveRequest invisibleSave = (InvisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(invisibleSave, "$this$invisibleSave");
        invisibleSave.setNotify(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AigcPromptStruct it = (AigcPromptStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strM808getContentImpl = it.m808getContentImpl();
        if (strM808getContentImpl == null) {
            return "";
        }
        return strM808getContentImpl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AigcPromptStruct it = (AigcPromptStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strM808getContentImpl = it.m808getContentImpl();
        if (strM808getContentImpl == null) {
            return "";
        }
        return strM808getContentImpl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Map res = (Map) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GK2 stepEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepEndAndReport, "$this$stepEndAndReport");
        stepEndAndReport.param("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Function0 onResult = (Function0) obj;
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        onResult.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Function0 onResult = (Function0) obj;
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        onResult.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        DeleteRequest delete = (DeleteRequest) obj;
        Intrinsics.checkNotNullParameter(delete, "$this$delete");
        delete.setDeleteFrom(DraftDeleteFrom.POI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect effect = (Effect) obj;
        Intrinsics.checkNotNullParameter(effect, "effect");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("edit_slide_scene", "generic_template");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("edit_slide_scene", "generic_template");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AigcLivePhotoInfo setAIGCLivePhotoInfo = (AigcLivePhotoInfo) obj;
        Intrinsics.checkNotNullParameter(setAIGCLivePhotoInfo, "$this$setAIGCLivePhotoInfo");
        setAIGCLivePhotoInfo.setSyncToAsync(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InvisibleSaveRequest invisibleSave = (InvisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(invisibleSave, "$this$invisibleSave");
        invisibleSave.setNotify(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AigcLivePhotoInfo setAIGCLivePhotoInfo = (AigcLivePhotoInfo) obj;
        Intrinsics.checkNotNullParameter(setAIGCLivePhotoInfo, "$this$setAIGCLivePhotoInfo");
        setAIGCLivePhotoInfo.setSyncToAsync(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AigcLivePhotoInfo setAIGCLivePhotoInfo = (AigcLivePhotoInfo) obj;
        Intrinsics.checkNotNullParameter(setAIGCLivePhotoInfo, "$this$setAIGCLivePhotoInfo");
        setAIGCLivePhotoInfo.setSyncToAsync(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setQueryFrom(DraftQueryFrom.AI_CREATION_QUEUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GK2 stepEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepEndAndReport, "$this$stepEndAndReport");
        stepEndAndReport.param("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String collectionId;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (collectionId = aweme.getCollectionId()) == null) {
            return "";
        }
        return collectionId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        VisibleSaveRequest visibleSave = (VisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(visibleSave, "$this$visibleSave");
        visibleSave.setNotify(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        VisibleSaveRequest visibleSave = (VisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(visibleSave, "$this$visibleSave");
        visibleSave.setNotify(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        VisibleSaveRequest visibleSave = (VisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(visibleSave, "$this$visibleSave");
        visibleSave.setNotify(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        VisibleSaveRequest visibleSave = (VisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(visibleSave, "$this$visibleSave");
        visibleSave.setNotify(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Map res = (Map) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Function0 enterAlbum = (Function0) obj;
        Intrinsics.checkNotNullParameter(enterAlbum, "enterAlbum");
        enterAlbum.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AICreationLoraImageCheckResult it = (AICreationLoraImageCheckResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.d;
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Intrinsics.checkNotNullParameter((Effect) obj, "<unused var>");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return (List) pair.getFirst();
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return (List) pair.getFirst();
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return (List) pair.getFirst();
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return (List) pair.getFirst();
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return (List) pair.getFirst();
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return (List) pair.getFirst();
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return (List) pair.getFirst();
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Lazy lazy = AlbumLivePhotoRepo.LIZ;
        AlbumLivePhotoRepo.LIZJ = (Effect) obj;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Map res = (Map) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        VisibleSaveRequest visibleSave = (VisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(visibleSave, "$this$visibleSave");
        visibleSave.setNotify(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Challenge t2 = (Challenge) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        return GsonUtil.toJson(t2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        VisibleSaveRequest visibleSave = (VisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(visibleSave, "$this$visibleSave");
        visibleSave.setNotify(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        VisibleSaveRequest visibleSave = (VisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(visibleSave, "$this$visibleSave");
        visibleSave.setNotify(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof Boolean) {
            return (Boolean) it;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CrashlyticsWrapper.log(((Throwable) obj).toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String groupId;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (groupId = aweme.getGroupId()) == null) {
            return "";
        }
        return groupId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String groupId;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (groupId = aweme.getGroupId()) == null) {
            return "";
        }
        return groupId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String groupId;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (groupId = aweme.getGroupId()) == null) {
            return "";
        }
        return groupId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String groupId;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (groupId = aweme.getGroupId()) == null) {
            return "";
        }
        return groupId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String groupId;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (groupId = aweme.getGroupId()) == null) {
            return "";
        }
        return groupId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String groupId;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (groupId = aweme.getGroupId()) == null) {
            return "";
        }
        return groupId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String groupId;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (groupId = aweme.getGroupId()) == null) {
            return "";
        }
        return groupId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String groupId;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (groupId = aweme.getGroupId()) == null) {
            return "";
        }
        return groupId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object it) {
        Number number;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it instanceof Number) || (number = (Number) it) == null) {
            return null;
        }
        return Float.valueOf(number.floatValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        com.ss.android.ugc.aweme.profile.model.User author;
        String uid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (author = aweme.getAuthor()) == null || (uid = author.getUid()) == null) {
            return "";
        }
        return uid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        com.ss.android.ugc.aweme.profile.model.User author;
        String relationLabel;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (author = aweme.getAuthor()) == null || (relationLabel = author.getRelationLabel()) == null) {
            return "";
        }
        return relationLabel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Long lValueOf;
        com.ss.android.ugc.aweme.profile.model.User author;
        Aweme aweme = (Aweme) obj;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            lValueOf = Long.valueOf(author.roomId);
        } else {
            lValueOf = null;
        }
        return String.valueOf(lValueOf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Long lValueOf;
        Music music;
        Aweme aweme = (Aweme) obj;
        if (aweme != null && (music = aweme.getMusic()) != null) {
            lValueOf = Long.valueOf(music.getId());
        } else {
            lValueOf = null;
        }
        return String.valueOf(lValueOf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String canonicalName = it.getClass().getCanonicalName();
        if (canonicalName == null) {
            return "null";
        }
        return canonicalName;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Integer numValueOf;
        DislikeStructOpt it = (DislikeStructOpt) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<DislikeEntityStructOpt> list = it.entitys;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        return String.valueOf(numValueOf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object it) {
        Number number;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it instanceof Number) || (number = (Number) it) == null) {
            return null;
        }
        return Integer.valueOf(number.intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(true);
        save.setOnPreSave(new AIGCDraftServiceImpl$updateConsumed$1$1$1(null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setRestoreFrom(new DraftLoadFrom(0, false));
        restore.setQueryFrom(DraftQueryFrom.DRAFT_BOX_SIZE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setRestoreFrom(new DraftLoadFrom(0, false));
        restore.setQueryFrom(DraftQueryFrom.DRAFT_BOX_SIZE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object it) {
        Number number;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it instanceof Number) || (number = (Number) it) == null) {
            return null;
        }
        return Integer.valueOf(number.intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100014);
        endConcurrentReportableProcedure.param("error_msg", "【aigc prefetch ws】silent query failed due to task info error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100034);
        endConcurrentReportableProcedure.param("error_msg", "【aigc prefetch ws】silent query failed due to timeout");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("EnterAlbumAction");
        bizData.setPreviousPage("video_shoot_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        PaidLiveData paidLiveData;
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Room roomLIZ = AwemeUtilsKt.LIZ(it);
        boolean z = false;
        if (roomLIZ != null && (paidLiveData = roomLIZ.paidLiveData) != null && paidLiveData.paidType == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        FeatureDsl feature = (FeatureDsl) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.setAlbumSelectState(10);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) throws JSONException {
        ActivityDsl activity = (ActivityDsl) obj;
        Intrinsics.checkNotNullParameter(activity, "$this$activity");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("params_for_activity", "ug_activity");
        activity.setActivityMobJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("vs_preview_preload_fail", new HashMap(), "com.ss.android.ugc.aweme.live.vs.VSLivePreloadProcessor", "com.ss.android.ugc.aweme.live.vs.VSLivePreloadProcessor$tryPreloadVSIfNeeded$d$3", "invoke", "(Ljava/lang/Throwable;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveNoticeStickerLayoutgetAppointmentCreateCheck返回失败");
        sb.append((Throwable) obj);
        C737430SpW.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setSelectState(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show_record code:  fail! msg: ");
        sb.append(((Throwable) obj).getMessage());
        C1387700m6f.LJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String str;
        C407400FrT it = (C407400FrT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MixStruct mixStructLIZIZ = it.LIZIZ();
        if (mixStructLIZIZ == null || (str = mixStructLIZIZ.mixId) == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String str;
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ChanFeedVideoStruct chanFeedVideoStruct = it.chanFeedVideo;
        if (chanFeedVideoStruct != null) {
            str = chanFeedVideoStruct.type;
        } else {
            str = null;
        }
        return Boolean.valueOf(Intrinsics.areEqual(str, ProfileManager.VERSION));
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String str;
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ChanFeedVideoStruct chanFeedVideoStruct = it.chanFeedVideo;
        if (chanFeedVideoStruct != null) {
            str = chanFeedVideoStruct.type;
        } else {
            str = null;
        }
        return Boolean.valueOf(!Intrinsics.areEqual(str, ProfileManager.VERSION));
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setEnterFrom("anchor");
        bizData.setShootWay("prop_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("single_song_loadmore");
        bizData.setEnterFrom("single_song_loadmore");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setRestoreFrom(new DraftLoadFrom(19, true));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CreativeStyleToastFactory.LIZLLL(C2268221DjV.LIZIZ().getApplicationContext(), "作品草稿丢失，无法修改", CreativeStyleToastFactory.ToastScene.PUBLISH);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strLJ = AigcTemplateTosExtensionKt.LJ((String) it.getFirst());
        if (strLJ == null) {
            return "";
        }
        return strLJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        ALog.e("PlayletCustomPushUtil", message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        EffectCategoryModel it = (EffectCategoryModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual("dxchat", it.getKey()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InvisibleSaveRequest invisibleSave = (InvisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(invisibleSave, "$this$invisibleSave");
        invisibleSave.setNotify(false);
        invisibleSave.setOnPreSave(new PoiCommentDraftManager$saveDraft$1$result$1$1(null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        EffectCategoryModel it = (EffectCategoryModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) it.getKey(), (CharSequence) "game", false, 2, (Object) null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("personal_homepage_shoot");
        bizData.setEnterFrom("personal_homepage");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        ModeDsl mode = (ModeDsl) obj;
        Intrinsics.checkNotNullParameter(mode, "$this$mode");
        mode.getModeName().put(UGCMonitor.TYPE_PHOTO, "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        FeatureDsl feature = (FeatureDsl) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.setCameraPosition(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.mode(get$arr$(203));
        camera.feature(get$arr$(204));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setColumnCount(3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GV9 setState = (C0GV9) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0GV9.LIZ(setState, null, null, CollectionsKt__CollectionsKt.emptyList(), false, false, null, null, 1019);
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GV9 setState = (C0GV9) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0GV9.LIZ(setState, null, null, null, true, false, null, null, 999);
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GV9 setState = (C0GV9) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0GV9.LIZ(setState, null, null, null, false, true, null, null, 999);
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C422410Gaa setState = (C422410Gaa) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new C422410Gaa(setState.LIZ, null, setState.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("interest_activity_album_publish");
        bizData.setEnterFrom("interest_activity_album_publish");
        bizData.setDisableShootMob(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C419500GQf setState = (C419500GQf) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C419500GQf.LIZ(setState, null, null, null, null, null, EditorHelperStatus.GENERATE, null, null, false, false, null, null, null, false, 16350);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C419500GQf setState = (C419500GQf) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C419500GQf.LIZ(setState, null, null, null, null, null, EditorHelperStatus.GENERATE, null, null, false, false, null, null, null, false, 16350);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C419500GQf setState = (C419500GQf) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C419500GQf.LIZ(setState, null, null, null, null, null, EditorHelperStatus.GENERATE_RUNNING, null, null, false, false, null, null, null, false, 16351);
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C419500GQf setState = (C419500GQf) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C419500GQf.LIZ(setState, null, null, null, null, null, EditorHelperStatus.OPT_RUNNING, null, null, false, false, null, null, null, false, 16351);
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C419500GQf setState = (C419500GQf) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C419500GQf.LIZ(setState, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 16379);
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C419500GQf setState = (C419500GQf) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C419500GQf.LIZ(setState, null, null, null, null, null, null, null, null, false, true, null, null, null, false, 15871);
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GOH setState = (C0GOH) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0GOH.LIZ(setState, null, null, null, 0, null, null, null, null, 8159);
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GOH setState = (C0GOH) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0GOH.LIZ(setState, null, null, null, 0, null, null, null, null, 7679);
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryAiUnreadRecordListTask fail: ");
        sb.append(it);
        C417920GKd.LJI("AIProfilePortraitRootComponent", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(15);
        album.setItemIconMode(AlbumItemIconMode.MODE_ICON_NUMBER);
        album.setRequestCode(123);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AICreationTaskInfo it = (AICreationTaskInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AICreationQueueServiceImpl.LIZ.getClass();
        AIGCRetryControllerImpl.LIZJ.LIZ(it.getTaskId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GK2 stepConcurrentEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepConcurrentEndAndReport, "$this$stepConcurrentEndAndReport");
        stepConcurrentEndAndReport.param("status", 1);
        stepConcurrentEndAndReport.param("error_code", -100018);
        stepConcurrentEndAndReport.param("error_msg", "query task list is empty");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GK2 stepConcurrentEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepConcurrentEndAndReport, "$this$stepConcurrentEndAndReport");
        stepConcurrentEndAndReport.param("status", 1);
        stepConcurrentEndAndReport.param("error_code", -100018);
        stepConcurrentEndAndReport.param("error_msg", "query task list is empty");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GK2 stepConcurrentEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepConcurrentEndAndReport, "$this$stepConcurrentEndAndReport");
        stepConcurrentEndAndReport.param("status", 1);
        stepConcurrentEndAndReport.param("error_code", -100001);
        stepConcurrentEndAndReport.param("error_msg", "query task response error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GK2 stepConcurrentEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepConcurrentEndAndReport, "$this$stepConcurrentEndAndReport");
        stepConcurrentEndAndReport.param("status", 1);
        stepConcurrentEndAndReport.param("error_code", -100033);
        stepConcurrentEndAndReport.param("error_msg", "query return due to interceptor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100015);
        endConcurrentReportableProcedure.param("error_msg", "task failed, open draft error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100017);
        endConcurrentReportableProcedure.param("error_msg", "task failed, download error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100015);
        endConcurrentReportableProcedure.param("error_msg", "task failed, open draft error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100017);
        endConcurrentReportableProcedure.param("error_msg", "task failed, download error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100015);
        endConcurrentReportableProcedure.param("error_msg", "task failed, open draft error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100017);
        endConcurrentReportableProcedure.param("error_msg", "task failed, download error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100015);
        endConcurrentReportableProcedure.param("error_msg", "task failed, open draft error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100031);
        endConcurrentReportableProcedure.param("error_msg", "task failed, open draft error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100015);
        endConcurrentReportableProcedure.param("error_msg", "draft is null");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100011);
        endConcurrentReportableProcedure.param("error_msg", "notice click params error context");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100031);
        endConcurrentReportableProcedure.param("error_msg", "net error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100025);
        endConcurrentReportableProcedure.param("error_msg", "effect is null");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100017);
        endConcurrentReportableProcedure.param("error_msg", "download error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        boolean z;
        BriefAwemeDraft it = (BriefAwemeDraft) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (System.currentTimeMillis() - it.LIZLLL() > 86400000) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setFilter(get$arr$(310));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(true);
        save.setOnPreSave(new TemplateQueryTaskListUtilKt$dealTemplateQueryFail$2$1$1$1(null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GK2 stepConcurrentEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepConcurrentEndAndReport, "$this$stepConcurrentEndAndReport");
        stepConcurrentEndAndReport.param("status", 0);
        stepConcurrentEndAndReport.param("error_code", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GK2 stepConcurrentEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepConcurrentEndAndReport, "$this$stepConcurrentEndAndReport");
        stepConcurrentEndAndReport.param("status", 1);
        stepConcurrentEndAndReport.param("error_code", -100018);
        stepConcurrentEndAndReport.param("error_msg", "draft=null");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100018);
        endConcurrentReportableProcedure.param("error_msg", "draft=null");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GK2 stepConcurrentEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepConcurrentEndAndReport, "$this$stepConcurrentEndAndReport");
        stepConcurrentEndAndReport.param("status", 0);
        stepConcurrentEndAndReport.param("error_code", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100014);
        endConcurrentReportableProcedure.param("error_msg", "taskInfo=null");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.mode(get$arr$(329));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        boolean z;
        BaseResponse it = (BaseResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        boolean z;
        BaseResponse it = (BaseResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Aweme t2 = (Aweme) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        ArrayList arrayList = new ArrayList();
        arrayList.add(t2);
        FeedItemList feedItemList = new FeedItemList();
        feedItemList.setItems(arrayList);
        return feedItemList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InvisibleSaveRequest invisibleSave = (InvisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(invisibleSave, "$this$invisibleSave");
        invisibleSave.setNotify(false);
        invisibleSave.setOnPreSave(new ShortVideoPublishCallback$queryDraftAsync$1$1$1$1(null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        EffectCategoryModel it = (EffectCategoryModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) it.getKey(), (CharSequence) "hongbao", false, 2, (Object) null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        boolean z;
        InfiniPackData it = (InfiniPackData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!InfiniPackDataReviewerExtKt.LJJIJIL(it) && !InfiniPackDataReviewerExtKt.LJIIZILJ(it)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InfiniClipOriginalData it = (InfiniClipOriginalData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getType().ordinal());
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        boolean z;
        InfiniPackData it = (InfiniPackData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getMode() != InfiniPackMode.SINGLE_VIDEO && it.getMode() != InfiniPackMode.MULTI) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InvisibleSaveRequest invisibleSave = (InvisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(invisibleSave, "$this$invisibleSave");
        invisibleSave.setNotify(false);
        invisibleSave.setOnPreSave(new CreationDataDraftExtKt$createTempDraftForSaveLocal$2$1$1(null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        VisibleSaveRequest visibleSave = (VisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(visibleSave, "$this$visibleSave");
        visibleSave.setNotify(false);
        visibleSave.setOnPreSave(new PublishExtKt$showDraftAfterCancel$1$1$1$1(visibleSave, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setRestoreFrom(new DraftLoadFrom(5, false));
        restore.setQueryFrom(DraftQueryFrom.PUBLISH_CANCEL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        VisibleSaveRequest visibleSave = (VisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(visibleSave, "$this$visibleSave");
        visibleSave.setNotify(false);
        visibleSave.setOnPreSave(new PublishExtKt$showOrHideDraftWhenError$1$1$1$1(visibleSave, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        VisibleSaveRequest visibleSave = (VisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(visibleSave, "$this$visibleSave");
        visibleSave.setOnPreSave(new PublishExtKt$showOrHideDraftWhenError$1$1$2$1(visibleSave, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setRestoreFrom(new DraftLoadFrom(-1, false));
        restore.setQueryFrom(DraftQueryFrom.PUBLISH_ERROR);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it, "page-frame.js"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(false);
        save.setOnPreSave(new PrePublishHelper$createQueryOrSaveDraftSingle$1$1$draft$1$1$1(null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        VisibleSaveRequest visibleSave = (VisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(visibleSave, "$this$visibleSave");
        visibleSave.setNotify(false);
        visibleSave.setOnPreSave(new PublishHelper$createSaveDraftSingle$1$1$1$1$1(null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AVMusic aVMusic = (AVMusic) CollectionsKt___CollectionsKt.firstOrNull(it);
        if (aVMusic != null) {
            return aVMusic;
        }
        throw new RuntimeException("load music result is empty");
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AVMusic aVMusic = (AVMusic) CollectionsKt___CollectionsKt.firstOrNull(it);
        if (aVMusic != null) {
            return aVMusic;
        }
        throw new RuntimeException("load music result is empty");
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it, "page-frame.js"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditComposerCompat -> prepareFontsSource: resume with error ");
        sb.append((Throwable) obj);
        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditComposerCompat -> prepareMvSource: resume with error ");
        sb.append((Throwable) obj);
        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        ToolsLogBusiness.ComposerScheme composerScheme = ToolsLogBusiness.ComposerScheme.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditComposerCompat -> prepareFontsSource: resume with error ");
        sb.append((Throwable) obj);
        C1G59.LIZJ(composerScheme, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoComposerAdapter -> prepareFontsSource: resume with error ");
        sb.append((Throwable) obj);
        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoComposerAdapter -> prepareMvSource: resume with error ");
        sb.append((Throwable) obj);
        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AVMusic aVMusic = (AVMusic) CollectionsKt___CollectionsKt.firstOrNull(it);
        if (aVMusic != null) {
            return aVMusic;
        }
        throw new RuntimeException("load music result is empty");
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        ToolsLogBusiness.ComposerScheme composerScheme = ToolsLogBusiness.ComposerScheme.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchShootWayList failed ");
        sb.append(((Throwable) obj).getMessage());
        C1G59.LJIILJJIL(composerScheme, "ShootWayChecker", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchResourceFromServerAndDownload error ");
        sb.append((Throwable) obj);
        C1G59.LJIILJJIL(c1339120kqJ, "SpecialPlusV2", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        EffectCategoryModel categoryModel = (EffectCategoryModel) obj;
        Intrinsics.checkNotNullParameter(categoryModel, "$this$categoryModel");
        categoryModel.setKey("diy");
        categoryModel.setId(GeckoXAdapter.INVALID_BUCKET_ID);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        PanelInfoModel panelInfoModel = (PanelInfoModel) obj;
        Intrinsics.checkNotNullParameter(panelInfoModel, "panelInfoModel");
        return Observable.create(new AOSubscribeS767S0100000_16(panelInfoModel, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = false;
        if (!Intrinsics.areEqual(it, "page-frame.js") && StringsKt__StringsKt.contains$default((CharSequence) it, (CharSequence) "page-frame.js", false, 2, (Object) null)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CategoryEffectModel it = (CategoryEffectModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new CategoryPageModel(it, new ArrayList(), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = false;
        if (!Intrinsics.areEqual(it, "page-frame.js") && StringsKt__StringsKt.contains$default((CharSequence) it, (CharSequence) "page-frame.js", false, 2, (Object) null)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        UrlModel icon = (UrlModel) obj;
        Intrinsics.checkNotNullParameter(icon, "$this$icon");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res:// /");
        sb.append(R.drawable.__res_0x7f08311a);
        icon.setUri(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        EffectCategoryModel categoryModel = (EffectCategoryModel) obj;
        Intrinsics.checkNotNullParameter(categoryModel, "$this$categoryModel");
        categoryModel.setId("0");
        categoryModel.setKey("sticker_category:search");
        categoryModel.setName("Search");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        FeatureDsl feature = (FeatureDsl) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.setCameraPosition(2);
        feature.setAlbumSelectState(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        ModeDsl mode = (ModeDsl) obj;
        Intrinsics.checkNotNullParameter(mode, "$this$mode");
        mode.getModeName().put(UGCMonitor.TYPE_PHOTO, "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.feature(get$arr$(437));
        camera.mode(get$arr$(438));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        ModeDsl mode = (ModeDsl) obj;
        Intrinsics.checkNotNullParameter(mode, "$this$mode");
        mode.getModeName().put(UGCMonitor.TYPE_PHOTO, "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        ModeDsl mode = (ModeDsl) obj;
        Intrinsics.checkNotNullParameter(mode, "$this$mode");
        mode.getModeName().put(UGCMonitor.TYPE_PHOTO, "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.mode(get$arr$(442));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setFilter(get$arr$(446));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(false);
        save.setOnPreSave(new MusicRestoreHandler$clearDraftMusic$2$1$1(null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String log = (String) obj;
        Intrinsics.checkNotNullParameter(log, "log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[NLE NLEResourceTransfer]: ");
        sb.append(log);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[NLE NLEResourceTransfer]: ");
        sb.append(it);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setRestoreFrom(new DraftLoadFrom(17, true));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        ((Number) obj).intValue();
        BdpLogger.i("VideoInspireManager", "createPreloadVideoTask onSucceed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        RestoreRequest restore = (RestoreRequest) obj;
        Intrinsics.checkNotNullParameter(restore, "$this$restore");
        restore.setRestoreFrom(new DraftLoadFrom(0, false));
        restore.setQueryFrom(DraftQueryFrom.DRAFT_BOX);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        Boolean bool = Boolean.TRUE;
        album.setEnableBottomDocker(bool);
        album.setEnablePermissionTips(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100028);
        endConcurrentReportableProcedure.param("error_msg", "task is failed: to task invalid activity");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100028);
        endConcurrentReportableProcedure.param("error_msg", "task is failed: try open failed task");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100028);
        endConcurrentReportableProcedure.param("error_msg", "task is failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100010);
        endConcurrentReportableProcedure.param("error_msg", "notice click context error or uri null");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(24);
        album.setHintText("该模版仅支持单张图片");
        album.setEnablePermissionTips(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        TimeSpeedModelExtension it = (TimeSpeedModelExtension) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String stickerId = it.getStickerId();
        Intrinsics.checkNotNullExpressionValue(stickerId, "getStickerId(...)");
        return stickerId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AigcTemplateAsyncComponent] aiProcessAgainForSaveDraft callbackError msg:");
        sb.append(it);
        ToolsUtilKt.LJI(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        ModeDsl mode = (ModeDsl) obj;
        Intrinsics.checkNotNullParameter(mode, "$this$mode");
        mode.setCurrentMode(CameraShootMode.SHOOT_MODE_INSPIRE.getLabel());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.setMode(camera.mode(get$arr$(479)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InfiniClipOriginalData it = (InfiniClipOriginalData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.getOriginResourcePath());
        sb.append(' ');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InfiniClipOriginalData it = (InfiniClipOriginalData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.getOriginResourcePath());
        sb.append(' ');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setBizData(CreationDslKt.bizData(get$arr$(48)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InteractStickerStruct it = (InteractStickerStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String json = GsonProtectorUtils.toJson(CukaieManifest.LJ(), it);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InteractStickerStruct it = (InteractStickerStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String json = GsonProtectorUtils.toJson(CukaieManifest.LJ(), it);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AIGCMobParams setAIGCMobParams = (AIGCMobParams) obj;
        Intrinsics.checkNotNullParameter(setAIGCMobParams, "$this$setAIGCMobParams");
        AIGCBusinessMobParams businessMobParams = setAIGCMobParams.getBusinessMobParams();
        if (businessMobParams != null) {
            businessMobParams.setStatus(1);
            businessMobParams.setExitMethod(AigcClickType.NEXT);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        ModeDsl mode = (ModeDsl) obj;
        Intrinsics.checkNotNullParameter(mode, "$this$mode");
        mode.getModeName().put(UGCMonitor.TYPE_PHOTO, "拍照");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AIGCMobParams setAIGCMobParams = (AIGCMobParams) obj;
        Intrinsics.checkNotNullParameter(setAIGCMobParams, "$this$setAIGCMobParams");
        AIGCBusinessMobParams businessMobParams = setAIGCMobParams.getBusinessMobParams();
        businessMobParams.setStatus(0);
        businessMobParams.setExitMethod(AigcClickType.NEXT);
        businessMobParams.setPicCnt(1);
        businessMobParams.setAigcMediaEnum(AigcMediaEnum.Image);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GK2 stepEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepEndAndReport, "$this$stepEndAndReport");
        stepEndAndReport.param("error_code", 0);
        stepEndAndReport.param("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AIGCMobParams setAIGCMobParams = (AIGCMobParams) obj;
        Intrinsics.checkNotNullParameter(setAIGCMobParams, "$this$setAIGCMobParams");
        AIGCBusinessMobParams businessMobParams = setAIGCMobParams.getBusinessMobParams();
        businessMobParams.setStatus(0);
        businessMobParams.setExitMethod(AigcClickType.NEXT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AIGCMobParams setAIGCMobParams = (AIGCMobParams) obj;
        Intrinsics.checkNotNullParameter(setAIGCMobParams, "$this$setAIGCMobParams");
        AIGCBusinessMobParams businessMobParams = setAIGCMobParams.getBusinessMobParams();
        businessMobParams.setStatus(0);
        businessMobParams.setExitMethod(AigcClickType.NEXT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AIGCMobParams setAIGCMobParams = (AIGCMobParams) obj;
        Intrinsics.checkNotNullParameter(setAIGCMobParams, "$this$setAIGCMobParams");
        AIGCBusinessMobParams businessMobParams = setAIGCMobParams.getBusinessMobParams();
        businessMobParams.setStatus(1);
        businessMobParams.setExitMethod(AigcClickType.NEXT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.mode(get$arr$(50));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GK2 stepEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepEndAndReport, "$this$stepEndAndReport");
        stepEndAndReport.param("error_code", 0);
        stepEndAndReport.param("status", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AIGCMobParams setAIGCMobParams = (AIGCMobParams) obj;
        Intrinsics.checkNotNullParameter(setAIGCMobParams, "$this$setAIGCMobParams");
        AIGCBusinessMobParams businessMobParams = setAIGCMobParams.getBusinessMobParams();
        businessMobParams.setStatus(-2);
        businessMobParams.setExitMethod(AigcClickType.CANCEL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AIGCMobParams setAIGCMobParams = (AIGCMobParams) obj;
        Intrinsics.checkNotNullParameter(setAIGCMobParams, "$this$setAIGCMobParams");
        setAIGCMobParams.getBusinessMobParams().setStatus(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GK2 stepEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepEndAndReport, "$this$stepEndAndReport");
        stepEndAndReport.param("status", 0);
        stepEndAndReport.param("query_type", AigcQueryType.WS.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GK2 stepEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepEndAndReport, "$this$stepEndAndReport");
        stepEndAndReport.param("status", 0);
        stepEndAndReport.param("error_code", 0);
        stepEndAndReport.param("query_type", AigcQueryType.Polling.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect effect = (Effect) obj;
        Intrinsics.checkNotNullParameter(effect, "effect");
        AICreationEffectDownloader.LIZ.getClass();
        AICreationEffectDownloader.LJI(effect);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GK2 stepEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepEndAndReport, "$this$stepEndAndReport");
        stepEndAndReport.param("status", 1);
        stepEndAndReport.param("query_type", AigcQueryType.Polling.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InvisibleSaveRequest invisibleSave = (InvisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(invisibleSave, "$this$invisibleSave");
        invisibleSave.setNotify(true);
        invisibleSave.setOnPreSave(new InfiniExitPageExtKt$updateDraftForReeditDuringPublish$1$1$1$1(null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AIGCMobParams setAIGCMobParams = (AIGCMobParams) obj;
        Intrinsics.checkNotNullParameter(setAIGCMobParams, "$this$setAIGCMobParams");
        setAIGCMobParams.getBusinessMobParams().setStatus(-2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C425440GfT setState = (C425440GfT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C425440GfT.LIZ(setState, null, 0, 0, 0, null, new UIEvent(Unit.INSTANCE), 31);
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AigcLivePhotoInfo setAIGCLivePhotoInfo = (AigcLivePhotoInfo) obj;
        Intrinsics.checkNotNullParameter(setAIGCLivePhotoInfo, "$this$setAIGCLivePhotoInfo");
        setAIGCLivePhotoInfo.setTaskStatus(0);
        setAIGCLivePhotoInfo.setTaskProgress(0);
        setAIGCLivePhotoInfo.setMode(-1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AigcLivePhotoInfo setAIGCLivePhotoInfo = (AigcLivePhotoInfo) obj;
        Intrinsics.checkNotNullParameter(setAIGCLivePhotoInfo, "$this$setAIGCLivePhotoInfo");
        setAIGCLivePhotoInfo.setTaskStatus(-1);
        setAIGCLivePhotoInfo.setMode(-1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AigcLivePhotoInfo setAIGCLivePhotoInfo = (AigcLivePhotoInfo) obj;
        Intrinsics.checkNotNullParameter(setAIGCLivePhotoInfo, "$this$setAIGCLivePhotoInfo");
        setAIGCLivePhotoInfo.setTaskStatus(-1);
        setAIGCLivePhotoInfo.setMode(-1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AigcLivePhotoInfo setAIGCLivePhotoInfo = (AigcLivePhotoInfo) obj;
        Intrinsics.checkNotNullParameter(setAIGCLivePhotoInfo, "$this$setAIGCLivePhotoInfo");
        setAIGCLivePhotoInfo.setDraftIsAutoUpdate(false);
        setAIGCLivePhotoInfo.setMode(-1);
        setAIGCLivePhotoInfo.setTaskStatus(0);
        setAIGCLivePhotoInfo.setTaskProgress(0);
        setAIGCLivePhotoInfo.setLivePhotoResult(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AigcLivePhotoInfo setAIGCLivePhotoInfo = (AigcLivePhotoInfo) obj;
        Intrinsics.checkNotNullParameter(setAIGCLivePhotoInfo, "$this$setAIGCLivePhotoInfo");
        setAIGCLivePhotoInfo.setMode(1);
        setAIGCLivePhotoInfo.setTaskStatus(5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AVMusic aVMusic = (AVMusic) it.getFirst();
        aVMusic.path = (String) it.getSecond();
        aVMusic.setMusicPriority(-20);
        return aVMusic;
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AVMusic aVMusic = (AVMusic) CollectionsKt___CollectionsKt.firstOrNull(it);
        if (aVMusic != null) {
            return aVMusic;
        }
        throw new RuntimeException("load music result is empty");
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AVMusic aVMusic = (AVMusic) it.getFirst();
        aVMusic.path = (String) it.getSecond();
        return aVMusic;
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AVMusic aVMusic = (AVMusic) it.getFirst();
        aVMusic.path = (String) it.getSecond();
        return aVMusic;
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AVMusic aVMusic = (AVMusic) CollectionsKt___CollectionsKt.firstOrNull(it);
        if (aVMusic != null) {
            return aVMusic;
        }
        throw new RuntimeException("load music result is empty");
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AVMusic aVMusic = (AVMusic) it.getFirst();
        aVMusic.path = (String) it.getSecond();
        return aVMusic;
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AVMusic aVMusic = (AVMusic) it.getFirst();
        aVMusic.path = (String) it.getSecond();
        return aVMusic;
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        boolean z;
        InfiniPackData it = (InfiniPackData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getMode() != InfiniPackMode.SINGLE_VIDEO && it.getMode() != InfiniPackMode.MULTI) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CreativeStyleToastFactory.LIZJ(C765500Tth.LIZIZ(), C765500Tth.LIZIZ().getString(R.string.__res_0x7f118afc));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(11);
        album.setEnablePermissionTips(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(MobHelper.LIZ().builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(MobHelper.LIZ().builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(MobHelper.LIZ().builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(MobHelper.LIZ().builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C415320GAd.LIZ(C415330GAe.LIZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", ((Throwable) obj).getMessage())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(false);
        save.setOnPreSave(new InfiniPublishEndingTaskCallback$onError$2$1$1(null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InvisibleSaveRequest invisibleSave = (InvisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(invisibleSave, "$this$invisibleSave");
        invisibleSave.setNotify(false);
        invisibleSave.setOnPreSave(new InfiniPublishEndingTaskCallback$updateDraftState$1$1$1(null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fraction: ");
        sb.append(fFloatValue);
        ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CKGenericTemplateModel genericTemplateModel;
        String req_id;
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(it);
        if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null && (req_id = genericTemplateModel.getReq_id()) != null) {
            return req_id;
        }
        return "0";
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CKGenericTemplateModel genericTemplateModel;
        String template_id;
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(it);
        if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null && (template_id = genericTemplateModel.getTemplate_id()) != null) {
            return template_id;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(true);
        save.setOnPreSave(new MusicCheckHelper$updateDraft$1$1$1$1$1(null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateDraftRpInfo error=");
        sb.append(((Throwable) obj).getMessage());
        C1G59.LJII(c1776250wDM, "EditRedPacketComponent", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InvisibleSaveRequest invisibleSave = (InvisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(invisibleSave, "$this$invisibleSave");
        invisibleSave.setNotify(false);
        invisibleSave.setOnPreSave(new TextDraftComponent$saveOriginTextModel$1$1$1$1(null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Lazy lazy = AlbumLivePhotoRepo.LIZ;
        AlbumLivePhotoRepo.LIZJ = (Effect) obj;
        C1868270ybm.LIZJ.LJIIJJI("AlbumLivePhotoApi", "fetchEffect success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AVMusic aVMusic = (AVMusic) CollectionsKt___CollectionsKt.firstOrNull(it);
        if (aVMusic != null) {
            return aVMusic;
        }
        throw new RuntimeException("load music result is empty");
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AVMusic aVMusic = (AVMusic) it.getFirst();
        aVMusic.path = (String) it.getSecond();
        return aVMusic;
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AVMusic aVMusic = (AVMusic) CollectionsKt___CollectionsKt.firstOrNull(it);
        if (aVMusic != null) {
            return aVMusic;
        }
        throw new RuntimeException("load music result is empty");
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AVMusic aVMusic = (AVMusic) it.getFirst();
        aVMusic.path = (String) it.getSecond();
        return aVMusic;
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Effect effect = (Effect) obj;
        Intrinsics.checkNotNullParameter(effect, "effect");
        return Boolean.valueOf(Intrinsics.areEqual(effect.getEffectId(), "1063066"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C420150GSs setState = (C420150GSs) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C420150GSs.LIZ(setState, new Pair(AICreationScene.TabDataStatus.LOADING, null), null, null, null, 29);
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C420150GSs setState = (C420150GSs) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C420150GSs.LIZ(setState, new Pair(AICreationScene.TabDataStatus.FAILURE, null), null, null, null, 29);
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C420150GSs setState = (C420150GSs) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C420150GSs.LIZ(setState, null, null, Boolean.TRUE, null, 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C420150GSs setState = (C420150GSs) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C420150GSs.LIZ(setState, null, null, Boolean.TRUE, null, 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C420150GSs setState = (C420150GSs) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C420150GSs.LIZ(setState, null, null, Boolean.TRUE, null, 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GPB setState = (C0GPB) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0GPB.LIZ(setState, null, 0, 0, true, null, null, 503);
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GPA setState = (C0GPA) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0GPA.LIZ(setState, null, 0, false, null, null, 62);
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GPA setState = (C0GPA) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0GPA.LIZ(setState, null, 0, true, null, null, 59);
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        boolean z;
        MaterialDetail it = (MaterialDetail) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getSource() == InspirationMaterialSource.EMPTY.getType()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", "ai_chat");
        creativeMobEvent.appendParam("enter_from", "ai_chat");
        creativeMobEvent.appendParam("button_type", "click_camera");
        creativeMobEvent.builder();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GT8 setState = (C0GT8) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0GT8.LIZ(setState, null, null, false, null, null, null, 119);
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GT8 setState = (C0GT8) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0GT8.LIZ(setState, new Pair(InspireScene.TabDataStatus.LOADING, null), null, false, null, null, null, 125);
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GT8 setState = (C0GT8) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0GT8.LIZ(setState, new Pair(InspireScene.TabDataStatus.FAILURE, null), null, false, null, null, null, 125);
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryAiUnreadRecordListTask fail: ");
        sb.append(it);
        C417920GKd.LJI("Record_Inspire", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C0GT8 setState = (C0GT8) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0GT8.LIZ(setState, null, null, true, null, null, null, 119);
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C424620Ge9 setState = (C424620Ge9) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C424620Ge9.LIZ(setState, null, null, null, null, null, C592102Cm.LIZ(), null, 191);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        ModeDsl mode = (ModeDsl) obj;
        Intrinsics.checkNotNullParameter(mode, "$this$mode");
        mode.getModeName().put(UGCMonitor.TYPE_PHOTO, "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        UrlModel icon = (UrlModel) obj;
        Intrinsics.checkNotNullParameter(icon, "$this$icon");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res:// /");
        sb.append(R.drawable.__res_0x7f08311a);
        icon.setUri(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CategoryEffectModel it = (CategoryEffectModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new CategoryPageModel(it, new ArrayList(), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        EffectCategoryModel it = (EffectCategoryModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) it.getKey(), (CharSequence) "diy", false, 2, (Object) null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        FeatureDsl feature = (FeatureDsl) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.setCameraPosition(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        boolean z;
        JSONObject extraObj = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(extraObj, "extraObj");
        if (extraObj.remove("_debug_plugin_list_") != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.mode(get$arr$(62));
        camera.feature(get$arr$(63));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setColumnCount(3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        ModeDsl mode = (ModeDsl) obj;
        Intrinsics.checkNotNullParameter(mode, "$this$mode");
        mode.setCurrentMode(CameraShootMode.SHOOT_MODE_PHOTO.getLabel());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.mode(get$arr$(66));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        FeatureDsl feature = (FeatureDsl) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.setAlbumSelectState(5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        ModeDsl mode = (ModeDsl) obj;
        Intrinsics.checkNotNullParameter(mode, "$this$mode");
        mode.setCurrentMode(CameraShootMode.SHOOT_MODE_PHOTO.getLabel());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.mode(get$arr$(88));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object it) {
        Number number;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it instanceof Number) || (number = (Number) it) == null) {
            return null;
        }
        return Float.valueOf(number.floatValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            String aid = aweme.getAid();
            if (aid == null) {
                String groupId = aweme.getGroupId();
                if (groupId != null) {
                    return groupId;
                }
            } else {
                return aid;
            }
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_method", "click_button");
        creativeMobEvent.appendParam("publish_cnt", ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService().getPublishTaskSize());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(0);
        album.setImageRatio(new AlbumImageRatio(com.ss.android.ugc.aweme.setting.AlbumImageRatio.INSTANCE.getRatioValue(), null));
        album.setEnterMethodAlbum("fast_album_slide_up");
        album.setEnablePermissionTips(Boolean.TRUE);
        album.setUploadMethod("fast_album");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        DPPLongVideoResponse it = (DPPLongVideoResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FeedItemList feedItemList = new FeedItemList();
        feedItemList.setHasMore(it.getHasMore() ? 1 : 0);
        feedItemList.setMaxCursor(it.getOffset());
        feedItemList.offset = it.getOffset();
        feedItemList.setItems(it.getAwemeList());
        return feedItemList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        DPPLongVideoResponse it = (DPPLongVideoResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FeedItemList feedItemList = new FeedItemList();
        feedItemList.setHasMore(it.getHasMore() ? 1 : 0);
        feedItemList.setMaxCursor(it.getOffset());
        feedItemList.offset = it.getOffset();
        feedItemList.setItems(it.getAwemeList());
        return feedItemList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error reason ");
        sb.append(((Throwable) obj).getMessage());
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZ("FeedBottomPushPermissionGuidePresenter", strRelease);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Throwable th = (Throwable) obj;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditPreviewStickerSceneV2.kt：saveImage: e.message=");
        sb.append(th.getMessage());
        sb.append(",e.cause=");
        sb.append(th.getCause());
        sb.append('}');
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Throwable th = (Throwable) obj;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditPreviewStickerSceneV2.kt：saveImageAndCutout: e.message=");
        sb.append(th.getMessage());
        sb.append(",e.cause=");
        sb.append(th.getCause());
        sb.append('}');
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Throwable th = (Throwable) obj;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditPreviewStickerSceneV2.kt：showCutOutImage: e.message=");
        sb.append(th.getMessage());
        sb.append(",e.cause=");
        sb.append(th.getCause());
        sb.append('}');
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        List<Aweme> list = ((InterfaceC409980Fvd) obj).getList();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                AwemeService.LJIJI().LLIIIZ((Aweme) it.next());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        ReportActionsResponse it = (ReportActionsResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<ShareItem> listLJJLIIIJLJLI = it.LJJLIIIJLJLI();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJLIIIJLJLI, 10));
        Iterator<T> it2 = listLJJLIIIJLJLI.iterator();
        while (it2.hasNext()) {
            arrayList.add(((ShareItem) it2.next()).getItemId());
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setCamera(CreationDslKt.camera(get$arr$(164)));
        creation.setInfiniEditor(CreationDslKt.infiniEditor(get$arr$(165)));
        creation.setBizData(CreationDslKt.bizData(get$arr$(166)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String curUserId;
        if (((BaseResponse) obj).status_code == 0) {
            Keva keva = MuteStoreUtils.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_have_report_mute");
            IAccountUserService iAccountUserService = (IAccountUserService) MuteStoreUtils.LIZIZ.getValue();
            if (iAccountUserService != null) {
                curUserId = iAccountUserService.getCurUserId();
            } else {
                curUserId = null;
            }
            sb.append(curUserId);
            MuteStoreUtils.LIZ.storeBoolean(StringBuilderCache.release(sb), true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(15);
        album.setRequestCode(20001);
        album.setItemIconMode(AlbumItemIconMode.MODE_ICON_TICK);
        album.setHintText("最多选择1张图片");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load cover error = ");
        sb.append(th.getMessage());
        ALog.i("PlayletCustomPushUtil", StringBuilderCache.release(sb));
        EnsureManager.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C409330Fua it = (C409330Fua) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1002310c54.LIZJ("PRE_REQUEST_EXCEPTION", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", "prefetchDataSizeOut"), TuplesKt.to("message", GsonUtil.toJson(it.LIZIZ))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        PandaNetWithReqParam callProfileApiV2 = (PandaNetWithReqParam) obj;
        Intrinsics.checkNotNullParameter(callProfileApiV2, "$this$callProfileApiV2");
        callProfileApiV2.LIZJ = AFLambdaS422S0000000_9.get$arr$(16);
        callProfileApiV2.LJ = AFLambdaS422S0000000_9.get$arr$(17);
        callProfileApiV2.LIZ(AFLambdaS422S0000000_9.get$arr$(18));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        PandaNetWithReqParam callProfileApiV2 = (PandaNetWithReqParam) obj;
        Intrinsics.checkNotNullParameter(callProfileApiV2, "$this$callProfileApiV2");
        callProfileApiV2.LIZJ = AFLambdaS422S0000000_9.get$arr$(19);
        callProfileApiV2.LJ = AFLambdaS422S0000000_9.get$arr$(20);
        callProfileApiV2.LIZ(AFLambdaS422S0000000_9.get$arr$(21));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        PandaNetWithReqParam callProfileApiV2 = (PandaNetWithReqParam) obj;
        Intrinsics.checkNotNullParameter(callProfileApiV2, "$this$callProfileApiV2");
        callProfileApiV2.LIZJ = AFLambdaS422S0000000_9.get$arr$(34);
        callProfileApiV2.LJ = AFLambdaS422S0000000_9.get$arr$(35);
        callProfileApiV2.LIZ(AFLambdaS422S0000000_9.get$arr$(36));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(15);
        album.setItemIconMode(AlbumItemIconMode.MODE_ICON_TICK);
        album.setHintText("最多选择1张图片");
        album.setMinSelectSize(new AlbumSelectSize(0, 0, "图片太小"));
        album.setRequestCode(2200);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        VideoUrlModel playAddr;
        Aweme aweme = (Aweme) obj;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        int awemeType = aweme.getAwemeType();
        if (awemeType != 68) {
            if (awemeType != 126) {
                Video video = aweme.getVideo();
                if (video != null) {
                    playAddr = video.getPlayAddr();
                } else {
                    playAddr = null;
                }
                return Boolean.valueOf(C996940bwP.LIZ(playAddr));
            }
            return Boolean.FALSE;
        }
        return Boolean.valueOf(!CollectionUtils.isEmpty(aweme.images));
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String string;
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.setInitialTab("inspire");
        C424380Gdl c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ();
        if (c424380GdlLIZ == null || (string = Integer.valueOf(c424380GdlLIZ.LJ()).toString()) == null) {
            string = "";
        }
        camera.setExtraInspireCategoryId(string);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        ModeDsl mode = (ModeDsl) obj;
        Intrinsics.checkNotNullParameter(mode, "$this$mode");
        mode.setCurrentMode("snap");
        mode.setSubModeUiVisible(Boolean.TRUE);
        mode.setAllowMode(CollectionsKt__CollectionsKt.mutableListOf("snap", "gif", UGCMonitor.TYPE_PHOTO, UGCMonitor.TYPE_VIDEO, "text"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Exception exception = (Exception) obj;
        Intrinsics.checkNotNullParameter(exception, "exception");
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadAudioTimeAlignModel failed, error=");
        sb.append(exception.getMessage());
        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CoCreatorModel it = (CoCreatorModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.getUserId());
        sb.append('_');
        sb.append(it.getRoleId());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        boolean z;
        EffectCategoryModel it = (EffectCategoryModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getKey(), "diy") && Intrinsics.areEqual(it.getId(), GeckoXAdapter.INVALID_BUCKET_ID)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new EffectCategoryModel("", "", "", null, null, new ArrayList(), new ArrayList(), null, false, null, 0, new ArrayList());
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(15);
        album.setImageRatio(new AlbumImageRatio(com.ss.android.ugc.aweme.setting.AlbumImageRatio.INSTANCE.getRatioValue(), null));
        album.setColumnCount(3);
        album.setRequestCode(1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$355(kotlin.jvm.internal.AFLambdaS362S0000000_9 r1, java.lang.Object r2) {
        /*
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r2 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode r1 = r2.getMode()
            com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode r0 = com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode.SINGLE_VIDEO
            if (r1 != r0) goto L35
            java.util.List r0 = r2.getOriginDataList()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData) r0
            if (r0 == 0) goto L33
            com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode r1 = r0.getType()
        L1f:
            com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode r0 = com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode.IMAGE
            if (r1 != r0) goto L35
            java.util.List r0 = r2.getOriginDataList()
            int r1 = r0.size()
            r0 = 1
            if (r1 != r0) goto L35
        L2e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L33:
            r1 = 0
            goto L1f
        L35:
            r0 = 0
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS362S0000000_9.invoke$355(kotlin.jvm.internal.AFLambdaS362S0000000_9, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        PublishedEditHelper.Record it = (PublishedEditHelper.Record) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PublishedEditHelper.LIZ.getClass();
        return Boolean.valueOf(it.valid(SettingsManager.getInstance().getIntValue("deleted_aweme_max_edit_minutes", 30) * 60));
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        C756860Tfl c756860Tfl = C756860Tfl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialTextBgUtil, saveTransparentFileWithRetry Attempt #");
        sb.append(iIntValue);
        sb.append(": Executing task...");
        C1G59.LJIILIIL(c756860Tfl, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        PandaNetWithReqParam callProfileApiV2 = (PandaNetWithReqParam) obj;
        Intrinsics.checkNotNullParameter(callProfileApiV2, "$this$callProfileApiV2");
        callProfileApiV2.LIZJ = AFLambdaS422S0000000_9.get$arr$(52);
        callProfileApiV2.LJ = AFLambdaS422S0000000_9.get$arr$(53);
        callProfileApiV2.LIZ(AFLambdaS422S0000000_9.get$arr$(54));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Map<String, ? extends List<C406070FpK>> map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        AutoTestManager.Companion companion = AutoTestManager.Companion;
        long jSearchWebviewEvalJsTimestamp = companion.searchWebviewEvalJsTimestamp(map, "webview_evaluateJavascript_begin", get$arr$(38));
        long jSearchWebviewEvalJsTimestamp2 = companion.searchWebviewEvalJsTimestamp(map, "webview_evaluateJavascript_end", get$arr$(39));
        if (jSearchWebviewEvalJsTimestamp != -1 && jSearchWebviewEvalJsTimestamp2 != -1) {
            return Long.valueOf(jSearchWebviewEvalJsTimestamp2 - jSearchWebviewEvalJsTimestamp);
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AbstractC413940G4v state = (AbstractC413940G4v) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof C413930G4u) {
            return LiveDataWrapper.LIZJ();
        }
        if (state instanceof Success) {
            T t2 = state.LIZ;
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.effectmanager.effect.model.FetchHotEffectResponse");
            return LiveDataWrapper.LJ(t2);
        }
        if (state instanceof Error) {
            return LiveDataWrapper.LIZIZ((Throwable) state.LIZ);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AbstractC413940G4v state = (AbstractC413940G4v) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof C413930G4u) {
            return LiveDataWrapper.LIZJ();
        }
        if (state instanceof Success) {
            T t2 = state.LIZ;
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.image.TemplatesPanelResp");
            return LiveDataWrapper.LJ(t2);
        }
        if (state instanceof Error) {
            return LiveDataWrapper.LIZIZ((Throwable) state.LIZ);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AbstractC413940G4v state = (AbstractC413940G4v) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof C413930G4u) {
            return LiveDataWrapper.LIZJ();
        }
        if (state instanceof Success) {
            T t2 = state.LIZ;
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.ugc.effectplatform.model.net.RecommendSearchWordsResponse");
            return LiveDataWrapper.LJ(t2);
        }
        if (state instanceof Error) {
            return LiveDataWrapper.LIZIZ((Throwable) state.LIZ);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AbstractC413940G4v state = (AbstractC413940G4v) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof C413930G4u) {
            return LiveDataWrapper.LIZJ();
        }
        if (state instanceof Success) {
            T t2 = state.LIZ;
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.repository.api.StickerSugResponse");
            return LiveDataWrapper.LJ(t2);
        }
        if (state instanceof Error) {
            return LiveDataWrapper.LIZIZ((Throwable) state.LIZ);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AbstractC413940G4v state = (AbstractC413940G4v) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof C413930G4u) {
            return LiveDataWrapper.LIZJ();
        }
        if (state instanceof Success) {
            T t2 = state.LIZ;
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.effectmanager.effect.model.net.SearchEffectResponseV2");
            return LiveDataWrapper.LJ(t2);
        }
        if (state instanceof Error) {
            return LiveDataWrapper.LIZIZ((Throwable) state.LIZ);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Map<String, ? extends List<C406070FpK>> map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        AutoTestManager.Companion companion = AutoTestManager.Companion;
        long jSearchWebviewEvalJsTimestamp = companion.searchWebviewEvalJsTimestamp(map, "webview_evaluateJavascript_begin", get$arr$(41));
        long jSearchWebviewEvalJsTimestamp2 = companion.searchWebviewEvalJsTimestamp(map, "webview_evaluateJavascript_end", get$arr$(42));
        if (jSearchWebviewEvalJsTimestamp != -1 && jSearchWebviewEvalJsTimestamp2 != -1) {
            return Long.valueOf(jSearchWebviewEvalJsTimestamp2 - jSearchWebviewEvalJsTimestamp);
        }
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new EffectCategoryModel("", "", "", null, null, new ArrayList(), new ArrayList(), null, false, null, 0, new ArrayList());
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("create_time", DraftDBLog.LIZIZ(DraftDBLog.LIZ, DraftDBLog.LIZLLL().getLong("short_creation_time", -1L)));
        String string = DraftDBLog.LIZLLL().getString("db_event", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        creativeMobEvent.appendParam("db_event", string);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestSubscribeFeedInfo, checkSubscribeFeedPermission err, code=");
        sb.append(iIntValue);
        BdpLogger.d("SubscribeFeedCardService", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C1370950lfe setState = (C1370950lfe) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1370950lfe.LIZ(setState, new C693630R2o(new Pair(-1, -1)), null, null, null, null, null, null, new C693630R2o(Boolean.TRUE), new C693630R2o(Boolean.FALSE), null, 3326);
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C1370950lfe setState = (C1370950lfe) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1370950lfe.LIZ(setState, null, null, null, null, null, null, null, new C693630R2o(Boolean.TRUE), new C693630R2o(Boolean.FALSE), new C693630R2o(-1), 2303);
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C1370950lfe setState = (C1370950lfe) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1370950lfe.LIZ(setState, new C693630R2o(new Pair(-1, -1)), null, null, null, null, null, null, new C693630R2o(Boolean.TRUE), null, null, 3838);
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C1370950lfe setState = (C1370950lfe) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1370950lfe.LIZ(setState, null, null, null, null, null, null, null, new C693630R2o(Boolean.TRUE), null, new C693630R2o(-1), 2815);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AbstractC413940G4v state = (AbstractC413940G4v) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof C413930G4u) {
            return LiveDataWrapper.LIZJ();
        }
        if (state instanceof Success) {
            Object obj2 = state.LIZ;
            if (!(obj2 instanceof List)) {
                obj2 = null;
            }
            return LiveDataWrapper.LJ(obj2);
        }
        if (state instanceof Error) {
            return LiveDataWrapper.LIZIZ((Throwable) state.LIZ);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AbstractC413940G4v state = (AbstractC413940G4v) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof C413930G4u) {
            return LiveDataWrapper.LIZJ();
        }
        if (state instanceof Success) {
            return LiveDataWrapper.LJ(state.LIZ);
        }
        if (state instanceof Error) {
            return LiveDataWrapper.LIZIZ((Throwable) state.LIZ);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AbstractC413940G4v state = (AbstractC413940G4v) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof C413930G4u) {
            return LiveDataWrapper.LIZJ();
        }
        if (state instanceof Success) {
            Object obj2 = state.LIZ;
            if (!(obj2 instanceof List)) {
                obj2 = null;
            }
            return LiveDataWrapper.LJ(obj2);
        }
        if (state instanceof Error) {
            return LiveDataWrapper.LIZIZ((Throwable) state.LIZ);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AbstractC413940G4v state = (AbstractC413940G4v) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof C413930G4u) {
            return LiveDataWrapper.LIZJ();
        }
        if (state instanceof Success) {
            T t2 = state.LIZ;
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectSearchTipsModel");
            return LiveDataWrapper.LJ(t2);
        }
        if (state instanceof Error) {
            return LiveDataWrapper.LIZIZ((Throwable) state.LIZ);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AbstractC413940G4v state = (AbstractC413940G4v) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof C413930G4u) {
            return LiveDataWrapper.LIZJ();
        }
        if (state instanceof Success) {
            Object obj2 = state.LIZ;
            if (!(obj2 instanceof GenericEffectSearchModel)) {
                obj2 = null;
            }
            return LiveDataWrapper.LJ(obj2);
        }
        if (state instanceof Error) {
            return LiveDataWrapper.LIZIZ((Throwable) state.LIZ);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (TextUtils.equals(it, "Search")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("编辑页_prop_panel_面板_");
            sb.append(it);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("编辑页_prop_panel_面板_");
        sb2.append(it);
        return StringBuilderCache.release(sb2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        InfiniPackData pack = (InfiniPackData) obj;
        Intrinsics.checkNotNullParameter(pack, "pack");
        String originResourcePath = ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) pack.getOriginDataList())).getOriginResourcePath();
        if (!(!TextUtils.isEmpty(originResourcePath)) || originResourcePath == null) {
            return ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) pack.getOriginDataList())).getDraftDirFilePath();
        }
        return originResourcePath;
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Observable observableJust;
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        MusicBuzModel musicBuzModel = (MusicBuzModel) pair.getFirst();
        Object second = pair.getSecond();
        AVMusic aVMusicLIZ = C1DWO.LIZ(musicBuzModel);
        if (aVMusicLIZ != null && (observableJust = Observable.just(TuplesKt.to(aVMusicLIZ, second))) != null) {
            return observableJust;
        }
        return Observable.empty();
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processPendingTasks error :");
        sb.append(Log.getStackTraceString(new Throwable()));
        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Long lValueOf;
        CKGenericTemplateModel genericTemplateModel;
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(it);
        if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
            lValueOf = Long.valueOf(genericTemplateModel.getType());
        } else {
            lValueOf = null;
        }
        return String.valueOf(lValueOf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        CKGenericTemplateModel genericTemplateModel;
        String template_id;
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (GenericTemplateExtKt.isGenericTemplate(it)) {
            GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(it);
            if (genericTemplate == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (template_id = genericTemplateModel.getTemplate_id()) == null) {
                return "";
            }
            return template_id;
        }
        return it.getEffectId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        String recId;
        CKGenericTemplateModel genericTemplateModel;
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (GenericTemplateExtKt.isGenericTemplate(it)) {
            GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(it);
            if (genericTemplate == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (recId = genericTemplateModel.getReq_id()) == null) {
                return "0";
            }
        } else {
            recId = it.getRecId();
            if (recId == null) {
                return "0";
            }
        }
        return recId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C424620Ge9 setState = (C424620Ge9) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Boolean bool = Boolean.TRUE;
        return C424620Ge9.LIZ(setState, null, null, new UIEvent(bool), new UIEvent(bool), new UIEvent(Boolean.FALSE), null, null, 199);
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C424620Ge9 setState = (C424620Ge9) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Boolean bool = Boolean.FALSE;
        return C424620Ge9.LIZ(setState, null, null, new UIEvent(bool), new UIEvent(bool), new UIEvent(bool), null, null, 199);
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C424620Ge9 setState = (C424620Ge9) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Boolean bool = Boolean.TRUE;
        return C424620Ge9.LIZ(setState, null, null, new UIEvent(bool), new UIEvent(bool), new UIEvent(Boolean.FALSE), null, null, 199);
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        boolean z;
        EffectCategoryModel it = (EffectCategoryModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getKey(), "diy") && Intrinsics.areEqual(it.getId(), GeckoXAdapter.INVALID_BUCKET_ID)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mInvalidateDisposable get error: ");
        sb.append(throwable.getMessage());
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mInvalidateDisposable get error: ");
        sb.append(throwable.getMessage());
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mInvalidateDisposable get error: ");
        sb.append(throwable.getMessage());
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        DPPPlayletResponse it = (DPPPlayletResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FeedItemList feedItemList = new FeedItemList();
        feedItemList.setHasMore(it.getHasMore() ? 1 : 0);
        feedItemList.setMaxCursor(it.getOffset());
        feedItemList.offset = it.getOffset();
        ArrayList arrayList = new ArrayList();
        List<PlayletCinemaCardFeedStruct> cardList = it.getCardList();
        if (cardList != null) {
            for (PlayletCinemaCardFeedStruct playletCinemaCardFeedStruct : cardList) {
                if (playletCinemaCardFeedStruct != null && playletCinemaCardFeedStruct.aweme != null) {
                    Intrinsics.checkNotNull(playletCinemaCardFeedStruct);
                    Aweme aweme = playletCinemaCardFeedStruct.aweme;
                    Intrinsics.checkNotNull(aweme);
                    arrayList.add(aweme);
                    AwemeService.LJIJI().LLIIIZ(playletCinemaCardFeedStruct.aweme);
                }
            }
        }
        feedItemList.setItems(arrayList);
        return feedItemList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        DPPPlayletResponse it = (DPPPlayletResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FeedItemList feedItemList = new FeedItemList();
        feedItemList.setHasMore(it.getHasMore() ? 1 : 0);
        feedItemList.setMaxCursor(it.getOffset());
        feedItemList.offset = it.getOffset();
        ArrayList arrayList = new ArrayList();
        List<PlayletCinemaCardFeedStruct> cardList = it.getCardList();
        if (cardList != null) {
            for (PlayletCinemaCardFeedStruct playletCinemaCardFeedStruct : cardList) {
                if (playletCinemaCardFeedStruct != null && playletCinemaCardFeedStruct.aweme != null) {
                    Intrinsics.checkNotNull(playletCinemaCardFeedStruct);
                    Aweme aweme = playletCinemaCardFeedStruct.aweme;
                    Intrinsics.checkNotNull(aweme);
                    arrayList.add(aweme);
                    AwemeService.LJIJI().LLIIIZ(playletCinemaCardFeedStruct.aweme);
                }
            }
        }
        feedItemList.setItems(arrayList);
        return feedItemList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(ActivityEventComponent.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC429780GmT.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC429780GmT.class, ActivityEventComponent.class, new ALambdaS482S0200000_9(new C0GW1(), attach, 33));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        final AVMusic music = (AVMusic) obj;
        Intrinsics.checkNotNullParameter(music, "music");
        com.ss.android.ugc.aweme.base.model.UrlModel urlModel = music.playUrl;
        if (urlModel != null) {
            C414940G8r.LIZ(urlModel);
        }
        final String strLJIJJLI = C2268221DjV.LIZ().LJLJLLL().LJIJJLI(music);
        if (FileUtils.LIZJ(strLJIJJLI) && new File(strLJIJJLI).length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MemoriesThemeVideoServiceImpl file already exist ");
            sb.append(strLJIJJLI);
            C1387700m6f.LJI(StringBuilderCache.release(sb));
            return Observable.create(new ObservableOnSubscribe() { // from class: X.0AyQ
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Pair<AVMusic, String>> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.onNext(TuplesKt.to(music, strLJIJJLI));
                    it.onComplete();
                }
            });
        }
        return Observable.create(new AOSubscribeS762S0100000_9(music, 6));
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setCamera(CreationDslKt.camera(get$arr$(205)));
        creation.setAlbum(CreationDslKt.album(get$arr$(206)));
        creation.setBizData(CreationDslKt.bizData(get$arr$(207)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(AFLambdaS396S0000000_38.get$arr$(489)));
        creation.setFlowConfig(CreationDslKt.flowConfig(AFLambdaS365S0000000_12.get$arr$(648)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        VideoUrlModel playAddr;
        Aweme aweme = (Aweme) obj;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        int awemeType = aweme.getAwemeType();
        boolean z = true;
        if (awemeType != 68) {
            if (awemeType != 126) {
                if (awemeType != 145) {
                    Video video = aweme.getVideo();
                    if (video != null) {
                        playAddr = video.getPlayAddr();
                    } else {
                        playAddr = null;
                    }
                    return Boolean.valueOf(C996940bwP.LIZ(playAddr));
                }
                if (aweme.feedEventCardInfo == null) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
            if (aweme.hangoutCardStruct == null) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        return Boolean.valueOf(!CollectionUtils.isEmpty(aweme.images));
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        EditorHelperStatus editorHelperStatus;
        C419500GQf setState = (C419500GQf) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int i = C419530GQi.LIZ[setState.LJFF.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (setState.LIZ != null && setState.LIZIZ.LIZIZ.length() != 0) {
                    editorHelperStatus = EditorHelperStatus.OPT;
                } else {
                    editorHelperStatus = EditorHelperStatus.GENERATE;
                }
            } else {
                editorHelperStatus = EditorHelperStatus.OPT;
            }
        } else {
            editorHelperStatus = EditorHelperStatus.GENERATE;
        }
        return C419500GQf.LIZ(setState, null, null, null, null, null, editorHelperStatus, null, null, false, false, null, null, null, false, 16351);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C406070FpK c406070FpK;
        Object next;
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        List list = (List) map.get("evalScriptEnd");
        C406070FpK c406070FpK2 = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (StringsKt__StringsKt.contains$default((CharSequence) String.valueOf(((C406070FpK) next).LIZJ), (CharSequence) "app-service.js", false, 2, (Object) null)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c406070FpK = (C406070FpK) next;
        } else {
            c406070FpK = null;
        }
        List list2 = (List) map.get("evalScriptBegin");
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (StringsKt__StringsKt.contains$default((CharSequence) String.valueOf(((C406070FpK) next2).LIZJ), (CharSequence) "app-service.js", false, 2, (Object) null)) {
                    c406070FpK2 = next2;
                    break;
                }
            }
            c406070FpK2 = c406070FpK2;
        }
        if (c406070FpK != null && c406070FpK2 != null) {
            return Long.valueOf(c406070FpK.LIZIZ - c406070FpK2.LIZIZ);
        }
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C406070FpK c406070FpK;
        Object next;
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        List list = (List) map.get("evalScriptEnd");
        C406070FpK c406070FpK2 = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (StringsKt__StringsKt.contains$default((CharSequence) String.valueOf(((C406070FpK) next).LIZJ), (CharSequence) "app-service.js", false, 2, (Object) null)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c406070FpK = (C406070FpK) next;
        } else {
            c406070FpK = null;
        }
        List list2 = (List) map.get("finishAppService");
        if (list2 != null) {
            c406070FpK2 = (C406070FpK) CollectionsKt___CollectionsKt.firstOrNull(list2);
        }
        if (c406070FpK != null && c406070FpK2 != null) {
            return Long.valueOf(c406070FpK2.LIZIZ - c406070FpK.LIZIZ);
        }
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C406070FpK c406070FpK;
        C406070FpK c406070FpK2;
        boolean z;
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        List list = (List) map.get("JsRuntimeLoaded");
        C406070FpK c406070FpK3 = null;
        if (list != null) {
            c406070FpK = (C406070FpK) CollectionsKt___CollectionsKt.firstOrNull(list);
        } else {
            c406070FpK = null;
        }
        List list2 = (List) map.get("onPageFrameHtmlReady");
        if (list2 != null) {
            c406070FpK2 = (C406070FpK) CollectionsKt___CollectionsKt.firstOrNull(list2);
        } else {
            c406070FpK2 = null;
        }
        List list3 = (List) map.get("startLaunchTime");
        if (list3 != null) {
            c406070FpK3 = (C406070FpK) CollectionsKt___CollectionsKt.firstOrNull(list3);
        }
        if (c406070FpK != null && c406070FpK2 != null && c406070FpK3 != null) {
            long j = c406070FpK3.LIZIZ;
            if (j > c406070FpK.LIZIZ && j > c406070FpK2.LIZIZ) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C406070FpK c406070FpK;
        Object next;
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        List list = (List) map.get("evaluateJavascript");
        C406070FpK c406070FpK2 = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (StringsKt__StringsKt.contains$default((CharSequence) String.valueOf(((C406070FpK) next).LIZJ), (CharSequence) "PAGE_FRAME", false, 2, (Object) null)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c406070FpK = (C406070FpK) next;
        } else {
            c406070FpK = null;
        }
        List list2 = (List) map.get("sendLoadPageFrame");
        if (list2 != null) {
            c406070FpK2 = (C406070FpK) CollectionsKt___CollectionsKt.firstOrNull(list2);
        }
        if (c406070FpK != null && c406070FpK2 != null) {
            return Long.valueOf(c406070FpK.LIZIZ - c406070FpK2.LIZIZ);
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C406070FpK c406070FpK;
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        List list = (List) map.get("stopLaunchTime");
        C406070FpK c406070FpK2 = null;
        if (list != null) {
            c406070FpK = (C406070FpK) CollectionsKt___CollectionsKt.firstOrNull(list);
        } else {
            c406070FpK = null;
        }
        List list2 = (List) map.get("stopReadFrame");
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String strValueOf = String.valueOf(((C406070FpK) next).LIZJ);
                if (!StringsKt__StringsKt.contains$default((CharSequence) strValueOf, (CharSequence) "page-frame.js", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) strValueOf, (CharSequence) "-frame.js", false, 2, (Object) null)) {
                    c406070FpK2 = next;
                    break;
                }
            }
            c406070FpK2 = c406070FpK2;
        }
        if (c406070FpK != null && c406070FpK2 != null) {
            return Long.valueOf(c406070FpK.LIZIZ - c406070FpK2.LIZIZ);
        }
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C406070FpK c406070FpK;
        Object next;
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        List list = (List) map.get("evaluateJavascript");
        C406070FpK c406070FpK2 = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (StringsKt__StringsKt.contains$default((CharSequence) String.valueOf(((C406070FpK) next).LIZJ), (CharSequence) "PATH_FRAME", false, 2, (Object) null)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c406070FpK = (C406070FpK) next;
        } else {
            c406070FpK = null;
        }
        List list2 = (List) map.get("sendLoadPathFrame");
        if (list2 != null) {
            c406070FpK2 = (C406070FpK) CollectionsKt___CollectionsKt.firstOrNull(list2);
        }
        if (c406070FpK != null && c406070FpK2 != null) {
            return Long.valueOf(c406070FpK.LIZIZ - c406070FpK2.LIZIZ);
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C406070FpK c406070FpK;
        Object next;
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        List list = (List) map.get("stopReadFrame");
        C406070FpK c406070FpK2 = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C406070FpK) next).LIZJ, "page-frame.js")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c406070FpK = (C406070FpK) next;
        } else {
            c406070FpK = null;
        }
        List list2 = (List) map.get("startReadFrame");
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (Intrinsics.areEqual(((C406070FpK) next2).LIZJ, "page-frame.js")) {
                    c406070FpK2 = next2;
                    break;
                }
            }
            c406070FpK2 = c406070FpK2;
        }
        if (c406070FpK != null && c406070FpK2 != null) {
            return Long.valueOf(c406070FpK.LIZIZ - c406070FpK2.LIZIZ);
        }
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C406070FpK c406070FpK;
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        List list = (List) map.get("startAppService");
        Object obj2 = null;
        if (list != null) {
            c406070FpK = (C406070FpK) CollectionsKt___CollectionsKt.firstOrNull(list);
        } else {
            c406070FpK = null;
        }
        List list2 = (List) map.get("evalScriptBegin");
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (StringsKt__StringsKt.contains$default((CharSequence) String.valueOf(((C406070FpK) next).LIZJ), (CharSequence) "app-service.js", false, 2, (Object) null)) {
                    obj2 = next;
                    break;
                }
            }
            C406070FpK c406070FpK2 = (C406070FpK) obj2;
            if (c406070FpK2 != null && c406070FpK != null) {
                return Long.valueOf(c406070FpK2.LIZIZ - c406070FpK.LIZIZ);
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C406070FpK c406070FpK;
        Object next;
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        List list = (List) map.get("v8LoadScriptEnd");
        C406070FpK c406070FpK2 = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (StringsKt__StringsKt.contains$default((CharSequence) String.valueOf(((C406070FpK) next).LIZJ), (CharSequence) "app-service.js", false, 2, (Object) null)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c406070FpK = (C406070FpK) next;
        } else {
            c406070FpK = null;
        }
        List list2 = (List) map.get("v8LoadScriptBegin");
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (StringsKt__StringsKt.contains$default((CharSequence) String.valueOf(((C406070FpK) next2).LIZJ), (CharSequence) "app-service.js", false, 2, (Object) null)) {
                    c406070FpK2 = next2;
                    break;
                }
            }
            c406070FpK2 = c406070FpK2;
        }
        if (c406070FpK != null && c406070FpK2 != null) {
            return Long.valueOf(c406070FpK.LIZIZ - c406070FpK2.LIZIZ);
        }
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Object objCreateFailure;
        String str = (String) obj;
        PublishedEditHelper publishedEditHelper = PublishedEditHelper.LIZ;
        Intrinsics.checkNotNull(str);
        publishedEditHelper.getClass();
        try {
            objCreateFailure = (PublishedEditHelper.Record) C2317371Fga.LIZIZ.fromJson(str, PublishedEditHelper.Record.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.pu.pub16", "fj", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        PublishedEditHelper.Record record = (PublishedEditHelper.Record) objCreateFailure;
        if (record == null || !record.valid(0L)) {
            return null;
        }
        return record;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C406070FpK c406070FpK;
        Object next;
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        List list = (List) map.get("v8LoadScriptEnd");
        C406070FpK c406070FpK2 = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (AutoTestManager.Companion.v8FirstServiceCalculator$isPathServiceJs(String.valueOf(((C406070FpK) next).LIZJ))) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c406070FpK = (C406070FpK) next;
        } else {
            c406070FpK = null;
        }
        List list2 = (List) map.get("v8LoadScriptBegin");
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (AutoTestManager.Companion.v8FirstServiceCalculator$isPathServiceJs(String.valueOf(((C406070FpK) next2).LIZJ))) {
                    c406070FpK2 = next2;
                    break;
                }
            }
            c406070FpK2 = c406070FpK2;
        }
        if (c406070FpK != null && c406070FpK2 != null) {
            return Long.valueOf(c406070FpK.LIZIZ - c406070FpK2.LIZIZ);
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "pair");
        Object second = pair.getSecond();
        if (second instanceof C413930G4u) {
            return TuplesKt.to(pair.getFirst(), LiveDataWrapper.LIZJ());
        }
        if (second instanceof Success) {
            Object first = pair.getFirst();
            T t2 = ((AbstractC413940G4v) pair.getSecond()).LIZ;
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel");
            return TuplesKt.to(first, LiveDataWrapper.LJ(t2));
        }
        if (second instanceof Error) {
            Object first2 = pair.getFirst();
            T t3 = ((AbstractC413940G4v) pair.getSecond()).LIZ;
            Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type kotlin.Throwable");
            return TuplesKt.to(first2, LiveDataWrapper.LIZIZ((Throwable) t3));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        Object first = pair.getFirst();
        AbstractC413940G4v abstractC413940G4v = (AbstractC413940G4v) pair.getSecond();
        if (abstractC413940G4v instanceof C413930G4u) {
            return TuplesKt.to(first, LiveDataWrapper.LIZJ());
        }
        if (abstractC413940G4v instanceof Success) {
            T t2 = abstractC413940G4v.LIZ;
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData");
            return TuplesKt.to(first, LiveDataWrapper.LJ(t2));
        }
        if (abstractC413940G4v instanceof Error) {
            T t3 = abstractC413940G4v.LIZ;
            Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type kotlin.Throwable");
            return TuplesKt.to(first, LiveDataWrapper.LIZIZ((Throwable) t3));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        Object first = pair.getFirst();
        AbstractC413940G4v abstractC413940G4v = (AbstractC413940G4v) pair.getSecond();
        if (abstractC413940G4v instanceof C413930G4u) {
            return TuplesKt.to(first, LiveDataWrapper.LIZJ());
        }
        if (abstractC413940G4v instanceof Success) {
            T t2 = abstractC413940G4v.LIZ;
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData");
            return TuplesKt.to(first, LiveDataWrapper.LJ(t2));
        }
        if (abstractC413940G4v instanceof Error) {
            T t3 = abstractC413940G4v.LIZ;
            Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type kotlin.Throwable");
            return TuplesKt.to(first, LiveDataWrapper.LIZIZ((Throwable) t3));
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C425890GgC c425890GgCLIZ;
        Integer numLJIIIIZZ;
        BriefAwemeDraft it = (BriefAwemeDraft) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Integer numLIZJ = C426060GgT.LIZJ(it);
        boolean z = true;
        if ((numLIZJ == null || numLIZJ.intValue() != 58) && !Intrinsics.areEqual(it.LIZIZ(), "check_point") && ((c425890GgCLIZ = it.LIZ()) == null || (numLJIIIIZZ = c425890GgCLIZ.LJIIIIZZ()) == null || numLJIIIIZZ.intValue() != 51 || System.currentTimeMillis() - it.LIZLLL() <= 86400000)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(ActivityEventComponent.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC429780GmT.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC429780GmT.class, ActivityEventComponent.class, new ALambdaS482S0200000_9(new C0GW1(), attach, 176));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(ActivityEventComponent.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC429780GmT.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC429780GmT.class, ActivityEventComponent.class, new ALambdaS482S0200000_9(new C0GW1(), attach, 189));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(ActivityEventComponent.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC429780GmT.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC429780GmT.class, ActivityEventComponent.class, new ALambdaS482S0200000_9(new C0GW1(), attach, com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(ActivityEventComponent.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC429780GmT.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC429780GmT.class, ActivityEventComponent.class, new ALambdaS482S0200000_9(new C0GW1(), attach, CameraPositionSearchWaitTime.DEFAULT));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(ActivityEventComponent.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC429780GmT.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC429780GmT.class, ActivityEventComponent.class, new ALambdaS482S0200000_9(new C0GW1(), attach, 202));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "pair");
        Object second = pair.getSecond();
        if (second instanceof C413930G4u) {
            return TuplesKt.to(pair.getFirst(), LiveDataWrapper.LIZJ());
        }
        if (second instanceof Success) {
            Object first = pair.getFirst();
            Object obj2 = ((AbstractC413940G4v) pair.getSecond()).LIZ;
            if (!(obj2 instanceof List)) {
                obj2 = null;
            }
            return TuplesKt.to(first, LiveDataWrapper.LJ(obj2));
        }
        if (second instanceof Error) {
            Object first2 = pair.getFirst();
            T t2 = ((AbstractC413940G4v) pair.getSecond()).LIZ;
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type kotlin.Throwable");
            return TuplesKt.to(first2, LiveDataWrapper.LIZIZ((Throwable) t2));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        boolean zIsLogin;
        T t2;
        Long id;
        InterfaceC497690JWy accountService;
        GenericEffectCategoryModel genericEffectCategoryModel = (GenericEffectCategoryModel) obj;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        boolean z = false;
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        T tValueOf = 0;
        if (zIsLogin) {
            t2 = Boolean.FALSE;
        } else {
            t2 = 0;
        }
        c420420GTt.LIZIZ = t2;
        if (!zIsLogin) {
            if (genericEffectCategoryModel != null && (id = genericEffectCategoryModel.getId()) != null && id.longValue() == 2) {
                z = true;
            }
            tValueOf = Boolean.valueOf(z);
        }
        c420420GTt.LIZJ = tValueOf;
        Object objLIZ = c420420GTt.LIZ();
        Intrinsics.checkNotNull(objLIZ);
        return (Boolean) objLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(60);
        album.setColumnCount(3);
        Boolean bool = Boolean.TRUE;
        album.setEnableBottomDocker(bool);
        album.setEnablePermissionTips(bool);
        if (!DisableAIGCAlbumImageMinSizeCheck.LIZ()) {
            album.setMinSelectSize(new AlbumSelectSize(128, 128, C739390Ssg.LIZJ(R.string.__res_0x7f1180f8)));
            album.setImageRatio(new AlbumImageRatio(4.0f, C739390Ssg.LIZJ(R.string.__res_0x7f1180f8)));
        }
        album.setAigcLegalHintContent("图片须含真人或卡通人像，请确保不侵犯第三方合法权益。");
        album.setHintTextSizeSp(Float.valueOf(13.0f));
        if (C422040GZz.LIZ() && SettingServiceImpl.LIZ().getAlbumScanPermissionEnable()) {
            album.setRecommendModel(new AlbumRecommendModel("人像", null, "人像", 3));
            album.setShowAlbumSearchBar(Boolean.FALSE);
        }
        album.setRequestCode(202);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(ActivityEventComponent.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC429780GmT.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC429780GmT.class, ActivityEventComponent.class, new ALambdaS482S0200000_9(new C0GW1(), attach, 245));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Integer numLIZ;
        C01ON c01on = (C01ON) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), (String) obj, C01ON.class);
        if (c01on != null && (numLIZ = c01on.LIZ()) != null && numLIZ.intValue() == 0) {
            VirgoServiceImpl.LJIIIIZZ();
            c01on.getClass();
        } else {
            C415320GAd.LIZ(C415330GAe.LIZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", "status code is not 0")));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        ArrayList<CustomStickerWrapper> stickerList;
        IMStickerListResponse it = (IMStickerListResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<IMStickerList> data = it.getData();
        ArrayList arrayList = null;
        if (data != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : data) {
                CustomStickerList data2 = ((IMStickerList) obj2).getData();
                if (data2 != null && (stickerList = data2.getStickerList()) != null && !stickerList.isEmpty()) {
                    arrayList2.add(obj2);
                }
            }
            arrayList = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                CustomStickerList data3 = ((IMStickerList) it2.next()).getData();
                Intrinsics.checkNotNull(data3);
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, data3.getStickerList());
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C427880GjP it = (C427880GjP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Bitmap bitmap = it.LIZIZ;
        if (bitmap != null && !bitmap.isRecycled()) {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C2268221DjV.LIZIZ());
            Intrinsics.checkNotNullExpressionValue(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, "getCacheDir(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append("_temp.jpg");
            File fileResolve = FilesKt__UtilsKt.resolve(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, StringBuilderCache.release(sb));
            C1120920fAN.LIZLLL(70, Bitmap.CompressFormat.JPEG, bitmap, fileResolve);
            return Uri.fromFile(new File(fileResolve.getPath())).toString();
        }
        String str = it.LIZ;
        if (str != null) {
            if (FileAdapterUtils.LJIJJLI(str)) {
                return str;
            }
            String string = Uri.fromFile(new File(str)).toString();
            Intrinsics.checkNotNull(string);
            return string;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Integer numValueOf;
        List<String> listLJJLIIIJLJLI;
        ImFamiliarUserList it = (ImFamiliarUserList) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        int i = it.status_code;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("??lyd getFamiliarList success :");
        sb.append(i);
        C1682500tm9.LIZ(StringBuilderCache.release(sb));
        if (i == 0 && (listLJJLIIIJLJLI = it.LJJLIIIJLJLI()) != null) {
            Iterator<T> it2 = listLJJLIIIJLJLI.iterator();
            while (it2.hasNext()) {
                String strLJ = SecUidOfIMUserManager.LJ((String) it2.next(), "FamiliarListFetcher-fetchFamiliarList");
                if (strLJ != null && strLJ.length() > 0) {
                    arrayList.add(strLJ);
                }
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IMGreetCard getFamiliarList currentThread = ");
        sb2.append(ThreadMethodProxy.currentThread().getName());
        sb2.append(" friendSecUidList.size = ");
        sb2.append(arrayList.size());
        sb2.append(" it.friendUidList = ");
        List<String> listLJJLIIIJLJLI2 = it.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI2 != null) {
            numValueOf = Integer.valueOf(listLJJLIIIJLJLI2.size());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        C1682500tm9.LIZ(StringBuilderCache.release(sb2));
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C406070FpK c406070FpK;
        Object next;
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        List list = (List) map.get("stopReadFrame");
        C406070FpK c406070FpK2 = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    String strValueOf = String.valueOf(((C406070FpK) next).LIZJ);
                    if (!StringsKt__StringsKt.contains$default((CharSequence) strValueOf, (CharSequence) "page-frame.js", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) strValueOf, (CharSequence) "-frame.js", false, 2, (Object) null)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c406070FpK = (C406070FpK) next;
        } else {
            c406070FpK = null;
        }
        List list2 = (List) map.get("startReadFrame");
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                String strValueOf2 = String.valueOf(((C406070FpK) next2).LIZJ);
                if (!StringsKt__StringsKt.contains$default((CharSequence) strValueOf2, (CharSequence) "page-frame.js", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) strValueOf2, (CharSequence) "-frame.js", false, 2, (Object) null)) {
                    c406070FpK2 = next2;
                    break;
                }
            }
            c406070FpK2 = c406070FpK2;
        }
        if (c406070FpK != null && c406070FpK2 != null) {
            return Long.valueOf(c406070FpK.LIZIZ - c406070FpK2.LIZIZ);
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        C406070FpK c406070FpK;
        Object next;
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        List list = (List) map.get("stopReadFrame");
        C406070FpK c406070FpK2 = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    C406070FpK c406070FpK3 = (C406070FpK) next;
                    if (!Intrinsics.areEqual(c406070FpK3.LIZJ, "page-frame.js") && StringsKt__StringsKt.contains$default((CharSequence) String.valueOf(c406070FpK3.LIZJ), (CharSequence) "page-frame.js", false, 2, (Object) null)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c406070FpK = (C406070FpK) next;
        } else {
            c406070FpK = null;
        }
        List list2 = (List) map.get("startReadFrame");
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                C406070FpK c406070FpK4 = (C406070FpK) next2;
                if (!Intrinsics.areEqual(c406070FpK4.LIZJ, "page-frame.js") && StringsKt__StringsKt.contains$default((CharSequence) String.valueOf(c406070FpK4.LIZJ), (CharSequence) "page-frame.js", false, 2, (Object) null)) {
                    c406070FpK2 = next2;
                    break;
                }
            }
            c406070FpK2 = c406070FpK2;
        }
        if (c406070FpK != null && c406070FpK2 != null) {
            return Long.valueOf(c406070FpK.LIZIZ - c406070FpK2.LIZIZ);
        }
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        PublishTitleTemplateComponent.Extra extra;
        EffectCategoryResponse category = (EffectCategoryResponse) obj;
        Intrinsics.checkNotNullParameter(category, "category");
        String name = category.getName();
        String key = category.getKey();
        List<Effect> totalEffects = category.getTotalEffects();
        ArrayList arrayList = new ArrayList();
        for (Effect effect : totalEffects) {
            String sdkExtra = effect.getSdkExtra();
            if (sdkExtra.length() != 0) {
                String tag = null;
                if (0 == 0) {
                    String name2 = category.getName();
                    String key2 = category.getKey();
                    String name3 = effect.getName();
                    String name4 = effect.getName();
                    String text = ((PublishTitleTemplateComponent.SdkExtra) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, sdkExtra, PublishTitleTemplateComponent.SdkExtra.class)).getText();
                    String extra2 = effect.getExtra();
                    if (extra2 != null && extra2.length() != 0 && (extra = (PublishTitleTemplateComponent.Extra) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, extra2, PublishTitleTemplateComponent.Extra.class)) != null) {
                        tag = extra.getTag();
                    }
                    arrayList.add(new PublishTitleTemplateComponent.TplItem(name2, key2, name3, name4, text, tag));
                }
            }
        }
        return new PublishTitleTemplateComponent.TplList(name, key, CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "pair");
        Object second = pair.getSecond();
        if (second instanceof C413930G4u) {
            String str = (String) pair.getFirst();
            LiveDataWrapper liveDataWrapperLIZJ = LiveDataWrapper.LIZJ();
            Intrinsics.checkNotNullExpressionValue(liveDataWrapperLIZJ, "createLoadingLiveData(...)");
            return new C414520G7b(str, liveDataWrapperLIZJ, ((AbstractC413940G4v) pair.getSecond()).LIZLLL);
        }
        if (second instanceof Success) {
            String str2 = (String) pair.getFirst();
            T t2 = ((AbstractC413940G4v) pair.getSecond()).LIZ;
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel");
            LiveDataWrapper liveDataWrapperLJ = LiveDataWrapper.LJ(t2);
            Intrinsics.checkNotNullExpressionValue(liveDataWrapperLJ, "createSuccessLiveData(...)");
            return new C414520G7b(str2, liveDataWrapperLJ, ((AbstractC413940G4v) pair.getSecond()).LIZLLL);
        }
        if (second instanceof Error) {
            String str3 = (String) pair.getFirst();
            T t3 = ((AbstractC413940G4v) pair.getSecond()).LIZ;
            Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type kotlin.Throwable");
            LiveDataWrapper liveDataWrapperLIZIZ = LiveDataWrapper.LIZIZ((Throwable) t3);
            Intrinsics.checkNotNullExpressionValue(liveDataWrapperLIZIZ, "createErrorLiveData(...)");
            return new C414520G7b(str3, liveDataWrapperLIZIZ, ((AbstractC413940G4v) pair.getSecond()).LIZLLL);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "pair");
        Object second = pair.getSecond();
        if (second instanceof C413930G4u) {
            String str = (String) pair.getFirst();
            LiveDataWrapper liveDataWrapperLIZJ = LiveDataWrapper.LIZJ();
            Intrinsics.checkNotNullExpressionValue(liveDataWrapperLIZJ, "createLoadingLiveData(...)");
            return new C414510G7a(str, liveDataWrapperLIZJ, ((AbstractC413940G4v) pair.getSecond()).LIZIZ);
        }
        if (second instanceof Success) {
            String str2 = (String) pair.getFirst();
            T t2 = ((AbstractC413940G4v) pair.getSecond()).LIZ;
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel");
            LiveDataWrapper liveDataWrapperLJ = LiveDataWrapper.LJ(t2);
            Intrinsics.checkNotNullExpressionValue(liveDataWrapperLJ, "createSuccessLiveData(...)");
            return new C414510G7a(str2, liveDataWrapperLJ, ((AbstractC413940G4v) pair.getSecond()).LIZIZ);
        }
        if (second instanceof Error) {
            String str3 = (String) pair.getFirst();
            T t3 = ((AbstractC413940G4v) pair.getSecond()).LIZ;
            Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type kotlin.Throwable");
            LiveDataWrapper liveDataWrapperLIZIZ = LiveDataWrapper.LIZIZ((Throwable) t3);
            Intrinsics.checkNotNullExpressionValue(liveDataWrapperLIZIZ, "createErrorLiveData(...)");
            return new C414510G7a(str3, liveDataWrapperLIZIZ, ((AbstractC413940G4v) pair.getSecond()).LIZIZ);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS362S0000000_9 aFLambdaS362S0000000_9, Object obj) {
        List<EffectCategoryModel> category;
        List<InfoStickerEffect> effects;
        QueryInfoStickerResponse resp = (QueryInfoStickerResponse) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        QueryInfoStickerListModel data = resp.getData();
        List<InfoStickerEffect> effects2 = null;
        if (data != null && (category = data.getCategory()) != null && (!category.isEmpty())) {
            ArrayList arrayList = new ArrayList();
            HashMap map = new HashMap();
            QueryInfoStickerListModel data2 = resp.getData();
            if (data2 != null && (effects = data2.getEffects()) != null) {
                for (InfoStickerEffect infoStickerEffect : effects) {
                    map.put(infoStickerEffect.getEffectId(), infoStickerEffect);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(category, 10));
            for (EffectCategoryModel effectCategoryModel : category) {
                List<String> effects3 = effectCategoryModel.getEffects();
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(effects3, 10));
                Iterator<T> it = effects3.iterator();
                while (it.hasNext()) {
                    Object infoStickerEffect2 = map.get(it.next());
                    if (infoStickerEffect2 == null) {
                        infoStickerEffect2 = new InfoStickerEffect();
                    }
                    arrayList3.add(infoStickerEffect2);
                }
                arrayList.addAll(arrayList3);
                arrayList2.add(TuplesKt.to(effectCategoryModel, arrayList3));
            }
            return new C1368740lc5(arrayList, arrayList2);
        }
        QueryInfoStickerListModel data3 = resp.getData();
        if (data3 != null) {
            effects2 = data3.getEffects();
        }
        Intrinsics.checkNotNull(effects2);
        return new C1368740lc5(effects2, CollectionsKt__CollectionsKt.emptyList());
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0157 A[Catch: all -> 0x0199, TryCatch #1 {all -> 0x0199, blocks: (B:44:0x0108, B:46:0x011f, B:51:0x013d, B:54:0x0144, B:56:0x0148, B:61:0x015c, B:60:0x0157, B:50:0x0133, B:62:0x016c, B:63:0x0173, B:65:0x0179, B:66:0x0193, B:48:0x0129), top: B:113:0x0108, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$335(kotlin.jvm.internal.AFLambdaS362S0000000_9 r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 848
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS362S0000000_9.invoke$335(kotlin.jvm.internal.AFLambdaS362S0000000_9, java.lang.Object):java.lang.Object");
    }
}
