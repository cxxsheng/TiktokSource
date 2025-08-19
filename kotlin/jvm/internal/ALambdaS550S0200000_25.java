package kotlin.jvm.internal;

import X.AbstractC1133610fUq;
import X.C0WJ2;
import X.C1025390cgI;
import X.C1033403uD;
import X.C1039703vE;
import X.C10882047h;
import X.C1100580edZ;
import X.C1101910efi;
import X.C1102160eg7;
import X.C1102740eh3;
import X.C1102960ehP;
import X.C1103700eib;
import X.C1104600ek3;
import X.C1104750ekI;
import X.C1104760ekJ;
import X.C1104920ekZ;
import X.C1105090ekq;
import X.C1105510elW;
import X.C1107380eoX;
import X.C1107550eoo;
import X.C1107580eor;
import X.C1107600eot;
import X.C1107610eou;
import X.C1107680ep1;
import X.C1107730ep6;
import X.C1109170erQ;
import X.C1110460etV;
import X.C1110600etj;
import X.C1110610etk;
import X.C1110720etv;
import X.C1110870euA;
import X.C1110880euB;
import X.C1110900euD;
import X.C1113650eye;
import X.C1113760eyp;
import X.C1116340f2z;
import X.C1116390f34;
import X.C1116650f3U;
import X.C1116820f3l;
import X.C1117860f5R;
import X.C1126450fJI;
import X.C1127330fKi;
import X.C1127440fKt;
import X.C1127460fKv;
import X.C1127740fLN;
import X.C1128350fMM;
import X.C1128360fMN;
import X.C1128380fMP;
import X.C1128930fNI;
import X.C1131030fQg;
import X.C1131430fRK;
import X.C1131500fRR;
import X.C1132250fSe;
import X.C1132830fTa;
import X.C1132990fTq;
import X.C1133000fTr;
import X.C1133020fTt;
import X.C1133030fTu;
import X.C1133630fUs;
import X.C1133640fUt;
import X.C1133650fUu;
import X.C1133700fUz;
import X.C1134100fVd;
import X.C1134720fWd;
import X.C1135050fXA;
import X.C1135060fXB;
import X.C1136380fZJ;
import X.C1136690fZo;
import X.C1139460feH;
import X.C1139710feg;
import X.C1140670fgE;
import X.C1141200fh5;
import X.C1147990fs2;
import X.C1155470g46;
import X.C1156440g5f;
import X.C1156790g6E;
import X.C1156800g6F;
import X.C1156840g6J;
import X.C1157710g7i;
import X.C1160410gC4;
import X.C1161720gEB;
import X.C436220Gwr;
import X.C439870H6o;
import X.C818870Vxa;
import X.C856600XcF;
import X.C957930avU;
import X.InterfaceC1102410egW;
import X.InterfaceC1103330ei0;
import X.InterfaceC1103710eic;
import X.InterfaceC1106530enA;
import X.InterfaceC1107450eoe;
import X.InterfaceC1107590eos;
import X.InterfaceC1110690ets;
import X.InterfaceC1113720eyl;
import X.InterfaceC1116930f3w;
import X.InterfaceC1125270fHO;
import X.InterfaceC1126360fJ9;
import X.InterfaceC1128290fMG;
import X.InterfaceC1130900fQT;
import X.InterfaceC1131620fRd;
import X.InterfaceC1131660fRh;
import X.InterfaceC1132010fSG;
import X.InterfaceC1132230fSc;
import X.InterfaceC1139450feG;
import X.InterfaceC1156830g6I;
import X.InterfaceC1156860g6L;
import X.InterfaceC1156980g6X;
import X.InterfaceC1161750gEE;
import X.InterfaceC1366705Gk;
import X.InterfaceC1377840lql;
import X.InterfaceC1525420pgn;
import X.InterfaceC683340QkT;
import Y.ACallableS412S0100000_25;
import Y.AConsumerS110S0100000_23;
import Y.AConsumerS112S0100000_25;
import Y.AConsumerS90S0100000_2;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import cn.everphoto.template_panel.viewModel.CutSameMaterialViewModel;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.forest.model.PreloadConfig;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.api.BaseServiceContext;
import com.bytedance.ies.cutsame.cut_android.TemplateSource;
import com.bytedance.ies.cutsameconsumer.templatemodel.TextSegment;
import com.bytedance.ies.cutsameconsumer.templatemodel.VideoSegment;
import com.bytedance.ies.nle.editor_jni.INLEResourceDownloadStatusListener;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublicWrapper;
import com.bytedance.ies.nle.mediapublic.nlesession.runtimeapi.NLERhythmPointRuntimeImplPublic;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.lynx.BulletTaskTabFragment;
import com.bytedance.ug.sdk.luckycat.impl.lynx.BulletTaskTabFragment$$special$$inlined$apply$lambda$1;
import com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxFragment;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.luckycat.lynx.ui.LuckyCatLynxView;
import com.bytedance.ug.sdk.luckydog.api.callback.IExecuteCallback;
import com.bytedance.ug.sdk.luckydog.api.callback.IShakeListener;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.lynx.tasm.LynxError;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ecom.pigeon.conv.channel.IGlobalPigeonMessageObserver;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.AdsUriJumperServiceImpl;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.CampaignShakeServiceImpl;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.favorites.folder.ui.MaintainFavoritesFolderDialog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.goldbooster.popup.ChallengeTaskPublishTask;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.taskpage.ITaskPage;
import com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAllowanceService;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.innerpush.data.AVInnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.ui.RectangleCoverPushWidget;
import com.ss.android.ugc.aweme.intelligentpopup.compensatescene.PageChangeScene;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lottie.AnimationDelegate;
import com.ss.android.ugc.aweme.lottie.NewAnimationDelegate;
import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.aweme.payment.api.INewIAAClickFreeUtilService;
import com.ss.android.ugc.aweme.payment.service.NewIAAClickFreeUtilService;
import com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.delegate.AutoEnterFeedPlayletEntranceButtonDelegate;
import com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.delegate.FeedPlayletEntranceButtonDelegate;
import com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.delegate.ManualEnterFeedPlayletEntranceButtonDelegate;
import com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.delegate.SeriesRecommendDelegate;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.task.business.BizContactFollowTaskServiceImpl;
import com.ss.android.ugc.aweme.task.commonmodule.basicmodule.impl.CountDownTimerV2;
import com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.CountDownTimerComponent;
import com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.CountDownTimerFloatView;
import com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.MultiVideoTimerViewHelper;
import com.ss.android.ugc.aweme.task.commonmodule.commontemplate.reward.TaskSubmitter;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskExecutor;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskHelper;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.LivePreviewRule;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.PageRule;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.PageRuleV2;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.VideoTimeRule;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.request.ContactFollowTaskRequest;
import com.ss.android.ugc.aweme.task.tribute.rule.PayTributeRuleManager;
import com.ss.android.ugc.aweme.ug_common.flip.FlipNumberView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.coin.bubble.CoinBubbleManager;
import com.ss.android.ugc.campaign.coin.manager.BaseCoinManager;
import com.ss.android.ugc.campaign.coin.manager.CoinChecker;
import com.ss.android.ugc.campaign.coin.manager.Server;
import com.ss.android.ugc.campaign.coin.newpendant.MutliScenceManager;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.android.ugc.campaign.host.event.CoinHotSwitchHelper;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import com.ss.android.ugc.cut_ui_impl.core.TemplateService;
import com.ss.android.ugc.luckybird.pendant.core.IncentivePendantPresenter;
import com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.atom.impl.task.PendantVideoProgressRule;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceVideoInfoManager;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceViewBlock;
import com.ss.android.ugc.pendant_base.enhance_pendant.VideoPendantReceiveStyle;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.new_pendant_frame.allowance.component.SwitchComponent;
import com.ss.android.ugc.pendant_base.new_pendant_frame.base.PendantLayerFactoryImpl;
import com.ss.android.ugc.pendant_base.presenter.PendantPipelineComponent;
import com.ss.android.ugc.pendant_base.upload_stroke.UploadStrokeTaskComponent;
import com.ss.android.ugc.pendant_base.view.gift.NewGiftPendant;
import com.ss.android.ugc.pendant_base.watch_video_task.WatchVideoTaskComponent;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentButtonSwitchConfig;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.subjects.PublishSubject;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public class ALambdaS550S0200000_25 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS550S0200000_25(C1100580edZ c1100580edZ, C1100580edZ<IMessageModel> c1100580edZ2, IMProxyMessage iMProxyMessage) {
        super(0);
        this.$t = iMProxyMessage;
        this.l1 = c1100580edZ;
        this.l0 = c1100580edZ2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(C1101910efi c1101910efi, C1102740eh3 c1102740eh3, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1101910efi;
        this.l0 = c1102740eh3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(InterfaceC1102410egW interfaceC1102410egW, VideoTaskHelper videoTaskHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1102410egW;
        this.l1 = videoTaskHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(C1102740eh3 c1102740eh3, PendantVideoProgressRule pendantVideoProgressRule, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1102740eh3;
        this.l1 = pendantVideoProgressRule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(C1102960ehP c1102960ehP, PayTributeRuleManager payTributeRuleManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1102960ehP;
        this.l1 = payTributeRuleManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS550S0200000_25(C1104760ekJ c1104760ekJ, C1104760ekJ c1104760ekJ2, Function1<? super C1104920ekZ, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = c1104760ekJ;
        this.l0 = c1104760ekJ2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(C1107550eoo c1107550eoo, BaseCoinManager baseCoinManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1107550eoo;
        this.l1 = baseCoinManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(C1110600etj c1110600etj, InterfaceC1110690ets interfaceC1110690ets, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1110600etj;
        this.l1 = interfaceC1110690ets;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(C1110610etk c1110610etk, InterfaceC1110690ets interfaceC1110690ets, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1110610etk;
        this.l1 = interfaceC1110690ets;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(C1110870euA c1110870euA, InterfaceC1110690ets interfaceC1110690ets, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1110870euA;
        this.l1 = interfaceC1110690ets;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(C1110880euB c1110880euB, InterfaceC1110690ets interfaceC1110690ets, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1110880euB;
        this.l1 = interfaceC1110690ets;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(C1110900euD c1110900euD, InterfaceC1110690ets interfaceC1110690ets, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1110900euD;
        this.l1 = interfaceC1110690ets;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(C1116820f3l c1116820f3l, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1116820f3l;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS550S0200000_25(C1131500fRR c1131500fRR, C1131500fRR c1131500fRR2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = c1131500fRR;
        this.l0 = c1131500fRR2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(InterfaceC1132230fSc interfaceC1132230fSc, C1132990fTq c1132990fTq, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1132230fSc;
        this.l1 = c1132990fTq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(C1132250fSe c1132250fSe, C1132990fTq c1132990fTq, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1132250fSe;
        this.l0 = c1132990fTq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS550S0200000_25(C1134720fWd c1134720fWd, C1134720fWd c1134720fWd2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = c1134720fWd;
        this.l0 = c1134720fWd2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(C1140670fgE c1140670fgE, C1136690fZo c1136690fZo, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1140670fgE;
        this.l0 = c1136690fZo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(C1141200fh5 c1141200fh5, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1141200fh5;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(C1161720gEB c1161720gEB, InterfaceC1161750gEE interfaceC1161750gEE, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1161720gEB;
        this.l0 = interfaceC1161750gEE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(Context context, C1116390f34 c1116390f34, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.l0 = c1116390f34;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(FragmentActivity fragmentActivity, C1109170erQ c1109170erQ, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = c1109170erQ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(CutSameMaterialViewModel cutSameMaterialViewModel, Long l, int i) {
        super(0);
        this.$t = i;
        this.l1 = cutSameMaterialViewModel;
        this.l0 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(NLEPlayerPublic nLEPlayerPublic, NLEResourceNode nLEResourceNode, int i) {
        super(0);
        this.$t = i;
        this.l1 = nLEPlayerPublic;
        this.l0 = nLEResourceNode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(NLEMediaSessionPublicWrapper nLEMediaSessionPublicWrapper, NLEEditor nLEEditor, int i) {
        super(0);
        this.$t = i;
        this.l1 = nLEMediaSessionPublicWrapper;
        this.l0 = nLEEditor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(BulletTaskTabFragment$$special$$inlined$apply$lambda$1 bulletTaskTabFragment$$special$$inlined$apply$lambda$1, C1156440g5f c1156440g5f, int i) {
        super(0);
        this.$t = i;
        this.l1 = bulletTaskTabFragment$$special$$inlined$apply$lambda$1;
        this.l0 = c1156440g5f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(LuckyCatLynxView.LuckyCatLynxClient luckyCatLynxClient, LynxError lynxError, int i) {
        super(0);
        this.$t = i;
        this.l1 = luckyCatLynxClient;
        this.l0 = lynxError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS550S0200000_25(ActionTaskModel actionTaskModel, ActionTaskModel actionTaskModel2, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l0 = actionTaskModel;
        this.l1 = actionTaskModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(MaintainFavoritesFolderDialog maintainFavoritesFolderDialog, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = maintainFavoritesFolderDialog;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(IGoldBoosterDialog iGoldBoosterDialog, C0WJ2 c0wj2, int i) {
        super(0);
        this.$t = i;
        this.l1 = iGoldBoosterDialog;
        this.l0 = c0wj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS550S0200000_25(RectangleCoverPushWidget rectangleCoverPushWidget, RectangleCoverPushWidget rectangleCoverPushWidget2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = rectangleCoverPushWidget;
        this.l0 = rectangleCoverPushWidget2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(AnimationDelegate animationDelegate, Animator.AnimatorListener animatorListener, int i) {
        super(0);
        this.$t = i;
        this.l1 = animationDelegate;
        this.l0 = animatorListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(NewAnimationDelegate newAnimationDelegate, Animator.AnimatorListener animatorListener, int i) {
        super(0);
        this.$t = i;
        this.l1 = newAnimationDelegate;
        this.l0 = animatorListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(AutoEnterFeedPlayletEntranceButtonDelegate autoEnterFeedPlayletEntranceButtonDelegate, EntertainmentButtonInfo entertainmentButtonInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = autoEnterFeedPlayletEntranceButtonDelegate;
        this.l0 = entertainmentButtonInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(FeedPlayletEntranceButtonDelegate feedPlayletEntranceButtonDelegate, EntertainmentButtonInfo entertainmentButtonInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedPlayletEntranceButtonDelegate;
        this.l0 = entertainmentButtonInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(ManualEnterFeedPlayletEntranceButtonDelegate manualEnterFeedPlayletEntranceButtonDelegate, EntertainmentButtonSwitchConfig entertainmentButtonSwitchConfig, int i) {
        super(0);
        this.$t = i;
        this.l1 = manualEnterFeedPlayletEntranceButtonDelegate;
        this.l0 = entertainmentButtonSwitchConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(SeriesRecommendDelegate seriesRecommendDelegate, EntertainmentButtonInfo entertainmentButtonInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = seriesRecommendDelegate;
        this.l0 = entertainmentButtonInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS550S0200000_25(BizContactFollowTaskServiceImpl bizContactFollowTaskServiceImpl, BizContactFollowTaskServiceImpl bizContactFollowTaskServiceImpl2, Function1<? super C1105510elW, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = bizContactFollowTaskServiceImpl;
        this.l0 = bizContactFollowTaskServiceImpl2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(CountDownTimerFloatView countDownTimerFloatView, MultiVideoTimerViewHelper multiVideoTimerViewHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = countDownTimerFloatView;
        this.l1 = multiVideoTimerViewHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS550S0200000_25(TaskSubmitter taskSubmitter, TaskSubmitter taskSubmitter2, Function2<? super Integer, ? super String, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l1 = taskSubmitter;
        this.l0 = taskSubmitter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(VideoTaskHelper videoTaskHelper, InterfaceC1102410egW interfaceC1102410egW, int i) {
        super(0);
        this.$t = i;
        this.l1 = videoTaskHelper;
        this.l0 = interfaceC1102410egW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(LivePreviewRule livePreviewRule, Long l, int i) {
        super(0);
        this.$t = i;
        this.l1 = livePreviewRule;
        this.l0 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(PageRule pageRule, C1025390cgI c1025390cgI, int i) {
        super(0);
        this.$t = i;
        this.l1 = pageRule;
        this.l0 = c1025390cgI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(PageRuleV2 pageRuleV2, C1025390cgI c1025390cgI, int i) {
        super(0);
        this.$t = i;
        this.l1 = pageRuleV2;
        this.l0 = c1025390cgI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(VideoTimeRule videoTimeRule, Long l, int i) {
        super(0);
        this.$t = i;
        this.l1 = videoTimeRule;
        this.l0 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(PayTributeRuleManager payTributeRuleManager, C1102740eh3 c1102740eh3, int i) {
        super(0);
        this.$t = i;
        this.l1 = payTributeRuleManager;
        this.l0 = c1102740eh3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(PayTributeRuleManager payTributeRuleManager, C1102960ehP c1102960ehP, int i) {
        super(0);
        this.$t = i;
        this.l1 = payTributeRuleManager;
        this.l0 = c1102960ehP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(PayTributeRuleManager payTributeRuleManager, C1127460fKv c1127460fKv, int i) {
        super(0);
        this.$t = i;
        this.l1 = payTributeRuleManager;
        this.l0 = c1127460fKv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(PayTributeRuleManager payTributeRuleManager, C1127740fLN c1127740fLN, int i) {
        super(0);
        this.$t = i;
        this.l1 = payTributeRuleManager;
        this.l0 = c1127740fLN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(CoinBubbleManager coinBubbleManager, C1107580eor c1107580eor, int i) {
        super(0);
        this.$t = i;
        this.l1 = coinBubbleManager;
        this.l0 = c1107580eor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(BaseCoinManager baseCoinManager, C1107550eoo c1107550eoo, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseCoinManager;
        this.l0 = c1107550eoo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(BaseCoinManager baseCoinManager, C1107600eot c1107600eot, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseCoinManager;
        this.l0 = c1107600eot;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(CoinChecker coinChecker, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = coinChecker;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(CoinHotSwitchHelper coinHotSwitchHelper, C1107600eot c1107600eot, int i) {
        super(0);
        this.$t = i;
        this.l1 = coinHotSwitchHelper;
        this.l0 = c1107600eot;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(TemplateService.TemplateSourceBinder templateSourceBinder, TemplateService.TemplateSourceBinder.StickyPrepareListener stickyPrepareListener, int i) {
        super(0);
        this.$t = i;
        this.l0 = templateSourceBinder;
        this.l1 = stickyPrepareListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS550S0200000_25(MainPendantView mainPendantView, MainPendantView mainPendantView2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = mainPendantView;
        this.l0 = mainPendantView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(EnhanceViewBlock enhanceViewBlock, VideoPendantReceiveStyle videoPendantReceiveStyle, int i) {
        super(0);
        this.$t = i;
        this.l1 = enhanceViewBlock;
        this.l0 = videoPendantReceiveStyle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS550S0200000_25(SwitchComponent switchComponent, SwitchComponent switchComponent2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = switchComponent;
        this.l0 = switchComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS550S0200000_25(PendantLayerFactoryImpl pendantLayerFactoryImpl, PendantLayerFactoryImpl pendantLayerFactoryImpl2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = pendantLayerFactoryImpl;
        this.l0 = pendantLayerFactoryImpl2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(PendantPipelineComponent pendantPipelineComponent, C1133640fUt c1133640fUt, int i) {
        super(0);
        this.$t = i;
        this.l1 = pendantPipelineComponent;
        this.l0 = c1133640fUt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS550S0200000_25(UploadStrokeTaskComponent uploadStrokeTaskComponent, UploadStrokeTaskComponent uploadStrokeTaskComponent2, C1139710feg<C1133700fUz> c1139710feg) {
        super(0);
        this.$t = c1139710feg;
        this.l1 = uploadStrokeTaskComponent;
        this.l0 = uploadStrokeTaskComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(WatchVideoTaskComponent watchVideoTaskComponent, C1127330fKi c1127330fKi, int i) {
        super(0);
        this.$t = i;
        this.l1 = watchVideoTaskComponent;
        this.l0 = c1127330fKi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(WatchVideoTaskComponent watchVideoTaskComponent, C1133640fUt c1133640fUt, int i) {
        super(0);
        this.$t = i;
        this.l1 = watchVideoTaskComponent;
        this.l0 = c1133640fUt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(EntertainmentButtonInfo entertainmentButtonInfo, FeedPlayletEntranceButtonDelegate feedPlayletEntranceButtonDelegate, int i) {
        super(0);
        this.$t = i;
        this.l0 = entertainmentButtonInfo;
        this.l1 = feedPlayletEntranceButtonDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(File file, NLEEditor nLEEditor, int i) {
        super(0);
        this.$t = i;
        this.l0 = file;
        this.l1 = nLEEditor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS550S0200000_25(Function0 function0, Function0<Unit> function02, MutliScenceManager mutliScenceManager) {
        super(0);
        this.$t = mutliScenceManager;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(ALambdaS909S0100000_25 aLambdaS909S0100000_25, C1156790g6E c1156790g6E, int i) {
        super(0);
        this.$t = i;
        this.l1 = aLambdaS909S0100000_25;
        this.l0 = c1156790g6E;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS550S0200000_25(Ref.ObjectRef objectRef, Ref.ObjectRef<InterfaceC683340QkT> objectRef2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(JSONObject jSONObject, C1131030fQg c1131030fQg, int i) {
        super(0);
        this.$t = i;
        this.l1 = jSONObject;
        this.l0 = c1131030fQg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS550S0200000_25(JSONObject jSONObject, JSONObject jSONObject2, Function1<? super C1104600ek3, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l0 = jSONObject;
        this.l1 = jSONObject2;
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
            default:
                return null;
        }
    }

    public static final Object invoke$10(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        return new C1110720etv((C1110870euA) aLambdaS550S0200000_25.l0, (InterfaceC1110690ets) aLambdaS550S0200000_25.l1);
    }

    public static final Object invoke$11(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        return new C1110720etv((C1110600etj) aLambdaS550S0200000_25.l0, (InterfaceC1110690ets) aLambdaS550S0200000_25.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        final C1140670fgE c1140670fgE = (C1140670fgE) aLambdaS550S0200000_25.l1;
        final C1136690fZo c1136690fZo = (C1136690fZo) aLambdaS550S0200000_25.l0;
        return new InterfaceC1366705Gk() { // from class: X.0fg4
            @Override // X.InterfaceC1366705Gk
            public final void onCloseClick() {
                ALog.i("AssistantCaption", "onCloseClick is called.");
                View contentView = c1140670fgE.getContentView();
                if (contentView != null) {
                    TimonTransmit.android_view_View_removeCallbacks(contentView, (Runnable) c1140670fgE.LJIIZILJ.getValue());
                }
                View contentView2 = c1140670fgE.getContentView();
                if (contentView2 != null) {
                    TimonTransmit.android_view_View_post(contentView2, (Runnable) c1140670fgE.LJIIZILJ.getValue());
                }
                C1137850fbg.LIZIZ(c1136690fZo);
            }

            @Override // X.InterfaceC1366705Gk
            public final void LIZ() {
                String strLJFF;
                boolean zQueryIsShowingOnClicked;
                String strLJ;
                ALog.i("AssistantCaption", "onContainerViewClick is called.");
                C1140670fgE c1140670fgE2 = c1140670fgE;
                C1137940fbp c1137940fbpLJIIIIZZ = c1140670fgE2.LJII.LJIIIIZZ();
                if (c1137940fbpLJIIIIZZ != null) {
                    strLJFF = c1137940fbpLJIIIIZZ.LJFF();
                } else {
                    strLJFF = null;
                }
                if (strLJFF != null && StringsKt__StringsKt.contains((CharSequence) strLJFF, (CharSequence) "feed/money", true)) {
                    zQueryIsShowingOnClicked = ((IDyliteAssistantService) c1140670fgE2.LIZ.getValue()).queryIsShowingOnClicked();
                } else {
                    zQueryIsShowingOnClicked = false;
                }
                C1137940fbp c1137940fbpLJIIIIZZ2 = c1140670fgE2.LJII.LJIIIIZZ();
                if (c1137940fbpLJIIIIZZ2 != null) {
                    strLJ = c1137940fbpLJIIIIZZ2.LJ();
                } else {
                    strLJ = null;
                }
                ITaskPage taskPage = ((IGoldBoosterService) c1140670fgE2.LJFF.getValue()).getTaskPage();
                if (taskPage != null && taskPage.isExistTaskPageInstance() && !Intrinsics.areEqual(c1140670fgE2.LJII.LJIILJJIL(), Boolean.TRUE)) {
                    c1140670fgE2.LIZLLL = ((IGoldBoosterService) c1140670fgE2.LJFF.getValue()).luckyCatFragmentChange().subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS909S0100000_25(c1140670fgE2, 73), 53));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doOnClickBubble is called, isShowingOnClicked = ");
                sb.append(zQueryIsShowingOnClicked);
                sb.append(", expandSchema = ");
                sb.append(strLJFF);
                sb.append(", taskKey = ");
                sb.append(strLJ);
                ALog.i("AssistantCaption", StringBuilderCache.release(sb));
                AdsUriJumperServiceImpl.LIZ().startAdsAppActivity(c1140670fgE2.LJI, strLJFF, null);
                C1137850fbg.LIZ(c1140670fgE.LJII);
            }
        };
    }

    public static final Object invoke$6(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        return new C1110720etv((C1110900euD) aLambdaS550S0200000_25.l0, (InterfaceC1110690ets) aLambdaS550S0200000_25.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        C1102960ehP c1102960ehP = (C1102960ehP) aLambdaS550S0200000_25.l0;
        if (c1102960ehP != null) {
            ((PayTributeRuleManager) aLambdaS550S0200000_25.l1).LJFF(c1102960ehP);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        ((PayTributeRuleManager) aLambdaS550S0200000_25.l1).LJFF((C1102960ehP) aLambdaS550S0200000_25.l0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        return new C1110720etv((C1110610etk) aLambdaS550S0200000_25.l0, (InterfaceC1110690ets) aLambdaS550S0200000_25.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        ((BaseCoinManager) aLambdaS550S0200000_25.l1).LJIJ((C1107600eot) aLambdaS550S0200000_25.l0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        ((BaseCoinManager) aLambdaS550S0200000_25.l1).LJIIL((C1107550eoo) aLambdaS550S0200000_25.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        ((BaseCoinManager) aLambdaS550S0200000_25.l1).LJIIL((C1107550eoo) aLambdaS550S0200000_25.l0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        return new C1110720etv((C1110880euB) aLambdaS550S0200000_25.l0, (InterfaceC1110690ets) aLambdaS550S0200000_25.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        ((MainPendantView) aLambdaS550S0200000_25.l1).D2((Function0) aLambdaS550S0200000_25.l0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$9(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        return new C1110720etv((C1110880euB) aLambdaS550S0200000_25.l0, (InterfaceC1110690ets) aLambdaS550S0200000_25.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        InterfaceC1377840lql interfaceC1377840lql = ((CutSameMaterialViewModel) aLambdaS550S0200000_25.l1).e;
        if (interfaceC1377840lql != null) {
            interfaceC1377840lql.LIZ((Long) aLambdaS550S0200000_25.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        InterfaceC1377840lql interfaceC1377840lql = ((CutSameMaterialViewModel) aLambdaS550S0200000_25.l1).e;
        if (interfaceC1377840lql != null) {
            interfaceC1377840lql.LJJI((Long) aLambdaS550S0200000_25.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        return new NLERhythmPointRuntimeImplPublic(((NLEMediaSessionPublicWrapper) aLambdaS550S0200000_25.l1).LIZIZ(), (NLEEditor) aLambdaS550S0200000_25.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        return new NLEPlayerPublic(((NLEMediaSessionPublicWrapper) aLambdaS550S0200000_25.l1).LIZIZ(), ((NLEMediaSessionPublicWrapper) aLambdaS550S0200000_25.l1).LIZ, (NLEEditor) aLambdaS550S0200000_25.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS550S0200000_25 aLambdaS550S0200000_25) throws JSONException {
        ((LuckyCatLynxFragment) ((ALambdaS909S0100000_25) aLambdaS550S0200000_25.l1).l0).zV(((C1156790g6E) aLambdaS550S0200000_25.l0).LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        InterfaceC1377840lql interfaceC1377840lql = ((CutSameMaterialViewModel) aLambdaS550S0200000_25.l1).e;
        if (interfaceC1377840lql != null) {
            interfaceC1377840lql.LJIIJ((Long) aLambdaS550S0200000_25.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        ((C1161720gEB) aLambdaS550S0200000_25.l1).getClass();
        C1147990fs2.LIZLLL("LuckyCatContactConfig", "uploadContacts success");
        InterfaceC1161750gEE interfaceC1161750gEE = (InterfaceC1161750gEE) aLambdaS550S0200000_25.l0;
        if (interfaceC1161750gEE != null) {
            interfaceC1161750gEE.LIZ(1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        ((FragmentActivity) aLambdaS550S0200000_25.l0).getLifecycle().addObserver((C1109170erQ) aLambdaS550S0200000_25.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        InterfaceC1377840lql interfaceC1377840lql = ((CutSameMaterialViewModel) aLambdaS550S0200000_25.l1).e;
        if (interfaceC1377840lql != null) {
            interfaceC1377840lql.LJIILJJIL((Long) aLambdaS550S0200000_25.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        LottieAnimationView lottieAnimationView = ((AnimationDelegate) aLambdaS550S0200000_25.l1).LIZIZ;
        Intrinsics.checkNotNull(lottieAnimationView);
        lottieAnimationView.addAnimatorListener((Animator.AnimatorListener) aLambdaS550S0200000_25.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        CopyOnWriteArrayList<InterfaceC1139450feG> copyOnWriteArrayList = ((AnimationDelegate) aLambdaS550S0200000_25.l1).LJFF;
        final Animator.AnimatorListener animatorListener = (Animator.AnimatorListener) aLambdaS550S0200000_25.l0;
        copyOnWriteArrayList.add(new C1139460feH() { // from class: X.0feE
            @Override // X.C1139460feH, X.InterfaceC1139450feG
            public final void LIZ(C1139500feL c1139500feL) {
                animatorListener.onAnimationRepeat(ValueAnimator.ofInt(new int[0]));
            }

            @Override // X.C1139460feH, X.InterfaceC1139450feG
            public final void LIZIZ(C1139500feL c1139500feL) {
                animatorListener.onAnimationEnd(ValueAnimator.ofInt(new int[0]));
            }

            @Override // X.C1139460feH, X.InterfaceC1139450feG
            public final void LJFF(C1139500feL c1139500feL) {
                animatorListener.onAnimationCancel(ValueAnimator.ofInt(new int[0]));
            }

            @Override // X.C1139460feH, X.InterfaceC1139450feG
            public final void LJI(C1139500feL c1139500feL) {
                animatorListener.onAnimationStart(ValueAnimator.ofInt(new int[0]));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        LottieAnimationView lottieAnimationView = ((NewAnimationDelegate) aLambdaS550S0200000_25.l1).LIZJ;
        Intrinsics.checkNotNull(lottieAnimationView);
        lottieAnimationView.addAnimatorListener((Animator.AnimatorListener) aLambdaS550S0200000_25.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        CopyOnWriteArrayList<InterfaceC1139450feG> copyOnWriteArrayList = ((NewAnimationDelegate) aLambdaS550S0200000_25.l1).LJII;
        final Animator.AnimatorListener animatorListener = (Animator.AnimatorListener) aLambdaS550S0200000_25.l0;
        copyOnWriteArrayList.add(new C1139460feH() { // from class: X.0feF
            @Override // X.C1139460feH, X.InterfaceC1139450feG
            public final void LIZ(C1139500feL c1139500feL) {
                animatorListener.onAnimationRepeat(ValueAnimator.ofInt(new int[0]));
            }

            @Override // X.C1139460feH, X.InterfaceC1139450feG
            public final void LIZIZ(C1139500feL c1139500feL) {
                animatorListener.onAnimationEnd(ValueAnimator.ofInt(new int[0]));
            }

            @Override // X.C1139460feH, X.InterfaceC1139450feG
            public final void LJFF(C1139500feL c1139500feL) {
                animatorListener.onAnimationCancel(ValueAnimator.ofInt(new int[0]));
            }

            @Override // X.C1139460feH, X.InterfaceC1139450feG
            public final void LJI(C1139500feL c1139500feL) {
                animatorListener.onAnimationStart(ValueAnimator.ofInt(new int[0]));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        String str;
        AutoEnterFeedPlayletEntranceButtonDelegate autoEnterFeedPlayletEntranceButtonDelegate = (AutoEnterFeedPlayletEntranceButtonDelegate) aLambdaS550S0200000_25.l1;
        EntertainmentButtonInfo entertainmentButtonInfo = (EntertainmentButtonInfo) aLambdaS550S0200000_25.l0;
        if (entertainmentButtonInfo != null) {
            str = entertainmentButtonInfo.schema;
        } else {
            str = null;
        }
        autoEnterFeedPlayletEntranceButtonDelegate.LJ(5, str, false);
        ((AutoEnterFeedPlayletEntranceButtonDelegate) aLambdaS550S0200000_25.l1).LJII(LiveAudienceAvatarConfig.DEFAULT, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        InterfaceC1377840lql interfaceC1377840lql = ((CutSameMaterialViewModel) aLambdaS550S0200000_25.l1).e;
        if (interfaceC1377840lql != null) {
            interfaceC1377840lql.LJII((Long) aLambdaS550S0200000_25.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        String str;
        FeedPlayletEntranceButtonDelegate feedPlayletEntranceButtonDelegate = (FeedPlayletEntranceButtonDelegate) aLambdaS550S0200000_25.l1;
        EntertainmentButtonInfo entertainmentButtonInfo = (EntertainmentButtonInfo) aLambdaS550S0200000_25.l0;
        if (entertainmentButtonInfo != null) {
            str = entertainmentButtonInfo.schema;
        } else {
            str = null;
        }
        feedPlayletEntranceButtonDelegate.LJ(5, str, false);
        ((FeedPlayletEntranceButtonDelegate) aLambdaS550S0200000_25.l1).LJII(LiveAudienceAvatarConfig.DEFAULT, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        ((ManualEnterFeedPlayletEntranceButtonDelegate) aLambdaS550S0200000_25.l1).LJ(5, ((EntertainmentButtonSwitchConfig) aLambdaS550S0200000_25.l0).schema, true);
        ((ManualEnterFeedPlayletEntranceButtonDelegate) aLambdaS550S0200000_25.l1).LJII("no_auto_inner", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        String str;
        SeriesRecommendDelegate seriesRecommendDelegate = (SeriesRecommendDelegate) aLambdaS550S0200000_25.l1;
        EntertainmentButtonInfo entertainmentButtonInfo = (EntertainmentButtonInfo) aLambdaS550S0200000_25.l0;
        if (entertainmentButtonInfo != null) {
            str = entertainmentButtonInfo.schema;
        } else {
            str = null;
        }
        seriesRecommendDelegate.LJ(str, false);
        ((SeriesRecommendDelegate) aLambdaS550S0200000_25.l1).LJI(LiveAudienceAvatarConfig.DEFAULT, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        ViewGroup viewGroup;
        View view = ((C1141200fh5) aLambdaS550S0200000_25.l1).s;
        if (view != null && (viewGroup = (ViewGroup) aLambdaS550S0200000_25.l0) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS550S0200000_25 aLambdaS550S0200000_25) throws JSONException {
        JSONObject jSONObject = (JSONObject) aLambdaS550S0200000_25.l1;
        String str = ((C1131030fQg) aLambdaS550S0200000_25.l0).LJIIL;
        if (str == null) {
            str = "{}";
        }
        jSONObject.put("raw_data", new JSONObject(str));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        BizContactFollowTaskServiceImpl bizContactFollowTaskServiceImpl = (BizContactFollowTaskServiceImpl) aLambdaS550S0200000_25.l1;
        bizContactFollowTaskServiceImpl.LIZLLL = false;
        bizContactFollowTaskServiceImpl.LJ(new ALambdaS909S0100000_25((Function1) aLambdaS550S0200000_25.l0, (Function1<? super RemoteViews, Unit>) 195));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(((C957930avU) aLambdaS550S0200000_25.l1).LIZ, (HSImageView) aLambdaS550S0200000_25.l0);
        C957930avU c957930avU = (C957930avU) aLambdaS550S0200000_25.l1;
        c957930avU.getClass();
        c957930avU.LJFF = 0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        ((TaskSubmitter) aLambdaS550S0200000_25.l1).LJFF = false;
        Function2 function2 = (Function2) aLambdaS550S0200000_25.l0;
        if (function2 != null) {
            function2.invoke(null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        ((TaskSubmitter) aLambdaS550S0200000_25.l1).LJFF = false;
        Function2 function2 = (Function2) aLambdaS550S0200000_25.l0;
        if (function2 != null) {
            function2.invoke(null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        ((TaskSubmitter) aLambdaS550S0200000_25.l1).LJFF = false;
        Function2 function2 = (Function2) aLambdaS550S0200000_25.l0;
        if (function2 != null) {
            function2.invoke(null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        InterfaceC683340QkT interfaceC683340QkT = (InterfaceC683340QkT) ((Ref.ObjectRef) aLambdaS550S0200000_25.l0).element;
        if (interfaceC683340QkT != null) {
            interfaceC683340QkT.hide();
        }
        ((Function0) aLambdaS550S0200000_25.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        try {
            ((Function0) aLambdaS550S0200000_25.l0).invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.new91.MutliScenceManager$tryToAddView$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ((MutliScenceManager) aLambdaS550S0200000_25.l1).LIZ.LJIILJJIL(e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        CoinHotSwitchHelper coinHotSwitchHelper = (CoinHotSwitchHelper) aLambdaS550S0200000_25.l1;
        C1107600eot c1107600eot = (C1107600eot) aLambdaS550S0200000_25.l0;
        coinHotSwitchHelper.LIZ = c1107600eot;
        EventBusWrapper.post(new C1107730ep6(c1107600eot));
        coinHotSwitchHelper.LIZIZ = System.currentTimeMillis();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        CoinHotSwitchHelper coinHotSwitchHelper = (CoinHotSwitchHelper) aLambdaS550S0200000_25.l1;
        C1107600eot c1107600eot = (C1107600eot) aLambdaS550S0200000_25.l0;
        coinHotSwitchHelper.LIZ = c1107600eot;
        EventBusWrapper.post(new C1107730ep6(c1107600eot));
        coinHotSwitchHelper.LIZIZ = System.currentTimeMillis();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        ((IGoldBoosterDialog) aLambdaS550S0200000_25.l1).mobShowSuccessEvent((C0WJ2) aLambdaS550S0200000_25.l0, 0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        if (((C1134720fWd) aLambdaS550S0200000_25.l1).LIZJ) {
            IncentivePendantPresenter.LIZ.getClass();
            IncentivePendantPresenter.LJIIIZ = "circle";
        }
        Function0 function0 = (Function0) aLambdaS550S0200000_25.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        MainPendantView mainPendantView = (MainPendantView) aLambdaS550S0200000_25.l1;
        int i = MainPendantView.p1;
        mainPendantView.N2(false, false);
        Function0 function0 = (Function0) aLambdaS550S0200000_25.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        MainPendantView mainPendantView = (MainPendantView) aLambdaS550S0200000_25.l1;
        int i = MainPendantView.p1;
        mainPendantView.N2(false, false);
        Function0 function0 = (Function0) aLambdaS550S0200000_25.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) aLambdaS550S0200000_25.l0;
        if (interfaceC1132230fSc != null) {
            interfaceC1132230fSc.LJLLLLLL((C1132990fTq) aLambdaS550S0200000_25.l1, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        InterfaceC1132230fSc interfaceC1132230fSc = ((WatchVideoTaskComponent) aLambdaS550S0200000_25.l1).f;
        if (interfaceC1132230fSc != null) {
            interfaceC1132230fSc.LJIILJJIL((C1127330fKi) aLambdaS550S0200000_25.l0);
        }
        WatchVideoTaskComponent watchVideoTaskComponent = (WatchVideoTaskComponent) aLambdaS550S0200000_25.l1;
        watchVideoTaskComponent.e(watchVideoTaskComponent.h);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        List<INLEResourceDownloadStatusListener> list = ((NLEPlayerPublic) aLambdaS550S0200000_25.l1).LJJII;
        NLEResourceNode nLEResourceNode = (NLEResourceNode) aLambdaS550S0200000_25.l0;
        for (INLEResourceDownloadStatusListener iNLEResourceDownloadStatusListener : list) {
            if (iNLEResourceDownloadStatusListener != null) {
                iNLEResourceDownloadStatusListener.onStart(nLEResourceNode);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MiOrVivoSysGuideStrategy$Companion$showPermissionPage$dialogListener$1$1$2_invoke");
        final Context context = (Context) aLambdaS550S0200000_25.l1;
        final C1116390f34 c1116390f34 = (C1116390f34) aLambdaS550S0200000_25.l0;
        transmitHandler.postDelayed(new Runnable() { // from class: X.0f3i
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1116810f3k.LIZLLL(context, c1116390f34, true);
            }
        }, 400L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        IMessageModel iMessageModelMapMessage = ((C1100580edZ) aLambdaS550S0200000_25.l1).LIZ.mapMessage((IMProxyMessage) aLambdaS550S0200000_25.l0);
        Iterator it = ((C1100580edZ) aLambdaS550S0200000_25.l1).LIZIZ.iterator();
        while (it.hasNext()) {
            ((IGlobalPigeonMessageObserver) it.next()).onAddMessage(iMessageModelMapMessage);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        IMessageModel iMessageModelMapMessage = ((C1100580edZ) aLambdaS550S0200000_25.l1).LIZ.mapMessage((IMProxyMessage) aLambdaS550S0200000_25.l0);
        Iterator it = ((C1100580edZ) aLambdaS550S0200000_25.l1).LIZIZ.iterator();
        while (it.hasNext()) {
            ((IGlobalPigeonMessageObserver) it.next()).onUpdateMessage(iMessageModelMapMessage, 10001);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        IMessageModel iMessageModelMapMessage = ((C1100580edZ) aLambdaS550S0200000_25.l1).LIZ.mapMessage((IMProxyMessage) aLambdaS550S0200000_25.l0);
        Iterator it = ((C1100580edZ) aLambdaS550S0200000_25.l1).LIZIZ.iterator();
        while (it.hasNext()) {
            ((IGlobalPigeonMessageObserver) it.next()).onUpdateMessage(iMessageModelMapMessage, 10000);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        String str = ((CampaignShakeServiceImpl) aLambdaS550S0200000_25.l1).LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addShakeListener onShake() 触发摇一摇 ");
        sb.append((IShakeListener) aLambdaS550S0200000_25.l0);
        C1147990fs2.LIZ(str, StringBuilderCache.release(sb));
        ((IShakeListener) aLambdaS550S0200000_25.l0).hearShake();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        PublishSubject publishSubjectCreate = PublishSubject.create();
        ((MaintainFavoritesFolderDialog) aLambdaS550S0200000_25.l1).excessTextLimitToastDisposable = publishSubjectCreate.throttleFirst(3L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2((Context) aLambdaS550S0200000_25.l0, 79), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(320), 43));
        return publishSubjectCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        ((ChallengeTaskPublishTask) aLambdaS550S0200000_25.l1).LJI().mobShowSuccessEvent(((ChallengeTaskPublishTask) aLambdaS550S0200000_25.l1).LJFF(), 0, false);
        ((C856600XcF) aLambdaS550S0200000_25.l0).LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        RectangleCoverPushWidget rectangleCoverPushWidget = (RectangleCoverPushWidget) aLambdaS550S0200000_25.l1;
        rectangleCoverPushWidget.onAutoDismissed = null;
        rectangleCoverPushWidget.onUserDissmiss = null;
        Function0 function0 = (Function0) aLambdaS550S0200000_25.l0;
        if (function0 != null) {
            function0.invoke();
        }
        RectangleCoverPushWidget rectangleCoverPushWidget2 = (RectangleCoverPushWidget) aLambdaS550S0200000_25.l1;
        AVInnerPushMessage aVInnerPushMessage = rectangleCoverPushWidget2.curMessage;
        if (aVInnerPushMessage != null) {
            rectangleCoverPushWidget2.logInAppPushEvent(aVInnerPushMessage, "click");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        C1025390cgI c1025390cgI = ((PageChangeScene) aLambdaS550S0200000_25.l1).LIZLLL;
        if (c1025390cgI != null && !Intrinsics.areEqual(c1025390cgI, (C1025390cgI) aLambdaS550S0200000_25.l0)) {
            List<String> list = ((PageChangeScene) aLambdaS550S0200000_25.l1).LJ;
            C1025390cgI c1025390cgI2 = (C1025390cgI) aLambdaS550S0200000_25.l0;
            Intrinsics.checkNotNull(c1025390cgI2);
            if (list.contains(c1025390cgI2.LIZ)) {
                ((PageChangeScene) aLambdaS550S0200000_25.l1).LIZIZ(Boolean.TRUE);
            }
        }
        ((PageChangeScene) aLambdaS550S0200000_25.l1).LIZLLL = (C1025390cgI) aLambdaS550S0200000_25.l0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        String str;
        ((AutoEnterFeedPlayletEntranceButtonDelegate) aLambdaS550S0200000_25.l1).LJIIJ();
        AutoEnterFeedPlayletEntranceButtonDelegate autoEnterFeedPlayletEntranceButtonDelegate = (AutoEnterFeedPlayletEntranceButtonDelegate) aLambdaS550S0200000_25.l1;
        EntertainmentButtonInfo entertainmentButtonInfo = (EntertainmentButtonInfo) aLambdaS550S0200000_25.l0;
        if (entertainmentButtonInfo != null) {
            str = entertainmentButtonInfo.schema;
        } else {
            str = null;
        }
        autoEnterFeedPlayletEntranceButtonDelegate.LJ(5, str, false);
        ((AutoEnterFeedPlayletEntranceButtonDelegate) aLambdaS550S0200000_25.l1).LJII(LiveAudienceAvatarConfig.DEFAULT, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        String str;
        ((AutoEnterFeedPlayletEntranceButtonDelegate) aLambdaS550S0200000_25.l1).LJIIJ();
        AutoEnterFeedPlayletEntranceButtonDelegate autoEnterFeedPlayletEntranceButtonDelegate = (AutoEnterFeedPlayletEntranceButtonDelegate) aLambdaS550S0200000_25.l1;
        EntertainmentButtonInfo entertainmentButtonInfo = (EntertainmentButtonInfo) aLambdaS550S0200000_25.l0;
        if (entertainmentButtonInfo != null) {
            str = entertainmentButtonInfo.schema;
        } else {
            str = null;
        }
        autoEnterFeedPlayletEntranceButtonDelegate.LJ(5, str, false);
        ((AutoEnterFeedPlayletEntranceButtonDelegate) aLambdaS550S0200000_25.l1).LJII(LiveAudienceAvatarConfig.DEFAULT, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        String str;
        ((SeriesRecommendDelegate) aLambdaS550S0200000_25.l1).LJIIIIZZ();
        SeriesRecommendDelegate seriesRecommendDelegate = (SeriesRecommendDelegate) aLambdaS550S0200000_25.l1;
        EntertainmentButtonInfo entertainmentButtonInfo = (EntertainmentButtonInfo) aLambdaS550S0200000_25.l0;
        if (entertainmentButtonInfo != null) {
            str = entertainmentButtonInfo.schema;
        } else {
            str = null;
        }
        seriesRecommendDelegate.LJ(str, false);
        ((SeriesRecommendDelegate) aLambdaS550S0200000_25.l1).LJI(LiveAudienceAvatarConfig.DEFAULT, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        String str;
        ((SeriesRecommendDelegate) aLambdaS550S0200000_25.l1).LJIIIIZZ();
        SeriesRecommendDelegate seriesRecommendDelegate = (SeriesRecommendDelegate) aLambdaS550S0200000_25.l1;
        EntertainmentButtonInfo entertainmentButtonInfo = (EntertainmentButtonInfo) aLambdaS550S0200000_25.l0;
        if (entertainmentButtonInfo != null) {
            str = entertainmentButtonInfo.schema;
        } else {
            str = null;
        }
        seriesRecommendDelegate.LJ(str, false);
        ((SeriesRecommendDelegate) aLambdaS550S0200000_25.l1).LJI(LiveAudienceAvatarConfig.DEFAULT, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTask fail task:");
        sb.append(((ActionTaskModel) aLambdaS550S0200000_25.l0).getGlobalTaskId());
        ALog.i("VideoTaskExecutor", StringBuilderCache.release(sb));
        IExecuteCallback iExecuteCallback = VideoTaskExecutor.LJII;
        if (iExecuteCallback != null) {
            iExecuteCallback.onFailure((ActionTaskModel) aLambdaS550S0200000_25.l0, VideoTaskExecutor.LJI);
        }
        ((Function1) aLambdaS550S0200000_25.l1).invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        ((VideoTaskHelper) aLambdaS550S0200000_25.l1).LIZIZ().LIZLLL(new ALambdaS498S0200000_25((VideoTaskHelper) aLambdaS550S0200000_25.l1, (InterfaceC1102410egW) aLambdaS550S0200000_25.l0, 52), AFLambdaS438S0000000_25.get$arr$(19), MapsKt__MapsKt.emptyMap(), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        List listLLJZIJLIL = ((SwitchComponent) aLambdaS550S0200000_25.l1).a.LLJZIJLIL(InterfaceC1128290fMG.class);
        if (listLLJZIJLIL != null) {
            Iterator it = listLLJZIJLIL.iterator();
            while (it.hasNext()) {
                ((InterfaceC1128290fMG) it.next()).LJJJJL(1.0f);
            }
        }
        Function0 function0 = (Function0) aLambdaS550S0200000_25.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        C1132990fTq c1132990fTq;
        ALog.i(((PendantLayerFactoryImpl) aLambdaS550S0200000_25.l1).LIZ, "fade in finish");
        Function0 function0 = (Function0) aLambdaS550S0200000_25.l0;
        if (function0 != null) {
            function0.invoke();
        }
        C1128350fMM c1128350fMM = C1128350fMM.LIZ;
        c1128350fMM.LIZIZ(AFLambdaS383S0000000_25.get$arr$(637));
        InterfaceC1126360fJ9 interfaceC1126360fJ9 = (InterfaceC1126360fJ9) C1128380fMP.LIZ(InterfaceC1126360fJ9.class);
        if (interfaceC1126360fJ9 != null) {
            C1128360fMN c1128360fMNLIZ = c1128350fMM.LIZ();
            if (c1128360fMNLIZ != null) {
                c1132990fTq = c1128360fMNLIZ.LIZ;
            } else {
                c1132990fTq = null;
            }
            interfaceC1126360fJ9.LLLFZ(c1132990fTq);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        List listLLJZIJLIL = ((C1131430fRK) aLambdaS550S0200000_25.l1).a.LLJZIJLIL(InterfaceC1131660fRh.class);
        if (listLLJZIJLIL != null) {
            Iterator it = listLLJZIJLIL.iterator();
            while (it.hasNext()) {
                ((InterfaceC1131660fRh) it.next()).LLLLIILL(null, false);
            }
        }
        Function0 function0 = (Function0) aLambdaS550S0200000_25.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        C1116820f3l c1116820f3l = (C1116820f3l) aLambdaS550S0200000_25.l1;
        C1116650f3U c1116650f3U = c1116820f3l.LIZ;
        if (c1116650f3U.LIZ) {
            InterfaceC1116930f3w interfaceC1116930f3w = C1110460etV.LIZIZ;
            if (interfaceC1116930f3w != null) {
                interfaceC1116930f3w.LIZ(c1116650f3U.LIZIZ);
            }
            c1116820f3l.LIZIZ.postDelayed(c1116820f3l.LIZJ, 1000L);
        }
        C1116820f3l c1116820f3l2 = (C1116820f3l) aLambdaS550S0200000_25.l1;
        c1116820f3l2.getClass();
        InterfaceC1116930f3w interfaceC1116930f3w2 = C1110460etV.LIZIZ;
        if (interfaceC1116930f3w2 != null) {
            interfaceC1116930f3w2.LJI(c1116820f3l2.LIZLLL);
        }
        InterfaceC1116930f3w interfaceC1116930f3w3 = C1110460etV.LIZIZ;
        if (interfaceC1116930f3w3 != null) {
            interfaceC1116930f3w3.LJFF(System.currentTimeMillis());
        }
        InterfaceC1116930f3w interfaceC1116930f3w4 = C1110460etV.LIZIZ;
        if (interfaceC1116930f3w4 != null) {
            interfaceC1116930f3w4.LIZLLL(c1116820f3l2.LIZLLL);
        }
        C1116820f3l c1116820f3l3 = (C1116820f3l) aLambdaS550S0200000_25.l1;
        Context context = (Context) aLambdaS550S0200000_25.l0;
        String appWidgetKey = c1116820f3l3.LIZ.LIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appWidgetKey, "appWidgetKey");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        AppWidgetKey appWidgetKeyLIZIZ = C1117860f5R.LIZIZ(c1116820f3l3.LIZ.LIZIZ);
        if (appWidgetKeyLIZIZ != null) {
            C439870H6o.LIZ.getClass();
            C1116340f2z.LJ(applicationContext, appWidgetKeyLIZIZ, C439870H6o.LJ(applicationContext), TokenCert.Companion.with("bpea-desktop_app_to_open_shortcut_permission"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        INewIAAClickFreeUtilService iNewIAAClickFreeUtilServiceLIZIZ;
        String str;
        Context context;
        LifecycleOwner lifecycleOwner;
        FeedParam feedParamLJJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INewIAAClickFreeUtilService.class, false);
        if (serviceFromMap != null) {
            iNewIAAClickFreeUtilServiceLIZIZ = (INewIAAClickFreeUtilService) serviceFromMap;
        } else {
            iNewIAAClickFreeUtilServiceLIZIZ = NewIAAClickFreeUtilService.LIZIZ();
        }
        if (iNewIAAClickFreeUtilServiceLIZIZ != null) {
            EntertainmentButtonInfo entertainmentButtonInfo = (EntertainmentButtonInfo) aLambdaS550S0200000_25.l0;
            String eventType = null;
            if (entertainmentButtonInfo != null) {
                str = entertainmentButtonInfo.schema;
            } else {
                str = null;
            }
            QContext qContext = ((FeedPlayletEntranceButtonDelegate) aLambdaS550S0200000_25.l1).LIZIZ;
            if (qContext != null) {
                context = qContext.context();
            } else {
                context = null;
            }
            QContext qContext2 = ((FeedPlayletEntranceButtonDelegate) aLambdaS550S0200000_25.l1).LIZIZ;
            if (qContext2 != null) {
                lifecycleOwner = qContext2.lifecycleOwner();
            } else {
                lifecycleOwner = null;
            }
            FeedPlayletEntranceButtonDelegate feedPlayletEntranceButtonDelegate = (FeedPlayletEntranceButtonDelegate) aLambdaS550S0200000_25.l1;
            Aweme aweme = feedPlayletEntranceButtonDelegate.LIZJ;
            VideoItemParams videoItemParams = feedPlayletEntranceButtonDelegate.LIZLLL;
            if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
                eventType = feedParamLJJ.getEventType();
            }
            FeedPlayletEntranceButtonDelegate feedPlayletEntranceButtonDelegate2 = (FeedPlayletEntranceButtonDelegate) aLambdaS550S0200000_25.l1;
            iNewIAAClickFreeUtilServiceLIZIZ.LIZ(str, context, lifecycleOwner, aweme, eventType, feedPlayletEntranceButtonDelegate2.LJII, feedPlayletEntranceButtonDelegate2.LJI, "new_iaa_click_free_watch_btn", "");
        }
        ((FeedPlayletEntranceButtonDelegate) aLambdaS550S0200000_25.l1).LJII("block_inner", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        Boolean value;
        boolean z;
        InterfaceC1103330ei0<Boolean> interfaceC1103330ei0 = ((LivePreviewRule) aLambdaS550S0200000_25.l1).LJFF;
        if (interfaceC1103330ei0 != null) {
            value = interfaceC1103330ei0.getValue();
        } else {
            value = null;
        }
        if (((Long) aLambdaS550S0200000_25.l0) != null) {
            LivePreviewRule livePreviewRule = (LivePreviewRule) aLambdaS550S0200000_25.l1;
            if (new LongRange(1L, ((LivePreviewRule) aLambdaS550S0200000_25.l1).LIZLLL).contains(((Long) aLambdaS550S0200000_25.l0).longValue()) && Intrinsics.areEqual(value, Boolean.TRUE)) {
                z = true;
            } else {
                z = false;
            }
            livePreviewRule.LIZIZ(Boolean.valueOf(z));
        }
        String str = ((LivePreviewRule) aLambdaS550S0200000_25.l1).LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current time is ");
        sb.append((Long) aLambdaS550S0200000_25.l0);
        sb.append(", rule： ");
        sb.append(((LivePreviewRule) aLambdaS550S0200000_25.l1).LIZLLL);
        sb.append(",isPlaying:");
        sb.append(value);
        ALog.d(str, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        String str;
        boolean zContains;
        String str2;
        PageRule pageRule = (PageRule) aLambdaS550S0200000_25.l1;
        if (pageRule.LIZLLL.isEmpty()) {
            zContains = ((PageRule) aLambdaS550S0200000_25.l1).LJ;
        } else {
            List<String> list = ((PageRule) aLambdaS550S0200000_25.l1).LIZLLL;
            C1025390cgI c1025390cgI = (C1025390cgI) aLambdaS550S0200000_25.l0;
            if (c1025390cgI == null || (str = c1025390cgI.LIZ) == null) {
                str = "";
            }
            zContains = list.contains(str);
        }
        pageRule.LIZIZ(Boolean.valueOf(zContains));
        String str3 = ((PageRule) aLambdaS550S0200000_25.l1).LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current page is ");
        C1025390cgI c1025390cgI2 = (C1025390cgI) aLambdaS550S0200000_25.l0;
        if (c1025390cgI2 != null) {
            str2 = c1025390cgI2.LIZ;
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append(", rule ");
        sb.append(((PageRule) aLambdaS550S0200000_25.l1).LIZLLL);
        ALog.d(str3, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        String str;
        ((PageRuleV2) aLambdaS550S0200000_25.l1).LJ = (C1025390cgI) aLambdaS550S0200000_25.l0;
        String value = PageRuleV2.LJIIIIZZ.a.getValue();
        Function2<String, String, Boolean> function2 = ((PageRuleV2) aLambdaS550S0200000_25.l1).LIZLLL;
        C1025390cgI c1025390cgI = (C1025390cgI) aLambdaS550S0200000_25.l0;
        String str2 = null;
        if (c1025390cgI != null) {
            str = c1025390cgI.LIZ;
        } else {
            str = null;
        }
        ((PageRuleV2) aLambdaS550S0200000_25.l1).LIZIZ(Boolean.valueOf(function2.invoke(str, value).booleanValue()));
        String str3 = ((PageRuleV2) aLambdaS550S0200000_25.l1).LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current page is ");
        C1025390cgI c1025390cgI2 = (C1025390cgI) aLambdaS550S0200000_25.l0;
        if (c1025390cgI2 != null) {
            str2 = c1025390cgI2.LIZ;
        }
        sb.append(str2);
        sb.append("|refer:");
        sb.append(value);
        ALog.d(str3, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        boolean z;
        VideoTimeRule videoTimeRule = (VideoTimeRule) aLambdaS550S0200000_25.l1;
        Long l = (Long) aLambdaS550S0200000_25.l0;
        Intrinsics.checkNotNull(l);
        if (l.longValue() <= ((VideoTimeRule) aLambdaS550S0200000_25.l1).LIZLLL) {
            z = true;
        } else {
            z = false;
        }
        videoTimeRule.LIZIZ(Boolean.valueOf(z));
        String str = ((VideoTimeRule) aLambdaS550S0200000_25.l1).LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current time is ");
        sb.append((Long) aLambdaS550S0200000_25.l0);
        sb.append(", rule： ");
        sb.append(((VideoTimeRule) aLambdaS550S0200000_25.l1).LIZLLL);
        ALog.d(str, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        List<C1104920ekZ> listLJ;
        ContactFollowTaskRequest.API api = ContactFollowTaskRequest.LIZ;
        ALog.i("ContactFollowTaskRequest", "refresh task list success");
        C1104750ekI c1104750ekILIZ = ((C1104760ekJ) aLambdaS550S0200000_25.l1).LIZ();
        if (c1104750ekILIZ != null && (listLJ = c1104750ekILIZ.LJ()) != null && (!listLJ.isEmpty())) {
            ((Function1) aLambdaS550S0200000_25.l0).invoke(listLJ.get(0));
            C1105090ekq.LIZJ(0, "");
        } else {
            ALog.i("ContactFollowTaskRequest", "provide task list empty");
            ((Function1) aLambdaS550S0200000_25.l0).invoke(null);
            C1105090ekq.LIZJ(-1, "return empty");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        PayTributeRuleManager payTributeRuleManager = (PayTributeRuleManager) aLambdaS550S0200000_25.l1;
        C1127740fLN c1127740fLN = (C1127740fLN) aLambdaS550S0200000_25.l0;
        payTributeRuleManager.getClass();
        boolean zAreEqual = Intrinsics.areEqual(c1127740fLN.LIZ("PinchMode"), Boolean.TRUE);
        if (payTributeRuleManager.i == zAreEqual) {
            C1127440fKt c1127440fKt = C1127440fKt.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleVideoInfoChange 清屏模式没有发生变化，isPinchMode = ");
            sb.append(payTributeRuleManager.i);
            sb.append(", return;");
            c1127440fKt.LIZIZ("PayTributeRuleManager", StringBuilderCache.release(sb));
        } else {
            C1127440fKt c1127440fKt2 = C1127440fKt.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleVideoInfoChange 清屏模式发生变化 isPinchMode = ");
            sb2.append(zAreEqual);
            c1127440fKt2.LIZIZ("PayTributeRuleManager", StringBuilderCache.release(sb2));
            payTributeRuleManager.i = zAreEqual;
            payTributeRuleManager.LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        DuxPopover duxPopover = ((CoinBubbleManager) aLambdaS550S0200000_25.l1).LIZ;
        if (duxPopover != null) {
            duxPopover.LJFF();
        }
        CoinBubbleManager coinBubbleManager = (CoinBubbleManager) aLambdaS550S0200000_25.l1;
        DuxPopover.Builder builder = new DuxPopover.Builder(((C1107580eor) aLambdaS550S0200000_25.l0).LIZ);
        builder.setAutoDismissDelayMillis(((C1107580eor) aLambdaS550S0200000_25.l0).LJI);
        builder.setBubbleText(((C1107580eor) aLambdaS550S0200000_25.l0).LJFF);
        builder.setOnClickListener((CoinBubbleManager) aLambdaS550S0200000_25.l1);
        CoinBubbleManager listener = (CoinBubbleManager) aLambdaS550S0200000_25.l1;
        builder.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        builder.LJIJJLI = listener;
        builder.setOnDismissListener((CoinBubbleManager) aLambdaS550S0200000_25.l1);
        builder.setOutSideTouchable(false);
        builder.setXOffset(((C1107580eor) aLambdaS550S0200000_25.l0).LIZLLL);
        builder.setYOffset(((C1107580eor) aLambdaS550S0200000_25.l0).LJ);
        coinBubbleManager.LIZ = builder.build();
        DuxPopover duxPopover2 = ((CoinBubbleManager) aLambdaS550S0200000_25.l1).LIZ;
        if (duxPopover2 != null) {
            C1107580eor c1107580eor = (C1107580eor) aLambdaS550S0200000_25.l0;
            duxPopover2.show(c1107580eor.LIZIZ, c1107580eor.LIZJ, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        TemplateSource templateSource = ((TemplateService.TemplateSourceBinder) aLambdaS550S0200000_25.l0).e;
        if (templateSource != null) {
            TemplateService.TemplateSourceBinder.StickyPrepareListener stickyPrepareListener = (TemplateService.TemplateSourceBinder.StickyPrepareListener) aLambdaS550S0200000_25.l1;
            TemplateService.TemplateSourceStatus templateSourceStatus = TemplateService.TemplateSourceStatus.SUCCESS;
            stickyPrepareListener.getClass();
            Intrinsics.checkNotNullParameter(templateSourceStatus, "<set-?>");
            stickyPrepareListener.LJIIIIZZ = templateSourceStatus;
            List<VideoSegment> videoSegment = templateSource.LLJJIJIIJIL();
            Intrinsics.checkNotNullExpressionValue(videoSegment, "videoSegment");
            ArrayList<MediaItem> arrayListLIZLLL = C1113650eye.LIZLLL(videoSegment);
            stickyPrepareListener.LIZ = arrayListLIZLLL;
            List<TextSegment> textSegments = templateSource.LLJJIJI();
            Intrinsics.checkNotNullExpressionValue(textSegments, "textSegments");
            ArrayList<TextItem> arrayListLIZJ = C1113650eye.LIZJ(textSegments);
            stickyPrepareListener.LIZIZ = arrayListLIZJ;
            Iterator it = ((ArrayList) stickyPrepareListener.LJII).iterator();
            while (it.hasNext()) {
                ((InterfaceC1113720eyl) it.next()).LJJJJLI(arrayListLIZLLL, arrayListLIZJ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        NormalizedExtendData normalizedExtendDataLIZIZ;
        ((C1132250fSe) aLambdaS550S0200000_25.l1).getClass();
        C1132990fTq c1132990fTq = (C1132990fTq) aLambdaS550S0200000_25.l0;
        if (c1132990fTq != null && (normalizedExtendDataLIZIZ = C1132830fTa.LIZIZ(c1132990fTq, null, true)) != null) {
            InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) ((C1132250fSe) aLambdaS550S0200000_25.l1).a.query(InterfaceC1132230fSc.class);
            if (interfaceC1132230fSc != null) {
                final C1132250fSe c1132250fSe = (C1132250fSe) aLambdaS550S0200000_25.l1;
                interfaceC1132230fSc.LLLLZLL(normalizedExtendDataLIZIZ, new C1126450fJI() { // from class: X.0fSH
                    @Override // X.C1126450fJI, X.InterfaceC1133320fUN
                    public final void LIZJ(boolean z) {
                        InterfaceC1132010fSG interfaceC1132010fSG = (InterfaceC1132010fSG) c1132250fSe.a.query(InterfaceC1132010fSG.class);
                        if (interfaceC1132010fSG != null) {
                            interfaceC1132010fSG.LLJJJJ();
                        }
                    }
                });
            }
        } else {
            InterfaceC1132010fSG interfaceC1132010fSG = (InterfaceC1132010fSG) ((C1132250fSe) aLambdaS550S0200000_25.l1).a.query(InterfaceC1132010fSG.class);
            if (interfaceC1132010fSG != null) {
                interfaceC1132010fSG.LLJJJJ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        List<InterfaceC1125270fHO> listLIZLLL = ((PendantPipelineComponent) aLambdaS550S0200000_25.l1).a.LIZLLL();
        if (listLIZLLL != null) {
            PendantPipelineComponent pendantPipelineComponent = (PendantPipelineComponent) aLambdaS550S0200000_25.l1;
            C1133650fUu c1133650fUu = (C1133650fUu) aLambdaS550S0200000_25.l0;
            for (Object obj : listLIZLLL) {
                if (!Intrinsics.areEqual(obj, pendantPipelineComponent) && (obj instanceof AbstractC1133610fUq)) {
                    ((AbstractC1133610fUq) obj).LJJIJL(c1133650fUu);
                }
            }
        }
        List<InterfaceC1125270fHO> listLIZLLL2 = ((PendantPipelineComponent) aLambdaS550S0200000_25.l1).a.LIZLLL();
        if (listLIZLLL2 != null) {
            PendantPipelineComponent pendantPipelineComponent2 = (PendantPipelineComponent) aLambdaS550S0200000_25.l1;
            C1133650fUu c1133650fUu2 = (C1133650fUu) aLambdaS550S0200000_25.l0;
            for (Object obj2 : listLIZLLL2) {
                if (!Intrinsics.areEqual(obj2, pendantPipelineComponent2) && (obj2 instanceof AbstractC1133610fUq)) {
                    ((AbstractC1133610fUq) obj2).LLJJIII(c1133650fUu2);
                }
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        List<InterfaceC1125270fHO> listLIZLLL = ((PendantPipelineComponent) aLambdaS550S0200000_25.l1).a.LIZLLL();
        if (listLIZLLL != null) {
            PendantPipelineComponent pendantPipelineComponent = (PendantPipelineComponent) aLambdaS550S0200000_25.l1;
            C1133640fUt c1133640fUt = (C1133640fUt) aLambdaS550S0200000_25.l0;
            for (Object obj : listLIZLLL) {
                if (!Intrinsics.areEqual(obj, pendantPipelineComponent) && (obj instanceof AbstractC1133610fUq)) {
                    ((AbstractC1133610fUq) obj).LJJJZ(c1133640fUt);
                }
            }
        }
        List<InterfaceC1125270fHO> listLIZLLL2 = ((PendantPipelineComponent) aLambdaS550S0200000_25.l1).a.LIZLLL();
        if (listLIZLLL2 != null) {
            PendantPipelineComponent pendantPipelineComponent2 = (PendantPipelineComponent) aLambdaS550S0200000_25.l1;
            C1133640fUt c1133640fUt2 = (C1133640fUt) aLambdaS550S0200000_25.l0;
            for (Object obj2 : listLIZLLL2) {
                if (!Intrinsics.areEqual(obj2, pendantPipelineComponent2) && (obj2 instanceof AbstractC1133610fUq)) {
                    ((AbstractC1133610fUq) obj2).LJLLJ(c1133640fUt2);
                }
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        ((C1131500fRR) aLambdaS550S0200000_25.l1).b = false;
        InterfaceC1131620fRd interfaceC1131620fRd = (InterfaceC1131620fRd) C1128930fNI.LIZ(InterfaceC1131620fRd.class);
        if (interfaceC1131620fRd != null) {
            IShoppingAllowanceService iShoppingAllowanceService = (IShoppingAllowanceService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IShoppingAllowanceService.class));
            if (iShoppingAllowanceService != null) {
                iShoppingAllowanceService.LIZ();
            }
            interfaceC1131620fRd.LJJLIIIJL(true, null);
        }
        Iterator<InterfaceC1130900fQT> it = ((C1131500fRR) aLambdaS550S0200000_25.l1).a.b.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1130900fQT next = it.next();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.ss.android.ugc.pendant_base.view.gift.NewGiftPendant");
            ((NewGiftPendant) next).getShoppingNormalRightExtendBlock().LIZJ(null, false);
        }
        Function0 function0 = (Function0) aLambdaS550S0200000_25.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        C1134100fVd c1134100fVdLIZJ;
        int iIntValue;
        Integer numLIZ;
        ((UploadStrokeTaskComponent) aLambdaS550S0200000_25.l1).LLIFFJFJJ();
        UploadStrokeTaskComponent uploadStrokeTaskComponent = (UploadStrokeTaskComponent) aLambdaS550S0200000_25.l1;
        C1133700fUz c1133700fUz = (C1133700fUz) ((C1139710feg) aLambdaS550S0200000_25.l0).LIZ();
        if (c1133700fUz != null) {
            c1134100fVdLIZJ = c1133700fUz.LIZJ();
        } else {
            c1134100fVdLIZJ = null;
        }
        uploadStrokeTaskComponent.c = c1134100fVdLIZJ;
        UploadStrokeTaskComponent uploadStrokeTaskComponent2 = (UploadStrokeTaskComponent) aLambdaS550S0200000_25.l1;
        C1134100fVd c1134100fVd = uploadStrokeTaskComponent2.c;
        if (c1134100fVd != null && (numLIZ = c1134100fVd.LIZ()) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = ((UploadStrokeTaskComponent) aLambdaS550S0200000_25.l1).j;
        }
        uploadStrokeTaskComponent2.j = iIntValue;
        Task.callInBackground(new ACallableS412S0100000_25((UploadStrokeTaskComponent) aLambdaS550S0200000_25.l1, 39));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        try {
            File file = new File((File) aLambdaS550S0200000_25.l0, "resources/");
            if (!file.exists()) {
                file.mkdirs();
            }
            ArrayList<NLEResourceNode> arrayListLJI = ((NLEEditor) aLambdaS550S0200000_25.l1).LJI();
            Intrinsics.checkNotNullExpressionValue(arrayListLJI, "editor.allResources");
            Iterator<NLEResourceNode> it = arrayListLJI.iterator();
            while (it.hasNext()) {
                NLEResourceNode next = it.next();
                File file2 = new File(next.LJ());
                if (next.LJIIJ() && file2.exists()) {
                    File file3 = new File(file, file2.getName());
                    next.LJIILJJIL(file3.getAbsolutePath());
                    FilesKt__UtilsKt.copyRecursively(file2, file3, false, AFLambdaS432S0000000_19.get$arr$(7));
                }
            }
            ((NLEEditor) aLambdaS550S0200000_25.l1).LIZJ();
            ((NLEEditor) aLambdaS550S0200000_25.l1).LJFF();
            ((NLEEditor) aLambdaS550S0200000_25.l1).LJIJ(0L, 0L);
            String draftData = ((NLEEditor) aLambdaS550S0200000_25.l1).LJIIZILJ();
            File file4 = new File((File) aLambdaS550S0200000_25.l0, "draft.json");
            Intrinsics.checkNotNullExpressionValue(draftData, "draftData");
            FilesKt__FileReadWriteKt.writeText$default(file4, draftData, null, 2, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.nleeditor.NLEDebugUtilsKt$storeNLEModel$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS550S0200000_25 aLambdaS550S0200000_25) throws Throwable {
        String path;
        BulletTaskTabFragment$$special$$inlined$apply$lambda$1 bulletTaskTabFragment$$special$$inlined$apply$lambda$1 = (BulletTaskTabFragment$$special$$inlined$apply$lambda$1) aLambdaS550S0200000_25.l1;
        BulletTaskTabFragment bulletTaskTabFragment = bulletTaskTabFragment$$special$$inlined$apply$lambda$1.LIZIZ;
        String str = (String) bulletTaskTabFragment$$special$$inlined$apply$lambda$1.LIZ.element;
        C1156440g5f c1156440g5f = (C1156440g5f) aLambdaS550S0200000_25.l0;
        bulletTaskTabFragment.getClass();
        if (c1156440g5f != null) {
            try {
                String strLJFF = C1155470g46.LJFF(str);
                if (TextUtils.isEmpty(strLJFF)) {
                    path = "";
                } else {
                    path = Uri.parse(strLJFF).getPath();
                }
                Intrinsics.checkExpressionValueIsNotNull(path, "path");
                if (c1156440g5f.LIZIZ(path) && c1156440g5f.LJII()) {
                    PreloadConfig preloadConfigLJIIIZ = c1156440g5f.LJIIIZ(path);
                    if (preloadConfigLJIIIZ != null) {
                        ForestLoader forestLoader = ForestLoader.INSTANCE;
                        ForestLoader.preload$default(forestLoader, forestLoader.getDefault(), preloadConfigLJIIIZ, "ug_task_page", null, null, false, 56, null);
                        C1160410gC4.LIZJ("LuckyCatBulletFragment", "do preload in task page");
                        if (c1156440g5f.LJFF()) {
                            PrefetchV2 prefetchV2 = PrefetchV2.INSTANCE;
                            Uri uri = Uri.parse(str);
                            Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(configUrl)");
                            prefetchV2.prefetchBySchemaUri(uri, null, "default_bid");
                            C1160410gC4.LIZJ("LuckyCatBulletFragment", "do prefetch in task page");
                        }
                    }
                } else if (c1156440g5f.LJFF() && str != null) {
                    PrefetchV2 prefetchV22 = PrefetchV2.INSTANCE;
                    Uri uri2 = Uri.parse(str);
                    Intrinsics.checkExpressionValueIsNotNull(uri2, "Uri.parse(configUrl)");
                    prefetchV22.prefetchBySchemaUri(uri2, null, "default_bid");
                    C1160410gC4.LIZJ("LuckyCatBulletFragment", "do prefetch in task page");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ly.bul18", "preifnee", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Exception: ");
                sb.append(e.getMessage());
                C1160410gC4.LIZIZ("LuckyCatBulletFragment", StringBuilderCache.release(sb));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS550S0200000_25 aLambdaS550S0200000_25) throws JSONException {
        C1156800g6F c1156800g6F = ((LuckyCatLynxFragment) ((ALambdaS909S0100000_25) aLambdaS550S0200000_25.l1).l0).f;
        if (c1156800g6F != null && c1156800g6F.isShowLoadingView()) {
            ((LuckyCatLynxFragment) ((ALambdaS909S0100000_25) aLambdaS550S0200000_25.l1).l0).r.LIZJ(((C1156840g6J) aLambdaS550S0200000_25.l0).LIZIZ);
            C1156800g6F c1156800g6F2 = ((LuckyCatLynxFragment) ((ALambdaS909S0100000_25) aLambdaS550S0200000_25.l1).l0).f;
            if (c1156800g6F2 != null) {
                c1156800g6F2.dismissLoadingView();
            }
        }
        InterfaceC1156980g6X interfaceC1156980g6X = ((LuckyCatLynxFragment) ((ALambdaS909S0100000_25) aLambdaS550S0200000_25.l1).l0).f;
        if (interfaceC1156980g6X instanceof InterfaceC1156860g6L) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error: ");
            sb.append(((C1156840g6J) aLambdaS550S0200000_25.l0).LIZ);
            sb.append(", ");
            sb.append(((C1156840g6J) aLambdaS550S0200000_25.l0).LIZIZ);
            StringBuilderCache.release(sb);
            ((InterfaceC1156860g6L) interfaceC1156980g6X).LIZIZ();
        } else if (interfaceC1156980g6X != null) {
            interfaceC1156980g6X.showRetryView();
        }
        C1157710g7i c1157710g7i = ((LuckyCatLynxFragment) ((ALambdaS909S0100000_25) aLambdaS550S0200000_25.l1).l0).r;
        C1156840g6J c1156840g6J = (C1156840g6J) aLambdaS550S0200000_25.l0;
        c1157710g7i.LJ(c1156840g6J.LIZ, c1156840g6J.LIZIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001d A[PHI: r3
      0x001d: PHI (r3v2 com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.CountDownTimerFloatView) = 
      (r3v1 com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.CountDownTimerFloatView)
      (r3v4 com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.CountDownTimerFloatView)
     binds: [B:3:0x0005, B:7:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$49(kotlin.jvm.internal.ALambdaS550S0200000_25 r5) {
        /*
            java.lang.Object r3 = r5.l0
            com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.CountDownTimerFloatView r3 = (com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.CountDownTimerFloatView) r3
            r2 = 0
            if (r3 != 0) goto L1d
            java.lang.Object r1 = r5.l1
            com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.MultiVideoTimerViewHelper r1 = (com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.MultiVideoTimerViewHelper) r1
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r0 = r0.getCurrentActivity()
            X.0ejH r3 = r1.LJIILLIIL(r0)
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.CountDownTimerFloatView
            if (r0 == 0) goto L92
            com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.CountDownTimerFloatView r3 = (com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.CountDownTimerFloatView) r3
            if (r3 == 0) goto L92
        L1d:
            java.lang.Object r4 = r5.l1
            com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.MultiVideoTimerViewHelper r4 = (com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.MultiVideoTimerViewHelper) r4
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "syncStateToView，isFold:"
            r5.append(r0)
            boolean r0 = r4.LJII
            r5.append(r0)
            java.lang.String r0 = ",mLeftTime:"
            r5.append(r0)
            long r0 = r4.LJI
            r5.append(r0)
            java.lang.String r0 = ",positionX:"
            r5.append(r0)
            android.content.Context r0 = r3.getContext()
            float r0 = r4.LJIILJJIL(r0)
            r5.append(r0)
            java.lang.String r0 = ",positionY:"
            r5.append(r0)
            android.content.Context r0 = r3.getContext()
            float r0 = r4.LJIILL(r0)
            r5.append(r0)
            java.lang.String r0 = "，mViewState:"
            r5.append(r0)
            int r0 = r4.LJFF
            r5.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            java.lang.String r5 = "VideoTimerViewHelper"
            com.ss.android.agilelogger.ALog.d(r5, r0)
            boolean r0 = r4.LJII
            r3.setFold(r0)
            int r1 = r4.LJFF
            r0 = 1
            if (r1 != r0) goto Lac
            r3.LJJI(r0)
        L79:
            android.content.Context r0 = r3.getContext()
            float r0 = r4.LJIILJJIL(r0)
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L95
            android.content.Context r0 = r3.getContext()
            float r0 = r4.LJIILL(r0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L95
        L92:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L95:
            android.content.Context r0 = r3.getContext()
            float r0 = r4.LJIILJJIL(r0)
            r3.setX(r0)
            android.content.Context r0 = r3.getContext()
            float r0 = r4.LJIILL(r0)
            r3.setY(r0)
            goto L92
        Lac:
            com.ss.android.ugc.aweme.task.core.api.ITask r0 = r4.LIZIZ
            if (r0 == 0) goto Lb4
            com.ss.android.ugc.aweme.task.core.api.ITask$State r2 = r0.LJFF()
        Lb4:
            com.ss.android.ugc.aweme.task.core.api.ITask$State r0 = com.ss.android.ugc.aweme.task.core.api.ITask.State.INIT
            if (r2 != r0) goto Lf7
            com.ss.android.ugc.aweme.task.core.api.ITask r1 = r4.LIZIZ
            boolean r0 = r1 instanceof X.InterfaceC1102410egW
            if (r0 == 0) goto Lf1
            X.0egW r1 = (X.InterfaceC1102410egW) r1
            if (r1 == 0) goto Lf1
            X.0eiM r0 = r1.LIZLLL()
            if (r0 == 0) goto Lf1
            X.0eid r0 = r0.LJIJI()
            if (r0 == 0) goto Lf1
            X.0b66 r0 = r0.LIZJ()
            if (r0 == 0) goto Lf1
            java.lang.String r2 = r0.LIZIZ()
            if (r2 == 0) goto Lf1
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "set start title:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.e(r5, r0)
            r3.setCountDownText(r2)
            goto L79
        Lf1:
            long r0 = r4.LJI
            r3.LJIIIIZZ(r0)
            goto L79
        Lf7:
            long r0 = r4.LJI
            r3.LJIIIIZZ(r0)
            goto L79
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS550S0200000_25.invoke$49(kotlin.jvm.internal.ALambdaS550S0200000_25):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$66(kotlin.jvm.internal.ALambdaS550S0200000_25 r10) {
        /*
            java.lang.Object r4 = r10.l1
            com.ss.android.ugc.aweme.task.tribute.rule.PayTributeRuleManager r4 = (com.ss.android.ugc.aweme.task.tribute.rule.PayTributeRuleManager) r4
            java.lang.Object r6 = r10.l0
            X.0eh3 r6 = (X.C1102740eh3) r6
            r4.getClass()
            X.0fKt r5 = X.C1127440fKt.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "doHandlePlayStatus(), curPlayStatus = "
            r1.append(r0)
            X.0eh3 r0 = r4.d
            r1.append(r0)
            java.lang.String r0 = ", state = "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r3 = "PayTributeRuleManager"
            r5.LIZIZ(r3, r0)
            X.0eh3 r0 = r4.d
            java.lang.String r10 = ", cur = "
            java.lang.String r9 = "checkIsRepeatPlayStatus() state = "
            if (r0 == 0) goto La1
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 != 0) goto L6e
            X.0eh3 r0 = r4.d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r1 = r0.LIZ
            boolean r0 = r6.LIZ
            if (r1 != r0) goto La1
            X.0eh3 r0 = r4.d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = r0.LIZJ
            java.lang.String r0 = r6.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La1
            X.0eh3 r0 = r4.d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = r0.LIZIZ
            java.lang.String r0 = r6.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La1
            X.0eh3 r0 = r4.d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r1 = r0.LIZLLL
            boolean r0 = r6.LIZLLL
            if (r1 != r0) goto La1
        L6e:
            long r7 = java.lang.System.currentTimeMillis()
            long r0 = r4.e
            long r7 = r7 - r0
            r1 = 2000(0x7d0, double:9.88E-321)
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 >= 0) goto La1
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r9)
            r1.append(r6)
            r1.append(r10)
            X.0eh3 r0 = r4.d
            r1.append(r0)
            java.lang.String r0 = ", true"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r5.LIZIZ(r3, r0)
            java.lang.String r0 = "doHandlePlayStatus() 重复状态，return"
            r5.LIZIZ(r3, r0)
        L9e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La1:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r9)
            r1.append(r6)
            r1.append(r10)
            X.0eh3 r0 = r4.d
            r1.append(r0)
            java.lang.String r0 = ", false"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r5.LIZIZ(r3, r0)
            r4.d = r6
            long r0 = java.lang.System.currentTimeMillis()
            r4.e = r0
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "state.videoId is "
            r2.append(r0)
            java.lang.String r0 = r6.LIZIZ
            r2.append(r0)
            java.lang.String r0 = " and stateAtomService?.isRepeatVideo(state.videoId) is "
            r2.append(r0)
            X.0egI r1 = r4.l
            if (r1 == 0) goto Lf6
            java.lang.String r0 = r6.LIZIZ
            boolean r0 = r1.LIZIZ(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        Le8:
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r5.LIZIZ(r3, r0)
            r4.LIZJ()
            goto L9e
        Lf6:
            r0 = 0
            goto Le8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS550S0200000_25.invoke$66(kotlin.jvm.internal.ALambdaS550S0200000_25):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$67(kotlin.jvm.internal.ALambdaS550S0200000_25 r7) {
        /*
            java.lang.Object r5 = r7.l1
            com.ss.android.ugc.aweme.task.tribute.rule.PayTributeRuleManager r5 = (com.ss.android.ugc.aweme.task.tribute.rule.PayTributeRuleManager) r5
            java.lang.Object r4 = r7.l0
            X.0fKv r4 = (X.C1127460fKv) r4
            X.0fKv r0 = r5.b
            r3 = 1
            if (r0 == 0) goto L8a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 != 0) goto L26
            java.lang.String r1 = r4.toString()
            X.0fKv r0 = r5.b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.toString()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L8a
        L26:
            long r6 = java.lang.System.currentTimeMillis()
            long r0 = r5.c
            long r6 = r6 - r0
            r1 = 2000(0x7d0, double:9.88E-321)
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 >= 0) goto L8a
            r0 = 1
        L34:
            java.lang.String r6 = "PayTributeRuleManager"
            if (r0 == 0) goto L42
            X.0fKt r1 = X.C1127440fKt.LIZ
            java.lang.String r0 = "doHandleScene() 重复场景，return"
            r1.LIZIZ(r6, r0)
        L3f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L42:
            r5.b = r4
            long r0 = java.lang.System.currentTimeMillis()
            r5.c = r0
            java.util.ArrayList r0 = r5.LJ()     // Catch: java.lang.Throwable -> L55
            boolean r0 = X.C1127470fKw.LIZ(r4, r0)     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L74
            goto L7d
        L55:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ta.tri.rul1.pay4"
            java.lang.String r0 = "dohsce"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            X.0fKt r2 = X.C1127440fKt.LIZ
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "doHandleScene() 检测场景匹配异常 "
            r1.<init>(r0)
            r1.append(r4)
            java.lang.String r0 = r1.toString()
            r2.LIZ(r6, r0)
        L74:
            X.0fKt r1 = X.C1127440fKt.LIZ
            java.lang.String r0 = "doHandleScene() 退出场景"
            r1.LIZIZ(r6, r0)
            r3 = 0
            goto L84
        L7d:
            X.0fKt r1 = X.C1127440fKt.LIZ
            java.lang.String r0 = "doHandleScene() 匹配到场景"
            r1.LIZIZ(r6, r0)
        L84:
            r5.g = r3
            r5.LIZJ()
            goto L3f
        L8a:
            r0 = 0
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS550S0200000_25.invoke$67(kotlin.jvm.internal.ALambdaS550S0200000_25):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        InterfaceC1107590eos interfaceC1107590eosInvoke;
        CoinPendantView coinPendantView;
        LottieAnimationView edgeLottieView;
        LottieAnimationView expandLottieView;
        CampaignLogger.INSTANCE.i("CoinManager", "on coinView Animation end");
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.man.coi24", "g", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (SettingsManager.getInstance().getBooleanValue("coin_manager_task_refresh_settings", true)) {
            Function0<? extends InterfaceC1107590eos> function0 = ((BaseCoinManager) aLambdaS550S0200000_25.l1).f;
            if (function0 != null) {
                interfaceC1107590eosInvoke = function0.invoke();
            } else {
                interfaceC1107590eosInvoke = null;
            }
            if ((interfaceC1107590eosInvoke instanceof CoinPendantView) && (((edgeLottieView = (coinPendantView = (CoinPendantView) interfaceC1107590eosInvoke).getEdgeLottieView()) != null && edgeLottieView.getRepeatCount() == -1) || ((expandLottieView = coinPendantView.getExpandLottieView()) != null && expandLottieView.getRepeatCount() == -1))) {
                CampaignLogger.INSTANCE.d("CoinManager", "repeat infinite, need not refreshLottie");
            } else {
                BaseCoinManager baseCoinManager = (BaseCoinManager) aLambdaS550S0200000_25.l1;
                InterfaceC1107450eoe interfaceC1107450eoe = baseCoinManager.q;
                if (interfaceC1107450eoe != null) {
                    interfaceC1107450eoe.LIZJ(100L, new ALambdaS550S0200000_25(baseCoinManager, (C1107600eot) aLambdaS550S0200000_25.l0, 70));
                }
            }
        } else {
            ((BaseCoinManager) aLambdaS550S0200000_25.l1).LJIJ((C1107600eot) aLambdaS550S0200000_25.l0, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        int iIntValue;
        String strLJI;
        String bodyStatue;
        InterfaceC1107590eos interfaceC1107590eosInvoke;
        Integer numLIZ;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bubble show; bubble: ");
        sb.append((C1107550eoo) aLambdaS550S0200000_25.l0);
        campaignLogger.i("CoinManager", StringBuilderCache.release(sb));
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inject not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
        }
        String strLIZLLL = null;
        if (!(obj instanceof InterfaceC1106530enA)) {
            obj = null;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
        if (interfaceC1106530enA != null && (numLIZ = C1107380eoX.LIZ(Boolean.valueOf(interfaceC1106530enA.isLogin()))) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        C1107600eot c1107600eot = ((BaseCoinManager) aLambdaS550S0200000_25.l1).e;
        if (c1107600eot != null) {
            strLJI = c1107600eot.LJI();
        } else {
            strLJI = null;
        }
        String strLJIIIZ = ((BaseCoinManager) aLambdaS550S0200000_25.l1).LJIIIZ();
        Function0<? extends InterfaceC1107590eos> function0 = ((BaseCoinManager) aLambdaS550S0200000_25.l1).f;
        if (function0 != null && (interfaceC1107590eosInvoke = function0.invoke()) != null) {
            bodyStatue = interfaceC1107590eosInvoke.getBodyStatue();
        } else {
            bodyStatue = null;
        }
        C1107550eoo c1107550eoo = (C1107550eoo) aLambdaS550S0200000_25.l0;
        if (c1107550eoo != null) {
            strLIZLLL = c1107550eoo.LIZLLL();
        }
        C1107610eou.LJ(null, numValueOf, strLJI, strLJIIIZ, bodyStatue, strLIZLLL, ((BaseCoinManager) aLambdaS550S0200000_25.l1).LJII(), "", "", "", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS550S0200000_25 aLambdaS550S0200000_25) throws ExecutionException, InterruptedException {
        String strLJI;
        int iLIZ;
        String strLJI2;
        C1107680ep1 c1107680ep1LIZIZ;
        C1107600eot c1107600eot = ((CoinChecker) aLambdaS550S0200000_25.l1).c;
        String str = "";
        if (c1107600eot == null || (strLJI = c1107600eot.LJI()) == null) {
            strLJI = "";
        }
        C1107600eot c1107600eot2 = ((CoinChecker) aLambdaS550S0200000_25.l1).c;
        if (c1107600eot2 != null && (c1107680ep1LIZIZ = c1107600eot2.LIZIZ()) != null) {
            iLIZ = c1107680ep1LIZIZ.LIZ();
        } else {
            iLIZ = 0;
        }
        C1033403uD c1033403uD = Server.LIZ.closeForever(strLJI, iLIZ).get();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("closeByPopup: upload close success ");
        sb.append(c1033403uD.LIZ());
        campaignLogger.i("CoinChecker", StringBuilderCache.release(sb));
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class));
        if (obj == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inject not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
        }
        if (!(obj instanceof InterfaceC1107450eoe)) {
            obj = null;
        }
        InterfaceC1107450eoe interfaceC1107450eoe = (InterfaceC1107450eoe) obj;
        if (interfaceC1107450eoe != null) {
            interfaceC1107450eoe.LIZJ(0L, new ALambdaS856S0100000_25((Context) aLambdaS550S0200000_25.l0, 406));
        }
        C1107600eot c1107600eot3 = ((CoinChecker) aLambdaS550S0200000_25.l1).c;
        if (c1107600eot3 != null && (strLJI2 = c1107600eot3.LJI()) != null) {
            str = strLJI2;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("pendant_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("coin_disappear_bubble_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "mobDisappearBubbleShowEvent", "(Ljava/lang/String;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        TemplateService.TemplateSourceBinder.StickyPrepareListener stickyPrepareListener = ((TemplateService.TemplateSourceBinder) aLambdaS550S0200000_25.l1).f;
        if (stickyPrepareListener != null) {
            InterfaceC1113720eyl child = (InterfaceC1113720eyl) aLambdaS550S0200000_25.l0;
            Intrinsics.checkNotNullParameter(child, "child");
            if (!((ArrayList) stickyPrepareListener.LJII).contains(child)) {
                int i = C1113760eyp.LIZ[stickyPrepareListener.LJIIIIZZ.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                child.onError(stickyPrepareListener.LIZJ, stickyPrepareListener.LIZLLL);
                            }
                        } else {
                            child.onProgress(0.0f);
                            child.LLILLL(stickyPrepareListener.LIZ, stickyPrepareListener.LIZIZ);
                            child.LLJILJILJ(stickyPrepareListener.LJFF, stickyPrepareListener.LJI);
                            child.LJLIIIL(stickyPrepareListener.LJFF, stickyPrepareListener.LJI, stickyPrepareListener.LJ);
                            child.LJJJJLI(stickyPrepareListener.LIZ, stickyPrepareListener.LIZIZ);
                        }
                    } else {
                        child.onProgress(0.0f);
                        child.LLILLL(stickyPrepareListener.LIZ, stickyPrepareListener.LIZIZ);
                        child.LLJILJILJ(stickyPrepareListener.LJFF, stickyPrepareListener.LJI);
                        child.LJLIIIL(stickyPrepareListener.LJFF, stickyPrepareListener.LJI, stickyPrepareListener.LJ);
                    }
                } else {
                    child.onProgress(0.0f);
                }
                ((ArrayList) stickyPrepareListener.LJII).add(child);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        C1135060fXB c1135060fXBLIZJ;
        C1132990fTq c1132990fTqLIZIZ;
        Integer numLIZJ;
        IVideoPendant iVideoPendantLIZIZ;
        C1135050fXA c1135050fXALIZ;
        C1132990fTq c1132990fTqLIZIZ2;
        C1133000fTr c1133000fTrLJ;
        C1133020fTt c1133020fTtLJFF;
        C1133630fUs c1133630fUsLJIIJ;
        ((WatchVideoTaskComponent) aLambdaS550S0200000_25.l1).a();
        ((WatchVideoTaskComponent) aLambdaS550S0200000_25.l1).LLZZJLIL();
        WatchVideoTaskComponent watchVideoTaskComponent = (WatchVideoTaskComponent) aLambdaS550S0200000_25.l1;
        C1133640fUt c1133640fUt = (C1133640fUt) aLambdaS550S0200000_25.l0;
        C1133030fTu c1133030fTuLJFF = null;
        if (c1133640fUt != null && (c1133630fUsLJIIJ = c1133640fUt.LJIIJ()) != null) {
            c1135060fXBLIZJ = c1133630fUsLJIIJ.LIZJ();
        } else {
            c1135060fXBLIZJ = null;
        }
        watchVideoTaskComponent.d = c1135060fXBLIZJ;
        WatchVideoTaskComponent watchVideoTaskComponent2 = (WatchVideoTaskComponent) aLambdaS550S0200000_25.l1;
        C1135060fXB c1135060fXB = watchVideoTaskComponent2.d;
        if (c1135060fXB != null) {
            c1132990fTqLIZIZ = c1135060fXB.LIZIZ();
        } else {
            c1132990fTqLIZIZ = null;
        }
        C1127330fKi c1127330fKiLJ = C1132830fTa.LJ(c1132990fTqLIZIZ, null, true);
        if (c1127330fKiLJ != null) {
            c1127330fKiLJ.LIZLLL = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("countdown_status_type", "count_down"));
        } else {
            c1127330fKiLJ = null;
        }
        watchVideoTaskComponent2.e = c1127330fKiLJ;
        WatchVideoTaskComponent watchVideoTaskComponent3 = (WatchVideoTaskComponent) aLambdaS550S0200000_25.l1;
        C1135060fXB c1135060fXB2 = watchVideoTaskComponent3.d;
        if (c1135060fXB2 != null && (c1132990fTqLIZIZ2 = c1135060fXB2.LIZIZ()) != null && (c1133000fTrLJ = c1132990fTqLIZIZ2.LJ()) != null && (c1133020fTtLJFF = c1133000fTrLJ.LJFF()) != null) {
            c1133030fTuLJFF = c1133020fTtLJFF.LJFF();
        }
        watchVideoTaskComponent3.l = c1133030fTuLJFF;
        C1135060fXB c1135060fXB3 = ((WatchVideoTaskComponent) aLambdaS550S0200000_25.l1).d;
        if (c1135060fXB3 != null && (c1135050fXALIZ = c1135060fXB3.LIZ()) != null && Intrinsics.areEqual(c1135050fXALIZ.LIZ(), Boolean.TRUE)) {
            if (WatchVideoTaskComponent.LLZZ(((WatchVideoTaskComponent) aLambdaS550S0200000_25.l1).d)) {
                Task.callInBackground(new ACallableS412S0100000_25((WatchVideoTaskComponent) aLambdaS550S0200000_25.l1, 42));
            }
        } else {
            Task.callInBackground(new ACallableS412S0100000_25((WatchVideoTaskComponent) aLambdaS550S0200000_25.l1, 43));
            C1135060fXB c1135060fXB4 = ((WatchVideoTaskComponent) aLambdaS550S0200000_25.l1).d;
            if (c1135060fXB4 != null && (numLIZJ = c1135060fXB4.LIZJ()) != null && numLIZJ.intValue() == 1) {
                ((WatchVideoTaskComponent) aLambdaS550S0200000_25.l1).k = false;
                IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
                if (iPendantFactoryLJII != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null) {
                    iVideoPendantLIZIZ.tryStartPendantCount();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS550S0200000_25 aLambdaS550S0200000_25) throws JSONException {
        JSONArray jSONArray;
        InterfaceC1525420pgn interfaceC1525420pgn;
        final Object cache;
        int errorCode = ((LynxError) aLambdaS550S0200000_25.l0).getErrorCode();
        if ((100 > errorCode || 200 < errorCode) && ((LynxError) aLambdaS550S0200000_25.l0).getErrorCode() != 1201) {
            InterfaceC1156830g6I interfaceC1156830g6I = LuckyCatLynxView.this.f8128t;
            if ((interfaceC1156830g6I instanceof InterfaceC1156860g6L) && interfaceC1156830g6I != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceivedError error = ");
                sb.append((LynxError) aLambdaS550S0200000_25.l0);
                StringBuilderCache.release(sb);
                ((InterfaceC1156860g6L) interfaceC1156830g6I).LIZ();
            }
        } else {
            InterfaceC1156830g6I interfaceC1156830g6I2 = LuckyCatLynxView.this.f8128t;
            if (interfaceC1156830g6I2 != null) {
                if (interfaceC1156830g6I2.isShowLoadingView()) {
                    interfaceC1156830g6I2.dismissLoadingView();
                    LuckyCatLynxView.this.u.LIZJ("show_error_view");
                }
                if (interfaceC1156830g6I2 instanceof InterfaceC1156860g6L) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onReceivedError,error = ");
                    sb2.append((LynxError) aLambdaS550S0200000_25.l0);
                    StringBuilderCache.release(sb2);
                    ((InterfaceC1156860g6L) interfaceC1156830g6I2).LIZIZ();
                } else {
                    interfaceC1156830g6I2.showRetryView();
                }
            }
            LuckyCatLynxView.this.u.LJ(((LynxError) aLambdaS550S0200000_25.l0).getErrorCode(), ((LynxError) aLambdaS550S0200000_25.l0).getMsg());
            InterfaceC1156830g6I interfaceC1156830g6I3 = LuckyCatLynxView.this.f8128t;
            if (interfaceC1156830g6I3 != null) {
                ViewGroup view = interfaceC1156830g6I3.getView();
                Intrinsics.checkExpressionValueIsNotNull(view, "it.view");
                view.setTag(Integer.valueOf(((LynxError) aLambdaS550S0200000_25.l0).getErrorCode()));
            }
            LuckyCatLynxView luckyCatLynxView = LuckyCatLynxView.this;
            int errorCode2 = ((LynxError) aLambdaS550S0200000_25.l0).getErrorCode();
            luckyCatLynxView.getClass();
            LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
            Intrinsics.checkExpressionValueIsNotNull(luckyCatSettingsManger, "LuckyCatSettingsManger.getInstance()");
            luckyCatSettingsManger.getClass();
            Object objLJIIJ = luckyCatSettingsManger.LJIIJ("lynx_bad_resource_err_code");
            if (objLJIIJ instanceof JSONArray) {
                jSONArray = (JSONArray) objLJIIJ;
            } else {
                jSONArray = new JSONArray();
            }
            Iterable iterableUntil = RangesKt___RangesKt.until(0, jSONArray.length());
            if (!(iterableUntil instanceof Collection) || !((Collection) iterableUntil).isEmpty()) {
                Iterator<Integer> it = iterableUntil.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (jSONArray.optInt(((IntIterator) it).nextInt()) == errorCode2) {
                        BaseServiceContext baseServiceContext = luckyCatLynxView.b;
                        if (baseServiceContext != null && (interfaceC1525420pgn = (InterfaceC1525420pgn) baseServiceContext.getDependency(InterfaceC1525420pgn.class)) != null && (cache = interfaceC1525420pgn.getCache()) != null && (cache instanceof ResourceInfo)) {
                            C436220Gwr.LIZ.submit(new Runnable() { // from class: X.0g8Z
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with("luckycat", "default_bid");
                                    if (resourceLoaderServiceWith != null) {
                                        Object obj = cache;
                                        if (obj != null) {
                                            resourceLoaderServiceWith.deleteResource((ResourceInfo) obj);
                                            return;
                                        }
                                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.bullet.service.base.ResourceInfo");
                                    }
                                }
                            });
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$50(kotlin.jvm.internal.ALambdaS550S0200000_25 r26) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS550S0200000_25.invoke$50(kotlin.jvm.internal.ALambdaS550S0200000_25):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        CountDownTimerComponent countDownTimerComponentLIZ;
        ITask iTask;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("restartTimer:need refresh:");
        sb.append(((InterfaceC1102410egW) aLambdaS550S0200000_25.l0).LIZLLL().LJIILJJIL());
        ALog.i("VideoTaskHelper", StringBuilderCache.release(sb));
        Integer numLJIILJJIL = ((InterfaceC1102410egW) aLambdaS550S0200000_25.l0).LIZLLL().LJIILJJIL();
        if (numLJIILJJIL != null && numLJIILJJIL.intValue() == 1 && (iTask = (countDownTimerComponentLIZ = ((VideoTaskHelper) aLambdaS550S0200000_25.l1).LIZ()).LIZIZ) != null) {
            ALog.i("CountDownTimerComponent2", "restartTimer");
            long j = countDownTimerComponentLIZ.LJ;
            countDownTimerComponentLIZ.LIZJ = j;
            InterfaceC1103710eic interfaceC1103710eic = countDownTimerComponentLIZ.LJI;
            if (interfaceC1103710eic != null) {
                interfaceC1103710eic.LIZLLL(j);
            }
            int i = C1102160eg7.LIZ[iTask.LJFF().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        ALog.i("CountDownTimerComponent2", "restartTimer state not right");
                    } else {
                        long j2 = countDownTimerComponentLIZ.LIZJ / 1000;
                        InterfaceC1103710eic interfaceC1103710eic2 = countDownTimerComponentLIZ.LJI;
                        if (interfaceC1103710eic2 != null) {
                            interfaceC1103710eic2.LJIIL(j2, countDownTimerComponentLIZ.LJ);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("reset remain time:");
                        sb2.append(countDownTimerComponentLIZ.LJ);
                        ALog.i("CountDownTimerComponent2", StringBuilderCache.release(sb2));
                    }
                } else {
                    CountDownTimerV2 countDownTimerV2 = countDownTimerComponentLIZ.LIZLLL;
                    if (countDownTimerV2 != null) {
                        countDownTimerV2.LJFF();
                    }
                    countDownTimerComponentLIZ.LIZLLL = new CountDownTimerV2(new C1103700eib(countDownTimerComponentLIZ), countDownTimerComponentLIZ.LJ, countDownTimerComponentLIZ.LJFF);
                    long j3 = countDownTimerComponentLIZ.LJ;
                    long j4 = j3 / 1000;
                    InterfaceC1103710eic interfaceC1103710eic3 = countDownTimerComponentLIZ.LJI;
                    if (interfaceC1103710eic3 != null) {
                        interfaceC1103710eic3.LJIIL(j4, j3);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("reset time:");
                    sb3.append(countDownTimerComponentLIZ.LJ);
                    ALog.i("CountDownTimerComponent2", StringBuilderCache.release(sb3));
                }
            } else {
                CountDownTimerV2 countDownTimerV22 = countDownTimerComponentLIZ.LIZLLL;
                if (countDownTimerV22 != null) {
                    countDownTimerV22.LJFF();
                }
                countDownTimerComponentLIZ.LIZLLL = new CountDownTimerV2(new C1103700eib(countDownTimerComponentLIZ), countDownTimerComponentLIZ.LJ, countDownTimerComponentLIZ.LJFF);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("restart time:");
                sb4.append(countDownTimerComponentLIZ.LJ);
                ALog.i("CountDownTimerComponent2", StringBuilderCache.release(sb4));
                CountDownTimerV2 countDownTimerV23 = countDownTimerComponentLIZ.LIZLLL;
                if (countDownTimerV23 != null) {
                    countDownTimerV23.LJ();
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$60(kotlin.jvm.internal.ALambdaS550S0200000_25 r5) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS550S0200000_25.invoke$60(kotlin.jvm.internal.ALambdaS550S0200000_25):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$86(kotlin.jvm.internal.ALambdaS550S0200000_25 r5) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS550S0200000_25.invoke$86(kotlin.jvm.internal.ALambdaS550S0200000_25):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS550S0200000_25 aLambdaS550S0200000_25) {
        TextView textView;
        FlipNumberView flipNumberView;
        FlipNumberView flipNumberView2;
        EnhanceViewBlock enhanceViewBlock = (EnhanceViewBlock) aLambdaS550S0200000_25.l1;
        VideoPendantReceiveStyle videoPendantReceiveStyle = (VideoPendantReceiveStyle) aLambdaS550S0200000_25.l0;
        enhanceViewBlock.p = videoPendantReceiveStyle;
        int i = C1136380fZJ.LIZ[videoPendantReceiveStyle.ordinal()];
        TextView textView2 = null;
        FlipNumberView flipNumberView3 = null;
        FlipNumberView flipNumberView4 = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        RemoteImageView remoteImageView = ((EnhanceViewBlock) aLambdaS550S0200000_25.l1).f;
                        if (remoteImageView != null) {
                            remoteImageView.setVisibility(0);
                        }
                        RemoteImageView remoteImageView2 = ((EnhanceViewBlock) aLambdaS550S0200000_25.l1).e;
                        if (remoteImageView2 != null) {
                            remoteImageView2.setVisibility(8);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS550S0200000_25.l1).c, R.id.jas);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS550S0200000_25.l1).c, R.id.jat);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS550S0200000_25.l1).c, R.id.jm_);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS550S0200000_25.l1).c, R.id.jas);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 instanceof FlipNumberView) {
                        flipNumberView2 = (FlipNumberView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                    } else {
                        flipNumberView2 = null;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS550S0200000_25.l1).c, R.id.jat);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 instanceof FlipNumberView) {
                        flipNumberView3 = (FlipNumberView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                    }
                    if (flipNumberView2 != null) {
                        flipNumberView2.setVisibility(0);
                    }
                    if (flipNumberView3 != null) {
                        flipNumberView3.setVisibility(8);
                    }
                    Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((EnhanceViewBlock) aLambdaS550S0200000_25.l1).c.getContext(), R.color.__res_0x7f061570));
                    Float fValueOf = Float.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    Typeface typeface = ((EnhanceViewBlock) aLambdaS550S0200000_25.l1).j;
                    if (typeface == null) {
                        typeface = Typeface.DEFAULT_BOLD;
                    }
                    C10882047h c10882047h = new C10882047h(numValueOf, fValueOf, typeface);
                    if (flipNumberView2 != null) {
                        flipNumberView2.setTextAttr(c10882047h);
                    }
                    if (flipNumberView3 != null) {
                        flipNumberView3.setTextAttr(c10882047h);
                    }
                    if (flipNumberView2 != null && !flipNumberView2.getHasInit()) {
                        List<String> list = FlipNumberView.j;
                        flipNumberView2.LJFF(0.0f, 0);
                    }
                    if (flipNumberView3 != null && !flipNumberView3.getHasInit()) {
                        List<String> list2 = FlipNumberView.j;
                        flipNumberView3.LJFF(0.0f, 0);
                    }
                    RemoteImageView remoteImageView3 = ((EnhanceViewBlock) aLambdaS550S0200000_25.l1).f;
                    if (remoteImageView3 != null) {
                        remoteImageView3.setVisibility(8);
                    }
                    final EnhanceViewBlock enhanceViewBlock2 = (EnhanceViewBlock) aLambdaS550S0200000_25.l1;
                    ViewGroup viewGroup = enhanceViewBlock2.c;
                    if (viewGroup != null) {
                        TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0fZM
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                RemoteImageView remoteImageView4;
                                EnhanceViewBlock enhanceViewBlock3 = enhanceViewBlock2;
                                if (enhanceViewBlock3.p == VideoPendantReceiveStyle.FULL_ENHANCE && (remoteImageView4 = enhanceViewBlock3.f) != null) {
                                    remoteImageView4.setVisibility(8);
                                }
                            }
                        });
                    }
                    RemoteImageView remoteImageView4 = ((EnhanceViewBlock) aLambdaS550S0200000_25.l1).e;
                    if (remoteImageView4 != null) {
                        remoteImageView4.setVisibility(8);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS550S0200000_25.l1).c, R.id.jm_);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(0);
                    }
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS550S0200000_25.l1).c, R.id.jas);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 instanceof FlipNumberView) {
                    flipNumberView = (FlipNumberView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
                } else {
                    flipNumberView = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS550S0200000_25.l1).c, R.id.jat);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 instanceof FlipNumberView) {
                    flipNumberView4 = (FlipNumberView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
                }
                if (flipNumberView != null) {
                    flipNumberView.setVisibility(0);
                }
                if (flipNumberView4 != null) {
                    flipNumberView4.setVisibility(0);
                }
                Integer numValueOf2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((EnhanceViewBlock) aLambdaS550S0200000_25.l1).c.getContext(), R.color.__res_0x7f061570));
                Float fValueOf2 = Float.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                Typeface typeface2 = ((EnhanceViewBlock) aLambdaS550S0200000_25.l1).j;
                if (typeface2 == null) {
                    typeface2 = Typeface.DEFAULT_BOLD;
                }
                C10882047h c10882047h2 = new C10882047h(numValueOf2, fValueOf2, typeface2);
                if (flipNumberView != null) {
                    flipNumberView.setTextAttr(c10882047h2);
                }
                if (flipNumberView4 != null) {
                    flipNumberView4.setTextAttr(c10882047h2);
                }
                if (flipNumberView != null && !flipNumberView.getHasInit()) {
                    List<String> list3 = FlipNumberView.j;
                    flipNumberView.LJFF(0.0f, 0);
                }
                if (flipNumberView4 != null && !flipNumberView4.getHasInit()) {
                    List<String> list4 = FlipNumberView.j;
                    flipNumberView4.LJFF(0.0f, 0);
                }
                RemoteImageView remoteImageView5 = ((EnhanceViewBlock) aLambdaS550S0200000_25.l1).f;
                if (remoteImageView5 != null) {
                    remoteImageView5.setVisibility(0);
                }
                RemoteImageView remoteImageView6 = ((EnhanceViewBlock) aLambdaS550S0200000_25.l1).e;
                if (remoteImageView6 != null) {
                    remoteImageView6.setVisibility(8);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS550S0200000_25.l1).c, R.id.jm_);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.setVisibility(8);
                }
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS550S0200000_25.l1).c, R.id.jas);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS550S0200000_25.l1).c, R.id.jat);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS550S0200000_25.l1).c, R.id._2vm_res_0x7f0abb73);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 instanceof TextView) {
                textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
            } else {
                textView = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS550S0200000_25.l1).c, R.id._2vn_res_0x7f0abb74);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 instanceof TextView) {
                textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
            }
            if (textView != null) {
                Typeface typeface3 = ((EnhanceViewBlock) aLambdaS550S0200000_25.l1).j;
                if (typeface3 == null) {
                    typeface3 = Typeface.DEFAULT_BOLD;
                }
                textView.setTypeface(typeface3);
            }
            if (textView2 != null) {
                Typeface typeface4 = ((EnhanceViewBlock) aLambdaS550S0200000_25.l1).j;
                if (typeface4 == null) {
                    typeface4 = Typeface.DEFAULT_BOLD;
                }
                textView2.setTypeface(typeface4);
            }
            if (EnhanceVideoInfoManager.LJFF()) {
                RemoteImageView remoteImageView7 = ((EnhanceViewBlock) aLambdaS550S0200000_25.l1).f;
                if (remoteImageView7 != null) {
                    remoteImageView7.setVisibility(0);
                }
                RemoteImageView remoteImageView8 = ((EnhanceViewBlock) aLambdaS550S0200000_25.l1).e;
                if (remoteImageView8 != null) {
                    remoteImageView8.setVisibility(8);
                }
            } else {
                RemoteImageView remoteImageView9 = ((EnhanceViewBlock) aLambdaS550S0200000_25.l1).f;
                if (remoteImageView9 != null) {
                    remoteImageView9.setVisibility(8);
                }
                RemoteImageView remoteImageView10 = ((EnhanceViewBlock) aLambdaS550S0200000_25.l1).e;
                if (remoteImageView10 != null) {
                    remoteImageView10.setVisibility(0);
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS550S0200000_25.l1).c, R.id.jm_);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(ChallengeTaskPublishTask challengeTaskPublishTask, C856600XcF c856600XcF, int i) {
        super(0);
        this.$t = i;
        this.l1 = challengeTaskPublishTask;
        this.l0 = c856600XcF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS550S0200000_25(C1131430fRK c1131430fRK, C1131430fRK c1131430fRK2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = c1131430fRK;
        this.l0 = c1131430fRK2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(CampaignShakeServiceImpl campaignShakeServiceImpl, IShakeListener iShakeListener, int i) {
        super(0);
        this.$t = i;
        this.l1 = campaignShakeServiceImpl;
        this.l0 = iShakeListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(PendantPipelineComponent pendantPipelineComponent, C1133650fUu c1133650fUu, int i) {
        super(0);
        this.$t = i;
        this.l1 = pendantPipelineComponent;
        this.l0 = c1133650fUu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(ALambdaS909S0100000_25 aLambdaS909S0100000_25, C1156840g6J c1156840g6J, int i) {
        super(0);
        this.$t = i;
        this.l1 = aLambdaS909S0100000_25;
        this.l0 = c1156840g6J;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(PageChangeScene pageChangeScene, C1025390cgI c1025390cgI, int i) {
        super(0);
        this.$t = i;
        this.l1 = pageChangeScene;
        this.l0 = c1025390cgI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(C957930avU c957930avU, HSImageView hSImageView, int i) {
        super(0);
        this.$t = i;
        this.l1 = c957930avU;
        this.l0 = hSImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS550S0200000_25(TemplateService.TemplateSourceBinder templateSourceBinder, InterfaceC1113720eyl interfaceC1113720eyl, int i) {
        super(0);
        this.$t = i;
        this.l1 = templateSourceBinder;
        this.l0 = interfaceC1113720eyl;
    }
}
