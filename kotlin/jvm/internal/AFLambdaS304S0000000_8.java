package kotlin.jvm.internal;

import X.AbstractC372720Ecd;
import X.C09H3;
import X.C0EQU;
import X.C0ERO;
import X.C0EU8;
import X.C0F3Q;
import X.C0F58;
import X.C0F5R;
import X.C0FB9;
import X.C0FBA;
import X.C0FFT;
import X.C0FFU;
import X.C0FI7;
import X.C0FID;
import X.C0FIG;
import X.C0FO6;
import X.C0FQE;
import X.C0FRK;
import X.C0FRL;
import X.C0FRM;
import X.C0FRW;
import X.C0FSB;
import X.C0FU2;
import X.C0FX6;
import X.C0MDM;
import X.C114J;
import X.C1388370m7k;
import X.C1740710vI2;
import X.C1787870wW6;
import X.C1831510xeU;
import X.C2309421FLd;
import X.C368330EPk;
import X.C371080EZz;
import X.C371301Po;
import X.C372560EcN;
import X.C372840Ecp;
import X.C372850Ecq;
import X.C372860Ecr;
import X.C373320Edb;
import X.C373350Ede;
import X.C373360Edf;
import X.C373410Edk;
import X.C373690EeC;
import X.C373770EeK;
import X.C374270Ef8;
import X.C374560Efb;
import X.C376650Eiy;
import X.C376760Ej9;
import X.C376950EjS;
import X.C377320Ek3;
import X.C377370Ek8;
import X.C377450EkG;
import X.C377490EkK;
import X.C377660Ekb;
import X.C377740Ekj;
import X.C377860Ekv;
import X.C377870Ekw;
import X.C378020ElB;
import X.C378490Elw;
import X.C378710EmI;
import X.C378780EmP;
import X.C378800EmR;
import X.C378850EmW;
import X.C378870EmY;
import X.C378920Emd;
import X.C378940Emf;
import X.C379050Emq;
import X.C379310EnG;
import X.C379670Enq;
import X.C379820Eo5;
import X.C380480Ep9;
import X.C380940Ept;
import X.C380990Epy;
import X.C381030Eq2;
import X.C381130EqC;
import X.C381380Eqb;
import X.C381850ErM;
import X.C381900ErR;
import X.C382180Ert;
import X.C382920Et5;
import X.C383650EuG;
import X.C383660EuH;
import X.C383990Euo;
import X.C384040Eut;
import X.C384090Euy;
import X.C384700Evx;
import X.C384780Ew5;
import X.C385940Exx;
import X.C386750EzG;
import X.C387160Ezv;
import X.C388820F6f;
import X.C389440F8p;
import X.C390610FDc;
import X.C393560FOl;
import X.C393690FOy;
import X.C393710FPa;
import X.C394910FTq;
import X.C396000FXv;
import X.C396230FYs;
import X.C398430Fd0;
import X.C398660FdN;
import X.C504350JjS;
import X.InterfaceC372740Ecf;
import X.InterfaceC374260Ef7;
import X.InterfaceC378880EmZ;
import X.InterfaceC378950Emg;
import X.InterfaceC383120EtP;
import X.InterfaceC383980Eun;
import X.InterfaceC385140Ewf;
import X.InterfaceC385180Ewj;
import X.InterfaceC390180FBl;
import Y.AConsumerS96S0100000_8;
import Y.AFunctionS442S0100000_8;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Looper;
import android.view.Choreographer;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material.ColorsKt;
import androidx.compose.material.ElevationOverlayKt;
import androidx.compose.material.TypographyKt;
import androidx.compose.material.ripple.RippleThemeKt;
import androidx.compose.runtime.DefaultChoreographerFrameClock;
import androidx.compose.runtime.SdkStubsFallbackFrameClock$withFrameNanos$2;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.AndroidUiDispatcher;
import androidx.compose.ui.platform.AndroidUiDispatcher$Companion$Main$2$dispatcher$1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.core.os.HandlerCompat;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteEditOperationState;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetAction;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.enhance.HangoutWidget22Action;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.gallery.HangoutWidget44Action;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.summary.HangoutWidget42Action;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetUtils;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.keva.Keva;
import com.bytedance.kmp.ab.KmpABManagerKt;
import com.bytedance.kmp.live.ug.livetab.experiment.LiveTabSkyLightTopLabelConfig;
import com.bytedance.kmp.live.ug.livetab.experiment.LiveTabSkyLightTopLabelSetting;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.filecache.path.PathProviders;
import com.bytedance.oscar.filecache.service.FileCacheService;
import com.bytedance.oscar.filecache.strategy.TriggerType;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.im.platform.PlatformAbility;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizlogic.imcontact.data.privacy.BlockIMUserDataElementSourceKt;
import com.ss.android.ugc.aweme.bizlogic.imcontact.data.privacy.NotOtherShowIMUserDataElementSourceKt;
import com.ss.android.ugc.aweme.bizlogic.imcontact.data.privacy.NotSeeIMUserDataElementSourceKt;
import com.ss.android.ugc.aweme.bizlogic.imcontact.data.privacy.ReverseBlockIMUserDataElementSourceKt;
import com.ss.android.ugc.aweme.bizlogic.imcontact.pack.IMUserPackService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.audioemoji.AudioEmojiRepository;
import com.ss.android.ugc.aweme.emoji.audioemoji.AudioEmojiRepository$tabStateFlow$2$1;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuApi;
import com.ss.android.ugc.aweme.feed.exp.FamiliarFeedDeteriorationUnreadDotLess;
import com.ss.android.ugc.aweme.feed.exp.FamiliarFeedDeteriorationUnreadDotMore;
import com.ss.android.ugc.aweme.feed.utils.BlockInteractionPopupAPI;
import com.ss.android.ugc.aweme.feedback.PlayerFeedbackKmpDialogFragment;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder;
import com.ss.android.ugc.aweme.groot.questionnaire.api.QuestionApi;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ab.CommonSubscribeDemotionConfig;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ab.CommonSubscribeOptimizeConfig;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.api.CommonSubscribeApi;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.CommonSubscribeChangeObserverManager;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelBubbleAB;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.abtest.GroupUpgradeConfig;
import com.ss.android.ugc.aweme.im.abtest.ImAutoSearchSettings;
import com.ss.android.ugc.aweme.im.abtest.ImGroupUpgradeSetting;
import com.ss.android.ugc.aweme.im.business.chat.localmsg.config.setting.GroupAssistantAINoticeConfigModel;
import com.ss.android.ugc.aweme.im.business.chat.localmsg.config.setting.IMGroupAssistantAINoticeSettings;
import com.ss.android.ugc.aweme.im.group.api.exp.IMPublicGroupAgreementSetting;
import com.ss.android.ugc.aweme.im.group.api.exp.ImGroupInviteStateSetting;
import com.ss.android.ugc.aweme.im.group.api.exp.ImPickerGroupAbExp;
import com.ss.android.ugc.aweme.im.group.api.exp.StateConfig;
import com.ss.android.ugc.aweme.im.group.impl.business.create.api.CreateGroupApi;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.GroupAnnounceConfigModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.GroupAssistantAIAutoTalkConfigModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.GroupAssistantAIConfigModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.GroupAssistantAIGreetingConfigModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.GroupAssistantAIGrowthConfigModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.GroupAssistantAISummaryConfigModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.IMGroupAnnounceSettings;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.IMGroupAssistantAIAutoTalkSettings;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.IMGroupAssistantAIGreetingSettings;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.IMGroupAssistantAIGrowthSettings;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.IMGroupAssistantAIGuideSettings;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.IMGroupAssistantAISummarySettings;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.ImGroupDissolveSettings;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.vh.AIAddAIDoubleViewHolder;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.vh.AIBlockTitleViewHolder;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.vh.AIDetailViewHolder;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.vh.AIDisabledHeaderViewHolder;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.vh.AIMemberViewHolder;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.vh.AISettingViewHolder;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.vh.AIUseGuideHolder;
import com.ss.android.ugc.aweme.im.group.impl.common.settings.IMGroupAIManageBgSettings;
import com.ss.android.ugc.aweme.im.profileswitch.IMGuideMayaSwitchAccountAlertDialogConfigSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMClearMsgSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.MangoAIPhase2Setting;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberActiveTagModel;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactMigrateUCExperimentsV2;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.exp.ContactMigrateUCDiffReportSettings;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.exp.ContactMigrateUCSampleRateSettings;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.exp.IMContactWriteInterceptSettings;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMSmallEmojiRecentUseOpt;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMReduceRecommendGlobalTextExp;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.streak.fake.config.ConsecutiveChatFakeChatConfig;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import com.ss.android.ugc.aweme.interaction.clonex.service.ICloneXApi;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.localize.LocalizeSettingsService;
import com.ss.android.ugc.aweme.localize.biz.follow.LocalizeFollowEntity;
import com.ss.android.ugc.aweme.localize.biz.imbizinfo.ContactMigrateUCSettings;
import com.ss.android.ugc.aweme.localize.biz.imbizinfo.IMContactUCAndroidSettings;
import com.ss.android.ugc.aweme.localize.biz.imbizinfo.LocalizeImBizInfoEntity;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeCoroutineTools;
import com.ss.android.ugc.aweme.localize.core.access.DefaultLocalizeBaseEntity;
import com.ss.android.ugc.aweme.localize.core.access.TableConfigHelper;
import com.ss.android.ugc.aweme.localize.data.network.ILocalizeNetApi;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import com.ss.android.ugc.aweme.localize.service.init.DataMigrate;
import com.ss.android.ugc.aweme.localize.service.init.LocalizeLaunchTask;
import com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService;
import com.ss.android.ugc.aweme.localize.service.tabledefine.SyncMode;
import com.ss.android.ugc.aweme.localize.settings.LocalizeDataLocalModifySettings;
import com.ss.android.ugc.aweme.localize.settings.LocalizeDataMigrateEnable;
import com.ss.android.ugc.aweme.localize.storage.model.LocalizeException;
import com.ss.android.ugc.aweme.mate.common.guide.MateGuideCardSettings;
import com.ss.android.ugc.aweme.mate.experiment.MateExpValueWsObserver;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.logic.EcVideoInfoDiskCache;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.FlowerLruCache;
import com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineApi;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.profile.experiment.BackgroundMaskSettings;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.mention.privacy.IMentionItemPrivacyService;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.comment.api.ProfileCollectUserInfoApi;
import com.ss.android.ugc.aweme.property.AICreationCreateProcessOptDownloadEffectCoverConfig;
import com.ss.android.ugc.aweme.relation.mate.list.MateListNetAPi;
import com.ss.android.ugc.aweme.service.RelationDebugServiceImpl$testDeletePinyin$1;
import com.ss.android.ugc.aweme.service.RelationDebugServiceImpl$testWritePinyin$1;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabApi;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialrelation.pack.config.ClientUserPackSettings;
import com.ss.android.ugc.aweme.socialrelation.pack.core.PackThreadPool;
import com.ss.android.ugc.aweme.socialrelation.read.biz.friend.FriendListDataProvider$respToString$str$1;
import com.ss.android.ugc.aweme.socialrelation.read.query.LocalizedDataSupportNetworkQueryImpl;
import com.ss.android.ugc.aweme.socialrelation.relation.friend.SRFriendListSortBy;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteAwemeApiRx;
import com.ss.android.ugc.aweme.usercenter.experiment.LocalDataCenterSettings;
import com.ss.android.ugc.aweme.usercenter.experiment.LocalizeConfigDowngradeNewArchSettings;
import com.ss.android.ugc.aweme.usercenter.experiment.TableExpiredTimeConfig;
import com.ss.android.ugc.aweme.usercenter.experiment.UserCenterAndroidDowngradeSettings;
import com.ss.android.ugc.aweme.usercenter.experiment.UserCenterConfigDowngradeSettings;
import com.ss.android.ugc.aweme.usercenter.experiment.UserCenterTableExpiredTimeExp;
import com.ss.android.ugc.aweme.usercenter.internal.logic.UCReportManager;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.MixRowData;
import com.ss.android.ugc.aweme.usercenter.internal.net.IUserCenterApi;
import com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorageIns;
import com.ss.android.ugc.aweme.usercenter.internal.sync.UCDataSyncManager;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UCCoroutineTools;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.usercenter.model.MateIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.MateModel;
import com.ss.android.ugc.aweme.usercenter.model.PrivacyIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.RequestSource;
import com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.mob.bus.MobClickBus;
import com.ss.android.ugc.tools.mob.bus.MobClickBus$subject$1$1$1;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import java.io.File;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KClass;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.JsonKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes54.dex */
public class AFLambdaS304S0000000_8 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(410);
    public final int $t;

    public static AFLambdaS304S0000000_8 get$arr$(int i) {
        AFLambdaS304S0000000_8 aFLambdaS304S0000000_8 = (AFLambdaS304S0000000_8) arr$.get(i);
        if (aFLambdaS304S0000000_8 != null) {
            return aFLambdaS304S0000000_8;
        }
        arr$.compareAndSet(i, null, new AFLambdaS304S0000000_8(i));
        return (AFLambdaS304S0000000_8) arr$.get(i);
    }

    public static final Object invoke$57(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return null;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            case 79:
                return invoke$79(this);
            case 80:
                return invoke$80(this);
            case 81:
                return invoke$81(this);
            case 82:
                return invoke$82(this);
            case 83:
                return invoke$83(this);
            case 84:
                return invoke$84(this);
            case 85:
                return invoke$85(this);
            case 86:
                return invoke$86(this);
            case 87:
                return invoke$87(this);
            case 88:
                return invoke$88(this);
            case 89:
                return invoke$89(this);
            case 90:
                return invoke$90(this);
            case 91:
                return invoke$91(this);
            case 92:
                return invoke$92(this);
            case 93:
                return invoke$93(this);
            case 94:
                return invoke$94(this);
            case 95:
                return invoke$95(this);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this);
            case 97:
                return invoke$97(this);
            case 98:
                return invoke$98(this);
            case 99:
                return invoke$99(this);
            case 100:
                return invoke$100(this);
            case 101:
                return invoke$101(this);
            case 102:
                return invoke$102(this);
            case 103:
                return invoke$103(this);
            case 104:
                return invoke$104(this);
            case 105:
                return invoke$105(this);
            case 106:
                return invoke$106(this);
            case 107:
                return invoke$107(this);
            case 108:
                return invoke$108(this);
            case 109:
                return invoke$109(this);
            case 110:
                return invoke$110(this);
            case 111:
                return invoke$111(this);
            case 112:
                return invoke$112(this);
            case 113:
                return invoke$113(this);
            case 114:
                return invoke$114(this);
            case 115:
                return invoke$115(this);
            case 116:
                return invoke$116(this);
            case 117:
                return invoke$117(this);
            case 118:
                return invoke$118(this);
            case 119:
                return invoke$119(this);
            case 120:
                return invoke$120(this);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this);
            case 122:
                return invoke$122(this);
            case 123:
                return invoke$123(this);
            case 124:
                return invoke$124(this);
            case 125:
                return invoke$125(this);
            case 126:
                return invoke$126(this);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this);
            case 128:
                return invoke$128(this);
            case 129:
                return invoke$129(this);
            case 130:
                return invoke$130(this);
            case 131:
                return invoke$131(this);
            case 132:
                return invoke$132(this);
            case 133:
                return invoke$133(this);
            case 134:
                return invoke$134(this);
            case 135:
                return invoke$135(this);
            case 136:
                return invoke$136(this);
            case 137:
                return invoke$137(this);
            case 138:
                return invoke$138(this);
            case 139:
                return invoke$139(this);
            case 140:
                return invoke$140(this);
            case 141:
                return invoke$141(this);
            case 142:
                return invoke$142(this);
            case 143:
                return invoke$143(this);
            case 144:
                return invoke$144(this);
            case 145:
                return invoke$145(this);
            case 146:
                return invoke$146(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this);
            case 148:
                return invoke$148(this);
            case 149:
                return invoke$149(this);
            case 150:
                return invoke$150(this);
            case 151:
                return invoke$151(this);
            case 152:
                return invoke$152(this);
            case 153:
                return invoke$153(this);
            case 154:
                return invoke$154(this);
            case 155:
                return invoke$155(this);
            case 156:
                return invoke$156(this);
            case 157:
                return invoke$157(this);
            case 158:
                return invoke$158(this);
            case 159:
                return invoke$159(this);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this);
            case 161:
                return invoke$161(this);
            case 162:
                return invoke$162(this);
            case 163:
                return invoke$163(this);
            case 164:
                return invoke$164(this);
            case 165:
                return invoke$165(this);
            case 166:
                return invoke$166(this);
            case 167:
                return invoke$167(this);
            case 168:
                return invoke$168(this);
            case 169:
                return invoke$169(this);
            case 170:
                return invoke$170(this);
            case 171:
                return invoke$171(this);
            case 172:
                return invoke$172(this);
            case 173:
                return invoke$173(this);
            case 174:
                return invoke$174(this);
            case 175:
                return invoke$175(this);
            case 176:
                return invoke$176(this);
            case 177:
                return invoke$177(this);
            case 178:
                return invoke$178(this);
            case 179:
                return invoke$179(this);
            case 180:
                return invoke$180(this);
            case 181:
                return invoke$181(this);
            case 182:
                return invoke$182(this);
            case 183:
                return invoke$183(this);
            case 184:
                return invoke$184(this);
            case 185:
                return invoke$185(this);
            case 186:
                return invoke$186(this);
            case 187:
                return invoke$187(this);
            case 188:
                return invoke$188(this);
            case 189:
                return invoke$189(this);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this);
            case 191:
                return invoke$191(this);
            case 192:
                return invoke$192(this);
            case 193:
                return invoke$193(this);
            case 194:
                return invoke$194(this);
            case 195:
                return invoke$195(this);
            case 196:
                return invoke$196(this);
            case 197:
                return invoke$197(this);
            case 198:
                return invoke$198(this);
            case 199:
                return invoke$199(this);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this);
            case 201:
                return invoke$201(this);
            case 202:
                return invoke$202(this);
            case 203:
                return invoke$203(this);
            case 204:
                return invoke$204(this);
            case 205:
                return invoke$205(this);
            case 206:
                return invoke$206(this);
            case 207:
                return invoke$207(this);
            case 208:
                return invoke$208(this);
            case 209:
                return invoke$209(this);
            case 210:
                return invoke$210(this);
            case 211:
                return invoke$211(this);
            case 212:
                return invoke$212(this);
            case 213:
                return invoke$213(this);
            case 214:
                return invoke$214(this);
            case 215:
                return invoke$215(this);
            case 216:
                return invoke$216(this);
            case 217:
                return invoke$217(this);
            case 218:
                return invoke$218(this);
            case 219:
                return invoke$219(this);
            case 220:
                return invoke$220(this);
            case 221:
                return invoke$221(this);
            case 222:
                return invoke$222(this);
            case 223:
                return invoke$223(this);
            case 224:
                return invoke$224(this);
            case 225:
                return invoke$225(this);
            case 226:
                return invoke$226(this);
            case 227:
                return invoke$227(this);
            case 228:
                return invoke$228(this);
            case 229:
                return invoke$229(this);
            case 230:
                return invoke$230(this);
            case 231:
                return invoke$231(this);
            case 232:
                return invoke$232(this);
            case 233:
                return invoke$233(this);
            case 234:
                return invoke$234(this);
            case 235:
                return invoke$235(this);
            case 236:
                return invoke$236(this);
            case 237:
                return invoke$237(this);
            case 238:
                return invoke$238(this);
            case 239:
                return invoke$239(this);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this);
            case 241:
                return invoke$241(this);
            case 242:
                return invoke$242(this);
            case 243:
                return invoke$243(this);
            case 244:
                return invoke$244(this);
            case 245:
                return invoke$245(this);
            case 246:
                return invoke$246(this);
            case 247:
                return invoke$247(this);
            case 248:
                return invoke$248(this);
            case 249:
                return invoke$249(this);
            case 250:
                return invoke$250(this);
            case 251:
                return invoke$251(this);
            case 252:
                return invoke$252(this);
            case 253:
                return invoke$253(this);
            case 254:
                return invoke$254(this);
            case 255:
                return invoke$255(this);
            case 256:
                return invoke$256(this);
            case 257:
                return invoke$257(this);
            case 258:
                return invoke$258(this);
            case 259:
                return invoke$259(this);
            case 260:
                return invoke$260(this);
            case 261:
                return invoke$261(this);
            case 262:
                return invoke$262(this);
            case 263:
                return invoke$263(this);
            case 264:
                return invoke$264(this);
            case 265:
                return invoke$265(this);
            case 266:
                return invoke$266(this);
            case 267:
                return invoke$267(this);
            case 268:
                return invoke$268(this);
            case 269:
                return invoke$269(this);
            case 270:
                return invoke$270(this);
            case 271:
                return invoke$271(this);
            case 272:
                return invoke$272(this);
            case 273:
                return invoke$273(this);
            case 274:
                return invoke$274(this);
            case 275:
                return invoke$275(this);
            case 276:
                return invoke$276(this);
            case 277:
                return invoke$277(this);
            case 278:
                return invoke$278(this);
            case 279:
                return invoke$279(this);
            case 280:
                return invoke$280(this);
            case 281:
                return invoke$281(this);
            case 282:
                return invoke$282(this);
            case 283:
                return invoke$283(this);
            case 284:
                return invoke$284(this);
            case 285:
                return invoke$285(this);
            case 286:
                return invoke$286(this);
            case 287:
                return invoke$287(this);
            case 288:
                return invoke$288(this);
            case 289:
                return invoke$289(this);
            case 290:
                return invoke$290(this);
            case 291:
                return invoke$291(this);
            case 292:
                return invoke$292(this);
            case 293:
                return invoke$293(this);
            case 294:
                return invoke$294(this);
            case 295:
                return invoke$295(this);
            case 296:
                return invoke$296(this);
            case 297:
                return invoke$297(this);
            case 298:
                return invoke$298(this);
            case 299:
                return invoke$299(this);
            case 300:
                return invoke$300(this);
            case 301:
                return invoke$301(this);
            case 302:
                return invoke$302(this);
            case 303:
                return invoke$303(this);
            case 304:
                return invoke$304(this);
            case 305:
                return invoke$305(this);
            case 306:
                return invoke$306(this);
            case 307:
                return invoke$307(this);
            case 308:
                return invoke$308(this);
            case 309:
                return invoke$309(this);
            case 310:
                return invoke$310(this);
            case 311:
                return invoke$311(this);
            case 312:
                return invoke$312(this);
            case 313:
                return invoke$313(this);
            case 314:
                return invoke$314(this);
            case 315:
                return invoke$315(this);
            case 316:
                return invoke$316(this);
            case 317:
                return invoke$317(this);
            case 318:
                return invoke$318(this);
            case 319:
                return invoke$319(this);
            case 320:
                return invoke$320(this);
            case 321:
                return invoke$321(this);
            case 322:
                return invoke$322(this);
            case 323:
                return invoke$323(this);
            case 324:
                return invoke$324(this);
            case 325:
                return invoke$325(this);
            case 326:
                return invoke$326(this);
            case 327:
                return invoke$327(this);
            case 328:
                return invoke$328(this);
            case 329:
                return invoke$329(this);
            case 330:
                return invoke$330(this);
            case 331:
                return invoke$331(this);
            case 332:
                return invoke$332(this);
            case 333:
                return invoke$333(this);
            case 334:
                return invoke$334(this);
            case 335:
                return invoke$335(this);
            case 336:
                return invoke$336(this);
            case 337:
                return invoke$337(this);
            case 338:
                return invoke$338(this);
            case 339:
                return invoke$339(this);
            case 340:
                return invoke$340(this);
            case 341:
                return invoke$341(this);
            case 342:
                return invoke$342(this);
            case 343:
                return invoke$343(this);
            case 344:
                return invoke$344(this);
            case 345:
                return invoke$345(this);
            case 346:
                return invoke$346(this);
            case 347:
                return invoke$347(this);
            case 348:
                return invoke$348(this);
            case 349:
                return invoke$349(this);
            case 350:
                return invoke$350(this);
            case 351:
                return invoke$351(this);
            case 352:
                return invoke$352(this);
            case 353:
                return invoke$353(this);
            case 354:
                return invoke$354(this);
            case 355:
                return invoke$355(this);
            case 356:
                return invoke$356(this);
            case 357:
                return invoke$357(this);
            case 358:
                return invoke$358(this);
            case 359:
                return invoke$359(this);
            case 360:
                return invoke$360(this);
            case 361:
                return invoke$361(this);
            case 362:
                return invoke$362(this);
            case 363:
                return invoke$363(this);
            case 364:
                return invoke$364(this);
            case 365:
                return invoke$365(this);
            case 366:
                return invoke$366(this);
            case 367:
                return invoke$367(this);
            case 368:
                return invoke$368(this);
            case 369:
                return invoke$369(this);
            case 370:
                return invoke$370(this);
            case 371:
                return invoke$371(this);
            case 372:
                return invoke$372(this);
            case 373:
                return invoke$373(this);
            case 374:
                return invoke$374(this);
            case 375:
                return invoke$375(this);
            case 376:
                return invoke$376(this);
            case 377:
                return invoke$377(this);
            case 378:
                return invoke$378(this);
            case 379:
                return invoke$379(this);
            case 380:
                return invoke$380(this);
            case 381:
                return invoke$381(this);
            case 382:
                return invoke$382(this);
            case 383:
                return invoke$383(this);
            case 384:
                return invoke$384(this);
            case 385:
                return invoke$385(this);
            case 386:
                return invoke$386(this);
            case 387:
                return invoke$387(this);
            case 388:
                return invoke$388(this);
            case 389:
                return invoke$389(this);
            case 390:
                return invoke$390(this);
            case 391:
                return invoke$391(this);
            case 392:
                return invoke$392(this);
            case 393:
                return invoke$393(this);
            case 394:
                return invoke$394(this);
            case 395:
                return invoke$395(this);
            case 396:
                return invoke$396(this);
            case 397:
                return invoke$397(this);
            case 398:
                return invoke$398(this);
            case 399:
                return invoke$399(this);
            case 400:
                return invoke$400(this);
            case 401:
                return invoke$401(this);
            case 402:
                return invoke$402(this);
            case 403:
                return invoke$403(this);
            case 404:
                return invoke$404(this);
            case 405:
                return invoke$405(this);
            case 406:
                return invoke$406(this);
            case 407:
                return invoke$407(this);
            case 408:
                return invoke$408(this);
            case 409:
                return invoke$409(this);
            default:
                return null;
        }
    }

    /* renamed from: invoke-D9Ej5fM$1, reason: not valid java name */
    public final float m3081invokeD9Ej5fM$1() {
        return 0;
    }

    /* renamed from: invoke-0d7_KjU$0, reason: not valid java name */
    public final long m3080invoke0d7_KjU$0() {
        int i = C0FBA.LJIIIIZZ;
        return C0FBA.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return C388820F6f.f;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C0F5R() { // from class: X.0F55
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0F5R
            public final long LIZ(long j, float f, C0F5S c0f5s, int i) {
                float f2;
                float f3;
                C0F58 c0f58LIZ = C0F5M.LIZ(c0f5s);
                if (Float.compare(f, 0) > 0 && !((Boolean) c0f58LIZ.LJIIL.getValue()).booleanValue()) {
                    C385940Exx c385940Exx = ElevationOverlayKt.LIZ;
                    long jLIZ = C0FBA.LIZ(C0FBA.LIZIZ(ColorsKt.LIZ(j, c0f5s), ((((float) Math.log(f + 1)) * 4.5f) + 2.0f) / 100.0f), C0FBA.LJ(j));
                    float fLIZJ = C0FBA.LIZJ(j);
                    float fLIZJ2 = C0FBA.LIZJ(jLIZ);
                    float f4 = 1.0f - fLIZJ2;
                    float f5 = (fLIZJ * f4) + fLIZJ2;
                    float fLJI = C0FBA.LJI(jLIZ);
                    float fLJI2 = C0FBA.LJI(j);
                    float f6 = 0.0f;
                    if (f5 == 0.0f) {
                        f2 = 0.0f;
                    } else {
                        f2 = ((fLJI * fLIZJ2) + ((fLJI2 * fLIZJ) * f4)) / f5;
                    }
                    float fLJFF = C0FBA.LJFF(jLIZ);
                    float fLJFF2 = C0FBA.LJFF(j);
                    if (f5 == 0.0f) {
                        f3 = 0.0f;
                    } else {
                        f3 = ((fLJFF * fLIZJ2) + ((fLJFF2 * fLIZJ) * f4)) / f5;
                    }
                    float fLIZLLL = C0FBA.LIZLLL(jLIZ);
                    float fLIZLLL2 = C0FBA.LIZLLL(j);
                    if (f5 != 0.0f) {
                        f6 = ((fLIZLLL * fLIZJ2) + ((fLIZLLL2 * fLIZJ) * f4)) / f5;
                    }
                    return C0FB9.LIZ(f2, f3, f6, f5, C0FBA.LJ(j));
                }
                return j;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return TypographyKt.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new InterfaceC385140Ewf() { // from class: X.0Ewg
            @Override // X.InterfaceC385140Ewf
            public final long LIZ(C0F5S c0f5s) {
                c0f5s.LJIILJJIL(2042140174);
                C385160Ewh c385160Ewh = InterfaceC385140Ewf.LIZ;
                long j = C0FBA.LIZIZ;
                c385160Ewh.getClass();
                C0FB9.LJI(j);
                c0f5s.LJJIJIIJI();
                return j;
            }

            @Override // X.InterfaceC385140Ewf
            public final C370930EZk LIZIZ(C0F5S c0f5s) {
                C370930EZk c370930EZk;
                c0f5s.LJIILJJIL(-1629816343);
                C385160Ewh c385160Ewh = InterfaceC385140Ewf.LIZ;
                long j = C0FBA.LIZIZ;
                c385160Ewh.getClass();
                if (C0FB9.LJI(j) > 0.5d) {
                    c370930EZk = RippleThemeKt.LIZIZ;
                } else {
                    c370930EZk = RippleThemeKt.LIZJ;
                }
                c0f5s.LJJIJIIJI();
                return c370930EZk;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new InterfaceC385180Ewj() { // from class: X.0Ewa
            /* JADX WARN: Removed duplicated region for block: B:6:0x002c  */
            @Override // X.InterfaceC385180Ewj
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.InterfaceC386920EzX LIZ(X.C0EYV r6, X.C0F5S r7) {
                /*
                    r5 = this;
                    r0 = 1683566979(0x64593183, float:1.6026045E22)
                    r7.LJIILJJIL(r0)
                    r0 = 0
                    X.0974 r4 = X.C385080EwZ.LIZ(r6, r7, r0)
                    X.0974 r3 = X.C385070EwY.LIZ(r6, r7, r0)
                    X.0974 r2 = X.C385060EwX.LIZ(r6, r7, r0)
                    r0 = 1157296644(0x44faf204, float:2007.563)
                    r7.LJIILJJIL(r0)
                    boolean r0 = r7.LJIIJJI(r6)
                    java.lang.Object r1 = r7.LJII()
                    if (r0 != 0) goto L2c
                    X.0F5X r0 = X.C0F5S.LIZ
                    r0.getClass()
                    X.0F5Y r0 = X.C0F5X.LIZIZ
                    if (r1 != r0) goto L34
                L2c:
                    X.0EeO r1 = new X.0EeO
                    r1.<init>(r4, r3, r2)
                    r7.LJIILIIL(r1)
                L34:
                    r7.LJJIJIIJI()
                    X.0EeO r1 = (X.C373810EeO) r1
                    r7.LJJIJIIJI()
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C385090Ewa.LIZ(X.0EYV, X.0F5S):X.0EzX");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new Comparator() { // from class: X.0Eqy
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int iIntValue;
                int iIntValue2;
                int iIntValue3;
                String lowerCase;
                Integer activeDays;
                Integer activeDays2;
                Integer activeDays3;
                Integer activeDays4;
                IMMember iMMember = (IMMember) obj;
                IMMember iMMember2 = (IMMember) obj2;
                int iIntValue4 = 0;
                if (iMMember.getActiveInfo() == null && iMMember2.getActiveInfo() == null) {
                    return 0;
                }
                if (iMMember.getActiveInfo() != null) {
                    if (iMMember2.getActiveInfo() != null) {
                        GroupMemberActiveTagModel activeInfo = iMMember.getActiveInfo();
                        if (activeInfo != null && (activeDays4 = activeInfo.getActiveDays()) != null) {
                            iIntValue = activeDays4.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        GroupMemberActiveTagModel activeInfo2 = iMMember2.getActiveInfo();
                        if (activeInfo2 != null && (activeDays3 = activeInfo2.getActiveDays()) != null) {
                            iIntValue2 = activeDays3.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        if (iIntValue >= iIntValue2) {
                            GroupMemberActiveTagModel activeInfo3 = iMMember.getActiveInfo();
                            if (activeInfo3 != null && (activeDays2 = activeInfo3.getActiveDays()) != null) {
                                iIntValue3 = activeDays2.intValue();
                            } else {
                                iIntValue3 = 0;
                            }
                            GroupMemberActiveTagModel activeInfo4 = iMMember2.getActiveInfo();
                            if (activeInfo4 != null && (activeDays = activeInfo4.getActiveDays()) != null) {
                                iIntValue4 = activeDays.intValue();
                            }
                            if (iIntValue3 <= iIntValue4) {
                                String strLJ = C194978119x.LJ(iMMember.getDisplayName());
                                String lowerCase2 = "0";
                                if (strLJ == null) {
                                    lowerCase = "0";
                                } else {
                                    Locale locale = Locale.getDefault();
                                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                                    lowerCase = strLJ.toLowerCase(locale);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                }
                                String strLJ2 = C194978119x.LJ(iMMember2.getDisplayName());
                                if (strLJ2 != null) {
                                    Locale locale2 = Locale.getDefault();
                                    Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                                    lowerCase2 = strLJ2.toLowerCase(locale2);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                }
                                return lowerCase.compareTo(lowerCase2);
                            }
                            return -1;
                        }
                        return 1;
                    }
                    return -1;
                }
                return 1;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new Runnable() { // from class: com.ss.android.ugc.aweme.live.multiprocess.LiveDaemonServiceHelper$bindServiceRunnable$2$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(null), 2, null);
            }

            @DebugMetadata(c = "com.ss.android.ugc.aweme.live.multiprocess.LiveDaemonServiceHelper$bindServiceRunnable$2$1$1", f = "LiveDaemonServiceHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.live.multiprocess.LiveDaemonServiceHelper$bindServiceRunnable$2$1$1, reason: invalid class name */
            /* loaded from: classes3.dex */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public int label;

                public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (!LiveDaemonServiceHelper.LJII) {
                            ALogger.i("LiveDaemonServiceHelper", "thread stop bind service, exit room");
                        } else if (LiveDaemonServiceHelper.LIZ > 3) {
                            ALogger.i("LiveDaemonServiceHelper", "retry three time");
                        } else {
                            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                            Intent intent = new Intent();
                            intent.setClassName(applicationContext, "com.ss.android.ugc.aweme.live.multiprocess.LiveDaemonService");
                            boolean zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(applicationContext, intent, (ServiceConnection) LiveDaemonServiceHelper.LIZLLL.getValue(), 1);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("bind service result:");
                            sb.append(zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService);
                            ALogger.i("LiveDaemonServiceHelper", StringBuilderCache.release(sb));
                            LiveDaemonServiceHelper.LJIIIIZZ = false;
                            LiveDaemonServiceHelper.LIZ().postDelayed((Runnable) LiveDaemonServiceHelper.LJFF.getValue(), 30000L);
                            LiveDaemonServiceHelper.LIZ++;
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new WsDataReceiveListener() { // from class: X.0ErG
            @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
            public final void onReceiveMsg(WsDataHolder it) {
                Intrinsics.checkNotNullParameter(it, "it");
                byte[] payload = it.getWsChannelMsg().getPayload();
                if (payload != null) {
                    int iIntValue = 0;
                    if (payload.length != 0) {
                        try {
                            String str = new String(payload, Charsets.UTF_8);
                            RelationLog.i("mate_exp_value_ws_observer", "receive wsdata, ".concat(str));
                            MateExpValueWsObserver.LIZ.getClass();
                            Integer numLIZ = MateExpValueWsObserver.LIZ(str);
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            if (numLIZ != null) {
                                iIntValue = numLIZ.intValue();
                            }
                            eventMapBuilderNewBuilder.appendParam("is_hit_mate", iIntValue);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("mate_hit_long_connect", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.experiment.MateExpValueWsObserver", "com.ss.android.ugc.aweme.mate.experiment.MateExpValueWsObserver$receiverListener$2$1", "onReceiveMsg", "(Lcom/ss/android/ugc/aweme/frontier/ws/model/WsDataHolder;)V", "0");
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.ex.MateExpValueWsObserver$receiverListener$2$1", "orec1ms", "java/lang/Exception", ProfileManager.VERSION);
                            String message = e.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            RelationLog.LIZ("mate_exp_value_ws_observer", message);
                            return;
                        }
                    }
                }
                RelationLog.LIZ("mate_exp_value_ws_observer", "receive wsdata, empty");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return "read follow table failed";
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new WsDataReceiveListener() { // from class: X.0Epk
            @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
            public final void onReceiveMsg(WsDataHolder it) {
                Intrinsics.checkNotNullParameter(it, "it");
                byte[] payload = it.getWsChannelMsg().getPayload();
                if (payload != null && payload.length != 0) {
                    try {
                        String str = new String(payload, Charsets.UTF_8);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("receive wsdata, ");
                        sb.append(str);
                        C379350EnK.LIZIZ(StringBuilderCache.release(sb));
                        C379110Emw.LIZ(str);
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.use.in.ne.UserCenterObserverManager$receiverListener$2$1", "orec1ms", "java/lang/Exception", ProfileManager.VERSION);
                        String message = e.getMessage();
                        String strSubstring = ExceptionsKt__ExceptionsKt.stackTraceToString(e).substring(0, Math.min(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, ExceptionsKt__ExceptionsKt.stackTraceToString(e).length()));
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        C381440Eqh.LIZIZ(message, strSubstring);
                        return;
                    }
                }
                C379350EnK.LIZIZ("receive wsdata, empty");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return "DEFAULT_TEST_TAG";
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return C389440F8p.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return "handlerError catch Exception";
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return "Adjust renderNodeKey is empty";
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return "doMergeFields:data fields not found";
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return "是空adjust  需要回滚，不再执行后续的Pipe";
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return TextSelectionColorsKt.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return "match_vo是空map，配置出错";
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return "updateList is null or empty 无需处理，直接返回true执行下一个pipe";
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return "matchVO没有找到任何一个匹配节点，判定adjust失败";
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return "执行adjust-update_list成功";
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return "执行adjust-data_merge/payload成功";
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return "filter执行遭遇表达式异常或者值不为Boolean，adjust整体失败";
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return "不满足所有的filter规则，但不一定是错误；不继续往下执行数据更新，返回true去继续执行下面的事件";
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return "满足所有的filter规则，可以执行adjust";
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return "没有匹配到任何一个节点";
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return "onReceiveSliceEvent, extra is null, can't get origin render data";
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return "onReceiveSliceEvent, render data in extra is null, can't get origin render data";
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return "onReceiveSliceEvent, renderNode data in extra is null, can't get origin renderNode data";
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return "SliceYataRender init";
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return "SliceYataRender init end";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS304S0000000_8(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Float.valueOf(1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new InterfaceC372740Ecf() { // from class: X.0Xe8
            @Override // X.InterfaceC372740Ecf
            public final String LIZ(String str, boolean z) {
                FileCacheService.LJI.getClass();
                Context context = FileCacheService.LIZJ;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appContext");
                }
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = null;
                if (z) {
                    PathProviders.LIZJ.getClass();
                    try {
                        fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.os.filecache.pat.PathProviders", "gfipat", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir == null) {
                        fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
                        Intrinsics.checkExpressionValueIsNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, "context.filesDir");
                    }
                } else {
                    PathProviders.LIZJ.getClass();
                    try {
                        fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.os.filecache.pat.PathProviders", "getCachePath", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir == null) {
                        fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
                        Intrinsics.checkExpressionValueIsNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, "context.cacheDir");
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                String absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.getAbsolutePath();
                Intrinsics.checkExpressionValueIsNotNull(absolutePath, "root.absolutePath");
                sb.append(C857780Xe9.LIZ(absolutePath));
                sb.append(str);
                return C857780Xe9.LIZ(StringBuilderCache.release(sb));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        final TriggerType triggerType = TriggerType.FETCH;
        return new AbstractC372720Ecd(triggerType) { // from class: X.0Ece
            @Override // X.AbstractC372720Ecd
            public final Unit LIZ(String str) {
                return Unit.INSTANCE;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return IMUserPackService.LIZ(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return StateFlowKt.MutableStateFlow(new InterfaceC374260Ef7() { // from class: X.0Ef6
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new Object() { // from class: X.0FCL
            public final C0FI8 LIZ;
            public final C0FI8 LIZIZ;
            public final C0FI8 LIZJ;
            public final C0FI8 LIZLLL;
            public final C0FI8 LJ;
            public final C0FI8 LJFF;
            public final C0FI8 LJI;
            public final C0FI8 LJII;
            public final C0FI8 LJIIIIZZ;
            public final C0FI8 LJIIIZ;
            public final C0FI8 LJIIJ;
            public final C0FI8 LJIIJJI;
            public final C0FI8 LJIIL;

            public final int hashCode() {
                return (((((((((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode();
            }

            public final String toString() {
                return "Typography(h1=" + this.LIZ + ", h2=" + this.LIZIZ + ", h3=" + this.LIZJ + ", h4=" + this.LIZLLL + ", h5=" + this.LJ + ", h6=" + this.LJFF + ", subtitle1=" + this.LJI + ", subtitle2=" + this.LJII + ", body1=" + this.LJIIIIZZ + ", body2=" + this.LJIIIZ + ", button=" + this.LJIIJ + ", caption=" + this.LJIIJJI + ", overline=" + this.LJIIL + ')';
            }

            {
                C0FOZ c0foz = C0FOV.a;
                C0FI8 c0fi8 = TypographyKt.LIZ;
                C387540F1h c387540F1h = C387540F1h.g;
                C0FI8 c0fi8LIZ = C0FI8.LIZ(16646009, C0FIE.LIZJ(96), C0FIE.LIZ(-1.5d), C0FIE.LIZJ(112), null, c0fi8, null, null, c387540F1h, null, null);
                C0FI8 c0fi8LIZ2 = C0FI8.LIZ(16646009, C0FIE.LIZJ(60), C0FIE.LIZ(-0.5d), C0FIE.LIZJ(72), null, c0fi8, null, null, c387540F1h, null, null);
                C387540F1h c387540F1h2 = C387540F1h.h;
                C0FI8 c0fi8LIZ3 = C0FI8.LIZ(16646009, C0FIE.LIZJ(48), C0FIE.LIZJ(0), C0FIE.LIZJ(56), null, c0fi8, null, null, c387540F1h2, null, null);
                C0FI8 c0fi8LIZ4 = C0FI8.LIZ(16646009, C0FIE.LIZJ(34), C0FIE.LIZ(0.25d), C0FIE.LIZJ(36), null, c0fi8, null, null, c387540F1h2, null, null);
                C0FI8 c0fi8LIZ5 = C0FI8.LIZ(16646009, C0FIE.LIZJ(24), C0FIE.LIZJ(0), C0FIE.LIZJ(24), null, c0fi8, null, null, c387540F1h2, null, null);
                C387540F1h c387540F1h3 = C387540F1h.i;
                C0FI8 c0fi8LIZ6 = C0FI8.LIZ(16646009, C0FIE.LIZJ(20), C0FIE.LIZ(0.15d), C0FIE.LIZJ(24), null, c0fi8, null, null, c387540F1h3, null, null);
                C0FI8 c0fi8LIZ7 = C0FI8.LIZ(16646009, C0FIE.LIZJ(16), C0FIE.LIZ(0.15d), C0FIE.LIZJ(24), null, c0fi8, null, null, c387540F1h2, null, null);
                C0FI8 c0fi8LIZ8 = C0FI8.LIZ(16646009, C0FIE.LIZJ(14), C0FIE.LIZ(0.1d), C0FIE.LIZJ(24), null, c0fi8, null, null, c387540F1h3, null, null);
                C0FI8 c0fi8LIZ9 = C0FI8.LIZ(16646009, C0FIE.LIZJ(16), C0FIE.LIZ(0.5d), C0FIE.LIZJ(24), null, c0fi8, null, null, c387540F1h2, null, null);
                C0FI8 c0fi8LIZ10 = C0FI8.LIZ(16646009, C0FIE.LIZJ(14), C0FIE.LIZ(0.25d), C0FIE.LIZJ(20), null, c0fi8, null, null, c387540F1h2, null, null);
                C0FI8 c0fi8LIZ11 = C0FI8.LIZ(16646009, C0FIE.LIZJ(14), C0FIE.LIZ(1.25d), C0FIE.LIZJ(16), null, c0fi8, null, null, c387540F1h3, null, null);
                C0FI8 c0fi8LIZ12 = C0FI8.LIZ(16646009, C0FIE.LIZJ(12), C0FIE.LIZ(0.4d), C0FIE.LIZJ(16), null, c0fi8, null, null, c387540F1h2, null, null);
                C0FI8 c0fi8LIZ13 = C0FI8.LIZ(16646009, C0FIE.LIZJ(10), C0FIE.LIZ(1.5d), C0FIE.LIZJ(16), null, c0fi8, null, null, c387540F1h2, null, null);
                C0FI8 c0fi8LIZ14 = TypographyKt.LIZ(c0fi8LIZ, c0foz);
                C0FI8 c0fi8LIZ15 = TypographyKt.LIZ(c0fi8LIZ2, c0foz);
                C0FI8 c0fi8LIZ16 = TypographyKt.LIZ(c0fi8LIZ3, c0foz);
                C0FI8 c0fi8LIZ17 = TypographyKt.LIZ(c0fi8LIZ4, c0foz);
                C0FI8 c0fi8LIZ18 = TypographyKt.LIZ(c0fi8LIZ5, c0foz);
                C0FI8 c0fi8LIZ19 = TypographyKt.LIZ(c0fi8LIZ6, c0foz);
                C0FI8 c0fi8LIZ20 = TypographyKt.LIZ(c0fi8LIZ7, c0foz);
                C0FI8 c0fi8LIZ21 = TypographyKt.LIZ(c0fi8LIZ8, c0foz);
                C0FI8 c0fi8LIZ22 = TypographyKt.LIZ(c0fi8LIZ9, c0foz);
                C0FI8 c0fi8LIZ23 = TypographyKt.LIZ(c0fi8LIZ10, c0foz);
                C0FI8 c0fi8LIZ24 = TypographyKt.LIZ(c0fi8LIZ11, c0foz);
                C0FI8 c0fi8LIZ25 = TypographyKt.LIZ(c0fi8LIZ12, c0foz);
                C0FI8 c0fi8LIZ26 = TypographyKt.LIZ(c0fi8LIZ13, c0foz);
                this.LIZ = c0fi8LIZ14;
                this.LIZIZ = c0fi8LIZ15;
                this.LIZJ = c0fi8LIZ16;
                this.LIZLLL = c0fi8LIZ17;
                this.LJ = c0fi8LIZ18;
                this.LJFF = c0fi8LIZ19;
                this.LJI = c0fi8LIZ20;
                this.LJII = c0fi8LIZ21;
                this.LJIIIIZZ = c0fi8LIZ22;
                this.LJIIIZ = c0fi8LIZ23;
                this.LJIIJ = c0fi8LIZ24;
                this.LJIIJJI = c0fi8LIZ25;
                this.LJIIL = c0fi8LIZ26;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0FCL)) {
                    return false;
                }
                C0FCL c0fcl = (C0FCL) obj;
                if (Intrinsics.areEqual(this.LIZ, c0fcl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0fcl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0fcl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0fcl.LIZLLL) && Intrinsics.areEqual(this.LJ, c0fcl.LJ) && Intrinsics.areEqual(this.LJFF, c0fcl.LJFF) && Intrinsics.areEqual(this.LJI, c0fcl.LJI) && Intrinsics.areEqual(this.LJII, c0fcl.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0fcl.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0fcl.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0fcl.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0fcl.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0fcl.LJIIL)) {
                    return true;
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C0FRK("list_mutual");
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        Lazy lazy = CommonSubscribeChangeObserverManager.LIZ;
        return new InterfaceC390180FBl() { // from class: X.0FUm
            @Override // X.InterfaceC390180FBl
            public final void LIZ(C389910FAk info) throws JSONException {
                JSONArray jSONArray;
                Intrinsics.checkNotNullParameter(info, "info");
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                Object obj = info.LIZ;
                if (obj == null) {
                    obj = "";
                }
                jSONObject.put("serviceAccountId", obj);
                jSONObject.put("subscribeStatus", info.LIZIZ);
                jSONObject.put("disturbStatus", info.LIZJ);
                List<C389930FAm> list = info.LIZLLL;
                if (list != null) {
                    jSONArray = new JSONArray();
                    for (C389930FAm c389930FAm : list) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("subcategoryId", c389930FAm.LIZ);
                        jSONObject2.put("subcategoryName", c389930FAm.LIZIZ);
                        jSONObject2.put("channelId", c389930FAm.LIZJ);
                        jSONObject2.put("subscribeStatus", c389930FAm.LIZLLL);
                        jSONArray.put(jSONObject2);
                    }
                } else {
                    jSONArray = null;
                }
                jSONObject.put("subcategorySubscribeInfos", jSONArray);
                EventCenter.enqueueEvent(new Event("mainArch.commonSubscribeStatusDidChange", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new SaveableStateHolderImpl(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C2309421FLd();
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C2309421FLd();
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("subscribe_success_panel_frequency", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C394910FTq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C394910FTq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C394910FTq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C394910FTq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C394910FTq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C394910FTq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C394910FTq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C394910FTq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C394910FTq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C394910FTq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C394910FTq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C394910FTq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C394910FTq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C394910FTq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C394910FTq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return C0EU8.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C0FSB() { // from class: X.0FS8
            {
                LLLLIL(C390970FEm.class, AISettingViewHolder.d);
                LLLLIL(C390960FEl.class, AIBlockTitleViewHolder.b);
                LLLLIL(C394240FRb.class, AIDetailViewHolder.f);
                LLLLIL(C390990FEo.class, AIDisabledHeaderViewHolder.c);
                LLLLIL(C394570FSi.class, AIAddAIDoubleViewHolder.f);
                LLLLIL(C394590FSk.class, AIMemberViewHolder.h);
                LLLLIL(C390980FEn.class, AIUseGuideHolder.b);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new SecureRandom();
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new SecureRandom();
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return 15;
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C0F3Q();
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new SecureRandom();
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new SecureRandom();
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new SecureRandom();
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C376950EjS("common");
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C376950EjS("default");
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new LayoutNode(false, 3, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C377660Ekb();
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C377450EkG(2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new ReentrantReadWriteLock();
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C377490EkK();
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C377450EkG(3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return C378020ElB.LIZIZ.getAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return C378020ElB.LIZIZ.settings();
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new LocalizeLaunchTask();
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new DataMigrate();
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Float.valueOf(0.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Keva.getRepo("mate_dynamic_status_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C382920Et5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C390610FDc();
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return C372560EcN.LIZ(null, "mate_search");
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return StateFlowKt.MutableStateFlow(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C387160Ezv();
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        AndroidCompositionLocals_androidKt.LIZIZ("LocalConfiguration");
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CukaieManifest.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new EcVideoInfoDiskCache();
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        AndroidCompositionLocals_androidKt.LIZIZ("LocalContext");
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        C0FFU.w1.getClass();
        return C0FFT.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        C0FFU.w1.getClass();
        return C0FFT.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        AndroidCompositionLocals_androidKt.LIZIZ("LocalImageVectorCache");
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new PlayerFeedbackKmpDialogFragment();
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        AndroidCompositionLocals_androidKt.LIZIZ("LocalLifecycleOwner");
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        AndroidCompositionLocals_androidKt.LIZIZ("LocalSavedStateRegistryOwner");
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new SecureRandom();
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new LocalizedDataSupportNetworkQueryImpl(new InterfaceC383120EtP<C381850ErM, C381900ErR>() { // from class: X.0ErL
            @Override // X.InterfaceC383120EtP
            public final String getDataTag() {
                return "friend_list";
            }

            @Override // X.InterfaceC383120EtP
            public final Object LIZIZ(C381860ErN param) {
                Intrinsics.checkNotNullParameter(param, "param");
                throw new RuntimeException("not support");
            }

            @Override // X.InterfaceC383120EtP
            public final String LIZLLL(C381900ErR c381900ErR) {
                List<? extends User> list;
                C381900ErR c381900ErR2 = c381900ErR;
                if (c381900ErR2 != null && (list = c381900ErR2.LIZ) != null && !list.isEmpty()) {
                    return CollectionsKt___CollectionsKt.joinToString$default(list.subList(0, Math.min(50, list.size())), null, "[", "]", 0, null, (FriendListDataProvider$respToString$str$1) new Function1<User, CharSequence>() { // from class: com.ss.android.ugc.aweme.socialrelation.read.biz.friend.FriendListDataProvider$respToString$str$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ CharSequence invoke(User user) {
                            User it = user;
                            Intrinsics.checkNotNullParameter(it, "it");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append('(');
                            sb.append(it.getUid());
                            sb.append(')');
                            return StringBuilderCache.release(sb);
                        }
                    }, 25, null);
                }
                return "";
            }

            @Override // X.InterfaceC383120EtP
            public final Observable<C381900ErR> LIZ(AbstractC381960ErX abstractC381960ErX) {
                C381850ErM param = (C381850ErM) abstractC381960ErX;
                Intrinsics.checkNotNullParameter(param, "param");
                C381950ErW c381950ErW = param.LIZLLL;
                if (c381950ErW == null) {
                    Observable<C381900ErR> observableError = Observable.error(new RuntimeException("netParam invalid"));
                    Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
                    return observableError;
                }
                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(ApiTable.Friend, ApiTable.BasicUser);
                if (param.LIZIZ) {
                    listMutableListOf.add(ApiTable.CloseFriend);
                }
                Observable<C381900ErR> map = C381700Er7.LIZIZ.LJFF(new C379600Enj(RequestSource.SOCIAL_PLATFORM, listMutableListOf)).doOnNext(new AConsumerS96S0100000_8(AFLambdaS356S0000000_4.get$arr$(579), 32)).flatMap(new AFunctionS442S0100000_8(new ALambdaS481S0200000_8(param, c381950ErW, 102), 8)).flatMap(new AFunctionS442S0100000_8(new ALambdaS892S0100000_8(param, 368), 8)).map(new AFunctionS442S0100000_8((Function1) AFLambdaS360S0000000_8.get$arr$(300), 8));
                Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                return map;
            }

            @Override // X.InterfaceC383120EtP
            public final C381900ErR LIZJ(AbstractC381960ErX abstractC381960ErX) throws Throwable {
                UserCenterResponse userCenterResponse;
                C381850ErM param = (C381850ErM) abstractC381960ErX;
                Intrinsics.checkNotNullParameter(param, "param");
                C379460EnV c379460EnVLIZ = C379470EnW.LIZ();
                int i = 0;
                c379460EnVLIZ.LIZLLL = false;
                c379460EnVLIZ.LIZ(CollectionsKt__CollectionsJVMKt.listOf(new C379380EnN(ApiTable.BasicUser, true, false)));
                List<String> listLIZLLL = C19391710n2.LIZIZ.LJJIIZI().LIZLLL();
                SRFriendListSortBy sRFriendListSortBy = param.LIZJ;
                SRFriendListSortBy sRFriendListSortBy2 = SRFriendListSortBy.AFFINITY;
                if (sRFriendListSortBy == sRFriendListSortBy2 && (!listLIZLLL.isEmpty())) {
                    userCenterResponse = (UserCenterResponse) C381700Er7.LIZIZ.LJIIIZ().LIZ(listLIZLLL, true, false, param.LIZIZ).get();
                } else {
                    if (param.LIZJ == sRFriendListSortBy2) {
                        i = 1;
                    }
                    userCenterResponse = (UserCenterResponse) C381700Er7.LIZIZ.LJIIIZ().LJ(c379460EnVLIZ, i).get();
                }
                if (!userCenterResponse.isSuccess()) {
                    Throwable throwable = userCenterResponse.getThrowable();
                    if (throwable == null) {
                        throw new RuntimeException("error");
                    }
                    throw throwable;
                }
                List<User> result = C379680Enr.LIZ(userCenterResponse).getResult();
                if (result == null) {
                    result = CollectionsKt__CollectionsKt.emptyList();
                }
                C381900ErR c381900ErR = new C381900ErR();
                Intrinsics.checkNotNullParameter(result, "<set-?>");
                c381900ErR.LIZ = result;
                Intrinsics.checkNotNullParameter(listLIZLLL, "<set-?>");
                c381900ErR.LIZIZ = listLIZLLL;
                return c381900ErR;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C377860Ekv("friend_count");
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C374560Efb("");
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        AndroidCompositionLocals_androidKt.LIZIZ("LocalView");
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C1787870wW6();
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C1388370m7k(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C379820Eo5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C379820Eo5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C379820Eo5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C379820Eo5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C379820Eo5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C379820Eo5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C379820Eo5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C379820Eo5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C379820Eo5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C379820Eo5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C379820Eo5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C379820Eo5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C379820Eo5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C379820Eo5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        CompositionLocalsKt.LIZIZ("LocalAutofillTree");
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C379820Eo5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        CompositionLocalsKt.LIZIZ("LocalClipboardManager");
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return TableStorageIns.LIZ.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return TableStorageIns.LIZ.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return TableStorageIns.LIZ.LJIIIIZZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return TableStorageIns.LIZ.LJIIIIZZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C371080EZz();
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        CompositionLocalsKt.LIZIZ("LocalDensity");
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        CompositionLocalsKt.LIZIZ("LocalFocusManager");
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        CompositionLocalsKt.LIZIZ("LocalFontFamilyResolver");
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        CompositionLocalsKt.LIZIZ("LocalFontLoader");
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        CompositionLocalsKt.LIZIZ("LocalHapticFeedback");
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        CompositionLocalsKt.LIZIZ("LocalInputManager");
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        CompositionLocalsKt.LIZIZ("LocalLayoutDirection");
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        CompositionLocalsKt.LIZIZ("LocalTextToolbar");
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        CompositionLocalsKt.LIZIZ("LocalUriHandler");
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        CompositionLocalsKt.LIZIZ("LocalViewConfiguration");
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        CompositionLocalsKt.LIZIZ("LocalWindowInfo");
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return UUID.randomUUID();
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Float.valueOf(1.0f);
    }

    public static /* synthetic */ Object invoke$10(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C0FBA(aFLambdaS304S0000000_8.m3080invoke0d7_KjU$0());
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return JsonKt.Json$default(null, AFLambdaS360S0000000_8.get$arr$(153), 1, null);
    }

    public static /* synthetic */ Object invoke$11(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C386750EzG(aFLambdaS304S0000000_8.m3081invokeD9Ej5fM$1());
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        boolean z = false;
        return new C114J(true, z, z, z, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        boolean z = false;
        return new C114J(z, z, z, true, 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        boolean z = false;
        return new C114J(z, z, true, z, 27);
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        boolean z = false;
        return new C114J(z, true, z, z, 29);
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return ABManager.getInstance().getStringValue(true, "contact_force_full_sync_version", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"user", "im_biz_info", "follow"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        String str = IMUserPackService.LIZ;
        return IMUserPackService.LIZ(CollectionsKt__CollectionsKt.emptyList());
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(ABIMSmallEmojiRecentUseOpt.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("user_center_keep_alive_connection_disable", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        DanmakuApi.LIZ.getClass();
        return C398430Fd0.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        DanmakuApi.LIZ.getClass();
        return C398430Fd0.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return AFLambdaS421S0000000_8.get$arr$(83);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != null) {
            return DefaultChoreographerFrameClock.a;
        }
        return new C0FO6() { // from class: X.0FO9
            @Override // kotlin.coroutines.CoroutineContext.Element
            public final CoroutineContext.Key getKey() {
                return C0FO6.LIZLLL;
            }

            @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
            public final <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
                return (E) CoroutineContext.Element.DefaultImpls.get(this, key);
            }

            @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
            public final CoroutineContext minusKey(CoroutineContext.Key<?> key) {
                return CoroutineContext.Element.DefaultImpls.minusKey(this, key);
            }

            @Override // kotlin.coroutines.CoroutineContext
            public final CoroutineContext plus(CoroutineContext coroutineContext) {
                return CoroutineContext.Element.DefaultImpls.plus(this, coroutineContext);
            }

            @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
            public final <R> R fold(R r, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
                return (R) CoroutineContext.Element.DefaultImpls.fold(this, r, function2);
            }

            @Override // X.C0FO6
            public final Object LIZ(Continuation continuation, Function1 function1) {
                return BuildersKt.withContext(Dispatchers.getMain(), new SdkStubsFallbackFrameClock$withFrameNanos$2(function1, null), continuation);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CommonSubscribePanelTaskManager$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(IFoldCommonServiceDelegate.INSTANCE.isFoldDevice());
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return IMUser.Companion.fromUser(C0FQE.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return IMUser.Companion.fromUser(C0FQE.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return IMUser.Companion.fromUser(C0FQE.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return (CreateGroupApi) C1831510xeU.LIZ(CreateGroupApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(C0FRW.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new LayoutNode(true, 2, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveDaemonServiceHelper$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("imuser_migrate_uc_assemble_pinyin", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("uc_table_im_biz_info_enable", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("localize_user_table_pinyin_column_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        Lazy lazy = TableConfigHelper.LIZ;
        return new C376760Ej9("", DefaultLocalizeBaseEntity.class, SyncMode.Single, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return SetsKt__SetsKt.setOf((Object[]) new String[]{SyncSampleEntry.TYPE, FetchV3Method.METHOD_GET});
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"deleted", "sync_time", "modify_time"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return C377370Ek8.LIZ(new LocalizeException("empty impl", -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return C377370Ek8.LIZ(new LocalizeException("empty impl", -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("localize_data_data_migrate_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("mate_application_unfold_count", 6));
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new PsmIdentifier(33554806, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new FlowerLruCache("cloud_album_decrypt_file", CameraPositionSearchWaitTime.DEFAULT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new FlowerLruCache("cloud_album_encrypt_file", 50);
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault());
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return StateFlowKt.MutableStateFlow(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return (IMentionItemPrivacyService) C09H3.LIZ(IMentionItemPrivacyService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("qr_code_update_flash_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchTool$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return StateFlowKt.MutableStateFlow(Integer.valueOf(C373350Ede.LIZIZ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return (FamiliarRecommendTabApi) C09H3.LIZ(FamiliarRecommendTabApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return (C384090Euy) ClientUserPackSettings.LIZJ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Integer.valueOf(Runtime.getRuntime().availableProcessors());
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        RecentDeleteAwemeApiRx.LIZ.getClass();
        return C504350JjS.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        RecentDeleteAwemeApiRx.LIZ.getClass();
        return C504350JjS.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        RecentDeleteAwemeApiRx.LIZ.getClass();
        return C504350JjS.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("uc_table_block_enable", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("uc_table_close_friend_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("uc_table_familiar_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("uc_table_friend_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("uc_table_not_other_show_enable", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("uc_table_not_show_enable", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("uc_table_reverse_block_enable", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("uc_table_reverse_not_other_show_enable", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("uc_table_user_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("user_center_check_db_after_lock_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("user_center_global_lock_enable", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new PsmIdentifier(20229, 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("uc_table_familiar_confidence_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("uc_table_mate_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("uc_table_user_v2_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        C0FIG c0fig = C0FID.LIZ;
        long j = C0FI7.LIZLLL;
        c0fig.getClass();
        return C0FIG.LIZ(j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        "CompositionLocal LocalLifecycleOwner not present".toString();
        throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("fix_uc_contact_fts_query_user_limit", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault());
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault());
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault());
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SDKManager$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new NoteEditOperationState(Unit.INSTANCE, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new NoteEditOperationState(null, Unit.INSTANCE, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new NoteEditOperationState(null, null, Unit.INSTANCE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new BaseHangoutWidgetAction[]{HangoutWidget22Action.l, HangoutWidget42Action.l, HangoutWidget44Action.l});
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        C384780Ew5 c384780Ew5 = C384780Ew5.LIZIZ;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(LiveTabSkyLightTopLabelConfig.class);
        LiveTabSkyLightTopLabelConfig liveTabSkyLightTopLabelConfig = LiveTabSkyLightTopLabelSetting.LIZ;
        LiveTabSkyLightTopLabelConfig liveTabSkyLightTopLabelConfig2 = (LiveTabSkyLightTopLabelConfig) KmpABManagerKt.LIZ(c384780Ew5, "live_tab_skylight_top_label_setting", orCreateKotlinClass, liveTabSkyLightTopLabelConfig);
        if (liveTabSkyLightTopLabelConfig2 != null) {
            return liveTabSkyLightTopLabelConfig2;
        }
        return liveTabSkyLightTopLabelConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "网络错误", null, null, 0, true, null, false, 220, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        IMProxy.get().getContactService().LJ().LIZIZ();
        return new InterfaceC378880EmZ() { // from class: X.115q
            @Override // X.InterfaceC378880EmZ
            public final void LIZ(User from, LocalizeImBizInfoEntity to) {
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
                to.setUid(from.getUid());
                to.setWebcastSpInfo(from.getWebcastSpInfo());
                List<Long> roleIds = from.getRoleIds();
                if (roleIds != null && !roleIds.isEmpty()) {
                    to.setRoleIds(from.getRoleIds());
                }
                to.setImageExempt(from.isImageExempt());
                to.setRoleTag(from.getRoleTag());
            }

            @Override // X.InterfaceC378880EmZ
            public final void LIZIZ(InterfaceC375520Eh9 to, InterfaceC378910Emc from) {
                List<Long> mutableList;
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
                if (!(from instanceof LocalizeImBizInfoEntity) || !(to instanceof IMUser)) {
                    return;
                }
                IMUser iMUser = (IMUser) to;
                LocalizeImBizInfoEntity localizeImBizInfoEntity = (LocalizeImBizInfoEntity) from;
                iMUser.setUid(localizeImBizInfoEntity.getUid());
                iMUser.setAiDoubleAscriptionSecUid(localizeImBizInfoEntity.getAiDoubleAscriptionSecUid());
                iMUser.setImActiveLevel(localizeImBizInfoEntity.getImActiveLevel());
                iMUser.setAiDoubleSecUid(localizeImBizInfoEntity.getAiDoubleSecUid());
                iMUser.setAiSingleChat(localizeImBizInfoEntity.getAiSingleChat());
                iMUser.setWebcastSpInfo(localizeImBizInfoEntity.getWebcastSpInfo());
                iMUser.setEnterprise(localizeImBizInfoEntity.getHasEAccountRole());
                List<Long> roleIds = localizeImBizInfoEntity.getRoleIds();
                if (roleIds != null) {
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) roleIds);
                } else {
                    mutableList = null;
                }
                iMUser.setRoleIds(mutableList);
                iMUser.setImageExempt(localizeImBizInfoEntity.isImageExempt());
                iMUser.setRoleTag(localizeImBizInfoEntity.getRoleTag());
                iMUser.setAiAliasNickName(localizeImBizInfoEntity.getAiAliasNickName());
                iMUser.setAiFormatData(localizeImBizInfoEntity.getAiFormatData());
                iMUser.setAiSignature(localizeImBizInfoEntity.getAiSignature());
                iMUser.setLastUpdateUserLabelInfoTime(localizeImBizInfoEntity.getLastUpdateUserLabelInfoTime());
                iMUser.setOverSeaUser(localizeImBizInfoEntity.isOverSeaUser());
                iMUser.setShareStatus(localizeImBizInfoEntity.getShareStatus());
                iMUser.setBlessEndTime(localizeImBizInfoEntity.getBlessEndTime());
                iMUser.setAiDoubleMain(localizeImBizInfoEntity.isAiDoubleMain());
                iMUser.setBotExtraInfo(localizeImBizInfoEntity.getBotExtraInfo());
            }

            @Override // X.InterfaceC378880EmZ
            public final void LIZJ(InterfaceC375520Eh9 from, InterfaceC378910Emc to) {
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
                if (!(from instanceof IMUser) || !(to instanceof LocalizeImBizInfoEntity)) {
                    return;
                }
                LocalizeImBizInfoEntity localizeImBizInfoEntity = (LocalizeImBizInfoEntity) to;
                IMUser iMUser = (IMUser) from;
                localizeImBizInfoEntity.setUid(iMUser.getUid());
                localizeImBizInfoEntity.setAiSingleChat(iMUser.getAiSingleChat());
                localizeImBizInfoEntity.setWebcastSpInfo(iMUser.getWebcastSpInfo());
                localizeImBizInfoEntity.setHasEAccountRole(iMUser.isEnterprise());
                localizeImBizInfoEntity.setRoleIds(iMUser.getRoleIds());
                localizeImBizInfoEntity.setImageExempt(iMUser.isImageExempt());
                localizeImBizInfoEntity.setRoleTag(iMUser.getRoleTag());
                localizeImBizInfoEntity.setAiDoubleAscriptionSecUid(iMUser.getAiDoubleAscriptionSecUid());
                localizeImBizInfoEntity.setImActiveLevel(iMUser.getImActiveLevel());
                localizeImBizInfoEntity.setAiDoubleSecUid(iMUser.getAiDoubleSecUid());
                localizeImBizInfoEntity.setAiAliasNickName(iMUser.getAiAliasNickName());
                localizeImBizInfoEntity.setAiFormatData(iMUser.getAiFormatData());
                localizeImBizInfoEntity.setAiSignature(iMUser.getAiSignature());
                localizeImBizInfoEntity.setLastUpdateUserLabelInfoTime(iMUser.getLastUpdateUserLabelInfoTime());
                localizeImBizInfoEntity.setOverSeaUser(iMUser.isOverSeaUser());
                localizeImBizInfoEntity.setShareStatus(iMUser.getShareStatus());
                localizeImBizInfoEntity.setBlessEndTime(iMUser.getBlessEndTime());
                localizeImBizInfoEntity.setAiDoubleMain(iMUser.isAiDoubleMain());
                localizeImBizInfoEntity.setBotExtraInfo(iMUser.getBotExtraInfo());
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C381130EqC(ApiTable.Block, "block", get$arr$(114));
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C381130EqC(ApiTable.NotOtherShow, "not_other_show", get$arr$(116));
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C381130EqC(ApiTable.NotShow, "not_see", get$arr$(118));
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return new C381130EqC(ApiTable.ReverseBlock, "reverse_block", get$arr$(120));
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("close_friends_moment_color_ring_ttl", 259200L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C373770EeK(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_upload_sticker_decode_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "danmaku_activity_platform_enabled", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "danmaku_mask_v2_disable_compute", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "danmaku_mask_v2_drop_frame", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "danmaku_mask_v2_keep_frame", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "danmaku_publish_show_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "lpp_nav_mini_min_num", 31744, 4));
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return (BlockInteractionPopupAPI) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(BlockInteractionPopupAPI.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "questionnaire_large_font_adapt", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        QuestionApi.Companion companion = QuestionApi.Companion.LIZ;
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(QuestionApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (QuestionApi) objCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        ABManager aBManager = ABManager.getInstance();
        C0EQU c0equ = CommonSubscribeDemotionConfig.LIZ;
        C0EQU c0equ2 = (C0EQU) aBManager.getValueSafely(true, "common_subscribe_demotion_config", 31744, C0EQU.class, c0equ);
        if (c0equ2 != null) {
            return c0equ2;
        }
        return c0equ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "common_subscribe_manane_page_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "common_subscribe_mob_thread_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        ABManager aBManager = ABManager.getInstance();
        C0ERO c0ero = CommonSubscribeOptimizeConfig.LIZ;
        C0ERO c0ero2 = (C0ERO) aBManager.getValueSafely(true, "common_subscribe_optimize_config", 31744, C0ERO.class, c0ero);
        if (c0ero2 != null) {
            return c0ero2;
        }
        return c0ero;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        return (CommonSubscribeApi.API) RetrofitFactoryExtKt.createRetrofit(API_URL_PREFIX_SI).create(CommonSubscribeApi.API.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null)).plus(new C384040Eut(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = HotSpotChannelBubbleAB.LIZ;
        return (C371301Po) aBManager.getValueSafely(true, "hotspot_channel_bubble", 31744, C371301Po.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_group_upgrade_thousand_exp", 31744, LivePhotoEditExperiments.DEFAULT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C368330EPk c368330EPk = ImAutoSearchSettings.LIZ;
        C368330EPk c368330EPk2 = (C368330EPk) settingsManager.getValueSafely("im_auto_search_settings", C368330EPk.class, c368330EPk);
        if (c368330EPk2 == null) {
            C368330EPk c368330EPk3 = ImAutoSearchSettings.LIZ;
            return c368330EPk;
        }
        return c368330EPk2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        GroupUpgradeConfig groupUpgradeConfig = ImGroupUpgradeSetting.LIZ;
        GroupUpgradeConfig groupUpgradeConfig2 = (GroupUpgradeConfig) settingsManager.getValueSafely("im_group_upgrade_setting", GroupUpgradeConfig.class, groupUpgradeConfig);
        if (groupUpgradeConfig2 != null) {
            return groupUpgradeConfig2;
        }
        return groupUpgradeConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_single_chat_relevant_user_rec", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        GroupAssistantAINoticeConfigModel groupAssistantAINoticeConfigModel = IMGroupAssistantAINoticeSettings.LIZ;
        GroupAssistantAINoticeConfigModel groupAssistantAINoticeConfigModel2 = (GroupAssistantAINoticeConfigModel) settingsManager.getValueSafely("im_group_ai_assistant_guide_notice", GroupAssistantAINoticeConfigModel.class, groupAssistantAINoticeConfigModel);
        if (groupAssistantAINoticeConfigModel2 == null) {
            GroupAssistantAINoticeConfigModel groupAssistantAINoticeConfigModel3 = IMGroupAssistantAINoticeSettings.LIZ;
            return groupAssistantAINoticeConfigModel;
        }
        return groupAssistantAINoticeConfigModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_private_chat_from_group_mob_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C393560FOl c393560FOl = IMPublicGroupAgreementSetting.LIZ;
        C393560FOl c393560FOl2 = (C393560FOl) settingsManager.getValueSafely("im_public_group_agreement_config", C393560FOl.class, c393560FOl);
        if (c393560FOl2 != null) {
            return c393560FOl2;
        }
        return c393560FOl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        StateConfig stateConfig = ImGroupInviteStateSetting.LIZ;
        StateConfig stateConfig2 = (StateConfig) settingsManager.getValueSafely("im_group_invite_page_state_setting", StateConfig.class, stateConfig);
        if (stateConfig2 != null) {
            return stateConfig2;
        }
        return stateConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "im_picker_group_key", 31744, 0);
        Lazy lazy = ImPickerGroupAbExp.LIZ;
        if (intValue == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        GroupAnnounceConfigModel groupAnnounceConfigModel = IMGroupAnnounceSettings.LIZ;
        GroupAnnounceConfigModel groupAnnounceConfigModel2 = (GroupAnnounceConfigModel) settingsManager.getValueSafely("im_group_notice_text_config", GroupAnnounceConfigModel.class, groupAnnounceConfigModel);
        if (groupAnnounceConfigModel2 == null) {
            GroupAnnounceConfigModel groupAnnounceConfigModel3 = IMGroupAnnounceSettings.LIZ;
            return groupAnnounceConfigModel;
        }
        return groupAnnounceConfigModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        GroupAssistantAIAutoTalkConfigModel groupAssistantAIAutoTalkConfigModel = IMGroupAssistantAIAutoTalkSettings.LIZIZ;
        GroupAssistantAIAutoTalkConfigModel groupAssistantAIAutoTalkConfigModel2 = (GroupAssistantAIAutoTalkConfigModel) settingsManager.getValueSafely("im_group_ai_assistant_auto_talk_panel", GroupAssistantAIAutoTalkConfigModel.class, groupAssistantAIAutoTalkConfigModel);
        if (groupAssistantAIAutoTalkConfigModel2 == null) {
            IMGroupAssistantAIAutoTalkSettings.LIZ.getClass();
            return groupAssistantAIAutoTalkConfigModel;
        }
        return groupAssistantAIAutoTalkConfigModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        GroupAssistantAIGreetingConfigModel groupAssistantAIGreetingConfigModel = IMGroupAssistantAIGreetingSettings.LIZIZ;
        GroupAssistantAIGreetingConfigModel groupAssistantAIGreetingConfigModel2 = (GroupAssistantAIGreetingConfigModel) settingsManager.getValueSafely("im_group_ai_assistant_greeting_panel", GroupAssistantAIGreetingConfigModel.class, groupAssistantAIGreetingConfigModel);
        if (groupAssistantAIGreetingConfigModel2 == null) {
            IMGroupAssistantAIGreetingSettings.LIZ.getClass();
            return groupAssistantAIGreetingConfigModel;
        }
        return groupAssistantAIGreetingConfigModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        GroupAssistantAIGrowthConfigModel groupAssistantAIGrowthConfigModel = IMGroupAssistantAIGrowthSettings.LIZ;
        GroupAssistantAIGrowthConfigModel groupAssistantAIGrowthConfigModel2 = (GroupAssistantAIGrowthConfigModel) settingsManager.getValueSafely("im_group_ai_assistant_growth_plan_panel", GroupAssistantAIGrowthConfigModel.class, groupAssistantAIGrowthConfigModel);
        if (groupAssistantAIGrowthConfigModel2 == null) {
            GroupAssistantAIGrowthConfigModel groupAssistantAIGrowthConfigModel3 = IMGroupAssistantAIGrowthSettings.LIZ;
            return groupAssistantAIGrowthConfigModel;
        }
        return groupAssistantAIGrowthConfigModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        GroupAssistantAIConfigModel groupAssistantAIConfigModel = IMGroupAssistantAIGuideSettings.LIZ;
        GroupAssistantAIConfigModel groupAssistantAIConfigModel2 = (GroupAssistantAIConfigModel) settingsManager.getValueSafely("im_group_ai_assistant_guide_panel", GroupAssistantAIConfigModel.class, groupAssistantAIConfigModel);
        if (groupAssistantAIConfigModel2 == null) {
            GroupAssistantAIConfigModel groupAssistantAIConfigModel3 = IMGroupAssistantAIGuideSettings.LIZ;
            return groupAssistantAIConfigModel;
        }
        return groupAssistantAIConfigModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        GroupAssistantAISummaryConfigModel groupAssistantAISummaryConfigModel = IMGroupAssistantAISummarySettings.LIZ;
        GroupAssistantAISummaryConfigModel groupAssistantAISummaryConfigModel2 = (GroupAssistantAISummaryConfigModel) settingsManager.getValueSafely("im_group_ai_assistant_summary_panel", GroupAssistantAISummaryConfigModel.class, groupAssistantAISummaryConfigModel);
        if (groupAssistantAISummaryConfigModel2 == null) {
            GroupAssistantAISummaryConfigModel groupAssistantAISummaryConfigModel3 = IMGroupAssistantAISummarySettings.LIZ;
            return groupAssistantAISummaryConfigModel;
        }
        return groupAssistantAISummaryConfigModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C393710FPa c393710FPa = ImGroupDissolveSettings.LIZ;
        C393710FPa c393710FPa2 = (C393710FPa) settingsManager.getValueSafely("im_group_dissolve_config", C393710FPa.class, c393710FPa);
        if (c393710FPa2 != null) {
            return c393710FPa2;
        }
        return c393710FPa;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("im_group_remove_page_not_follow_owner_setting", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        int i;
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            i = R.color.__res_0x7f06011b;
        } else {
            i = R.color.__res_0x7f060123;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0FX6 c0fx6 = IMGroupAIManageBgSettings.LIZ;
        C0FX6 c0fx62 = (C0FX6) settingsManager.getValueSafely("im_group_ai_manage_page_top_bg", C0FX6.class, c0fx6);
        if (c0fx62 == null) {
            C0FX6 c0fx63 = IMGroupAIManageBgSettings.LIZ;
            return c0fx6;
        }
        return c0fx62;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C393690FOy c393690FOy = IMGuideMayaSwitchAccountAlertDialogConfigSettings.LIZ;
        C393690FOy c393690FOy2 = (C393690FOy) settingsManager.getValueSafely("im_guide_maya_switch_account_alert_config", C393690FOy.class, c393690FOy);
        if (c393690FOy2 != null) {
            return c393690FOy2;
        }
        return c393690FOy;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "xr_fix_co_play_invite_share", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_online_privacy_setting_max_select_count", 100));
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        ABManager aBManager = ABManager.getInstance();
        C396230FYs c396230FYs = IMClearMsgSetting.LIZ;
        C396230FYs c396230FYs2 = (C396230FYs) aBManager.getValueSafely(true, "im_clear_msg_setting", 31744, C396230FYs.class, c396230FYs);
        if (c396230FYs2 == null) {
            C396230FYs c396230FYs3 = IMClearMsgSetting.LIZ;
            return c396230FYs;
        }
        return c396230FYs2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_speakable_member_max_select_count", 100));
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()).plus(new C380990Epy(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        ABManager aBManager = ABManager.getInstance();
        C380940Ept c380940Ept = IMContactMigrateUCExperimentsV2.LIZ;
        C380940Ept c380940Ept2 = (C380940Ept) aBManager.getValueSafely(true, "imuser_uc_migrate_exp_v2", 31744, C380940Ept.class, c380940Ept);
        if (c380940Ept2 != null) {
            return c380940Ept2;
        }
        return c380940Ept;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        C382180Ert c382180Ert = (C382180Ert) SettingsManager.getInstance().getValueSafely("contact_migrate_uc_diff_report_config", C382180Ert.class, ContactMigrateUCDiffReportSettings.LIZ);
        if (c382180Ert == null) {
            return new C382180Ert();
        }
        return c382180Ert;
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        C381380Eqb c381380Eqb = (C381380Eqb) SettingsManager.getInstance().getValueSafely("contact_migrate_uc_sample_rate_config", C381380Eqb.class, ContactMigrateUCSampleRateSettings.LIZ);
        if (c381380Eqb == null) {
            return new C381380Eqb();
        }
        return c381380Eqb;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = IMContactWriteInterceptSettings.LIZ;
        C381030Eq2 c381030Eq2 = (C381030Eq2) settingsManager.getValueSafely("imuser_write_intercept_config", C381030Eq2.class, null);
        if (c381030Eq2 == null) {
            return new C381030Eq2();
        }
        return c381030Eq2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_query_all_users_limit", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        ABManager aBManager = ABManager.getInstance();
        Map<String, String> map = IMReduceRecommendGlobalTextExp.LIZ;
        Map map2 = (Map) aBManager.getValueSafely(true, "im_reduce_recommend_global_text", 31744, Map.class, map);
        if (map2 != null) {
            return map2;
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(IMGrowthAsyncExtKt.LJFF("defaultScope")));
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        Context contextLIZJ = C1740710vI2.LIZJ();
        String strLIZIZ = ((C396230FYs) IMClearMsgSetting.LIZIZ.getValue()).LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        DuxToast.showText(contextLIZJ, strLIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        Context contextLIZJ = C1740710vI2.LIZJ();
        String strLIZJ = ((C396230FYs) IMClearMsgSetting.LIZIZ.getValue()).LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        DuxToast.showText(contextLIZJ, strLIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return (ICloneXApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(ICloneXApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(1, Runtime.getRuntime().availableProcessors()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "localize_follow_table_refactor_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "localize_friend_table_refactor_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        C378780EmP c378780EmP = (C378780EmP) SettingsManager.getInstance().getValueSafely("contact_migrate_uc_config", C378780EmP.class, ContactMigrateUCSettings.LIZIZ);
        if (c378780EmP == null) {
            return ContactMigrateUCSettings.LIZ;
        }
        return c378780EmP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_imuser_uc_migrate", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        C378870EmY c378870EmY = (C378870EmY) SettingsManager.getInstance().getValueSafely("im_contact_uc_config_android", C378870EmY.class, IMContactUCAndroidSettings.LIZIZ);
        if (c378870EmY == null) {
            return IMContactUCAndroidSettings.LIZ;
        }
        return c378870EmY;
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "localize_user_table_refactor_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        C376650Eiy c376650Eiy = LocalizeCoroutineTools.LIZ;
        return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()).plus(LocalizeCoroutineTools.LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        C376650Eiy c376650Eiy = LocalizeCoroutineTools.LIZ;
        return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()).plus(LocalizeCoroutineTools.LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return (ILocalizeNetApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(OutAbilityKt.LIZ().LJIIIZ()).build().create(ILocalizeNetApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = LocalizeDataLocalModifySettings.LIZ;
        C377740Ekj c377740Ekj = (C377740Ekj) settingsManager.getValueSafely("localize_data_local_modify_config", C377740Ekj.class, null);
        if (c377740Ekj == null) {
            return new C377740Ekj();
        }
        return c377740Ekj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "localize_data_refactor_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("mate_application_yellow_tip_max_count", 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_sort_close_friends", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_simple_mate_list_style", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        SolariaNearLineApi.Companion companion = SolariaNearLineApi.Companion.LIZ;
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(SolariaNearLineApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (SolariaNearLineApi) objCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "modify_privacy_pc_guide_enabled", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0FU2 c0fu2 = BackgroundMaskSettings.LIZ;
        C0FU2 c0fu22 = (C0FU2) settingsManager.getValueSafely("background_mask_settings", C0FU2.class, c0fu2);
        if (c0fu22 == null) {
            C0FU2 c0fu23 = BackgroundMaskSettings.LIZ;
            return c0fu2;
        }
        return c0fu22;
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("profile_banner_calc_downsampling_width", 100));
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Float.valueOf(SettingsManager.getInstance().getFloatValue("profile_banner_calc_valid_height_rate", 0.4f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C373410Edk c373410Edk = AICreationCreateProcessOptDownloadEffectCoverConfig.LIZ;
        C373410Edk c373410Edk2 = (C373410Edk) settingsManager.getValueSafely("tools_ai_creation_lora_optimize_download_effect_cover_config", C373410Edk.class, c373410Edk);
        if (c373410Edk2 != null) {
            return c373410Edk2;
        }
        return c373410Edk;
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_fix_shoot_generic_template_anr", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return (MateListNetAPi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(MateListNetAPi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new RelationDebugServiceImpl$testWritePinyin$1(null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new RelationDebugServiceImpl$testDeletePinyin$1(null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()).plus(new C373320Edb(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(completableJobSupervisorJob$default).plus(new C372840Ecp(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(completableJobSupervisorJob$default).plus(new C372850Ecq(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        C384090Euy c384090Euy = (C384090Euy) SettingsManager.getInstance().getValueSafely("client_user_pack_settings", C384090Euy.class, ClientUserPackSettings.LIZIZ);
        if (c384090Euy == null) {
            return ClientUserPackSettings.LIZ;
        }
        return c384090Euy;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(new C373690EeC(CoroutineExceptionHandler.Key)).plus(Dispatchers.getMain()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(completableJobSupervisorJob$default).plus(new C372860Ecr(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_user_center", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C379050Emq c379050Emq = LocalDataCenterSettings.LIZ;
        C379050Emq c379050Emq2 = (C379050Emq) settingsManager.getValueSafely("local_data_center_config", C379050Emq.class, c379050Emq);
        if (c379050Emq2 != null) {
            return c379050Emq2;
        }
        return c379050Emq;
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        C377870Ekw c377870Ekw = (C377870Ekw) SettingsManager.getInstance().getValueSafely("local_user_center_config_downgrade_new_arch", C377870Ekw.class, LocalizeConfigDowngradeNewArchSettings.LIZ);
        if (c377870Ekw == null) {
            return new C377870Ekw();
        }
        return c377870Ekw;
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_privacy_local_data", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "uc_table_color_ring_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        C379310EnG c379310EnG = (C379310EnG) SettingsManager.getInstance().getValueSafely("user_center_android_downgrade", C379310EnG.class, UserCenterAndroidDowngradeSettings.LIZ);
        if (c379310EnG == null) {
            return new C379310EnG();
        }
        return c379310EnG;
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = UserCenterConfigDowngradeSettings.LIZ;
        C378850EmW c378850EmW = (C378850EmW) settingsManager.getValueSafely("local_user_center_config_downgrade", C378850EmW.class, null);
        if (c378850EmW == null) {
            return new C378850EmW();
        }
        return c378850EmW;
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = UserCenterTableExpiredTimeExp.LIZ;
        TableExpiredTimeConfig tableExpiredTimeConfig = (TableExpiredTimeConfig) aBManager.getValueSafely(true, "user_center_table_expire_time", 31744, TableExpiredTimeConfig.class, null);
        if (tableExpiredTimeConfig == null) {
            return new TableExpiredTimeConfig(10800L);
        }
        return tableExpiredTimeConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return (IUserCenterApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(IUserCenterApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        boolean z = UCDataSyncManager.LIZ;
        UCDataSyncManager.LIZ(RequestSource.HOT_UP, false);
        C378490Elw.LIZIZ.initService().LIZ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        UCReportManager.LIZ.getClass();
        UCReportManager.LIZ();
        C378490Elw.LIZIZ.initService().LIZ(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        C378710EmI c378710EmI = UCCoroutineTools.LIZ;
        return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()).plus(UCCoroutineTools.LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        C378710EmI c378710EmI = UCCoroutineTools.LIZ;
        return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()).plus(UCCoroutineTools.LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        C379670Enq c379670Enq = UserCenterResponse.Companion;
        RuntimeException runtimeException = new RuntimeException("use getAll");
        c379670Enq.getClass();
        return C379670Enq.LIZ(runtimeException);
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        C379670Enq c379670Enq = UserCenterResponse.Companion;
        RuntimeException runtimeException = new RuntimeException("table error");
        c379670Enq.getClass();
        return C379670Enq.LIZ(runtimeException);
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        C379670Enq c379670Enq = UserCenterResponse.Companion;
        RuntimeException runtimeException = new RuntimeException("table error");
        c379670Enq.getClass();
        return C379670Enq.LIZ(runtimeException);
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        C379670Enq c379670Enq = UserCenterResponse.Companion;
        RuntimeException runtimeException = new RuntimeException("table error");
        c379670Enq.getClass();
        return C379670Enq.LIZ(runtimeException);
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        ABManager aBManager = ABManager.getInstance();
        C384700Evx c384700Evx = com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabSkyLightTopLabelSetting.LIZ;
        C384700Evx c384700Evx2 = (C384700Evx) aBManager.getValueSafely(true, "live_tab_skylight_top_label_setting", 31744, C384700Evx.class, c384700Evx);
        if (c384700Evx2 == null) {
            C384700Evx c384700Evx3 = com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabSkyLightTopLabelSetting.LIZ;
            return c384700Evx;
        }
        return c384700Evx2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        return CoroutineScopeKt.CoroutineScope(C0MDM.LIZ.plus(completableJobJob$default).plus(new C383990Euo(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "AWEHangoutDesktopWidgetEnhanceHideDesc", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "AWEHangoutDesktopWidgetEnhanceShowNewStyle", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "AWEHangoutDesktopWidgetPeriodInterval", 31744, 30));
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "AWEHangoutDesktopWidgetPeriodTime", 31744, 360));
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        Lazy lazy = HangoutWidgetUtils.LIZ;
        return CoroutineScopeKt.CoroutineScope(ExecutorsKt.from((Executor) HangoutWidgetUtils.LIZIZ.getValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC378950Emg[]{C378940Emf.LIZ, C378920Emd.LIZ, new InterfaceC378950Emg<LocalizeFollowEntity>() { // from class: X.0Eme
            @Override // X.InterfaceC378950Emg
            public final String LIZLLL() {
                return "follow";
            }

            @Override // X.InterfaceC378950Emg
            public final InterfaceC381160EqF<LocalizeFollowEntity> LIZIZ() {
                return new InterfaceC381160EqF<LocalizeFollowEntity>() { // from class: X.0Eq8
                    @Override // X.InterfaceC381160EqF
                    public final String getDataType() {
                        return "follow";
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC381160EqF
                    public final C381150EqE<LocalizeFollowEntity> LIZ(C381170EqG param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        LocalizeFollowEntity.Companion.getClass();
                        InterfaceC378160ElP interfaceC378160ElPLIZ = C378170ElQ.LIZ(Reflection.getOrCreateKotlinClass(LocalizeFollowEntity.class));
                        C376310EiQ c376310EiQ = new C376310EiQ(param.LIZ);
                        C377860Ekv c377860Ekv = new C377860Ekv("pack");
                        C381080Eq7 c381080Eq7 = param.LIZIZ;
                        c377860Ekv.LIZJ = c381080Eq7.LIZJ;
                        c377860Ekv.LIZLLL = c381080Eq7.LIZIZ;
                        C378090ElI c378090ElI = (C378090ElI) interfaceC378160ElPLIZ.LJI(c376310EiQ, c377860Ekv).commit();
                        if (c378090ElI.LIZIZ()) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            List<LocalizeFollowEntity> list = (List) c378090ElI.LIZ;
                            if (list != null) {
                                for (LocalizeFollowEntity localizeFollowEntity : list) {
                                    String uid = localizeFollowEntity.getUid();
                                    if (uid == null) {
                                        uid = "";
                                    }
                                    linkedHashMap.put(uid, localizeFollowEntity);
                                }
                            }
                            String curUserId = AccountProxyService.userService().getCurUserId();
                            if (param.LIZIZ.LIZ && param.LIZ.contains(curUserId)) {
                                LocalizeFollowEntity localizeFollowEntity2 = (LocalizeFollowEntity) linkedHashMap.get(curUserId);
                                if (localizeFollowEntity2 != null) {
                                    localizeFollowEntity2.setFollowStatus(2);
                                } else {
                                    LocalizeFollowEntity localizeFollowEntity3 = new LocalizeFollowEntity();
                                    localizeFollowEntity3.setUid(curUserId);
                                    localizeFollowEntity3.setFollowStatus(2);
                                    Intrinsics.checkNotNull(curUserId);
                                    linkedHashMap.put(curUserId, localizeFollowEntity3);
                                }
                            }
                            return C381140EqD.LIZIZ(linkedHashMap);
                        }
                        return C381140EqD.LIZ(c378090ElI.LIZ());
                    }
                };
            }

            @Override // X.InterfaceC378950Emg
            public final InterfaceC378480Elv<LocalizeFollowEntity> LIZJ() {
                return C380540EpF.LIZ;
            }

            @Override // X.InterfaceC378950Emg
            public final C380490EpA LJ() {
                return new C380490EpA(false, false);
            }

            @Override // X.InterfaceC378950Emg
            public final JsonObject LIZ(IMUser from) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(from, "from");
                LocalizeFollowEntity localizeFollowEntity = new LocalizeFollowEntity();
                C380540EpF.LIZ.LIZJ(from, localizeFollowEntity);
                Object obj = null;
                if (localizeFollowEntity.getFollowStatus() == 0) {
                    return null;
                }
                try {
                    JsonElement jsonElement = GsonUtil.toJsonElement(localizeFollowEntity);
                    if (jsonElement instanceof JsonObject) {
                        objCreateFailure = (JsonObject) jsonElement;
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.biz1.imcontact.dat.fo.FollowIMUserDataElementSource", "disassembleForReportDiff", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                return (JsonObject) obj;
            }
        }, new InterfaceC378950Emg<MateIdlModel>() { // from class: X.0Emj
            @Override // X.InterfaceC378950Emg
            public final InterfaceC381160EqF<MateIdlModel> LIZIZ() {
                return new InterfaceC381160EqF<MateIdlModel>() { // from class: X.0EqB
                    @Override // X.InterfaceC381160EqF
                    public final String getDataType() {
                        return "mate";
                    }

                    @Override // X.InterfaceC381160EqF
                    public final C381150EqE<MateIdlModel> LIZ(C381170EqG param) {
                        String message;
                        C381150EqE<MateIdlModel> c381150EqELIZ;
                        Throwable throwable;
                        Intrinsics.checkNotNullParameter(param, "param");
                        C381700Er7 c381700Er7 = C381700Er7.LIZIZ;
                        ApiTable apiTable = ApiTable.Mate;
                        C379610Enk c379610EnkLJJI = c381700Er7.LJJI(apiTable);
                        UserCenterResponse<List<C379630Enm>> userCenterResponseLJIILLIIL = c381700Er7.LJIILLIIL(apiTable, C379470EnW.LIZIZ(param.LIZ));
                        if (userCenterResponseLJIILLIIL.isSuccess()) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            List<C379630Enm> result = userCenterResponseLJIILLIIL.getResult();
                            if (result != null) {
                                Iterator<T> it = result.iterator();
                                while (it.hasNext()) {
                                    MateModel mateModel = ((C379630Enm) it.next()).LIZLLL;
                                    if (mateModel != null) {
                                        String uid = mateModel.getUid();
                                        if (uid == null) {
                                            uid = "";
                                        }
                                        linkedHashMap.put(uid, mateModel);
                                    }
                                }
                            }
                            c381150EqELIZ = C381140EqD.LIZIZ(linkedHashMap);
                        } else {
                            if (!c379610EnkLJJI.LIZ || (throwable = userCenterResponseLJIILLIIL.getThrowable()) == null || (message = throwable.getMessage()) == null) {
                                message = "memory load failed";
                            }
                            c381150EqELIZ = C381140EqD.LIZ(message);
                        }
                        c381150EqELIZ.LIZJ.LIZJ = c379610EnkLJJI.LIZIZ;
                        return c381150EqELIZ;
                    }
                };
            }

            @Override // X.InterfaceC378950Emg
            public final InterfaceC378480Elv<MateIdlModel> LIZJ() {
                return C379870EoA.LIZ;
            }

            @Override // X.InterfaceC378950Emg
            public final String LIZLLL() {
                return UCTable.MATE.getIdlTableName();
            }

            @Override // X.InterfaceC378950Emg
            public final C380490EpA LJ() {
                return new C380490EpA(true, false);
            }

            @Override // X.InterfaceC378950Emg
            public final JsonObject LIZ(IMUser from) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(from, "from");
                MateIdlModel mateIdlModel = new MateIdlModel();
                C379870EoA.LIZJ(from, mateIdlModel);
                Object obj = null;
                if (mateIdlModel.getStatus() == 0) {
                    return null;
                }
                try {
                    JsonElement jsonElement = GsonUtil.toJsonElement(mateIdlModel);
                    if (jsonElement instanceof JsonObject) {
                        objCreateFailure = (JsonObject) jsonElement;
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.biz1.imcontact.dat.mat1.MateIMUserDataElementSource", "disassembleForReportDiff", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                return (JsonObject) obj;
            }
        }, new InterfaceC378950Emg<C380480Ep9>() { // from class: X.0Eos
            @Override // X.InterfaceC378950Emg
            public final InterfaceC378480Elv<C380480Ep9> LIZJ() {
                return new InterfaceC378480Elv<C380480Ep9>() { // from class: X.0Eov
                    @Override // X.InterfaceC378830EmU
                    public final String getDataType() {
                        return "block";
                    }

                    @Override // X.InterfaceC378480Elv
                    public final void LIZ(IMUser to) {
                        Intrinsics.checkNotNullParameter(to, "to");
                        to.setBlock(false);
                    }

                    @Override // X.InterfaceC378830EmU
                    public final Object LIZIZ(Object from, IMUser iMUser) {
                        IMUser to = iMUser;
                        Intrinsics.checkNotNullParameter(from, "from");
                        Intrinsics.checkNotNullParameter(to, "to");
                        if (!(from instanceof C380480Ep9)) {
                            Object objCreateFailure = ResultKt.createFailure(new RuntimeException("input not Boolean"));
                            Result.m1866constructorimpl(objCreateFailure);
                            return objCreateFailure;
                        }
                        to.setBlock(((C380480Ep9) from).LIZ);
                        Unit unit = Unit.INSTANCE;
                        Result.m1866constructorimpl(unit);
                        return unit;
                    }
                };
            }

            @Override // X.InterfaceC378950Emg
            public final String LIZLLL() {
                return UCTable.BLOCK.getIdlTableName();
            }

            @Override // X.InterfaceC378950Emg
            public final C380490EpA LJ() {
                return new C380490EpA(true, false);
            }

            @Override // X.InterfaceC378950Emg
            public final InterfaceC381160EqF<C380480Ep9> LIZIZ() {
                return (C381130EqC) BlockIMUserDataElementSourceKt.LIZ.getValue();
            }

            @Override // X.InterfaceC378950Emg
            public final JsonObject LIZ(IMUser from) {
                Intrinsics.checkNotNullParameter(from, "from");
                new C380480Ep9(false);
                if (!from.isBlock()) {
                    return null;
                }
                String uid = from.getUid();
                if (uid == null) {
                    uid = "";
                }
                return C380300Eor.LIZ(uid);
            }
        }, new InterfaceC378950Emg<C380480Ep9>() { // from class: X.0EoC
            @Override // X.InterfaceC378950Emg
            public final InterfaceC378480Elv<C380480Ep9> LIZJ() {
                return new InterfaceC378480Elv<C380480Ep9>() { // from class: X.0Eox
                    @Override // X.InterfaceC378830EmU
                    public final String getDataType() {
                        return "reverse_block";
                    }

                    @Override // X.InterfaceC378480Elv
                    public final void LIZ(IMUser to) {
                        Intrinsics.checkNotNullParameter(to, "to");
                        to.setBlocked(false);
                    }

                    @Override // X.InterfaceC378830EmU
                    public final Object LIZIZ(Object from, IMUser iMUser) {
                        IMUser to = iMUser;
                        Intrinsics.checkNotNullParameter(from, "from");
                        Intrinsics.checkNotNullParameter(to, "to");
                        if (!(from instanceof C380480Ep9)) {
                            Object objCreateFailure = ResultKt.createFailure(new RuntimeException("input not Boolean"));
                            Result.m1866constructorimpl(objCreateFailure);
                            return objCreateFailure;
                        }
                        to.setBlocked(((C380480Ep9) from).LIZ);
                        Unit unit = Unit.INSTANCE;
                        Result.m1866constructorimpl(unit);
                        return unit;
                    }
                };
            }

            @Override // X.InterfaceC378950Emg
            public final String LIZLLL() {
                return UCTable.REVERSE_BLOCK.getIdlTableName();
            }

            @Override // X.InterfaceC378950Emg
            public final C380490EpA LJ() {
                return new C380490EpA(true, false);
            }

            @Override // X.InterfaceC378950Emg
            public final InterfaceC381160EqF<C380480Ep9> LIZIZ() {
                return (C381130EqC) ReverseBlockIMUserDataElementSourceKt.LIZ.getValue();
            }

            @Override // X.InterfaceC378950Emg
            public final JsonObject LIZ(IMUser from) {
                MixRowData mixRowDataLIZ;
                PrivacyIdlModel reverseBlock;
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(from, "from");
                new C380480Ep9(false);
                Object obj = null;
                if (!from.isBlocked() || (mixRowDataLIZ = C379880EoB.LIZ(UCTable.REVERSE_BLOCK.getIdlTableName(), from.getUid())) == null || (reverseBlock = mixRowDataLIZ.getReverseBlock()) == null) {
                    return null;
                }
                try {
                    JsonElement jsonElement = GsonUtil.toJsonElement(reverseBlock);
                    if (jsonElement instanceof JsonObject) {
                        objCreateFailure = (JsonObject) jsonElement;
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.biz1.imcontact.dat.pri.ReverseBlockIMUserDataElementSource", "disassembleForReportDiff", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                return (JsonObject) obj;
            }
        }, new InterfaceC378950Emg<C380480Ep9>() { // from class: X.0Eou
            @Override // X.InterfaceC378950Emg
            public final InterfaceC378480Elv<C380480Ep9> LIZJ() {
                return new InterfaceC378480Elv<C380480Ep9>() { // from class: X.0Eoy
                    @Override // X.InterfaceC378830EmU
                    public final String getDataType() {
                        return "not_see";
                    }

                    @Override // X.InterfaceC378480Elv
                    public final void LIZ(IMUser to) {
                        Intrinsics.checkNotNullParameter(to, "to");
                        to.setUserNotSee(0);
                    }

                    @Override // X.InterfaceC378830EmU
                    public final Object LIZIZ(Object from, IMUser iMUser) {
                        IMUser to = iMUser;
                        Intrinsics.checkNotNullParameter(from, "from");
                        Intrinsics.checkNotNullParameter(to, "to");
                        if (!(from instanceof C380480Ep9)) {
                            Object objCreateFailure = ResultKt.createFailure(new RuntimeException("input not Boolean"));
                            Result.m1866constructorimpl(objCreateFailure);
                            return objCreateFailure;
                        }
                        to.setUserNotSee(((C380480Ep9) from).LIZ ? 1 : 0);
                        Unit unit = Unit.INSTANCE;
                        Result.m1866constructorimpl(unit);
                        return unit;
                    }
                };
            }

            @Override // X.InterfaceC378950Emg
            public final String LIZLLL() {
                return UCTable.NOT_SHOW.getIdlTableName();
            }

            @Override // X.InterfaceC378950Emg
            public final C380490EpA LJ() {
                return new C380490EpA(true, false);
            }

            @Override // X.InterfaceC378950Emg
            public final InterfaceC381160EqF<C380480Ep9> LIZIZ() {
                return (C381130EqC) NotSeeIMUserDataElementSourceKt.LIZ.getValue();
            }

            @Override // X.InterfaceC378950Emg
            public final JsonObject LIZ(IMUser from) {
                Intrinsics.checkNotNullParameter(from, "from");
                boolean z = false;
                new C380480Ep9(false);
                if (from.getUserNotSee() == 1) {
                    z = true;
                }
                if (!z) {
                    return null;
                }
                String uid = from.getUid();
                if (uid == null) {
                    uid = "";
                }
                return C380300Eor.LIZ(uid);
            }
        }, new InterfaceC378950Emg<C380480Ep9>() { // from class: X.0Eot
            @Override // X.InterfaceC378950Emg
            public final InterfaceC378480Elv<C380480Ep9> LIZJ() {
                return new InterfaceC378480Elv<C380480Ep9>() { // from class: X.0Eow
                    @Override // X.InterfaceC378830EmU
                    public final String getDataType() {
                        return "not_other_show";
                    }

                    @Override // X.InterfaceC378480Elv
                    public final void LIZ(IMUser to) {
                        Intrinsics.checkNotNullParameter(to, "to");
                        to.setUserNotShow(1);
                    }

                    @Override // X.InterfaceC378830EmU
                    public final Object LIZIZ(Object from, IMUser iMUser) {
                        int i;
                        IMUser to = iMUser;
                        Intrinsics.checkNotNullParameter(from, "from");
                        Intrinsics.checkNotNullParameter(to, "to");
                        if (!(from instanceof C380480Ep9)) {
                            Object objCreateFailure = ResultKt.createFailure(new RuntimeException("input not Boolean"));
                            Result.m1866constructorimpl(objCreateFailure);
                            return objCreateFailure;
                        }
                        if (((C380480Ep9) from).LIZ) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        to.setUserNotShow(i);
                        Unit unit = Unit.INSTANCE;
                        Result.m1866constructorimpl(unit);
                        return unit;
                    }
                };
            }

            @Override // X.InterfaceC378950Emg
            public final String LIZLLL() {
                return UCTable.NOT_OTHER_SHOW.getIdlTableName();
            }

            @Override // X.InterfaceC378950Emg
            public final C380490EpA LJ() {
                return new C380490EpA(true, false);
            }

            @Override // X.InterfaceC378950Emg
            public final InterfaceC381160EqF<C380480Ep9> LIZIZ() {
                return (C381130EqC) NotOtherShowIMUserDataElementSourceKt.LIZ.getValue();
            }

            @Override // X.InterfaceC378950Emg
            public final JsonObject LIZ(IMUser from) {
                Intrinsics.checkNotNullParameter(from, "from");
                boolean z = false;
                new C380480Ep9(false);
                if (from.getUserNotShow() == 2) {
                    z = true;
                }
                if (!z) {
                    return null;
                }
                String uid = from.getUid();
                if (uid == null) {
                    uid = "";
                }
                return C380300Eor.LIZ(uid);
            }
        }});
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        Keva repo = Keva.getRepo("nearby_tab_bubble");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bubble_for_tab_menu_frequency_");
        sb.append(AccountProxyService.userService().getCurUserId());
        repo.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        ((MutableStateFlow) AudioEmojiRepository.LIZ.getValue()).getValue();
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(new C374270Ef8(false));
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AudioEmojiRepository$tabStateFlow$2$1(MutableStateFlow, null), 2, null);
        return MutableStateFlow;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C383660EuH c383660EuH = FamiliarFeedDeteriorationUnreadDotLess.LIZ;
            C383660EuH c383660EuH2 = (C383660EuH) aBManager.getValueSafely(true, "familiar_feed_deterioration_unread_dot_less", 31744, C383660EuH.class, c383660EuH);
            if (c383660EuH2 != null) {
                return c383660EuH2;
            }
            return c383660EuH;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.exp1.FamiliarFeedDeteriorationUnreadDotLess$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return FamiliarFeedDeteriorationUnreadDotLess.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C383650EuG c383650EuG = FamiliarFeedDeteriorationUnreadDotMore.LIZ;
            C383650EuG c383650EuG2 = (C383650EuG) aBManager.getValueSafely(true, "familiar_feed_deterioration_unread_dot_more", 31744, C383650EuG.class, c383650EuG);
            if (c383650EuG2 != null) {
                return c383650EuG2;
            }
            return c383650EuG;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.exp1.FamiliarFeedDeteriorationUnreadDotMore$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return FamiliarFeedDeteriorationUnreadDotMore.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        try {
            System.currentTimeMillis();
            SettingsManager settingsManager = SettingsManager.getInstance();
            C398660FdN c398660FdN = MangoAIPhase2Setting.LIZ;
            C398660FdN c398660FdN2 = (C398660FdN) settingsManager.getValueSafely("im_mango_ai_config_new", C398660FdN.class, c398660FdN);
            if (c398660FdN2 != null) {
                c398660FdN = c398660FdN2;
            }
            System.currentTimeMillis();
            return c398660FdN;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.MangoAIPhase2Setting$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return MangoAIPhase2Setting.LIZ;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$226(kotlin.jvm.internal.AFLambdaS304S0000000_8 r2) {
        /*
            com.ss.android.ugc.aweme.im.internal.IAccessService r0 = X.C1754270vdu.LIZ()
            com.ss.android.ugc.aweme.im.service.IIMMainProxy r0 = r0.getProxy()
            if (r0 == 0) goto L22
            com.ss.android.ugc.aweme.im.service.IIMXRtcProxy r2 = r0.getXrtcProxy()
            r1 = 1
            if (r2 == 0) goto L22
            boolean r0 = r2.LJJIJIIJI()
            if (r0 == r1) goto L1d
            boolean r0 = r2.LIZLLL()
            if (r0 != r1) goto L22
        L1d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L22:
            r1 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS304S0000000_8.invoke$226(kotlin.jvm.internal.AFLambdaS304S0000000_8):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        Object objCreateFailure;
        try {
            objCreateFailure = (C396000FXv) SettingsManager.getInstance().getValueSafely("im_consecutive_chat_fake_chat_config", C396000FXv.class, ConsecutiveChatFakeChatConfig.LIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.str4.fak1.con1.ConsecutiveChatFakeChatConfig$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C396000FXv c396000FXv = (C396000FXv) objCreateFailure;
        if (c396000FXv == null) {
            return ConsecutiveChatFakeChatConfig.LIZ;
        }
        return c396000FXv;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        LocalizeSettingsService localizeSettingsService = LocalizeSettingsService.LIZ;
        C378850EmW c378850EmWLIZ = UserCenterConfigDowngradeSettings.LIZ();
        C377320Ek3 c377320Ek3 = new C377320Ek3();
        c377320Ek3.LJIIIIZZ(c378850EmWLIZ.LJIIJ());
        c377320Ek3.LJI(c378850EmWLIZ.LIZJ());
        c377320Ek3.LJIIIZ(c378850EmWLIZ.LJIIIIZZ());
        c377320Ek3.LJII(((Boolean) LocalizeDataMigrateEnable.LIZ.getValue()).booleanValue());
        c377320Ek3.LJFF(UserCenterAndroidDowngradeSettings.LIZ().LIZ());
        return c377320Ek3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = TableConfigHelper.LIZIZ().iterator();
        while (it.hasNext()) {
            C376760Ej9 config = ((ILocalizeTableDefineService) it.next()).getConfig();
            linkedHashMap.put(config.LIZ, config);
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        ProfileCollectUserInfoApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(ProfileCollectUserInfoApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (ProfileCollectUserInfoApi) objCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        int iMax;
        if (PackThreadPool.LIZ().LIZLLL() > 0.0f) {
            iMax = RangesKt___RangesKt.coerceAtLeast(MathKt__MathJVMKt.roundToInt(PackThreadPool.LIZ().LIZLLL() * PackThreadPool.LIZIZ()), 1);
        } else {
            iMax = Math.max(PackThreadPool.LIZIZ, PackThreadPool.LIZIZ() * 2);
        }
        return Integer.valueOf(iMax);
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        int iMax;
        if (PackThreadPool.LIZ().LJFF() > 0.0f) {
            iMax = RangesKt___RangesKt.coerceAtLeast(MathKt__MathJVMKt.roundToInt(PackThreadPool.LIZ().LJFF() * PackThreadPool.LIZIZ()), 1);
        } else {
            iMax = Math.max(PackThreadPool.LIZIZ * 2, ((Number) PackThreadPool.LIZLLL.getValue()).intValue() * 2);
        }
        return Integer.valueOf(iMax);
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        int iCoerceAtLeast;
        if (PackThreadPool.LIZ().LJI() > 0.0f) {
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(MathKt__MathJVMKt.roundToInt(PackThreadPool.LIZ().LJI() * PackThreadPool.LIZIZ()), 1);
        } else {
            iCoerceAtLeast = PackThreadPool.LIZIZ;
        }
        return Integer.valueOf(iCoerceAtLeast);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        Choreographer choreographer;
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            choreographer = Choreographer.getInstance();
        } else {
            choreographer = (Choreographer) BuildersKt.runBlocking(Dispatchers.getMain(), new AndroidUiDispatcher$Companion$Main$2$dispatcher$1(null));
        }
        AndroidUiDispatcher androidUiDispatcher = new AndroidUiDispatcher(choreographer, HandlerCompat.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()));
        return androidUiDispatcher.plus(androidUiDispatcher.j);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.tools.mob.bus.MobClickBus$subject$1$invoke$lambda$0$$inlined$asChannel$1] */
    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        PublishSubject publishSubjectCreate = PublishSubject.create();
        final MutableSharedFlow<InterfaceC383980Eun> mutableSharedFlow = MobClickBus.LIZ;
        final ?? r0 = new Flow<InterfaceC383980Eun>() { // from class: com.ss.android.ugc.tools.mob.bus.MobClickBus$subject$1$invoke$lambda$0$$inlined$asChannel$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super InterfaceC383980Eun> flowCollector, Continuation continuation) {
                Object objCollect = mutableSharedFlow.collect(new AnonymousClass2(flowCollector), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.ss.android.ugc.tools.mob.bus.MobClickBus$subject$1$invoke$lambda$0$$inlined$asChannel$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                @DebugMetadata(c = "com.ss.android.ugc.tools.mob.bus.MobClickBus$subject$1$invoke$lambda$0$$inlined$asChannel$1$2", f = "MobClickBus.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.tools.mob.bus.MobClickBus$subject$1$invoke$lambda$0$$inlined$asChannel$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public Object L$1;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.ss.android.ugc.tools.mob.bus.MobClickBus$subject$1$invoke$lambda$0$$inlined$asChannel$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L37
                        r4 = r7
                        com.ss.android.ugc.tools.mob.bus.MobClickBus$subject$1$invoke$lambda$0$$inlined$asChannel$1$2$1 r4 = (com.ss.android.ugc.tools.mob.bus.MobClickBus$subject$1$invoke$lambda$0$$inlined$asChannel$1.AnonymousClass2.AnonymousClass1) r4
                        int r2 = r4.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L37
                        int r2 = r2 - r1
                        r4.label = r2
                    L12:
                        java.lang.Object r1 = r4.result
                        java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r4.label
                        r2 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r2) goto L3d
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r1 = r5.a
                        boolean r0 = r6 instanceof X.InterfaceC383980Eun
                        if (r0 == 0) goto L22
                        r4.label = r2
                        java.lang.Object r0 = r1.emit(r6, r4)
                        if (r0 != r3) goto L22
                        return r3
                    L37:
                        com.ss.android.ugc.tools.mob.bus.MobClickBus$subject$1$invoke$lambda$0$$inlined$asChannel$1$2$1 r4 = new com.ss.android.ugc.tools.mob.bus.MobClickBus$subject$1$invoke$lambda$0$$inlined$asChannel$1$2$1
                        r4.<init>(r7)
                        goto L12
                    L3d:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.mob.bus.MobClickBus$subject$1$invoke$lambda$0$$inlined$asChannel$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        };
        FlowKt.launchIn(FlowKt.onEach(new Flow<InterfaceC383980Eun>() { // from class: com.ss.android.ugc.tools.mob.bus.MobClickBus$subject$1$invoke$lambda$0$$inlined$asChannel$2
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super InterfaceC383980Eun> flowCollector, Continuation continuation) {
                Object objCollect = r0.collect(new AnonymousClass2(flowCollector), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.ss.android.ugc.tools.mob.bus.MobClickBus$subject$1$invoke$lambda$0$$inlined$asChannel$2$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                @DebugMetadata(c = "com.ss.android.ugc.tools.mob.bus.MobClickBus$subject$1$invoke$lambda$0$$inlined$asChannel$2$2", f = "MobClickBus.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.tools.mob.bus.MobClickBus$subject$1$invoke$lambda$0$$inlined$asChannel$2$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.ss.android.ugc.tools.mob.bus.MobClickBus$subject$1$invoke$lambda$0$$inlined$asChannel$2.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L35
                        r4 = r7
                        com.ss.android.ugc.tools.mob.bus.MobClickBus$subject$1$invoke$lambda$0$$inlined$asChannel$2$2$1 r4 = (com.ss.android.ugc.tools.mob.bus.MobClickBus$subject$1$invoke$lambda$0$$inlined$asChannel$2.AnonymousClass2.AnonymousClass1) r4
                        int r2 = r4.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L35
                        int r2 = r2 - r1
                        r4.label = r2
                    L12:
                        java.lang.Object r3 = r4.result
                        java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r4.label
                        r1 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r1) goto L3b
                        kotlin.ResultKt.throwOnFailure(r3)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r3)
                        kotlinx.coroutines.flow.FlowCollector r0 = r5.a
                        if (r6 == 0) goto L43
                        r4.label = r1
                        java.lang.Object r0 = r0.emit(r6, r4)
                        if (r0 != r2) goto L22
                        return r2
                    L35:
                        com.ss.android.ugc.tools.mob.bus.MobClickBus$subject$1$invoke$lambda$0$$inlined$asChannel$2$2$1 r4 = new com.ss.android.ugc.tools.mob.bus.MobClickBus$subject$1$invoke$lambda$0$$inlined$asChannel$2$2$1
                        r4.<init>(r7)
                        goto L12
                    L3b:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    L43:
                        java.lang.NullPointerException r1 = new java.lang.NullPointerException
                        java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.tools.mob.bus.IMobClickEvent"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.mob.bus.MobClickBus$subject$1$invoke$lambda$0$$inlined$asChannel$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        }, new MobClickBus$subject$1$1$1(publishSubjectCreate, null)), MobClickBus.LIZIZ.getValue());
        return publishSubjectCreate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "click_schema_lhft_50011579a";
        }
        return (String) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        String str = IMUserPackService.LIZ;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = IMUserPackService.LIZIZ().iterator();
        while (it.hasNext()) {
            String strLIZ = C378800EmR.LIZ((InterfaceC378950Emg) it.next());
            if (Intrinsics.areEqual(strLIZ, C378800EmR.LIZ(C378940Emf.LIZ))) {
                arrayList.add(strLIZ);
            } else if (Intrinsics.areEqual(strLIZ, C378800EmR.LIZ(C378920Emd.LIZ))) {
                arrayList2.add(strLIZ);
            } else {
                arrayList3.add(strLIZ);
            }
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new List[]{arrayList, arrayList2, arrayList3});
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = MateGuideCardSettings.LIZ;
        C0FRL c0frl = (C0FRL) settingsManager.getValueSafely("mate_guide_card_config", C0FRL.class, null);
        if (c0frl == null) {
            C0FRM c0frm = new C0FRM();
            C0FRM c0frm2 = new C0FRM();
            c0frm2.LJIIL("成为朋友需要申请并通过验证。你可以添加互相关注的人。");
            c0frm2.LJIIIIZZ();
            c0frm2.LJII();
            C0FRM c0frm3 = new C0FRM();
            c0frm3.LJIILIIL();
            c0frm3.LJIIL("成为朋友需要申请并通过验证，你的朋友可在「朋友」中查看");
            c0frm3.LJIIJJI();
            c0frm3.LJIIJ();
            c0frm3.LJIIIZ();
            C0FRM c0frm4 = new C0FRM();
            C0FRL c0frl2 = new C0FRL();
            c0frl2.LIZLLL(c0frm);
            c0frl2.LJ(c0frm4);
            c0frl2.LIZJ(c0frm2);
            c0frl2.LJFF(c0frm3);
            return c0frl2;
        }
        return c0frl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C373360Edf[]{new C373360Edf(-1, "", "", R.id.xx2), new C373360Edf(0, "all", "所有人", R.id.xx3), new C373360Edf(1, "follow", "我关注的人", R.id.xx4), new C373360Edf(3, "mutual_follow", "互相关注的人", R.id.xx5)});
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS304S0000000_8 aFLambdaS304S0000000_8) {
        C385940Exx c385940Exx = ColorsKt.LIZ;
        long jLIZLLL = C0FB9.LIZLLL(4284612846L);
        long jLIZLLL2 = C0FB9.LIZLLL(4281794739L);
        long jLIZLLL3 = C0FB9.LIZLLL(4278442694L);
        long jLIZLLL4 = C0FB9.LIZLLL(4278290310L);
        long j = C0FBA.LIZLLL;
        long jLIZLLL5 = C0FB9.LIZLLL(4289724448L);
        long j2 = C0FBA.LIZIZ;
        return new C0F58(jLIZLLL, jLIZLLL2, jLIZLLL3, jLIZLLL4, j, j, jLIZLLL5, j, j2, j2, j2, j);
    }
}
