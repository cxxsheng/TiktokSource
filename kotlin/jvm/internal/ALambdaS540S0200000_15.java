package kotlin.jvm.internal;

import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.AbstractC653280Pd5;
import X.AbstractC667770Q1c;
import X.C0P0K;
import X.C0P1F;
import X.C0P1M;
import X.C0P1X;
import X.C0P20;
import X.C0P2A;
import X.C0P31;
import X.C0P9K;
import X.C0P9P;
import X.C0P9S;
import X.C0PLK;
import X.C0PLR;
import X.C0PQ7;
import X.C0PT3;
import X.C0PV8;
import X.C0PV9;
import X.C0PVV;
import X.C0PVZ;
import X.C0PYK;
import X.C0PYL;
import X.C0PYO;
import X.C0PYQ;
import X.C0Q2G;
import X.C0Q4O;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C269880Ab9;
import X.C270860Acj;
import X.C270910Aco;
import X.C307220BuH;
import X.C311420C2n;
import X.C635030Ook;
import X.C642490P1w;
import X.C642760P2x;
import X.C648770PQa;
import X.C649710PTq;
import X.C650640PXf;
import X.C652020Pb3;
import X.C652110PbC;
import X.C652160PbH;
import X.C652880PcR;
import X.C653110Pco;
import X.C653210Pcy;
import X.C654240Ped;
import X.C654580PfB;
import X.C654700PfN;
import X.C654750PfS;
import X.C656510PiI;
import X.C656630PiU;
import X.C657270PjW;
import X.C664430Pv4;
import X.C665310PwU;
import X.C909610ZfY;
import X.InterfaceC271390Ada;
import X.InterfaceC642410P1o;
import X.InterfaceC653610Pdc;
import X.InterfaceC654770PfU;
import X.InterfaceC655140Pg5;
import X.InterfaceC918970Zue;
import Y.AConsumerS93S0100000_5;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.media.AudioRecord;
import android.media.MediaSyncEvent;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.live.broadcast.liveexternalcast.LiveExternalByteSinkManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.midi.KtvMidiHitDisplayView;
import com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem;
import com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView;
import com.bytedance.android.live.ktv.common.tuningpanel.tuningeffect.view.TuningEffectListView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.DynamicEmojiTask;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.GuestBattleSeatAnimTask;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.LinkSucAnimTask;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.SeatAnimTaskState;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongAvatarMicSeatView;
import com.bytedance.android.live.liveinteract.feed.MultiLinkVoiceChatFeedView;
import com.bytedance.android.live.liveinteract.feedv2.feedview.MultiLinkCommonVoiceFeedPreview;
import com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectDialog;
import com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectViewModel;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.audio.wm.VoiceCommonMultiLinkWindowManager;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkDynamicWidget;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.handler.MicSeatDynamicHandler;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView;
import com.bytedance.android.live.profit.format.voicechat.rtc.ProfitRTCService;
import com.bytedance.android.live.soloktv.controller.RepeatActionHandler;
import com.bytedance.android.live.soloktv.karaokestation.view.SoloKtvSecondLevelTabFragment;
import com.bytedance.android.live.soloktv.template.resource.TemplateResourceDownloader;
import com.bytedance.android.live.soloktv.view.FragmentSelectView;
import com.bytedance.android.live.soloktv.view.MvControlTabWrapper;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2;
import com.bytedance.android.livesdk.ktvapi.model.mv.GetMVListResponse;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController;
import com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController$bgmProgressListener$1;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.firstleveltab.WantListenFirstLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.WantListenSearchOuterCallback;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab.OrderFirstLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.search.SearchOuterCallback;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.KtvBaseLyricPresenter;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.KtvCoreViewModel;
import com.bytedance.android.livesdk.ktvimpl.ksong.base.view.KtvComponentFeedView;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.musicreportinfo.KtvComponentMusicReportInfoManager;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.theme.KtvThemeControl;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.video.KtvVideoRegionController;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.singer.KtvComponentCountDownView;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomInteractViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvInteractElementWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvStageWidget;
import com.bytedance.android.livesdk.ktvimpl.mv.opus.OpusPreviewDialog;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusMainViewWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.midi.RealTimeChorusMidiViewModel;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardWidgetController;
import com.bytedance.android.livesdk.message.model.IRoomTextBgMessage;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.live.livelink.kmp.api.base.config.InteractMode;
import com.bytedance.live.livelink.kmp.api.core.mixer.MixStreamType;
import com.bytedance.live.livelink.kmp.impl.base.rtc.AndroidStreamMixerManager;
import com.bytedance.live.livelink.kmp.impl.core.audio.AndroidAudioManager;
import com.bytedance.live.livelink.kmp.impl.core.link.LinkManager;
import com.bytedance.live.livelink.kmp.impl.core.video.pipeline.subscribe.process.AndroidVideoSubscribeMixerFilterNode;
import com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusManager;
import com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusVideoSinkManager;
import com.bytedance.live.livelink.kmp.impl.extend.chorus.ClientMixChorusManager;
import com.bytedance.live.livelink.kmp.impl.extend.other.ExtendOtherContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.utils.PrivacyCertManager;
import com.ss.bytedance.ies.videoclip.base.CGSize;
import com.ss.bytedance.ies.videoclip.base.CMTime;
import com.ss.bytertc.engine.data.AudioContentTypeConfig;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.VideoPixelFormat;
import com.ss.bytertc.engine.live.ChorusCacheSyncConfig;
import com.ss.bytertc.engine.live.ChorusCacheSyncMode;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.video.RemoteVideoSinkConfig;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.KaraokeLyricTimer;
import io.reactivex.ObservableEmitter;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public class ALambdaS540S0200000_15 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(KaraokeLyricTimer karaokeLyricTimer, Long l, int i) {
        super(0);
        this.$t = i;
        this.l1 = karaokeLyricTimer;
        this.l0 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(C307220BuH c307220BuH, GuestBattleSeatAnimTask guestBattleSeatAnimTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = c307220BuH;
        this.l1 = guestBattleSeatAnimTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(C635030Ook c635030Ook, Class[] clsArr, int i) {
        super(0);
        this.$t = i;
        this.l1 = c635030Ook;
        this.l0 = clsArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS540S0200000_15(C650640PXf c650640PXf, C650640PXf c650640PXf2, Function2<? super GetMVListResponse, ? super Boolean, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l1 = c650640PXf;
        this.l0 = c650640PXf2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(C652020Pb3 c652020Pb3, TuningEffectListView tuningEffectListView, int i) {
        super(0);
        this.$t = i;
        this.l0 = c652020Pb3;
        this.l1 = tuningEffectListView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(C652110PbC c652110PbC, KtvComponentUIWidget ktvComponentUIWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = c652110PbC;
        this.l1 = ktvComponentUIWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(AbstractC653280Pd5 abstractC653280Pd5, RepeatActionHandler repeatActionHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractC653280Pd5;
        this.l1 = repeatActionHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(C654240Ped c654240Ped, MessageHub messageHub, int i) {
        super(0);
        this.$t = i;
        this.l1 = c654240Ped;
        this.l0 = messageHub;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(C654580PfB c654580PfB, OpusPreviewDialog opusPreviewDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = c654580PfB;
        this.l1 = opusPreviewDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(InterfaceC655140Pg5 interfaceC655140Pg5, C270860Acj c270860Acj, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC655140Pg5;
        this.l1 = c270860Acj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(C657270PjW c657270PjW, CMTime cMTime, int i) {
        super(0);
        this.$t = i;
        this.l1 = c657270PjW;
        this.l0 = cMTime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(AudioRecord audioRecord, MediaSyncEvent mediaSyncEvent, int i) {
        super(0);
        this.$t = i;
        this.l1 = audioRecord;
        this.l0 = mediaSyncEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(LiveExternalByteSinkManager liveExternalByteSinkManager, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = liveExternalByteSinkManager;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS540S0200000_15(KtvMidiHitDisplayView ktvMidiHitDisplayView, KtvMidiHitDisplayView ktvMidiHitDisplayView2, Ref.ObjectRef<AnimatorSet> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = ktvMidiHitDisplayView;
        this.l0 = ktvMidiHitDisplayView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(TuningEffectListView tuningEffectListView, C652020Pb3 c652020Pb3, int i) {
        super(0);
        this.$t = i;
        this.l1 = tuningEffectListView;
        this.l0 = c652020Pb3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(DynamicEmojiTask dynamicEmojiTask, C307220BuH c307220BuH, int i) {
        super(0);
        this.$t = i;
        this.l1 = dynamicEmojiTask;
        this.l0 = c307220BuH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(LinkSucAnimTask linkSucAnimTask, C307220BuH c307220BuH, int i) {
        super(0);
        this.$t = i;
        this.l1 = linkSucAnimTask;
        this.l0 = c307220BuH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(RequestSongAvatarMicSeatView requestSongAvatarMicSeatView, LinkMicQuickInteractView linkMicQuickInteractView, int i) {
        super(0);
        this.$t = i;
        this.l1 = requestSongAvatarMicSeatView;
        this.l0 = linkMicQuickInteractView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(MultiLinkVoiceChatFeedView multiLinkVoiceChatFeedView, IRoomTextBgMessage iRoomTextBgMessage, int i) {
        super(0);
        this.$t = i;
        this.l1 = multiLinkVoiceChatFeedView;
        this.l0 = iRoomTextBgMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(MultiLinkCommonVoiceFeedPreview multiLinkCommonVoiceFeedPreview, IRoomTextBgMessage iRoomTextBgMessage, int i) {
        super(0);
        this.$t = i;
        this.l1 = multiLinkCommonVoiceFeedPreview;
        this.l0 = iRoomTextBgMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(MvSelectDialog mvSelectDialog, C656630PiU c656630PiU, int i) {
        super(0);
        this.$t = i;
        this.l1 = mvSelectDialog;
        this.l0 = c656630PiU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(VoiceCommonMultiLinkWindowManager voiceCommonMultiLinkWindowManager, IRoomTextBgMessage iRoomTextBgMessage, int i) {
        super(0);
        this.$t = i;
        this.l1 = voiceCommonMultiLinkWindowManager;
        this.l0 = iRoomTextBgMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(VoiceCommonMultiLinkWindowManager voiceCommonMultiLinkWindowManager, IMessage iMessage, int i) {
        super(0);
        this.$t = i;
        this.l1 = voiceCommonMultiLinkWindowManager;
        this.l0 = iMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(MultiLinkDynamicWidget multiLinkDynamicWidget, C664430Pv4 c664430Pv4, int i) {
        super(0);
        this.$t = i;
        this.l1 = multiLinkDynamicWidget;
        this.l0 = c664430Pv4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(MicSeatDynamicHandler micSeatDynamicHandler, C664430Pv4 c664430Pv4, int i) {
        super(0);
        this.$t = i;
        this.l1 = micSeatDynamicHandler;
        this.l0 = c664430Pv4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(LinkMicQuickInteractView linkMicQuickInteractView, RequestSongAvatarMicSeatView requestSongAvatarMicSeatView, int i) {
        super(0);
        this.$t = i;
        this.l0 = linkMicQuickInteractView;
        this.l1 = requestSongAvatarMicSeatView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS540S0200000_15(LinkMicQuickInteractView linkMicQuickInteractView, LinkMicQuickInteractView linkMicQuickInteractView2, Ref.ObjectRef<Disposable> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = linkMicQuickInteractView;
        this.l0 = linkMicQuickInteractView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(SoloKtvSecondLevelTabFragment soloKtvSecondLevelTabFragment, C270860Acj c270860Acj, int i) {
        super(0);
        this.$t = i;
        this.l1 = soloKtvSecondLevelTabFragment;
        this.l0 = c270860Acj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(TemplateResourceDownloader templateResourceDownloader, DownloadTask downloadTask, int i) {
        super(0);
        this.$t = i;
        this.l1 = templateResourceDownloader;
        this.l0 = downloadTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(FragmentSelectView fragmentSelectView, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = fragmentSelectView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(MvControlTabWrapper mvControlTabWrapper, KtvMVInfo ktvMVInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = mvControlTabWrapper;
        this.l0 = ktvMVInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(KtvCoreController ktvCoreController, KtvCoreController$bgmProgressListener$1 ktvCoreController$bgmProgressListener$1, int i) {
        super(0);
        this.$t = i;
        this.l0 = ktvCoreController;
        this.l1 = ktvCoreController$bgmProgressListener$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(KtvCoreController ktvCoreController, Ref.LongRef longRef, int i) {
        super(0);
        this.$t = i;
        this.l1 = ktvCoreController;
        this.l0 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(WantListenFirstLevelTabFragment wantListenFirstLevelTabFragment, InterfaceC271390Ada interfaceC271390Ada, int i) {
        super(0);
        this.$t = i;
        this.l1 = wantListenFirstLevelTabFragment;
        this.l0 = interfaceC271390Ada;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(OrderFirstLevelTabFragment orderFirstLevelTabFragment, InterfaceC271390Ada interfaceC271390Ada, int i) {
        super(0);
        this.$t = i;
        this.l1 = orderFirstLevelTabFragment;
        this.l0 = interfaceC271390Ada;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(KtvBaseLyricPresenter ktvBaseLyricPresenter, C0PYK c0pyk, int i) {
        super(0);
        this.$t = i;
        this.l1 = ktvBaseLyricPresenter;
        this.l0 = c0pyk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(KtvComponentFeedView ktvComponentFeedView, KtvMusic ktvMusic, int i) {
        super(0);
        this.$t = i;
        this.l1 = ktvComponentFeedView;
        this.l0 = ktvMusic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(KtvComponentUIWidget ktvComponentUIWidget, C0PVV c0pvv, int i) {
        super(0);
        this.$t = i;
        this.l1 = ktvComponentUIWidget;
        this.l0 = c0pvv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(KtvComponentUIWidget ktvComponentUIWidget, C652110PbC c652110PbC, int i) {
        super(0);
        this.$t = i;
        this.l1 = ktvComponentUIWidget;
        this.l0 = c652110PbC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(KtvComponentUIWidget ktvComponentUIWidget, KtvMusic ktvMusic, int i) {
        super(0);
        this.$t = i;
        this.l1 = ktvComponentUIWidget;
        this.l0 = ktvMusic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(KtvThemeControl ktvThemeControl, Bitmap bitmap, int i) {
        super(0);
        this.$t = i;
        this.l1 = ktvThemeControl;
        this.l0 = bitmap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(KtvVideoRegionController ktvVideoRegionController, IRenderView iRenderView, int i) {
        super(0);
        this.$t = i;
        this.l1 = ktvVideoRegionController;
        this.l0 = iRenderView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(KtvRoomViewModel ktvRoomViewModel, LifecycleOwner lifecycleOwner, int i) {
        super(0);
        this.$t = i;
        this.l1 = ktvRoomViewModel;
        this.l0 = lifecycleOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS540S0200000_15(KtvInteractElementWidget ktvInteractElementWidget, KtvInteractElementWidget ktvInteractElementWidget2, Observer<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>> observer) {
        super(0);
        this.$t = observer;
        this.l1 = ktvInteractElementWidget;
        this.l0 = ktvInteractElementWidget2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS540S0200000_15(KtvStageWidget ktvStageWidget, KtvStageWidget ktvStageWidget2, C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> c909610ZfY) {
        super(0);
        this.$t = c909610ZfY;
        this.l1 = ktvStageWidget;
        this.l0 = ktvStageWidget2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS540S0200000_15(KtvStageWidget ktvStageWidget, KtvStageWidget ktvStageWidget2, Observer<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>> observer) {
        super(0);
        this.$t = observer;
        this.l1 = ktvStageWidget;
        this.l0 = ktvStageWidget2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS540S0200000_15(RealTimeChorusMainViewWidget realTimeChorusMainViewWidget, RealTimeChorusMainViewWidget realTimeChorusMainViewWidget2, Observer<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>> observer) {
        super(0);
        this.$t = observer;
        this.l1 = realTimeChorusMainViewWidget;
        this.l0 = realTimeChorusMainViewWidget2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(RealTimeChorusMidiViewModel realTimeChorusMidiViewModel, Long l, int i) {
        super(0);
        this.$t = i;
        this.l1 = realTimeChorusMidiViewModel;
        this.l0 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(ExplainCardWidgetController explainCardWidgetController, ECUIPromotion eCUIPromotion, int i) {
        super(0);
        this.$t = i;
        this.l1 = explainCardWidgetController;
        this.l0 = eCUIPromotion;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(RelatedCardWidgetController relatedCardWidgetController, ECUIPromotion eCUIPromotion, int i) {
        super(0);
        this.$t = i;
        this.l1 = relatedCardWidgetController;
        this.l0 = eCUIPromotion;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(DataCenter dataCenter, C0Q2G c0q2g, int i) {
        super(0);
        this.$t = i;
        this.l0 = dataCenter;
        this.l1 = c0q2g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(InteractMode interactMode, LinkManager linkManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = interactMode;
        this.l1 = linkManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(MixStreamType mixStreamType, AndroidStreamMixerManager androidStreamMixerManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = mixStreamType;
        this.l1 = androidStreamMixerManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(AndroidVideoSubscribeMixerFilterNode androidVideoSubscribeMixerFilterNode, C0P0K c0p0k, int i) {
        super(0);
        this.$t = i;
        this.l1 = androidVideoSubscribeMixerFilterNode;
        this.l0 = c0p0k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(ChorusManager chorusManager, AudioContentTypeConfig audioContentTypeConfig, int i) {
        super(0);
        this.$t = i;
        this.l1 = chorusManager;
        this.l0 = audioContentTypeConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(ChorusManager chorusManager, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = chorusManager;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(ChorusVideoSinkManager chorusVideoSinkManager, String[] strArr, int i) {
        super(0);
        this.$t = i;
        this.l1 = chorusVideoSinkManager;
        this.l0 = strArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(ExtendOtherContext extendOtherContext, C0P2A c0p2a, int i) {
        super(0);
        this.$t = i;
        this.l1 = extendOtherContext;
        this.l0 = c0p2a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(ChorusCacheSyncMode chorusCacheSyncMode, ChorusManager chorusManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = chorusCacheSyncMode;
        this.l1 = chorusManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS540S0200000_15(List list, List<C0P9K> list2, ProfitRTCService profitRTCService) {
        super(0);
        this.$t = profitRTCService;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS540S0200000_15(Function0 function0, Function0<Unit> function02, GuestBattleSeatAnimTask guestBattleSeatAnimTask) {
        super(0);
        this.$t = guestBattleSeatAnimTask;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS540S0200000_15(Function3 function3, Function3<? super Boolean, ? super String, ? super String, Unit> function32, Context context) {
        super(0);
        this.$t = context;
        this.l1 = function3;
        this.l0 = function32;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS540S0200000_15(Ref.ObjectRef objectRef, Ref.ObjectRef<Disposable> objectRef2, LinkMicQuickInteractView linkMicQuickInteractView) {
        super(0);
        this.$t = linkMicQuickInteractView;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(JSONObject jSONObject, LinkManager linkManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = linkManager;
    }

    public static void com_bytedance_bpea_entry_api_audiorecord_AudioRecordEntry$Companion$startRecording$2_37973294_android_media_AudioRecord_startRecording$0(AudioRecord audioRecord, MediaSyncEvent mediaSyncEvent) throws IllegalStateException {
        if (HeliosOptimize.shouldSkip(100400, audioRecord)) {
            audioRecord.startRecording(mediaSyncEvent);
            return;
        }
        Object[] objArr = {mediaSyncEvent};
        if (HeliosOptimize.shouldSkip(100400, audioRecord, objArr)) {
            audioRecord.startRecording(mediaSyncEvent);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/media/MediaSyncEvent;)V");
        extraInfo.setHashTokenValue(37973294);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            audioRecord.startRecording(mediaSyncEvent);
            heliosApiHook.postInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, null, extraInfo, true);
        }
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ((MultiLinkVoiceChatFeedView) aLambdaS540S0200000_15.l1).LJJIJ((IRoomTextBgMessage) aLambdaS540S0200000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ((MultiLinkCommonVoiceFeedPreview) aLambdaS540S0200000_15.l1).LJJIIZI((IRoomTextBgMessage) aLambdaS540S0200000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ((VoiceCommonMultiLinkWindowManager) aLambdaS540S0200000_15.l1).LJJZZI((IRoomTextBgMessage) aLambdaS540S0200000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ((VoiceCommonMultiLinkWindowManager) aLambdaS540S0200000_15.l1).LJJZZI((IRoomTextBgMessage) ((IMessage) aLambdaS540S0200000_15.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ((MultiLinkDynamicWidget) aLambdaS540S0200000_15.l1).te((C664430Pv4) aLambdaS540S0200000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ((MultiLinkDynamicWidget) aLambdaS540S0200000_15.l1).te((C664430Pv4) aLambdaS540S0200000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        return new ALambdaS540S0200000_15((SoloKtvSecondLevelTabFragment) aLambdaS540S0200000_15.l1, (C270860Acj) aLambdaS540S0200000_15.l0, 33);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        final C652020Pb3 c652020Pb3 = (C652020Pb3) aLambdaS540S0200000_15.l0;
        final TuningEffectListView tuningEffectListView = (TuningEffectListView) aLambdaS540S0200000_15.l1;
        return new InterfaceC654770PfU() { // from class: X.0PfP
            @Override // X.InterfaceC654770PfU
            public final void LIZ(TuningEffectItem targetEffect) {
                Intrinsics.checkNotNullParameter(targetEffect, "targetEffect");
                c652020Pb3.getClass();
                InterfaceC650530PWu interfaceC650530PWu = tuningEffectListView.b;
                if (interfaceC650530PWu != null) {
                    interfaceC650530PWu.LJIJJ(targetEffect, true);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        return new C0Q4O(((C654240Ped) aLambdaS540S0200000_15.l1).e, (MessageHub) aLambdaS540S0200000_15.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ((RealTimeChorusMidiViewModel) aLambdaS540S0200000_15.l1).f6803t.setValue((Long) aLambdaS540S0200000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ((RelatedCardWidgetController) aLambdaS540S0200000_15.l1).LJIILJJIL((ECUIPromotion) aLambdaS540S0200000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS540S0200000_15 aLambdaS540S0200000_15) throws IllegalStateException {
        com_bytedance_bpea_entry_api_audiorecord_AudioRecordEntry$Companion$startRecording$2_37973294_android_media_AudioRecord_startRecording$0((AudioRecord) aLambdaS540S0200000_15.l1, (MediaSyncEvent) aLambdaS540S0200000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        Function1<? super Long, Unit> function1 = ((KaraokeLyricTimer) aLambdaS540S0200000_15.l1).LIZ;
        if (function1 != null) {
            function1.invoke((Long) aLambdaS540S0200000_15.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        Function0 function0 = (Function0) aLambdaS540S0200000_15.l0;
        if (function0 != null) {
            function0.invoke();
        }
        HSImageView hSImageView = ((GuestBattleSeatAnimTask) aLambdaS540S0200000_15.l1).LIZJ;
        if (hSImageView != null) {
            hSImageView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ((LinkSucAnimTask) aLambdaS540S0200000_15.l1).LIZIZ.LIZ(SeatAnimTaskState.IDLE);
        AbstractC667770Q1c abstractC667770Q1c = ((LinkSucAnimTask) aLambdaS540S0200000_15.l1).LIZ;
        if (abstractC667770Q1c != null) {
            abstractC667770Q1c.LIZIZ((C307220BuH) aLambdaS540S0200000_15.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        HSImageView hSImageView = (HSImageView) aLambdaS540S0200000_15.l0;
        final ObservableEmitter observableEmitter = (ObservableEmitter) aLambdaS540S0200000_15.l1;
        TimonTransmit.android_view_View_post(hSImageView, new Runnable() { // from class: X.024d
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                observableEmitter.onNext(Unit.INSTANCE);
                observableEmitter.onComplete();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        final RequestSongAvatarMicSeatView requestSongAvatarMicSeatView = (RequestSongAvatarMicSeatView) aLambdaS540S0200000_15.l1;
        final LinkMicQuickInteractView linkMicQuickInteractView = (LinkMicQuickInteractView) aLambdaS540S0200000_15.l0;
        TimonTransmit.android_view_View_postDelayed(requestSongAvatarMicSeatView, new Runnable() { // from class: X.0PwC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                requestSongAvatarMicSeatView.h = true;
                linkMicQuickInteractView.getLayoutParams().height = C1621630sBy.LIZJ(16.0f);
                linkMicQuickInteractView.getExtraContainer().setVisibility(8);
                linkMicQuickInteractView.getMainContainer().setBackground(null);
                linkMicQuickInteractView.getStaticBg().setVisibility(0);
                linkMicQuickInteractView.getStaticBg().setAlpha(1.0f);
                linkMicQuickInteractView.setTextColor("#FFFFFF");
            }
        }, 300L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ((C656510PiI) aLambdaS540S0200000_15.l0).LIZIZ = false;
        View view = ((C654700PfN) aLambdaS540S0200000_15.l1).h;
        if (view != null) {
            view.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        MvSelectViewModel mvSelectViewModel = ((MvSelectDialog) aLambdaS540S0200000_15.l1).viewModel;
        if (mvSelectViewModel != null) {
            mvSelectViewModel.Yk1(((C656630PiU) aLambdaS540S0200000_15.l0).LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        MvSelectViewModel mvSelectViewModel = ((MvSelectDialog) aLambdaS540S0200000_15.l1).viewModel;
        if (mvSelectViewModel != null) {
            mvSelectViewModel.Yk1(((C656630PiU) aLambdaS540S0200000_15.l0).LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        MvSelectViewModel mvSelectViewModel = ((MvSelectDialog) aLambdaS540S0200000_15.l1).viewModel;
        if (mvSelectViewModel != null) {
            mvSelectViewModel.Yk1(((C656630PiU) aLambdaS540S0200000_15.l0).LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ((MicSeatDynamicHandler) aLambdaS540S0200000_15.l1).LJIJI().Ig((C664430Pv4) aLambdaS540S0200000_15.l0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ((MicSeatDynamicHandler) aLambdaS540S0200000_15.l1).LJIJI().Ig((C664430Pv4) aLambdaS540S0200000_15.l0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        MessageHub messageHubLJIILIIL;
        DataCenter dataCenter = (DataCenter) aLambdaS540S0200000_15.l0;
        C0Q2G c0q2g = (C0Q2G) aLambdaS540S0200000_15.l1;
        if (c0q2g != null) {
            messageHubLJIILIIL = c0q2g.LJIILIIL();
        } else {
            messageHubLJIILIIL = null;
        }
        return new C0Q4O(dataCenter, messageHubLJIILIIL);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, io.reactivex.disposables.Disposable] */
    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS540S0200000_15.l0;
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        final LinkMicQuickInteractView linkMicQuickInteractView = (LinkMicQuickInteractView) aLambdaS540S0200000_15.l1;
        objectRef.element = schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.0Pwg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                UtilityKotlinExtentionsKt.LJFF(linkMicQuickInteractView.getIcon(), 500L);
            }
        }, 200L, TimeUnit.MILLISECONDS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        final LinkMicQuickInteractView linkMicQuickInteractView = (LinkMicQuickInteractView) aLambdaS540S0200000_15.l1;
        TimonTransmit.android_view_View_post(linkMicQuickInteractView, new Runnable() { // from class: X.0Pwf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                UtilityKotlinExtentionsKt.LJ(500L, linkMicQuickInteractView.getIcon());
            }
        });
        Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS540S0200000_15.l0).element;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        InterfaceC655140Pg5 interfaceC655140Pg5 = (InterfaceC655140Pg5) aLambdaS540S0200000_15.l0;
        interfaceC655140Pg5.setDataAndNotify((C270860Acj) aLambdaS540S0200000_15.l1, interfaceC655140Pg5.getFillAdapterDataAction(null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        if (!(((AbstractC653280Pd5) aLambdaS540S0200000_15.l0) instanceof C653210Pcy)) {
            ((RepeatActionHandler) aLambdaS540S0200000_15.l1).sendAction(new C653110Pco());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        InterfaceC655140Pg5 interfaceC655140Pg5 = (InterfaceC655140Pg5) aLambdaS540S0200000_15.l0;
        interfaceC655140Pg5.setDataAndNotify((C270860Acj) aLambdaS540S0200000_15.l1, interfaceC655140Pg5.getFillAdapterDataAction(null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        SoloKtvSecondLevelTabFragment soloKtvSecondLevelTabFragment = (SoloKtvSecondLevelTabFragment) aLambdaS540S0200000_15.l1;
        return new C270910Aco(soloKtvSecondLevelTabFragment.pendingEventsData, soloKtvSecondLevelTabFragment.pendingExposureItemList, (C270860Acj) aLambdaS540S0200000_15.l0, soloKtvSecondLevelTabFragment.getMusicListRecyclerView());
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        List<DownloadTask> list = ((TemplateResourceDownloader) aLambdaS540S0200000_15.l1).LIZ;
        DownloadTask downloadTask = (DownloadTask) aLambdaS540S0200000_15.l0;
        Intrinsics.checkNotNull(downloadTask);
        ((ArrayList) list).add(downloadTask);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        HSImageView hSImageView = ((KtvMidiHitDisplayView) aLambdaS540S0200000_15.l1).b;
        if (hSImageView != null) {
            hSImageView.setVisibility(0);
        }
        AnimatorSet animatorSet = (AnimatorSet) ((Ref.ObjectRef) aLambdaS540S0200000_15.l0).element;
        if (animatorSet != null) {
            animatorSet.start();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ((MvControlTabWrapper) aLambdaS540S0200000_15.l1).LJJII.remove(((KtvMVInfo) aLambdaS540S0200000_15.l0).getVideoId());
        ((MvControlTabWrapper) aLambdaS540S0200000_15.l1).LJFF((KtvMVInfo) aLambdaS540S0200000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        WantListenFirstLevelTabFragment wantListenFirstLevelTabFragment = (WantListenFirstLevelTabFragment) aLambdaS540S0200000_15.l1;
        return new WantListenSearchOuterCallback(wantListenFirstLevelTabFragment.commonSearchViewModel, (InterfaceC271390Ada) aLambdaS540S0200000_15.l0, wantListenFirstLevelTabFragment.baseOrderSongViewModel, new ALambdaS846S0100000_15(wantListenFirstLevelTabFragment, 279));
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        OrderFirstLevelTabFragment orderFirstLevelTabFragment = (OrderFirstLevelTabFragment) aLambdaS540S0200000_15.l1;
        return new SearchOuterCallback(orderFirstLevelTabFragment.commonSearchViewModel, (InterfaceC271390Ada) aLambdaS540S0200000_15.l0, orderFirstLevelTabFragment.baseOrderSongViewModel, new ALambdaS846S0100000_15(orderFirstLevelTabFragment, 311));
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ((KtvComponentFeedView) aLambdaS540S0200000_15.l1).T1();
        KtvComponentMusicReportInfoManager.LJFF(((KtvComponentFeedView) aLambdaS540S0200000_15.l1).d, (KtvMusic) aLambdaS540S0200000_15.l0, PageSessionHandleDelay.DEFAULT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        return new C654750PfS(((TuningEffectListView) aLambdaS540S0200000_15.l1).getTuningEffectCallback(), ((C652020Pb3) aLambdaS540S0200000_15.l0).LJIIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        KtvComponentUIWidget ktvComponentUIWidget = (KtvComponentUIWidget) aLambdaS540S0200000_15.l1;
        ktvComponentUIWidget.g = true;
        ktvComponentUIWidget.Vh();
        KtvComponentMusicReportInfoManager.LJFF(((KtvComponentUIWidget) aLambdaS540S0200000_15.l1).V, (KtvMusic) aLambdaS540S0200000_15.l0, PageSessionHandleDelay.DEFAULT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        KtvComponentUIWidget ktvComponentUIWidget = (KtvComponentUIWidget) aLambdaS540S0200000_15.l1;
        ktvComponentUIWidget.g = true;
        ktvComponentUIWidget.Vh();
        KtvComponentMusicReportInfoManager.LJFF(((KtvComponentUIWidget) aLambdaS540S0200000_15.l1).V, (KtvMusic) aLambdaS540S0200000_15.l0, PageSessionHandleDelay.DEFAULT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        KtvComponentUIWidget ktvComponentUIWidget = (KtvComponentUIWidget) aLambdaS540S0200000_15.l1;
        C0PV9 c0pv9 = C0PV9.LIZ;
        C0PV8 c0pv8 = ((C0PVV) aLambdaS540S0200000_15.l0).LIZIZ;
        c0pv9.getClass();
        ktvComponentUIWidget.Uh(C0PV9.LIZJ(c0pv8));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        KtvVideoRegionController ktvVideoRegionController = (KtvVideoRegionController) aLambdaS540S0200000_15.l1;
        View selfView = ((IRenderView) aLambdaS540S0200000_15.l0).getSelfView();
        Intrinsics.checkNotNullExpressionValue(selfView, "getSelfView(...)");
        ktvVideoRegionController.LJII(selfView);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ((KtvStageWidget) aLambdaS540S0200000_15.l1).uh((C909610ZfY) aLambdaS540S0200000_15.l0);
        ((KtvStageWidget) aLambdaS540S0200000_15.l1).th((C909610ZfY) aLambdaS540S0200000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        KtvCoreViewModel ktvCoreViewModel = ((RealTimeChorusMainViewWidget) aLambdaS540S0200000_15.l1).M;
        if (ktvCoreViewModel != null) {
            Observer observer = (Observer) aLambdaS540S0200000_15.l0;
            Intrinsics.checkNotNullParameter(observer, "observer");
            ktvCoreViewModel.f.removeObserver(observer);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ExplainCardWidgetController explainCardWidgetController = (ExplainCardWidgetController) aLambdaS540S0200000_15.l1;
        ECUIPromotion eCUIPromotion = (ECUIPromotion) aLambdaS540S0200000_15.l0;
        Lazy<Boolean> lazy = ExplainCardWidgetController.LJJIII;
        explainCardWidgetController.LJIILIIL(0L, eCUIPromotion);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        InterfaceC642410P1o interfaceC642410P1oLJFF = C642490P1w.LJFF((ChorusManager) aLambdaS540S0200000_15.l1);
        if (interfaceC642410P1oLJFF != null) {
            interfaceC642410P1oLJFF.LIZ((JSONObject) aLambdaS540S0200000_15.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        InterfaceC642410P1o interfaceC642410P1oLJFF = C642490P1w.LJFF((ChorusManager) aLambdaS540S0200000_15.l1);
        if (interfaceC642410P1oLJFF != null) {
            interfaceC642410P1oLJFF.LIZ((JSONObject) aLambdaS540S0200000_15.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        C642490P1w.LIZJ((ExtendOtherContext) aLambdaS540S0200000_15.l1).LIZ((C0P2A) aLambdaS540S0200000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        C0PLK c0plk = (C0PLK) ServiceManager.getService(C0PLK.class);
        if (c0plk != null) {
            Context context = (Context) aLambdaS540S0200000_15.l0;
            LiveExternalByteSinkManager liveExternalByteSinkManager = (LiveExternalByteSinkManager) aLambdaS540S0200000_15.l1;
            C0PLR c0plrLJJJLIIL = c0plk.LJJJLIIL();
            c0plk.LLLIIIL(context, c0plrLJJJLIIL.LIZIZ, c0plrLJJJLIIL.LJI, new ALambdaS899S0100000_15(liveExternalByteSinkManager, 20));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ((LinkMicQuickInteractView) aLambdaS540S0200000_15.l0).getLayoutParams().height = C1621630sBy.LIZJ(10.0f);
        ((LinkMicQuickInteractView) aLambdaS540S0200000_15.l0).getExtraContainer().setVisibility(0);
        RequestSongAvatarMicSeatView requestSongAvatarMicSeatView = (RequestSongAvatarMicSeatView) aLambdaS540S0200000_15.l1;
        requestSongAvatarMicSeatView.h = false;
        requestSongAvatarMicSeatView.LJ(requestSongAvatarMicSeatView.e);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        C0PLK c0plk = (C0PLK) ServiceManager.getService(C0PLK.class);
        if (c0plk != null) {
            Context context = (Context) aLambdaS540S0200000_15.l0;
            C0PLR c0plrLJJJLIIL = c0plk.LJJJLIIL();
            c0plk.LLLIIIL(context, c0plrLJJJLIIL.LIZIZ, c0plrLJJJLIIL.LJI, AFLambdaS369S0000000_15.get$arr$(22));
        }
        ((LiveExternalByteSinkManager) aLambdaS540S0200000_15.l1).getClass();
        LiveExternalByteSinkManager.LIZJ("click", "retry");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        SoloKtvSecondLevelTabFragment soloKtvSecondLevelTabFragment = (SoloKtvSecondLevelTabFragment) aLambdaS540S0200000_15.l1;
        if (soloKtvSecondLevelTabFragment.isFirstLoad) {
            soloKtvSecondLevelTabFragment.isFirstLoad = false;
            DialogLoadingView dialogLoadingView = soloKtvSecondLevelTabFragment.loadingAnimView;
            if (dialogLoadingView != null) {
                dialogLoadingView.LIZ(false);
            }
            SoloKtvSecondLevelTabFragment soloKtvSecondLevelTabFragment2 = (SoloKtvSecondLevelTabFragment) aLambdaS540S0200000_15.l1;
            soloKtvSecondLevelTabFragment2.setDataAndNotify((C270860Acj) aLambdaS540S0200000_15.l0, soloKtvSecondLevelTabFragment2.getFillAdapterDataAction(null));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ((Function3) aLambdaS540S0200000_15.l1).invoke(Boolean.FALSE, "cancel download", "close");
        UIToastUtil.showTextToast$default(UIToastUtil.LIZ, (Context) aLambdaS540S0200000_15.l0, R.string.__res_0x7f11afab, 0, false, false, 28, (Object) null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        C0PYQ.LIZ(new ALambdaS899S0100000_15((C0PYK) aLambdaS540S0200000_15.l0, 466));
        C0PYO c0pyo = ((KtvBaseLyricPresenter) aLambdaS540S0200000_15.l1).a;
        C0PYL c0pyl = (C0PYL) ((C0PYK) aLambdaS540S0200000_15.l0);
        c0pyo.addLyrics(c0pyl.LIZIZ, c0pyl.LIZLLL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        KtvRoomInteractViewModel ktvRoomInteractViewModelJg = ((KtvInteractElementWidget) aLambdaS540S0200000_15.l1).Jg();
        if (ktvRoomInteractViewModelJg != null) {
            ktvRoomInteractViewModelJg.u = null;
        }
        BaseCoreViewModel baseCoreViewModel = ((KtvInteractElementWidget) aLambdaS540S0200000_15.l1).o;
        if (baseCoreViewModel != null) {
            Observer observer = (Observer) aLambdaS540S0200000_15.l0;
            Intrinsics.checkNotNullParameter(observer, "observer");
            baseCoreViewModel.f.removeObserver(observer);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        KtvStageWidget ktvStageWidget = (KtvStageWidget) aLambdaS540S0200000_15.l1;
        KtvRoomViewModel ktvRoomViewModel = (KtvRoomViewModel) ktvStageWidget.d;
        if (ktvRoomViewModel != null) {
            ktvRoomViewModel.u = null;
        }
        BaseCoreViewModel baseCoreViewModel = ktvStageWidget.s;
        if (baseCoreViewModel != null) {
            Observer observer = (Observer) aLambdaS540S0200000_15.l0;
            Intrinsics.checkNotNullParameter(observer, "observer");
            baseCoreViewModel.f.removeObserver(observer);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        KtvStageWidget ktvStageWidget = (KtvStageWidget) aLambdaS540S0200000_15.l1;
        KtvRoomViewModel ktvRoomViewModel = (KtvRoomViewModel) ktvStageWidget.d;
        if (ktvRoomViewModel != null) {
            ktvRoomViewModel.v = null;
        }
        BaseCoreViewModel baseCoreViewModel = ktvStageWidget.s;
        if (baseCoreViewModel != null) {
            Observer observer = (Observer) aLambdaS540S0200000_15.l0;
            Intrinsics.checkNotNullParameter(observer, "observer");
            baseCoreViewModel.f.removeObserver(observer);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableRtcPhoneListener rtcPhoneStateListener call version=");
        sb.append(Build.VERSION.SDK_INT);
        C0P9S.LIZJ("AndroidAudioManager", StringBuilderCache.release(sb));
        boolean z = ((Context) aLambdaS540S0200000_15.l0).getSystemService("phone") instanceof TelephonyManager;
        AndroidAudioManager androidAudioManager = (AndroidAudioManager) aLambdaS540S0200000_15.l1;
        C642760P2x c642760P2x = androidAudioManager.LJIILLIIL;
        if (c642760P2x == null) {
            c642760P2x = new C642760P2x(((AndroidAudioManager) aLambdaS540S0200000_15.l1).LIZ, (Context) aLambdaS540S0200000_15.l0);
        }
        androidAudioManager.LJIILLIIL = c642760P2x;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRuntimeParams param ");
        sb.append((JSONObject) aLambdaS540S0200000_15.l0);
        C0P9S.LIZJ("LinkManager", StringBuilderCache.release(sb));
        InterfaceC642410P1o interfaceC642410P1oLJIILJJIL = ((LinkManager) aLambdaS540S0200000_15.l1).LJIILJJIL();
        if (interfaceC642410P1oLJIILJJIL != null) {
            interfaceC642410P1oLJIILJJIL.LIZ((JSONObject) aLambdaS540S0200000_15.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        C0P9S.LIZJ("LinkManager", "startMix");
        Object obj = aLambdaS540S0200000_15.l0;
        if (obj != null) {
            PrivacyCertManager.getInstance().saveCert(1, obj, "PlatformUtils.startMix");
        }
        ((LinkManager) aLambdaS540S0200000_15.l1).LJIJI();
        PrivacyCertManager.getInstance().popCert(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchInteractMode mode ");
        sb.append((InteractMode) aLambdaS540S0200000_15.l0);
        C0P9S.LIZJ("LinkManager", StringBuilderCache.release(sb));
        C0P1M c0p1mLIZ = ((LinkManager) aLambdaS540S0200000_15.l1).LIZ.LIZ();
        if (c0p1mLIZ != null) {
            InteractMode mode = (InteractMode) aLambdaS540S0200000_15.l0;
            Intrinsics.checkNotNullParameter(mode, "mode");
            c0p1mLIZ.LJJIFFI = mode;
            C0P1F.LIZIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "interactMode", mode);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        InterfaceC642410P1o interfaceC642410P1oLJFF = C642490P1w.LJFF((ChorusManager) aLambdaS540S0200000_15.l1);
        if (interfaceC642410P1oLJFF != null) {
            interfaceC642410P1oLJFF.LJJIIJ(StreamIndex.STREAM_INDEX_3RD, (AudioContentTypeConfig) aLambdaS540S0200000_15.l0);
        }
        C0P20 c0p20 = ((ChorusManager) aLambdaS540S0200000_15.l1).LJIJ;
        if (c0p20 != null) {
            c0p20.LIZLLL(StreamIndex.STREAM_INDEX_3RD, MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO);
        }
        C0P9S.LIZ("ChorusManager", "publishChorusRoomAudioStream");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ((DynamicEmojiTask) aLambdaS540S0200000_15.l1).LIZIZ.LIZ(SeatAnimTaskState.IDLE);
        AbstractC667770Q1c abstractC667770Q1c = ((DynamicEmojiTask) aLambdaS540S0200000_15.l1).LIZ;
        if (abstractC667770Q1c != null) {
            abstractC667770Q1c.LIZIZ((C307220BuH) aLambdaS540S0200000_15.l0);
        }
        HSImageView hSImageView = ((DynamicEmojiTask) aLambdaS540S0200000_15.l1).LIZLLL;
        if (hSImageView != null) {
            hSImageView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        StringBuilder sb = new StringBuilder("需要预渲染的卡片位置有");
        sb.append((List) aLambdaS540S0200000_15.l0);
        sb.append(",已经在RecyclerView中的卡片有");
        ArrayList arrayList = new ArrayList();
        List list = (List) aLambdaS540S0200000_15.l1;
        List list2 = (List) aLambdaS540S0200000_15.l0;
        arrayList.addAll(list);
        arrayList.removeAll(list2);
        sb.append(arrayList);
        sb.append("=================================================");
        return sb.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS540S0200000_15 aLambdaS540S0200000_15) throws NoSuchMethodException, SecurityException {
        try {
            C635030Ook c635030Ook = (C635030Ook) aLambdaS540S0200000_15.l1;
            Class<?> cls = c635030Ook.LIZIZ;
            String str = c635030Ook.LIZJ;
            Class[] clsArr = (Class[]) aLambdaS540S0200000_15.l0;
            Method method = cls.getMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            method.setAccessible(true);
            return method;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ri.Method$method$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        FragmentSelectView fragmentSelectView = (FragmentSelectView) aLambdaS540S0200000_15.l1;
        ScrollLyricConfigV2 scrollLyricConfigV2 = fragmentSelectView.f6198m;
        scrollLyricConfigV2.LIZ = (int) fragmentSelectView.l;
        scrollLyricConfigV2.LJIILL = false;
        scrollLyricConfigV2.LJIILLIIL = true;
        scrollLyricConfigV2.LIZIZ(-1);
        ScrollLyricConfigV2 scrollLyricConfigV22 = ((FragmentSelectView) aLambdaS540S0200000_15.l1).f6198m;
        scrollLyricConfigV22.LJIIZILJ = false;
        scrollLyricConfigV22.LJIJ = false;
        scrollLyricConfigV22.LIZLLL.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#e6ffffff"));
        ((FragmentSelectView) aLambdaS540S0200000_15.l1).f6198m.LIZIZ.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#e6ffffff"));
        ((FragmentSelectView) aLambdaS540S0200000_15.l1).f6198m.LIZJ.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#e6ffffff"));
        return ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).createLyricService((Context) aLambdaS540S0200000_15.l0, 1, ((FragmentSelectView) aLambdaS540S0200000_15.l1).f6198m);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ((KtvCoreController) aLambdaS540S0200000_15.l1).LJIIIZ.onNext(new C0PQ7(((Ref.LongRef) aLambdaS540S0200000_15.l0).element));
        Long lLJFF = ((KtvCoreController) aLambdaS540S0200000_15.l1).LJFF();
        if (lLJFF != null) {
            KtvCoreController ktvCoreController = (KtvCoreController) aLambdaS540S0200000_15.l1;
            if (Math.abs(ktvCoreController.LIZIZ() - lLJFF.longValue()) < 1000) {
                C311420C2n.c.getClass();
                if (C648770PQa.LIZIZ() == 1) {
                    ktvCoreController.LJIJJLI("live_core_stop_music_callback_source");
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        CopyOnWriteArrayList<C652880PcR> copyOnWriteArrayList = ((C652110PbC) aLambdaS540S0200000_15.l0).LJIIIIZZ;
        if (!copyOnWriteArrayList.isEmpty()) {
            LyricsDisplayConfig lyricsDisplayConfig = ((C652110PbC) aLambdaS540S0200000_15.l0).LIZLLL;
            C652880PcR c652880PcR = copyOnWriteArrayList.get(0);
            C652110PbC c652110PbC = (C652110PbC) aLambdaS540S0200000_15.l0;
            C649710PTq c649710PTq = (C649710PTq) aLambdaS540S0200000_15.l1;
            C652880PcR c652880PcR2 = c652880PcR;
            C652160PbH c652160PbH = c652110PbC.LJIIIZ;
            if (c652160PbH != null && (c652160PbH.LIZ > 0 || c652160PbH.LIZIZ > c652880PcR2.LIZIZ)) {
                c649710PTq.LIZIZ.setVisibility(8);
            } else {
                c649710PTq.LIZIZ.setVisibility(0);
                c649710PTq.LIZIZ.setStartTime(c652880PcR2.LIZIZ);
                ViewGroup.LayoutParams layoutParams = c649710PTq.LIZIZ.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    Paint paint = lyricsDisplayConfig.LJIIJ;
                    String str = c652880PcR2.LIZLLL;
                    if (str == null) {
                        str = "";
                    }
                    marginLayoutParams.rightMargin = ((int) paint.measureText(str)) + C1621630sBy.LIZJ(4.0f);
                    marginLayoutParams.topMargin = C1621630sBy.LIZJ(9.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c649710PTq.LIZIZ, marginLayoutParams);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        CopyOnWriteArrayList<C652880PcR> copyOnWriteArrayList = ((C652110PbC) aLambdaS540S0200000_15.l0).LJIIIIZZ;
        ViewGroup.LayoutParams layoutParams = null;
        if (!copyOnWriteArrayList.isEmpty()) {
            LyricsDisplayConfig lyricsDisplayConfig = ((C652110PbC) aLambdaS540S0200000_15.l0).LIZLLL;
            ((KtvComponentUIWidget) aLambdaS540S0200000_15.l1).getClass();
            if (KtvComponentUIWidget.Kg()) {
                C652880PcR c652880PcR = copyOnWriteArrayList.get(0);
                KtvComponentUIWidget ktvComponentUIWidget = (KtvComponentUIWidget) aLambdaS540S0200000_15.l1;
                C652110PbC c652110PbC = (C652110PbC) aLambdaS540S0200000_15.l0;
                C652880PcR c652880PcR2 = c652880PcR;
                KtvComponentCountDownView ktvComponentCountDownView = ktvComponentUIWidget.U.LJIILJJIL;
                C652160PbH c652160PbH = c652110PbC.LJIIIZ;
                if (c652160PbH != null) {
                    int i = c652160PbH.LIZ;
                }
                if (ktvComponentCountDownView != null) {
                    ktvComponentCountDownView.setVisibility(0);
                    ktvComponentCountDownView.setStartTime(c652880PcR2.LIZIZ);
                    layoutParams = ktvComponentCountDownView.getLayoutParams();
                }
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    Paint paint = lyricsDisplayConfig.LJIIJ;
                    String str = c652880PcR2.LIZLLL;
                    if (str == null) {
                        str = "";
                    }
                    marginLayoutParams.rightMargin = (int) paint.measureText(str);
                    marginLayoutParams.topMargin = C1621630sBy.LIZJ(5.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(ktvComponentCountDownView, marginLayoutParams);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ((KtvThemeControl) aLambdaS540S0200000_15.l1).LIZIZ.setVisibility(8);
        ((KtvThemeControl) aLambdaS540S0200000_15.l1).LIZ.setVisibility(8);
        ViewGroup viewGroup = ((KtvThemeControl) aLambdaS540S0200000_15.l1).LIZJ;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(((KtvThemeControl) aLambdaS540S0200000_15.l1).LIZJ.getContext().getResources(), (Bitmap) aLambdaS540S0200000_15.l0);
        bitmapDrawable.setGravity(119);
        viewGroup.setBackground(bitmapDrawable);
        ((KtvThemeControl) aLambdaS540S0200000_15.l1).LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        ((KtvRoomViewModel) aLambdaS540S0200000_15.l1).ll1();
        ((KtvRoomViewModel) aLambdaS540S0200000_15.l1).ml1();
        KtvRoomViewModel ktvRoomViewModel = (KtvRoomViewModel) aLambdaS540S0200000_15.l1;
        KtvContext ktvContext = ktvRoomViewModel.d;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS540S0200000_15.l0;
        ((InterfaceC918970Zue) ktvContext.ol1().onValueChanged().as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(new AConsumerS93S0100000_5((Function1) new ALambdaS488S0200000_15(ktvRoomViewModel, lifecycleOwner, 110), 43));
        KtvRoomViewModel ktvRoomViewModel2 = (KtvRoomViewModel) aLambdaS540S0200000_15.l1;
        RxUtilKt.LIZIZ(ktvRoomViewModel2.d.Jl1(C0PT3.a), ktvRoomViewModel2.x);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        KtvMVInfo second;
        C654580PfB c654580PfB = (C654580PfB) aLambdaS540S0200000_15.l0;
        C650640PXf c650640PXf = c654580PfB.LIZ;
        ALambdaS488S0200000_15 aLambdaS488S0200000_15 = new ALambdaS488S0200000_15((OpusPreviewDialog) aLambdaS540S0200000_15.l1, c654580PfB, 114);
        c650640PXf.getClass();
        c650640PXf.a.LJ(aLambdaS488S0200000_15, false);
        Pair<Integer, KtvMVInfo> pair = ((OpusPreviewDialog) aLambdaS540S0200000_15.l1).selectedOpusPair;
        if (pair != null && (second = pair.getSecond()) != null) {
            OpusPreviewDialog opusPreviewDialog = (OpusPreviewDialog) aLambdaS540S0200000_15.l1;
            if (second.isOfficial()) {
                Function0<Unit> lastSelectedCb = opusPreviewDialog.getLastSelectedCb();
                if (lastSelectedCb != null) {
                    lastSelectedCb.invoke();
                }
                opusPreviewDialog.selectedOpusVh = null;
                opusPreviewDialog.selectedOpusPair = null;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disableRtcPhoneListener rtcPhoneStateListener call version=");
        sb.append(Build.VERSION.SDK_INT);
        C0P9S.LIZJ("AndroidAudioManager", StringBuilderCache.release(sb));
        boolean z = ((Context) aLambdaS540S0200000_15.l0).getSystemService("phone") instanceof TelephonyManager;
        AndroidAudioManager androidAudioManager = (AndroidAudioManager) aLambdaS540S0200000_15.l1;
        C642760P2x c642760P2x = androidAudioManager.LJIILLIIL;
        if (c642760P2x == null) {
            c642760P2x = new C642760P2x(((AndroidAudioManager) aLambdaS540S0200000_15.l1).LIZ, (Context) aLambdaS540S0200000_15.l0);
        }
        androidAudioManager.LJIILLIIL = c642760P2x;
        ((AndroidAudioManager) aLambdaS540S0200000_15.l1).LJIILLIIL = null;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        List<KtvMVInfo> list = (List) ((C650640PXf) aLambdaS540S0200000_15.l1).b.getValue();
        if (list != null && (!list.isEmpty())) {
            ((C650640PXf) aLambdaS540S0200000_15.l1).a.LIZ().setValue(list);
        }
        ArrayList<KtvMVInfo> arrayList = (ArrayList) ((C650640PXf) aLambdaS540S0200000_15.l1).c.getValue();
        if (arrayList != null && (!arrayList.isEmpty())) {
            ((C650640PXf) aLambdaS540S0200000_15.l1).a.LJIIJJI().setValue(arrayList);
        }
        Function2 function2 = (Function2) aLambdaS540S0200000_15.l0;
        if (function2 != null) {
            function2.invoke(null, Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        int i;
        int iLJIJI;
        C0P1X c0p1xLJIILL;
        ChorusCacheSyncConfig chorusCacheSyncConfig = new ChorusCacheSyncConfig();
        ChorusManager chorusManager = (ChorusManager) aLambdaS540S0200000_15.l1;
        ChorusCacheSyncMode chorusCacheSyncMode = (ChorusCacheSyncMode) aLambdaS540S0200000_15.l0;
        C0P1M c0p1mLIZIZ = C642490P1w.LIZIZ(chorusManager);
        if (c0p1mLIZIZ == null || (c0p1xLJIILL = c0p1mLIZIZ.LJIILL()) == null || (i = c0p1xLJIILL.LIZJ) < 5 || i > 30) {
            i = 15;
        }
        if (c0p1mLIZIZ == null || (iLJIJI = c0p1mLIZIZ.LJIJI()) < 500 || iLJIJI > 2500) {
            iLJIJI = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        }
        chorusCacheSyncConfig.setVideoFps(i);
        chorusCacheSyncConfig.setMaxCacheTimeMs(iLJIJI);
        chorusCacheSyncConfig.setMode(chorusCacheSyncMode);
        if (((ChorusCacheSyncMode) aLambdaS540S0200000_15.l0) == ChorusCacheSyncMode.CHORUS_CACHE_SYNC_MODE_CONSUMER) {
            ((ChorusManager) aLambdaS540S0200000_15.l1).LIZIZ = true;
        }
        InterfaceC642410P1o interfaceC642410P1oLJFF = C642490P1w.LJFF((ChorusManager) aLambdaS540S0200000_15.l1);
        if (interfaceC642410P1oLJFF != null) {
            interfaceC642410P1oLJFF.LJIL(chorusCacheSyncConfig, ((ChorusManager) aLambdaS540S0200000_15.l1).LJIIJJI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        String strLIZ = C0P31.LIZ((byte[]) aLambdaS540S0200000_15.l0).LIZ();
        if (strLIZ.length() != 0) {
            ClientMixChorusManager clientMixChorusManager = (ClientMixChorusManager) aLambdaS540S0200000_15.l1;
            try {
                if (new JSONObject(strLIZ).has("ktv_sei")) {
                    C642490P1w.LIZJ(clientMixChorusManager).LIZ(C0P31.LIZ(StringsKt__StringsJVMKt.encodeToByteArray(strLIZ)));
                    kotlin.Result.m1866constructorimpl(Unit.INSTANCE);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.l.liv92.km.im.ext4.chorus.ClientMixChorusManager$onClientMixedDataFrame$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#GuestBattleDebug# [handle] animation end: ");
        sb.append((C307220BuH) aLambdaS540S0200000_15.l0);
        ALogger.d("GuestBattleSeatAnimTask", StringBuilderCache.release(sb));
        Function0<Unit> function0 = ((C665310PwU) ((C307220BuH) aLambdaS540S0200000_15.l0)).LJI;
        if (function0 != null) {
            function0.invoke();
        }
        ((GuestBattleSeatAnimTask) aLambdaS540S0200000_15.l1).LIZIZ.LIZ(SeatAnimTaskState.IDLE);
        AbstractC667770Q1c abstractC667770Q1c = ((GuestBattleSeatAnimTask) aLambdaS540S0200000_15.l1).LIZ;
        if (abstractC667770Q1c != null) {
            abstractC667770Q1c.LIZIZ((C307220BuH) aLambdaS540S0200000_15.l0);
        }
        ((GuestBattleSeatAnimTask) aLambdaS540S0200000_15.l1).LJ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        int size = ((List) aLambdaS540S0200000_15.l0).size();
        for (int i = 0; i < size; i++) {
        }
        int size2 = ((List) aLambdaS540S0200000_15.l0).size();
        for (int i2 = 0; i2 < size2; i2++) {
            int i3 = ((C0P9K) ((List) aLambdaS540S0200000_15.l0).get(i2)).LIZIZ;
        }
        int size3 = ((List) aLambdaS540S0200000_15.l0).size();
        for (int i4 = 0; i4 < size3; i4++) {
        }
        int size4 = ((List) aLambdaS540S0200000_15.l0).size();
        for (int i5 = 0; i5 < size4; i5++) {
        }
        Iterator<C0P9P> it = ((ProfitRTCService) aLambdaS540S0200000_15.l1).b.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        try {
            C657270PjW c657270PjW = (C657270PjW) aLambdaS540S0200000_15.l1;
            Object obj = c657270PjW.l;
            CMTime cMTime = (CMTime) aLambdaS540S0200000_15.l0;
            synchronized (obj) {
                if (c657270PjW.k == null) {
                    CGSize cGSize = c657270PjW.f;
                    c657270PjW.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) cGSize.width, (int) cGSize.height, Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap = c657270PjW.k;
                Intrinsics.checkNotNull(bitmap);
                Canvas canvas = new Canvas(bitmap);
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                View view = c657270PjW.i;
                if (view != null) {
                    view.draw(canvas);
                }
                long timeSeconds = (long) (cMTime.getTimeSeconds() * 1000);
                InterfaceC653610Pdc interfaceC653610Pdc = c657270PjW.h;
                if (interfaceC653610Pdc != null) {
                    interfaceC653610Pdc.LJIIIIZZ(timeSeconds, false, null);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.ti.res2.ScrollLyricsViewResource$drawLyrics$1$3", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            String str = ((C657270PjW) aLambdaS540S0200000_15.l1).f1972t;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("imageAtTime main thread draw exception=");
            sb.append(Log.getStackTraceString(e));
            String strRelease = StringBuilderCache.release(sb);
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(" :");
            sb2.append(strRelease);
            sb2.append(", invoke class :");
            sb2.append(C657270PjW.class.getSimpleName());
            ALogger.e(strLIZIZ, StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$48(kotlin.jvm.internal.ALambdaS540S0200000_15 r9) {
        /*
            java.lang.Object r0 = r9.l1
            com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget r0 = (com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget) r0
            X.0PSh r0 = r0.n
            r2 = 0
            if (r0 == 0) goto Ld
            X.0PVZ r2 = r0.getCurState()
        Ld:
            boolean r0 = r2 instanceof X.C0PW9
            if (r0 == 0) goto L73
            X.0PW9 r2 = (X.C0PW9) r2
            if (r2 == 0) goto L73
            boolean r0 = r2 instanceof X.C0PWE
            if (r0 != 0) goto L73
            com.bytedance.android.livesdk.message.model.MusicPanel r0 = r2.LIZIZ()
            if (r0 == 0) goto Lab
            long r7 = r0.getMusicId()
        L23:
            X.0PV9 r1 = X.C0PV9.LIZ
            com.bytedance.android.livesdk.message.model.MusicPanel r0 = r2.LIZIZ
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r0.getMusic()
            r1.getClass()
            boolean r4 = X.C0PV9.LIZLLL(r0)
            java.lang.Object r1 = r9.l0
            X.0PbC r1 = (X.C652110PbC) r1
            boolean r0 = r1 instanceof X.C650370PWe
            if (r0 == 0) goto La8
            X.0PWe r1 = (X.C650370PWe) r1
            if (r1 == 0) goto La8
            long r5 = r1.LJIILIIL
        L40:
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 != 0) goto L73
            java.lang.Object r0 = r9.l1
            com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget r0 = (com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget) r0
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = r0.S
            boolean r0 = r0.Fl1()
            if (r0 == 0) goto L5b
            X.0Aaa r0 = X.C307620Buv.f
            r0.getClass()
            boolean r0 = X.C269530Aaa.LIZLLL()
            if (r0 == 0) goto L6c
        L5b:
            X.0Aaa r0 = X.C307620Buv.f
            r0.getClass()
            boolean r0 = X.C269530Aaa.LIZLLL()
            if (r0 == 0) goto L76
            boolean r0 = X.C269530Aaa.LJ()
            if (r0 == 0) goto L76
        L6c:
            java.lang.Object r0 = r9.l1
            com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget r0 = (com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget) r0
            r0.Uh(r4)
        L73:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L76:
            boolean r0 = r2 instanceof X.C0PWA
            if (r0 == 0) goto L73
            r0 = r2
            X.0PWA r0 = (X.C0PWA) r0
            X.0PV8 r0 = r0.LIZJ
            if (r0 == 0) goto L73
            boolean r1 = r0.LJJIJLIJ()
            r0 = 1
            if (r1 != r0) goto L73
            java.lang.Object r1 = r9.l1
            com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget r1 = (com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget) r1
            boolean r0 = r1.h
            if (r0 == 0) goto L94
            r1.Uh(r4)
            goto L73
        L94:
            com.bytedance.android.livesdk.message.model.MusicPanel r3 = r2.LIZIZ()
            if (r3 == 0) goto L73
            java.lang.Object r2 = r9.l1
            com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget r2 = (com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget) r2
            kotlin.jvm.internal.ALambdaS128S0110000_15 r1 = new kotlin.jvm.internal.ALambdaS128S0110000_15
            r0 = 4
            r1.<init>(r2, r4, r0)
            r2.Xh(r3, r1)
            goto L73
        La8:
            r5 = -1
            goto L40
        Lab:
            r7 = 0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS540S0200000_15.invoke$48(kotlin.jvm.internal.ALambdaS540S0200000_15):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$41(kotlin.jvm.internal.ALambdaS540S0200000_15 r6) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS540S0200000_15.invoke$41(kotlin.jvm.internal.ALambdaS540S0200000_15):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$73(kotlin.jvm.internal.ALambdaS540S0200000_15 r15) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS540S0200000_15.invoke$73(kotlin.jvm.internal.ALambdaS540S0200000_15):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS540S0200000_15 aLambdaS540S0200000_15) {
        if (((ChorusVideoSinkManager) aLambdaS540S0200000_15.l1).LIZIZ.LIZLLL()) {
            ChorusVideoSinkManager chorusVideoSinkManager = (ChorusVideoSinkManager) aLambdaS540S0200000_15.l1;
            List<String> list = chorusVideoSinkManager.LIZJ;
            String[] strArr = (String[]) aLambdaS540S0200000_15.l0;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                String str = (String) next;
                if (!ArraysKt___ArraysKt.contains(strArr, str) && C642490P1w.LJIIIIZZ(chorusVideoSinkManager, str)) {
                    arrayList.add(next);
                }
            }
            ChorusVideoSinkManager chorusVideoSinkManager2 = (ChorusVideoSinkManager) aLambdaS540S0200000_15.l1;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                chorusVideoSinkManager2.LIZ((String) it2.next());
            }
            String[] strArr2 = (String[]) aLambdaS540S0200000_15.l0;
            ChorusVideoSinkManager chorusVideoSinkManager3 = (ChorusVideoSinkManager) aLambdaS540S0200000_15.l1;
            ArrayList arrayList2 = new ArrayList();
            for (String str2 : strArr2) {
                if (!((ArrayList) chorusVideoSinkManager3.LIZJ).contains(str2) && C642490P1w.LJIIIIZZ(chorusVideoSinkManager3, str2)) {
                    arrayList2.add(str2);
                }
            }
            ChorusVideoSinkManager chorusVideoSinkManager4 = (ChorusVideoSinkManager) aLambdaS540S0200000_15.l1;
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                String str3 = (String) it3.next();
                chorusVideoSinkManager4.getClass();
                RemoteStreamKey remoteStreamKey = new RemoteStreamKey(C642490P1w.LJ(chorusVideoSinkManager4), str3, StreamIndex.STREAM_INDEX_MAIN);
                RemoteVideoSinkConfig remoteVideoSinkConfig = new RemoteVideoSinkConfig();
                remoteVideoSinkConfig.pixelFormat = (VideoPixelFormat) chorusVideoSinkManager4.LJ.getValue();
                InterfaceC642410P1o interfaceC642410P1oLJFF = C642490P1w.LJFF(chorusVideoSinkManager4);
                if (interfaceC642410P1oLJFF != null) {
                    interfaceC642410P1oLJFF.LJJ(remoteStreamKey, null, remoteVideoSinkConfig);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("multi_chorus_livelink setRemoteVideoSink to null, interactId: ");
                sb.append(str3);
                C0P9S.LIZ("ChorusVideoSinkManager", StringBuilderCache.release(sb));
            }
            ((ArrayList) ((ChorusVideoSinkManager) aLambdaS540S0200000_15.l1).LIZJ).clear();
            CollectionsKt__MutableCollectionsKt.addAll(((ChorusVideoSinkManager) aLambdaS540S0200000_15.l1).LIZJ, (String[]) aLambdaS540S0200000_15.l0);
            C0P9S.LIZ("ChorusVideoSinkManager", "multi_chorus_livelink onSyncedUsersChanged uids: " + ArraysKt___ArraysKt.toList((String[]) aLambdaS540S0200000_15.l0));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x030a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$67(kotlin.jvm.internal.ALambdaS540S0200000_15 r14) {
        /*
            Method dump skipped, instructions count: 794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS540S0200000_15.invoke$67(kotlin.jvm.internal.ALambdaS540S0200000_15):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(Object obj, LinkManager linkManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = obj;
        this.l1 = linkManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS540S0200000_15(List list, List<Integer> list2, List<Integer> list3) {
        super(0);
        this.$t = list3;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(Context context, LiveExternalByteSinkManager liveExternalByteSinkManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = liveExternalByteSinkManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(C656510PiI c656510PiI, C654700PfN c654700PfN, int i) {
        super(0);
        this.$t = i;
        this.l0 = c656510PiI;
        this.l1 = c654700PfN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(Context context, AndroidAudioManager androidAudioManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = androidAudioManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS540S0200000_15(HSImageView hSImageView, HSImageView hSImageView2, ObservableEmitter<Unit> observableEmitter) {
        super(0);
        this.$t = observableEmitter;
        this.l0 = hSImageView;
        this.l1 = hSImageView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(byte[] bArr, ClientMixChorusManager clientMixChorusManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = bArr;
        this.l1 = clientMixChorusManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS540S0200000_15(C652110PbC c652110PbC, C649710PTq c649710PTq, int i) {
        super(0);
        this.$t = i;
        this.l0 = c652110PbC;
        this.l1 = c649710PTq;
    }
}
