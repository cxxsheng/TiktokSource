package kotlin.jvm.internal;

import O.O;
import X.AbstractC1506330pC0;
import X.C018W;
import X.C0HQ8;
import X.C0JZ8;
import X.C0K4P;
import X.C0K4Q;
import X.C0KJK;
import X.C0L9D;
import X.C0LCK;
import X.C0LCR;
import X.C0SDQ;
import X.C0T6G;
import X.C1002310c54;
import X.C1387660m6b;
import X.C1444660naX;
import X.C15KD;
import X.C1621630sBy;
import X.C1724820usP;
import X.C1745020vOz;
import X.C1750190vXK;
import X.C1754050vdY;
import X.C1783520wP5;
import X.C1835810xlQ;
import X.C1859830yOA;
import X.C1EWE;
import X.C1G59;
import X.C21443618pD;
import X.C2201271Ayo;
import X.C2251331CxM;
import X.C2252381Cz3;
import X.C2268221DjV;
import X.C2293861Ejl;
import X.C410370FwG;
import X.C428260Gk1;
import X.C500380Jd3;
import X.C501180JeL;
import X.C503960Jip;
import X.C520490KMq;
import X.C520610KNc;
import X.C520620KNd;
import X.C527540Kfl;
import X.C527550Kfm;
import X.C527930KgO;
import X.C530750Kkw;
import X.C530760Kkx;
import X.C531500Km9;
import X.C534420Kqr;
import X.C534440Kqt;
import X.C535900KtF;
import X.C541960L7f;
import X.C542930LAy;
import X.C543280LCh;
import X.C545400LKl;
import X.C545420LKn;
import X.C545430LKo;
import X.C545480LKt;
import X.C559630LqQ;
import X.C688270QsQ;
import X.C703610Rc4;
import X.C722170SEi;
import X.C761090Tma;
import X.C779860Ubl;
import X.InterfaceC2221041Bpb;
import X.InterfaceC542940LAz;
import Y.ACallableS399S0100000_12;
import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import Y.AOSubscribeS33S1000000_12;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.ug.expore.widget.minigame.CommonKVStorageResp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ui_for_d.api.ProfileNaviService;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.im.core.utils.recycle.DeletedConvBean;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.endlive.FOLLOW_ANIMATION;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.memory.PooledByteBufferInputStream;
import com.google.android.material.appbar.AppBarLayout;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.im.platform.PlatformAbility;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.ui.AccountMultiUserComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsViewV2;
import com.ss.android.ugc.aweme.account.business.ui.AccountQrCodeComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountRootComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountSmsPasswordTabComponent;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.album.MvChoosePhotoActivity$onCreate$1$1$1;
import com.ss.android.ugc.aweme.album.model.FirstFrameState;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.redpacket.activity.RedPacketActivity;
import com.ss.android.ugc.aweme.closefriends.impls.MomentPublishCallbackAdapter;
import com.ss.android.ugc.aweme.comment.settings.PoiCommentFlowOptExperiment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.dsp.playlist.edit.MusicCheckDirtyWordResponse;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.danmaku.pendant.AbstractResourceSaver;
import com.ss.android.ugc.aweme.feed.danmaku.pendant.RemoteResource;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.goldbooster.entrance.download.IconPicPreload;
import com.ss.android.ugc.aweme.hamlet.impl.publisher.HamletPublishMgr$publishImageV2$creation$1$4$1$4;
import com.ss.android.ugc.aweme.hamlet.impl.publisher.HamletPublishMgr$publishVideoV2$creation$1$4$1$4;
import com.ss.android.ugc.aweme.hamlet.impl.publisher.HamletPublishTask;
import com.ss.android.ugc.aweme.hamlet.impl.publisher.StartModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.net.IMFacialManager;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.model.NotifyFriendOpenPushResponse;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadAuthKeyConfigV2;
import com.ss.android.ugc.aweme.im.business.sharemergepage.MergeMsgCardGetObjUrlResponse;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.network.IncentiveChatColdStartManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSetReadStateSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectListStore;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectPanelData;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.ImEffectPanelResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media.IMOnceViewMsgHelper;
import com.ss.android.ugc.aweme.im.sdk.iescore.client.ReadSwitchPresenter;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListState;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.UserSettingApi;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.ImInnerPushManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.BizCellInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop.BizStickTopCommonAbility;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop.BusinessSessionStickTopManager;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop.ExternalSessionStickTopManager;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.sub.ecommerce.IMEcommerceGiftManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import com.ss.android.ugc.aweme.interaction.clonex.service.ProfileNaviServiceHelper;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetsFetchComponent;
import com.ss.android.ugc.aweme.memories.utils.AnnualMemoryDataUtil;
import com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoPublishHelper;
import com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoPublishState;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.CheckSensitiveWordResponse;
import com.ss.android.ugc.aweme.model.LuckyCatRequestException;
import com.ss.android.ugc.aweme.poi.utils.CommentUploadUtils;
import com.ss.android.ugc.aweme.poi.utils.LifeRateUploadVideoConfigStruct;
import com.ss.android.ugc.aweme.poi.utils.UploadVideoTokenResponse;
import com.ss.android.ugc.aweme.poi.utils.VideoToken;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.IShortVideoConfig;
import com.ss.android.ugc.aweme.services.IStorageManagerService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.clonex.IFriendsFetcher;
import com.ss.android.ugc.aweme.services.clonex.PublishMentionUser;
import com.ss.android.ugc.aweme.services.clonex.ResultData;
import com.ss.android.ugc.aweme.services.composer.IComposerSchemaService;
import com.ss.android.ugc.aweme.services.composer.album.AlbumComposerCompat;
import com.ss.android.ugc.aweme.services.composer.camera.CameraCallbackDsl;
import com.ss.android.ugc.aweme.services.composer.camera.CameraComposerDsl;
import com.ss.android.ugc.aweme.services.composer.common.ActivityDsl;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.CallbackDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.common.DataConfigDSL;
import com.ss.android.ugc.aweme.services.composer.common.DualCameraDsl;
import com.ss.android.ugc.aweme.services.composer.common.LandingStrategyDsl;
import com.ss.android.ugc.aweme.services.composer.common.PublishSettingDsl;
import com.ss.android.ugc.aweme.services.composer.common.StartPageDsl;
import com.ss.android.ugc.aweme.services.composer.edit.AlbumCallbackDsl;
import com.ss.android.ugc.aweme.services.composer.edit.BasicConfigDsl;
import com.ss.android.ugc.aweme.services.composer.edit.BasicInfoDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallbackDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditorCanvasConfigDSL;
import com.ss.android.ugc.aweme.services.composer.edit.EditorInstanceDSL;
import com.ss.android.ugc.aweme.services.composer.edit.EditorResourceDSL;
import com.ss.android.ugc.aweme.services.composer.edit.GlobalStickersConfigDSL;
import com.ss.android.ugc.aweme.services.composer.edit.InfiniComposerDSL;
import com.ss.android.ugc.aweme.services.composer.edit.MusicDsl;
import com.ss.android.ugc.aweme.services.composer.edit.QuickFlashStickerConfigDSL;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.services.composer.editor.HDRComposer;
import com.ss.android.ugc.aweme.services.composer.feature.ComponentLoadMode;
import com.ss.android.ugc.aweme.services.composer.feature.ComposerFeatureDSL;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfigDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.BasicAlbumSelectControlDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditorDSL;
import com.ss.android.ugc.aweme.services.composer.feature.publish.PublishExtensionConfigDSL;
import com.ss.android.ugc.aweme.services.composer.flow.FlowAlbumDSL;
import com.ss.android.ugc.aweme.services.composer.flow.FlowCameraDSL;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfigDSL;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControlDSL;
import com.ss.android.ugc.aweme.services.composer.flow.FlowEditorDSL;
import com.ss.android.ugc.aweme.services.composer.flow.FlowPublishDSL;
import com.ss.android.ugc.aweme.services.composer.flow.action.PhotoFlowNextActionParam;
import com.ss.android.ugc.aweme.services.composer.flow.result.AlbumFlowItem;
import com.ss.android.ugc.aweme.services.composer.flow.result.ImEditFlowResult;
import com.ss.android.ugc.aweme.services.composer.publish.PermissionDsl;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerDsl;
import com.ss.android.ugc.aweme.services.composer.publish.SilentPublishCallbackDsl;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.services.external.IChallengeService;
import com.ss.android.ugc.aweme.services.social.composer.slabs.BizData;
import com.ss.android.ugc.aweme.services.social.composer.slabs.CommonAnchor;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Gesture;
import com.ss.android.ugc.aweme.services.social.composer.slabs.InteractInfo;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Mob;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Music;
import com.ss.android.ugc.aweme.services.social.composer.slabs.MusicType;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Permission;
import com.ss.android.ugc.aweme.services.social.composer.slabs.PublishConfig;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.UploadErr;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallbackDsl;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.social.camera.exp.SocialTextModelAutoMusicSetting;
import com.ss.android.ugc.aweme.social.camera.service.DefaultSocialCameraFlavorService;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFlavorService;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.specact.f2.KproPopupRequestManager;
import com.ss.android.ugc.aweme.story.shootvideo.edit.IMEditUtils;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.infini.forward.utils.FeedShareDynamicLayoutBizKt;
import com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseLogger;
import com.ss.android.ugc.aweme.ug.ActivitySettingsColdLaunchManager;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.dynamic.network.api.ActivityInfoApi;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.aweme.creation.EditorFeature;
import com.ss.ugc.aweme.creation.ToastTypeAfterPublish;
import com.ss.ugc.aweme.creation.base.GestureSupport;
import com.ss.ugc.aweme.creation.publish.CustomizedPublishMob;
import com.ss.ugc.aweme.creation.publish.PermissionType;
import com.ss.ugc.aweme.music.MusicConfigStrategy;
import com.ss.ugc.aweme.sticker.NormalizedLocation;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class AFLambdaS365S0000000_12 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(933);
    public final int $t;

    public static AFLambdaS365S0000000_12 get$arr$(int i) {
        AFLambdaS365S0000000_12 aFLambdaS365S0000000_12 = (AFLambdaS365S0000000_12) arr$.get(i);
        if (aFLambdaS365S0000000_12 != null) {
            return aFLambdaS365S0000000_12;
        }
        arr$.compareAndSet(i, null, new AFLambdaS365S0000000_12(i));
        return (AFLambdaS365S0000000_12) arr$.get(i);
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
            case 635:
                return invoke$635(this, obj);
            case 636:
                return invoke$636(this, obj);
            case 637:
                return invoke$637(this, obj);
            case 638:
                return invoke$638(this, obj);
            case 639:
                return invoke$639(this, obj);
            case 640:
                return invoke$640(this, obj);
            case 641:
                return invoke$641(this, obj);
            case 642:
                return invoke$642(this, obj);
            case 643:
                return invoke$643(this, obj);
            case 644:
                return invoke$644(this, obj);
            case 645:
                return invoke$645(this, obj);
            case 646:
                return invoke$646(this, obj);
            case 647:
                return invoke$647(this, obj);
            case 648:
                return invoke$648(this, obj);
            case 649:
                return invoke$649(this, obj);
            case 650:
                return invoke$650(this, obj);
            case 651:
                return invoke$651(this, obj);
            case 652:
                return invoke$652(this, obj);
            case 653:
                return invoke$653(this, obj);
            case 654:
                return invoke$654(this, obj);
            case 655:
                return invoke$655(this, obj);
            case 656:
                return invoke$656(this, obj);
            case 657:
                return invoke$657(this, obj);
            case 658:
                return invoke$658(this, obj);
            case 659:
                return invoke$659(this, obj);
            case 660:
                return invoke$660(this, obj);
            case 661:
                return invoke$661(this, obj);
            case 662:
                return invoke$662(this, obj);
            case 663:
                return invoke$663(this, obj);
            case 664:
                return invoke$664(this, obj);
            case 665:
                return invoke$665(this, obj);
            case 666:
                return invoke$666(this, obj);
            case 667:
                return invoke$667(this, obj);
            case 668:
                return invoke$668(this, obj);
            case 669:
                return invoke$669(this, obj);
            case 670:
                return invoke$670(this, obj);
            case 671:
                return invoke$671(this, obj);
            case 672:
                return invoke$672(this, obj);
            case 673:
                return invoke$673(this, obj);
            case 674:
                return invoke$674(this, obj);
            case 675:
                return invoke$675(this, obj);
            case 676:
                return invoke$676(this, obj);
            case 677:
                return invoke$677(this, obj);
            case 678:
                return invoke$678(this, obj);
            case 679:
                return invoke$679(this, obj);
            case 680:
                return invoke$680(this, obj);
            case 681:
                return invoke$681(this, obj);
            case 682:
                return invoke$682(this, obj);
            case 683:
                return invoke$683(this, obj);
            case 684:
                return invoke$684(this, obj);
            case 685:
                return invoke$685(this, obj);
            case 686:
                return invoke$686(this, obj);
            case 687:
                return invoke$687(this, obj);
            case 688:
                return invoke$688(this, obj);
            case 689:
                return invoke$689(this, obj);
            case 690:
                return invoke$690(this, obj);
            case 691:
                return invoke$691(this, obj);
            case 692:
                return invoke$692(this, obj);
            case 693:
                return invoke$693(this, obj);
            case 694:
                return invoke$694(this, obj);
            case 695:
                return invoke$695(this, obj);
            case 696:
                return invoke$696(this, obj);
            case 697:
                return invoke$697(this, obj);
            case 698:
                return invoke$698(this, obj);
            case 699:
                return invoke$699(this, obj);
            case 700:
                return invoke$700(this, obj);
            case 701:
                return invoke$701(this, obj);
            case 702:
                return invoke$702(this, obj);
            case 703:
                return invoke$703(this, obj);
            case 704:
                return invoke$704(this, obj);
            case 705:
                return invoke$705(this, obj);
            case 706:
                return invoke$706(this, obj);
            case 707:
                return invoke$707(this, obj);
            case 708:
                return invoke$708(this, obj);
            case 709:
                return invoke$709(this, obj);
            case 710:
                return invoke$710(this, obj);
            case 711:
                return invoke$711(this, obj);
            case 712:
                return invoke$712(this, obj);
            case 713:
                return invoke$713(this, obj);
            case 714:
                return invoke$714(this, obj);
            case 715:
                return invoke$715(this, obj);
            case 716:
                return invoke$716(this, obj);
            case 717:
                return invoke$717(this, obj);
            case 718:
                return invoke$718(this, obj);
            case 719:
                return invoke$719(this, obj);
            case OpenOptimizeTakePhotoMaxW.OPTION_W /* 720 */:
                return invoke$720(this, obj);
            case 721:
                return invoke$721(this, obj);
            case 722:
                return invoke$722(this, obj);
            case 723:
                return invoke$723(this, obj);
            case 724:
                return invoke$724(this, obj);
            case 725:
                return invoke$725(this, obj);
            case 726:
                return invoke$726(this, obj);
            case 727:
                return invoke$727(this, obj);
            case 728:
                return invoke$728(this, obj);
            case 729:
                return invoke$729(this, obj);
            case 730:
                return invoke$730(this, obj);
            case 731:
                return invoke$731(this, obj);
            case 732:
                return invoke$732(this, obj);
            case 733:
                return invoke$733(this, obj);
            case 734:
                return invoke$734(this, obj);
            case 735:
                return invoke$735(this, obj);
            case 736:
                return invoke$736(this, obj);
            case 737:
                return invoke$737(this, obj);
            case 738:
                return invoke$738(this, obj);
            case 739:
                return invoke$739(this, obj);
            case 740:
                return invoke$740(this, obj);
            case 741:
                return invoke$741(this, obj);
            case 742:
                return invoke$742(this, obj);
            case 743:
                return invoke$743(this, obj);
            case 744:
                return invoke$744(this, obj);
            case 745:
                return invoke$745(this, obj);
            case 746:
                return invoke$746(this, obj);
            case 747:
                return invoke$747(this, obj);
            case 748:
                return invoke$748(this, obj);
            case 749:
                return invoke$749(this, obj);
            case 750:
                return invoke$750(this, obj);
            case 751:
                return invoke$751(this, obj);
            case 752:
                return invoke$752(this, obj);
            case 753:
                return invoke$753(this, obj);
            case 754:
                return invoke$754(this, obj);
            case 755:
                return invoke$755(this, obj);
            case 756:
                return invoke$756(this, obj);
            case 757:
                return invoke$757(this, obj);
            case 758:
                return invoke$758(this, obj);
            case 759:
                return invoke$759(this, obj);
            case 760:
                return invoke$760(this, obj);
            case 761:
                return invoke$761(this, obj);
            case 762:
                return invoke$762(this, obj);
            case 763:
                return invoke$763(this, obj);
            case 764:
                return invoke$764(this, obj);
            case 765:
                return invoke$765(this, obj);
            case 766:
                return invoke$766(this, obj);
            case 767:
                return invoke$767(this, obj);
            case CameraPositionConfigMaxFrameSize.DEFAULT /* 768 */:
                return invoke$768(this, obj);
            case 769:
                return invoke$769(this, obj);
            case 770:
                return invoke$770(this, obj);
            case 771:
                return invoke$771(this, obj);
            case 772:
                return invoke$772(this, obj);
            case 773:
                return invoke$773(this, obj);
            case 774:
                return invoke$774(this, obj);
            case 775:
                return invoke$775(this, obj);
            case 776:
                return invoke$776(this, obj);
            case 777:
                return invoke$777(this, obj);
            case 778:
                return invoke$778(this, obj);
            case 779:
                return invoke$779(this, obj);
            case 780:
                return invoke$780(this, obj);
            case 781:
                return invoke$781(this, obj);
            case 782:
                return invoke$782(this, obj);
            case 783:
                return invoke$783(this, obj);
            case 784:
                return invoke$784(this, obj);
            case 785:
                return invoke$785(this, obj);
            case 786:
                return invoke$786(this, obj);
            case 787:
                return invoke$787(this, obj);
            case 788:
                return invoke$788(this, obj);
            case 789:
                return invoke$789(this, obj);
            case 790:
                return invoke$790(this, obj);
            case 791:
                return invoke$791(this, obj);
            case 792:
                return invoke$792(this, obj);
            case 793:
                return invoke$793(this, obj);
            case 794:
                return invoke$794(this, obj);
            case 795:
                return invoke$795(this, obj);
            case 796:
                return invoke$796(this, obj);
            case 797:
                return invoke$797(this, obj);
            case 798:
                return invoke$798(this, obj);
            case 799:
                return invoke$799(this, obj);
            case 800:
                return invoke$800(this, obj);
            case 801:
                return invoke$801(this, obj);
            case 802:
                return invoke$802(this, obj);
            case 803:
                return invoke$803(this, obj);
            case 804:
                return invoke$804(this, obj);
            case 805:
                return invoke$805(this, obj);
            case 806:
                return invoke$806(this, obj);
            case 807:
                return invoke$807(this, obj);
            case 808:
                return invoke$808(this, obj);
            case 809:
                return invoke$809(this, obj);
            case 810:
                return invoke$810(this, obj);
            case 811:
                return invoke$811(this, obj);
            case 812:
                return invoke$812(this, obj);
            case 813:
                return invoke$813(this, obj);
            case 814:
                return invoke$814(this, obj);
            case 815:
                return invoke$815(this, obj);
            case 816:
                return invoke$816(this, obj);
            case 817:
                return invoke$817(this, obj);
            case 818:
                return invoke$818(this, obj);
            case 819:
                return invoke$819(this, obj);
            case 820:
                return invoke$820(this, obj);
            case 821:
                return invoke$821(this, obj);
            case 822:
                return invoke$822(this, obj);
            case 823:
                return invoke$823(this, obj);
            case 824:
                return invoke$824(this, obj);
            case 825:
                return invoke$825(this, obj);
            case 826:
                return invoke$826(this, obj);
            case 827:
                return invoke$827(this, obj);
            case 828:
                return invoke$828(this, obj);
            case 829:
                return invoke$829(this, obj);
            case 830:
                return invoke$830(this, obj);
            case 831:
                return invoke$831(this, obj);
            case 832:
                return invoke$832(this, obj);
            case 833:
                return invoke$833(this, obj);
            case 834:
                return invoke$834(this, obj);
            case 835:
                return invoke$835(this, obj);
            case 836:
                return invoke$836(this, obj);
            case 837:
                return invoke$837(this, obj);
            case 838:
                return invoke$838(this, obj);
            case 839:
                return invoke$839(this, obj);
            case 840:
                return invoke$840(this, obj);
            case 841:
                return invoke$841(this, obj);
            case 842:
                return invoke$842(this, obj);
            case 843:
                return invoke$843(this, obj);
            case 844:
                return invoke$844(this, obj);
            case 845:
                return invoke$845(this, obj);
            case 846:
                return invoke$846(this, obj);
            case 847:
                return invoke$847(this, obj);
            case 848:
                return invoke$848(this, obj);
            case 849:
                return invoke$849(this, obj);
            case 850:
                return invoke$850(this, obj);
            case 851:
                return invoke$851(this, obj);
            case 852:
                return invoke$852(this, obj);
            case 853:
                return invoke$853(this, obj);
            case 854:
                return invoke$854(this, obj);
            case 855:
                return invoke$855(this, obj);
            case 856:
                return invoke$856(this, obj);
            case 857:
                return invoke$857(this, obj);
            case 858:
                return invoke$858(this, obj);
            case 859:
                return invoke$859(this, obj);
            case 860:
                return invoke$860(this, obj);
            case 861:
                return invoke$861(this, obj);
            case 862:
                return invoke$862(this, obj);
            case 863:
                return invoke$863(this, obj);
            case 864:
                return invoke$864(this, obj);
            case 865:
                return invoke$865(this, obj);
            case 866:
                return invoke$866(this, obj);
            case 867:
                return invoke$867(this, obj);
            case 868:
                return invoke$868(this, obj);
            case 869:
                return invoke$869(this, obj);
            case 870:
                return invoke$870(this, obj);
            case 871:
                return invoke$871(this, obj);
            case 872:
                return invoke$872(this, obj);
            case 873:
                return invoke$873(this, obj);
            case 874:
                return invoke$874(this, obj);
            case 875:
                return invoke$875(this, obj);
            case 876:
                return invoke$876(this, obj);
            case 877:
                return invoke$877(this, obj);
            case 878:
                return invoke$878(this, obj);
            case 879:
                return invoke$879(this, obj);
            case 880:
                return invoke$880(this, obj);
            case 881:
                return invoke$881(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE /* 882 */:
                return invoke$882(this, obj);
            case 883:
                return invoke$883(this, obj);
            case 884:
                return invoke$884(this, obj);
            case 885:
                return invoke$885(this, obj);
            case 886:
                return invoke$886(this, obj);
            case 887:
                return invoke$887(this, obj);
            case 888:
                return invoke$888(this, obj);
            case 889:
                return invoke$889(this, obj);
            case 890:
                return invoke$890(this, obj);
            case 891:
                return invoke$891(this, obj);
            case 892:
                return invoke$892(this, obj);
            case 893:
                return invoke$893(this, obj);
            case 894:
                return invoke$894(this, obj);
            case 895:
                return invoke$895(this, obj);
            case 896:
                return invoke$896(this, obj);
            case 897:
                return invoke$897(this, obj);
            case 898:
                return invoke$898(this, obj);
            case 899:
                return invoke$899(this, obj);
            case 900:
                return invoke$900(this, obj);
            case 901:
                return invoke$901(this, obj);
            case 902:
                return invoke$902(this, obj);
            case 903:
                return invoke$903(this, obj);
            case 904:
                return invoke$904(this, obj);
            case 905:
                return invoke$905(this, obj);
            case 906:
                return invoke$906(this, obj);
            case 907:
                return invoke$907(this, obj);
            case 908:
                return invoke$908(this, obj);
            case 909:
                return invoke$909(this, obj);
            case 910:
                return invoke$910(this, obj);
            case 911:
                return invoke$911(this, obj);
            case 912:
                return invoke$912(this, obj);
            case 913:
                return invoke$913(this, obj);
            case 914:
                return invoke$914(this, obj);
            case 915:
                return invoke$915(this, obj);
            case 916:
                return invoke$916(this, obj);
            case 917:
                return invoke$917(this, obj);
            case 918:
                return invoke$918(this, obj);
            case 919:
                return invoke$919(this, obj);
            case 920:
                return invoke$920(this, obj);
            case 921:
                return invoke$921(this, obj);
            case 922:
                return invoke$922(this, obj);
            case 923:
                return invoke$923(this, obj);
            case 924:
                return invoke$924(this, obj);
            case 925:
                return invoke$925(this, obj);
            case 926:
                return invoke$926(this, obj);
            case 927:
                return invoke$927(this, obj);
            case 928:
                return invoke$928(this, obj);
            case 929:
                return invoke$929(this, obj);
            case 930:
                return invoke$930(this, obj);
            case 931:
                return invoke$931(this, obj);
            case 932:
                return invoke$932(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS365S0000000_12(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) throws Throwable {
        throw ((Throwable) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        return execute;
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return "订阅卡主标题";
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return "main title";
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return "sub title";
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IMEcommerceGiftManager.LIZ = (String) obj;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        System.currentTimeMillis();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$669(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$686(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$689(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$690(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$697(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$698(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$699(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$704(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$705(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$706(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$743(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$783(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$798(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$808(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$815(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$870(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$873(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$874(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$884(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$885(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$886(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$887(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$891(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$892(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$914(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return "city_card_result_page";
    }

    public static /* bridge */ /* synthetic */ Object invoke$918(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$919(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$921(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$922(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$930(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PageEditorDSL editor = (PageEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        DeletedConvBean it = (DeletedConvBean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FOLLOW_ANIMATION followAnimation = (FOLLOW_ANIMATION) obj;
        Intrinsics.checkNotNullParameter(followAnimation, "followAnimation");
        return FOLLOW_ANIMATION.END;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FOLLOW_ANIMATION followAnimation = (FOLLOW_ANIMATION) obj;
        Intrinsics.checkNotNullParameter(followAnimation, "followAnimation");
        return FOLLOW_ANIMATION.FOLLOWING;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(!((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(!((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setAuto(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setImageTemplateSticker(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AccountMultiUserComponent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AccountOtherLoginSectionView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AccountOtherLoginSectionView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AccountPhoneSmsViewV2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AccountOtherLoginSectionView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AccountQrCodeComponent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AccountOtherLoginSectionView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AccountQrCodeComponent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AccountSmsPasswordTabComponent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AccountOtherLoginSectionView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AccountRootComponent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AccountRootComponent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status_code", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        MediaModel it = (MediaModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C531500Km9(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C534440Kqt(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C530760Kkx(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C530750Kkw(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C534420Kqr(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        final ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new AbstractC1506330pC0(providerFactory) { // from class: X.0Ky2
            public final String a;
            public final String b;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            public final JSONObject LIZIZ(int i) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", i);
                return jSONObject;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "handleSharedKv";
                this.b = "live_share_js_kv_methods";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                try {
                    iReturn.onSuccess(LIZJ(getContext(), params));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.fra1.liv510", "h", "java/lang/Exception", ProfileManager.VERSION);
                    iReturn.onFailed(-1, e.getMessage());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            public final JSONObject LIZJ(Context context, JSONObject params) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                String strOptString = params.optString("key");
                if (context != null && strOptString != null && strOptString.length() != 0) {
                    int iOptInt = params.optInt("action");
                    if (iOptInt != 1) {
                        if (iOptInt != 2) {
                            if (iOptInt != 3) {
                                return LIZIZ(0);
                            }
                            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, this.b, 0).edit();
                            Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
                            editorEdit.remove(strOptString).commit();
                            return LIZIZ(1);
                        }
                        JSONObject jSONObjectLIZIZ = LIZIZ(1);
                        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, this.b, 0);
                        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
                        jSONObjectLIZIZ.put("value", sharedPreferences.getString(strOptString, ""));
                        return jSONObjectLIZIZ;
                    }
                    String strOptString2 = params.optString("value");
                    SharedPreferences.Editor editorEdit2 = KevaSpAopHook.getSharedPreferences(context, this.b, 0).edit();
                    Intrinsics.checkNotNullExpressionValue(editorEdit2, "edit(...)");
                    editorEdit2.putString(strOptString, strOptString2).commit();
                    return LIZIZ(1);
                }
                return LIZIZ(0);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CampaignLogger.INSTANCE.i("CrossDiversionDeeplinkRouter", ((Throwable) obj).toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PublishSettingDsl publishSetting = (PublishSettingDsl) obj;
        Intrinsics.checkNotNullParameter(publishSetting, "$this$publishSetting");
        publishSetting.setDisableSaveLocal(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setAuto(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EditorFeature editorFeature = (EditorFeature) obj;
        Intrinsics.checkNotNullParameter(editorFeature, "$this$editorFeature");
        editorFeature.setAutoDisplayEditorPreview(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PermissionDsl permission = (PermissionDsl) obj;
        Intrinsics.checkNotNullParameter(permission, "$this$permission");
        permission.setType(PermissionType.Public);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowPublishDSL publish = (FlowPublishDSL) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        publish.setEnableDraft(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(FileUtils.LIZJ((String) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Bundle bundle = (Bundle) obj;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putBoolean("key_photo_select_show_gif", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        DownloadInfo it = (DownloadInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTargetFilePath();
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Mob mob = (Mob) obj;
        Intrinsics.checkNotNullParameter(mob, "$this$mob");
        mob.setShootEnterFrom("shopping_comment");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Music music = (Music) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setAuto(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Music music = (Music) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setAuto(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.fromIterable(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        C527540Kfl it = (C527540Kfl) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        C527550Kfm it = (C527550Kfm) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        RemoteResource it = (RemoteResource) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setVoiceVolumeDisable(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("editor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        C1G59.LIZJ(C0LCK.LIZIZ, "parseSchema is done");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.fromIterable(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Effect b = (Effect) obj;
        Intrinsics.checkNotNullParameter(b, "b");
        return b.getId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        TextView it = (TextView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C559630LqQ.LJI(th, false, false, 12);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.fromIterable(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C559630LqQ.LJI(th, false, false, 12);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C559630LqQ.LJI(th, false, true, 4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.fromIterable(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C559630LqQ.LJI(th, false, false, 14);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C559630LqQ.LJI(th, false, false, 14);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.LIZLLL("AIFeedBack", "replyFeedPopup failed", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.fromIterable(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IMLog.i("report chatTheme info success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        IMLog.LIZJ(message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.just(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.fromIterable(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IMLog2.LJIIJ(IMModuleTag.FORMAT, "get state fail", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IMLog2.LJIIJ(IMModuleTag.FORMAT, "update state fail", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IMLog.LIZJ(String.valueOf((C1835810xlQ) obj));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C559630LqQ.LJI(th, false, false, 14);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C559630LqQ.LJI(th, false, false, 14);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Conversation conversation = (Conversation) obj;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Conversation it = (Conversation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IMLog.LIZJ(String.valueOf((C1835810xlQ) obj));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C559630LqQ.LJI(th, false, false, 12);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        error.getMessage();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C559630LqQ.LJI(th, false, false, 12);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable t2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        C559630LqQ.LJI(t2, false, false, 12);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "getSeeOnceDetail success", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IMLog.i("net success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Message it = (Message) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isRecalled());
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Message it = (Message) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(CommonExtKt.LJIJ(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C559630LqQ.LJI(th, false, false, 12);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Conversation conversation = (Conversation) obj;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ALogger.e("ImagePickViewModel", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(!((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Conversation conversation = (Conversation) obj;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Conversation conversation = (Conversation) obj;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "BizStickTopCommonAbility_fetchAllBizCellInfoStatus failed", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Conversation conversation = (Conversation) obj;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Conversation it = (Conversation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C559630LqQ.LJI(th, false, false, 12);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.fromIterable(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ResultData it = (ResultData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ProfileNaviServiceHelper.LJIIIZ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ResultData data = (ResultData) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        ProfileNaviServiceHelper.LJIIIZ(data);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ResultData it = (ResultData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ProfileNaviServiceHelper.LJIIIZ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ResultData it = (ResultData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ProfileNaviServiceHelper.LJIIIZ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ResultData it = (ResultData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ProfileNaviServiceHelper.LJIIIZ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ResultData it = (ResultData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ProfileNaviServiceHelper.LJIIIZ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ResultData it = (ResultData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ProfileNaviServiceHelper.LJIIIZ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ResultData it = (ResultData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ProfileNaviServiceHelper.LJIIIZ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("aweme_avatar");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        boolean z;
        if (((Number) obj).intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        boolean z;
        if (((Number) obj).intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.fromIterable(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.fromIterable(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.fromIterable(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.fromIterable(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Music music = (Music) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setAuto(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        InteractInfo interactInfo = (InteractInfo) obj;
        Intrinsics.checkNotNullParameter(interactInfo, "$this$interactInfo");
        interactInfo.setEnable(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        DialogFragment it = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Intrinsics.checkNotNullParameter((EventMapBuilder) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IMLog.LIZJ("observeMsgTabClick");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable th = (Throwable) obj;
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        Intrinsics.checkNotNull(th);
        IMLog2.LJFF(iMModuleTag, th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.fromIterable(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.fromIterable(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null) {
            CrashlyticsWrapper.log(baseResponse.toString());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null) {
            CrashlyticsWrapper.log(baseResponse.toString());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null) {
            CrashlyticsWrapper.log(baseResponse.toString());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null) {
            CrashlyticsWrapper.log(baseResponse.toString());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ALog.i("ChooseMediaHelper", "success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable e = (Throwable) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ALog.i("ChooseMediaHelper", "success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable e = (Throwable) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.fromIterable(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("album");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EditComposerDsl editor = (EditComposerDsl) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.fromIterable(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.fromIterable(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        VideoToken videoToken = (VideoToken) obj;
        Intrinsics.checkNotNullParameter(videoToken, "videoToken");
        CommentUploadUtils.LIZIZ = videoToken;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        C0SDQ it = (C0SDQ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        C0SDQ it = (C0SDQ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        C0SDQ it = (C0SDQ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.fromIterable(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Bundle it = (Bundle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String id = it.getId();
        if (id == null) {
            return "";
        }
        return id;
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String id = it.getId();
        if (id == null) {
            return "";
        }
        return id;
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String id = ((FeedStructModel) obj).getId();
        if (id == null) {
            return "";
        }
        return id;
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String id = ((FeedStructModel) obj).getId();
        if (id == null) {
            return "";
        }
        return id;
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.fromIterable(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$657(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$660(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setAuto(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$665(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setAuto(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$667(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowPublishDSL publish = (FlowPublishDSL) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        publish.setEnableDraft(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$674(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Intent it = (Intent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$675(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EditComposerDsl editor = (EditComposerDsl) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$676(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$677(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        AwemeDraft it = (AwemeDraft) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$678(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PageEditorDSL editor = (PageEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        IMEditUtils.LIZ(editor, true, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$680(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowEditorDSL editor = (FlowEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        IMEditUtils.LIZ.LIZIZ(editor);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$682(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        if (((Throwable) obj) instanceof CancellationException) {
            C2251331CxM.LIZIZ("延迟上报取消成功2");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$683(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("is_after_offsite_share", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$684(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("is_after_offsite_share", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$687(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ImageEditBean it = (ImageEditBean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getFilterInfo().getFilterId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$688(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$695(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$696(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Disposable it = (Disposable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$701(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Music music = (Music) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setAuto(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$703(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$707(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        AwemeDraft it = (AwemeDraft) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$709(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$710(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$712(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("editor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$713(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("publish");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$714(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("publish");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$715(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("publish");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$716(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("aigc_album");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$717(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("aigc_album");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$718(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("album");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$719(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("album");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$720(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("album");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$721(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("album");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$722(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("album");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$723(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("album");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$724(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$725(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$726(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$727(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$728(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$729(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("editor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$730(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("editor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$731(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("editor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$732(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("editor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$733(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("publish");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$734(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0L9D.LIZJ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$735(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        VideoPublishEditModel it = (VideoPublishEditModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return 1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$736(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$737(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setStrategy(MusicConfigStrategy.NoneMusic);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$742(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Intent it = (Intent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return 1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$744(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$745(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        DataConfigDSL dataConfig = (DataConfigDSL) obj;
        Intrinsics.checkNotNullParameter(dataConfig, "$this$dataConfig");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$746(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$747(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$748(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$749(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$753(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowCameraDSL camera = (FlowCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$760(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$761(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EditComposerDsl editor = (EditComposerDsl) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$762(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$772(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$775(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BasicInfoDsl basic = (BasicInfoDsl) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$778(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BizData bizData = (BizData) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$780(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setStrategy(MusicConfigStrategy.Hot);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$781(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$788(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$790(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$791(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$799(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$801(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$809(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$810(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null) {
            CrashlyticsWrapper.log(baseResponse.toString());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$813(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("album");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$814(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("album");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$817(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), "出现异常,请稍后重试");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$819(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), "出现异常,请稍后重试");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$825(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$826(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$827(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$828(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setAuto(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$829(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowEditorDSL editor = (FlowEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        IMEditUtils.LIZ.LIZIZ(editor);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Context context = (Context) obj;
        if (context instanceof FragmentActivity) {
            return (FragmentActivity) context;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$845(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowEditorDSL editor = (FlowEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        IMEditUtils.LIZ.LIZIZ(editor);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$846(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$852(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Permission permission = (Permission) obj;
        Intrinsics.checkNotNullParameter(permission, "$this$permission");
        permission.setType(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$855(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Bundle bundle = (Bundle) obj;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putBoolean("key_photo_select_show_gif", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$864(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C545480LKt(null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$866(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Gesture gesture = (Gesture) obj;
        Intrinsics.checkNotNullParameter(gesture, "$this$gesture");
        gesture.setRotatable(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$867(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$868(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage("camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$869(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        InfiniPackData it = (InfiniPackData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getOriginDataList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$875(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$876(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$877(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$878(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CreationData creationData = (CreationData) obj;
        Intrinsics.checkNotNull(creationData);
        FeedShareDynamicLayoutBizKt.LIZ(creationData);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$879(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CreationData creationData = (CreationData) obj;
        Intrinsics.checkNotNull(creationData);
        FeedShareDynamicLayoutBizKt.LIZ(creationData);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$880(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$882(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BaseShortVideoContext it = (BaseShortVideoContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$883(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        HDRComposer hdr = (HDRComposer) obj;
        Intrinsics.checkNotNullParameter(hdr, "$this$hdr");
        hdr.setEnable(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$893(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$897(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$904(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$908(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Map.Entry it = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (C0T6G) it.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$910(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        return execute.abilityService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$911(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        return execute.abilityService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$912(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        return execute.abilityService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$913(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        return execute.abilityService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$917(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$920(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Bundle it = (Bundle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$925(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("caocao");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$926(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("caocao");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$927(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$928(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$929(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        return Boolean.valueOf(((File) obj).isFile());
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PageEditorDSL editor = (PageEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.feature(AFLambdaS396S0000000_38.get$arr$(4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.editor(get$arr$(0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(AFLambdaS396S0000000_38.get$arr$(32));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "avatar_post_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        C1745020vOz.LJIIIIZZ(PlatformAbility.LIZIZ.getApplication().getApplicationContext(), "网络错误，请稍后重试", 0, 12);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowEditorDSL editor = (FlowEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService().getEditFlowConfig(editor);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setActionTag("AIGCUgcFusionPageCameraFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowCameraDSL camera = (FlowCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.next(get$arr$(135));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.camera(get$arr$(136));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(true);
        landingStrategy.setToastTypeAfterPublish(ToastTypeAfterPublish.DisableSnackbar);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(AFLambdaS396S0000000_38.get$arr$(84));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL init = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(init, "$this$init");
        init.setEnable(Boolean.TRUE);
        init.setActionTag("AlbumEmptyInitFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setUiTag("SingleSelectCleanModeFlowControlUIAlbum");
        next.setActionTag("SingleFileFlowControlNextService");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowAlbumDSL album = (FlowAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.init(get$arr$(143));
        album.next(get$arr$(144));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.setPublishNoLandingStack(null);
        flowConfig.album(get$arr$(145));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setActionTag("ImageSearchRecordPhotoFlowConfig");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        publish.landingStrategy(get$arr$(14));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowCameraDSL camera = (FlowCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.next(get$arr$(149));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setUiTag("AlbumFileFlowControlUIAlbum");
        next.setActionTag("ImageSearchFileFlowControlNextService");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowAlbumDSL album = (FlowAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.next(get$arr$(151));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String str;
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZLLL()) {
            str = "POIAlbumCameraFlowConfig";
        } else {
            str = "RecordPhotoVideoFlowConfig";
        }
        next.setActionTag(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowCameraDSL camera = (FlowCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.next(get$arr$(153));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.camera(get$arr$(154));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1<? super Pair<Integer, String>, Unit> function1 = RedPacketActivity.f8665m;
        if (function1 != null) {
            function1.invoke(new Pair(it.getFirst(), it.getSecond()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        CrashlyticsWrapper.log("gongcong", message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        CrashlyticsWrapper.log("gongcong", message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get rows error");
        sb.append(((Throwable) obj).getStackTrace());
        ALog.e("MomentColorRingStatusManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observe color ring error");
        sb.append(((Throwable) obj).getStackTrace());
        ALog.e("MomentColorRingStatusManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publish observePublishFail error");
        sb.append(((Throwable) obj).getStackTrace());
        ALog.e("MomentColorRingStatusManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observePublishFake: ");
        sb.append((Throwable) obj);
        ALog.w("MomentColorRingStatusManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publish finish error");
        sb.append(((Throwable) obj).getStackTrace());
        ALog.e("MomentColorRingStatusManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("query remote error");
        sb.append(((Throwable) obj).getStackTrace());
        ALog.e("MomentColorRingStatusManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        DualCameraDsl dualCamera = (DualCameraDsl) obj;
        Intrinsics.checkNotNullParameter(dualCamera, "$this$dualCamera");
        dualCamera.setDualCamera(false);
        dualCamera.setNowPostType(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        GestureSupport gesture = (GestureSupport) obj;
        Intrinsics.checkNotNullParameter(gesture, "$this$gesture");
        gesture.setPan(false);
        gesture.setPinch(false);
        gesture.setRotate(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observePublishFail: ");
        sb.append((Throwable) obj);
        ALog.w("MomentListFragment", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        GlobalStickersConfigDSL globalStickers = (GlobalStickersConfigDSL) obj;
        Intrinsics.checkNotNullParameter(globalStickers, "$this$globalStickers");
        globalStickers.quickFlashSticker(get$arr$(186));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ComposerFeatureDSL composerFeature = (ComposerFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(composerFeature, "$this$composerFeature");
        composerFeature.editorFeature(get$arr$(189));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PublishCallbackDsl publishCallback = (PublishCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(publishCallback, "$this$publishCallback");
        publishCallback.onFinishAction(AFLambdaS425S0000000_12.get$arr$(7));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observePublishFail: ");
        sb.append((Throwable) obj);
        ALog.w("MomentBottomSnackBarComponent", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observePublishFail: ");
        sb.append((Throwable) obj);
        ALog.w("MomentPtrBottomBarAnim", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observePublishFail: ");
        sb.append((Throwable) obj);
        ALog.w("MomentPageNotesComponent", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.cameraCallback(get$arr$(197));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String localizedMessage = ((Throwable) obj).getLocalizedMessage();
        Intrinsics.checkNotNullExpressionValue(localizedMessage, "getLocalizedMessage(...)");
        IMLog.LIZJ(localizedMessage);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BasicInfoDsl basic = (BasicInfoDsl) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.setCreationId(C500380Jd3.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setAsyncLoad(false);
        music.setAuto(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setBtnText("完成");
        next.setActionTag("comment_camera_edit_flow");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowEditorDSL editor = (FlowEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.next(get$arr$(203));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.FALSE);
        next.setActionTag("RecordPhotoFlowConfig");
        next.setUiTag("comment_camera_ui_tag");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL back = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(back, "$this$back");
        back.setEnable(Boolean.TRUE);
        back.setActionTag("RecordBackFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowCameraDSL camera = (FlowCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.next(get$arr$(205));
        camera.back(get$arr$(206));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL init = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(init, "$this$init");
        init.setEnable(Boolean.TRUE);
        init.setActionTag("cmt_pic_flow_control_init_service");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowAlbumDSL album = (FlowAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.init(get$arr$(208));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL init = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(init, "$this$init");
        init.setEnable(Boolean.TRUE);
        init.setActionTag("cmt_pic_flow_control_init_service");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setStrategy(MusicConfigStrategy.NoneMusic);
        music.setAuto(false);
        music.setMusicId(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("image_preview");
        bizData.setEnterFrom("comment_preview");
        bizData.setCreationId(C500380Jd3.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.editor(get$arr$(216));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setUiTag("IMAlbumEditFlowControlUIEditor");
        next.setActionTag("CommentPreviewEditFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowEditorDSL editor = (FlowEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.next(get$arr$(218));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        flowConfig.editor(get$arr$(219));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.FALSE);
        next.setActionTag("RecordPhotoFlowConfig");
        next.setUiTag("ec_comment_flow_control_ui_camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL back = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(back, "$this$back");
        back.setEnable(Boolean.TRUE);
        back.setActionTag("RecordBackFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowCameraDSL camera = (FlowCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.next(get$arr$(223));
        camera.back(get$arr$(224));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.uiConfig(AFLambdaS413S0000000_53.get$arr$(261));
        flowConfig.publish(get$arr$(227));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Music music = (Music) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setAuto(true);
        music.setType(MusicType.Commercial);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Music music = (Music) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setAuto(false);
        music.setMute(false);
        music.setStart(Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setUiTag("AdvEditFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowAlbumDSL album = (FlowAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.next(get$arr$(232));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.album(get$arr$(233));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setFlowConfig(CreationDslKt.flowConfig(get$arr$(234)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CheckSensitiveWordResponse it = (CheckSensitiveWordResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MusicCheckDirtyWordResponse musicCheckDirtyWordResponse = new MusicCheckDirtyWordResponse();
        musicCheckDirtyWordResponse.status_code = it.status_code;
        musicCheckDirtyWordResponse.message = it.message;
        musicCheckDirtyWordResponse.LJJLIIIJLLLLLLLZ(it.LJJLIIIJLJLI());
        return musicCheckDirtyWordResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Mob mob = (Mob) obj;
        Intrinsics.checkNotNullParameter(mob, "$this$mob");
        mob.setContentSource("auto_product");
        mob.setShootWay("playlist_auto_product_entrance");
        mob.setEnterFrom("playlist_detail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        AlbumCallbackDsl albumCallback = (AlbumCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(albumCallback, "$this$albumCallback");
        albumCallback.onBundleTransient(get$arr$(243));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.albumCallback(get$arr$(244));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Mob mob = (Mob) obj;
        Intrinsics.checkNotNullParameter(mob, "$this$mob");
        mob.setShootEnterFrom("shopping_product_share");
        mob.setShootWay("product_detail_share");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Music music = (Music) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setAuto(true);
        music.setType(MusicType.Commercial);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Gesture gesture = (Gesture) obj;
        Intrinsics.checkNotNullParameter(gesture, "$this$gesture");
        gesture.setMovable(false);
        gesture.setScalable(false);
        gesture.setRotatable(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.generalPostService().deleteCacheExplicitly();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        ThreadExtensionKt.LIZIZ(new ALambdaS843S0100000_12(execute, 86));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Gesture gesture = (Gesture) obj;
        Intrinsics.checkNotNullParameter(gesture, "$this$gesture");
        gesture.setMovable(false);
        gesture.setScalable(false);
        gesture.setRotatable(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Gesture gesture = (Gesture) obj;
        Intrinsics.checkNotNullParameter(gesture, "$this$gesture");
        gesture.setMovable(false);
        gesture.setScalable(false);
        gesture.setRotatable(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Mob mob = (Mob) obj;
        Intrinsics.checkNotNullParameter(mob, "$this$mob");
        mob.setEnterFrom("personal_homepage");
        mob.setContentType("avatar_change");
        mob.setShootWay("bio_register");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        return Boolean.valueOf(execute.configService().avsettingsConfig().showMvThemeRecordMode());
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        File it = (File) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(AbstractResourceSaver.LIZJ.contains(it.getName()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeFriendFromCache error, ");
        sb.append(((Throwable) obj).getMessage());
        RelationLog.i("friends_list_log", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadByCache, fail ");
        sb.append(((Throwable) obj).getMessage());
        RelationLog.i("friends_list_log", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PageEditorDSL editor = (PageEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.feature(AFLambdaS396S0000000_38.get$arr$(254));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL init = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(init, "$this$init");
        init.setEnable(Boolean.TRUE);
        init.setActionTag("IMRedPacketDiyEditorInitFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL back = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(back, "$this$back");
        back.setEnable(Boolean.TRUE);
        back.setActionTag("EditorBackWithNoDialogFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL back = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(back, "$this$back");
        back.setEnable(Boolean.TRUE);
        back.setActionTag("RecordBackFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowCameraDSL camera = (FlowCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.back(get$arr$(284));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String loadUrl = (String) obj;
        Intrinsics.checkNotNullParameter(loadUrl, "loadUrl");
        return Observable.create(new AOSubscribeS33S1000000_12(loadUrl, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HamletPublishTask hamletPublishTask = C0KJK.LIZ;
        if (hamletPublishTask != null) {
            hamletPublishTask.setStartModel(new StartModel(it));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.publishCallback(get$arr$(295));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HamletPublishTask hamletPublishTask = C0KJK.LIZIZ;
        if (hamletPublishTask != null) {
            hamletPublishTask.setStartModel(new StartModel(it));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.publishCallback(get$arr$(299));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_MENU;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("replaceDynamicConfigDelay  ");
        sb.append((Throwable) obj);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Job it = (Job) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isActive());
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendHasOpenMessage: success ");
        sb.append((NotifyFriendOpenPushResponse) obj);
        IMLog.i(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        IMModuleTag iMModuleTag = IMModuleTag.AUTH_GUIDE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request return ");
        sb.append(zBooleanValue);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report incentive progress success, ");
        sb.append(((BaseResponse) obj).message);
        IMLog.i(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Message it = (Message) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Pair(C1724820usP.LIZIZ(it), Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Message it = (Message) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Pair(C1724820usP.LIZJ(it), Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_BUBBLE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchDataWithCache fail, error:");
        sb.append((Throwable) obj);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchDataWithCache fail, error:");
        sb.append((Throwable) obj);
        IMLog.e("ChatWallpaperSettingAct", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            IMLog2.LIZJ(IMModuleTag.IM_ELF_EMOJI, "notice jump2elfemoji failed");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchDataWithCache fail, error:");
        sb.append((Throwable) obj);
        IMLog.e("ChatWallpaperSettingAct", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSync  sever error,throwable=");
        sb.append((Throwable) obj);
        IMLog.e("ChatWallpaperSettingAct", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchDataWithCache fail, error:");
        sb.append((Throwable) obj);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSync  sever error,throwable=");
        sb.append((Throwable) obj);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj;
        if (c1835810xlQ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("open chat fail error=");
            sb.append(c1835810xlQ);
            IMLog.LIZJ(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable exc = (Throwable) obj;
        if (exc == null) {
            exc = new Exception("query null");
        }
        IMLog.e("queryRelationDataAsync load fail", exc);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.cameraCallback(get$arr$(389));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BasicInfoDsl basic = (BasicInfoDsl) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.setCreationId(UUID.randomUUID().toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EditComposerDsl editor = (EditComposerDsl) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.basic(get$arr$(391));
        editor.uiConfig(AFLambdaS413S0000000_53.get$arr$(297));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable th = (Throwable) obj;
        Lazy lazy = IMOnceViewMsgHelper.LIZ;
        Intrinsics.checkNotNull(th);
        IMLog.LIZLLL("IMOnceViewMsgHelper", "uploadErrorMarkRead", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PFPGroupCardRequestHandler t  = ");
        sb.append(Log.getStackTraceString((Throwable) obj));
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Message it = (Message) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isSelf());
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj;
        if (c1835810xlQ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("gotoGroupChatPage fail: ");
            sb.append(c1835810xlQ.LIZ);
            IMLog.LIZJ(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("SubscriptionBoxSessionInteract_deleteBox", true);
        C1859830yOA.LJIIIIZZ().getClass();
        C1859830yOA.LJFF("subscription_message", traceLog);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        SessionListState setState = (SessionListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return SessionListState.LIZ(setState, null, null, null, false, null, null, null, null, 159);
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        SessionListState setState = (SessionListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return SessionListState.LIZ(setState, null, SessionListState.LoadMoreStatus.HIDE, null, false, null, null, null, null, 221);
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("SubscriptionMessageManager_deleteBox", true);
        C1859830yOA.LJIIIIZZ().getClass();
        C1859830yOA.LJFF("subscription_message", traceLog);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inner push open chat fail error=");
        sb.append((C1835810xlQ) obj);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inner push open chat fail error=");
        sb.append((C1835810xlQ) obj);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("is_after_offsite_share", ProfileManager.VERSION);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upsertSettingsExt error ");
        sb.append((Throwable) obj);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IMModuleTag iMModuleTag = IMModuleTag.AUTH_GUIDE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPsortResult ");
        sb.append(((BaseResponse) obj).status_code);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IMModuleTag iMModuleTag = IMModuleTag.AUTH_GUIDE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPsortResult ");
        sb.append(((Throwable) obj).getMessage());
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IExternalService it = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.initService().init(7, ApplicationHolder.getApplication());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNext result size = ");
        sb.append(((List) obj).size());
        C1783520wP5.LIZ("CloneXServiceBridgeImpl", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.recordWatchService().onPreloadClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.recordWatchService().onPreloadClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        QModel it = (QModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ContextCompat.getDrawable(AppContextManager.INSTANCE.getApplicationContext(), R.drawable.__res_0x7f0842b3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        QModel it = (QModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ContextCompat.getDrawable(AppContextManager.INSTANCE.getApplicationContext(), R.drawable.__res_0x7f081392);
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("listen_video_follow_shoot");
        bizData.setEnterFrom("listen_video_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setAuto(false);
        music.setStrategy(MusicConfigStrategy.NoneMusic);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(true);
        landingStrategy.setToastTypeAfterPublish(ToastTypeAfterPublish.DisableSnackbar);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL back = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(back, "$this$back");
        back.setEnable(Boolean.TRUE);
        back.setActionTag("LiveEditorBackWithNoDialogFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowEditorDSL editor = (FlowEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.back(get$arr$(479));
        editor.next(get$arr$(480));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.editor(get$arr$(481));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("update_status", zBooleanValue ? 1 : 0);
        jSONObject.put("enter_from", C688270QsQ.LIZ);
        C1002310c54.LIZLLL("poi_comment_shoot_transfer_edit_status", jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.setPublishCallback(new PublishCallback() { // from class: com.ss.android.ugc.aweme.memories.MemoriesComposerBridgeService$callback$1$1
            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public String getTag() {
                return "MemoriesComposerBridgeService";
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onProgress(int i, PublishModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onNoClickProgress(int i, PublishModel publishModel) {
                PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdateV2(String str, float f) {
                PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onFinish(EndResult result, PublishModel model) {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(model, "model");
                PublishCallback.DefaultImpls.onFinish(this, result, model);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdate(String stage, State state, PublishModel model, Object obj2) {
                Intrinsics.checkNotNullParameter(stage, "stage");
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(model, "model");
                PublishCallback.DefaultImpls.onStageUpdate(this, stage, state, model, obj2);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.cloudAlbumService().clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.cloudAlbumService().storeJustUploadSucceedIfNeeded();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "cloud_album");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "cloud_album");
        creativeMobEvent.appendParam("download_method", "click_download_icon");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "cloud_album");
        creativeMobEvent.appendParam("enter_method", "click_dot_button");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "cloud_album");
        creativeMobEvent.appendParam("enter_method", "click_delete_button");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            C0JZ8.LIZIZ().recordDenyPermission();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.memoriesService().localMemoryHelper().setMemoriesEntranceStatus(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PublishConfig publishConfig = (PublishConfig) obj;
        Intrinsics.checkNotNullParameter(publishConfig, "$this$publishConfig");
        publishConfig.anchor(get$arr$(498));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PublishConfig publish = (com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PublishConfig) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        publish.setInfoStickers(CollectionsKt__CollectionsKt.arrayListOf("522832", "522828"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        C761090Tma c761090Tma = C761090Tma.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get annual activity schema:  fail! msg: ");
        sb.append(((Throwable) obj).getMessage());
        c761090Tma.LJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PublishCallbackDsl publishCallback = (PublishCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(publishCallback, "$this$publishCallback");
        publishCallback.onStartAction(get$arr$(512));
        publishCallback.onFinishAction(AFLambdaS425S0000000_12.get$arr$(19));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.FALSE);
        next.setActionTag("RecordPhotoFlowConfig");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL back = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(back, "$this$back");
        back.setEnable(Boolean.TRUE);
        back.setActionTag("RecordBackFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowCameraDSL camera = (FlowCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.next(get$arr$(515));
        camera.back(get$arr$(516));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setUiTag("AlbumFileFlowControlUIAlbum");
        next.setActionTag("IMFlowControlNextService");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowAlbumDSL album = (FlowAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.next(get$arr$(518));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Bundle bundle = (Bundle) obj;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putBoolean("key_photo_select_show_gif", true);
        bundle.putInt("key_max_gif_size", 180);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        AlbumCallbackDsl albumCallback = (AlbumCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(albumCallback, "$this$albumCallback");
        albumCallback.onBundleTransient(get$arr$(521));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.albumCallback(get$arr$(522));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IShortVideoConfig iShortVideoConfigShortVideoConfig = execute.configService().shortVideoConfig();
        return new Pair(iShortVideoConfigShortVideoConfig.cutsameSdkVersion(), iShortVideoConfigShortVideoConfig.cutsameFeatureBits());
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IShortVideoConfig iShortVideoConfigShortVideoConfig = execute.configService().shortVideoConfig();
        return new Pair(iShortVideoConfigShortVideoConfig.cutsameSdkVersion(), iShortVideoConfigShortVideoConfig.cutsameFeatureBits());
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setUiTag("IMAlbumEditFlowControlUIEditor");
        next.setActionTag("JSBEditFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowEditorDSL editor = (FlowEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.next(get$arr$(536));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EventJsonBuilder it = (EventJsonBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addValuePair("click_position", "close");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        C535900KtF.LIZJ("OneActionCheck", "抖开分享存在多次回调，请检查当前分享链路", new Exception());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List result = (List) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        if (!C410370FwG.LIZ(result)) {
            Task.callInBackground(new ACallableS399S0100000_12(result, (List<? extends MediaModel>) 30));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("xground_highlight_setting");
        bizData.setEnterFrom("xground_highlight_setting");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setUiTag("PoiFlowControlUIAlbum");
        next.setActionTag("poiAlbumFlowControlNextService");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowAlbumDSL album = (FlowAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.next(get$arr$(557));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setActionTag("RecordPhotoFlowConfig");
        PhotoFlowNextActionParam photoFlowNextActionParam = new PhotoFlowNextActionParam();
        photoFlowNextActionParam.setCallbackAfterFileSave(true);
        next.setActionParams(photoFlowNextActionParam);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL back = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(back, "$this$back");
        back.setEnable(Boolean.TRUE);
        back.setActionTag("RecordBackFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowCameraDSL camera = (FlowCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.next(get$arr$(559));
        camera.back(get$arr$(560));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        boolean z;
        C520490KMq it = (C520490KMq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ && it.LIZJ == null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("create_poi_media");
        bizData.setEnterFrom("poi");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PageEditorDSL editor = (PageEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.setComponentLoadMode(ComponentLoadMode.INCREASE);
        editor.feature(AFLambdaS396S0000000_38.get$arr$(348));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setUiTag("IMFlowControlUIAlbum");
        next.setActionTag("AlbumFileFlowControlNextService");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowAlbumDSL album = (FlowAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.next(get$arr$(567));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL back = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(back, "$this$back");
        back.setEnable(Boolean.TRUE);
        back.setActionTag("RecordBackFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowCameraDSL camera = (FlowCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.back(get$arr$(569));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setActionTag("EditorCompileAndClosePageFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowEditorDSL editor = (FlowEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.next(get$arr$(571));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL back = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(back, "$this$back");
        back.setEnable(Boolean.TRUE);
        back.setActionTag("POICommentEditorBackWithNoDialogFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        SilentPublishCallbackDsl silentPublishCallback = (SilentPublishCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(silentPublishCallback, "$this$silentPublishCallback");
        silentPublishCallback.onPublish(get$arr$(578));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.localLifeService().clearCommentDirtyDraft();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PageEditorDSL editor = (PageEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.setComponentLoadMode(ComponentLoadMode.INCREASE);
        editor.feature(AFLambdaS396S0000000_38.get$arr$(385));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.editor(get$arr$(581));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL back = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(back, "$this$back");
        back.setEnable(Boolean.TRUE);
        back.setActionTag("POICommentEditorBackWithNoDialogFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowEditorDSL editor = (FlowEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.next(get$arr$(583));
        editor.back(get$arr$(584));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.editor(get$arr$(585));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        AlbumFlowItem it = (AlbumFlowItem) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it);
        sb.append(',');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("update_status", 1);
        creativeMobEvent.appendParam("enter_from", C688270QsQ.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("update_status", 0);
        creativeMobEvent.appendParam("enter_from", C688270QsQ.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) throws Throwable {
        VideoToken auth;
        UploadVideoTokenResponse it = (UploadVideoTokenResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LifeRateUploadVideoConfigStruct videoConfig = it.getVideoConfig();
        if (videoConfig != null && (auth = videoConfig.getAuth()) != null) {
            return auth;
        }
        throw new Throwable("videoConfig is null");
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL back = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(back, "$this$back");
        back.setEnable(Boolean.TRUE);
        back.setActionTag("RecordBackFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowCameraDSL camera = (FlowCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.next(get$arr$(598));
        camera.back(get$arr$(599));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) throws Throwable {
        VideoToken auth;
        UploadVideoTokenResponse it = (UploadVideoTokenResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LifeRateUploadVideoConfigStruct videoConfig = it.getVideoConfig();
        if (videoConfig != null && (auth = videoConfig.getAuth()) != null) {
            return auth;
        }
        throw new Throwable("videoConfig is null");
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("部分可见，权限面板，请求可见人数失败");
        sb.append(((Throwable) obj).getMessage());
        CrashlyticsWrapper.log("PartSeeLog", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("部分可见，权限面板，请求可见人数失败");
        sb.append(((Throwable) obj).getMessage());
        CrashlyticsWrapper.log("PartSeeLog", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BasicInfoDsl basic = (BasicInfoDsl) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.setCreationId(UUID.randomUUID().toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EditCallbackDsl editCallback = (EditCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(editCallback, "$this$editCallback");
        editCallback.onNav(get$arr$(608));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.editCallback(get$arr$(609));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PublishCallbackDsl publishCallback = (PublishCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(publishCallback, "$this$publishCallback");
        publishCallback.setPublishTag("PersonalHomepageEmptyView");
        publishCallback.onProgressAction(new ALambdaS949S0100000_12(new Ref.BooleanRef(), 48));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.publishCallback(get$arr$(615));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IMRecognizeSenseLogger.LJFF("fetch_effect", "before_shoot", it, null, "split", null, null, 104);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IExternalService toolService = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(toolService, "toolService");
        toolService.asyncServiceWithOutPanel("FetchPluginConfigRequest", new SimpleServiceLoadCallback() { // from class: X.0JZA
            @Override // com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback, com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setColumnCount(3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(AFLambdaS382S0000000_24.get$arr$(120));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setUiTag("ImageSearchFlowControlUIAlbum");
        next.setActionTag("ImageSearchFileFlowControlNextService");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowAlbumDSL album = (FlowAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.next(get$arr$(628));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        flowConfig.album(get$arr$(629));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setActionTag("ImageSearchRecordPhotoFlowConfig");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowCameraDSL camera = (FlowCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.next(get$arr$(644));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setUiTag("AlbumFileFlowControlUIAlbum");
        next.setActionTag("ImageSearchFileFlowControlNextService");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowAlbumDSL album = (FlowAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.next(get$arr$(646));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setColumnCount(3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(AFLambdaS382S0000000_24.get$arr$(123));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setUiTag("ImageSearchFlowControlUIAlbum");
        next.setActionTag("ImageSearchFileFlowControlNextService");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$652(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowAlbumDSL album = (FlowAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.next(get$arr$(651));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$653(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        flowConfig.album(get$arr$(652));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$656(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("ai_chat_result_publish");
        bizData.setEnterFrom("ai_chat_result");
        bizData.setShootEnterFrom("ai_chat_result");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$658(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl("");
        resource.setLocal(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$659(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(get$arr$(658));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$661(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        infiniEditor.instance(get$arr$(659));
        infiniEditor.music(get$arr$(660));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$662(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(true);
        landingStrategy.setToastTypeAfterPublish(ToastTypeAfterPublish.DisableSnackbar);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$663(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        publish.landingStrategy(get$arr$(662));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$664(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) throws JSONException {
        ActivityDsl activity = (ActivityDsl) obj;
        Intrinsics.checkNotNullParameter(activity, "$this$activity");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("editable", false);
        activity.setActivityFeedJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$666(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(true);
        landingStrategy.setToastTypeAfterPublish(ToastTypeAfterPublish.DisableSnackbar);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$668(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.publish(get$arr$(667));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$679(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.editor(get$arr$(678));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CoordinatorLayout.LayoutParams layoutParams;
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        CoordinatorLayout.Behavior behavior = null;
        if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
            behavior = layoutParams.getBehavior();
        }
        return Boolean.valueOf(behavior instanceof AppBarLayout.Behavior);
    }

    public static /* bridge */ /* synthetic */ Object invoke$681(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        flowConfig.editor(get$arr$(680));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$685(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        final Function0 it = (Function0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0JbO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                it.invoke();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CoordinatorLayout.LayoutParams layoutParams;
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        CoordinatorLayout.Behavior behavior = null;
        if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
            behavior = layoutParams.getBehavior();
        }
        return Boolean.valueOf(behavior instanceof AppBarLayout.Behavior);
    }

    public static /* bridge */ /* synthetic */ Object invoke$691(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("content_type", "multi_photo");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$692(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        boolean z;
        InfiniPackData it = (InfiniPackData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getMode() == InfiniPackMode.SINGLE_IMAGE) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CoordinatorLayout.LayoutParams layoutParams;
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        CoordinatorLayout.Behavior behavior = null;
        if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
            behavior = layoutParams.getBehavior();
        }
        return Boolean.valueOf(behavior instanceof AppBarLayout.Behavior);
    }

    public static /* bridge */ /* synthetic */ Object invoke$700(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Gesture gesture = (Gesture) obj;
        Intrinsics.checkNotNullParameter(gesture, "$this$gesture");
        gesture.setMovable(true);
        gesture.setScalable(true);
        gesture.setRotatable(true);
        gesture.setFingersForMove(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$702(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        boolean z;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (VEUtils.checkAudioFile(it) == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$711(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.setPublishCallback(new PublishCallback() { // from class: com.ss.android.ugc.aweme.social.ComposerSchemaServiceImpl$callback$1$1
            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public String getTag() {
                return "ComposerSchemaServiceImpl";
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onProgress(int i, PublishModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onNoClickProgress(int i, PublishModel publishModel) {
                PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdateV2(String str, float f) {
                PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onFinish(EndResult result, PublishModel model) {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(model, "model");
                PublishCallback.DefaultImpls.onFinish(this, result, model);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdate(String stage, State state, PublishModel model, Object obj2) {
                Intrinsics.checkNotNullParameter(stage, "stage");
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(model, "model");
                PublishCallback.DefaultImpls.onStageUpdate(this, stage, state, model, obj2);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$738(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        infiniEditor.music(get$arr$(737));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$739(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PageEditorDSL editor = (PageEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.feature(AFLambdaS396S0000000_38.get$arr$(575));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$741(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL back = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(back, "$this$back");
        back.setEnable(Boolean.TRUE);
        back.setActionTag("EditorBackWithNoDialogFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$751(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setActionTag("SocialShootAlbumFlowControl");
        next.setUiTag("SocialShootFlowControlUiAlbum");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$752(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowAlbumDSL album = (FlowAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.next(get$arr$(751));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$754(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setUiTag("SocialShootFlowControlUiEditor");
        next.setActionTag("SocialShootFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$755(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowEditorDSL editor = (FlowEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.next(get$arr$(754));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$756(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setUiTag("SocialShootFlowControlUiPublish");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$757(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL preview = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(preview, "$this$preview");
        preview.setEnable(Boolean.TRUE);
        preview.setUiTag("SocialShootFlowControlUiPreview");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$763(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        Lazy lazy = SocialTextModelAutoMusicSetting.LIZ;
        music.setAuto(((Boolean) SocialTextModelAutoMusicSetting.LIZ.getValue()).booleanValue());
        music.setStrategy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$764(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl(C543280LCh.LIZJ());
        resource.setLocal(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$765(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EditorCanvasConfigDSL canvas = (EditorCanvasConfigDSL) obj;
        Intrinsics.checkNotNullParameter(canvas, "$this$canvas");
        canvas.setTopColor(String.valueOf(C2252381Cz3.LIZIZ.LIZJ().LJFF()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$766(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(get$arr$(764));
        instance.canvas(get$arr$(765));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$769(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setUiTag("social_text_mode_next_ui_editor");
        next.setActionTag("social_text_flow_next_control");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$770(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowEditorDSL editor = (FlowEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.next(get$arr$(769));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$771(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.setFlowEditor(flowConfig.editor(get$arr$(770)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$776(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Gesture gesture = (Gesture) obj;
        Intrinsics.checkNotNullParameter(gesture, "$this$gesture");
        gesture.setScalable(false);
        gesture.setRotatable(false);
        gesture.setMovable(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$777(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Music music = (Music) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setAuto(true);
        music.setNeedLoad(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$779(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EditorCanvasConfigDSL canvas = (EditorCanvasConfigDSL) obj;
        Intrinsics.checkNotNullParameter(canvas, "$this$canvas");
        canvas.setCanvasType(null);
        canvas.setGestureSupport(new GestureSupport(false, true, false, false, 1, null, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$782(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        publish.landingStrategy(get$arr$(781));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$784(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Gesture gesture = (Gesture) obj;
        Intrinsics.checkNotNullParameter(gesture, "$this$gesture");
        gesture.setMovable(false);
        gesture.setScalable(false);
        gesture.setRotatable(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$785(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        NormalizedLocation location = (NormalizedLocation) obj;
        Intrinsics.checkNotNullParameter(location, "$this$location");
        location.setX(0.5f);
        location.setY(0.5f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$786(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        NormalizedLocation location = (NormalizedLocation) obj;
        Intrinsics.checkNotNullParameter(location, "$this$location");
        location.setX(0.5f);
        location.setY(0.7f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$787(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BasicConfigDsl basicConfig = (BasicConfigDsl) obj;
        Intrinsics.checkNotNullParameter(basicConfig, "$this$basicConfig");
        basicConfig.location(get$arr$(786));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$789(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("avatar_setting");
        bizData.setEnterFrom("avatar_setting");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$792(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(AFLambdaS396S0000000_38.get$arr$(696));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$793(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL init = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(init, "$this$init");
        init.setEnable(Boolean.TRUE);
        init.setActionTag("AlbumEmptyInitFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$794(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setUiTag("AvatarFileFlowControlUIAlbum");
        next.setActionTag("SingleFileFlowControlNextService");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$795(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowAlbumDSL album = (FlowAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.init(get$arr$(793));
        album.next(get$arr$(794));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$796(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.setPublishNoLandingStack(null);
        flowConfig.album(get$arr$(795));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$800(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("avatar_setting");
        bizData.setEnterFrom("avatar_setting");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$803(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL back = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(back, "$this$back");
        back.setEnable(Boolean.TRUE);
        back.setActionTag("RecordBackFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$804(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowCameraDSL camera = (FlowCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.next(get$arr$(802));
        camera.back(get$arr$(803));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$805(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL init = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(init, "$this$init");
        init.setEnable(Boolean.TRUE);
        init.setActionTag("AlbumEmptyInitFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$806(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setUiTag("SingleSelectCleanModeFlowControlUIAlbum");
        next.setActionTag("SingleFileFlowControlNextService");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$807(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowAlbumDSL album = (FlowAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.init(get$arr$(805));
        album.next(get$arr$(806));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$811(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get rows error");
        sb.append(((Throwable) obj).getStackTrace());
        ALog.e("NotificationColorRingUtil", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$812(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setEnterFrom("anchor");
        bizData.setShootWay("prop_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register JsEvent wallet.order.game_pay failed. ");
        sb.append((Throwable) obj);
        C1EWE.LIZIZ(6, "LiveCloudGamePay", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$820(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setActionTag("AwemeFaceDetectFlowControlNextService");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$821(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowAlbumDSL album = (FlowAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.next(get$arr$(820));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$822(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setActionTag("IMRecognizeSenseFlowControl");
        next.setUiTag("IMRecognizeSenseControlUIEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$823(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowEditorDSL editor = (FlowEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.next(get$arr$(822));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register JsEvent cloud_game_wallet_page_event failed. ");
        sb.append((Throwable) obj);
        C1EWE.LIZIZ(6, "LiveCloudGamePay", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$830(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        flowConfig.editor(get$arr$(829));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$831(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL init = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(init, "$this$init");
        init.setEnable(Boolean.TRUE);
        init.setActionTag("IMStoryShootEditorInitFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$832(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setStrategy(MusicConfigStrategy.NoneMusic);
        music.setAuto(false);
        music.setMusicId(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$833(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.setMaxCount(20);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$834(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setStrategy(MusicConfigStrategy.NoneMusic);
        music.setAuto(false);
        music.setMusicId(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$836(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        flowConfig.editor(get$arr$(835));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$838(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ImEditFlowResult it = (ImEditFlowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        bytekn.foundation.logger.Log.INSTANCE.d("ch.kb", "startEditPage ImEditFlowResult");
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$839(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setStrategy(MusicConfigStrategy.NoneMusic);
        music.setAuto(false);
        music.setMusicId(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$841(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        flowConfig.editor(get$arr$(840));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$842(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ImEditFlowResult it = (ImEditFlowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        bytekn.foundation.logger.Log.INSTANCE.d("ch.kb", "startEditPage ImEditFlowResult");
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$844(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setStrategy(MusicConfigStrategy.NoneMusic);
        music.setAuto(false);
        music.setMusicId(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$847(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PageEditorDSL editor = (PageEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.setComponentLoadMode(ComponentLoadMode.INCREASE);
        editor.feature(AFLambdaS396S0000000_38.get$arr$(789));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$848(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setActionTag("IMShootTogetherFlowControl");
        next.setUiTag("ImShootTogetherControlUIEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$849(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowEditorDSL editor = (FlowEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.next(get$arr$(848));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$850(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        flowConfig.editor(get$arr$(849));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$851(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BizData bizData = (BizData) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setAwemeType(4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$853(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PublishConfig publishConfig = (PublishConfig) obj;
        Intrinsics.checkNotNullParameter(publishConfig, "$this$publishConfig");
        publishConfig.permission(get$arr$(852));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$856(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        AlbumCallbackDsl albumCallback = (AlbumCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(albumCallback, "$this$albumCallback");
        albumCallback.onBundleTransient(get$arr$(855));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$857(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.albumCallback(get$arr$(856));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$858(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PageEditorDSL editor = (PageEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.setComponentLoadMode(ComponentLoadMode.INCREASE);
        editor.setForceUseIncreaseMode(Boolean.TRUE);
        editor.feature(AFLambdaS396S0000000_38.get$arr$(805));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$859(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setActionTag("TemplateFollowupEditorGoToAlbumFlowControl");
        next.setUiTag("TemplateFollowupFlowControlUIEditor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$860(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL back = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(back, "$this$back");
        back.setEnable(Boolean.TRUE);
        back.setActionTag("TemplateFollowupEditorBackWithDialogFlowControl");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$861(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowEditorDSL editor = (FlowEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.next(get$arr$(859));
        editor.back(get$arr$(860));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$862(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        flowConfig.editor(get$arr$(861));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$865(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Gesture gesture = (Gesture) obj;
        Intrinsics.checkNotNullParameter(gesture, "$this$gesture");
        boolean z = C018W.LIZ;
        boolean z2 = C018W.LIZ;
        gesture.setMovable(z2);
        gesture.setScalable(z2);
        gesture.setRotatable(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$871(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        C541960L7f c541960L7f = C541960L7f.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observe | hasOriginVoice: ");
        sb.append((Boolean) obj);
        C1G59.LJIILIIL(c541960L7f, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$872(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        C541960L7f c541960L7f = C541960L7f.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observe | musicProgress: ");
        sb.append((Pair) obj);
        C1G59.LJIILIIL(c541960L7f, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$881(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IComposerSchemaService iComposerSchemaServiceComposerSchemaService;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iComposerSchemaServiceComposerSchemaService = orNull.composerSchemaService()) != null) {
            iComposerSchemaServiceComposerSchemaService.editFirstFrameRender();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$888(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        boolean z;
        String path = (String) obj;
        Intrinsics.checkNotNullParameter(path, "path");
        if (VEUtils.checkAudioFile(path) == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$889(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        boolean z;
        String path = (String) obj;
        Intrinsics.checkNotNullParameter(path, "path");
        if (VEUtils.checkAudioFile(path) == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(AFLambdaS396S0000000_38.get$arr$(28));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$890(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        boolean z;
        String path = (String) obj;
        Intrinsics.checkNotNullParameter(path, "path");
        if (VEUtils.checkAudioFile(path) == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$894(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setUiTag("poiWithCameraFlowControlUiAlbum");
        next.setActionTag("album_with_camera_tag");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$895(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowAlbumDSL album = (FlowAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.next(get$arr$(894));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$896(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.album(get$arr$(895));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$898(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setUiTag("HashTagSearchShootCameraUIAlbum");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$899(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowAlbumDSL album = (FlowAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.next(get$arr$(898));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setBtnText("上传");
        next.setUiTag("PoiFlowControlUIAlbum");
        next.setActionTag("AlbumFileFlowControlNextService");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$900(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        flowConfig.album(get$arr$(899));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$901(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setUiTag("HashTagSearchShootCameraUIAlbum");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$902(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowAlbumDSL album = (FlowAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.next(get$arr$(901));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$903(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        flowConfig.album(get$arr$(902));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$905(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        if (ActivitySettingsColdLaunchManager.LIZIZ && NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            boolean z = ActivitySettingsColdLaunchManager.LIZ;
            ActivitySettingsColdLaunchManager.LIZIZ = false;
            Task.callInBackground(new Callable() { // from class: X.0KpJ
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ActivitySettingsColdLaunchManager.LIZIZ();
                    ALog.i("ActivitySettingsColdLaunchManager", "network resume, retry request");
                    return Unit.INSTANCE;
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$909(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        String stackTraceString = Log.getStackTraceString((Throwable) obj);
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
        campaignLogger.i("WelfareTaskManager", stackTraceString);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowAlbumDSL album = (FlowAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.next(get$arr$(90));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$915(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentTaskInfo subscribe ");
        sb.append((Throwable) obj);
        campaignLogger.e("TaskManger", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$916(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observeStateChange ");
        sb.append((Throwable) obj);
        campaignLogger.e("BigAwardPendantView", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        flowConfig.album(get$arr$(91));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$931(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("download_type", "icon");
        creativeMobEvent.appendParam("to_status", "failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$932(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("download_type", "icon");
        creativeMobEvent.appendParam("to_status", "successful");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ActivityDsl activity = (ActivityDsl) obj;
        Intrinsics.checkNotNullParameter(activity, "$this$activity");
        activity.setActivityMobJson(FormatExtensionKtKt.toJSONString(C527930KgO.LIZJ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        User userFetchUserInfo;
        String uid;
        String secUid;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ProfileNaviService profileNaviService = ProfileNaviService.LIZ;
        IFriendsFetcher iFriendsFetcher = ProfileNaviService.LJIIJJI;
        String nickname = null;
        if (iFriendsFetcher != null) {
            userFetchUserInfo = iFriendsFetcher.fetchUserInfo("", it);
        } else {
            userFetchUserInfo = null;
        }
        if (userFetchUserInfo != null) {
            uid = userFetchUserInfo.getUid();
            secUid = userFetchUserInfo.getSecUid();
            nickname = userFetchUserInfo.getNickname();
        } else {
            uid = null;
            secUid = null;
        }
        return new PublishMentionUser(uid, secUid, nickname);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.just(it).map(new AFunctionS445S0100000_12((Function1) get$arr$(104), 3)).subscribeOn(Schedulers.io());
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FirstFrameState firstFrameState = (FirstFrameState) obj;
        if (firstFrameState.getHasFirstFrameLoaded() && !firstFrameState.getAutoTrigger()) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new MvChoosePhotoActivity$onCreate$1$1$1(null), 2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj;
        if (c1835810xlQ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("code: ");
            sb.append(c1835810xlQ.LIZ);
            sb.append(", msg: ");
            sb.append(c1835810xlQ.LIZJ);
            IMLog.LIZJ(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<InterfaceC2221041Bpb> storageList = StorageManagerService.LIZ().getStorageList();
        if (storageList != null) {
            for (InterfaceC2221041Bpb interfaceC2221041Bpb : storageList) {
                if (interfaceC2221041Bpb != null) {
                    interfaceC2221041Bpb.LIZJ();
                }
            }
            return "";
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<InterfaceC2221041Bpb> storageList = StorageManagerService.LIZ().getStorageList();
        if (storageList != null) {
            for (InterfaceC2221041Bpb interfaceC2221041Bpb : storageList) {
                if (interfaceC2221041Bpb != null) {
                    interfaceC2221041Bpb.LIZJ();
                }
            }
            return "";
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        boolean z;
        C703610Rc4 it = (C703610Rc4) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long j = it.LJFF;
        if (j > 1000 && j < 1200000 && it.LJI <= 104857600) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        final String publishId = (String) obj;
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        final InterfaceC542940LAz interfaceC542940LAz = C542930LAy.LIZIZ;
        if (interfaceC542940LAz != null) {
            interfaceC542940LAz.onStart(publishId);
            if (!Intrinsics.areEqual(publishId, "-1111")) {
                MomentPublishCallbackAdapter momentPublishCallbackAdapter = new MomentPublishCallbackAdapter(interfaceC542940LAz, publishId) { // from class: com.ss.android.ugc.aweme.closefriends.impls.MomentPublishServiceImpl$Companion$addPublishCallback$toolsCallback$1
                    public final /* synthetic */ String $publishId;

                    {
                        this.$publishId = publishId;
                    }

                    @Override // com.ss.android.ugc.aweme.closefriends.impls.MomentPublishCallbackAdapter, com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                    public void onFinish(EndResult result, PublishModel model) {
                        PublishCallback publishCallbackRemove;
                        Intrinsics.checkNotNullParameter(result, "result");
                        Intrinsics.checkNotNullParameter(model, "model");
                        super.onFinish(result, model);
                        String str = this.$publishId;
                        if (str != null && !Intrinsics.areEqual(str, "-1111") && (publishCallbackRemove = C542930LAy.LIZJ.remove(str)) != null) {
                            IExternalService.Companion.ensureReady().publishService().removePublishCallback(publishCallbackRemove, str);
                        }
                    }
                };
                C542930LAy.LIZJ.put(publishId, momentPublishCallbackAdapter);
                IExternalService.Companion.ensureReady().publishService().addPublishCallback(momentPublishCallbackAdapter, publishId);
            }
            C542930LAy.LIZIZ = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String str;
        C545400LKl c545400LKl;
        C545400LKl c545400LKl2;
        QuickFlashStickerConfigDSL quickFlashSticker = (QuickFlashStickerConfigDSL) obj;
        Intrinsics.checkNotNullParameter(quickFlashSticker, "$this$quickFlashSticker");
        C545420LKn c545420LKn = C545430LKo.LIZ;
        String str2 = null;
        if (c545420LKn != null && (c545400LKl2 = c545420LKn.LIZ) != null) {
            str = c545400LKl2.LIZ;
        } else {
            str = null;
        }
        quickFlashSticker.setTextInfo(str);
        if (c545420LKn != null && (c545400LKl = c545420LKn.LIZ) != null) {
            str2 = c545400LKl.LIZIZ;
        }
        quickFlashSticker.setStickerId(str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Object objCreateFailure;
        ActivityDsl activity = (ActivityDsl) obj;
        Intrinsics.checkNotNullParameter(activity, "$this$activity");
        try {
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("moment_memory_from", "self"));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.mom.ut.MomentMemoryManager$createEditCreation$1$2$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        activity.setActivityFeedJson((String) objCreateFailure);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        String stringExtra = intent.getStringExtra("shoot_way");
        if (!Intrinsics.areEqual(stringExtra, "flash_mob_page_memory") && !Intrinsics.areEqual(stringExtra, "moment_memory_anchor_page")) {
            intent.putExtra("flash_mob_title_from", "manual_memory_attached");
        } else {
            intent.putExtra("flash_mob_title_from", "auto");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PageEditorDSL editor = (PageEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.setCustomTag(CollectionsKt__CollectionsJVMKt.listOf("comment_live_photo_edit_icon"));
        editor.setComponentLoadMode(ComponentLoadMode.INCREASE);
        editor.setForceUseIncreaseMode(Boolean.TRUE);
        editor.feature(AFLambdaS396S0000000_38.get$arr$(135));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PooledByteBuffer pooledByteBuffer = (PooledByteBuffer) obj;
        Intrinsics.checkNotNullParameter(pooledByteBuffer, "pooledByteBuffer");
        PooledByteBufferInputStream pooledByteBufferInputStream = new PooledByteBufferInputStream(pooledByteBuffer);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDensity = C1621630sBy.LJIJJLI();
        options.inTargetDensity = C1621630sBy.LJIJJLI();
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(pooledByteBufferInputStream, null, options);
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.setMinCount(-1);
        selectControl.setMaxCount(30);
        selectControl.setMaxVideoDuration(600);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String str = (String) obj;
        HashSet<String> hashSet = IconPicPreload.LIZ;
        if (!hashSet.contains(str)) {
            hashSet.add(str);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadUrl success ");
        sb.append(str);
        C779860Ubl.LIZIZ("IconPicPreload", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PooledByteBuffer pooledByteBuffer = (PooledByteBuffer) obj;
        Intrinsics.checkNotNullParameter(pooledByteBuffer, "pooledByteBuffer");
        PooledByteBufferInputStream pooledByteBufferInputStream = new PooledByteBufferInputStream(pooledByteBuffer);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDensity = C1621630sBy.LJIJJLI();
        options.inTargetDensity = C1621630sBy.LJIJJLI();
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(pooledByteBufferInputStream, null, options);
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PublishCallbackDsl publishCallback = (PublishCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(publishCallback, "$this$publishCallback");
        publishCallback.setPublishTag("hamlet_image_publish");
        publishCallback.onStartAction(get$arr$(294));
        publishCallback.onFinishAction(AFLambdaS425S0000000_12.get$arr$(10));
        publishCallback.onProgressAction(AFLambdaS425S0000000_12.get$arr$(11));
        publishCallback.onStageUpdateAction((HamletPublishMgr$publishImageV2$creation$1$4$1$4) new Function4<String, State, PublishModel, Object, Unit>() { // from class: com.ss.android.ugc.aweme.hamlet.impl.publisher.HamletPublishMgr$publishImageV2$creation$1$4$1$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str, State state, PublishModel publishModel, Object obj2) {
                String stage = str;
                State state2 = state;
                PublishModel model = publishModel;
                Intrinsics.checkNotNullParameter(stage, "stage");
                Intrinsics.checkNotNullParameter(state2, "state");
                Intrinsics.checkNotNullParameter(model, "model");
                HamletPublishTask hamletPublishTask = C0KJK.LIZ;
                if (hamletPublishTask != null) {
                    hamletPublishTask.setStageUpdateModel(new StageUpdateModel(stage, state2.toString()));
                }
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PublishCallbackDsl publishCallback = (PublishCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(publishCallback, "$this$publishCallback");
        publishCallback.setPublishTag("hamlet_video_publish");
        publishCallback.onStartAction(get$arr$(298));
        publishCallback.onFinishAction(AFLambdaS425S0000000_12.get$arr$(12));
        publishCallback.onProgressAction(AFLambdaS425S0000000_12.get$arr$(13));
        publishCallback.onStageUpdateAction((HamletPublishMgr$publishVideoV2$creation$1$4$1$4) new Function4<String, State, PublishModel, Object, Unit>() { // from class: com.ss.android.ugc.aweme.hamlet.impl.publisher.HamletPublishMgr$publishVideoV2$creation$1$4$1$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str, State state, PublishModel publishModel, Object obj2) {
                String stage = str;
                State state2 = state;
                PublishModel model = publishModel;
                Intrinsics.checkNotNullParameter(stage, "stage");
                Intrinsics.checkNotNullParameter(state2, "state");
                Intrinsics.checkNotNullParameter(model, "model");
                HamletPublishTask hamletPublishTask = C0KJK.LIZIZ;
                if (hamletPublishTask != null) {
                    hamletPublishTask.setStageUpdateModel(new StageUpdateModel(stage, state2.toString()));
                }
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String str;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() > 0) {
            str = "success";
        } else {
            str = "fail";
        }
        if (it.length() > 0) {
            IMFacialManager.LIZ = it;
        }
        C2201271Ayo.LIZJ("fetch_effect", "before_answering", str, "split_merge", null, null, 48);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            PushGuideManager.LJII(PushGuideManager.LIZ, MapsKt__MapsKt.mapOf(TuplesKt.to("receive_push_range", 3), TuplesKt.to("social_friend_only_push", 1)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            PushGuideManager.LJII(PushGuideManager.LIZ, MapsKt__MapsKt.mapOf(TuplesKt.to("receive_push_range", 3), TuplesKt.to("social_friend_only_push", 1)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            PushGuideManager.LJII(PushGuideManager.LIZ, MapsKt__MapsKt.mapOf(TuplesKt.to("receive_push_range", 3), TuplesKt.to("social_friend_only_push", 1)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        UploadAuthKeyConfigV2 uploadAuthKeyConfigV2 = (UploadAuthKeyConfigV2) obj;
        if (uploadAuthKeyConfigV2 != null) {
            try {
                C21443618pD.LIZ = uploadAuthKeyConfigV2;
                String strLJIIJJI = GsonUtil.LJIIJJI(uploadAuthKeyConfigV2);
                IMLog.i("BDUploadController", O.C("fetch from remote: ", strLJIIJJI));
                C1754050vdY.LJ().LIZ.storeString("upload_image_auth_key_v2", strLJIIJJI);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.upl.ttu.UploaderAuthProvider$getUploadAuthKeyConfig$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        MergeMsgCardGetObjUrlResponse it = (MergeMsgCardGetObjUrlResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.status_code == 0) {
            Observable observableJust = Observable.just(it.LJJLIIIJLJLI());
            Intrinsics.checkNotNull(observableJust);
            return observableJust;
        }
        Observable observableError = Observable.error(new Exception("status_code is not 0"));
        Intrinsics.checkNotNull(observableError);
        return observableError;
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        if (IncentiveChatColdStartManager.LJI) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (platformAbility.getNetwork().LJIIJJI(platformAbility.getApplication().getApplicationContext())) {
                IncentiveChatColdStartManager.LJI = false;
                IncentiveChatColdStartManager incentiveChatColdStartManager = IncentiveChatColdStartManager.LIZ;
                IncentiveChatColdStartManager.LIZ(IncentiveChatColdStartManager.LJII, IncentiveChatColdStartManager.LJIIIIZZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("network resume, retry request: lastEnterFrom=");
                sb.append(IncentiveChatColdStartManager.LJII);
                IMLog.i("UGColdStartManager", StringBuilderCache.release(sb));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            PushGuideManager pushGuideManager = PushGuideManager.LIZ;
            pushGuideManager.getClass();
            PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ("text_notice");
            if (pushGuideLJIIJ != null) {
                pushGuideLJIIJ.LJ();
            }
            PushGuideManager.LJII(pushGuideManager, MapsKt__MapsKt.mapOf(TuplesKt.to("receive_push_range", 3), TuplesKt.to("social_friend_only_push", 1)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PooledByteBuffer pooledByteBuffer = (PooledByteBuffer) obj;
        Intrinsics.checkNotNullParameter(pooledByteBuffer, "pooledByteBuffer");
        PooledByteBufferInputStream pooledByteBufferInputStream = new PooledByteBufferInputStream(pooledByteBuffer);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDensity = 480;
        options.inTargetDensity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().densityDpi;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(pooledByteBufferInputStream, null, options);
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Integer numValueOf;
        BaseResponse baseResponse = (BaseResponse) obj;
        CrashlyticsWrapper.log(String.valueOf(baseResponse));
        IMModuleTag iMModuleTag = IMModuleTag.CSBBox;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pin box: ");
        if (baseResponse != null) {
            numValueOf = Integer.valueOf(baseResponse.error_code);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        BizStickTopCommonAbility.LJ("pigeon_csb", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Disposable disposable = ReadSwitchPresenter.LIZ;
            IMLog.i("endMakeUpReq");
            Disposable disposable2 = ReadSwitchPresenter.LIZJ;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            ReadSwitchPresenter.LIZJ = null;
            Disposable disposable3 = ReadSwitchPresenter.LIZ;
            if (disposable3 != null) {
                disposable3.dispose();
            }
            ReadSwitchPresenter.LIZ = null;
            ImTask.callInBackground("ReadSwitchPresenter-init", new Callable() { // from class: X.0Jkk
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Integer numValueOf;
                    ConcurrentMapC2213961BeB concurrentMapC2213961BeB = ConcurrentMapC2213961BeB.b;
                    if (concurrentMapC2213961BeB.size() > 0) {
                        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                        c1754050vdYLJ.getClass();
                        if (concurrentMapC2213961BeB.size() > 0) {
                            c1754050vdYLJ.LIZIZ.storeString("read_switch_off_list", GsonUtil.LJIIIZ(concurrentMapC2213961BeB));
                        }
                    }
                    ConcurrentMapC2213971BeC concurrentMapC2213971BeC = ConcurrentMapC2213971BeC.b;
                    if (concurrentMapC2213971BeC.size() > 0) {
                        C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
                        c1754050vdYLJ2.getClass();
                        if (concurrentMapC2213971BeC.size() > 0) {
                            c1754050vdYLJ2.LIZIZ.storeString("read_switch_off_list", GsonUtil.LJIIIZ(concurrentMapC2213971BeC));
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("write disk ");
                    Map<Long, List<Long>> mapLJJJ = C1754050vdY.LJ().LJJJ();
                    Integer numValueOf2 = null;
                    if (mapLJJJ != null) {
                        numValueOf = Integer.valueOf(mapLJJJ.size());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(' ');
                    Map<Long, List<Long>> mapLJJIZ = C1754050vdY.LJ().LJJIZ();
                    if (mapLJJIZ != null) {
                        numValueOf2 = Integer.valueOf(mapLJJIZ.size());
                    }
                    sb.append(numValueOf2);
                    IMLog.LIZ(StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
            });
        } else {
            ReadSwitchPresenter.LIZJ(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("run expire check ");
        sb.append(it.longValue());
        IMLog.i(StringBuilderCache.release(sb));
        return Observable.create(new ObservableOnSubscribe() { // from class: X.0Ji7
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Unit> it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                C405100Fnl c405100FnlLIZIZ = IMSetReadStateSettings.LIZIZ();
                c405100FnlLIZIZ.getClass();
                if (System.currentTimeMillis() > c405100FnlLIZIZ.LIZIZ) {
                    IMLog.i("repeate batch msg read ");
                    Disposable disposable = ReadSwitchPresenter.LIZ;
                    ReadSwitchPresenter.LIZ("only_current_user", CollectionsKt__CollectionsKt.emptyList(), AFLambdaS365S0000000_12.get$arr$(412));
                    it2.onNext(Unit.INSTANCE);
                }
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(entry, "entry");
        UserSettingApi.LIZ.getClass();
        return C15KD.LIZIZ.setItem((String) entry.getKey(), ((Number) entry.getValue()).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(entry, "entry");
        UserSettingApi.LIZ.getClass();
        return C15KD.LIZIZ.setItem((String) entry.getKey(), ((Number) entry.getValue()).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        if (Intrinsics.areEqual((Boolean) obj, Boolean.FALSE) && !ImInnerPushManager.isBackGround) {
            TraceLog traceLog = new TraceLog(System.currentTimeMillis());
            traceLog.LIZIZ("ImInnerPushManager_observeAntiAddictionState", true);
            ImInnerPushManager.INSTANCE.showAggregatedNotification(false, false, false, traceLog);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Integer numValueOf;
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("officiallyStart Error, code: ");
        String str = null;
        if (c1835810xlQ != null) {
            numValueOf = Integer.valueOf(c1835810xlQ.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", msg: ");
        if (c1835810xlQ != null) {
            str = c1835810xlQ.LIZJ;
        }
        sb.append(str);
        IMLog.e("StartChatHelper", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PooledByteBuffer pooledByteBuffer = (PooledByteBuffer) obj;
        Intrinsics.checkNotNullParameter(pooledByteBuffer, "pooledByteBuffer");
        PooledByteBufferInputStream pooledByteBufferInputStream = new PooledByteBufferInputStream(pooledByteBuffer);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDensity = 480;
        options.inTargetDensity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().densityDpi;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(pooledByteBufferInputStream, null, options);
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcAssetUploadComponent [pause] failed msg : ");
        sb.append(it.getMessage());
        sb.append(" trace: ");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(it);
        sb.append(Unit.INSTANCE);
        C501180JeL.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        EcAssetsFetchComponent.n.getClass();
        sb.append(EcAssetsFetchComponent.p);
        sb.append(" [getAlbumInfo:] failed msg : ");
        sb.append(it.getMessage());
        sb.append(" trace : ");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(it);
        sb.append(Unit.INSTANCE);
        sb.append(' ');
        C501180JeL.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CommonAnchor anchor = (CommonAnchor) obj;
        Intrinsics.checkNotNullParameter(anchor, "$this$anchor");
        anchor.setId("");
        anchor.setType(13056);
        anchor.setTitle("往日回忆");
        anchor.setContent("{}");
        anchor.setIcon("https://lf3-static.bytednsdoc.com/obj/eden-cn/nulogeh7kyhdkl/past_memory_anchor_icon_test.png?x-resource-account=public");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CommonAnchor anchor = (CommonAnchor) obj;
        Intrinsics.checkNotNullParameter(anchor, "$this$anchor");
        anchor.setId("");
        anchor.setType(13056);
        anchor.setTitle("往日回忆");
        anchor.setContent("{}");
        anchor.setIcon("https://lf3-static.bytednsdoc.com/obj/eden-cn/nulogeh7kyhdkl/past_memory_anchor_icon_test.png?x-resource-account=public");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        EventMapBuilder memoryAggregateTrack = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(memoryAggregateTrack, "$this$memoryAggregateTrack");
        memoryAggregateTrack.appendParam("timeOut", Boolean.TRUE);
        C0LCR.LIZ.getClass();
        C0LCR c0lcrLIZ = C1387660m6b.LIZ();
        AnnualMemoryDataUtil annualMemoryDataUtil = AnnualMemoryDataUtil.LIZ;
        memoryAggregateTrack.appendParam("valid", Boolean.valueOf(c0lcrLIZ.LJII(AnnualMemoryDataUtil.LIZ().LJI)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String creationId = (String) obj;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on publish start, creationId = ");
        sb.append(creationId);
        BdpLogger.i("miniapp_video_process_VideoComposerHelperV2", StringBuilderCache.release(sb));
        VideoPublishHelper.INSTANCE.changePublishTaskState(creationId, VideoPublishState.Publishing.INSTANCE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.setMinCount(-1);
        selectControl.setMaxCount(30);
        selectControl.setMaxVideoDuration(600);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        boolean z;
        C703610Rc4 entity = (C703610Rc4) obj;
        Intrinsics.checkNotNullParameter(entity, "entity");
        long j = entity.LJFF;
        if (j > 1000 && j < 1200000 && entity.LJI <= 104857600) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        TrackerAttributionWrapper.mobClickHelperOnEventV3("openplatform_share_end_callback_lose", jSONObject, "com.ss.android.ugc.aweme.openplatform.manager.OneActionCheck", "com.ss.android.ugc.aweme.openplatform.manager.OneActionCheck$Companion$shareActionCheck$2$1", "invoke", "(Lorg/json/JSONObject;)V", "0");
        C535900KtF.LIZJ("OneActionCheck", "抖开分享丢失了回调 " + jSONObject, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) throws JSONException, IOException {
        String canonicalPath;
        File file = (File) obj;
        if (file != null) {
            canonicalPath = file.getCanonicalPath();
        } else {
            canonicalPath = null;
        }
        String strLIZLLL = com.ss.android.ugc.aweme.utils.FileUtils.LIZLLL(canonicalPath);
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("base64String", strLIZLLL);
        EventCenter.enqueueEvent(new Event("chooseAvatarResult", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        flowConfig.album(get$arr$(558));
        flowConfig.camera(get$arr$(561));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        flowConfig.album(get$arr$(568));
        flowConfig.camera(get$arr$(570));
        flowConfig.editor(get$arr$(572));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        boolean z;
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setActionTag("EditorCompileAndClosePageFlowControl");
        C520620KNd c520620KNd = (C520620KNd) SettingsManager.getInstance().getValueSafely("poi_comment_settings", C520620KNd.class, null);
        if (c520620KNd != null && c520620KNd.LJFF() == 1) {
            z = true;
        } else {
            z = false;
        }
        next.setForceDynamicStickerToImage(Boolean.valueOf(!z));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Creation creation;
        com.ss.ugc.aweme.creation.BizData bizData;
        Map<String, String> passThrough;
        ShortVideoContext shortVideoContext = (ShortVideoContext) obj;
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (bizData = creation.getBizData()) != null && (passThrough = bizData.getPassThrough()) != null) {
            passThrough.put("record_start_time", String.valueOf(System.currentTimeMillis()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        C428260Gk1 c428260Gk1LIZLLL;
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        boolean z = false;
        if (PoiCommentFlowOptExperiment.LIZ() && (c428260Gk1LIZLLL = C520610KNc.LIZLLL()) != null && c428260Gk1LIZLLL.LIZJ() == 0) {
            z = true;
        }
        next.setEnable(Boolean.valueOf(z));
        next.setActionTag("RecordPhotoFlowConfig");
        PhotoFlowNextActionParam photoFlowNextActionParam = new PhotoFlowNextActionParam();
        photoFlowNextActionParam.setCallbackAfterFileSave(true);
        next.setActionParams(photoFlowNextActionParam);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        LoadPluginScope then = (LoadPluginScope) obj;
        Intrinsics.checkNotNullParameter(then, "$this$then");
        IAVDraftService iAVDraftServiceDraftService = ((IExternalService) then.getService(IExternalService.class)).draftService();
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId != null && curUserId.length() != 0 && iAVDraftServiceDraftService.getCheckDraftEntranceNeedShowUid().length() == 0) {
            iAVDraftServiceDraftService.setCheckDraftEntranceNeedShowUid(curUserId);
            iAVDraftServiceDraftService.checkDraftEntranceNeedShow();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        LoadPluginScope then = (LoadPluginScope) obj;
        Intrinsics.checkNotNullParameter(then, "$this$then");
        IAVDraftService iAVDraftServiceDraftService = ((IExternalService) then.getService(IExternalService.class)).draftService();
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId != null && curUserId.length() != 0 && iAVDraftServiceDraftService.getCheckDraftEntranceNeedShowUid().length() == 0) {
            iAVDraftServiceDraftService.setCheckDraftEntranceNeedShowUid(curUserId);
            iAVDraftServiceDraftService.checkDraftEntranceNeedShow();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        LoadPluginScope then = (LoadPluginScope) obj;
        Intrinsics.checkNotNullParameter(then, "$this$then");
        IAVDraftService iAVDraftServiceDraftService = ((IExternalService) then.getService(IExternalService.class)).draftService();
        Task.call(new ACallableS399S0100000_12(iAVDraftServiceDraftService, 31), iAVDraftServiceDraftService.executor());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IChallengeService iChallengeServiceChallengeService = ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).challengeService();
        if (iChallengeServiceChallengeService != null) {
            iChallengeServiceChallengeService.clearChallenges();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setComposerMob(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_album_page", MapsKt__MapsKt.mapOf(TuplesKt.to("shoot_way", "ai_chat"), TuplesKt.to("default_status", "single")))));
        bizData.setShootWay("ai_chat");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        flowConfig.camera(get$arr$(645));
        flowConfig.album(get$arr$(647));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$654(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setComposerMob(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_album_page", MapsKt__MapsKt.mapOf(TuplesKt.to("shoot_way", "ai_search_upload"), TuplesKt.to("default_status", "single")))));
        bizData.setShootWay("ai_search_upload");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CommonKVStorageResp commonKVStorageResp = (CommonKVStorageResp) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteRemoteInstalledWidgetData result:");
        sb.append(commonKVStorageResp.getErrorNo());
        sb.append(' ');
        sb.append(commonKVStorageResp.getErrorMsg());
        ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$670(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        boolean z;
        UploadErr it = (UploadErr) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadToCloudEntrance saveImageAndUploadToCloud --> upload result: success? ");
        if (it.getErrCode() == -1) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        return TuplesKt.to(null, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$671(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadToCloudEntrance saveImageAndUploadToCloud --> save result: success? ");
        sb.append(it.booleanValue());
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        return TuplesKt.to(it, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$672(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        boolean z;
        UploadErr it = (UploadErr) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadToCloudEntrance saveVideoAndUploadToCloud --> upload result: success? ");
        if (it.getErrCode() == -1) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        return TuplesKt.to(null, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$673(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadToCloudEntrance saveVideoAndUploadToCloud --> save result: success? ");
        sb.append(it.booleanValue());
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        return TuplesKt.to(it, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$693(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.setMinCount(-1);
        selectControl.setMaxCount(30);
        selectControl.setMaxVideoDuration(600);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$694(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.setMinCount(-1);
        selectControl.setMaxCount(30);
        String str = ShortVideoConfig.LJJIIZI;
        selectControl.setMinVideoDuration(Integer.valueOf(((int) 0) / 1000));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$708(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Throwable th = (Throwable) obj;
        bytekn.foundation.logger.Log log = bytekn.foundation.logger.Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("网络出错: ");
        sb.append(ObjectExtKt.getStatusCode(-1, th));
        sb.append(",\n ");
        sb.append(th.getStackTrace());
        sb.append(",\n ");
        sb.append(th);
        log.d("dqannn", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$740(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(AFLambdaS396S0000000_38.get$arr$(553));
        featureConfig.camera(AFLambdaS396S0000000_38.get$arr$(566));
        featureConfig.editor(get$arr$(739));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Integer numValueOf;
        String str;
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code ");
        String str2 = null;
        if (c1835810xlQ != null) {
            numValueOf = Integer.valueOf(c1835810xlQ.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" statusMsg ");
        if (c1835810xlQ != null) {
            str = c1835810xlQ.LIZJ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" checkMsg ");
        if (c1835810xlQ != null) {
            str2 = c1835810xlQ.LJ;
        }
        sb.append(str2);
        StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$750(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        ISocialCameraFlavorService iSocialCameraFlavorServiceLIZLLL;
        PublishExtensionConfigDSL extension = (PublishExtensionConfigDSL) obj;
        Intrinsics.checkNotNullParameter(extension, "$this$extension");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISocialCameraFlavorService.class, false);
        if (serviceFromMap != null) {
            iSocialCameraFlavorServiceLIZLLL = (ISocialCameraFlavorService) serviceFromMap;
        } else {
            iSocialCameraFlavorServiceLIZLLL = DefaultSocialCameraFlavorService.LIZLLL();
        }
        iSocialCameraFlavorServiceLIZLLL.LIZJ();
        extension.setEnablePoiExtension(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$758(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String str;
        FlowPublishDSL publish = (FlowPublishDSL) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        publish.next(get$arr$(756));
        publish.preview(get$arr$(757));
        if (ABManager.getInstance().getBooleanValue(true, "social_camera_bottom_bar_refactor_publish", 31744, false)) {
            str = "social_camera_custom_bottom_bar_publish";
        } else {
            str = null;
        }
        publish.setBottomBarComponentTag(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$767(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        infiniEditor.music(get$arr$(763));
        infiniEditor.instance(get$arr$(766));
        if (C2252381Cz3.LIZIZ.LIZIZ().LIZJ()) {
            infiniEditor.setResChooseScene(63);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$768(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PageEditorDSL editor = (PageEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.setComponentLoadMode(ComponentLoadMode.INCREASE);
        editor.setForceUseIncreaseMode(Boolean.TRUE);
        editor.setCustomTag(CollectionsKt__CollectionsJVMKt.listOf("social_text_mode_edit_page_inject_component"));
        editor.basic(AFLambdaS396S0000000_38.get$arr$(668));
        editor.feature(AFLambdaS396S0000000_38.get$arr$(691));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$773(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.setMinCount(-1);
        selectControl.setMaxCount(30);
        selectControl.setMaxVideoDuration(600);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$774(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.setMinCount(-1);
        selectControl.setMaxCount(30);
        String str = ShortVideoConfig.LJJIIZI;
        selectControl.setMinVideoDuration(Integer.valueOf(((int) 0) / 1000));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$802(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setActionTag("RecordPhotoFlowConfig");
        PhotoFlowNextActionParam photoFlowNextActionParam = new PhotoFlowNextActionParam();
        photoFlowNextActionParam.setCallbackAfterFileSave(true);
        next.setActionParams(photoFlowNextActionParam);
        next.setUiTag("RecordWithoutTabNameFlowUICamera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$824(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        flowConfig.album(get$arr$(821));
        flowConfig.editor(get$arr$(823));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$835(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowEditorDSL editor = (FlowEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.init(get$arr$(831));
        editor.back(new ALambdaS63S1000000_12("IMAlbumEditBackFlowControl", 152));
        editor.next(new ALambdaS22S2000000_12("IMAlbumEditFlowControlUIEditor", "IMAlbumEditFlowControl", 27));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$837(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowEditorDSL getEditPageDsl = (FlowEditorDSL) obj;
        Intrinsics.checkNotNullParameter(getEditPageDsl, "$this$getEditPageDsl");
        getEditPageDsl.init(get$arr$(831));
        getEditPageDsl.back(new ALambdaS63S1000000_12("IMAlbumEditBackFlowControl", 152));
        getEditPageDsl.next(new ALambdaS22S2000000_12("IMAlbumEditFlowControlUIEditor", "IMAlbumEditFlowControl", 27));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$840(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowEditorDSL editor = (FlowEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.init(get$arr$(831));
        editor.back(new ALambdaS63S1000000_12("EditorBackWithNoDialogFlowControl", 152));
        editor.next(new ALambdaS22S2000000_12("IMMessageEditFlowControlUIEditor", "IMMessageEditFlowControl", 27));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$843(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowEditorDSL getEditPageDsl = (FlowEditorDSL) obj;
        Intrinsics.checkNotNullParameter(getEditPageDsl, "$this$getEditPageDsl");
        getEditPageDsl.init(get$arr$(831));
        getEditPageDsl.back(new ALambdaS63S1000000_12("EditorBackWithNoDialogFlowControl", 152));
        getEditPageDsl.next(new ALambdaS22S2000000_12("IMMessageEditFlowControlUIEditor", "IMMessageEditFlowControl", 27));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$854(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Mob mob = (Mob) obj;
        Intrinsics.checkNotNullParameter(mob, "$this$mob");
        mob.setEnterFrom("video_edit_page");
        String str = C722170SEi.LIZIZ;
        if (str == null) {
            str = "";
        }
        mob.setShootWay(str);
        String str2 = C722170SEi.LIZ;
        if (str2 == null) {
            str2 = "";
        }
        mob.setShootEnterFrom(str2);
        mob.setContentType("");
        mob.setContentSource("upload");
        mob.setPassThrough(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_teen_mode", ProfileManager.VERSION)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$907(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        MediaModel it = (MediaModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.getDisplayResolution()[0]);
        sb.append('*');
        sb.append(it.getDisplayResolution()[1]);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$924(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Activity currentActivity;
        if (!(((Throwable) obj) instanceof LuckyCatRequestException) && !NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext()) && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, currentActivity, "当前网络状态较差，请稍后再重试", null, null, 0, true, null, false, 220, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("interest_activity_album_publish");
        bizData.setEnterFrom("interest_activity");
        bizData.setCoreTrackParams(C527930KgO.LIZJ);
        bizData.activity(get$arr$(97));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("趣玩 | ");
        sb.append(C527930KgO.LIZIZ);
        publish.anchor(new ALambdaS63S1000000_12(StringBuilderCache.release(sb), 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor(CreationDslKt.infiniEditor(get$arr$(94)));
        creation.setAlbum(CreationDslKt.album(get$arr$(95)));
        creation.setCamera(CreationDslKt.camera(get$arr$(96)));
        creation.setBizData(CreationDslKt.bizData(get$arr$(98)));
        creation.setPublish(CreationDslKt.publish(get$arr$(99)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CameraCallbackDsl cameraCallback = (CameraCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(cameraCallback, "$this$cameraCallback");
        cameraCallback.setCloseAfterEdit(true);
        cameraCallback.setEditCodeForClose(CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(12345, 8194), TuplesKt.to(12346, 8194), TuplesKt.to(1002, 8194), TuplesKt.to(12344, 8194)}));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        publish.landingStrategy(get$arr$(211));
        Map<String, CustomizedPublishMob> customizedPublishMob = publish.getCustomizedPublishMob();
        CustomizedPublishMob customizedPublishMob2 = new CustomizedPublishMob(null, new LinkedHashMap());
        customizedPublishMob2.setCustomEventName("comment_upload_video_publish");
        customizedPublishMob.put("publish", customizedPublishMob2);
        Map<String, CustomizedPublishMob> customizedPublishMob3 = publish.getCustomizedPublishMob();
        CustomizedPublishMob customizedPublishMob4 = new CustomizedPublishMob(null, new LinkedHashMap());
        customizedPublishMob4.setCustomEventName("comment_upload_video_publish_finish");
        customizedPublishMob3.put("publish_finish", customizedPublishMob4);
        Map<String, CustomizedPublishMob> customizedPublishMob5 = publish.getCustomizedPublishMob();
        CustomizedPublishMob customizedPublishMob6 = new CustomizedPublishMob(null, new LinkedHashMap());
        customizedPublishMob6.setCustomEventName("comment_upload_video_publish_fail");
        customizedPublishMob5.put("publish_fail", customizedPublishMob6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        IMModuleTag iMModuleTag = IMModuleTag.AUTH_GUIDE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request return ");
        sb.append(zBooleanValue);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (zBooleanValue) {
            PushGuideManager.LJII(PushGuideManager.LIZ, MapsKt__MapsKt.mapOf(TuplesKt.to("receive_push_range", 3), TuplesKt.to("social_friend_only_push", 1)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        IMModuleTag iMModuleTag = IMModuleTag.AUTH_GUIDE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request return noticeUsePsort true ");
        sb.append(zBooleanValue);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (zBooleanValue) {
            PushGuideManager.LJII(PushGuideManager.LIZ, MapsKt__MapsKt.mapOf(TuplesKt.to("receive_push_range", 3), TuplesKt.to("social_friend_only_push", 1)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        IMModuleTag iMModuleTag = IMModuleTag.AUTH_GUIDE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request return ");
        sb.append(zBooleanValue);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (zBooleanValue) {
            PushGuideManager.LJII(PushGuideManager.LIZ, MapsKt__MapsKt.mapOf(TuplesKt.to("receive_push_range", 3), TuplesKt.to("social_friend_only_push", 1)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        CameraCallbackDsl cameraCallback = (CameraCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(cameraCallback, "$this$cameraCallback");
        cameraCallback.setCloseAfterEdit(true);
        cameraCallback.setEditCodeForClose(CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(12345, 8194), TuplesKt.to(12346, 8194), TuplesKt.to(1002, 8194), TuplesKt.to(12344, 8194)}));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Integer numValueOf;
        List<C503960Jip> listLJJLIIIJLJLI;
        String strLJJLIIIJLLLLLLLZ;
        List<C503960Jip> listLJJLIIIJLJLI2;
        ImEffectPanelResponse imEffectPanelResponse = (ImEffectPanelResponse) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mango/vm, fetch list by net, response return size = ");
        UrlModel urlModelLJJLIIJ = null;
        if (imEffectPanelResponse != null && (listLJJLIIIJLJLI2 = imEffectPanelResponse.LJJLIIIJLJLI()) != null) {
            numValueOf = Integer.valueOf(listLJJLIIIJLJLI2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog.i(StringBuilderCache.release(sb));
        MutableLiveData<EffectPanelData> mutableLiveData = EffectListStore.LIZ;
        MutableLiveData<EffectPanelData> mutableLiveData2 = EffectListStore.LIZ;
        if (imEffectPanelResponse != null) {
            listLJJLIIIJLJLI = imEffectPanelResponse.LJJLIIIJLJLI();
            strLJJLIIIJLLLLLLLZ = imEffectPanelResponse.LJJLIIIJLLLLLLLZ();
            urlModelLJJLIIJ = imEffectPanelResponse.LJJLIIJ();
        } else {
            listLJJLIIIJLJLI = null;
            strLJJLIIIJLLLLLLLZ = null;
        }
        mutableLiveData2.setValue(new EffectPanelData(listLJJLIIIJLJLI, strLJJLIIIJLLLLLLLZ, urlModelLJJLIIJ, Boolean.TRUE));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        return execute.memoriesService().dataService().getAnnualActivitySchema("pre_load").subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(execute, 551), 66), new AConsumerS99S0100000_12((Function1) get$arr$(505), 66));
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum(CreationDslKt.album(get$arr$(626)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(get$arr$(627)));
        creation.setFlowConfig(CreationDslKt.flowConfig(get$arr$(630)));
        creation.setBizData(CreationDslKt.bizData(get$arr$(631)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$655(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum(CreationDslKt.album(get$arr$(649)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(get$arr$(650)));
        creation.setFlowConfig(CreationDslKt.flowConfig(get$arr$(653)));
        creation.setBizData(CreationDslKt.bizData(get$arr$(654)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$759(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.setFlowAlbum(flowConfig.album(get$arr$(752)));
        flowConfig.setFlowCamera(flowConfig.camera(get$arr$(753)));
        flowConfig.setFlowEditor(flowConfig.editor(get$arr$(755)));
        flowConfig.setFlowPublish(flowConfig.publish(get$arr$(758)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$797(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor(CreationDslKt.infiniEditor(get$arr$(788)));
        creation.setBizData(CreationDslKt.bizData(get$arr$(789)));
        creation.setAlbum(CreationDslKt.album(get$arr$(790)));
        creation.setCamera(CreationDslKt.camera(get$arr$(791)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(get$arr$(792)));
        creation.setFlowConfig(CreationDslKt.flowConfig(get$arr$(796)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$816(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String module;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<InterfaceC2221041Bpb> storageList = StorageManagerService.LIZ().getStorageList();
        if (storageList != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : storageList) {
                InterfaceC2221041Bpb interfaceC2221041Bpb = (InterfaceC2221041Bpb) obj2;
                if (interfaceC2221041Bpb != null) {
                    module = interfaceC2221041Bpb.getModule();
                } else {
                    module = null;
                }
                if (Intrinsics.areEqual("RESOURCE", module)) {
                    arrayList.add(obj2);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                InterfaceC2221041Bpb interfaceC2221041Bpb2 = (InterfaceC2221041Bpb) it2.next();
                if (interfaceC2221041Bpb2 instanceof IStorageManagerService.StorageClearScene) {
                    ((IStorageManagerService.StorageClearScene) interfaceC2221041Bpb2).markerClearScene("Caocao");
                }
                if (interfaceC2221041Bpb2 != null) {
                    interfaceC2221041Bpb2.LIZJ();
                }
            }
            return "";
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$818(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String module;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<InterfaceC2221041Bpb> storageList = StorageManagerService.LIZ().getStorageList();
        if (storageList != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : storageList) {
                InterfaceC2221041Bpb interfaceC2221041Bpb = (InterfaceC2221041Bpb) obj2;
                if (interfaceC2221041Bpb != null) {
                    module = interfaceC2221041Bpb.getModule();
                } else {
                    module = null;
                }
                if (Intrinsics.areEqual("CACHE", module)) {
                    arrayList.add(obj2);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                InterfaceC2221041Bpb interfaceC2221041Bpb2 = (InterfaceC2221041Bpb) it2.next();
                if (interfaceC2221041Bpb2 instanceof IStorageManagerService.StorageClearScene) {
                    ((IStorageManagerService.StorageClearScene) interfaceC2221041Bpb2).markerClearScene("Caocao");
                }
                if (interfaceC2221041Bpb2 != null) {
                    interfaceC2221041Bpb2.LIZJ();
                }
            }
        }
        CreativeMonitorExperiment.LIZIZ(3, "clear-cache", "finish clear temp cache with disk manager");
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$906(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        long j;
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("separateActivitySettingRequest fail retryCount:");
        sb.append(ActivitySettingsColdLaunchManager.LIZLLL);
        ALog.i("ActivitySettingsColdLaunchManager", StringBuilderCache.release(sb));
        boolean z = ActivitySettingsColdLaunchManager.LIZ;
        if (ActivitySettingsColdLaunchManager.LIZLLL >= 3) {
            ActivitySettingsColdLaunchManager.LIZ("state_separate_activity_fail");
            KproPopupRequestManager.LIZ().onActivitySettingFailed(throwable);
        } else {
            int i = ActivitySettingsColdLaunchManager.LIZLLL;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            j = Long.MAX_VALUE;
                        } else {
                            j = 20000;
                        }
                    } else {
                        j = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
                    }
                } else {
                    j = 5000;
                }
            } else {
                j = 0;
            }
            ((Handler) ActivitySettingsColdLaunchManager.LJ.getValue()).postDelayed(new Runnable() { // from class: X.0KpM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i2 = ActivitySettingsColdLaunchManager.LIZLLL;
                    boolean z2 = ActivitySettingsColdLaunchManager.LIZ;
                    ActivitySettingsColdLaunchManager.LIZLLL = i2 + 1;
                    Task.callInBackground(new Callable() { // from class: X.0KpL
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            ActivitySettingsColdLaunchManager.LIZIZ();
                            return Unit.INSTANCE;
                        }
                    });
                }
            }, j);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$923(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        String string;
        com.ss.android.ugc.dynamic.network.BaseResponse it = (com.ss.android.ugc.dynamic.network.BaseResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ActivityInfoApi.ActivityInfo activityInfo = (ActivityInfoApi.ActivityInfo) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), (JsonElement) it.getData(), ActivityInfoApi.ActivityInfo.class);
        if (activityInfo == null) {
            activityInfo = new ActivityInfoApi.ActivityInfo("{}", new ActivityInfoApi.CommonConfig(new ActivityInfoApi.TemplateConfig(0, 0, new ActivityInfoApi.ShootConfig(false, false, false, ""), false), new ActivityInfoApi.LynxPkgSchema("", "", "", "", "", ""), false, null, CollectionsKt__CollectionsKt.emptyList(), null, CollectionsKt__CollectionsKt.emptyList()), null);
        }
        JsonElement jsonElement = (JsonElement) it.getData();
        if (jsonElement != null) {
            string = jsonElement.toString();
        } else {
            string = null;
        }
        activityInfo.setActivityString(string);
        activityInfo.setCode(it.getCode());
        activityInfo.setMessage(it.getMessage());
        activityInfo.setShowMessage(it.getShowMessage());
        activityInfo.setData(activityInfo);
        return activityInfo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor(CreationDslKt.infiniEditor(get$arr$(86)));
        creation.setBizData(CreationDslKt.bizData(AFLambdaS362S0000000_9.get$arr$(22)));
        creation.setAlbum(CreationDslKt.album(get$arr$(87)));
        creation.setCamera(CreationDslKt.camera(get$arr$(88)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(get$arr$(89)));
        creation.setFlowConfig(CreationDslKt.flowConfig(get$arr$(92)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Object objCreateFailure;
        JsonElement jsonElement;
        JsonObject jsonObject = (JsonObject) obj;
        Object obj2 = "";
        try {
            objCreateFailure = ((LogPbBean) C1444660naX.LIZIZ.fromJson(jsonObject.get("log_pb").toString(), LogPbBean.class)).getImprId();
            if (objCreateFailure == null) {
                objCreateFailure = "";
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.tab.PlayletTabDataPreloadKt$cacheSkyLightAweme$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = objCreateFailure;
        }
        String str = (String) obj2;
        try {
            JsonArray asJsonArray = jsonObject.getAsJsonArray("series_play_info");
            if (asJsonArray != null) {
                Iterator<JsonElement> it = asJsonArray.iterator();
                while (it.hasNext()) {
                    JsonElement next = it.next();
                    Gson gson = C1444660naX.LIZIZ;
                    JsonObject asJsonObject = next.getAsJsonObject();
                    if (asJsonObject != null) {
                        jsonElement = asJsonObject.get("aweme");
                    } else {
                        jsonElement = null;
                    }
                    Aweme aweme = (Aweme) gson.fromJson(String.valueOf(jsonElement), Aweme.class);
                    aweme.setRequestId(str);
                    AwemeService.LJIJI().LLIIIZ(aweme);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.tab.PlayletTabDataPreloadKt$cacheSkyLightAweme$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        String srcPath = (String) obj;
        AhaUtil.Companion.getClass();
        Intrinsics.checkNotNull(srcPath);
        Bitmap.CompressFormat format = Bitmap.CompressFormat.JPEG;
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(format, "format");
        if (C0HQ8.LJIILL(srcPath) && srcPath.length() != 0) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(srcPath, options);
            int i = options.outWidth;
            int i2 = options.outHeight;
            if (i != i2) {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inPreferredConfig = Bitmap.Config.RGB_565;
                Point point = new Point();
                if (i > i2) {
                    point.set((i - i2) / 2, 0);
                } else {
                    point.set(0, (i2 - i) / 2);
                    i2 = i;
                }
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(srcPath, options2);
                try {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, point.x, point.y, i2, i2, null, false);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.BitmapUtil", "cropImageFileToSquare", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
                }
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.recycle();
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                    C2293861Ejl.LJIILIIL(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, srcPath, format, 90);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, Object obj) {
        List<C0K4P> listLIZ;
        List<C0K4P> listLIZ2;
        long jLongValue;
        int iIntValue;
        BizCellInfoResponse bizCellInfoResponse = (BizCellInfoResponse) obj;
        if (bizCellInfoResponse != null && bizCellInfoResponse.status_code == 0) {
            IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
            Pair[] pairArr = new Pair[2];
            C0K4Q c0k4qLJJLIIIJLJLI = bizCellInfoResponse.LJJLIIIJLJLI();
            if (c0k4qLJJLIIIJLJLI != null) {
                listLIZ = c0k4qLJJLIIIJLJLI.LIZ();
            } else {
                listLIZ = null;
            }
            pairArr[0] = TuplesKt.to("respList", String.valueOf(listLIZ));
            pairArr[1] = TuplesKt.to("freqTime", String.valueOf(bizCellInfoResponse.LJJLIIIJLLLLLLLZ()));
            IMLog2.LJIIJ(iMModuleTag, "BizStickTopCommonAbility_fetchAllBizCellInfoStatus, fetch success", MapsKt__MapsKt.mapOf(pairArr));
            C1750190vXK.LIZ().setLastFetchBizSessionStateTs(System.currentTimeMillis());
            C1750190vXK.LIZ().setBizSessionStateInterval(bizCellInfoResponse.LJJLIIIJLLLLLLLZ());
            C0K4Q c0k4qLJJLIIIJLJLI2 = bizCellInfoResponse.LJJLIIIJLJLI();
            if (c0k4qLJJLIIIJLJLI2 != null && (listLIZ2 = c0k4qLJJLIIIJLJLI2.LIZ()) != null) {
                boolean z = BizStickTopCommonAbility.a;
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ2, 10)), 16));
                Iterator<T> it = listLIZ2.iterator();
                while (true) {
                    String str = "";
                    if (!it.hasNext()) {
                        break;
                    }
                    C0K4P c0k4p = (C0K4P) it.next();
                    String strLIZ = c0k4p.LIZ();
                    if (strLIZ != null) {
                        str = strLIZ;
                    }
                    Integer numLIZLLL = c0k4p.LIZLLL();
                    if (numLIZLLL != null) {
                        iIntValue = numLIZLLL.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    Pair pair = TuplesKt.to(str, Integer.valueOf(iIntValue));
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                ConcurrentHashMap<String, Integer> concurrentHashMap = BizStickTopCommonAbility.f;
                concurrentHashMap.clear();
                if (!linkedHashMap.isEmpty()) {
                    concurrentHashMap.putAll(linkedHashMap);
                }
                try {
                    C1750190vXK.LIZ().setBizSessionStickTopStatus(linkedHashMap);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.bizCell.stickTop.BizStickTopCommonAbility", "updateKevaStickTopData", "java/lang/Throwable", ProfileManager.VERSION);
                    IMLog2.LIZJ(IMModuleTag.SESSION_LIST, O.C("updateKevaStickTopData1 error: ", th.getMessage()));
                }
                boolean z2 = BizStickTopCommonAbility.a;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ2, 10)), 16));
                Iterator<T> it2 = listLIZ2.iterator();
                while (true) {
                    long jLongValue2 = 0;
                    if (!it2.hasNext()) {
                        break;
                    }
                    C0K4P c0k4p2 = (C0K4P) it2.next();
                    String strLIZ2 = c0k4p2.LIZ();
                    if (strLIZ2 == null) {
                        strLIZ2 = "";
                    }
                    Long lLIZIZ = c0k4p2.LIZIZ();
                    if (lLIZIZ != null) {
                        jLongValue2 = lLIZIZ.longValue();
                    }
                    Pair pair2 = TuplesKt.to(strLIZ2, Long.valueOf(jLongValue2));
                    linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
                }
                ConcurrentHashMap<String, Long> concurrentHashMap2 = BizStickTopCommonAbility.g;
                concurrentHashMap2.clear();
                if (!linkedHashMap2.isEmpty()) {
                    concurrentHashMap2.putAll(linkedHashMap2);
                }
                try {
                    C1750190vXK.LIZ().setBizSessionDeleteStatus(linkedHashMap2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.ut.bizCell.stickTop.BizStickTopCommonAbility", "updateKevaDeleteSessionData", "java/lang/Throwable", ProfileManager.VERSION);
                    IMLog2.LIZJ(IMModuleTag.SESSION_LIST, O.C("updateKevaDeleteSessionData error: ", th2.getMessage()));
                }
                boolean z3 = BizStickTopCommonAbility.a;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ2, 10)), 16));
                for (C0K4P c0k4p3 : listLIZ2) {
                    String strLIZ3 = c0k4p3.LIZ();
                    if (strLIZ3 == null) {
                        strLIZ3 = "";
                    }
                    Long lLIZJ = c0k4p3.LIZJ();
                    if (lLIZJ != null) {
                        jLongValue = lLIZJ.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    Pair pair3 = TuplesKt.to(strLIZ3, Long.valueOf(jLongValue));
                    linkedHashMap3.put(pair3.getFirst(), pair3.getSecond());
                }
                ConcurrentHashMap<String, Long> concurrentHashMap3 = BizStickTopCommonAbility.h;
                concurrentHashMap3.clear();
                if (true ^ linkedHashMap3.isEmpty()) {
                    concurrentHashMap3.putAll(linkedHashMap3);
                }
                try {
                    C1750190vXK.LIZ().setBizSessionHideStatus(linkedHashMap3);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.i.sd.ut.bizCell.stickTop.BizStickTopCommonAbility", "updateKevaHideSessionData", "java/lang/Throwable", ProfileManager.VERSION);
                    IMLog2.LIZJ(IMModuleTag.SESSION_LIST, O.C("updateKevaHideSessionData error: ", th3.getMessage()));
                }
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ2, 10));
                Iterator<T> it3 = listLIZ2.iterator();
                while (it3.hasNext()) {
                    arrayList.add(((C0K4P) it3.next()).LIZ());
                }
                BusinessSessionStickTopManager.LIZLLL(arrayList);
                ExternalSessionStickTopManager.LIZJ(arrayList);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00fe A[EDGE_INSN: B:113:0x00fe->B:43:0x00fe BREAK  A[LOOP:0: B:7:0x0030->B:115:?]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$863(kotlin.jvm.internal.AFLambdaS365S0000000_12 r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 691
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS365S0000000_12.invoke$863(kotlin.jvm.internal.AFLambdaS365S0000000_12, java.lang.Object):java.lang.Object");
    }
}
