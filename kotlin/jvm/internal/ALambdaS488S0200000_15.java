package kotlin.jvm.internal;

import X.AbstractC1443570nYm;
import X.AbstractC1602990rhu;
import X.AbstractC19783912Ly;
import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.AbstractC650910PYg;
import X.AbstractC656170Phk;
import X.AbstractC909630Zfa;
import X.C062K;
import X.C0ACJ;
import X.C0B8Z;
import X.C0C8G;
import X.C0CBI;
import X.C0CF9;
import X.C0CJ3;
import X.C0CKT;
import X.C0E5W;
import X.C0PAM;
import X.C0PBI;
import X.C0PBJ;
import X.C0PCZ;
import X.C0PD3;
import X.C0PDC;
import X.C0PDH;
import X.C0PH9;
import X.C0PLP;
import X.C0PLQ;
import X.C0PM2;
import X.C0PMI;
import X.C0PN5;
import X.C0PQD;
import X.C0PRB;
import X.C0PRG;
import X.C0PS7;
import X.C0PSA;
import X.C0PSC;
import X.C0PSE;
import X.C0PSZ;
import X.C0PU0;
import X.C0PUY;
import X.C0PVZ;
import X.C0PWA;
import X.C0PWB;
import X.C0PWC;
import X.C0PWE;
import X.C0PWP;
import X.C0PWW;
import X.C0PX6;
import X.C0PYK;
import X.C0PYN;
import X.C0PYO;
import X.C0PZ2;
import X.C0PZ3;
import X.C0PZ6;
import X.C0Q10;
import X.C0Q5V;
import X.C0Q5Y;
import X.C0QAJ;
import X.C0QB9;
import X.C0QBD;
import X.C0QC8;
import X.C0QCQ;
import X.C0QJO;
import X.C0QJP;
import X.C12M5;
import X.C1428350nAE;
import X.C1559805wv;
import X.C1566205xx;
import X.C1579790r6U;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C183P;
import X.C183Q;
import X.C2359291HGy;
import X.C2398061InR;
import X.C268680AYd;
import X.C268840AYt;
import X.C269880Ab9;
import X.C270860Acj;
import X.C289910BHu;
import X.C291400BNn;
import X.C297850BfA;
import X.C302980BnR;
import X.C312290C5w;
import X.C314160CDb;
import X.C638780Oun;
import X.C638960Ov5;
import X.C643410P5k;
import X.C645140PCb;
import X.C645570PDs;
import X.C647360PKp;
import X.C647790PMg;
import X.C650160PVj;
import X.C650330PWa;
import X.C651350PZy;
import X.C651400Pa3;
import X.C651420Pa5;
import X.C652510Pbq;
import X.C652710PcA;
import X.C653580PdZ;
import X.C654100PeP;
import X.C654580PfB;
import X.C655070Pfy;
import X.C655460Pgb;
import X.C655670Pgw;
import X.C656520PiJ;
import X.C656730Pie;
import X.C656980Pj3;
import X.C657670PkA;
import X.C659610PnI;
import X.C662930Pse;
import X.C662940Psf;
import X.C663070Pss;
import X.C667720Q0x;
import X.C670300QAv;
import X.C670680QCh;
import X.C909610ZfY;
import X.C936650aNA;
import X.C941030aUE;
import X.C944660aa5;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1445140nbJ;
import X.InterfaceC1446960neF;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702406ep;
import X.InterfaceC270890Acm;
import X.InterfaceC314510CEk;
import X.InterfaceC639050OvE;
import X.InterfaceC639450Ovs;
import X.InterfaceC639670OwE;
import X.InterfaceC649100PRh;
import X.InterfaceC649360PSh;
import X.InterfaceC649520PSx;
import X.InterfaceC650530PWu;
import X.InterfaceC652300PbV;
import X.InterfaceC652420Pbh;
import X.InterfaceC654770PfU;
import X.InterfaceC655010Pfs;
import X.InterfaceC655840PhD;
import X.InterfaceC656540PiL;
import X.InterfaceC657690PkC;
import X.InterfaceC657780PkL;
import X.InterfaceC664060PuT;
import X.RunnableC309630ByA;
import Y.AConsumerS102S0100000_15;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DiffUtil;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.push.LiveCommonPushMessage;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.model.AnchorResolutionInfo;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.api.model.IMiddlewareAnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.api.utils.api.ICurrentRatioService;
import com.bytedance.android.live.broadcast.audio.VoiceLiveThemeManager;
import com.bytedance.android.live.broadcast.live.newstream.LiveStreamCenterController;
import com.bytedance.android.live.broadcast.live.streampage.BroadcastRoomMediaCorePath;
import com.bytedance.android.live.broadcast.live.streampage.listener.OnRoomBindInternalListener;
import com.bytedance.android.live.broadcast.liveexternalcast.LiveExternalByteSinkManager;
import com.bytedance.android.live.broadcast.preview.CurrentRatioImpl;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.broadcast.preview.v2.mediacore.VideoAudioEffectCoreManager;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;
import com.bytedance.android.live.broadcast.stream.AuthUtils;
import com.bytedance.android.live.browser.jsbridge.base.LiveOpenRoomMemberLimitExemptionDialogResultModel;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonSongListView;
import com.bytedance.android.live.ktv.common.model.bean.ChallengeChangeType;
import com.bytedance.android.live.ktv.common.model.bean.DownloadResourceType;
import com.bytedance.android.live.ktv.common.model.bean.GetTuningInfoResponse;
import com.bytedance.android.live.ktv.common.model.bean.KtvSongWaitingUser;
import com.bytedance.android.live.ktv.common.model.bean.SwitchStatus;
import com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem;
import com.bytedance.android.live.ktv.common.music.download.DownloadException;
import com.bytedance.android.live.ktv.common.music.download.KtvMusicManager;
import com.bytedance.android.live.ktv.common.ordersong.feedback.KtvMusicFeedbackDialog;
import com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView;
import com.bytedance.android.live.ktv.common.tuningpanel.model.TuningButtonType;
import com.bytedance.android.live.ktv.common.tuningpanel.tuningbutton.view.TuningButtonListView;
import com.bytedance.android.live.ktv.common.tuningpanel.tuningeffect.ability.TuningEffectAbility;
import com.bytedance.android.live.ktv.common.tuningpanel.tuningeffect.view.TuningEffectViewHolder;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongGoldMicrophoneState;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongMicSeatView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongSingState;
import com.bytedance.android.live.liveinteract.feed.CommonMultiLinkFeedView;
import com.bytedance.android.live.liveinteract.hamlet.media.audio.RecordAudioFrameProcessorManager;
import com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectDialog;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.CommonDynamicIslandLayoutManager;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import com.bytedance.android.live.liveinteract.view.PaidLinkCountDownView;
import com.bytedance.android.live.liveinteract.view.PositionNameCountDownController;
import com.bytedance.android.live.liveinteract.view.PositionNameTv;
import com.bytedance.android.live.liveinteract.view.SeatPosTagLabelTextView;
import com.bytedance.android.live.soloktv.PracticeSongActivity;
import com.bytedance.android.live.soloktv.controller.ToggleOriginActionHandler;
import com.bytedance.android.live.soloktv.karaokestation.SoloKtvOrderSongDataContext;
import com.bytedance.android.live.soloktv.karaokestation.view.SoloKtvSearchOuterCallback;
import com.bytedance.android.live.soloktv.karaokestation.view.SoloKtvSecondLevelTabFragment;
import com.bytedance.android.live.soloktv.music.download.DownloadServiceImpl;
import com.bytedance.android.live.soloktv.tuningpanel.ability.SoloKtvTuningCore;
import com.bytedance.android.live.soloktv.tuningpanel.ability.SoloKtvTuningMusicControl;
import com.bytedance.android.live.soloktv.tuningpanel.callback.SoloKtvTuningButtonOuterCallback;
import com.bytedance.android.live.soloktv.tuningpanel.manager.SoloKtvTuningDataContext;
import com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel;
import com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel$initSoloKtvTuningDataContextIfNeed$1;
import com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel$initSoloKtvTuningDataContextIfNeed$2;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.broadcast.v2.path.task.RebuildLiveTask;
import com.bytedance.android.livesdk.chatroom.model.interact.IMVTab;
import com.bytedance.android.livesdk.chatroom.ui.DynamicEmojiView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.config.HEART_BEAT_ENABLE;
import com.bytedance.android.livesdk.config.HEART_BEAT_RATE;
import com.bytedance.android.livesdk.config.LIVE_PUSH_STREAM_SIZE_OPT;
import com.bytedance.android.livesdk.ktvapi.model.mv.GetOfficialMVListResponse;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvControlWidget;
import com.bytedance.android.livesdk.ktvimpl.base.controlnode.AddMusicControlNode;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.efffectselect.EffectMusicSelectDataContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.KtvComponentOrderSongDataContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.firstleveltab.WantListenFirstLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.ApplyUserItemViewHolder;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.BusinessListSecondLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.WantListenSearchOuterCallback;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.KtvModeOrderSongDataContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab.OrderFirstLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.search.SearchOuterCallback;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab.MusicListSecondLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.model.CloseOrderSongDialogSource;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.AbsLyricService;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.DotCountDownView;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.KtvListenerLyricPresenter;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.KtvMvLyricPresenter;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.viewModel.MvLyricViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.widget.MvLyricWidget;
import com.bytedance.android.livesdk.ktvimpl.base.lyricv2.KtvListenerLyricTimer;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback.KSongTuningButtonOuterCallback;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback.KSongViceSingerTuningButtonOuterCallback;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.model.MusicOperateType;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.musicreportinfo.KtvComponentMusicReportInfoManager;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.anchor.AnchorKtvComponentStrategy;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.audience.AudienceKtvComponentStrategy;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.viewmodel.KtvComponentMidiViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.ui.KtvRoomChallengeViewWrapper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.vm.KtvSingChallengeViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.KtvOpusOrderSongButton;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvStageWidget;
import com.bytedance.android.livesdk.ktvimpl.mv.KtvMvViewModel;
import com.bytedance.android.livesdk.ktvimpl.mv.opus.OpusPreviewDialog;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RTChorusMusicInfoView;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusOperateView;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.RTChorusOperateType;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IAnimatedBgInfo;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveThemeKt;
import com.bytedance.android.uicomponent.loading.UIProgressDialog;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.live.jsb.search.OpenSearchBackDialogResultModel;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.bytertc.engine.data.AudioEncodeConfig;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public class ALambdaS488S0200000_15 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(C0ACJ c0acj, Room room, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0acj;
        this.l1 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(C270860Acj c270860Acj, SoloKtvSecondLevelTabFragment soloKtvSecondLevelTabFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = c270860Acj;
        this.l1 = soloKtvSecondLevelTabFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(C0PCZ c0pcz, C0PSZ c0psz, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0pcz;
        this.l1 = c0psz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(C0PH9 c0ph9, OnRoomBindInternalListener onRoomBindInternalListener, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0ph9;
        this.l1 = onRoomBindInternalListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(C647360PKp c647360PKp, CompositeDisposable compositeDisposable, int i) {
        super(1);
        this.$t = i;
        this.l1 = c647360PKp;
        this.l0 = compositeDisposable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(C0PLP c0plp, C0PLQ c0plq, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0plp;
        this.l0 = c0plq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS488S0200000_15(C0PMI c0pmi, C0PMI c0pmi2, Ref.ObjectRef<StartLiveVisibilityContext> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = c0pmi;
        this.l0 = c0pmi2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(C0PN5 c0pn5, RecordAudioFrameProcessorManager recordAudioFrameProcessorManager, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0pn5;
        this.l1 = recordAudioFrameProcessorManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(C0PRB c0prb, TuningEffectAbility tuningEffectAbility, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0prb;
        this.l1 = tuningEffectAbility;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(InterfaceC649100PRh interfaceC649100PRh, MusicPanel musicPanel, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC649100PRh;
        this.l1 = musicPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(C0PSC c0psc, KtvRoomChallengeViewWrapper ktvRoomChallengeViewWrapper, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0psc;
        this.l1 = ktvRoomChallengeViewWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(InterfaceC649520PSx interfaceC649520PSx, KtvControlWidget ktvControlWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC649520PSx;
        this.l1 = ktvControlWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(C0PWW c0pww, AnchorKtvComponentStrategy anchorKtvComponentStrategy, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0pww;
        this.l1 = anchorKtvComponentStrategy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(C0PYO c0pyo, KtvListenerLyricPresenter ktvListenerLyricPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0pyo;
        this.l1 = ktvListenerLyricPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(C655670Pgw c655670Pgw, DialogLoadingView dialogLoadingView, int i) {
        super(1);
        this.$t = i;
        this.l0 = c655670Pgw;
        this.l1 = dialogLoadingView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(C655670Pgw c655670Pgw, SoloKtvSecondLevelTabFragment soloKtvSecondLevelTabFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = c655670Pgw;
        this.l1 = soloKtvSecondLevelTabFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(InterfaceC656540PiL interfaceC656540PiL, C656520PiJ c656520PiJ, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC656540PiL;
        this.l1 = c656520PiJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(C656980Pj3 c656980Pj3, InterfaceC639450Ovs interfaceC639450Ovs, int i) {
        super(1);
        this.$t = i;
        this.l1 = c656980Pj3;
        this.l0 = interfaceC639450Ovs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(InterfaceC657780PkL interfaceC657780PkL, C657670PkA c657670PkA, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC657780PkL;
        this.l1 = c657670PkA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(C662930Pse c662930Pse, C662940Psf c662940Psf, int i) {
        super(1);
        this.$t = i;
        this.l1 = c662930Pse;
        this.l0 = c662940Psf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(C663070Pss c663070Pss, C662930Pse c662930Pse, int i) {
        super(1);
        this.$t = i;
        this.l0 = c663070Pss;
        this.l1 = c662930Pse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(C0Q5V c0q5v, CommonDynamicIslandLayoutManager commonDynamicIslandLayoutManager, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0q5v;
        this.l1 = commonDynamicIslandLayoutManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(C670680QCh c670680QCh, CallContext callContext, int i) {
        super(1);
        this.$t = i;
        this.l1 = c670680QCh;
        this.l0 = callContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS488S0200000_15(C909610ZfY c909610ZfY, C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> c909610ZfY2, KtvStageWidget ktvStageWidget) {
        super(1);
        this.$t = ktvStageWidget;
        this.l0 = c909610ZfY;
        this.l1 = c909610ZfY2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(InterfaceC1446960neF interfaceC1446960neF, RebuildLiveTask rebuildLiveTask, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1446960neF;
        this.l1 = rebuildLiveTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(Context context, Room room, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(View view, NestedScrollView nestedScrollView, int i) {
        super(1);
        this.$t = i;
        this.l1 = view;
        this.l0 = nestedScrollView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(FragmentActivity fragmentActivity, VoiceLiveThemeManager voiceLiveThemeManager, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = voiceLiveThemeManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(VoiceLiveThemeManager voiceLiveThemeManager, IVoiceLiveTheme iVoiceLiveTheme, int i) {
        super(1);
        this.$t = i;
        this.l1 = voiceLiveThemeManager;
        this.l0 = iVoiceLiveTheme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(LiveStreamCenterController liveStreamCenterController, C638960Ov5 c638960Ov5, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveStreamCenterController;
        this.l0 = c638960Ov5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(BroadcastRoomMediaCorePath broadcastRoomMediaCorePath, SurfaceView surfaceView, int i) {
        super(1);
        this.$t = i;
        this.l1 = broadcastRoomMediaCorePath;
        this.l0 = surfaceView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(VideoAudioEffectCoreManager videoAudioEffectCoreManager, InterfaceC639050OvE interfaceC639050OvE, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoAudioEffectCoreManager;
        this.l0 = interfaceC639050OvE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS488S0200000_15(Property property, Property<AbstractC656170Phk> property2, AbstractC656170Phk abstractC656170Phk) {
        super(1);
        this.$t = abstractC656170Phk;
        this.l1 = property;
        this.l0 = property2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(LiveWidget liveWidget, AudienceKtvComponentStrategy audienceKtvComponentStrategy, int i) {
        super(1);
        this.$t = i;
        this.l0 = liveWidget;
        this.l1 = audienceKtvComponentStrategy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(HSImageView hSImageView, C0CJ3 c0cj3, int i) {
        super(1);
        this.$t = i;
        this.l0 = hSImageView;
        this.l1 = c0cj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS488S0200000_15(CommonSongListView commonSongListView, CommonSongListView commonSongListView2, List<Object> list) {
        super(1);
        this.$t = list;
        this.l1 = commonSongListView;
        this.l0 = commonSongListView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(TuningButtonListView tuningButtonListView, Boolean bool, int i) {
        super(1);
        this.$t = i;
        this.l1 = tuningButtonListView;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(TuningEffectAbility tuningEffectAbility, C0PRB c0prb, int i) {
        super(1);
        this.$t = i;
        this.l1 = tuningEffectAbility;
        this.l0 = c0prb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(TuningEffectViewHolder tuningEffectViewHolder, InterfaceC654770PfU interfaceC654770PfU, int i) {
        super(1);
        this.$t = i;
        this.l1 = tuningEffectViewHolder;
        this.l0 = interfaceC654770PfU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(RequestSongMicSeatView.ShowScoreTask showScoreTask, RequestSongMicSeatView requestSongMicSeatView, int i) {
        super(1);
        this.$t = i;
        this.l0 = showScoreTask;
        this.l1 = requestSongMicSeatView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(RequestSongMicSeatView.ShowSingLabelTask showSingLabelTask, RequestSongMicSeatView requestSongMicSeatView, int i) {
        super(1);
        this.$t = i;
        this.l0 = showSingLabelTask;
        this.l1 = requestSongMicSeatView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(RequestSongMicSeatView.ShowStartSingTask showStartSingTask, RequestSongMicSeatView requestSongMicSeatView, int i) {
        super(1);
        this.$t = i;
        this.l0 = showStartSingTask;
        this.l1 = requestSongMicSeatView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(RequestSongMicSeatView.UpdateScoreTask updateScoreTask, RequestSongMicSeatView requestSongMicSeatView, int i) {
        super(1);
        this.$t = i;
        this.l0 = updateScoreTask;
        this.l1 = requestSongMicSeatView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(MvSelectDialog mvSelectDialog, IMVTab iMVTab, int i) {
        super(1);
        this.$t = i;
        this.l1 = mvSelectDialog;
        this.l0 = iMVTab;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(PositionNameCountDownController positionNameCountDownController, ObjectAnimator objectAnimator, int i) {
        super(1);
        this.$t = i;
        this.l1 = positionNameCountDownController;
        this.l0 = objectAnimator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(PracticeSongActivity practiceSongActivity, LiveDialog liveDialog, int i) {
        super(1);
        this.$t = i;
        this.l1 = practiceSongActivity;
        this.l0 = liveDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(SoloKtvSearchOuterCallback soloKtvSearchOuterCallback, DialogLoadingView dialogLoadingView, int i) {
        super(1);
        this.$t = i;
        this.l1 = soloKtvSearchOuterCallback;
        this.l0 = dialogLoadingView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(DownloadServiceImpl downloadServiceImpl, MusicPanel musicPanel, int i) {
        super(1);
        this.$t = i;
        this.l1 = downloadServiceImpl;
        this.l0 = musicPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(SoloKtvTuningButtonOuterCallback soloKtvTuningButtonOuterCallback, Boolean bool, int i) {
        super(1);
        this.$t = i;
        this.l1 = soloKtvTuningButtonOuterCallback;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(PracticeSongViewModel practiceSongViewModel, ToggleOriginActionHandler toggleOriginActionHandler, int i) {
        super(1);
        this.$t = i;
        this.l1 = practiceSongViewModel;
        this.l0 = toggleOriginActionHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(PracticeSongViewModel practiceSongViewModel, MusicPanel musicPanel, int i) {
        super(1);
        this.$t = i;
        this.l1 = practiceSongViewModel;
        this.l0 = musicPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(DynamicEmojiView dynamicEmojiView, DynamicEmojiCoreInfo dynamicEmojiCoreInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = dynamicEmojiView;
        this.l0 = dynamicEmojiCoreInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(KtvContext ktvContext, KtvOpusOrderSongButton ktvOpusOrderSongButton, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvContext;
        this.l1 = ktvOpusOrderSongButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(AddMusicControlNode addMusicControlNode, MusicPanel musicPanel, int i) {
        super(1);
        this.$t = i;
        this.l1 = addMusicControlNode;
        this.l0 = musicPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(WantListenFirstLevelTabFragment wantListenFirstLevelTabFragment, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = wantListenFirstLevelTabFragment;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(BusinessListSecondLevelTabFragment businessListSecondLevelTabFragment, C655670Pgw c655670Pgw, int i) {
        super(1);
        this.$t = i;
        this.l1 = businessListSecondLevelTabFragment;
        this.l0 = c655670Pgw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(OrderFirstLevelTabFragment orderFirstLevelTabFragment, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = orderFirstLevelTabFragment;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(SearchOuterCallback searchOuterCallback, DialogLoadingView dialogLoadingView, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchOuterCallback;
        this.l0 = dialogLoadingView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(MusicListSecondLevelTabFragment musicListSecondLevelTabFragment, C655670Pgw c655670Pgw, int i) {
        super(1);
        this.$t = i;
        this.l1 = musicListSecondLevelTabFragment;
        this.l0 = c655670Pgw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(AbsLyricService absLyricService, C656730Pie c656730Pie, int i) {
        super(1);
        this.$t = i;
        this.l1 = absLyricService;
        this.l0 = c656730Pie;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(MvLyricViewModel mvLyricViewModel, String[] strArr, int i) {
        super(1);
        this.$t = i;
        this.l1 = mvLyricViewModel;
        this.l0 = strArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(MvLyricWidget mvLyricWidget, DotCountDownView dotCountDownView, int i) {
        super(1);
        this.$t = i;
        this.l1 = mvLyricWidget;
        this.l0 = dotCountDownView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(KSongTuningButtonOuterCallback kSongTuningButtonOuterCallback, Boolean bool, int i) {
        super(1);
        this.$t = i;
        this.l1 = kSongTuningButtonOuterCallback;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(KSongViceSingerTuningButtonOuterCallback kSongViceSingerTuningButtonOuterCallback, Boolean bool, int i) {
        super(1);
        this.$t = i;
        this.l1 = kSongViceSingerTuningButtonOuterCallback;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS488S0200000_15(KtvComponentMusicReportInfoManager ktvComponentMusicReportInfoManager, KtvComponentMusicReportInfoManager ktvComponentMusicReportInfoManager2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = ktvComponentMusicReportInfoManager;
        this.l0 = ktvComponentMusicReportInfoManager2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(KtvComponentMidiViewModel ktvComponentMidiViewModel, Long l, int i) {
        super(1);
        this.$t = i;
        this.l1 = ktvComponentMidiViewModel;
        this.l0 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(KtvSingChallengeViewModel ktvSingChallengeViewModel, MusicPanel musicPanel, int i) {
        super(1);
        this.$t = i;
        this.l1 = ktvSingChallengeViewModel;
        this.l0 = musicPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(KtvRoomViewModel ktvRoomViewModel, LifecycleOwner lifecycleOwner, int i) {
        super(1);
        this.$t = i;
        this.l1 = ktvRoomViewModel;
        this.l0 = lifecycleOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(RealTimeChorusOperateView realTimeChorusOperateView, MusicPanel musicPanel, int i) {
        super(1);
        this.$t = i;
        this.l1 = realTimeChorusOperateView;
        this.l0 = musicPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(MusicPanel musicPanel, AddMusicControlNode addMusicControlNode, int i) {
        super(1);
        this.$t = i;
        this.l0 = musicPanel;
        this.l1 = addMusicControlNode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(IRoom iRoom, CommonMultiLinkFeedView commonMultiLinkFeedView, int i) {
        super(1);
        this.$t = i;
        this.l0 = iRoom;
        this.l1 = commonMultiLinkFeedView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(JsonObject jsonObject, C0C8G c0c8g, int i) {
        super(1);
        this.$t = i;
        this.l1 = jsonObject;
        this.l0 = c0c8g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(JsonObject jsonObject, C0PBI c0pbi, int i) {
        super(1);
        this.$t = i;
        this.l0 = jsonObject;
        this.l1 = c0pbi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(OpenSearchBackDialogResultModel openSearchBackDialogResultModel, C645570PDs c645570PDs, int i) {
        super(1);
        this.$t = i;
        this.l0 = openSearchBackDialogResultModel;
        this.l1 = c645570PDs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(IMessage iMessage, CallContext callContext, int i) {
        super(1);
        this.$t = i;
        this.l1 = iMessage;
        this.l0 = callContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(Boolean bool, TuningButtonListView tuningButtonListView, int i) {
        super(1);
        this.$t = i;
        this.l0 = bool;
        this.l1 = tuningButtonListView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(Boolean bool, SoloKtvTuningButtonOuterCallback soloKtvTuningButtonOuterCallback, int i) {
        super(1);
        this.$t = i;
        this.l0 = bool;
        this.l1 = soloKtvTuningButtonOuterCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(Boolean bool, KSongTuningButtonOuterCallback kSongTuningButtonOuterCallback, int i) {
        super(1);
        this.$t = i;
        this.l0 = bool;
        this.l1 = kSongTuningButtonOuterCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(Boolean bool, KSongViceSingerTuningButtonOuterCallback kSongViceSingerTuningButtonOuterCallback, int i) {
        super(1);
        this.$t = i;
        this.l0 = bool;
        this.l1 = kSongViceSingerTuningButtonOuterCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS488S0200000_15(WeakReference weakReference, WeakReference<KtvListenerLyricTimer> weakReference2, KtvListenerLyricTimer ktvListenerLyricTimer) {
        super(1);
        this.$t = ktvListenerLyricTimer;
        this.l0 = weakReference;
        this.l1 = weakReference2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS488S0200000_15(WeakReference weakReference, WeakReference<RTChorusMusicInfoView> weakReference2, RTChorusMusicInfoView rTChorusMusicInfoView) {
        super(1);
        this.$t = rTChorusMusicInfoView;
        this.l0 = weakReference;
        this.l1 = weakReference2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS488S0200000_15(Function1 function1, Function1<? super T, Unit> function12, T t2) {
        super(1);
        this.$t = t2;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS488S0200000_15(Function1 function1, Function1<? super InterfaceC639050OvE, Unit> function12, LiveStreamCenterController liveStreamCenterController) {
        super(1);
        this.$t = liveStreamCenterController;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS488S0200000_15(Function1 function1, Function1<? super AbstractC909630Zfa<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs>, Unit> function12, Function1<? super C0PVZ, Unit> function13) {
        super(1);
        this.$t = function13;
        this.l0 = function1;
        this.l1 = function12;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        ((Function1) aLambdaS488S0200000_15.l0).invoke((LiveStreamCenterController) aLambdaS488S0200000_15.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        ((Function1) aLambdaS488S0200000_15.l0).invoke((LiveStreamCenterController) aLambdaS488S0200000_15.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InterfaceC649100PRh) aLambdaS488S0200000_15.l0).LJJIZ((MusicPanel) aLambdaS488S0200000_15.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        KtvRoomViewModel ktvRoomViewModel = (KtvRoomViewModel) aLambdaS488S0200000_15.l1;
        Intrinsics.checkNotNull(abstractC1443570nYm);
        ktvRoomViewModel.p = (BaseCoreViewModel) C1579790r6U.LIZIZ(abstractC1443570nYm);
        ((KtvRoomViewModel) aLambdaS488S0200000_15.l1).ol1((LifecycleOwner) aLambdaS488S0200000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        ((Number) obj).intValue();
        InterfaceC657780PkL interfaceC657780PkL = (InterfaceC657780PkL) aLambdaS488S0200000_15.l0;
        if (interfaceC657780PkL != null) {
            interfaceC657780PkL.LIZJ((C657670PkA) aLambdaS488S0200000_15.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RealTimeChorusOperateView realTimeChorusOperateView = (RealTimeChorusOperateView) aLambdaS488S0200000_15.l1;
        new Pair((MusicPanel) aLambdaS488S0200000_15.l0, Boolean.TRUE);
        realTimeChorusOperateView.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        C656980Pj3 c656980Pj3 = (C656980Pj3) aLambdaS488S0200000_15.l1;
        InterfaceC639450Ovs interfaceC639450Ovs = (InterfaceC639450Ovs) aLambdaS488S0200000_15.l0;
        c656980Pj3.getClass();
        C656980Pj3.LIZ(interfaceC639450Ovs);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        List<TuningEffectItem> list = (List) obj;
        TuningEffectAbility tuningEffectAbility = (TuningEffectAbility) aLambdaS488S0200000_15.l1;
        Intrinsics.checkNotNull(list);
        tuningEffectAbility.getClass();
        TuningEffectAbility.LJFF(list);
        ((C0PRB) aLambdaS488S0200000_15.l0).uf0(list);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        Throwable th = (Throwable) obj;
        TuningEffectAbility.LJFF(((TuningEffectAbility) aLambdaS488S0200000_15.l1).LIZ);
        ((C0PRB) aLambdaS488S0200000_15.l0).iz0();
        Intrinsics.checkNotNull(th);
        C651350PZy.LIZIZ("TuningEffectAbility", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TuningEffectItem tuningEffectItem = ((TuningEffectViewHolder) aLambdaS488S0200000_15.l1).e;
        if (tuningEffectItem != null) {
            ((InterfaceC654770PfU) aLambdaS488S0200000_15.l0).LIZ(tuningEffectItem);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        String str;
        InterfaceC639050OvE it = (InterfaceC639050OvE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LiveStreamCenterController liveStreamCenterController = (LiveStreamCenterController) aLambdaS488S0200000_15.l1;
        C638960Ov5 c638960Ov5 = (C638960Ov5) aLambdaS488S0200000_15.l0;
        if (c638960Ov5 != null) {
            str = c638960Ov5.LIZ;
        } else {
            str = null;
        }
        liveStreamCenterController.LIZIZ(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        InterfaceC664060PuT interfaceC664060PuTLJIILJJIL;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C663070Pss c663070Pss = (C663070Pss) aLambdaS488S0200000_15.l0;
        if (c663070Pss != null && (interfaceC664060PuTLJIILJJIL = ((C662930Pse) aLambdaS488S0200000_15.l1).LJIILJJIL()) != null) {
            interfaceC664060PuTLJIILJJIL.LJJIIZI(c663070Pss);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC664060PuT interfaceC664060PuTLJIILJJIL = ((C662930Pse) aLambdaS488S0200000_15.l1).LJIILJJIL();
        if (interfaceC664060PuTLJIILJJIL != null) {
            interfaceC664060PuTLJIILJJIL.LJJ(((C662940Psf) aLambdaS488S0200000_15.l0).LJIIJJI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final PositionNameCountDownController positionNameCountDownController = (PositionNameCountDownController) aLambdaS488S0200000_15.l1;
        SeatPosTagLabelTextView seatPosTagLabelTextView = positionNameCountDownController.LIZJ;
        final ObjectAnimator objectAnimator = (ObjectAnimator) aLambdaS488S0200000_15.l0;
        TimonTransmit.android_view_View_postDelayed(seatPosTagLabelTextView, new Runnable() { // from class: X.0Pyl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PaidLinkCountDownView paidLinkCountDownView = positionNameCountDownController.LIZIZ;
                paidLinkCountDownView.c = 0;
                RunnableC309630ByA.LIZIZ(paidLinkCountDownView);
                objectAnimator.start();
            }
        }, 50L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final PositionNameCountDownController positionNameCountDownController = (PositionNameCountDownController) aLambdaS488S0200000_15.l1;
        PositionNameTv positionNameTv = positionNameCountDownController.LIZ;
        final ObjectAnimator objectAnimator = (ObjectAnimator) aLambdaS488S0200000_15.l0;
        TimonTransmit.android_view_View_postDelayed(positionNameTv, new Runnable() { // from class: X.0Pym
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PaidLinkCountDownView paidLinkCountDownView = positionNameCountDownController.LIZIZ;
                paidLinkCountDownView.c = 0;
                RunnableC309630ByA.LIZIZ(paidLinkCountDownView);
                objectAnimator.start();
            }
        }, 50L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        if (!((PracticeSongActivity) aLambdaS488S0200000_15.l1).isFinishing()) {
            ((LiveDialog) aLambdaS488S0200000_15.l0).dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        if (!((PracticeSongActivity) aLambdaS488S0200000_15.l1).isFinishing()) {
            ((LiveDialog) aLambdaS488S0200000_15.l0).dismiss();
        }
        ALogger.e("PracticeSongActivity", "to template preview error, gen default cover error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        ((Boolean) obj).booleanValue();
        ((C655670Pgw) aLambdaS488S0200000_15.l0).LIZ = false;
        DialogLoadingView dialogLoadingView = (DialogLoadingView) aLambdaS488S0200000_15.l1;
        if (dialogLoadingView != null) {
            dialogLoadingView.LIZ(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        ((Boolean) obj).booleanValue();
        ((C655670Pgw) aLambdaS488S0200000_15.l0).LIZ = false;
        DialogLoadingView dialogLoadingView = ((SoloKtvSecondLevelTabFragment) aLambdaS488S0200000_15.l1).loadingAnimView;
        if (dialogLoadingView != null) {
            dialogLoadingView.LIZ(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        InterfaceC656540PiL interfaceC656540PiL = (InterfaceC656540PiL) aLambdaS488S0200000_15.l0;
        if (interfaceC656540PiL != null) {
            interfaceC656540PiL.LIZ((C656520PiJ) aLambdaS488S0200000_15.l1);
        }
        Disposable disposable = ((C656520PiJ) aLambdaS488S0200000_15.l1).a;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        ((DynamicEmojiView) aLambdaS488S0200000_15.l1).b.LIZIZ(new C667720Q0x((DynamicEmojiCoreInfo) aLambdaS488S0200000_15.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        ((DynamicEmojiView) aLambdaS488S0200000_15.l1).b.LIZIZ(new C667720Q0x((DynamicEmojiCoreInfo) aLambdaS488S0200000_15.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        ((DynamicEmojiView) aLambdaS488S0200000_15.l1).b.LIZIZ(new C0Q10((DynamicEmojiCoreInfo) aLambdaS488S0200000_15.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        ((DynamicEmojiView) aLambdaS488S0200000_15.l1).b.LIZIZ(new C667720Q0x((DynamicEmojiCoreInfo) aLambdaS488S0200000_15.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AddMusicControlNode) aLambdaS488S0200000_15.l1).LJI((MusicPanel) aLambdaS488S0200000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((Function1) aLambdaS488S0200000_15.l0).invoke((AbstractC650910PYg) aLambdaS488S0200000_15.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC655840PhD interfaceC655840PhD = ((ApplyUserItemViewHolder) aLambdaS488S0200000_15.l1).a;
        if (interfaceC655840PhD != null) {
            interfaceC655840PhD.LIZIZ((KtvSongWaitingUser) aLambdaS488S0200000_15.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC655840PhD interfaceC655840PhD = ((ApplyUserItemViewHolder) aLambdaS488S0200000_15.l1).a;
        if (interfaceC655840PhD != null) {
            interfaceC655840PhD.LIZ((KtvSongWaitingUser) aLambdaS488S0200000_15.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        ((Boolean) obj).booleanValue();
        ((BusinessListSecondLevelTabFragment) aLambdaS488S0200000_15.l1).resetLoadState((C655670Pgw) aLambdaS488S0200000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        ((Boolean) obj).booleanValue();
        ((BusinessListSecondLevelTabFragment) aLambdaS488S0200000_15.l1).resetLoadState((C655670Pgw) aLambdaS488S0200000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        ((Boolean) obj).booleanValue();
        ((BusinessListSecondLevelTabFragment) aLambdaS488S0200000_15.l1).resetLoadState((C655670Pgw) aLambdaS488S0200000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        ((Boolean) obj).booleanValue();
        ((C655670Pgw) aLambdaS488S0200000_15.l0).LIZ = false;
        DialogLoadingView dialogLoadingView = (DialogLoadingView) aLambdaS488S0200000_15.l1;
        if (dialogLoadingView != null) {
            dialogLoadingView.LIZ(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        ((Boolean) obj).booleanValue();
        ((C655670Pgw) aLambdaS488S0200000_15.l0).LIZ = false;
        DialogLoadingView dialogLoadingView = (DialogLoadingView) aLambdaS488S0200000_15.l1;
        if (dialogLoadingView != null) {
            dialogLoadingView.LIZ(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        ((Boolean) obj).booleanValue();
        ((MusicListSecondLevelTabFragment) aLambdaS488S0200000_15.l1).resetLoadState((C655670Pgw) aLambdaS488S0200000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        ((Boolean) obj).booleanValue();
        ((MusicListSecondLevelTabFragment) aLambdaS488S0200000_15.l1).resetLoadState((C655670Pgw) aLambdaS488S0200000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        ((Boolean) obj).booleanValue();
        ((MusicListSecondLevelTabFragment) aLambdaS488S0200000_15.l1).resetLoadState((C655670Pgw) aLambdaS488S0200000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        ((C0PYO) aLambdaS488S0200000_15.l0).renderLyricsByPlayTime(jLongValue);
        Function1<? super Long, Unit> function1 = ((KtvListenerLyricPresenter) aLambdaS488S0200000_15.l1).b;
        if (function1 != null) {
            function1.invoke(Long.valueOf(jLongValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C0PSA) aLambdaS488S0200000_15.l1).LIZLLL((MusicOperateType) aLambdaS488S0200000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        boolean zBooleanValue;
        Boolean bool;
        C312290C5w c312290C5w = (C312290C5w) obj;
        DataCenter dataCenter = ((LiveWidget) aLambdaS488S0200000_15.l0).dataCenter;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("cmd_end_live", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        AudienceKtvComponentStrategy audienceKtvComponentStrategy = (AudienceKtvComponentStrategy) aLambdaS488S0200000_15.l1;
        if (audienceKtvComponentStrategy.f6726t && !zBooleanValue) {
            audienceKtvComponentStrategy.LJIIL(Integer.valueOf(c312290C5w.LIZ), Integer.valueOf(c312290C5w.LIZIZ));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        AbstractC19783912Ly it = (AbstractC19783912Ly) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((KtvSingChallengeViewModel) aLambdaS488S0200000_15.l1).v.transition(C2398061InR.LIZIZ, null);
        C0PRG.LJJIJIIJI(((MusicPanel) aLambdaS488S0200000_15.l0).getMusic().LJIILIIL(), "cut_api_success");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        Function2<Integer, Boolean, Unit> dialogExposureListener;
        int size;
        if (((GetOfficialMVListResponse) obj) != null && (dialogExposureListener = ((OpusPreviewDialog) aLambdaS488S0200000_15.l1).getDialogExposureListener()) != null) {
            ArrayList arrayList = (ArrayList) ((C654580PfB) aLambdaS488S0200000_15.l0).LIZ.c.getValue();
            if (arrayList != null) {
                size = arrayList.size();
            } else {
                size = 0;
            }
            dialogExposureListener.invoke(Integer.valueOf(size), Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        Canvas canvas = (Canvas) obj;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.translate(0.0f, (-((View) aLambdaS488S0200000_15.l1).getTop()) - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY((NestedScrollView) aLambdaS488S0200000_15.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((OpenSearchBackDialogResultModel) aLambdaS488S0200000_15.l0).LIZ(OpenSearchBackDialogResultModel.Code.Success);
        ((OpenSearchBackDialogResultModel) aLambdaS488S0200000_15.l0).LIZIZ(it);
        ((C645570PDs) aLambdaS488S0200000_15.l1).finishWithResult((OpenSearchBackDialogResultModel) aLambdaS488S0200000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) throws JSONException {
        String messageMethod = ((IMessage) obj).getMessageMethod();
        if (messageMethod == null) {
            messageMethod = "";
        }
        ((IMessage) aLambdaS488S0200000_15.l1).setMessageMethod(messageMethod);
        JSONObject jSONObject = new JSONObject();
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), (IMessage) aLambdaS488S0200000_15.l1);
        new JSONObject();
        jSONObject.put("data_v2", json);
        jSONObject.put(MiPushMessage.KEY_MESSAGE_TYPE, messageMethod);
        ((CallContext) aLambdaS488S0200000_15.l0).sendJsEvent("H5_commonMessage", jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) throws JSONException {
        String messageMethod;
        AbstractC1602990rhu abstractC1602990rhu;
        IMessage iMessage = (IMessage) obj;
        if (!(iMessage instanceof AbstractC1602990rhu) || (abstractC1602990rhu = (AbstractC1602990rhu) iMessage) == null || (messageMethod = abstractC1602990rhu.getMessageMethod()) == null) {
            messageMethod = "";
        }
        ((IMessage) aLambdaS488S0200000_15.l1).setMessageMethod(messageMethod);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data_v2", GsonProtectorUtils.toJson(GsonHelper.get(), (IMessage) aLambdaS488S0200000_15.l1));
        jSONObject.put(MiPushMessage.KEY_MESSAGE_TYPE, messageMethod);
        ((CallContext) aLambdaS488S0200000_15.l0).sendJsEvent("H5_commonMessage", jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) throws JSONException {
        String messageMethod;
        AbstractC1602990rhu abstractC1602990rhu;
        IMessage iMessage = (IMessage) obj;
        if (!(iMessage instanceof AbstractC1602990rhu) || (abstractC1602990rhu = (AbstractC1602990rhu) iMessage) == null || (messageMethod = abstractC1602990rhu.getMessageMethod()) == null) {
            messageMethod = iMessage.getMessageMethod();
        }
        if (messageMethod == null) {
            messageMethod = "";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data_v2", GsonProtectorUtils.toJson(GsonHelper.get(), (IMessage) aLambdaS488S0200000_15.l1));
        jSONObject.put(MiPushMessage.KEY_MESSAGE_TYPE, messageMethod);
        ((CallContext) aLambdaS488S0200000_15.l0).sendJsEvent("H5_commonMessage", jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) throws JSONException {
        String messageMethod;
        AbstractC1602990rhu abstractC1602990rhu;
        IMessage iMessage = (IMessage) obj;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data_v2", GsonProtectorUtils.toJson(GsonHelper.get(), (IMessage) aLambdaS488S0200000_15.l1));
        if (!(iMessage instanceof AbstractC1602990rhu) || (abstractC1602990rhu = (AbstractC1602990rhu) iMessage) == null || (messageMethod = abstractC1602990rhu.getMessageMethod()) == null) {
            messageMethod = iMessage.getMessageMethod();
        }
        if (messageMethod == null) {
            messageMethod = "";
        }
        jSONObject.put(MiPushMessage.KEY_MESSAGE_TYPE, messageMethod);
        ((CallContext) aLambdaS488S0200000_15.l0).sendJsEvent("H5_commonMessage", jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        Pair pair = (Pair) obj;
        pair.getFirst();
        Object second = pair.getSecond();
        Intrinsics.checkNotNullExpressionValue(second, "component2(...)");
        C670680QCh c670680QCh = (C670680QCh) aLambdaS488S0200000_15.l1;
        CallContext callContext = (CallContext) aLambdaS488S0200000_15.l0;
        c670680QCh.getClass();
        C670680QCh.LJIIIZ((RoomDataSync) second, callContext);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        DiffUtil.DiffResult diffResult = (DiffUtil.DiffResult) obj;
        Intrinsics.checkNotNullParameter(diffResult, "diffResult");
        ((CommonSongListView) aLambdaS488S0200000_15.l1).getData().clear();
        ((CommonSongListView) aLambdaS488S0200000_15.l1).getData().addAll((List) aLambdaS488S0200000_15.l0);
        diffResult.dispatchUpdatesTo(((CommonSongListView) aLambdaS488S0200000_15.l1).getCommonSongListAdapter());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        TuningEffectAbility.LJFF(((TuningEffectAbility) aLambdaS488S0200000_15.l1).LIZ);
        C0PRB c0prb = (C0PRB) aLambdaS488S0200000_15.l0;
        if (c0prb != null) {
            c0prb.Pt0();
        }
        C651350PZy.LIZIZ("TuningEffectAbility", error);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        HSImageView hSImageView = (HSImageView) aLambdaS488S0200000_15.l0;
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(LiveImageUtils.LIZIZ(-1, ((C0CJ3) aLambdaS488S0200000_15.l1).LIZ.LIZJ));
        hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$35(kotlin.jvm.internal.ALambdaS488S0200000_15 r3, java.lang.Object r4) {
        /*
            X.0PiT r4 = (X.C656620PiT) r4
            java.lang.String r0 = "$this$setState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object r0 = r3.l1
            com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectDialog r0 = (com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectDialog) r0
            com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectViewModel r0 = r0.viewModel
            if (r0 == 0) goto L25
            java.util.Map<java.lang.String, X.0PiU> r1 = r0.d
            if (r1 == 0) goto L25
            java.lang.Object r0 = r3.l0
            com.bytedance.android.livesdk.chatroom.model.interact.IMVTab r0 = (com.bytedance.android.livesdk.chatroom.model.interact.IMVTab) r0
            java.lang.String r0 = r0.getName()
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r2 = r1.get(r0)
            X.0PiU r2 = (X.C656630PiU) r2
            if (r2 != 0) goto L2f
        L25:
            X.0PiU r2 = new X.0PiU
            java.lang.Object r1 = r3.l0
            com.bytedance.android.livesdk.chatroom.model.interact.IMVTab r1 = (com.bytedance.android.livesdk.chatroom.model.interact.IMVTab) r1
            r0 = 2
            r2.<init>(r1, r0)
        L2f:
            r1 = 3
            r0 = 0
            X.0PiT r0 = X.C656620PiT.LIZ(r4, r0, r0, r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS488S0200000_15.invoke$35(kotlin.jvm.internal.ALambdaS488S0200000_15, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) throws JSONException {
        String messageMethod;
        IMessage iMessage = (IMessage) obj;
        if (!(iMessage instanceof IBaseLiveMessage) || iMessage == null || (messageMethod = iMessage.getMessageMethod()) == null) {
            messageMethod = "";
        }
        ((IMessage) aLambdaS488S0200000_15.l1).setMessageMethod(messageMethod);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data_v2", GsonProtectorUtils.toJson(GsonHelper.get(), (IMessage) aLambdaS488S0200000_15.l1));
        jSONObject.put(MiPushMessage.KEY_MESSAGE_TYPE, messageMethod);
        ((CallContext) aLambdaS488S0200000_15.l0).sendJsEvent("H5_commonMessage", jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) throws JSONException {
        String messageMethod;
        IMessage iMessage = (IMessage) obj;
        if (!(iMessage instanceof IBaseLiveMessage) || iMessage == null || (messageMethod = iMessage.getMessageMethod()) == null) {
            messageMethod = "";
        }
        ((IMessage) aLambdaS488S0200000_15.l1).setMessageMethod(messageMethod);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data_v2", GsonProtectorUtils.toJson(GsonHelper.get(), (IMessage) aLambdaS488S0200000_15.l1));
        jSONObject.put(MiPushMessage.KEY_MESSAGE_TYPE, messageMethod);
        ((CallContext) aLambdaS488S0200000_15.l0).sendJsEvent("H5_commonMessage", jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) throws JSONException {
        String messageMethod;
        IMessage iMessage = (IMessage) obj;
        if (!(iMessage instanceof IBaseLiveMessage) || iMessage == null || (messageMethod = iMessage.getMessageMethod()) == null) {
            messageMethod = "";
        }
        ((IMessage) aLambdaS488S0200000_15.l1).setMessageMethod(messageMethod);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data_v2", GsonProtectorUtils.toJson(GsonHelper.get(), (IMessage) aLambdaS488S0200000_15.l1));
        jSONObject.put(MiPushMessage.KEY_MESSAGE_TYPE, messageMethod);
        ((CallContext) aLambdaS488S0200000_15.l0).sendJsEvent("H5_commonMessage", jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PositionNameCountDownController positionNameCountDownController = (PositionNameCountDownController) aLambdaS488S0200000_15.l1;
        PaidLinkCountDownView paidLinkCountDownView = positionNameCountDownController.LIZIZ;
        paidLinkCountDownView.c = positionNameCountDownController.LIZIZ();
        RunnableC309630ByA.a.LIZ(paidLinkCountDownView);
        PaidLinkCountDownView paidLinkCountDownView2 = ((PositionNameCountDownController) aLambdaS488S0200000_15.l1).LIZIZ;
        final ObjectAnimator objectAnimator = (ObjectAnimator) aLambdaS488S0200000_15.l0;
        TimonTransmit.android_view_View_postDelayed(paidLinkCountDownView2, new Runnable() { // from class: X.0Pyp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                objectAnimator.start();
            }
        }, 50L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PositionNameCountDownController positionNameCountDownController = (PositionNameCountDownController) aLambdaS488S0200000_15.l1;
        PaidLinkCountDownView paidLinkCountDownView = positionNameCountDownController.LIZIZ;
        paidLinkCountDownView.c = positionNameCountDownController.LIZIZ();
        RunnableC309630ByA.a.LIZ(paidLinkCountDownView);
        PaidLinkCountDownView paidLinkCountDownView2 = ((PositionNameCountDownController) aLambdaS488S0200000_15.l1).LIZIZ;
        final ObjectAnimator objectAnimator = (ObjectAnimator) aLambdaS488S0200000_15.l0;
        TimonTransmit.android_view_View_postDelayed(paidLinkCountDownView2, new Runnable() { // from class: X.0Pyq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                objectAnimator.start();
            }
        }, 50L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        boolean z;
        AbstractC656170Phk it = (AbstractC656170Phk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((AbstractC656170Phk) ((Property) aLambdaS488S0200000_15.l1).getValue()).compareTo((AbstractC656170Phk) aLambdaS488S0200000_15.l0) >= 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        ((Boolean) obj).booleanValue();
        if (Intrinsics.areEqual(((C270860Acj) aLambdaS488S0200000_15.l0).LIZ, "recently")) {
            SoloKtvOrderSongDataContext.e.getClass();
            InterfaceC270890Acm interfaceC270890AcmLIZ = SoloKtvOrderSongDataContext.Companion.LIZ();
            if (interfaceC270890AcmLIZ != null) {
                interfaceC270890AcmLIZ.nz();
            }
        }
        DialogLoadingView dialogLoadingView = ((SoloKtvSecondLevelTabFragment) aLambdaS488S0200000_15.l1).loadingAnimView;
        if (dialogLoadingView != null) {
            dialogLoadingView.LIZ(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        C655460Pgb c655460Pgb = (C655460Pgb) obj;
        InterfaceC649520PSx interfaceC649520PSx = (InterfaceC649520PSx) aLambdaS488S0200000_15.l0;
        Intrinsics.checkNotNull(c655460Pgb);
        interfaceC649520PSx.LIZ(c655460Pgb);
        KSongOrderSongUtilKt.LIZIZ(((KtvControlWidget) aLambdaS488S0200000_15.l1).context, CloseOrderSongDialogSource.MANUAL);
        EffectMusicSelectDataContext.f.getClass();
        InterfaceC655010Pfs interfaceC655010PfsLIZ = EffectMusicSelectDataContext.Companion.LIZ();
        if (interfaceC655010PfsLIZ != null) {
            interfaceC655010PfsLIZ.Xj0();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        C0PS7 content = (C0PS7) obj;
        Intrinsics.checkNotNullParameter(content, "content");
        C654100PeP c654100PeP = KtvMusicFeedbackDialog.Companion;
        KtvMusicFeedbackDialog.FeedbackType feedbackTypeObtainFeedbackType = ((WantListenFirstLevelTabFragment) aLambdaS488S0200000_15.l1).obtainFeedbackType();
        int iLIZJ = C1621630sBy.LIZJ(484.0f);
        Boolean bool = Boolean.FALSE;
        c654100PeP.getClass();
        C654100PeP.LIZ(feedbackTypeObtainFeedbackType, content, "search", iLIZJ, bool).showWithBackFragment((Context) aLambdaS488S0200000_15.l0, null, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        C0PS7 content = (C0PS7) obj;
        Intrinsics.checkNotNullParameter(content, "content");
        C654100PeP c654100PeP = KtvMusicFeedbackDialog.Companion;
        KtvMusicFeedbackDialog.FeedbackType feedbackTypeObtainFeedbackType = ((OrderFirstLevelTabFragment) aLambdaS488S0200000_15.l1).obtainFeedbackType();
        int iLIZJ = C1621630sBy.LIZJ(484.0f);
        Boolean bool = Boolean.FALSE;
        c654100PeP.getClass();
        C654100PeP.LIZ(feedbackTypeObtainFeedbackType, content, "search", iLIZJ, bool).showWithBackFragment((Context) aLambdaS488S0200000_15.l0, null, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        MutableLiveData<String[]> mutableLiveData = ((MvLyricViewModel) aLambdaS488S0200000_15.l1).i;
        String[] strArr = (String[]) aLambdaS488S0200000_15.l0;
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119eeb, Integer.valueOf(iIntValue + 1));
        Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
        strArr[1] = strLJJIIJ;
        mutableLiveData.setValue(strArr);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        Integer num = (Integer) obj;
        if (num == null) {
            DotCountDownView dotCountDownView = ((MvLyricWidget) aLambdaS488S0200000_15.l1).r;
            if (dotCountDownView != null) {
                UtilityKotlinExtentionsKt.LJIJI(dotCountDownView);
            }
            ((DotCountDownView) aLambdaS488S0200000_15.l0).updateDotCount(0);
        } else {
            DotCountDownView dotCountDownView2 = ((MvLyricWidget) aLambdaS488S0200000_15.l1).r;
            if (dotCountDownView2 != null) {
                UtilityKotlinExtentionsKt.LJIL(dotCountDownView2);
            }
            ((DotCountDownView) aLambdaS488S0200000_15.l0).updateDotCount(num.intValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        C645140PCb c645140PCbLJIIJJI;
        C0PCZ c0pcz = (C0PCZ) aLambdaS488S0200000_15.l0;
        if (c0pcz != null && (c645140PCbLJIIJJI = c0pcz.LJIIJJI()) != null && c645140PCbLJIIJJI.LIZ == 2) {
            C0PSZ c0psz = (C0PSZ) aLambdaS488S0200000_15.l1;
            c0psz.LJIIIZ(c0psz.getCurMusicProgress(), ((C0PSZ) aLambdaS488S0200000_15.l1).getCurMusicTotalTime());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        if (((KtvComponentMusicReportInfoManager) aLambdaS488S0200000_15.l1).LJI.getValue() instanceof C0PZ2) {
            ((KtvComponentMusicReportInfoManager) aLambdaS488S0200000_15.l1).LJI(C0PZ6.LIZ);
        }
        Function0 function0 = (Function0) aLambdaS488S0200000_15.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        if (((KtvComponentMusicReportInfoManager) aLambdaS488S0200000_15.l1).LJI.getValue() instanceof C0PZ3) {
            ((KtvComponentMusicReportInfoManager) aLambdaS488S0200000_15.l1).LJI(C0PZ6.LIZ);
        }
        Function0 function0 = (Function0) aLambdaS488S0200000_15.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        long jLongValue;
        Long lZk1;
        C0PWW c0pww = (C0PWW) aLambdaS488S0200000_15.l0;
        long jFl1 = 0;
        if (c0pww != null && (lZk1 = c0pww.Zk1()) != null) {
            jLongValue = lZk1.longValue();
        } else {
            jLongValue = 0;
        }
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null) {
            jFl1 = c650330PWaLIZ.fl1();
        }
        ((AnchorKtvComponentStrategy) aLambdaS488S0200000_15.l1).LJIILIIL(jFl1 + jLongValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        boolean zBooleanValue;
        Integer numValueOf;
        Integer numValueOf2;
        Boolean bool;
        C314160CDb c314160CDb = (C314160CDb) obj;
        DataCenter dataCenter = ((LiveWidget) aLambdaS488S0200000_15.l0).dataCenter;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("cmd_end_live", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        AudienceKtvComponentStrategy audienceKtvComponentStrategy = (AudienceKtvComponentStrategy) aLambdaS488S0200000_15.l1;
        if (audienceKtvComponentStrategy.f6726t && !zBooleanValue) {
            if (c314160CDb.LIZJ) {
                numValueOf = audienceKtvComponentStrategy.p;
                numValueOf2 = audienceKtvComponentStrategy.q;
            } else {
                numValueOf = Integer.valueOf(c314160CDb.LIZ);
                numValueOf2 = Integer.valueOf(c314160CDb.LIZIZ);
            }
            ((AudienceKtvComponentStrategy) aLambdaS488S0200000_15.l1).LJIIL(numValueOf, numValueOf2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        long jLJIILIIL;
        C0PVZ curState;
        Long l;
        C0PVZ curState2;
        MusicPanel musicPanelLIZIZ;
        KtvMusic music;
        BaseCoreViewModel baseCoreViewModel = ((KtvComponentMidiViewModel) aLambdaS488S0200000_15.l1).r;
        if (baseCoreViewModel != null && (curState2 = baseCoreViewModel.getCurState()) != null && (musicPanelLIZIZ = curState2.LIZIZ()) != null && (music = musicPanelLIZIZ.getMusic()) != null) {
            jLJIILIIL = music.LJIILIIL();
        } else {
            jLJIILIIL = 0;
        }
        BaseCoreViewModel baseCoreViewModel2 = ((KtvComponentMidiViewModel) aLambdaS488S0200000_15.l1).r;
        if (baseCoreViewModel2 != null) {
            curState = baseCoreViewModel2.getCurState();
        } else {
            curState = null;
        }
        if (!(curState instanceof C0PWA) || (((l = (Long) aLambdaS488S0200000_15.l0) == null || jLJIILIIL != l.longValue()) && jLJIILIIL != 0)) {
            ((KtvComponentMidiViewModel) aLambdaS488S0200000_15.l1).w.setValue(Boolean.TRUE);
        } else {
            ((KtvComponentMidiViewModel) aLambdaS488S0200000_15.l1).p = true;
        }
        ((KtvComponentMidiViewModel) aLambdaS488S0200000_15.l1).h = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        C651420Pa5 c651420Pa5Yc0;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0PSC c0psc = (C0PSC) aLambdaS488S0200000_15.l0;
        if (c0psc != null && c0psc.ZV0()) {
            C0PSC c0psc2 = (C0PSC) aLambdaS488S0200000_15.l0;
            if (c0psc2 != null && (c651420Pa5Yc0 = c0psc2.Yc0()) != null) {
                KtvContext.L1.getClass();
                C0PWP.LJI().Bl1().LIZ(new C651400Pa3(c651420Pa5Yc0.LIZJ, c651420Pa5Yc0.LIZLLL, ChallengeChangeType.SWITCH_TURN_OFF, SwitchStatus.CLOSE.getValue(), "challenge_icon", null, 0, 352));
            }
        } else {
            C0PSE.LJ(((KtvRoomChallengeViewWrapper) aLambdaS488S0200000_15.l1).a, "challenge_icon");
        }
        View view = ((KtvRoomChallengeViewWrapper) aLambdaS488S0200000_15.l1).e;
        if (view != null) {
            view.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) throws JSONException {
        String str;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0PRG.LIZIZ.getClass();
        JSONObject jSONObjectPut = new JSONObject().put("source", "full_mv");
        LinkMonitorData linkMonitorData = LinkMonitorData.BusinessOrderSongButtonClick;
        Intrinsics.checkNotNull(jSONObjectPut);
        C0PRG.LJJIIZI(linkMonitorData, jSONObjectPut);
        ((KtvContext) aLambdaS488S0200000_15.l0).zl1().LIZ(new C0PU0("control", false, null));
        if (((KtvOpusOrderSongButton) aLambdaS488S0200000_15.l1).E1()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        KtvLoggerHelper.LIZ.LJIILLIIL("sing_song", LiveAudienceAvatarConfig.DEFAULT, "sing_song", null, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        StateMachine.GraphBuilder create = (StateMachine.GraphBuilder) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        create.LIZ(C0PWC.LIZIZ);
        create.LIZJ(C659610PnI.LIZ(C0PWC.class), AFLambdaS369S0000000_15.get$arr$(221));
        create.LIZJ(C659610PnI.LIZ(C650160PVj.class), AFLambdaS369S0000000_15.get$arr$(222));
        create.LIZJ(C659610PnI.LIZ(C0PWE.class), new ALambdaS899S0100000_15((Function1) aLambdaS488S0200000_15.l1, (Function1<? super InterfaceC1445140nbJ, Unit>) 603));
        create.LIZJ(C659610PnI.LIZ(C0PWA.class), new ALambdaS899S0100000_15((Function1) aLambdaS488S0200000_15.l1, (Function1<? super InterfaceC1445140nbJ, Unit>) 604));
        create.LIZJ(C659610PnI.LIZ(C0PWB.class), AFLambdaS369S0000000_15.get$arr$(223));
        create.LIZIZ((Function1) aLambdaS488S0200000_15.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0PF4] */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        String string;
        InterfaceC1162204Zt<List<User>> interfaceC1162204ZtOl1;
        List<User> value;
        C0PMI c0pmi = (C0PMI) aLambdaS488S0200000_15.l1;
        LiveOpenRoomMemberLimitExemptionDialogResultModel liveOpenRoomMemberLimitExemptionDialogResultModel = new LiveOpenRoomMemberLimitExemptionDialogResultModel();
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS488S0200000_15.l0;
        liveOpenRoomMemberLimitExemptionDialogResultModel.LIZ(LiveOpenRoomMemberLimitExemptionDialogResultModel.Code.Success);
        ?? r1 = new Object() { // from class: X.0PF4

            @SerializedName("listLength")
            public String LIZ;

            public final void LIZ(String str) {
                this.LIZ = str;
            }
        };
        StartLiveVisibilityContext startLiveVisibilityContext = (StartLiveVisibilityContext) objectRef.element;
        if (startLiveVisibilityContext == null || (interfaceC1162204ZtOl1 = startLiveVisibilityContext.ol1()) == null || (value = interfaceC1162204ZtOl1.getValue()) == null || (string = Integer.valueOf(value.size()).toString()) == null) {
            string = "";
        }
        r1.LIZ(string);
        liveOpenRoomMemberLimitExemptionDialogResultModel.LIZIZ(r1);
        c0pmi.finishWithResult(liveOpenRoomMemberLimitExemptionDialogResultModel);
        CompositeDisposable compositeDisposable = ((C0PMI) aLambdaS488S0200000_15.l1).a;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        if (((C909610ZfY) aLambdaS488S0200000_15.l0) != null) {
            KtvStageWidget ktvStageWidget = (KtvStageWidget) aLambdaS488S0200000_15.l1;
            if (!ktvStageWidget.h) {
                ktvStageWidget.h = true;
                KtvContext ktvContext = ktvStageWidget.f;
                ((InterfaceC1616790s4A) ktvContext.E.LIZ(ktvContext, KtvContext.P1[20])).LIZ(0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeFeedMockView ;; wait lyric state transition ready time out ;; current state == ");
                sb.append(((C909610ZfY) aLambdaS488S0200000_15.l0).LIZJ);
                ALogger.i("alog_ktv_smooth_enter_room", StringBuilderCache.release(sb));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        C268840AYt mvInfo = (C268840AYt) obj;
        Intrinsics.checkNotNullParameter(mvInfo, "mvInfo");
        ((KtvMvViewModel) aLambdaS488S0200000_15.l1).getClass();
        if (!Intrinsics.areEqual(mvInfo.LIZ, ((KtvMvViewModel) aLambdaS488S0200000_15.l1).n.g)) {
            KtvMvViewModel ktvMvViewModel = (KtvMvViewModel) aLambdaS488S0200000_15.l1;
            C0PX6 c0px6 = new C0PX6(mvInfo.LIZ);
            InterfaceC657690PkC interfaceC657690PkC = (InterfaceC657690PkC) aLambdaS488S0200000_15.l0;
            c0px6.LIZJ = Long.valueOf(System.currentTimeMillis());
            c0px6.LIZIZ = 1;
            interfaceC657690PkC.onReportEvent(c0px6);
            ktvMvViewModel.h = c0px6;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        RTChorusMusicInfoView rTChorusMusicInfoView;
        Pair<Boolean, C0PUY> value;
        C0PUY second;
        C0PVZ curState;
        if (KtvSettingHelper.LJIILIIL().booleanValue()) {
            rTChorusMusicInfoView = (RTChorusMusicInfoView) ((WeakReference) aLambdaS488S0200000_15.l0).get();
        } else {
            rTChorusMusicInfoView = (RTChorusMusicInfoView) aLambdaS488S0200000_15.l1;
        }
        if (rTChorusMusicInfoView != null && (value = rTChorusMusicInfoView.p.getValue()) != null && (second = value.getSecond()) != null) {
            long j = second.LIZIZ - 1000;
            if (j < 0) {
                j = 0;
            }
            InterfaceC649360PSh interfaceC649360PSh = rTChorusMusicInfoView.o;
            if (interfaceC649360PSh != null) {
                curState = interfaceC649360PSh.getCurState();
            } else {
                curState = null;
            }
            if (curState instanceof C0PWA) {
                rTChorusMusicInfoView.p.setValue(new Pair<>(value.getFirst(), new C0PUY(value.getSecond().LIZ, j)));
            }
            rTChorusMusicInfoView.I1(j);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        InterfaceC1702406ep<InterfaceC655010Pfs> interfaceC1702406epZk1;
        InterfaceC655010Pfs value;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RealTimeChorusOperateView realTimeChorusOperateView = (RealTimeChorusOperateView) aLambdaS488S0200000_15.l1;
        new Pair((MusicPanel) aLambdaS488S0200000_15.l0, Boolean.FALSE);
        realTimeChorusOperateView.getClass();
        ((RealTimeChorusOperateView) aLambdaS488S0200000_15.l1).setJoiningChorus(false);
        ((RealTimeChorusOperateView) aLambdaS488S0200000_15.l1).I1(1);
        KtvModeOrderSongDataContext.f.getClass();
        KtvModeOrderSongDataContext ktvModeOrderSongDataContextLIZLLL = KtvModeOrderSongDataContext.Companion.LIZLLL();
        if (ktvModeOrderSongDataContextLIZLLL != null && (interfaceC1702406epZk1 = ktvModeOrderSongDataContextLIZLLL.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
            value.Qz(it, C1428350nAE.LIZ(it), RTChorusOperateType.JOIN_CHORUS, (MusicPanel) aLambdaS488S0200000_15.l0, null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (apiServerException.getErrorCode() == 40001) {
                Context context = ((C647360PKp) aLambdaS488S0200000_15.l1).getCallContext().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C647360PKp.LJIIIIZZ(context);
            } else {
                ToastUtil.centerToast(apiServerException.getPrompt());
            }
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11a781);
        }
        ((C647360PKp) aLambdaS488S0200000_15.l1).finishWithFailure();
        ((CompositeDisposable) aLambdaS488S0200000_15.l0).clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        String uri;
        IImageModel animatedBg;
        ((VoiceLiveThemeManager) aLambdaS488S0200000_15.l1).LJJIFFI(((IVoiceLiveTheme) aLambdaS488S0200000_15.l0).getBgType());
        if (IVoiceLiveThemeKt.isUgcVideoTheme((IVoiceLiveTheme) aLambdaS488S0200000_15.l0)) {
            VoiceLiveThemeManager voiceLiveThemeManager = (VoiceLiveThemeManager) aLambdaS488S0200000_15.l1;
            IAnimatedBgInfo animatedBgInfo = ((IVoiceLiveTheme) aLambdaS488S0200000_15.l0).getAnimatedBgInfo();
            if (animatedBgInfo != null && (animatedBg = animatedBgInfo.getAnimatedBg()) != null) {
                uri = animatedBg.getUri();
            } else {
                uri = null;
            }
            String strValueOf = String.valueOf(uri);
            voiceLiveThemeManager.getClass();
            VoiceLiveThemeManager.LJJI(strValueOf);
        }
        C0CF9.LIZ(null, true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$21(kotlin.jvm.internal.ALambdaS488S0200000_15 r4, java.lang.Object r5) {
        /*
            X.0BNn r5 = (X.C291400BNn) r5
            if (r5 == 0) goto L3d
            java.lang.Object r3 = r4.l1
            com.bytedance.android.live.ktv.common.tuningpanel.tuningbutton.view.TuningButtonListView r3 = (com.bytedance.android.live.ktv.common.tuningpanel.tuningbutton.view.TuningButtonListView) r3
            java.lang.Object r2 = r4.l0
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            X.0PWu r0 = r3.c
            boolean r0 = r0.LJIIJ()
            if (r0 == 0) goto L43
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r0 == 0) goto L43
            X.0PWu r0 = r3.c
            java.lang.Boolean r0 = r0.LJIIZILJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L43
            r0 = 1
        L29:
            r5.LIZJ = r0
            X.0PWu r0 = r3.c
            java.lang.Boolean r1 = r0.LJIIZILJ()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L40
            r0 = 1065353216(0x3f800000, float:1.0)
        L3b:
            r5.LJ = r0
        L3d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L40:
            r0 = 1056964608(0x3f000000, float:0.5)
            goto L3b
        L43:
            r0 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS488S0200000_15.invoke$21(kotlin.jvm.internal.ALambdaS488S0200000_15, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) throws Resources.NotFoundException {
        C0QAJ c0qaj;
        Throwable th = (Throwable) obj;
        if (th instanceof ApiServerException) {
            UIToastUtil uIToastUtil = UIToastUtil.LIZ;
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS488S0200000_15.l0;
            String prompt = ((ApiServerException) th).getPrompt();
            if (prompt == null) {
                prompt = "";
            }
            uIToastUtil.getClass();
            if (fragmentActivity != null) {
                Drawable drawable = fragmentActivity.getResources().getDrawable(R.drawable.__res_0x7f087214);
                Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                UIToastUtil.LIZ(0, fragmentActivity, drawable, prompt, false);
            }
        } else {
            UIToastUtil.LIZLLL(UIToastUtil.LIZ, (FragmentActivity) aLambdaS488S0200000_15.l0, R.string.__res_0x7f1194f4, R.drawable.__res_0x7f087214);
        }
        UIProgressDialog uIProgressDialog = ((VoiceLiveThemeManager) aLambdaS488S0200000_15.l1).LJ;
        if (uIProgressDialog != null && uIProgressDialog.isShowing()) {
            UIProgressDialog uIProgressDialog2 = ((VoiceLiveThemeManager) aLambdaS488S0200000_15.l1).LJ;
            if (uIProgressDialog2 != null) {
                uIProgressDialog2.dismiss();
            }
            ((VoiceLiveThemeManager) aLambdaS488S0200000_15.l1).LJ = null;
        }
        WeakReference<C0QAJ> weakReference = ((VoiceLiveThemeManager) aLambdaS488S0200000_15.l1).LJII;
        if (weakReference != null && (c0qaj = weakReference.get()) != null) {
            c0qaj.t0();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        C0CBI c0cbiInvoke;
        Client client;
        Boolean bool = (Boolean) obj;
        boolean zBooleanValue = ((C0PN5) aLambdaS488S0200000_15.l0).il1().getValue().booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set_audio_frame_observer before check: check=");
        sb.append(bool);
        sb.append(", isMultiAvatarMode=");
        sb.append(zBooleanValue);
        C647790PMg.LIZ.LIZ(StringBuilderCache.release(sb), 1, 0, "", null);
        if (bool.booleanValue() && !zBooleanValue) {
            C647790PMg.LIZ.LIZ("set_audio_frame_observer", 1, 0, "", null);
            Function0<C0CBI> function0 = ((RecordAudioFrameProcessorManager) aLambdaS488S0200000_15.l1).LIZ;
            if (function0 != null && (c0cbiInvoke = function0.invoke()) != null && (client = c0cbiInvoke.getClient()) != null) {
                client.LLJL(Client.AudioFrameCallbackType.AUDIO_FRAME_CALLBACK_RECORD, 16000, (RecordAudioFrameProcessorManager) aLambdaS488S0200000_15.l1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        Animator animator = (Animator) obj;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("key", ((C0Q5V) aLambdaS488S0200000_15.l0).LIZIZ());
        if (!((CommonDynamicIslandLayoutManager) aLambdaS488S0200000_15.l1).b && (interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService()) != null) {
            interfaceC314510CEkDynamicService.X3("audio_layout", jsonObject, "seat_animate_result", false);
        }
        CommonDynamicIslandLayoutManager commonDynamicIslandLayoutManager = (CommonDynamicIslandLayoutManager) aLambdaS488S0200000_15.l1;
        commonDynamicIslandLayoutManager.f = false;
        String str = commonDynamicIslandLayoutManager.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("灵活布局动画执行完毕 ");
        sb.append(animator);
        ALogger.i(str, StringBuilderCache.release(sb));
        CommonDynamicIslandLayoutManager commonDynamicIslandLayoutManager2 = (CommonDynamicIslandLayoutManager) aLambdaS488S0200000_15.l1;
        Function0<Unit> function0 = commonDynamicIslandLayoutManager2.n;
        if (function0 != null) {
            ALogger.i(commonDynamicIslandLayoutManager2.c, "3d兼容-灵活布局动画队列为空，通知3d动画继续播放");
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043 A[PHI: r4
      0x0043: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:17:0x0041, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$50(kotlin.jvm.internal.ALambdaS488S0200000_15 r6, java.lang.Object r7) {
        /*
            X.0Pgw r7 = (X.C655670Pgw) r7
            java.lang.String r0 = "loadState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Object r0 = r6.l1
            com.bytedance.android.live.soloktv.karaokestation.view.SoloKtvSearchOuterCallback r0 = (com.bytedance.android.live.soloktv.karaokestation.view.SoloKtvSearchOuterCallback) r0
            kotlin.Lazy r0 = r0.LIZLLL
            java.lang.Object r0 = r0.getValue()
            X.0Pgp r0 = (X.InterfaceC655600Pgp) r0
            r2 = 1
            r1 = 0
            if (r0 == 0) goto L69
            boolean r0 = r0.kb1()
            if (r0 != r2) goto L69
            java.lang.Object r0 = r6.l0
            com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView r0 = (com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView) r0
            if (r0 == 0) goto L26
            r0.LIZ(r2)
        L26:
            java.lang.Object r0 = r6.l1
            com.bytedance.android.live.soloktv.karaokestation.view.SoloKtvSearchOuterCallback r0 = (com.bytedance.android.live.soloktv.karaokestation.view.SoloKtvSearchOuterCallback) r0
            kotlin.Lazy r0 = r0.LIZLLL
            java.lang.Object r0 = r0.getValue()
            X.0Pgp r0 = (X.InterfaceC655600Pgp) r0
            if (r0 == 0) goto L67
            X.0AdW r0 = r0.Pp0()
        L38:
            java.lang.String r5 = ""
            if (r0 == 0) goto L40
            java.lang.String r4 = r0.LIZ
            if (r4 != 0) goto L43
        L40:
            r4 = r5
            if (r0 == 0) goto L48
        L43:
            java.lang.String r0 = r0.LIZIZ
            if (r0 == 0) goto L48
            r5 = r0
        L48:
            java.lang.Object r0 = r6.l1
            com.bytedance.android.live.soloktv.karaokestation.view.SoloKtvSearchOuterCallback r0 = (com.bytedance.android.live.soloktv.karaokestation.view.SoloKtvSearchOuterCallback) r0
            kotlin.Lazy r0 = r0.LIZLLL
            java.lang.Object r3 = r0.getValue()
            X.0Pgp r3 = (X.InterfaceC655600Pgp) r3
            if (r3 == 0) goto L64
            kotlin.jvm.internal.ALambdaS488S0200000_15 r2 = new kotlin.jvm.internal.ALambdaS488S0200000_15
            java.lang.Object r1 = r6.l0
            com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView r1 = (com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView) r1
            r0 = 49
            r2.<init>(r7, r1, r0)
            r3.d90(r4, r5, r2)
        L64:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L67:
            r0 = 0
            goto L38
        L69:
            r7.LIZ = r1
            java.lang.Object r0 = r6.l0
            com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView r0 = (com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView) r0
            if (r0 == 0) goto L64
            r0.LIZ(r1)
            goto L64
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS488S0200000_15.invoke$50(kotlin.jvm.internal.ALambdaS488S0200000_15, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("totalDuration == ");
        sb.append(System.currentTimeMillis() - KtvMusicManager.LIZJ);
        ALogger.i("solo_ktv_download_opt_tag", StringBuilderCache.release(sb));
        InterfaceC652420Pbh interfaceC652420Pbh = ((DownloadServiceImpl) aLambdaS488S0200000_15.l1).LIZ;
        if (interfaceC652420Pbh != null) {
            interfaceC652420Pbh.LJ((MusicPanel) aLambdaS488S0200000_15.l0);
        }
        C652710PcA.LJJJI((MusicPanel) aLambdaS488S0200000_15.l0, ProfileManager.VERSION, null, System.currentTimeMillis() - KtvMusicManager.LIZJ, 4);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DownloadServiceImpl");
        sb2.append(" :");
        sb2.append("music main resource and liveCore params download success");
        sb2.append(", invoke class :");
        sb2.append(DownloadServiceImpl.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        C652510Pbq c652510Pbq = C653580PdZ.G;
        C0PDC c0pdc = new C0PDC(DownloadResourceType.MAIN_RESOURCE, false);
        c652510Pbq.getClass();
        C652510Pbq.LIZJ(c0pdc);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        Throwable th = (Throwable) obj;
        if ((th instanceof DownloadException) && th != null) {
            DownloadServiceImpl downloadServiceImpl = (DownloadServiceImpl) aLambdaS488S0200000_15.l1;
            MusicPanel musicPanel = (MusicPanel) aLambdaS488S0200000_15.l0;
            DownloadException downloadException = (DownloadException) th;
            ToastUtil.centerToast(downloadException.getToastMsg());
            InterfaceC652420Pbh interfaceC652420Pbh = downloadServiceImpl.LIZ;
            if (interfaceC652420Pbh != null) {
                interfaceC652420Pbh.LIZLLL(musicPanel);
            }
            C652710PcA.LJJJI(musicPanel, "0", downloadException.getErrorMsg(), 0L, 8);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("music main resource and liveCore params download failed, message: ");
        sb.append(th.getMessage());
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DownloadServiceImpl");
        sb2.append(" :");
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(DownloadServiceImpl.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        C652510Pbq c652510Pbq = C653580PdZ.G;
        C0PDC c0pdc = new C0PDC(DownloadResourceType.MAIN_RESOURCE, false);
        c652510Pbq.getClass();
        C652510Pbq.LIZJ(c0pdc);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$55(kotlin.jvm.internal.ALambdaS488S0200000_15 r5, java.lang.Object r6) {
        /*
            X.0BNn r6 = (X.C291400BNn) r6
            if (r6 == 0) goto L49
            java.lang.Object r4 = r5.l1
            com.bytedance.android.live.soloktv.tuningpanel.callback.SoloKtvTuningButtonOuterCallback r4 = (com.bytedance.android.live.soloktv.tuningpanel.callback.SoloKtvTuningButtonOuterCallback) r4
            java.lang.Object r3 = r5.l0
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            X.0PWu r0 = r4.LJFF()
            r2 = 1
            if (r0 == 0) goto L4f
            boolean r0 = r0.LJIIJ()
            if (r0 != r2) goto L4f
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)
            if (r0 == 0) goto L4f
            X.0PWu r0 = r4.LJFF()
            if (r0 == 0) goto L4f
            java.lang.Boolean r0 = r0.LJIIZILJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L4f
        L31:
            r6.LIZJ = r2
            X.0PWu r0 = r4.LJFF()
            if (r0 == 0) goto L4c
            java.lang.Boolean r1 = r0.LJIIZILJ()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4c
            r0 = 1065353216(0x3f800000, float:1.0)
        L47:
            r6.LJ = r0
        L49:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4c:
            r0 = 1056964608(0x3f000000, float:0.5)
            goto L47
        L4f:
            r2 = 0
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS488S0200000_15.invoke$55(kotlin.jvm.internal.ALambdaS488S0200000_15, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        SoloKtvTuningDataContext first;
        SoloKtvTuningDataContext first2;
        SoloKtvTuningDataContext first3;
        PracticeSongViewModel practiceSongViewModel = (PracticeSongViewModel) aLambdaS488S0200000_15.l1;
        final ToggleOriginActionHandler toggleOriginActionHandler = (ToggleOriginActionHandler) aLambdaS488S0200000_15.l0;
        practiceSongViewModel.getClass();
        if (SoloKtvTuningDataContext.Companion.LIZ() == null) {
            practiceSongViewModel.e = C183P.LIZ(PracticeSongViewModel$initSoloKtvTuningDataContextIfNeed$1.INSTANCE);
            WeakReference<Context> weakReference = practiceSongViewModel.a;
            C653580PdZ.G.getClass();
            SoloKtvTuningCore soloKtvTuningCore = new SoloKtvTuningCore(weakReference, C652510Pbq.LIZ().n);
            soloKtvTuningCore.LJJ();
            soloKtvTuningCore.LJFF = new InterfaceC652300PbV() { // from class: X.0PbT
                @Override // X.InterfaceC652300PbV
                public final void LIZ(int i, boolean z) {
                    if (i == TuningButtonType.ORIGIN_ITEM.getValue()) {
                        toggleOriginActionHandler.sendAction(new C652290PbU(z));
                    }
                }
            };
            Pair<SoloKtvTuningDataContext, ? extends Disposable> pair = practiceSongViewModel.e;
            if (pair != null && (first3 = pair.getFirst()) != null) {
                first3.b = soloKtvTuningCore;
            }
            Pair<SoloKtvTuningDataContext, ? extends Disposable> pair2 = practiceSongViewModel.e;
            if (pair2 != null && (first2 = pair2.getFirst()) != null) {
                first2.c = new SoloKtvTuningMusicControl();
            }
            Pair<SoloKtvTuningDataContext, ? extends Disposable> pair3 = practiceSongViewModel.e;
            if (pair3 != null && (first = pair3.getFirst()) != null) {
                C183Q.LIZ(PracticeSongViewModel$initSoloKtvTuningDataContextIfNeed$2.INSTANCE, first);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$59(kotlin.jvm.internal.ALambdaS488S0200000_15 r3, java.lang.Object r4) {
        /*
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r2 = r4.booleanValue()
            java.lang.Object r0 = r3.l1
            com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel r0 = (com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel) r0
            androidx.lifecycle.MutableLiveData<X.0Pd1> r0 = r0.g
            java.lang.Object r0 = r0.getValue()
            X.0Pd1 r0 = (X.C653240Pd1) r0
            r1 = 0
            if (r0 == 0) goto L4d
            X.0Pd5 r0 = r0.LIZ
        L17:
            boolean r0 = r0 instanceof X.C653220Pcz
            if (r0 != 0) goto L4b
            java.lang.Object r0 = r3.l1
            com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel r0 = (com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel) r0
            androidx.lifecycle.MutableLiveData<X.0Pd1> r0 = r0.g
            java.lang.Object r0 = r0.getValue()
            X.0Pd1 r0 = (X.C653240Pd1) r0
            if (r0 == 0) goto L2b
            X.0Pd5 r1 = r0.LIZ
        L2b:
            boolean r0 = r1 instanceof X.C653210Pcy
            if (r0 != 0) goto L4b
            r1 = 0
        L30:
            java.lang.Object r0 = r3.l0
            com.bytedance.android.livesdk.message.model.MusicPanel r0 = (com.bytedance.android.livesdk.message.model.MusicPanel) r0
            boolean r0 = com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJIJ(r0)
            if (r0 == 0) goto L48
            if (r1 == 0) goto L48
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r1 = X.C0C07.LJJJLIIL
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r1.getClass()
            X.C289910BHu.LJ(r1, r0)
        L48:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4b:
            r1 = 1
            goto L30
        L4d:
            r0 = r1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS488S0200000_15.invoke$59(kotlin.jvm.internal.ALambdaS488S0200000_15, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("status", "fail");
        Map<String, String> restartContinueLogExtra = ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).getRestartContinueLogExtra();
        Intrinsics.checkNotNullExpressionValue(restartContinueLogExtra, "getRestartContinueLogExtra(...)");
        linkedHashMap.putAll(restartContinueLogExtra);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_activity_rebuild_result", linkedHashMap, new Object[0]);
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_REBUILD_RESULT, null, null, null);
        c944660aa5LIZJ.LJIILL((Throwable) obj);
        c944660aa5LIZJ.LIZ().LIZ();
        ((InterfaceC1446960neF) aLambdaS488S0200000_15.l0).LIZIZ((RebuildLiveTask) aLambdaS488S0200000_15.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037 A[PHI: r4
      0x0037: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:17:0x0035, B:15:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$76(kotlin.jvm.internal.ALambdaS488S0200000_15 r6, java.lang.Object r7) {
        /*
            X.0Pgw r7 = (X.C655670Pgw) r7
            java.lang.String r0 = "loadState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Object r0 = r6.l1
            com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.WantListenSearchOuterCallback r0 = (com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.WantListenSearchOuterCallback) r0
            X.0Pgp r0 = r0.LIZ
            r2 = 1
            r1 = 0
            if (r0 == 0) goto L57
            boolean r0 = r0.kb1()
            if (r0 != r2) goto L57
            java.lang.Object r0 = r6.l0
            com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView r0 = (com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView) r0
            if (r0 == 0) goto L20
            r0.LIZ(r2)
        L20:
            java.lang.Object r0 = r6.l1
            com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.WantListenSearchOuterCallback r0 = (com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.WantListenSearchOuterCallback) r0
            X.0Pgp r0 = r0.LIZ
            if (r0 == 0) goto L55
            X.0AdW r0 = r0.Pp0()
        L2c:
            java.lang.String r5 = ""
            if (r0 == 0) goto L34
            java.lang.String r4 = r0.LIZ
            if (r4 != 0) goto L37
        L34:
            r4 = r5
            if (r0 == 0) goto L3c
        L37:
            java.lang.String r0 = r0.LIZIZ
            if (r0 == 0) goto L3c
            r5 = r0
        L3c:
            java.lang.Object r0 = r6.l1
            com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.WantListenSearchOuterCallback r0 = (com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.WantListenSearchOuterCallback) r0
            X.0Pgp r3 = r0.LIZ
            if (r3 == 0) goto L52
            kotlin.jvm.internal.ALambdaS488S0200000_15 r2 = new kotlin.jvm.internal.ALambdaS488S0200000_15
            java.lang.Object r1 = r6.l0
            com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView r1 = (com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView) r1
            r0 = 75
            r2.<init>(r7, r1, r0)
            r3.d90(r4, r5, r2)
        L52:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L55:
            r0 = 0
            goto L2c
        L57:
            r7.LIZ = r1
            java.lang.Object r0 = r6.l0
            com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView r0 = (com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView) r0
            if (r0 == 0) goto L52
            r0.LIZ(r1)
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS488S0200000_15.invoke$76(kotlin.jvm.internal.ALambdaS488S0200000_15, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037 A[PHI: r4
      0x0037: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:17:0x0035, B:15:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$79(kotlin.jvm.internal.ALambdaS488S0200000_15 r6, java.lang.Object r7) {
        /*
            X.0Pgw r7 = (X.C655670Pgw) r7
            java.lang.String r0 = "loadState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Object r0 = r6.l1
            com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.search.SearchOuterCallback r0 = (com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.search.SearchOuterCallback) r0
            X.0Pgp r0 = r0.LIZ
            r2 = 1
            r1 = 0
            if (r0 == 0) goto L57
            boolean r0 = r0.kb1()
            if (r0 != r2) goto L57
            java.lang.Object r0 = r6.l0
            com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView r0 = (com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView) r0
            if (r0 == 0) goto L20
            r0.LIZ(r2)
        L20:
            java.lang.Object r0 = r6.l1
            com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.search.SearchOuterCallback r0 = (com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.search.SearchOuterCallback) r0
            X.0Pgp r0 = r0.LIZ
            if (r0 == 0) goto L55
            X.0AdW r0 = r0.Pp0()
        L2c:
            java.lang.String r5 = ""
            if (r0 == 0) goto L34
            java.lang.String r4 = r0.LIZ
            if (r4 != 0) goto L37
        L34:
            r4 = r5
            if (r0 == 0) goto L3c
        L37:
            java.lang.String r0 = r0.LIZIZ
            if (r0 == 0) goto L3c
            r5 = r0
        L3c:
            java.lang.Object r0 = r6.l1
            com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.search.SearchOuterCallback r0 = (com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.search.SearchOuterCallback) r0
            X.0Pgp r3 = r0.LIZ
            if (r3 == 0) goto L52
            kotlin.jvm.internal.ALambdaS488S0200000_15 r2 = new kotlin.jvm.internal.ALambdaS488S0200000_15
            java.lang.Object r1 = r6.l0
            com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView r1 = (com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView) r1
            r0 = 78
            r2.<init>(r7, r1, r0)
            r3.d90(r4, r5, r2)
        L52:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L55:
            r0 = 0
            goto L2c
        L57:
            r7.LIZ = r1
            java.lang.Object r0 = r6.l0
            com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView r0 = (com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView) r0
            if (r0 == 0) goto L52
            r0.LIZ(r1)
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS488S0200000_15.invoke$79(kotlin.jvm.internal.ALambdaS488S0200000_15, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$83(kotlin.jvm.internal.ALambdaS488S0200000_15 r5, java.lang.Object r6) {
        /*
            X.0PYK r6 = (X.C0PYK) r6
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r0 = r5.l1
            com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.AbsLyricService r0 = (com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.AbsLyricService) r0
            kotlin.jvm.functions.Function1<? super java.lang.Long, java.lang.Boolean> r2 = r0.LJI
            java.lang.Object r0 = r5.l0
            X.0Pie r0 = (X.C656730Pie) r0
            long r0 = r0.LIZIZ
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Object r0 = r2.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 0
            if (r0 == 0) goto L73
            boolean r0 = r6 instanceof X.C0PYL
            if (r0 == 0) goto L64
            java.lang.Object r0 = r5.l1
            com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.AbsLyricService r0 = (com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.AbsLyricService) r0
            r0.LJFF = r6
            java.lang.Object r0 = r5.l0
            X.0Pie r0 = (X.C656730Pie) r0
            java.lang.Long r1 = r0.LJ
            java.lang.Long r0 = r0.LJFF
            if (r1 == 0) goto L4d
            if (r0 == 0) goto L4d
            long r3 = r0.longValue()
            long r1 = r1.longValue()
            r0 = r6
            X.0PYL r0 = (X.C0PYL) r0
            java.util.List<X.0PcR> r0 = r0.LIZIZ
            java.util.List r4 = com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.AbsLyricService.LJIJ(r1, r3, r0)
            if (r4 != 0) goto L52
        L4d:
            r0 = r6
            X.0PYL r0 = (X.C0PYL) r0
            java.util.List<X.0PcR> r4 = r0.LIZIZ
        L52:
            java.lang.Object r0 = r5.l1
            com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.AbsLyricService r0 = (com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.AbsLyricService) r0
            X.0Pif r3 = r0.LIZLLL
            X.0PYL r6 = (X.C0PYL) r6
            int r2 = r6.LIZJ
            long r0 = r6.LIZLLL
            r3.LJ(r2, r0, r4)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        L64:
            boolean r0 = r6 instanceof X.C0PYH
            if (r0 == 0) goto L70
            java.lang.Object r0 = r5.l1
            com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.AbsLyricService r0 = (com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.AbsLyricService) r0
            r0.getClass()
            return r1
        L70:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        L73:
            java.lang.Object r0 = r5.l1
            com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.AbsLyricService r0 = (com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.AbsLyricService) r0
            r0.getClass()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS488S0200000_15.invoke$83(kotlin.jvm.internal.ALambdaS488S0200000_15, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        C0PYK result = (C0PYK) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get lyric on prepare ;; ");
        sb.append(result);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C269880Ab9.LIZIZ());
        sb2.append("-lyric");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(", invoke class :");
        sb3.append(MvLyricViewModel.class.getSimpleName());
        ALogger.i(strRelease2, StringBuilderCache.release(sb3));
        KtvMvLyricPresenter ktvMvLyricPresenter = ((MvLyricViewModel) aLambdaS488S0200000_15.l1).f;
        if (ktvMvLyricPresenter != null) {
            ktvMvLyricPresenter.LJFF((C0PVZ) aLambdaS488S0200000_15.l0);
        }
        KtvMvLyricPresenter ktvMvLyricPresenter2 = ((MvLyricViewModel) aLambdaS488S0200000_15.l1).f;
        if (ktvMvLyricPresenter2 != null) {
            ktvMvLyricPresenter2.LIZJ(result);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        KtvListenerLyricTimer ktvListenerLyricTimer;
        int i;
        if (KtvSettingHelper.LJIILIIL().booleanValue()) {
            ktvListenerLyricTimer = (KtvListenerLyricTimer) ((WeakReference) aLambdaS488S0200000_15.l0).get();
        } else {
            ktvListenerLyricTimer = (KtvListenerLyricTimer) aLambdaS488S0200000_15.l1;
        }
        if (ktvListenerLyricTimer != null) {
            long j = ktvListenerLyricTimer.LIZJ + ktvListenerLyricTimer.LJIIIIZZ;
            long j2 = ktvListenerLyricTimer.LJFF;
            if (j2 == 0) {
                i = 0;
            } else if (j2 > 0) {
                i = ktvListenerLyricTimer.LJII;
                long j3 = j2 - i;
                if (j3 < 0) {
                    i = (int) j2;
                    ktvListenerLyricTimer.LJFF = 0L;
                } else {
                    ktvListenerLyricTimer.LJFF = j3;
                }
            } else {
                int i2 = ktvListenerLyricTimer.LJII;
                long j4 = i2 + j2;
                if (j4 > 0) {
                    i = (int) j2;
                    ktvListenerLyricTimer.LJFF = 0L;
                } else {
                    ktvListenerLyricTimer.LJFF = j4;
                    i = -i2;
                }
            }
            long j5 = j + i;
            ktvListenerLyricTimer.LIZJ = j5;
            Function1<? super Long, Unit> function1 = ktvListenerLyricTimer.LIZIZ;
            if (function1 != null) {
                function1.invoke(Long.valueOf(j5));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$90(kotlin.jvm.internal.ALambdaS488S0200000_15 r4, java.lang.Object r5) {
        /*
            X.0BNn r5 = (X.C291400BNn) r5
            if (r5 == 0) goto L3d
            java.lang.Object r3 = r4.l1
            com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback.KSongTuningButtonOuterCallback r3 = (com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback.KSongTuningButtonOuterCallback) r3
            java.lang.Object r2 = r4.l0
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            X.0PWu r0 = r3.LIZ
            boolean r0 = r0.LJIIJ()
            if (r0 == 0) goto L43
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r0 == 0) goto L43
            X.0PWu r0 = r3.LIZ
            java.lang.Boolean r0 = r0.LJIIZILJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L43
            r0 = 1
        L29:
            r5.LIZJ = r0
            X.0PWu r0 = r3.LIZ
            java.lang.Boolean r1 = r0.LJIIZILJ()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L40
            r0 = 1065353216(0x3f800000, float:1.0)
        L3b:
            r5.LJ = r0
        L3d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L40:
            r0 = 1056964608(0x3f000000, float:0.5)
            goto L3b
        L43:
            r0 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS488S0200000_15.invoke$90(kotlin.jvm.internal.ALambdaS488S0200000_15, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$92(kotlin.jvm.internal.ALambdaS488S0200000_15 r5, java.lang.Object r6) {
        /*
            X.0BNn r6 = (X.C291400BNn) r6
            if (r6 == 0) goto L49
            java.lang.Object r4 = r5.l1
            com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback.KSongViceSingerTuningButtonOuterCallback r4 = (com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback.KSongViceSingerTuningButtonOuterCallback) r4
            java.lang.Object r3 = r5.l0
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            X.0PWu r0 = r4.LJ()
            r2 = 1
            if (r0 == 0) goto L4f
            boolean r0 = r0.LJIIJ()
            if (r0 != r2) goto L4f
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)
            if (r0 == 0) goto L4f
            X.0PWu r0 = r4.LJ()
            if (r0 == 0) goto L4f
            java.lang.Boolean r0 = r0.LJIIZILJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L4f
        L31:
            r6.LIZJ = r2
            X.0PWu r0 = r4.LJ()
            if (r0 == 0) goto L4c
            java.lang.Boolean r1 = r0.LJIIZILJ()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4c
            r0 = 1065353216(0x3f800000, float:1.0)
        L47:
            r6.LJ = r0
        L49:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4c:
            r0 = 1056964608(0x3f000000, float:0.5)
            goto L47
        L4f:
            r2 = 0
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS488S0200000_15.invoke$92(kotlin.jvm.internal.ALambdaS488S0200000_15, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        Pair<Integer, Integer> pair;
        LiveExternalByteSinkManager next;
        InterfaceC1162704Zy<Pair<Integer, Integer>> interfaceC1162704ZyRl1;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((C0PLP) aLambdaS488S0200000_15.l1).finishWithSuccess();
        if (Intrinsics.areEqual(((C0PLQ) aLambdaS488S0200000_15.l0).LIZIZ(), "horizontal")) {
            pair = new Pair<>(16, 9);
        } else {
            pair = new Pair<>(0, 0);
        }
        PreviewDataContext.c.getClass();
        StartLiveViewModel startLiveViewModel = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
        if (startLiveViewModel != null && (interfaceC1162704ZyRl1 = startLiveViewModel.rl1()) != null) {
            interfaceC1162704ZyRl1.setValue(pair);
        }
        PluginProperty<Pair<Integer, Integer>> pluginProperty = LivePluginProperties.LIVE_BROADCAST_PREVIEW_LANDSCAPE_RATIO;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, pair);
        Iterator<LiveExternalByteSinkManager> it = LiveExternalByteSinkManager.LJIILLIIL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZ, "take_page")) {
                    ALogger.i("LiveExternalByteSinkManager", "has broadcast manager");
                    break;
                }
            } else {
                ALogger.i("LiveExternalByteSinkManager", "not has broadcast manager");
                next = null;
                break;
            }
        }
        Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.liveexternalcast.LiveExternalByteSinkManager");
        next.LJI(zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        boolean zBooleanValue;
        Integer num;
        Boolean bool;
        C314160CDb c314160CDb = (C314160CDb) obj;
        DataCenter dataCenter = ((LiveWidget) aLambdaS488S0200000_15.l0).dataCenter;
        boolean z = false;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("cmd_end_live", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        AudienceKtvComponentStrategy audienceKtvComponentStrategy = (AudienceKtvComponentStrategy) aLambdaS488S0200000_15.l1;
        if (audienceKtvComponentStrategy.f6726t && !zBooleanValue) {
            audienceKtvComponentStrategy.LJIIJJI(Integer.valueOf(c314160CDb.LIZ), Integer.valueOf(c314160CDb.LIZIZ));
            ((AudienceKtvComponentStrategy) aLambdaS488S0200000_15.l1).p = Integer.valueOf(c314160CDb.LIZ);
            ((AudienceKtvComponentStrategy) aLambdaS488S0200000_15.l1).q = Integer.valueOf(c314160CDb.LIZIZ);
            AudienceKtvComponentStrategy audienceKtvComponentStrategy2 = (AudienceKtvComponentStrategy) aLambdaS488S0200000_15.l1;
            Integer num2 = audienceKtvComponentStrategy2.p;
            if (num2 != null && num2.intValue() == 8 && (num = ((AudienceKtvComponentStrategy) aLambdaS488S0200000_15.l1).q) != null && num.intValue() == 7 && ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
                z = true;
            }
            audienceKtvComponentStrategy2.r = z;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        boolean zBooleanValue;
        Integer num;
        Boolean bool;
        C312290C5w c312290C5w = (C312290C5w) obj;
        DataCenter dataCenter = ((LiveWidget) aLambdaS488S0200000_15.l0).dataCenter;
        boolean z = false;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("cmd_end_live", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        AudienceKtvComponentStrategy audienceKtvComponentStrategy = (AudienceKtvComponentStrategy) aLambdaS488S0200000_15.l1;
        if (audienceKtvComponentStrategy.f6726t && !zBooleanValue) {
            audienceKtvComponentStrategy.LJIIJJI(Integer.valueOf(c312290C5w.LIZ), Integer.valueOf(c312290C5w.LIZIZ));
            ((AudienceKtvComponentStrategy) aLambdaS488S0200000_15.l1).p = Integer.valueOf(c312290C5w.LIZ);
            ((AudienceKtvComponentStrategy) aLambdaS488S0200000_15.l1).q = Integer.valueOf(c312290C5w.LIZIZ);
            AudienceKtvComponentStrategy audienceKtvComponentStrategy2 = (AudienceKtvComponentStrategy) aLambdaS488S0200000_15.l1;
            Integer num2 = audienceKtvComponentStrategy2.p;
            if (num2 != null && num2.intValue() == 8 && (num = ((AudienceKtvComponentStrategy) aLambdaS488S0200000_15.l1).q) != null && num.intValue() == 7 && ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
                z = true;
            }
            audienceKtvComponentStrategy2.r = z;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        CurrentRatioImpl currentRatioImpl;
        C0QC8 c0qc8 = ((VideoAudioEffectCoreManager) aLambdaS488S0200000_15.l1).j;
        if (c0qc8 != null) {
            c0qc8.LJ(((StartLiveViewModel) aLambdaS488S0200000_15.l0).gm1().getValue().intValue(), ((StartLiveViewModel) aLambdaS488S0200000_15.l0).im1().getValue().intValue(), ((StartLiveViewModel) aLambdaS488S0200000_15.l0).rl1().getValue());
        }
        VideoAudioEffectCoreManager videoAudioEffectCoreManager = (VideoAudioEffectCoreManager) aLambdaS488S0200000_15.l1;
        C062K value = videoAudioEffectCoreManager.a.e.LJ().jl1().getValue();
        if (value.LIZJ != 1.0f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("change landscape ,update zoom:");
            sb.append(value.LIZJ);
            ALogger.i("NewStartLiveFragmentTag", StringBuilderCache.release(sb));
            InterfaceC639670OwE interfaceC639670OwE = videoAudioEffectCoreManager.g;
            if (interfaceC639670OwE != null) {
                interfaceC639670OwE.startZoom(value.LIZJ);
            }
        }
        Object objLIZIZ = C1566205xx.LIZ.LIZIZ(ICurrentRatioService.class);
        if ((objLIZIZ instanceof CurrentRatioImpl) && (currentRatioImpl = (CurrentRatioImpl) objLIZIZ) != null) {
            currentRatioImpl.a = ((StartLiveViewModel) aLambdaS488S0200000_15.l0).rl1().getValue();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("landScapeRatio update value is ");
        sb2.append(((StartLiveViewModel) aLambdaS488S0200000_15.l0).rl1().getValue());
        ALogger.i("anchor_resolution", StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        View viewG;
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LayoutParamExtensionsKt.LJIILJJIL(UIUtils.getStatusBarHeight(it.getContext()), it);
        if (FoldScreenUtils.LJFF() || PadConfigUtils.LIZJ()) {
            LayoutParamExtensionsKt.LJIILJJIL(0, it);
            LayoutParamExtensionsKt.LJIIJJI(it, 0);
            InterfaceC639670OwE interfaceC639670OwE = ((VideoAudioEffectCoreManager) aLambdaS488S0200000_15.l1).f;
            if (interfaceC639670OwE != null && (viewG = interfaceC639670OwE.G()) != null) {
                LayoutParamExtensionsKt.LJIILL(it, viewG.getWidth());
            }
        }
        InterfaceC639050OvE interfaceC639050OvE = (InterfaceC639050OvE) aLambdaS488S0200000_15.l0;
        if (interfaceC639050OvE != null) {
            interfaceC639050OvE.LJFF(it);
        }
        if (C0QCQ.LIZ.getValue().booleanValue()) {
            StartLiveScene startLiveScene = ((VideoAudioEffectCoreManager) aLambdaS488S0200000_15.l1).a;
            if (startLiveScene.k == null) {
                startLiveScene.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(startLiveScene.c.getContext()), R.layout.__res_0x7f0d42cd, (ViewGroup) startLiveScene.findViewById(R.id.yyx), false);
            }
            View view = startLiveScene.k;
            if (view != null && view.getParent() == null) {
                it.addView(view);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        float f;
        C291400BNn c291400BNn = (C291400BNn) obj;
        if (c291400BNn != null) {
            if (Intrinsics.areEqual((Boolean) aLambdaS488S0200000_15.l0, Boolean.TRUE)) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            c291400BNn.LJ = f;
        }
        if (((TuningButtonListView) aLambdaS488S0200000_15.l1).c.LJJJI()) {
            if (((TuningButtonListView) aLambdaS488S0200000_15.l1).c.LJIIJJI(false)) {
                ((TuningButtonListView) aLambdaS488S0200000_15.l1).c.LJJI(false);
                if (c291400BNn != null) {
                    c291400BNn.LIZJ = false;
                }
            }
        } else if (Intrinsics.areEqual((Boolean) aLambdaS488S0200000_15.l0, Boolean.TRUE)) {
            if (((TuningButtonListView) aLambdaS488S0200000_15.l1).c.LJIIJJI(false)) {
                InterfaceC650530PWu interfaceC650530PWu = ((TuningButtonListView) aLambdaS488S0200000_15.l1).c;
                interfaceC650530PWu.LJJI(interfaceC650530PWu.LJI());
                if (c291400BNn != null) {
                    c291400BNn.LIZJ = ((TuningButtonListView) aLambdaS488S0200000_15.l1).c.LJI();
                }
            }
        } else if (((TuningButtonListView) aLambdaS488S0200000_15.l1).c.LJIIJJI(false)) {
            ((TuningButtonListView) aLambdaS488S0200000_15.l1).c.LJJI(false);
            if (c291400BNn != null) {
                c291400BNn.LIZJ = false;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) throws Throwable {
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        String defaultItemName = ((GetTuningInfoResponse) response.LIZJ).getDefaultItemName();
        if (defaultItemName != null) {
            ((TuningEffectAbility) aLambdaS488S0200000_15.l1).LJIIIIZZ(defaultItemName);
        }
        final List<TuningEffectItem> tuningEffectList = ((GetTuningInfoResponse) response.LIZJ).getTuningEffectList();
        if (tuningEffectList != null) {
            TuningEffectAbility tuningEffectAbility = (TuningEffectAbility) aLambdaS488S0200000_15.l1;
            tuningEffectAbility.getClass();
            TuningEffectAbility.LJFF(tuningEffectList);
            if (tuningEffectList.size() == ((CopyOnWriteArrayList) tuningEffectAbility.LIZ).size()) {
                int size = tuningEffectList.size();
                for (int i = 0; i < size; i++) {
                    if (!Intrinsics.areEqual(tuningEffectList.get(i), ((CopyOnWriteArrayList) tuningEffectAbility.LIZ).get(i))) {
                        ((CopyOnWriteArrayList) tuningEffectAbility.LIZ).clear();
                        ((CopyOnWriteArrayList) tuningEffectAbility.LIZ).addAll(tuningEffectList);
                        Single.create(new SingleOnSubscribe() { // from class: X.077A
                            @Override // io.reactivex.SingleOnSubscribe
                            public final void subscribe(SingleEmitter<Object> it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                Gson gson = new Gson();
                                ArrayList arrayList = new ArrayList(tuningEffectList.size());
                                Iterator<T> it2 = tuningEffectList.iterator();
                                while (it2.hasNext()) {
                                    arrayList.add(GsonProtectorUtils.toJson(gson, it2.next()));
                                }
                                PluginProperty<List<String>> pluginProperty = C0C07.LJIILJJIL;
                                pluginProperty.getClass();
                                C289910BHu.LJ(pluginProperty, arrayList);
                            }
                        }).subscribeOn(Schedulers.io()).subscribe(new LiveEmptyObserver());
                        break;
                    }
                }
            } else {
                ((CopyOnWriteArrayList) tuningEffectAbility.LIZ).clear();
                ((CopyOnWriteArrayList) tuningEffectAbility.LIZ).addAll(tuningEffectList);
                Single.create(new SingleOnSubscribe() { // from class: X.077A
                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(SingleEmitter<Object> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        Gson gson = new Gson();
                        ArrayList arrayList = new ArrayList(tuningEffectList.size());
                        Iterator<T> it2 = tuningEffectList.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(GsonProtectorUtils.toJson(gson, it2.next()));
                        }
                        PluginProperty<List<String>> pluginProperty = C0C07.LJIILJJIL;
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, arrayList);
                    }
                }).subscribeOn(Schedulers.io()).subscribe(new LiveEmptyObserver());
                break;
            }
        }
        C0PRB c0prb = (C0PRB) aLambdaS488S0200000_15.l0;
        if (c0prb != null) {
            c0prb.Z70(((TuningEffectAbility) aLambdaS488S0200000_15.l1).LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        RequestSongMicSeatView.ShowStartSingTask showStartSingTask = (RequestSongMicSeatView.ShowStartSingTask) aLambdaS488S0200000_15.l0;
        if (showStartSingTask.LIZJ && Intrinsics.areEqual(showStartSingTask.LIZLLL, ((RequestSongMicSeatView) aLambdaS488S0200000_15.l1).getCurrentUserId())) {
            RequestSongMicSeatView.ShowStartSingTask showStartSingTask2 = (RequestSongMicSeatView.ShowStartSingTask) aLambdaS488S0200000_15.l0;
            C0QB9 c0qb9 = showStartSingTask2.LIZIZ;
            if (c0qb9 != null) {
                c0qb9.LIZIZ(showStartSingTask2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ShowStartSingTask.End2.");
            sb.append(((RequestSongMicSeatView) aLambdaS488S0200000_15.l1).getMCurPositionInfo());
            sb.append(",state:");
            sb.append(((RequestSongMicSeatView) aLambdaS488S0200000_15.l1).getMicState());
            C0Q5Y.LIZLLL(StringBuilderCache.release(sb));
            RequestSongMicSeatView requestSongMicSeatView = (RequestSongMicSeatView) aLambdaS488S0200000_15.l1;
            C0QBD c0qbdLIZ = requestSongMicSeatView.LIZ(requestSongMicSeatView);
            RequestSongMicSeatView requestSongMicSeatView2 = (RequestSongMicSeatView) aLambdaS488S0200000_15.l1;
            c0qbdLIZ.LIZIZ(new RequestSongMicSeatView.ShowScoreTask(requestSongMicSeatView2, requestSongMicSeatView2.getCurrentUserId(), (RequestSongMicSeatView) aLambdaS488S0200000_15.l1), 0L, false);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ShowStartSingTask.Preempted.");
            sb2.append(((RequestSongMicSeatView) aLambdaS488S0200000_15.l1).getMCurPositionInfo());
            sb2.append(",state:");
            sb2.append(((RequestSongMicSeatView) aLambdaS488S0200000_15.l1).getMicState());
            C0Q5Y.LIZLLL(StringBuilderCache.release(sb2));
            if (((RequestSongMicSeatView) aLambdaS488S0200000_15.l1).getMicState() == RequestSongGoldMicrophoneState.NOSING) {
                RequestSongMicSeatView requestSongMicSeatView3 = (RequestSongMicSeatView) aLambdaS488S0200000_15.l1;
                requestSongMicSeatView3.LIZ(requestSongMicSeatView3).LIZIZ(new C670300QAv((RequestSongMicSeatView) aLambdaS488S0200000_15.l1), 0L, false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        RequestSongMicSeatView.UpdateScoreTask updateScoreTask = (RequestSongMicSeatView.UpdateScoreTask) aLambdaS488S0200000_15.l0;
        if (!updateScoreTask.LIZJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UpdateScoreTask.Preempted.");
            sb.append(((RequestSongMicSeatView) aLambdaS488S0200000_15.l1).getMCurPositionInfo());
            sb.append(",state:");
            sb.append(((RequestSongMicSeatView) aLambdaS488S0200000_15.l1).getMicState());
            C0Q5Y.LIZLLL(StringBuilderCache.release(sb));
            if (((RequestSongMicSeatView) aLambdaS488S0200000_15.l1).getMicState() == RequestSongGoldMicrophoneState.NOSING) {
                RequestSongMicSeatView requestSongMicSeatView = (RequestSongMicSeatView) aLambdaS488S0200000_15.l1;
                requestSongMicSeatView.LIZ(requestSongMicSeatView).LIZIZ(new C670300QAv((RequestSongMicSeatView) aLambdaS488S0200000_15.l1), 0L, false);
            }
        } else {
            C0QB9 c0qb9 = updateScoreTask.LIZIZ;
            if (c0qb9 != null) {
                c0qb9.LIZIZ(updateScoreTask);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("UpdateScoreTask.End2.");
            sb2.append(((RequestSongMicSeatView) aLambdaS488S0200000_15.l1).getMCurPositionInfo());
            sb2.append(",state:");
            sb2.append(((RequestSongMicSeatView) aLambdaS488S0200000_15.l1).getMicState());
            C0Q5Y.LIZLLL(StringBuilderCache.release(sb2));
            if (!((RequestSongMicSeatView) aLambdaS488S0200000_15.l1).LIZJ()) {
                RequestSongMicSeatView requestSongMicSeatView2 = (RequestSongMicSeatView) aLambdaS488S0200000_15.l1;
                C0QBD c0qbdLIZ = requestSongMicSeatView2.LIZ(requestSongMicSeatView2);
                RequestSongMicSeatView requestSongMicSeatView3 = (RequestSongMicSeatView) aLambdaS488S0200000_15.l1;
                c0qbdLIZ.LIZIZ(new RequestSongMicSeatView.ShowSingLabelTask(requestSongMicSeatView3, requestSongMicSeatView3.getCurrentUserId(), (RequestSongMicSeatView) aLambdaS488S0200000_15.l1), 0L, false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        int asInt;
        String asString;
        C0CBI c0cbiLJLJLJ;
        Client client;
        C0PDH doAsync = (C0PDH) obj;
        Intrinsics.checkNotNullParameter(doAsync, "$this$doAsync");
        try {
            JsonElement jsonElement = ((JsonObject) aLambdaS488S0200000_15.l1).get("streamIndex");
            boolean z = false;
            if (jsonElement != null) {
                asInt = jsonElement.getAsInt();
            } else {
                asInt = 0;
            }
            JsonElement jsonElement2 = ((JsonObject) aLambdaS488S0200000_15.l1).get("chorusConfigJson");
            if (jsonElement2 == null || (asString = jsonElement2.getAsString()) == null) {
                asString = "";
            }
            if (asString.length() > 0) {
                z = true;
            }
            Object objFromJson = null;
            if (z) {
                objFromJson = C0E5W.LIZJ.fromJson(asString, new TypeToken<C643410P5k>() { // from class: X.0P5l
                }.getType());
            }
            AudioEncodeConfig audioEncodeConfig = new AudioEncodeConfig();
            if (objFromJson != null) {
                audioEncodeConfig.encMode = ((C643410P5k) objFromJson).LIZLLL();
                audioEncodeConfig.useDtx = ((C643410P5k) objFromJson).LJI();
                audioEncodeConfig.codecType = ((C643410P5k) objFromJson).LIZ();
                audioEncodeConfig.useInbandfec = ((C643410P5k) objFromJson).LJII();
                audioEncodeConfig.packetSize = ((C643410P5k) objFromJson).LJ();
                audioEncodeConfig.encBitrate = ((C643410P5k) objFromJson).LIZIZ();
                audioEncodeConfig.channelNum = ((C643410P5k) objFromJson).LIZJ();
            }
            ALogger.i("HybLinkManager-MediaChangeRoute", "handleSetAudioEncodeConfig, config=" + audioEncodeConfig + ", index=" + asInt + ", jsonStr=" + asString);
            C0C8G c0c8g = (C0C8G) aLambdaS488S0200000_15.l0;
            if (c0c8g != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null) {
                client.LJJLJ(StreamIndex.STREAM_INDEX_MAIN, audioEncodeConfig);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.man.dy.upd.MultiLinkHybLinkMediaChangeRoute$handleSetAudioEncodeConfig$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("HybLinkManager-MediaChangeRoute", "routeMediaChangeCall handleSetAudioEncodeConfig exception=" + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        boolean z;
        float f;
        C291400BNn c291400BNn = (C291400BNn) obj;
        if (c291400BNn != null) {
            if (Intrinsics.areEqual((Boolean) aLambdaS488S0200000_15.l0, Boolean.TRUE)) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            c291400BNn.LJ = f;
        }
        boolean z2 = false;
        if (Intrinsics.areEqual((Boolean) aLambdaS488S0200000_15.l0, Boolean.TRUE)) {
            InterfaceC650530PWu interfaceC650530PWuLJFF = ((SoloKtvTuningButtonOuterCallback) aLambdaS488S0200000_15.l1).LJFF();
            if (interfaceC650530PWuLJFF != null && interfaceC650530PWuLJFF.LJIIJJI(false)) {
                InterfaceC650530PWu interfaceC650530PWuLJFF2 = ((SoloKtvTuningButtonOuterCallback) aLambdaS488S0200000_15.l1).LJFF();
                if (interfaceC650530PWuLJFF2 != null) {
                    InterfaceC650530PWu interfaceC650530PWuLJFF3 = ((SoloKtvTuningButtonOuterCallback) aLambdaS488S0200000_15.l1).LJFF();
                    if (interfaceC650530PWuLJFF3 != null && interfaceC650530PWuLJFF3.LJI()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    interfaceC650530PWuLJFF2.LJJI(z);
                }
                if (c291400BNn != null) {
                    InterfaceC650530PWu interfaceC650530PWuLJFF4 = ((SoloKtvTuningButtonOuterCallback) aLambdaS488S0200000_15.l1).LJFF();
                    if (interfaceC650530PWuLJFF4 != null && interfaceC650530PWuLJFF4.LJI()) {
                        z2 = true;
                    }
                    c291400BNn.LIZJ = z2;
                }
            }
        } else {
            InterfaceC650530PWu interfaceC650530PWuLJFF5 = ((SoloKtvTuningButtonOuterCallback) aLambdaS488S0200000_15.l1).LJFF();
            if (interfaceC650530PWuLJFF5 != null && interfaceC650530PWuLJFF5.LJIIJJI(false)) {
                InterfaceC650530PWu interfaceC650530PWuLJFF6 = ((SoloKtvTuningButtonOuterCallback) aLambdaS488S0200000_15.l1).LJFF();
                if (interfaceC650530PWuLJFF6 != null) {
                    interfaceC650530PWuLJFF6.LJJI(false);
                }
                if (c291400BNn != null) {
                    c291400BNn.LIZJ = false;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        InterfaceC655010Pfs value;
        InterfaceC1702406ep<InterfaceC655010Pfs> interfaceC1702406epZk1;
        InterfaceC1702406ep<InterfaceC655010Pfs> interfaceC1702406epZk12;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C655070Pfy.LIZ(-1, ((MusicPanel) aLambdaS488S0200000_15.l0).getMusic().LJIILIIL());
        int iLIZ = C1428350nAE.LIZ(it);
        InterfaceC655010Pfs value2 = null;
        if (iLIZ == 4016005) {
            C0PRG.LIZIZ.LIZLLL((MusicPanel) aLambdaS488S0200000_15.l0, "check_followed_permission_failed", null);
        } else {
            C0PRG.LIZIZ.LIZLLL((MusicPanel) aLambdaS488S0200000_15.l0, "choose_api_fail", MapsKt__MapsKt.hashMapOf(TuplesKt.to("err_code", String.valueOf(iLIZ))));
        }
        MusicPanel musicPanel = ((AddMusicControlNode) aLambdaS488S0200000_15.l1).LIZ;
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        JSONObject jSONObject = new JSONObject();
        C0PQD.LIZIZ(musicPanel, jSONObject);
        Pair pairLJJII = C0CKT.LJJII(it, jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.AddSongChain, "addSong", ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), jSONObject, 64);
        ((AddMusicControlNode) aLambdaS488S0200000_15.l1).LJI((MusicPanel) aLambdaS488S0200000_15.l0);
        KtvComponentOrderSongDataContext.f.getClass();
        KtvComponentOrderSongDataContext ktvComponentOrderSongDataContextLIZLLL = KtvComponentOrderSongDataContext.Companion.LIZLLL();
        if (ktvComponentOrderSongDataContextLIZLLL != null && (interfaceC1702406epZk12 = ktvComponentOrderSongDataContextLIZLLL.Zk1()) != null) {
            value = interfaceC1702406epZk12.getValue();
        } else {
            value = null;
        }
        KtvModeOrderSongDataContext.f.getClass();
        KtvModeOrderSongDataContext ktvModeOrderSongDataContextLIZLLL = KtvModeOrderSongDataContext.Companion.LIZLLL();
        if (ktvModeOrderSongDataContextLIZLLL != null && (interfaceC1702406epZk1 = ktvModeOrderSongDataContextLIZLLL.Zk1()) != null) {
            value2 = interfaceC1702406epZk1.getValue();
        }
        if (value != null) {
            value.Qz(it, iLIZ, RTChorusOperateType.ORDER_SONG, ((AddMusicControlNode) aLambdaS488S0200000_15.l1).LIZ, null, null);
        } else if (value2 != null) {
            value2.Qz(it, iLIZ, RTChorusOperateType.ORDER_SONG, ((AddMusicControlNode) aLambdaS488S0200000_15.l1).LIZ, null, null);
        } else {
            ExceptionUtils.handleException(C1621630sBy.LJI(), it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        InterfaceC639050OvE it = (InterfaceC639050OvE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ALogger.e("LiveBroadcastFunctionBridge", "liveStreamController onSurfaceViewReady2");
        BroadcastRoomMediaCorePath broadcastRoomMediaCorePath = (BroadcastRoomMediaCorePath) aLambdaS488S0200000_15.l1;
        if ((!broadcastRoomMediaCorePath.d && !Intrinsics.areEqual(((C0QJO) broadcastRoomMediaCorePath.a.LIZJ()).LJII, Boolean.TRUE)) || (Intrinsics.areEqual(((C0QJO) ((BroadcastRoomMediaCorePath) aLambdaS488S0200000_15.l1).a.LIZJ()).LIZJ, Boolean.TRUE) && C1559805wv.LIZ.getValue().booleanValue())) {
            ((SurfaceView) aLambdaS488S0200000_15.l0).getHolder().setFormat(-2);
        }
        it.LIZJ((SurfaceView) aLambdaS488S0200000_15.l0);
        it.startCapture();
        ArrayList<C0QJP> arrayList = ((BroadcastRoomMediaCorePath) aLambdaS488S0200000_15.l1).g;
        SurfaceView surfaceView = (SurfaceView) aLambdaS488S0200000_15.l0;
        Iterator<C0QJP> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            it2.next().LIZIZ(surfaceView);
        }
        ArrayList<C0QJP> arrayList2 = ((BroadcastRoomMediaCorePath) aLambdaS488S0200000_15.l1).h;
        SurfaceView surfaceView2 = (SurfaceView) aLambdaS488S0200000_15.l0;
        Iterator<C0QJP> it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            it3.next().LIZIZ(surfaceView2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        if (Math.abs(jLongValue - ((KtvMvLyricPresenter) aLambdaS488S0200000_15.l1).i) > ((KtvMvLyricPresenter) aLambdaS488S0200000_15.l1).l) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPlayTimeChange: playTime = ");
            sb.append(jLongValue);
            sb.append(", lastPlayTime = ");
            sb.append(((KtvMvLyricPresenter) aLambdaS488S0200000_15.l1).i);
            sb.append(", ");
            sb.append(jLongValue - ((KtvMvLyricPresenter) aLambdaS488S0200000_15.l1).i);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C269880Ab9.LIZIZ());
            sb2.append("-lyric-");
            sb2.append("KtvMvLyricPresenter");
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(", invoke class :");
            sb3.append(KtvListenerLyricTimer.class.getSimpleName());
            ALogger.i(strRelease2, StringBuilderCache.release(sb3));
            ((KtvMvLyricPresenter) aLambdaS488S0200000_15.l1).a.resetCurrMusicProcess();
        }
        KtvMvLyricPresenter ktvMvLyricPresenter = (KtvMvLyricPresenter) aLambdaS488S0200000_15.l1;
        ktvMvLyricPresenter.i = jLongValue;
        ktvMvLyricPresenter.a.renderLyricsByPlayTime(jLongValue);
        C0PYN c0pyn = ((KtvMvLyricPresenter) aLambdaS488S0200000_15.l1).p;
        if (c0pyn != null) {
            c0pyn.LIZ(jLongValue);
        }
        Function1<? super Long, Unit> function1 = ((KtvMvLyricPresenter) aLambdaS488S0200000_15.l1).c;
        if (function1 != null) {
            function1.invoke(Long.valueOf(jLongValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        LiveCore liveCore;
        IInputVideoStream originInputVideoStream;
        LiveCore.Builder builder;
        InterfaceC639050OvE it = (InterfaceC639050OvE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC639450Ovs liveStream = it.getLiveStream();
        Room roomLIZ = ((C0PH9) aLambdaS488S0200000_15.l0).LIZ();
        if ((roomLIZ instanceof Room) && roomLIZ != null) {
            OnRoomBindInternalListener onRoomBindInternalListener = (OnRoomBindInternalListener) aLambdaS488S0200000_15.l1;
            if (liveStream != null) {
                if (DouPlusUtil.LJIIIZ(roomLIZ, onRoomBindInternalListener.a)) {
                    liveStream.q0();
                }
                LiveCore liveCore2 = liveStream.getLiveCore();
                if (liveCore2 != null && (builder = liveCore2.getBuilder()) != null) {
                    String idStr = roomLIZ.getIdStr();
                    if (idStr == null) {
                        idStr = "";
                    }
                    builder.setLiveAuthString(AuthUtils.LIZ(idStr));
                }
                if (HEART_BEAT_ENABLE.INSTANCE.getValue().booleanValue()) {
                    Long value = HEART_BEAT_RATE.INSTANCE.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    RxUtilKt.LIZIZ(C1631590sS2.LIZLLL(value.longValue(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS253S0300000_30(roomLIZ, onRoomBindInternalListener, liveStream, 5), 10), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(21), 10)), onRoomBindInternalListener.d);
                }
            }
            if (LIVE_PUSH_STREAM_SIZE_OPT.INSTANCE.getValue().booleanValue() && onRoomBindInternalListener.b == LiveMode.VIDEO && (((roomSpecificSceneTypeInfo = roomLIZ.sceneTypeInfo) == null || roomSpecificSceneTypeInfo.isLandscapeVerticalRoom() != 1) && liveStream != null && (liveCore = liveStream.getLiveCore()) != null && (originInputVideoStream = liveCore.getOriginInputVideoStream()) != null)) {
                VideoMixer.VideoMixerDescription videoMixerDescriptionFILL = VideoMixer.VideoMixerDescription.FILL();
                videoMixerDescriptionFILL.setMode(2);
                originInputVideoStream.setMixerDescription(videoMixerDescriptionFILL);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        float f;
        C291400BNn c291400BNn = (C291400BNn) obj;
        if (c291400BNn != null) {
            if (Intrinsics.areEqual((Boolean) aLambdaS488S0200000_15.l0, Boolean.TRUE)) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            c291400BNn.LJ = f;
        }
        if (((KSongTuningButtonOuterCallback) aLambdaS488S0200000_15.l1).LIZ.LJJJI()) {
            if (((KSongTuningButtonOuterCallback) aLambdaS488S0200000_15.l1).LIZ.LJIIJJI(false)) {
                ((KSongTuningButtonOuterCallback) aLambdaS488S0200000_15.l1).LIZ.LJJI(false);
                if (c291400BNn != null) {
                    c291400BNn.LIZJ = false;
                }
            }
        } else if (Intrinsics.areEqual((Boolean) aLambdaS488S0200000_15.l0, Boolean.TRUE)) {
            if (((KSongTuningButtonOuterCallback) aLambdaS488S0200000_15.l1).LIZ.LJIIJJI(false)) {
                InterfaceC650530PWu interfaceC650530PWu = ((KSongTuningButtonOuterCallback) aLambdaS488S0200000_15.l1).LIZ;
                interfaceC650530PWu.LJJI(interfaceC650530PWu.LJI());
                if (c291400BNn != null) {
                    c291400BNn.LIZJ = ((KSongTuningButtonOuterCallback) aLambdaS488S0200000_15.l1).LIZ.LJI();
                }
            }
        } else if (((KSongTuningButtonOuterCallback) aLambdaS488S0200000_15.l1).LIZ.LJIIJJI(false)) {
            ((KSongTuningButtonOuterCallback) aLambdaS488S0200000_15.l1).LIZ.LJJI(false);
            if (c291400BNn != null) {
                c291400BNn.LIZJ = false;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        boolean z;
        float f;
        C291400BNn c291400BNn = (C291400BNn) obj;
        if (c291400BNn != null) {
            if (Intrinsics.areEqual((Boolean) aLambdaS488S0200000_15.l0, Boolean.TRUE)) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            c291400BNn.LJ = f;
        }
        InterfaceC650530PWu interfaceC650530PWuLJ = ((KSongViceSingerTuningButtonOuterCallback) aLambdaS488S0200000_15.l1).LJ();
        boolean z2 = false;
        if (interfaceC650530PWuLJ != null && interfaceC650530PWuLJ.LJJJI()) {
            InterfaceC650530PWu interfaceC650530PWuLJ2 = ((KSongViceSingerTuningButtonOuterCallback) aLambdaS488S0200000_15.l1).LJ();
            if (interfaceC650530PWuLJ2 != null && interfaceC650530PWuLJ2.LJIIJJI(false)) {
                InterfaceC650530PWu interfaceC650530PWuLJ3 = ((KSongViceSingerTuningButtonOuterCallback) aLambdaS488S0200000_15.l1).LJ();
                if (interfaceC650530PWuLJ3 != null) {
                    interfaceC650530PWuLJ3.LJJI(false);
                }
                if (c291400BNn != null) {
                    c291400BNn.LIZJ = false;
                }
            }
        } else if (Intrinsics.areEqual((Boolean) aLambdaS488S0200000_15.l0, Boolean.TRUE)) {
            InterfaceC650530PWu interfaceC650530PWuLJ4 = ((KSongViceSingerTuningButtonOuterCallback) aLambdaS488S0200000_15.l1).LJ();
            if (interfaceC650530PWuLJ4 != null && interfaceC650530PWuLJ4.LJIIJJI(false)) {
                InterfaceC650530PWu interfaceC650530PWuLJ5 = ((KSongViceSingerTuningButtonOuterCallback) aLambdaS488S0200000_15.l1).LJ();
                if (interfaceC650530PWuLJ5 != null) {
                    InterfaceC650530PWu interfaceC650530PWuLJ6 = ((KSongViceSingerTuningButtonOuterCallback) aLambdaS488S0200000_15.l1).LJ();
                    if (interfaceC650530PWuLJ6 != null && interfaceC650530PWuLJ6.LJI()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    interfaceC650530PWuLJ5.LJJI(z);
                }
                if (c291400BNn != null) {
                    InterfaceC650530PWu interfaceC650530PWuLJ7 = ((KSongViceSingerTuningButtonOuterCallback) aLambdaS488S0200000_15.l1).LJ();
                    if (interfaceC650530PWuLJ7 != null && interfaceC650530PWuLJ7.LJI()) {
                        z2 = true;
                    }
                    c291400BNn.LIZJ = z2;
                }
            }
        } else {
            InterfaceC650530PWu interfaceC650530PWuLJ8 = ((KSongViceSingerTuningButtonOuterCallback) aLambdaS488S0200000_15.l1).LJ();
            if (interfaceC650530PWuLJ8 != null && interfaceC650530PWuLJ8.LJIIJJI(false)) {
                InterfaceC650530PWu interfaceC650530PWuLJ9 = ((KSongViceSingerTuningButtonOuterCallback) aLambdaS488S0200000_15.l1).LJ();
                if (interfaceC650530PWuLJ9 != null) {
                    interfaceC650530PWuLJ9.LJJI(false);
                }
                if (c291400BNn != null) {
                    c291400BNn.LIZJ = false;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) throws JSONException {
        boolean asBoolean;
        String strLJIILJJIL;
        C0PBJ c0pbjLIZIZ;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        KtvMusic ktvMusic = (KtvMusic) obj;
        JsonObject jsonObject = (JsonObject) aLambdaS488S0200000_15.l0;
        boolean asBoolean2 = false;
        if (jsonObject != null && (jsonElement2 = jsonObject.get("enable_mixer")) != null) {
            asBoolean = jsonElement2.getAsBoolean();
        } else {
            asBoolean = false;
        }
        JsonObject jsonObject2 = (JsonObject) aLambdaS488S0200000_15.l0;
        if (jsonObject2 != null && (jsonElement = jsonObject2.get("enable_ktv_accurate_progress")) != null) {
            asBoolean2 = jsonElement.getAsBoolean();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBGMMusic, music: ");
        sb.append(ktvMusic);
        sb.append(", enableMixer: ");
        sb.append(asBoolean);
        sb.append(", enableKtvAccurateProgress: ");
        sb.append(asBoolean2);
        C0PAM.LIZ("KtvJsbHandler", StringBuilderCache.release(sb));
        if (ktvMusic != null && (c0pbjLIZIZ = ((C0PBI) aLambdaS488S0200000_15.l1).LIZIZ()) != null) {
            c0pbjLIZIZ.LIZ(new C0PD3(ktvMusic, asBoolean, asBoolean2));
        }
        String strLJIJJ = null;
        if (ktvMusic != null) {
            strLJIILJJIL = ktvMusic.LJIILJJIL();
            strLJIJJ = ktvMusic.LJIJJ();
        } else {
            strLJIILJJIL = null;
        }
        String strLJJIFFI = ktvMusic.LJJIFFI();
        JSONObject jSONObject = new JSONObject();
        if (strLJIILJJIL != null) {
            jSONObject.put("music_id", strLJIILJJIL);
        }
        if (strLJIJJ != null) {
            jSONObject.put("music_name", strLJIJJ);
        }
        jSONObject.put("order_user_id", strLJJIFFI);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.JoinChorus, "CreateMusicPlayer", 0, null, jSONObject, 88);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        Dialog dialog;
        C941030aUE c941030aUE = (C941030aUE) obj;
        AnchorVideoResolutionManager anchorVideoResolutionManager = AnchorVideoResolutionManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recommend resolution info , recommend key : ");
        sb.append(((AnchorResolutionInfo) c941030aUE.data).getKey());
        sb.append(", sdkParams : ");
        sb.append(((AnchorResolutionInfo) c941030aUE.data).getSdkParams());
        String strRelease = StringBuilderCache.release(sb);
        anchorVideoResolutionManager.getClass();
        AnchorVideoResolutionManager.LJIIZILJ(strRelease);
        if (((AnchorResolutionInfo) c941030aUE.data).isDownGrade()) {
            Context context = (Context) aLambdaS488S0200000_15.l0;
            final String key = ((AnchorResolutionInfo) c941030aUE.data).getKey();
            final String sdkParams = ((AnchorResolutionInfo) c941030aUE.data).getSdkParams();
            AnchorVideoResolutionManager.LJIJJ("livesdk_anchor_definition_setting_button_show", null);
            final C0ACJ c0acjLJIIL = AnchorVideoResolutionManager.LJIIL(key);
            if (c0acjLJIIL == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tipChangeResolution failed : local no resolution for ");
                sb2.append(key);
                AnchorVideoResolutionManager.LJIIZILJ(StringBuilderCache.release(sb2));
            } else {
                WeakReference<Dialog> weakReference = AnchorVideoResolutionManager.LIZLLL;
                if (weakReference != null && (dialog = weakReference.get()) != null && dialog.isShowing()) {
                    dialog.dismiss();
                }
                if (C0PM2.LIZ.getValue().booleanValue()) {
                    IHostAction iHostAction = (IHostAction) ServiceManager.LJIIJ(IHostAction.class);
                    LiveCommonPushMessage liveCommonPushMessage = new LiveCommonPushMessage();
                    liveCommonPushMessage.setTitle(C1621630sBy.LJJIIJ(R.string.__res_0x7f1191c6, c0acjLJIIL.a));
                    liveCommonPushMessage.setButtonText(C1621630sBy.LJJIII(R.string.__res_0x7f1191d9));
                    iHostAction.showInnerPush(9, liveCommonPushMessage, new C0B8Z() { // from class: X.0PMA
                        @Override // X.C0B8Z
                        public final void LIZIZ() {
                        }

                        @Override // X.C0B8Z
                        public final void LIZ() {
                            AnchorVideoResolutionManager anchorVideoResolutionManager2 = AnchorVideoResolutionManager.LIZ;
                            String str = key;
                            anchorVideoResolutionManager2.getClass();
                            AnchorVideoResolutionManager.LJIJJ("livesdk_anchor_definition_setting", str);
                            AnchorVideoResolutionManager.LJIJJ("livesdk_anchor_definition_setting_button", key);
                            AnchorVideoResolutionManager.LJIL(key);
                            String str2 = sdkParams;
                            Intrinsics.checkNotNullParameter(str2, "<set-?>");
                            AnchorVideoResolutionManager.LJIIJ = str2;
                            AnchorVideoResolutionManager.LJIJJLI(AnchorVideoResolutionManager.LJII);
                            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f1191da, CollectionsKt___CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default((CharSequence) c0acjLJIIL.a, new String[]{" "}, false, 0, 6, (Object) null))));
                        }
                    });
                } else {
                    LiveDialog.Builder builder = new LiveDialog.Builder(context, 0);
                    C297850BfA c297850BfA = builder.LIZ;
                    c297850BfA.LIZ = 4;
                    c297850BfA.LJIIJ = false;
                    c297850BfA.LJIIJJI = false;
                    builder.LIZ.LIZLLL = C1621630sBy.LJJIIJ(R.string.__res_0x7f1191c5, c0acjLJIIL.a);
                    builder.LIZIZ(0, R.string.__res_0x7f1191d9, new DialogInterface.OnClickListener() { // from class: X.0PMB
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            AnchorVideoResolutionManager anchorVideoResolutionManager2 = AnchorVideoResolutionManager.LIZ;
                            String str = key;
                            anchorVideoResolutionManager2.getClass();
                            AnchorVideoResolutionManager.LJIJJ("livesdk_anchor_definition_setting", str);
                            AnchorVideoResolutionManager.LJIJJ("livesdk_anchor_definition_setting_button", key);
                            AnchorVideoResolutionManager.LJIL(key);
                            String str2 = sdkParams;
                            Intrinsics.checkNotNullParameter(str2, "<set-?>");
                            AnchorVideoResolutionManager.LJIIJ = str2;
                            AnchorVideoResolutionManager.LJIJJLI(AnchorVideoResolutionManager.LJII);
                            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f1191da, CollectionsKt___CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default((CharSequence) c0acjLJIIL.a, new String[]{" "}, false, 0, 6, (Object) null))));
                            dialogInterface.dismiss();
                        }
                    });
                    builder.LIZIZ(1, R.string.__res_0x7f1191d8, new DialogInterface.OnClickListener() { // from class: X.0PMC
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            dialogInterface.dismiss();
                        }
                    });
                    AnchorVideoResolutionManager.LIZLLL = new WeakReference<>(builder.LJII());
                }
            }
        } else {
            AnchorVideoResolutionManager.LJIIZILJ("no need change resolution");
        }
        String str = AnchorVideoResolutionManager.LJII;
        String str2 = c941030aUE.logId;
        Boolean boolValueOf = Boolean.valueOf(((AnchorResolutionInfo) c941030aUE.data).isDownGrade());
        String key2 = ((AnchorResolutionInfo) c941030aUE.data).getKey();
        String sdkParams2 = ((AnchorResolutionInfo) c941030aUE.data).getSdkParams();
        String idStr = ((Room) aLambdaS488S0200000_15.l1).getIdStr();
        if (idStr == null) {
            idStr = "";
        }
        C638780Oun.LIZIZ(boolValueOf, "recommend_resolution", str, str2, key2, sdkParams2, idStr);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        C941030aUE c941030aUE = (C941030aUE) obj;
        AnchorVideoResolutionManager anchorVideoResolutionManager = AnchorVideoResolutionManager.LIZ;
        String key = ((AnchorResolutionInfo) c941030aUE.data).getKey();
        anchorVideoResolutionManager.getClass();
        C0ACJ c0acjLJIIL = AnchorVideoResolutionManager.LJIIL(key);
        String key2 = ((AnchorResolutionInfo) c941030aUE.data).getKey();
        if (c0acjLJIIL == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changeResolutionBySelectedResolutionButton failed : local no resolution for ");
            sb.append(key2);
            AnchorVideoResolutionManager.LJIIZILJ(StringBuilderCache.release(sb));
        } else if (Intrinsics.areEqual(((AnchorResolutionInfo) c941030aUE.data).getKey(), AnchorVideoResolutionManager.LJII)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("changeResolutionBySelectedResolutionButton failed : cannot change to same resolution -> ");
            sb2.append(key2);
            AnchorVideoResolutionManager.LJIIZILJ(StringBuilderCache.release(sb2));
        } else {
            if (!Intrinsics.areEqual(((IMiddlewareAnchorVideoResolutionManager) C1566205xx.LIZ.LIZIZ(IMiddlewareAnchorVideoResolutionManager.class)).LLILII().getValue(), ((C0ACJ) aLambdaS488S0200000_15.l0).a)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("已切换到");
                sb3.append((String) CollectionsKt___CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default((CharSequence) ((C0ACJ) aLambdaS488S0200000_15.l0).a, new String[]{" "}, false, 0, 6, (Object) null)));
                ToastUtil.centerToast(StringBuilderCache.release(sb3));
            }
            String sdkParams = ((AnchorResolutionInfo) c941030aUE.data).getSdkParams();
            Intrinsics.checkNotNullParameter(sdkParams, "<set-?>");
            AnchorVideoResolutionManager.LJIIJ = sdkParams;
            AnchorVideoResolutionManager.LJIL(key2);
            AnchorVideoResolutionManager.LJIJJLI(AnchorVideoResolutionManager.LJII);
            String str = AnchorVideoResolutionManager.LJII;
            String str2 = c941030aUE.logId;
            Boolean boolValueOf = Boolean.valueOf(((AnchorResolutionInfo) c941030aUE.data).isDownGrade());
            String key3 = ((AnchorResolutionInfo) c941030aUE.data).getKey();
            String sdkParams2 = ((AnchorResolutionInfo) c941030aUE.data).getSdkParams();
            String idStr = ((Room) aLambdaS488S0200000_15.l1).getIdStr();
            if (idStr == null) {
                idStr = "";
            }
            C638780Oun.LIZIZ(boolValueOf, "change_resolution", str, str2, key3, sdkParams2, idStr);
            AnchorVideoResolutionManager.LJIJ((Room) aLambdaS488S0200000_15.l1, "anchor_change");
            RxBus.LIZJ().LIZ(new Object() { // from class: X.0OuX
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS488S0200000_15 aLambdaS488S0200000_15, Object obj) {
        RequestSongMicSeatView.ShowScoreTask showScoreTask = (RequestSongMicSeatView.ShowScoreTask) aLambdaS488S0200000_15.l0;
        if ((!showScoreTask.LIZJ || !Intrinsics.areEqual(showScoreTask.LIZLLL, ((RequestSongMicSeatView) aLambdaS488S0200000_15.l1).getCurrentUserId())) && ((RequestSongMicSeatView) aLambdaS488S0200000_15.l1).getSingState() == RequestSongSingState.STATE_NOSING.getValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ShowScoreTask.Preempted2.");
            sb.append(((RequestSongMicSeatView) aLambdaS488S0200000_15.l1).getMCurPositionInfo());
            sb.append(",state:");
            sb.append(((RequestSongMicSeatView) aLambdaS488S0200000_15.l1).getMicState());
            sb.append(",token:");
            sb.append(((RequestSongMicSeatView.ShowScoreTask) aLambdaS488S0200000_15.l0).LIZ);
            C0Q5Y.LIZLLL(StringBuilderCache.release(sb));
            if (((RequestSongMicSeatView) aLambdaS488S0200000_15.l1).getMicState() == RequestSongGoldMicrophoneState.NOSING) {
                RequestSongMicSeatView requestSongMicSeatView = (RequestSongMicSeatView) aLambdaS488S0200000_15.l1;
                requestSongMicSeatView.LIZ(requestSongMicSeatView).LIZIZ(new C670300QAv((RequestSongMicSeatView) aLambdaS488S0200000_15.l1), 0L, false);
            }
            RequestSongMicSeatView.ShowScoreTask showScoreTask2 = (RequestSongMicSeatView.ShowScoreTask) aLambdaS488S0200000_15.l0;
            if (showScoreTask2.LIZJ) {
                C0QB9 c0qb9 = showScoreTask2.LIZIZ;
                if (c0qb9 != null) {
                    c0qb9.LIZIZ(showScoreTask2);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ShowScoreTask.End2.");
                sb2.append(((RequestSongMicSeatView) aLambdaS488S0200000_15.l1).getMCurPositionInfo());
                sb2.append(",state:");
                sb2.append(((RequestSongMicSeatView) aLambdaS488S0200000_15.l1).getMicState());
                sb2.append(",token:");
                sb2.append(((RequestSongMicSeatView.ShowScoreTask) aLambdaS488S0200000_15.l0).LIZ);
                C0Q5Y.LIZLLL(StringBuilderCache.release(sb2));
            }
        } else {
            RequestSongMicSeatView.ShowScoreTask showScoreTask3 = (RequestSongMicSeatView.ShowScoreTask) aLambdaS488S0200000_15.l0;
            C0QB9 c0qb92 = showScoreTask3.LIZIZ;
            if (c0qb92 != null) {
                c0qb92.LIZIZ(showScoreTask3);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ShowScoreTask.End3.");
            sb3.append(((RequestSongMicSeatView) aLambdaS488S0200000_15.l1).getMCurPositionInfo());
            sb3.append(",state:");
            sb3.append(((RequestSongMicSeatView) aLambdaS488S0200000_15.l1).getMicState());
            sb3.append(",token:");
            sb3.append(((RequestSongMicSeatView.ShowScoreTask) aLambdaS488S0200000_15.l0).LIZ);
            C0Q5Y.LIZLLL(StringBuilderCache.release(sb3));
            if (!((RequestSongMicSeatView) aLambdaS488S0200000_15.l1).LIZJ()) {
                RequestSongMicSeatView requestSongMicSeatView2 = (RequestSongMicSeatView) aLambdaS488S0200000_15.l1;
                C0QBD c0qbdLIZ = requestSongMicSeatView2.LIZ(requestSongMicSeatView2);
                RequestSongMicSeatView requestSongMicSeatView3 = (RequestSongMicSeatView) aLambdaS488S0200000_15.l1;
                c0qbdLIZ.LIZIZ(new RequestSongMicSeatView.ShowSingLabelTask(requestSongMicSeatView3, requestSongMicSeatView3.getCurrentUserId(), (RequestSongMicSeatView) aLambdaS488S0200000_15.l1), 0L, false);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$30(kotlin.jvm.internal.ALambdaS488S0200000_15 r5, java.lang.Object r6) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS488S0200000_15.invoke$30(kotlin.jvm.internal.ALambdaS488S0200000_15, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$33(kotlin.jvm.internal.ALambdaS488S0200000_15 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 659
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS488S0200000_15.invoke$33(kotlin.jvm.internal.ALambdaS488S0200000_15, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(ApplyUserItemViewHolder applyUserItemViewHolder, KtvSongWaitingUser ktvSongWaitingUser, int i) {
        super(1);
        this.$t = i;
        this.l1 = applyUserItemViewHolder;
        this.l0 = ktvSongWaitingUser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(OpusPreviewDialog opusPreviewDialog, C654580PfB c654580PfB, int i) {
        super(1);
        this.$t = i;
        this.l1 = opusPreviewDialog;
        this.l0 = c654580PfB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(MvLyricViewModel mvLyricViewModel, C0PVZ c0pvz, int i) {
        super(1);
        this.$t = i;
        this.l1 = mvLyricViewModel;
        this.l0 = c0pvz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(KtvMvViewModel ktvMvViewModel, InterfaceC657690PkC interfaceC657690PkC, int i) {
        super(1);
        this.$t = i;
        this.l1 = ktvMvViewModel;
        this.l0 = interfaceC657690PkC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(C0PSA c0psa, MusicOperateType musicOperateType, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0psa;
        this.l0 = musicOperateType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(KtvMvLyricPresenter ktvMvLyricPresenter, KtvListenerLyricTimer ktvListenerLyricTimer, int i) {
        super(1);
        this.$t = i;
        this.l1 = ktvMvLyricPresenter;
        this.l0 = ktvListenerLyricTimer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(WantListenSearchOuterCallback wantListenSearchOuterCallback, DialogLoadingView dialogLoadingView, int i) {
        super(1);
        this.$t = i;
        this.l1 = wantListenSearchOuterCallback;
        this.l0 = dialogLoadingView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS488S0200000_15(VideoAudioEffectCoreManager videoAudioEffectCoreManager, StartLiveViewModel startLiveViewModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoAudioEffectCoreManager;
        this.l0 = startLiveViewModel;
    }
}
