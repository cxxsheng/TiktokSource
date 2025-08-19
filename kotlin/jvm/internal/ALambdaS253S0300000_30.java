package kotlin.jvm.internal;

import X.AbstractC1438480nQZ;
import X.AbstractC1438560nQh;
import X.AbstractC1444290nZw;
import X.C01OS;
import X.C04YG;
import X.C0B36;
import X.C0UMA;
import X.C12M5;
import X.C1417220msH;
import X.C1417240msJ;
import X.C1419580mw5;
import X.C1420880myB;
import X.C1425190n58;
import X.C1427070n8A;
import X.C1427090n8C;
import X.C1427400n8h;
import X.C1427410n8i;
import X.C1427530n8u;
import X.C1428350nAE;
import X.C1430440nDb;
import X.C1430450nDc;
import X.C1430480nDf;
import X.C1430760nE7;
import X.C1438460nQX;
import X.C1438490nQa;
import X.C1438500nQb;
import X.C1438510nQc;
import X.C1438520nQd;
import X.C1438550nQg;
import X.C1438570nQi;
import X.C1438580nQj;
import X.C1438590nQk;
import X.C1438600nQl;
import X.C1444500naH;
import X.C1446570ndc;
import X.C1448330ngS;
import X.C1452530nnE;
import X.C1456510nte;
import X.C1465310o7q;
import X.C1465560o8F;
import X.C1465830o8g;
import X.C1467750oBm;
import X.C1469530oEe;
import X.C1469540oEf;
import X.C1470520oGF;
import X.C1470640oGR;
import X.C1471910oIU;
import X.C1473370oKq;
import X.C1474100oM1;
import X.C1476950oQc;
import X.C1483580obJ;
import X.C1484900odR;
import X.C1484920odT;
import X.C1484930odU;
import X.C1621630sBy;
import X.C18485075s;
import X.C20675715oe;
import X.C265080AKh;
import X.C268930AZc;
import X.C274780Aj3;
import X.C828130WTw;
import X.C941030aUE;
import X.C945150aas;
import X.InterfaceC1162204Zt;
import X.InterfaceC1416530mrA;
import X.InterfaceC1423370n2C;
import X.InterfaceC1423380n2D;
import X.InterfaceC1424630n4E;
import X.InterfaceC1432340nGf;
import X.InterfaceC639450Ovs;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS440S0100000_6;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.annie.protobuf.ExternalProtobufShrinkConfigs;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.monitor.MonitorCenter;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.live.api.IRoomIntroLabel;
import com.bytedance.android.live.base.model.message.IRoomIntroMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.LiveTypeButton;
import com.bytedance.android.live.broadcast.api.gamepromote.GameBizMode;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.api.monitor.game.FloatWindowTrace;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer.GameCpMessageObserver;
import com.bytedance.android.live.broadcast.dialog.AnnounceChooseDialog;
import com.bytedance.android.live.broadcast.live.streampage.listener.OnRoomBindInternalListener;
import com.bytedance.android.live.broadcast.model.PreInitState;
import com.bytedance.android.live.broadcast.preview.v2.component.comp.afterview.PreviewBlockInfoWidget;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceChooseViewModel;
import com.bytedance.android.live.broadcast.widget.PreviewDouPlusWidget;
import com.bytedance.android.live.broadcast.widget.PreviewStickerWidget;
import com.bytedance.android.live.broadcast.widget.StartLiveWidget;
import com.bytedance.android.live.broadcast.widget.livepreview.PreviewLiveGuideWidget;
import com.bytedance.android.live.broadcastgame.AudienceMagicBoxBehavior;
import com.bytedance.android.live.broadcastgame.opengame.lynx.LynxOpenPlugin;
import com.bytedance.android.live.broadcastgame.opengame.message.AnchorGameMessageChannel;
import com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethodUsingCryptData;
import com.bytedance.android.live.broadcastgame.opengame.panel.FullScreenOpenPanel;
import com.bytedance.android.live.broadcastgame.opengame.panel.PanelType;
import com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService;
import com.bytedance.android.live.broadcastgame.opengame.service.AudienceMiniGameIntroCardService;
import com.bytedance.android.live.broadcastgame.openplatform.miniapp.card.IntroduceCardWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.BaseAnimatorListener;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.api.GetInteractStickerInfoResponse;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.api.NotifyInteractStickerInUseResponse;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.composer.LiveComposerManagerB;
import com.bytedance.android.live.effect.sticker.presenter.LiveCommonInteractStickerManager;
import com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.LiveStickerDialogV2;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel;
import com.bytedance.android.live.effect.utils.LiveAnchorBeautifyLogHelper;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.lynx.api.IOpenLynxComponent;
import com.bytedance.android.live.messagewindow.business.presenter.BottomRightCommonCardPresenter;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductJumpSetting;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.GetPresetCardResponse;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingsInfo;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.TextPosterHelper;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.LiveAnchorShelfContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.AudienceExplainCardContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.AudienceExplainCardWidget;
import com.bytedance.android.live.openplatform.impl.miniappcommon.api.response.GetShelfInfoResponse;
import com.bytedance.android.live.openplatform.impl.minigameanchor.mount.LiveMgMountContextService;
import com.bytedance.android.live.openplatform.impl.minigameaudience.toolbar.CandyToolbarContextService;
import com.bytedance.android.live.room.share.jsbridge.ShareLiveMethod;
import com.bytedance.android.live.uikit.rtl.AutoRTLTextView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.android.livehostapi.business.depend.share.LiveWebShareParams;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.OpenStickerSelectPanelEvent;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.componentv2.ComponentState;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.componentv2.GameStickerWebComponentV2;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.WishFinishMessage;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.StartTalkRoomMatchActionHandler;
import com.bytedance.android.livesdk.widget.Break;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.bytedance.android.livesdk.widget.WishFinishGestureWidget;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.gamecp.AnchorFloatBallGamePromoteNoticeData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.lynx.tasm.navigator.LynxRoute;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.initialize.DefaultAnnieXActionService;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.external.AVDraftServiceImpl;
import com.ss.android.ugc.aweme.login.LoginUtilsServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS253S0300000_30 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS253S0300000_30(C1427070n8A c1427070n8A, C1427090n8C c1427090n8C, CallContext callContext, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1427070n8A;
        this.l1 = c1427090n8C;
        this.l0 = callContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS253S0300000_30(InterfaceC1432340nGf interfaceC1432340nGf, LiveComposerManagerB liveComposerManagerB, IFetchEffectListener iFetchEffectListener, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC1432340nGf;
        this.l2 = liveComposerManagerB;
        this.l0 = iFetchEffectListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS253S0300000_30(C1444500naH c1444500naH, C1444500naH c1444500naH2, LiveTypeButton liveTypeButton, List<LiveTypeButton> list) {
        super(1);
        this.$t = list;
        this.l2 = c1444500naH;
        this.l1 = c1444500naH2;
        this.l0 = liveTypeButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS253S0300000_30(Context context, StartTalkRoomMatchActionHandler startTalkRoomMatchActionHandler, C1419580mw5 c1419580mw5, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l2 = startTalkRoomMatchActionHandler;
        this.l1 = c1419580mw5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS253S0300000_30(GameCpMessageObserver gameCpMessageObserver, C1456510nte c1456510nte, AnchorFloatBallGamePromoteNoticeData anchorFloatBallGamePromoteNoticeData, int i) {
        super(1);
        this.$t = i;
        this.l2 = gameCpMessageObserver;
        this.l1 = c1456510nte;
        this.l0 = anchorFloatBallGamePromoteNoticeData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS253S0300000_30(PreviewBlockInfoWidget previewBlockInfoWidget, RoomCreateInfo.BlockDetail blockDetail, TextView textView, int i) {
        super(1);
        this.$t = i;
        this.l2 = previewBlockInfoWidget;
        this.l0 = blockDetail;
        this.l1 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS253S0300000_30(AnnounceChooseViewModel announceChooseViewModel, AnnounceChooseViewModel announceChooseViewModel2, AnnounceChooseDialog announceChooseDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = announceChooseViewModel;
        this.l1 = announceChooseViewModel2;
        this.l2 = announceChooseDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS253S0300000_30(PreviewDouPlusWidget previewDouPlusWidget, PreviewDouPlusWidget previewDouPlusWidget2, HashMap<String, String> map, C1448330ngS c1448330ngS) {
        super(1);
        this.$t = c1448330ngS;
        this.l2 = previewDouPlusWidget;
        this.l1 = previewDouPlusWidget2;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS253S0300000_30(PreviewStickerWidget previewStickerWidget, PreviewStickerWidget previewStickerWidget2, Sticker sticker, Function1<? super IBaseUser, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = previewStickerWidget;
        this.l1 = previewStickerWidget2;
        this.l0 = sticker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS253S0300000_30(LynxOpenPlugin lynxOpenPlugin, LynxRoute lynxRoute, IOpenLynxComponent iOpenLynxComponent, int i) {
        super(1);
        this.$t = i;
        this.l2 = lynxOpenPlugin;
        this.l1 = lynxRoute;
        this.l0 = iOpenLynxComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS253S0300000_30(AnchorGameMessageChannel anchorGameMessageChannel, AnchorGameMessageChannel anchorGameMessageChannel2, Function3<? super Boolean, ? super String, ? super Boolean, Unit> function3, C1465830o8g c1465830o8g) {
        super(1);
        this.$t = c1465830o8g;
        this.l2 = anchorGameMessageChannel;
        this.l1 = anchorGameMessageChannel2;
        this.l0 = function3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS253S0300000_30(BaseOpenMethodUsingCryptData baseOpenMethodUsingCryptData, BaseOpenMethodUsingCryptData<P> baseOpenMethodUsingCryptData2, P p, CallContext callContext) {
        super(1);
        this.$t = callContext;
        this.l2 = baseOpenMethodUsingCryptData;
        this.l1 = baseOpenMethodUsingCryptData2;
        this.l0 = p;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS253S0300000_30(FullScreenOpenPanel fullScreenOpenPanel, PanelType panelType, PanelType panelType2, int i) {
        super(1);
        this.$t = i;
        this.l2 = fullScreenOpenPanel;
        this.l1 = panelType;
        this.l0 = panelType2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS253S0300000_30(IntroduceCardWidget introduceCardWidget, IntroduceCardWidget<C828130WTw> introduceCardWidget2, AudienceMiniGameIntroCardService audienceMiniGameIntroCardService, C828130WTw c828130WTw) {
        super(1);
        this.$t = c828130WTw;
        this.l1 = introduceCardWidget;
        this.l2 = introduceCardWidget2;
        this.l0 = audienceMiniGameIntroCardService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS253S0300000_30(LiveCommonInteractStickerManager liveCommonInteractStickerManager, Sticker sticker, InterfaceC1423380n2D interfaceC1423380n2D, int i) {
        super(1);
        this.$t = i;
        this.l2 = liveCommonInteractStickerManager;
        this.l1 = sticker;
        this.l0 = interfaceC1423380n2D;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS253S0300000_30(LiveStickerDialogV2 liveStickerDialogV2, C1427530n8u c1427530n8u, InsertStickerInfo insertStickerInfo, int i) {
        super(1);
        this.$t = i;
        this.l2 = liveStickerDialogV2;
        this.l1 = c1427530n8u;
        this.l0 = insertStickerInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS253S0300000_30(LiveAnchorBeautifyLogHelper liveAnchorBeautifyLogHelper, LiveAnchorBeautifyLogHelper liveAnchorBeautifyLogHelper2, Sticker sticker, HashMap<String, String> map) {
        super(1);
        this.$t = map;
        this.l2 = liveAnchorBeautifyLogHelper;
        this.l1 = liveAnchorBeautifyLogHelper2;
        this.l0 = sticker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS253S0300000_30(ExplainCardSettingContextService explainCardSettingContextService, ShelfInfo shelfInfo, C1470640oGR c1470640oGR, int i) {
        super(1);
        this.$t = i;
        this.l2 = explainCardSettingContextService;
        this.l1 = shelfInfo;
        this.l0 = c1470640oGR;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS253S0300000_30(AudienceExplainCardWidget audienceExplainCardWidget, AudienceExplainCardWidget<C1470520oGF> audienceExplainCardWidget2, AudienceExplainCardContextService audienceExplainCardContextService, ShelfInfo shelfInfo) {
        super(1);
        this.$t = shelfInfo;
        this.l1 = audienceExplainCardWidget;
        this.l2 = audienceExplainCardWidget2;
        this.l0 = audienceExplainCardContextService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS253S0300000_30(ShareLiveMethod shareLiveMethod, LiveWebShareParams liveWebShareParams, C20675715oe c20675715oe, int i) {
        super(1);
        this.$t = i;
        this.l2 = shareLiveMethod;
        this.l0 = liveWebShareParams;
        this.l1 = c20675715oe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS253S0300000_30(GameStickerWebComponentV2 gameStickerWebComponentV2, GameStickerWebComponentV2 gameStickerWebComponentV22, Function3<? super View, ? super Integer, ? super String, Unit> function3, Function2<? super Integer, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l2 = gameStickerWebComponentV2;
        this.l1 = gameStickerWebComponentV22;
        this.l0 = function3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS253S0300000_30(StartTalkRoomMatchActionHandler startTalkRoomMatchActionHandler, Context context, C1419580mw5 c1419580mw5, int i) {
        super(1);
        this.$t = i;
        this.l2 = startTalkRoomMatchActionHandler;
        this.l0 = context;
        this.l1 = c1419580mw5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS253S0300000_30(WishFinishGestureWidget wishFinishGestureWidget, Ref.BooleanRef booleanRef, WishFinishMessage wishFinishMessage, int i) {
        super(1);
        this.$t = i;
        this.l2 = wishFinishGestureWidget;
        this.l1 = booleanRef;
        this.l0 = wishFinishMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS253S0300000_30(Sticker sticker, LiveCommonInteractStickerManager liveCommonInteractStickerManager, InterfaceC1423370n2C interfaceC1423370n2C, int i) {
        super(1);
        this.$t = i;
        this.l1 = sticker;
        this.l2 = liveCommonInteractStickerManager;
        this.l0 = interfaceC1423370n2C;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS253S0300000_30(AnchorFloatBallGamePromoteNoticeData anchorFloatBallGamePromoteNoticeData, C1456510nte c1456510nte, GameCpMessageObserver gameCpMessageObserver, int i) {
        super(1);
        this.$t = i;
        this.l0 = anchorFloatBallGamePromoteNoticeData;
        this.l1 = c1456510nte;
        this.l2 = gameCpMessageObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS253S0300000_30(Room room, OnRoomBindInternalListener onRoomBindInternalListener, InterfaceC639450Ovs interfaceC639450Ovs, int i) {
        super(1);
        this.$t = i;
        this.l1 = room;
        this.l2 = onRoomBindInternalListener;
        this.l0 = interfaceC639450Ovs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS253S0300000_30(DefaultAnnieXActionService defaultAnnieXActionService, Context context, C1430480nDf c1430480nDf, int i) {
        super(1);
        this.$t = i;
        this.l2 = defaultAnnieXActionService;
        this.l1 = context;
        this.l0 = c1430480nDf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS253S0300000_30(List list, List<? extends IRoomIntroLabel> list2, IRoomIntroMessage iRoomIntroMessage, User user) {
        super(1);
        this.$t = user;
        this.l1 = list;
        this.l2 = list2;
        this.l0 = iRoomIntroMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS253S0300000_30(Function1 function1, Function1<? super C1465830o8g, Unit> function12, AudienceMagicBoxBehavior audienceMagicBoxBehavior, Function1<? super Throwable, Unit> function13) {
        super(1);
        this.$t = function13;
        this.l1 = function1;
        this.l2 = function12;
        this.l0 = audienceMagicBoxBehavior;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS253S0300000_30(Function1 function1, Function1<? super LiveDialogFragment, Unit> function12, LiveEffectScene liveEffectScene, OpenStickerSelectPanelEvent openStickerSelectPanelEvent) {
        super(1);
        this.$t = openStickerSelectPanelEvent;
        this.l0 = function1;
        this.l2 = function12;
        this.l1 = liveEffectScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS253S0300000_30(Function1 function1, Function1<? super String, Unit> function12, LiveAnchorShelfContextService liveAnchorShelfContextService, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = function1;
        this.l2 = function12;
        this.l0 = liveAnchorShelfContextService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS253S0300000_30(Function1 function1, Function1<? super String, Unit> function12, CandyToolbarContextService candyToolbarContextService, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = function1;
        this.l2 = function12;
        this.l0 = candyToolbarContextService;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS253S0300000_30(kotlin.jvm.internal.Ref.BooleanRef r3, kotlin.jvm.internal.Ref.BooleanRef r4, com.bytedance.android.live.broadcast.widget.StartLiveWidget r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            int r6 = 12 - r6
            if (r6 == 0) goto L12
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r1.l2 = r5
            r0 = 1
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r1.l2 = r5
            r0 = 1
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS253S0300000_30.<init>(kotlin.jvm.internal.Ref$BooleanRef, kotlin.jvm.internal.Ref$BooleanRef, com.bytedance.android.live.broadcast.widget.StartLiveWidget, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS253S0300000_30(JSONObject jSONObject, AnchorGameMessageChannel anchorGameMessageChannel, Integer num, int i) {
        super(1);
        this.$t = i;
        this.l0 = jSONObject;
        this.l2 = anchorGameMessageChannel;
        this.l1 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS253S0300000_30(JSONObject jSONObject, AnchorShelfContextService anchorShelfContextService, ExplainCardSettingsInfo explainCardSettingsInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = jSONObject;
        this.l2 = anchorShelfContextService;
        this.l0 = explainCardSettingsInfo;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        ((C1427070n8A) aLambdaS253S0300000_30.l2).LJIIIIZZ((C1427090n8C) aLambdaS253S0300000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        ((C1444500naH) aLambdaS253S0300000_30.l2).LIZLLL(((List) aLambdaS253S0300000_30.l0).size(), Intrinsics.areEqual((AbstractC1444290nZw) obj, ((LiveTypeButton) aLambdaS253S0300000_30.l1).getTitleType()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        C1465830o8g it = (C1465830o8g) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AudienceMagicBoxBehavior) aLambdaS253S0300000_30.l2).LIZLLL(it, (Function0) aLambdaS253S0300000_30.l0, (Function1) aLambdaS253S0300000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        final Effect effect = (Effect) obj;
        Intrinsics.checkNotNullParameter(effect, "effect");
        final InterfaceC1432340nGf interfaceC1432340nGf = (InterfaceC1432340nGf) aLambdaS253S0300000_30.l1;
        final LiveComposerManagerB liveComposerManagerB = (LiveComposerManagerB) aLambdaS253S0300000_30.l2;
        final IFetchEffectListener iFetchEffectListener = (IFetchEffectListener) aLambdaS253S0300000_30.l0;
        return Observable.create(new ObservableOnSubscribe() { // from class: X.0nLr
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<Pair<Effect, Sticker>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                if (interfaceC1432340nGf.x4(effect)) {
                    Effect effect2 = effect;
                    emitter.onNext(TuplesKt.to(effect2, C1434660nKP.LIZIZ(effect2)));
                    emitter.onComplete();
                } else {
                    EffectManager effectManager = C1435430nLe.LIZ(liveComposerManagerB.LIZ).getEffectManager();
                    Effect effect3 = effect;
                    Intrinsics.checkNotNull(effect3);
                    final IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                    final Effect effect4 = effect;
                    effectManager.fetchEffect(effect3, new IFetchEffectListener() { // from class: X.0GAj
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onStart(Effect effect5) {
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(Effect effect5) {
                            Effect effect6 = effect5;
                            if (effect6 == null) {
                                Exception exc = new Exception("effect is null");
                                emitter.onError(exc);
                                IFetchEffectListener iFetchEffectListener3 = iFetchEffectListener2;
                                if (iFetchEffectListener3 != null) {
                                    iFetchEffectListener3.onFail(effect6, new ExceptionResult(exc));
                                    return;
                                }
                                return;
                            }
                            ObservableEmitter<Pair<Effect, Sticker>> observableEmitter = emitter;
                            Effect effect7 = effect4;
                            observableEmitter.onNext(TuplesKt.to(effect7, C1434660nKP.LIZIZ(effect7)));
                            emitter.onComplete();
                        }

                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onFail(Effect effect5, ExceptionResult e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            emitter.onError(e.getException());
                            IFetchEffectListener iFetchEffectListener3 = iFetchEffectListener2;
                            if (iFetchEffectListener3 != null) {
                                iFetchEffectListener3.onFail(effect5, e);
                            }
                        }
                    });
                }
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        LiveAnchorBeautifyLogHelper liveAnchorBeautifyLogHelper = (LiveAnchorBeautifyLogHelper) aLambdaS253S0300000_30.l2;
        liveAnchorBeautifyLogHelper.LJIILJJIL(LiveAnchorBeautifyLogHelper.Companion.AnchorBeautifyLogEventType.EFFECTIVE_USE, liveAnchorBeautifyLogHelper.LJIIIIZZ((Sticker) aLambdaS253S0300000_30.l1, (HashMap) aLambdaS253S0300000_30.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        LiveAnchorBeautifyLogHelper liveAnchorBeautifyLogHelper = (LiveAnchorBeautifyLogHelper) aLambdaS253S0300000_30.l2;
        liveAnchorBeautifyLogHelper.LJIILJJIL(LiveAnchorBeautifyLogHelper.Companion.AnchorBeautifyLogEventType.SELECT, liveAnchorBeautifyLogHelper.LJIIIIZZ((Sticker) aLambdaS253S0300000_30.l1, (HashMap) aLambdaS253S0300000_30.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        ((ExplainCardSettingContextService) aLambdaS253S0300000_30.l2).LJII((ShelfInfo) aLambdaS253S0300000_30.l1, (C1470640oGR) aLambdaS253S0300000_30.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        ((ShareLiveMethod) aLambdaS253S0300000_30.l2).LJIIJ(((LiveWebShareParams) aLambdaS253S0300000_30.l0).LJIL(), (C20675715oe) aLambdaS253S0300000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        ((ShareLiveMethod) aLambdaS253S0300000_30.l2).LJIIJ(((LiveWebShareParams) aLambdaS253S0300000_30.l0).LJIL(), (C20675715oe) aLambdaS253S0300000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        ((StartTalkRoomMatchActionHandler) aLambdaS253S0300000_30.l2).onLoginSuccess((Context) aLambdaS253S0300000_30.l0, (C1419580mw5) aLambdaS253S0300000_30.l1);
        Disposable disposable = ((StartTalkRoomMatchActionHandler) aLambdaS253S0300000_30.l2).mDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        ((StartTalkRoomMatchActionHandler) aLambdaS253S0300000_30.l2).startMatch((Context) aLambdaS253S0300000_30.l0, (C1419580mw5) aLambdaS253S0300000_30.l1, null);
        ((StartTalkRoomMatchActionHandler) aLambdaS253S0300000_30.l2).mCheckPermissionDisposable.dispose();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        ((StartTalkRoomMatchActionHandler) aLambdaS253S0300000_30.l2).startMatch((Context) aLambdaS253S0300000_30.l0, (C1419580mw5) aLambdaS253S0300000_30.l1, null);
        ((StartTalkRoomMatchActionHandler) aLambdaS253S0300000_30.l2).mCheckPermissionDisposable.dispose();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        Map.Entry it = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Pair(it.getKey(), ((ExternalProtobufShrinkConfigs) aLambdaS253S0300000_30.l2).LIZ((C1438460nQX) it.getValue(), (Map) aLambdaS253S0300000_30.l0, (Map) aLambdaS253S0300000_30.l1, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        boolean z;
        LiveMode liveMode = (LiveMode) obj;
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        C1444500naH c1444500naH = (C1444500naH) aLambdaS253S0300000_30.l2;
        if (liveMode == ((LiveTypeButton) aLambdaS253S0300000_30.l1).getLiveMode()) {
            z = true;
        } else {
            z = false;
        }
        c1444500naH.LIZLLL(((List) aLambdaS253S0300000_30.l0).size(), z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        boolean z;
        C945150aas it = (C945150aas) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS253S0300000_30.l0;
        Ref.BooleanRef booleanRef2 = (Ref.BooleanRef) aLambdaS253S0300000_30.l1;
        StartLiveWidget startLiveWidget = (StartLiveWidget) aLambdaS253S0300000_30.l2;
        int i = StartLiveWidget.I;
        if (it.LIZJ != null) {
            z = true;
        } else {
            z = false;
        }
        booleanRef.element = z;
        StartLiveWidget.Ci(booleanRef2, booleanRef, startLiveWidget);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        boolean z;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS253S0300000_30.l1;
        Ref.BooleanRef booleanRef2 = (Ref.BooleanRef) aLambdaS253S0300000_30.l0;
        StartLiveWidget startLiveWidget = (StartLiveWidget) aLambdaS253S0300000_30.l2;
        int i = StartLiveWidget.I;
        if (it.length() >= 5) {
            z = true;
        } else {
            z = false;
        }
        booleanRef.element = z;
        StartLiveWidget.Ci(booleanRef, booleanRef2, startLiveWidget);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        C1476950oQc addTask = (C1476950oQc) obj;
        Intrinsics.checkNotNullParameter(addTask, "$this$addTask");
        IntroduceCardWidget introduceCardWidget = (IntroduceCardWidget) aLambdaS253S0300000_30.l1;
        introduceCardWidget.LIZLLL(0L, new ALambdaS149S0400000_30((AudienceMiniGameIntroCardService) aLambdaS253S0300000_30.l2, (AudienceMiniGameIntroCardService) aLambdaS253S0300000_30.l0, (C828130WTw) introduceCardWidget, (IntroduceCardWidget<C828130WTw>) addTask, (C1476950oQc) 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        Map.Entry it = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Pair(it.getKey(), ((com.bytedance.android.live.browser.jsbridge.protobuf.ExternalProtobufShrinkConfigs) aLambdaS253S0300000_30.l2).LIZ((C1438550nQg) it.getValue(), (Map) aLambdaS253S0300000_30.l0, (Map) aLambdaS253S0300000_30.l1, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        ((LiveCommonInteractStickerManager) aLambdaS253S0300000_30.l2).LIZIZ.put(Long.valueOf(((Sticker) aLambdaS253S0300000_30.l1).getId()), ((GetInteractStickerInfoResponse) c1430760nE7.data).getResultJson());
        InterfaceC1423380n2D interfaceC1423380n2D = (InterfaceC1423380n2D) aLambdaS253S0300000_30.l0;
        ((Sticker) aLambdaS253S0300000_30.l1).getId();
        interfaceC1423380n2D.onInfo(((GetInteractStickerInfoResponse) c1430760nE7.data).getResultJson());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        Class it = (Class) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LiveStickerDialogV2 liveStickerDialogV2 = (LiveStickerDialogV2) aLambdaS253S0300000_30.l2;
        return new StickerDataViewModel(liveStickerDialogV2.type, liveStickerDialogV2.liveEffectScene, liveStickerDialogV2.panel, liveStickerDialogV2.dataConfig, liveStickerDialogV2.specialTabList, liveStickerDialogV2.enableSecondaryTab, (C1427530n8u) aLambdaS253S0300000_30.l1, (InsertStickerInfo) aLambdaS253S0300000_30.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        ToastUtil.centerToast("实名验证成功");
        ((StartTalkRoomMatchActionHandler) aLambdaS253S0300000_30.l2).startMatch((Context) aLambdaS253S0300000_30.l0, (C1419580mw5) aLambdaS253S0300000_30.l1, "verify_page");
        CompositeDisposable compositeDisposable = ((StartTalkRoomMatchActionHandler) aLambdaS253S0300000_30.l2).mCheckPermissionDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        PreInitState preInitState = (PreInitState) obj;
        if (preInitState != null) {
            int i = C1446570ndc.LIZ[preInitState.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    ((Function0) aLambdaS253S0300000_30.l1).invoke();
                }
            } else {
                ((Function1) aLambdaS253S0300000_30.l2).invoke(((InterfaceC1162204Zt) aLambdaS253S0300000_30.l0).getValue());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        ((PreviewStickerWidget) aLambdaS253S0300000_30.l2).E.put(Long.valueOf(((Sticker) aLambdaS253S0300000_30.l1).getId()), c1430760nE7.data);
        Function1 function1 = (Function1) aLambdaS253S0300000_30.l0;
        T data = c1430760nE7.data;
        Intrinsics.checkNotNullExpressionValue(data, "data");
        function1.invoke(data);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        Map.Entry it = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AbstractC1438480nQZ abstractC1438480nQZ = (AbstractC1438480nQZ) it.getValue();
        if (abstractC1438480nQZ instanceof C1438520nQd) {
            return null;
        }
        if (abstractC1438480nQZ instanceof C1438490nQa) {
            return new C1438490nQa(((ExternalProtobufShrinkConfigs) aLambdaS253S0300000_30.l2).LIZ(((C1438490nQa) abstractC1438480nQZ).LIZIZ, (Map) aLambdaS253S0300000_30.l0, (Map) aLambdaS253S0300000_30.l1, false));
        }
        if (abstractC1438480nQZ instanceof C1438500nQb) {
            return new C1438500nQb(((ExternalProtobufShrinkConfigs) aLambdaS253S0300000_30.l2).LIZ(((C1438500nQb) abstractC1438480nQZ).LIZIZ, (Map) aLambdaS253S0300000_30.l0, (Map) aLambdaS253S0300000_30.l1, false));
        }
        if (abstractC1438480nQZ instanceof C1438510nQc) {
            return abstractC1438480nQZ;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) throws JSONException {
        long j;
        ((Number) obj).longValue();
        JSONObject jSONObject = (JSONObject) aLambdaS253S0300000_30.l0;
        if (((AnchorGameMessageChannel) aLambdaS253S0300000_30.l2).LJIIJJI) {
            j = 2;
        } else {
            j = 1;
        }
        jSONObject.put("game_status", j);
        ((JSONObject) aLambdaS253S0300000_30.l0).put("seq", ((AnchorGameMessageChannel) aLambdaS253S0300000_30.l2).LJIIIZ.LIZIZ.getAndIncrement());
        ((JSONObject) aLambdaS253S0300000_30.l0).put("conn_id", ((AnchorGameMessageChannel) aLambdaS253S0300000_30.l2).LJIIIZ.LIZ);
        ((JSONObject) aLambdaS253S0300000_30.l0).put("time_stamp", System.currentTimeMillis());
        Integer num = (Integer) aLambdaS253S0300000_30.l1;
        if (num != null) {
            JSONObject jSONObject2 = (JSONObject) aLambdaS253S0300000_30.l0;
            num.intValue();
            jSONObject2.put("interact_id", num.intValue());
        }
        ((AnchorGameMessageChannel) aLambdaS253S0300000_30.l2).LIZIZ.addSeiField("open_game_heartbeat_sei", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aLambdaS253S0300000_30.l0), 1, false, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        ((GameCpMessageObserver) aLambdaS253S0300000_30.l2).b = true;
        C1456510nte c1456510nte = (C1456510nte) aLambdaS253S0300000_30.l1;
        c1456510nte.getClass();
        c1456510nte.LJ = "讲解中";
        C1456510nte c1456510nte2 = (C1456510nte) aLambdaS253S0300000_30.l1;
        c1456510nte2.LJFF = true;
        c1456510nte2.LIZLLL();
        ((GameCpMessageObserver) aLambdaS253S0300000_30.l2).LJI(1, (AnchorFloatBallGamePromoteNoticeData) aLambdaS253S0300000_30.l0);
        RxUtilKt.LIZIZ(Observable.timer(C1452530nnE.LIZ.getValue().LIZ(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(16), 32)), ((GameCpMessageObserver) aLambdaS253S0300000_30.l2).a);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        C941030aUE c941030aUE = (C941030aUE) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get crypt success, crypt: ");
        sb.append(((C1474100oM1) c941030aUE.data).LIZ.LIZ);
        C1465310o7q.LJFF("BaseOpenMethodUsingCryptData", StringBuilderCache.release(sb));
        BootInfoService bootInfoService = (BootInfoService) ((BaseOpenMethodUsingCryptData) aLambdaS253S0300000_30.l2).b.getService(BootInfoService.class);
        String key = ((C1474100oM1) c941030aUE.data).LIZ.LIZ;
        Intrinsics.checkNotNullExpressionValue(key, "key");
        bootInfoService.getClass();
        C1465560o8F c1465560o8FLIZJ = bootInfoService.LIZJ();
        if (c1465560o8FLIZJ != null) {
            c1465560o8FLIZJ.LIZ = key;
        }
        ((BaseOpenMethodUsingCryptData) aLambdaS253S0300000_30.l2).LJIIIZ(aLambdaS253S0300000_30.l1, (CallContext) aLambdaS253S0300000_30.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((FullScreenOpenPanel) aLambdaS253S0300000_30.l2).hideDoubleBallLoading();
        PanelType panelType = (PanelType) aLambdaS253S0300000_30.l1;
        PanelType panelType2 = PanelType.PANEL_TYPE_PORTRAIT;
        if (panelType == panelType2) {
            ((FullScreenOpenPanel) aLambdaS253S0300000_30.l2).l4(panelType);
            ((FullScreenOpenPanel) aLambdaS253S0300000_30.l2).c4();
        } else {
            if (((PanelType) aLambdaS253S0300000_30.l0) == panelType2) {
                ((FullScreenOpenPanel) aLambdaS253S0300000_30.l2).j4(true);
            }
            ((FullScreenOpenPanel) aLambdaS253S0300000_30.l2).l4((PanelType) aLambdaS253S0300000_30.l1);
            ((FullScreenOpenPanel) aLambdaS253S0300000_30.l2).Z3(true);
        }
        if (((PanelType) aLambdaS253S0300000_30.l0) != null) {
            ((FullScreenOpenPanel) aLambdaS253S0300000_30.l2).k4((PanelType) aLambdaS253S0300000_30.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        Map.Entry it = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AbstractC1438560nQh abstractC1438560nQh = (AbstractC1438560nQh) it.getValue();
        if (abstractC1438560nQh instanceof C1438600nQl) {
            return null;
        }
        if (abstractC1438560nQh instanceof C1438570nQi) {
            return new C1438570nQi(((com.bytedance.android.live.browser.jsbridge.protobuf.ExternalProtobufShrinkConfigs) aLambdaS253S0300000_30.l2).LIZ(((C1438570nQi) abstractC1438560nQh).LIZIZ, (Map) aLambdaS253S0300000_30.l0, (Map) aLambdaS253S0300000_30.l1, false));
        }
        if (abstractC1438560nQh instanceof C1438580nQj) {
            return new C1438580nQj(((com.bytedance.android.live.browser.jsbridge.protobuf.ExternalProtobufShrinkConfigs) aLambdaS253S0300000_30.l2).LIZ(((C1438580nQj) abstractC1438560nQh).LIZIZ, (Map) aLambdaS253S0300000_30.l0, (Map) aLambdaS253S0300000_30.l1, false));
        }
        if (abstractC1438560nQh instanceof C1438590nQk) {
            return abstractC1438560nQh;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        InterfaceC1423370n2C interfaceC1423370n2C;
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        ALogger.d("onInteractStickerInUse", String.valueOf(((Sticker) aLambdaS253S0300000_30.l1).getId()));
        if (((NotifyInteractStickerInUseResponse) c1430760nE7.data).getQueryGapTime().longValue() > 0) {
            ((LiveCommonInteractStickerManager) aLambdaS253S0300000_30.l2).LJFF = ((NotifyInteractStickerInUseResponse) c1430760nE7.data).getQueryGapTime();
        }
        if (Intrinsics.areEqual(String.valueOf(((Sticker) aLambdaS253S0300000_30.l1).getId()), ((NotifyInteractStickerInUseResponse) c1430760nE7.data).getEffectID()) && (interfaceC1423370n2C = (InterfaceC1423370n2C) aLambdaS253S0300000_30.l0) != null) {
            String str = (String) ((LinkedHashMap) ((LiveCommonInteractStickerManager) aLambdaS253S0300000_30.l2).LIZIZ).get(Long.valueOf(((Sticker) aLambdaS253S0300000_30.l1).getId()));
            if (str == null) {
                str = "";
            }
            interfaceC1423370n2C.onSuccess(str);
        }
        LiveCommonInteractStickerManager.LJ((LiveCommonInteractStickerManager) aLambdaS253S0300000_30.l2, 2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        GetShelfInfoResponse response = (GetShelfInfoResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        C1473370oKq.LIZIZ(PerformanceScene.SHELF_REQUEST).LIZIZ();
        ShelfInfo shelfInfo = response.a;
        if (shelfInfo == null) {
            C268930AZc.LIZJ("LiveAnchorShelfContextService", "request shelf info success, but response is null");
            ((Function1) aLambdaS253S0300000_30.l1).invoke("shelf info is null");
        } else if (shelfInfo.e != 3) {
            C268930AZc.LIZJ("LiveAnchorShelfContextService", "request shelf info success, response is valid, load button");
            AnchorShelfContextService.onModifyShelfSuccess$default((LiveAnchorShelfContextService) aLambdaS253S0300000_30.l2, shelfInfo, null, false, 6, null);
            ((Function0) aLambdaS253S0300000_30.l0).invoke();
        } else {
            C268930AZc.LIZJ("LiveAnchorShelfContextService", "request shelf info success, response is invalid, stop load button");
            ((Function1) aLambdaS253S0300000_30.l1).invoke("shelf info is delete");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        List<C1469540oEf> listLIZ = ((C1469530oEe) ((C941030aUE) obj).data).LIZ();
        if (listLIZ != null && (!listLIZ.isEmpty())) {
            if (listLIZ.get(0).LIZLLL()) {
                ((Function1) aLambdaS253S0300000_30.l1).invoke("candy disable entrance is true.");
                ((CandyToolbarContextService) aLambdaS253S0300000_30.l2).b = null;
            } else {
                ((CandyToolbarContextService) aLambdaS253S0300000_30.l2).LJIIIZ(listLIZ.get(0), (Function0) aLambdaS253S0300000_30.l0);
            }
        } else {
            ((Function1) aLambdaS253S0300000_30.l1).invoke("candy entrance error: entrance info list is null or empty.");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) throws JSONException {
        String strLIZIZ;
        Throwable th = (Throwable) obj;
        if (th != null) {
            if (C1428350nAE.LIZ(th) == 30010) {
                HashMap<String, String> map = new HashMap<>();
                map.put(Scene.SCENE_SERVICE, "voicechat_match");
                map.put("flow", "webcast_common");
                final StartTalkRoomMatchActionHandler startTalkRoomMatchActionHandler = (StartTalkRoomMatchActionHandler) aLambdaS253S0300000_30.l2;
                final Context context = (Context) aLambdaS253S0300000_30.l0;
                final C1419580mw5 c1419580mw5 = (C1419580mw5) aLambdaS253S0300000_30.l1;
                InterfaceC1416530mrA interfaceC1416530mrA = new InterfaceC1416530mrA() { // from class: com.bytedance.android.livesdk.schema.StartTalkRoomMatchActionHandler$onLoginSuccess$2$verifyCallback$1
                    @Override // X.InterfaceC1416530mrA
                    public final void LIZ(C1417240msJ c1417240msJ) {
                        StartTalkRoomMatchActionHandler startTalkRoomMatchActionHandler2 = startTalkRoomMatchActionHandler;
                        Context context2 = context;
                        C1419580mw5 c1419580mw52 = c1419580mw5;
                        if (c1417240msJ.LIZIZ == -100001) {
                            ToastUtil.centerToast("需先完成实名认证才可参与匹配");
                        }
                        C1417220msH c1417220msH = c1417240msJ.LIZ;
                        if (c1417220msH != null && c1417220msH.LIZ == 1) {
                            startTalkRoomMatchActionHandler2.mCheckPermissionDisposable.add(((LinkApi) LiveClient.get().getService(LinkApi.class)).checkOpenChatRoomPermission().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS253S0300000_30(startTalkRoomMatchActionHandler2, context2, c1419580mw52, 46), 553), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(startTalkRoomMatchActionHandler2, 1166), 553)));
                            return;
                        }
                        ToastUtil.centerToast("实名认证失败");
                        CompositeDisposable compositeDisposable = startTalkRoomMatchActionHandler2.mCheckPermissionDisposable;
                        if (compositeDisposable == null) {
                            return;
                        }
                        compositeDisposable.dispose();
                    }
                };
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("enter_from", "chat_match");
                ((IHostVerify) ServiceManager.LJIIJ(IHostVerify.class)).doFaceLive((Context) aLambdaS253S0300000_30.l0, null, map, jSONObject, false, interfaceC1416530mrA);
                return Unit.INSTANCE;
            }
            strLIZIZ = C1428350nAE.LIZIZ(th);
        } else {
            strLIZIZ = null;
        }
        ToastUtil.centerToast(strLIZIZ);
        CompositeDisposable compositeDisposable = ((StartTalkRoomMatchActionHandler) aLambdaS253S0300000_30.l2).mCheckPermissionDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ILiveEffectComposerManager iLiveEffectComposerManager = ((WishFinishGestureWidget) aLambdaS253S0300000_30.l2).c;
        if (iLiveEffectComposerManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composerManager");
            iLiveEffectComposerManager = null;
        }
        if (!iLiveEffectComposerManager.LLLZZ().getFirst().booleanValue()) {
            ((Ref.BooleanRef) aLambdaS253S0300000_30.l1).element = true;
            final WishFinishGestureWidget wishFinishGestureWidget = (WishFinishGestureWidget) aLambdaS253S0300000_30.l2;
            final long j = ((WishFinishMessage) aLambdaS253S0300000_30.l0).e;
            wishFinishGestureWidget.getClass();
            Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0nQA
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v3, types: [X.0GD3] */
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(final SingleEmitter<Unit> it2) {
                    Intrinsics.checkNotNullParameter(it2, "it");
                    ILiveEffectComposerManager iLiveEffectComposerManager2 = wishFinishGestureWidget.c;
                    ILiveEffectComposerManager iLiveEffectComposerManager3 = iLiveEffectComposerManager2;
                    if (iLiveEffectComposerManager2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("composerManager");
                        iLiveEffectComposerManager3 = 0;
                    }
                    it2.setDisposable(iLiveEffectComposerManager3.LLLLLLJ(C1431860nFt.LIZIZ, String.valueOf(j), new IFetchEffectListener() { // from class: X.0GD3
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onStart(Effect effect) {
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(Effect effect) {
                            it2.onSuccess(Unit.INSTANCE);
                        }

                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onFail(Effect effect, ExceptionResult e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            if (e.getException() != null) {
                                it2.onError(e.getException());
                            } else {
                                it2.onError(new Throwable(e.getMsg()));
                            }
                        }
                    }));
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
            return singleCreate;
        }
        ((Ref.BooleanRef) aLambdaS253S0300000_30.l1).element = false;
        Single singleJust = Single.just(Unit.INSTANCE);
        Intrinsics.checkNotNull(singleJust);
        return singleJust;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View contentView = ((WishFinishGestureWidget) aLambdaS253S0300000_30.l2).contentView;
        Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
        UtilityKotlinExtentionsKt.LJJIFFI(contentView, false);
        if (!((Ref.BooleanRef) aLambdaS253S0300000_30.l1).element) {
            ((WishFinishGestureWidget) aLambdaS253S0300000_30.l2).getClass();
            Single singleError = Single.error(new Break("not new-added"));
            Intrinsics.checkNotNullExpressionValue(singleError, "error(...)");
            return singleError;
        }
        Single<Long> singleTimer = Single.timer(5L, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(singleTimer, "timer(...)");
        Single singleFlatMap = RxUtilKt.LJFF(singleTimer).flatMap(new AFunctionS440S0100000_6(new ALambdaS503S0200000_30((WishFinishGestureWidget) aLambdaS253S0300000_30.l2, (WishFinishMessage) aLambdaS253S0300000_30.l0, 153), 40));
        Intrinsics.checkNotNull(singleFlatMap);
        return singleFlatMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DefaultAnnieXActionService defaultAnnieXActionService = (DefaultAnnieXActionService) aLambdaS253S0300000_30.l2;
        Context context = (Context) aLambdaS253S0300000_30.l1;
        C1430450nDc c1430450nDc = new C1430440nDb().LIZ;
        c1430450nDc.LIZ = it;
        c1430450nDc.LIZJ = ((C1430480nDf) aLambdaS253S0300000_30.l0).LIZJ;
        c1430450nDc.LIZLLL = "long_press_search";
        defaultAnnieXActionService.LJJLL(context, c1430450nDc);
        AnnieX.INSTANCE.getClass();
        MonitorCenter.LIZJ.onEvent(((C1430480nDf) aLambdaS253S0300000_30.l0).LIZ, MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", "event_type_click"), TuplesKt.to("event_source", "event_source_press_text_panel"), TuplesKt.to("button_name", "search")), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS851S0100000_20((Ref.ObjectRef) aLambdaS253S0300000_30.l1, (Ref.ObjectRef<CommentListPageFragment>) 322));
        if (Intrinsics.areEqual((String) obj, "download_fail")) {
            AVDraftServiceImpl aVDraftServiceImpl = (AVDraftServiceImpl) aLambdaS253S0300000_30.l2;
            Activity activity = (Activity) aLambdaS253S0300000_30.l0;
            Intrinsics.checkNotNull(activity);
            aVDraftServiceImpl.getClass();
            CreativeStyleToastFactory.LIZJ(activity, "恢复失败");
        } else {
            AVDraftServiceImpl aVDraftServiceImpl2 = (AVDraftServiceImpl) aLambdaS253S0300000_30.l2;
            Intrinsics.checkNotNull((Activity) aLambdaS253S0300000_30.l0);
            aVDraftServiceImpl2.getClass();
            LoginUtilsServiceImpl.LJ().LIZJ(Bundle.EMPTY);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        C01OS c01os = (C01OS) obj;
        LiveLoadingDialog liveLoadingDialog = ((PreviewDouPlusWidget) aLambdaS253S0300000_30.l2).w;
        if (liveLoadingDialog != null) {
            liveLoadingDialog.dismiss();
        }
        if (c01os.LIZIZ() == 0 && c01os.LIZJ().length() > 0) {
            Uri.Builder builderBuildUpon = Uri.parse(c01os.LIZJ()).buildUpon();
            builderBuildUpon.appendQueryParameter("utm_source", "qianchuan-origin-entrance").appendQueryParameter("utm_medium", "douyin").appendQueryParameter("utm_campaign", "dou-live-kaibo");
            ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
            if (iLiveDouPlusService != null) {
                iLiveDouPlusService.showDouPlusDialog(((PreviewDouPlusWidget) aLambdaS253S0300000_30.l2).context, (HashMap) aLambdaS253S0300000_30.l1, builderBuildUpon.toString(), (C1448330ngS) aLambdaS253S0300000_30.l0);
            }
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f1199a9);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$14(kotlin.jvm.internal.ALambdaS253S0300000_30 r4, java.lang.Object r5) {
        /*
            X.0nPk r5 = (X.C1437970nPk) r5
            X.0n1s r0 = X.C1423170n1s.LIZ
            java.lang.Object r0 = r0.getValue()
            X.0nWV r0 = (X.C1442160nWV) r0
            java.lang.Boolean r1 = r0.LJFF()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L57
            boolean r0 = r5.LIZ
            if (r0 == 0) goto L41
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r1 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LIZLLL
            java.lang.Object r0 = r1.LIZ()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L3e
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.getClass()
            X.C289910BHu.LJ(r1, r0)
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r0 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LJ
            java.lang.Object r0 = r0.LIZ()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L57
        L3e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L41:
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r1 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LJ
            java.lang.Object r0 = r1.LIZ()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L3e
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.getClass()
            X.C289910BHu.LJ(r1, r0)
        L57:
            java.lang.Object r0 = r4.l2
            com.bytedance.android.live.broadcast.widget.livepreview.PreviewLiveGuideWidget r0 = (com.bytedance.android.live.broadcast.widget.livepreview.PreviewLiveGuideWidget) r0
            android.view.ViewGroup r1 = r0.containerView
            r0 = 0
            r1.setVisibility(r0)
            java.lang.Object r3 = r4.l0
            com.airbnb.lottie.LottieAnimationView r3 = (com.airbnb.lottie.LottieAnimationView) r3
            if (r3 == 0) goto L3e
            java.lang.Object r2 = r4.l2
            com.bytedance.android.live.broadcast.widget.livepreview.PreviewLiveGuideWidget r2 = (com.bytedance.android.live.broadcast.widget.livepreview.PreviewLiveGuideWidget) r2
            java.lang.Object r1 = r4.l1
            com.bytedance.android.live.uikit.rtl.AutoRTLTextView r1 = (com.bytedance.android.live.uikit.rtl.AutoRTLTextView) r1
            r3.cancelAnimation()
            r0 = 1
            r3.setRepeatCount(r0)
            X.04ou r0 = new X.04ou
            r0.<init>()
            r3.addAnimatorListener(r0)
            boolean r0 = r5.LIZ
            if (r0 == 0) goto L97
            java.lang.String r0 = r2.p
            r3.setImageAssetsFolder(r0)
            java.lang.String r0 = r2.q
            r3.setAnimation(r0)
            if (r1 == 0) goto L93
            java.lang.String r0 = "左滑预览直播间效果"
            r1.setText(r0)
        L93:
            r3.playAnimation()
            goto L3e
        L97:
            java.lang.String r0 = r2.r
            r3.setImageAssetsFolder(r0)
            if (r1 == 0) goto La3
            java.lang.String r0 = "右滑或点右上角退出预览"
            r1.setText(r0)
        La3:
            java.lang.String r0 = r2.s
            r3.setAnimation(r0)
            goto L93
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS253S0300000_30.invoke$14(kotlin.jvm.internal.ALambdaS253S0300000_30, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00bd A[PHI: r7
      0x00bd: PHI (r7v5 java.lang.String) = (r7v1 java.lang.String), (r7v6 java.lang.String) binds: [B:16:0x006a, B:14:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c4 A[PHI: r5 r7 r8
      0x00c4: PHI (r5v5 long) = (r5v3 long), (r5v6 long) binds: [B:19:0x006f, B:29:0x00c1] A[DONT_GENERATE, DONT_INLINE]
      0x00c4: PHI (r7v4 java.lang.String) = (r7v2 java.lang.String), (r7v5 java.lang.String) binds: [B:19:0x006f, B:29:0x00c1] A[DONT_GENERATE, DONT_INLINE]
      0x00c4: PHI (r8v3 java.lang.String) = (r8v1 java.lang.String), (r8v4 java.lang.String) binds: [B:19:0x006f, B:29:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$16(kotlin.jvm.internal.ALambdaS253S0300000_30 r11, java.lang.Object r12) {
        /*
            kotlin.Pair r12 = (kotlin.Pair) r12
            java.lang.Object r2 = r12.getFirst()
            X.0o8g r2 = (X.C1465830o8g) r2
            java.lang.Object r0 = r12.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r3 = r0.booleanValue()
            r0 = 1
            java.lang.Object[] r4 = new java.lang.Object[r0]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "entrance_info request success, isDisableEntrance: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r10 = 0
            r4[r10] = r0
            java.lang.String r0 = "MagicBoxBehavior"
            X.C1465310o7q.LJFF(r0, r4)
            X.07aK r0 = X.C1929207aJ.w
            r0.getClass()
            X.07aJ r5 = X.C1929307aK.LIZ()
            if (r5 == 0) goto L4e
            X.0alE r4 = r5.v
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C1929207aJ.x
            r0 = 5
            r0 = r1[r0]
            java.lang.Object r1 = r4.LIZ(r5, r0)
            X.04Zu r1 = (X.InterfaceC1162304Zu) r1
            if (r1 == 0) goto L4e
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            r1.setValue(r0)
        L4e:
            com.bytedance.android.live.broadcastgame.api.InteractGameContext$Companion r0 = com.bytedance.android.live.broadcastgame.api.InteractGameContext.o
            r0.getClass()
            com.bytedance.android.live.broadcastgame.api.InteractGameContext r0 = com.bytedance.android.live.broadcastgame.api.InteractGameContext.Companion.LIZJ()
            if (r0 == 0) goto L78
            X.04Zy r1 = r0.cl1()
            if (r1 == 0) goto L78
            X.0CHH r4 = new X.0CHH
            java.lang.String r0 = ""
            if (r2 == 0) goto L69
            java.lang.String r7 = r2.LIZ
            if (r7 != 0) goto Lbd
        L69:
            r7 = r0
            if (r2 != 0) goto Lbd
            r5 = 0
        L6e:
            r8 = r0
            if (r2 != 0) goto Lc4
            r9 = 0
        L72:
            r4.<init>(r5, r7, r8, r9, r10)
            r1.setValue(r4)
        L78:
            if (r3 != 0) goto Lb4
            if (r2 == 0) goto Lb4
            java.lang.Object r0 = r11.l1
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r0.invoke(r2)
            com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils r1 = com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils.LIZ
            java.lang.Object r0 = r11.l2
            com.bytedance.android.live.broadcastgame.AudienceMagicBoxBehavior r0 = (com.bytedance.android.live.broadcastgame.AudienceMagicBoxBehavior) r0
            X.0o6O r4 = r0.LIZIZ(r2)
            java.lang.Object r0 = r11.l2
            com.bytedance.android.live.broadcastgame.AudienceMagicBoxBehavior r0 = (com.bytedance.android.live.broadcastgame.AudienceMagicBoxBehavior) r0
            X.0o8M r5 = r0.LIZJ()
            java.lang.String r0 = "appInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "launchParam"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r2 = "ttlive_open_platform_request_status_enter"
            com.bytedance.android.live.core.monitor.LiveTracingMonitor$EventType r3 = com.bytedance.android.live.core.monitor.LiveTracingMonitor.EventType.SERVER_API_CALL
            r6 = 0
            r7 = 0
            r1.getClass()
            r8 = r7
            r9 = r7
            X.0oCs r0 = com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils.LIZJ(r2, r3, r4, r5, r6, r7, r8, r9)
            r0.LIZLLL()
        Lb1:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lb4:
            java.lang.Object r1 = r11.l0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0 = 0
            r1.invoke(r0)
            goto Lb1
        Lbd:
            long r5 = r2.LJFF
            java.lang.String r8 = r2.LJIIIIZZ
            if (r8 != 0) goto Lc4
            goto L6e
        Lc4:
            boolean r9 = r2.LJJIII
            boolean r10 = r2.LJJIIJ
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS253S0300000_30.invoke$16(kotlin.jvm.internal.ALambdaS253S0300000_30, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        LiveStickerDialogV2 liveStickerDialogV2LIZ;
        final Sticker sticker = (Sticker) obj;
        Function1 function1 = (Function1) aLambdaS253S0300000_30.l0;
        int i = C1420880myB.LIZ[((LiveEffectScene) aLambdaS253S0300000_30.l2).ordinal()];
        if (i != 1) {
            if (i != 2) {
                liveStickerDialogV2LIZ = null;
            } else {
                final OpenStickerSelectPanelEvent openStickerSelectPanelEvent = (OpenStickerSelectPanelEvent) aLambdaS253S0300000_30.l1;
                C1427400n8h c1427400n8h = LiveStickerDialogV2.Companion;
                LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
                LiveEffectScene liveEffectScene = LiveEffectScene.GiftMenuLive;
                C1427410n8i c1427410n8i = new C1427410n8i() { // from class: X.0muj
                    @Override // X.C1427410n8i, X.InterfaceC1431810nFo
                    public final String LJFF() {
                        return "选择";
                    }

                    @Override // X.InterfaceC1431810nFo
                    public final Sticker LJI() {
                        return sticker;
                    }

                    @Override // X.C1427410n8i, X.InterfaceC1431810nFo
                    public final void LIZIZ(Sticker sticker2, Map<String, String> extra) {
                        Intrinsics.checkNotNullParameter(extra, "extra");
                        openStickerSelectPanelEvent.getListener().LIZ(sticker2, extra);
                    }
                };
                InterfaceC1424630n4E.LIZ.getClass();
                List listLIZ = C1425190n58.LIZ();
                String panel = openStickerSelectPanelEvent.getPanel();
                List listListOf = CollectionsKt__CollectionsJVMKt.listOf(LiveStickerDialog.Companion.SpecialTabType.FAVORITE);
                String tab = openStickerSelectPanelEvent.getTab();
                Boolean value = LiveEffectSettings.LIVE_ANCHOR_ENABLE_EFFECT_SECONDARY_CLASSIFICATION.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                liveStickerDialogV2LIZ = C1427400n8h.LIZ(c1427400n8h, liveEffectContextFactoryDelegate$Type, liveEffectScene, c1427410n8i, listLIZ, panel, listListOf, tab, value.booleanValue(), 32);
            }
        } else {
            final OpenStickerSelectPanelEvent openStickerSelectPanelEvent2 = (OpenStickerSelectPanelEvent) aLambdaS253S0300000_30.l1;
            C1427400n8h c1427400n8h2 = LiveStickerDialogV2.Companion;
            LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type2 = LiveEffectContextFactoryDelegate$Type.DEFAULT;
            LiveEffectScene liveEffectScene2 = LiveEffectScene.GiftMenuPreview;
            C1427410n8i c1427410n8i2 = new C1427410n8i() { // from class: X.0muk
                @Override // X.C1427410n8i, X.InterfaceC1431810nFo
                public final String LJFF() {
                    return "选择";
                }

                @Override // X.InterfaceC1431810nFo
                public final Sticker LJI() {
                    return sticker;
                }

                @Override // X.C1427410n8i, X.InterfaceC1431810nFo
                public final void LIZIZ(Sticker sticker2, Map<String, String> extra) {
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    openStickerSelectPanelEvent2.getListener().LIZ(sticker2, extra);
                }
            };
            InterfaceC1424630n4E.LIZ.getClass();
            List listLIZ2 = C1425190n58.LIZ();
            String panel2 = openStickerSelectPanelEvent2.getPanel();
            List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(LiveStickerDialog.Companion.SpecialTabType.FAVORITE);
            String tab2 = openStickerSelectPanelEvent2.getTab();
            Boolean value2 = LiveEffectSettings.LIVE_ANCHOR_ENABLE_EFFECT_SECONDARY_CLASSIFICATION.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            liveStickerDialogV2LIZ = C1427400n8h.LIZ(c1427400n8h2, liveEffectContextFactoryDelegate$Type2, liveEffectScene2, c1427410n8i2, listLIZ2, panel2, listListOf2, tab2, value2.booleanValue(), 32);
        }
        function1.invoke(liveStickerDialogV2LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        boolean z;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtZk1 = roomContextLIZLLL.Zk1()) != null) {
            interfaceC1162204ZtZk1.setValue(Boolean.TRUE);
        }
        C0UMA c0uma = GameBizMode.Companion;
        Long lValueOf = Long.valueOf(((AnchorFloatBallGamePromoteNoticeData) aLambdaS253S0300000_30.l0).getBizMode());
        c0uma.getClass();
        long mode = GameBizMode.POI.getMode();
        if (lValueOf != null && lValueOf.longValue() == mode) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1456510nte c1456510nte = (C1456510nte) aLambdaS253S0300000_30.l1;
            c1456510nte.getClass();
            c1456510nte.LJ = "已添加";
            C1456510nte c1456510nte2 = (C1456510nte) aLambdaS253S0300000_30.l1;
            c1456510nte2.LJFF = true;
            c1456510nte2.LIZLLL();
            ((GameCpMessageObserver) aLambdaS253S0300000_30.l2).LJI(0, (AnchorFloatBallGamePromoteNoticeData) aLambdaS253S0300000_30.l0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startPromoteGame isPOI ");
            sb.append((AnchorFloatBallGamePromoteNoticeData) aLambdaS253S0300000_30.l0);
            sb.append(' ');
            FloatWindowTrace.LJII(0, "game_float_window_window_game_cp_action", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startPromoteGame is not POI ");
            sb2.append((AnchorFloatBallGamePromoteNoticeData) aLambdaS253S0300000_30.l0);
            sb2.append(' ');
            FloatWindowTrace.LJII(0, "game_float_window_window_game_cp_action", StringBuilderCache.release(sb2));
        }
        RxUtilKt.LIZIZ(Observable.timer(C1452530nnE.LIZ.getValue().LIZ(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(17), 32)), ((GameCpMessageObserver) aLambdaS253S0300000_30.l2).a);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        boolean z;
        IRoom iRoom;
        C1483580obJ c1483580obJ = (C1483580obJ) obj;
        if (c1483580obJ != null && c1483580obJ.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        Float fValueOf = null;
        float fFloatValue = 0.0f;
        if (z) {
            BottomRightCommonCardPresenter bottomRightCommonCardPresenter = (BottomRightCommonCardPresenter) aLambdaS253S0300000_30.l2;
            if (bottomRightCommonCardPresenter.f == null) {
                View view = (View) aLambdaS253S0300000_30.l0;
                if (view != null) {
                    fValueOf = Float.valueOf(view.getTranslationY());
                }
                bottomRightCommonCardPresenter.f = fValueOf;
            }
            if (PadConfigUtils.LIZ() || ((iRoom = (IRoom) aLambdaS253S0300000_30.l1) != null && iRoom.isMergeVSRoom())) {
                View view2 = (View) aLambdaS253S0300000_30.l0;
                if (view2 != null) {
                    float f = -c1483580obJ.LIZ;
                    float fLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c1c);
                    View view3 = (View) aLambdaS253S0300000_30.l0;
                    if (view3 != null) {
                        fFloatValue = LayoutParamExtensionsKt.LJ(view3);
                    }
                    view2.setTranslationY(f - (fLJIIIIZZ - fFloatValue));
                }
            } else {
                View view4 = (View) aLambdaS253S0300000_30.l0;
                if (view4 != null) {
                    view4.setTranslationY((-c1483580obJ.LIZ) + LayoutParamExtensionsKt.LJ(view4));
                }
            }
        } else {
            View view5 = (View) aLambdaS253S0300000_30.l0;
            if (view5 != null) {
                float f2 = -c1483580obJ.LIZ;
                Float f3 = ((BottomRightCommonCardPresenter) aLambdaS253S0300000_30.l2).f;
                if (f3 != null) {
                    fFloatValue = f3.floatValue();
                }
                view5.setTranslationY(f2 + fFloatValue);
            }
            ((BottomRightCommonCardPresenter) aLambdaS253S0300000_30.l2).f = null;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch preset data success, has set: ");
        sb.append(((GetPresetCardResponse) c12m5.LIZJ).LIZLLL());
        C268930AZc.LIZJ("AnchorShelfContextService", StringBuilderCache.release(sb));
        GetPresetCardResponse getPresetCardResponse = (GetPresetCardResponse) c12m5.LIZJ;
        ProductInfo productInfoLJI = getPresetCardResponse.LJI();
        ProductInfo productInfo = null;
        String str = "";
        if (productInfoLJI != null) {
            productInfo = new ProductInfo(productInfoLJI.a, productInfoLJI.b, productInfoLJI.c, productInfoLJI.d, productInfoLJI.e, productInfoLJI.f, productInfoLJI.g, productInfoLJI.h, new ProductJumpSetting(((JSONObject) aLambdaS253S0300000_30.l1).optBoolean("isJumpToOtherPage", false), ((JSONObject) aLambdaS253S0300000_30.l1).optString("jumpToOtherPageAppId", ""), null, ((AnchorShelfContextService) aLambdaS253S0300000_30.l2).getCustomMap((JSONObject) aLambdaS253S0300000_30.l1)));
        }
        GetPresetCardResponse data = GetPresetCardResponse.LIZ(getPresetCardResponse, productInfo);
        ShelfCardInfo shelfCardInfo = ((ExplainCardSettingsInfo) aLambdaS253S0300000_30.l0).b;
        Intrinsics.checkNotNullParameter(data, "data");
        String strLIZ = TextPosterHelper.LIZ(data.LJI());
        if (strLIZ == null && (strLIZ = data.LIZJ()) == null && (shelfCardInfo == null || (strLIZ = shelfCardInfo.LJIJI()) == null)) {
            strLIZ = "";
        }
        Context context = ((AnchorShelfContextService) aLambdaS253S0300000_30.l2).getOpenPlatformContext().b;
        String strLJ = data.LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        String strLJII = data.LJII();
        if (strLJII != null) {
            str = strLJII;
        }
        Disposable disposableLIZIZ = TextPosterHelper.LIZIZ(context, strLJ, strLIZ, str, new ALambdaS58S1300000_30((AnchorShelfContextService) aLambdaS253S0300000_30.l2, (ExplainCardSettingsInfo) aLambdaS253S0300000_30.l0, data, strLIZ, 2), AFLambdaS371S0000000_16.get$arr$(4));
        if (disposableLIZIZ != null) {
            ((AnchorShelfContextService) aLambdaS253S0300000_30.l2).autoDispose(disposableLIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        final C1471910oIU addTask = (C1471910oIU) obj;
        Intrinsics.checkNotNullParameter(addTask, "$this$addTask");
        ((AudienceExplainCardWidget) aLambdaS253S0300000_30.l1).b.LJ(true);
        ((AudienceExplainCardWidget) aLambdaS253S0300000_30.l1).setSupplementInfo(null);
        AudienceExplainCardWidget audienceExplainCardWidget = (AudienceExplainCardWidget) aLambdaS253S0300000_30.l1;
        ALambdaS555S0200000_30 aLambdaS555S0200000_30 = new ALambdaS555S0200000_30((AudienceExplainCardContextService) aLambdaS253S0300000_30.l2, (ShelfInfo) aLambdaS253S0300000_30.l0, 84);
        final AudienceExplainCardWidget audienceExplainCardWidget2 = (AudienceExplainCardWidget) aLambdaS253S0300000_30.l1;
        BaseAnimatorListener baseAnimatorListener = new BaseAnimatorListener() { // from class: com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.AudienceExplainCardContextService$realShowExplainCard$2$6$2
            public DelegateAnimatorListener _d_p;

            @Override // com.bytedance.android.live.core.utils.BaseAnimatorListener, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                AudienceExplainCardWidget<C1470520oGF> audienceExplainCardWidget3 = audienceExplainCardWidget2;
                audienceExplainCardWidget3.LJIIZILJ(160L, new ALambdaS555S0200000_30((AudienceExplainCardWidget) audienceExplainCardWidget3, (AudienceExplainCardWidget<C1470520oGF>) addTask, (C1471910oIU) 85));
            }
        };
        audienceExplainCardWidget.getClass();
        C1473370oKq.LIZIZ(PerformanceScene.EXPLAIN_CARD).LJIIL(null, "card_anim_start");
        audienceExplainCardWidget.LIZJ();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(audienceExplainCardWidget.b, "scaleX", 1.0f, 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(audienceExplainCardWidget.b, "scaleY", 1.0f, 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(audienceExplainCardWidget.b, "alpha", 1.0f, 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        animatorSet.setDuration(240L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        audienceExplainCardWidget.f = animatorSet;
        audienceExplainCardWidget.LJIIZILJ(240 / 2, new ALambdaS861S0100000_30(aLambdaS555S0200000_30, (Function0<Unit>) 622));
        audienceExplainCardWidget.LJIIZILJ(0L, new ALambdaS555S0200000_30(audienceExplainCardWidget, (AudienceExplainCardWidget<Object>) baseAnimatorListener, (BaseAnimatorListener) 88));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0043 A[PHI: r3
      0x0043: PHI (r3v1 java.lang.Object) = (r3v0 java.lang.Object), (r3v4 java.lang.Object) binds: [B:8:0x0036, B:10:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0075 A[PHI: r3
      0x0075: PHI (r3v3 java.lang.Object) = (r3v1 java.lang.Object), (r3v4 java.lang.Object) binds: [B:12:0x0045, B:10:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.188x] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS253S0300000_30 r10, java.lang.Object r11) {
        /*
            r7 = r11
            com.bytedance.android.livesdk.announce.AnnouncementInfo r7 = (com.bytedance.android.livesdk.announce.AnnouncementInfo) r7
            X.0odI r1 = com.bytedance.android.live.broadcast.dialog.AnnounceBottomFunctionDialog.Companion
            X.0odL r5 = new X.0odL
            java.lang.Object r0 = r10.l0
            com.bytedance.android.live.broadcast.viewmodel.AnnounceChooseViewModel r0 = (com.bytedance.android.live.broadcast.viewmodel.AnnounceChooseViewModel) r0
            android.content.Context r6 = r0.b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            java.lang.Object r0 = r10.l0
            com.bytedance.android.live.broadcast.viewmodel.AnnounceChooseViewModel r0 = (com.bytedance.android.live.broadcast.viewmodel.AnnounceChooseViewModel) r0
            int r8 = r0.i
            X.188x r9 = new X.188x
            java.lang.Object r0 = r10.l2
            com.bytedance.android.live.broadcast.dialog.AnnounceChooseDialog r0 = (com.bytedance.android.live.broadcast.dialog.AnnounceChooseDialog) r0
            r9.<init>()
            java.lang.Object r0 = r10.l1
            com.bytedance.android.live.broadcast.viewmodel.AnnounceChooseViewModel r0 = (com.bytedance.android.live.broadcast.viewmodel.AnnounceChooseViewModel) r0
            com.bytedance.android.live.broadcast.AnnouncementDataSource r0 = r0.h
            r4 = 1
            if (r0 == 0) goto L8e
            com.bytedance.android.livesdk.announce.AnnouncementAnchorGetResponseV2 r0 = r0.g
            if (r0 == 0) goto L8e
            boolean r10 = r0.LJIIJJI
        L2e:
            r5.<init>(r6, r7, r8, r9, r10)
            r1.getClass()
            android.content.Context r3 = r5.LIZ
            if (r3 != 0) goto L43
            com.bytedance.android.live.core.utils.ActivityUtil r0 = com.bytedance.android.live.core.utils.ActivityUtil.LIZ
            r0.getClass()
            android.app.Activity r3 = com.bytedance.android.live.core.utils.ActivityUtil.LIZLLL()
            if (r3 == 0) goto L75
        L43:
            boolean r0 = r3 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L75
            androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
            androidx.fragment.app.FragmentManager r2 = r3.getSupportFragmentManager()
            java.lang.String r0 = "getSupportFragmentManager(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            com.bytedance.android.live.broadcast.dialog.AnnounceBottomFunctionDialog r1 = new com.bytedance.android.live.broadcast.dialog.AnnounceBottomFunctionDialog
            r1.<init>()
            X.1890 r0 = r5.LIZLLL
            r1.setDialogCallback(r0)
            int r0 = r5.LIZJ
            r1.setEnterFromType(r0)
            com.bytedance.android.livesdk.announce.AnnouncementInfo r0 = r5.LIZIZ
            r1.setCurAnnouncementInfo(r0)
            boolean r0 = r5.LJ
            r1.setStickerShowSwitch(r0)
            java.lang.String r0 = r1.getTag()
            r1.showNow(r2, r0)
        L72:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L75:
            java.lang.String r2 = com.bytedance.android.live.broadcast.dialog.AnnounceBottomFunctionDialog.tag
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "create AnnounceFunctionBottomDialog, invalid context: "
            r1.append(r0)
            if (r3 == 0) goto L83
            r4 = 0
        L83:
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.e(r2, r0)
            goto L72
        L8e:
            r10 = 1
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS253S0300000_30.invoke$4(kotlin.jvm.internal.ALambdaS253S0300000_30, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        String enterFromMerge;
        C265080AKh c265080AKh;
        String str;
        C0B36 liveOntologyRecord;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Disposable disposable = C1484920odT.p;
        List list = (List) aLambdaS253S0300000_30.l1;
        IRoomIntroMessage iRoomIntroMessage = (IRoomIntroMessage) aLambdaS253S0300000_30.l2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class);
        String str2 = "";
        if (iMiddlewareLiveService == null || (liveOntologyRecord = iMiddlewareLiveService.getLiveOntologyRecord()) == null || (enterFromMerge = liveOntologyRecord.getEnterFromMerge()) == null) {
            enterFromMerge = "";
        }
        linkedHashMap.put("drawer_page", enterFromMerge);
        String strLIZIZ = C1484930odU.LIZIZ(list);
        if (strLIZIZ != null) {
            str2 = strLIZIZ;
        }
        linkedHashMap.put("label_text", str2);
        if (iRoomIntroMessage instanceof C265080AKh) {
            c265080AKh = (C265080AKh) iRoomIntroMessage;
        } else {
            c265080AKh = null;
        }
        if (C1484900odR.LIZIZ(c265080AKh)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("has_poi", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_room_detail_audience_click", linkedHashMap, C274780Aj3.class, IRoom.class);
        RxBus rxBusLIZJ = RxBus.LIZJ();
        UserProfileEvent userProfileEvent = new UserProfileEvent((User) aLambdaS253S0300000_30.l0);
        userProfileEvent.setClickUserPosition("room_intro");
        rxBusLIZJ.LIZ(userProfileEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS253S0300000_30 r8, java.lang.Object r9) throws org.json.JSONException {
        /*
            java.lang.Long r9 = (java.lang.Long) r9
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            java.lang.String r2 = "ts"
            long r0 = com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil.currentTimeMillis()
            r6.put(r2, r0)
            java.lang.Object r0 = r8.l1
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            java.lang.String r0 = r0.getIdStr()
            java.lang.String r2 = com.ss.android.ugc.effectmanager.common.utils.MD5Utils.getMD5String(r0)
            java.lang.String r0 = "getMD5String(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L41
            int r0 = r2.length()
            r1 = 5
            if (r0 < r1) goto L41
            int r0 = r2.length()
            int r0 = r0 - r1
            java.lang.String r1 = r2.substring(r0)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "sign"
            r6.put(r0, r1)
        L41:
            com.bytedance.android.live.core.setting.SettingKey<X.0ZcO> r0 = X.C669060Q6b.LIZJ
            java.lang.Object r0 = r0.getValue()
            X.0ZcO r0 = (X.C907650ZcO) r0
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto Lb7
            X.0ntn r4 = new X.0ntn
            java.lang.Object r0 = r8.l1
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            long r1 = r0.getId()
            java.lang.Object r0 = r8.l2
            com.bytedance.android.live.broadcast.live.streampage.listener.OnRoomBindInternalListener r0 = (com.bytedance.android.live.broadcast.live.streampage.listener.OnRoomBindInternalListener) r0
            X.0nfl r3 = r0.c
            if (r3 == 0) goto L80
            java.lang.Object r0 = r8.l0
            X.0Ovs r0 = (X.InterfaceC639450Ovs) r0
            int r0 = r3.LJIILLIIL(r0)
        L69:
            r4.<init>(r1, r0)
            X.0nto r5 = new X.0nto
            r5.<init>(r4)
            X.0ntm r0 = X.C1456590ntm.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto La5
            goto L82
        L80:
            r0 = 0
            goto L69
        L82:
            org.json.JSONObject r1 = com.bytedance.fastgjson.FastJSONObject.anyToJSONObject(r5)     // Catch: java.lang.Throwable -> L8a
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L8a
            goto L9d
        L8a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.bro.l.streampage.lis2.OnRoomBindInternalListener$addStreamHeartSei$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L9d:
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r1)
            if (r0 == 0) goto La5
            if (r1 != 0) goto Lb2
        La5:
            org.json.JSONObject r1 = new org.json.JSONObject
            com.google.gson.Gson r0 = com.bytedance.android.live.GsonHelper.get()
            java.lang.String r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r0, r5)
            r1.<init>(r0)
        Lb2:
            java.lang.String r0 = "content"
            r6.put(r0, r1)
        Lb7:
            java.lang.Object r0 = r8.l1
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            boolean r1 = r0.isLiveTypeAudio()
            java.lang.String r0 = "stream_type"
            r6.put(r0, r1)
            java.lang.Object r4 = r8.l0
            X.0Ovs r4 = (X.InterfaceC639450Ovs) r4
            if (r4 == 0) goto Ld2
            java.lang.String r5 = "heart_beat"
            r7 = 1
            r8 = 0
            r9 = r7
            r4.addSeiField(r5, r6, r7, r8, r9)
        Ld2:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS253S0300000_30.invoke$5(kotlin.jvm.internal.ALambdaS253S0300000_30, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        RoomCreateInfo value;
        if (((PreviewBlockInfoWidget) aLambdaS253S0300000_30.l2).getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            RoomCreateInfo.BlockDetail blockDetail = (RoomCreateInfo.BlockDetail) aLambdaS253S0300000_30.l0;
            long j = blockDetail.d;
            if (jCurrentTimeMillis > 1000 * j) {
                if (j >= 0 && (value = ((PreviewBlockInfoWidget) aLambdaS253S0300000_30.l2).Jg().kl1().getValue()) != null) {
                    RoomCreateInfo.BlockDetail blockDetail2 = (RoomCreateInfo.BlockDetail) aLambdaS253S0300000_30.l0;
                    PreviewBlockInfoWidget previewBlockInfoWidget = (PreviewBlockInfoWidget) aLambdaS253S0300000_30.l2;
                    if (value.f5570J == 0 && blockDetail2.a == RoomCreateInfo.LiveTabEnum.LiveAll.getValue()) {
                        value.o = 0;
                    } else {
                        blockDetail2.b = 0;
                    }
                    previewBlockInfoWidget.Jg().kl1().setValue(value);
                    Disposable disposable = previewBlockInfoWidget.s;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                }
            } else {
                PreviewBlockInfoWidget previewBlockInfoWidget2 = (PreviewBlockInfoWidget) aLambdaS253S0300000_30.l2;
                TextView textView = (TextView) aLambdaS253S0300000_30.l1;
                String str = blockDetail.f;
                if (str == null) {
                    str = "";
                }
                previewBlockInfoWidget2.Ch(textView, j, str);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$17(kotlin.jvm.internal.ALambdaS253S0300000_30 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS253S0300000_30.invoke$17(kotlin.jvm.internal.ALambdaS253S0300000_30, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0157  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$18(kotlin.jvm.internal.ALambdaS253S0300000_30 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS253S0300000_30.invoke$18(kotlin.jvm.internal.ALambdaS253S0300000_30, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS253S0300000_30 aLambdaS253S0300000_30, Object obj) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        Object obj2;
        Object obj3;
        Object obj4;
        C18485075s it = (C18485075s) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SSWebView webView = null;
        try {
            Map<String, Object> map = it.LIZIZ;
            if (map != null) {
                obj4 = map.get("status");
            } else {
                obj4 = null;
            }
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
            objCreateFailure = Integer.valueOf(((Integer) obj4).intValue());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.gamestickerv2.componentv2.GameStickerWebComponentV2$load$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = -1;
        }
        int iIntValue = ((Number) objCreateFailure).intValue();
        try {
            Map<String, Object> map2 = it.LIZIZ;
            if (map2 != null) {
                obj3 = map2.get("roomId");
            } else {
                obj3 = null;
            }
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
            objCreateFailure2 = (String) obj3;
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.li.ch.gamestickerv2.componentv2.GameStickerWebComponentV2$load$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (Result.m1872isFailureimpl(objCreateFailure2)) {
            objCreateFailure2 = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        String str = (String) objCreateFailure2;
        try {
            Map<String, Object> map3 = it.LIZIZ;
            if (map3 != null) {
                obj2 = map3.get("errorMsg");
            } else {
                obj2 = null;
            }
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            objCreateFailure3 = (String) obj2;
            Result.m1866constructorimpl(objCreateFailure3);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.a.li.ch.gamestickerv2.componentv2.GameStickerWebComponentV2$load$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure3 = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure3);
        }
        if (Result.m1872isFailureimpl(objCreateFailure3)) {
            objCreateFailure3 = "unknown";
        }
        if (Intrinsics.areEqual(str, ((GameStickerWebComponentV2) aLambdaS253S0300000_30.l2).LIZIZ) || str.length() <= 0) {
            Disposable disposable = ((GameStickerWebComponentV2) aLambdaS253S0300000_30.l2).LJFF;
            if (disposable != null) {
                disposable.dispose();
            }
            AnnieXWebKit annieXWebKit = ((GameStickerWebComponentV2) aLambdaS253S0300000_30.l2).LIZLLL;
            if (annieXWebKit != null) {
                webView = annieXWebKit.getWebView();
            }
            if (iIntValue == 0 && Intrinsics.areEqual(str, ((GameStickerWebComponentV2) aLambdaS253S0300000_30.l2).LIZIZ) && ((GameStickerWebComponentV2) aLambdaS253S0300000_30.l2).LIZIZ.length() > 0 && webView != null) {
                GameStickerWebComponentV2 gameStickerWebComponentV2 = (GameStickerWebComponentV2) aLambdaS253S0300000_30.l2;
                gameStickerWebComponentV2.LIZJ = ComponentState.SUCCESS;
                gameStickerWebComponentV2.LJI = 0;
                ((Function3) aLambdaS253S0300000_30.l1).invoke(webView, 0, "");
            } else {
                GameStickerWebComponentV2 gameStickerWebComponentV22 = (GameStickerWebComponentV2) aLambdaS253S0300000_30.l2;
                gameStickerWebComponentV22.LIZJ = ComponentState.FAIL;
                gameStickerWebComponentV22.LJI = -2001;
                ((Function2) aLambdaS253S0300000_30.l0).invoke(-2001, objCreateFailure3);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$38(kotlin.jvm.internal.ALambdaS253S0300000_30 r14, java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS253S0300000_30.invoke$38(kotlin.jvm.internal.ALambdaS253S0300000_30, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS253S0300000_30(AVDraftServiceImpl aVDraftServiceImpl, AVDraftServiceImpl aVDraftServiceImpl2, Activity activity, Ref.ObjectRef<ProgressDialog> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l2 = aVDraftServiceImpl;
        this.l0 = aVDraftServiceImpl2;
        this.l1 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS253S0300000_30(com.bytedance.android.live.browser.jsbridge.protobuf.ExternalProtobufShrinkConfigs externalProtobufShrinkConfigs, com.bytedance.android.live.browser.jsbridge.protobuf.ExternalProtobufShrinkConfigs externalProtobufShrinkConfigs2, Map<String, C1438550nQg> map, Map<String, C1438550nQg> map2) {
        super(1);
        this.$t = map2;
        this.l2 = externalProtobufShrinkConfigs;
        this.l0 = externalProtobufShrinkConfigs2;
        this.l1 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS253S0300000_30(BottomRightCommonCardPresenter bottomRightCommonCardPresenter, View view, IRoom iRoom, int i) {
        super(1);
        this.$t = i;
        this.l2 = bottomRightCommonCardPresenter;
        this.l0 = view;
        this.l1 = iRoom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS253S0300000_30(AudienceMagicBoxBehavior audienceMagicBoxBehavior, AudienceMagicBoxBehavior audienceMagicBoxBehavior2, Function0<Unit> function0, Function1<? super String, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = audienceMagicBoxBehavior;
        this.l0 = audienceMagicBoxBehavior2;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS253S0300000_30(PreviewLiveGuideWidget previewLiveGuideWidget, LottieAnimationView lottieAnimationView, AutoRTLTextView autoRTLTextView, int i) {
        super(1);
        this.$t = i;
        this.l2 = previewLiveGuideWidget;
        this.l0 = lottieAnimationView;
        this.l1 = autoRTLTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS253S0300000_30(Function1 function1, Function1<Object, Unit> function12, InterfaceC1162204Zt<? extends Object> interfaceC1162204Zt, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = function1;
        this.l0 = function12;
        this.l1 = interfaceC1162204Zt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS253S0300000_30(LiveMgMountContextService liveMgMountContextService, Context context, C1467750oBm c1467750oBm, int i) {
        super(1);
        this.$t = i;
        this.l2 = liveMgMountContextService;
        this.l0 = context;
        this.l1 = c1467750oBm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS253S0300000_30(ExternalProtobufShrinkConfigs externalProtobufShrinkConfigs, ExternalProtobufShrinkConfigs externalProtobufShrinkConfigs2, Map<String, C1438460nQX> map, Map<String, C1438460nQX> map2) {
        super(1);
        this.$t = map2;
        this.l2 = externalProtobufShrinkConfigs;
        this.l0 = externalProtobufShrinkConfigs2;
        this.l1 = map;
    }
}
