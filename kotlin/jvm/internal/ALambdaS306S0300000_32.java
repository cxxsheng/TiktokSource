package kotlin.jvm.internal;

import X.AbstractC1588580rKf;
import X.AbstractC1601710rfq;
import X.AbstractC1625090sHY;
import X.C04YG;
import X.C06H6;
import X.C0AE9;
import X.C1233750i6M;
import X.C1455840nsZ;
import X.C1471830oIM;
import X.C1589640rMN;
import X.C1592000rQB;
import X.C1599270rbu;
import X.C1600910reY;
import X.C1601510rfW;
import X.C1601520rfX;
import X.C1601530rfY;
import X.C1608240rqN;
import X.C1611130rv2;
import X.C1623620sFB;
import X.C1625800sIh;
import X.C1626890sKS;
import X.C1627290sL6;
import X.C1627370sLE;
import X.C1627380sLF;
import X.C1627470sLO;
import X.C1627600sLb;
import X.C1636950sag;
import X.C1756906nc;
import X.C18536077r;
import X.C1888507Lc;
import X.C1936407bT;
import X.C268590AXu;
import X.C289910BHu;
import X.InterfaceC1455860nsb;
import X.InterfaceC1456010nsq;
import X.InterfaceC1591810rPs;
import X.InterfaceC1595330rVY;
import X.InterfaceC1597590rZC;
import X.InterfaceC1597630rZG;
import X.InterfaceC1598320raN;
import X.InterfaceC1620900sAn;
import X.InterfaceC1623880sFb;
import X.InterfaceC1626180sJJ;
import X.InterfaceC1627390sLG;
import X.InterfaceC1629260sOH;
import X.InterfaceC1773006qD;
import Y.AActionS415S0200000_32;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.stable.AnchorStrategy;
import com.bytedance.android.live.broadcast.api.stable.TaskLevel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.messagewindow.framework.handler.BottomRightCommonCardHandler;
import com.bytedance.android.live.messagewindow.framework.handler.TopRightCommonCardHandler;
import com.bytedance.android.live.messagewindow.framework.process.card.AttachContainerPs;
import com.bytedance.android.live.messagewindow.framework.process.card.HideCardPs;
import com.bytedance.android.live.profit.privilege.ProfitCheckConfig;
import com.bytedance.android.live.profit.profitCheck.ProfitCheckServiceImpl;
import com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService;
import com.bytedance.android.live.room.api.experience.service.ILiveExpOptService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_TOOLBAR_CHECK_REMOVE_SAME_SLOT_OPEN;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.ShortTouchRetrofitApi;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.PortraitShortTermIndicatorWidget;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.IconServiceImpl;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.IconServiceImpl$initialize$1;
import com.bytedance.android.livesdk.chatroom.viewmodule.CommonShortTouchWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.AudienceMoreShareGuider;
import com.bytedance.android.livesdk.chatroom.vs_impl.message.BizAdMsgPanelViewManager;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_SHORTTOUCH_TERM_STRATEGY;
import com.bytedance.android.livesdk.gift.model.SeriesTrayInfo;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.GiftIconMaskView;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2;
import com.bytedance.android.livesdk.interactivity.InteractivityContext;
import com.bytedance.android.livesdk.interactivity.InteractivityContextInitHelper;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ChatChannelLinkStateController;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.ShowFinishType;
import com.bytedance.android.livesdk.interactivity.barrage.view.CarnivalRenderEngineView;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.DanmakuSectionProvider;
import com.bytedance.android.livesdk.interactivity.common.combinedtext.CombinedTextRenderView;
import com.bytedance.android.livesdk.interactivity.pin.container.v2.PSPinWidget;
import com.bytedance.android.livesdk.interactivity.publicscreen.repository.NormalMessageRepoManager;
import com.bytedance.android.livesdk.interactivity.publicscreen.repository.VSFirstShowMessageRepoManager;
import com.bytedance.android.livesdk.interactivity.publicscreen.repository.VSLiveShowMessageRepoManager;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.PSTopContainer;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.LikeEggPSTopView;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.imagepreview.LikeEggTemplatePreviewDialog;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.manager.LikeEggManager;
import com.bytedance.android.livesdk.rank.setting.participate.ParticipateSettingDialog;
import com.bytedance.android.livesdk.rank.setting.participate.ParticipateStatus;
import com.bytedance.android.livesdk.revenue.service.room.RevRoomServiceImpl;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.sti.framework.IIconModel;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.live.artist.render.RenderRequest;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RichEditText;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public class ALambdaS306S0300000_32 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS306S0300000_32(C1888507Lc c1888507Lc, C1888507Lc c1888507Lc2, Function0<Unit> function0, Function1<? super String, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = c1888507Lc;
        this.l0 = c1888507Lc2;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS306S0300000_32(AbstractC1588580rKf abstractC1588580rKf, DataCenter dataCenter, C1589640rMN c1589640rMN, int i) {
        super(0);
        this.$t = i;
        this.l2 = abstractC1588580rKf;
        this.l0 = dataCenter;
        this.l1 = c1589640rMN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS306S0300000_32(InterfaceC1595330rVY interfaceC1595330rVY, PSPinWidget pSPinWidget, HighlightItem highlightItem, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC1595330rVY;
        this.l2 = pSPinWidget;
        this.l0 = highlightItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS306S0300000_32(InterfaceC1595330rVY interfaceC1595330rVY, HighlightItem highlightItem, PSPinWidget pSPinWidget, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC1595330rVY;
        this.l0 = highlightItem;
        this.l2 = pSPinWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS306S0300000_32(C1599270rbu c1599270rbu, C1599270rbu c1599270rbu2, CombinedTextRenderView combinedTextRenderView, InterfaceC1598320raN<C1599270rbu> interfaceC1598320raN) {
        super(0);
        this.$t = interfaceC1598320raN;
        this.l0 = c1599270rbu;
        this.l2 = c1599270rbu2;
        this.l1 = combinedTextRenderView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS306S0300000_32(InterfaceC1623880sFb interfaceC1623880sFb, InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFb2, AbstractC1625090sHY abstractC1625090sHY, AttachContainerPs attachContainerPs) {
        super(0);
        this.$t = attachContainerPs;
        this.l1 = interfaceC1623880sFb;
        this.l0 = interfaceC1623880sFb2;
        this.l2 = abstractC1625090sHY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS306S0300000_32(InterfaceC1623880sFb interfaceC1623880sFb, InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFb2, C1625800sIh c1625800sIh, HideCardPs hideCardPs) {
        super(0);
        this.$t = hideCardPs;
        this.l0 = interfaceC1623880sFb;
        this.l1 = interfaceC1623880sFb2;
        this.l2 = c1625800sIh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS306S0300000_32(C1636950sag c1636950sag, ParticipateStatus participateStatus, ParticipateSettingDialog participateSettingDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1636950sag;
        this.l1 = participateStatus;
        this.l2 = participateSettingDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS306S0300000_32(Context context, RoomContext roomContext, DataCenter dataCenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l2 = roomContext;
        this.l1 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS306S0300000_32(View view, AudienceMoreShareGuider audienceMoreShareGuider, View view2, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l2 = audienceMoreShareGuider;
        this.l0 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS306S0300000_32(FrameLayout frameLayout, FrameLayout frameLayout2, DanmakuSectionProvider danmakuSectionProvider, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l0 = frameLayout;
        this.l2 = frameLayout2;
        this.l1 = danmakuSectionProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS306S0300000_32(BottomRightCommonCardHandler bottomRightCommonCardHandler, BottomRightCommonCardHandler bottomRightCommonCardHandler2, C0AE9 c0ae9, Pair<? extends AbstractC1625090sHY, ? extends InterfaceC1626180sJJ> pair) {
        super(0);
        this.$t = pair;
        this.l2 = bottomRightCommonCardHandler;
        this.l0 = bottomRightCommonCardHandler2;
        this.l1 = c0ae9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS306S0300000_32(ProfitCheckConfig profitCheckConfig, ProfitCheckConfig profitCheckConfig2, ProfitCheckServiceImpl profitCheckServiceImpl, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l0 = profitCheckConfig;
        this.l2 = profitCheckConfig2;
        this.l1 = profitCheckServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS306S0300000_32(AudienceMoreShareGuider audienceMoreShareGuider, View view, View view2, int i) {
        super(0);
        this.$t = i;
        this.l2 = audienceMoreShareGuider;
        this.l0 = view;
        this.l1 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS306S0300000_32(BizAdMsgPanelViewManager bizAdMsgPanelViewManager, InterfaceC1597590rZC interfaceC1597590rZC, BizAdMsgPanelViewManager.BizAdMsgTopView bizAdMsgTopView, int i) {
        super(0);
        this.$t = i;
        this.l1 = bizAdMsgPanelViewManager;
        this.l0 = interfaceC1597590rZC;
        this.l2 = bizAdMsgTopView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS306S0300000_32(BizAdMsgPanelViewManager bizAdMsgPanelViewManager, BizAdMsgPanelViewManager.BizAdMsgTopView bizAdMsgTopView, InterfaceC1597590rZC interfaceC1597590rZC, int i) {
        super(0);
        this.$t = i;
        this.l1 = bizAdMsgPanelViewManager;
        this.l2 = bizAdMsgTopView;
        this.l0 = interfaceC1597590rZC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS306S0300000_32(LikeEggPSTopView likeEggPSTopView, Context context, C268590AXu c268590AXu, int i) {
        super(0);
        this.$t = i;
        this.l2 = likeEggPSTopView;
        this.l0 = context;
        this.l1 = c268590AXu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS306S0300000_32(LikeEggManager likeEggManager, Context context, C268590AXu c268590AXu, int i) {
        super(0);
        this.$t = i;
        this.l2 = likeEggManager;
        this.l0 = context;
        this.l1 = c268590AXu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS306S0300000_32(RevRoomServiceImpl revRoomServiceImpl, RevRoomServiceImpl revRoomServiceImpl2, C1936407bT<Object> c1936407bT, Function0<Object> function0) {
        super(0);
        this.$t = function0;
        this.l2 = revRoomServiceImpl;
        this.l1 = revRoomServiceImpl2;
        this.l0 = c1936407bT;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS306S0300000_32(DataCenter dataCenter, DataCenter dataCenter2, AtomicBoolean atomicBoolean, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = dataCenter;
        this.l2 = dataCenter2;
        this.l0 = atomicBoolean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS306S0300000_32(RenderRequest renderRequest, Canvas canvas, CarnivalRenderEngineView carnivalRenderEngineView, int i) {
        super(0);
        this.$t = i;
        this.l1 = renderRequest;
        this.l0 = canvas;
        this.l2 = carnivalRenderEngineView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS306S0300000_32(RichEditText richEditText, Ref.IntRef intRef, SpannableString spannableString, int i) {
        super(0);
        this.$t = i;
        this.l2 = richEditText;
        this.l0 = intRef;
        this.l1 = spannableString;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS306S0300000_32(List list, List<C1600910reY> list2, Ref.ObjectRef<C1600910reY> objectRef, C1601510rfW c1601510rfW) {
        super(0);
        this.$t = c1601510rfW;
        this.l1 = list;
        this.l0 = list2;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS306S0300000_32(Function0 function0, Function0<? extends Completable> function02, CompositeDisposable compositeDisposable, CompletableEmitter completableEmitter) {
        super(0);
        this.$t = completableEmitter;
        this.l2 = function0;
        this.l0 = function02;
        this.l1 = compositeDisposable;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS306S0300000_32 aLambdaS306S0300000_32) throws Throwable {
        Completable completable = (Completable) ((Function0) aLambdaS306S0300000_32.l2).invoke();
        final CompositeDisposable compositeDisposable = (CompositeDisposable) aLambdaS306S0300000_32.l0;
        final CompletableEmitter completableEmitter = (CompletableEmitter) aLambdaS306S0300000_32.l1;
        completable.subscribe(new InterfaceC1629260sOH() { // from class: X.0sQU
            @Override // X.InterfaceC1629260sOH
            public final void onComplete() {
                completableEmitter.onComplete();
            }

            @Override // X.InterfaceC1629260sOH
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                completableEmitter.onError(e);
            }

            @Override // X.InterfaceC1629260sOH
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                RxUtilKt.LIZIZ(d, compositeDisposable);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        ((BottomRightCommonCardHandler) aLambdaS306S0300000_32.l2).LJIIIZ(((C1471830oIM) aLambdaS306S0300000_32.l1).LIZIZ, (CompositeDisposable) aLambdaS306S0300000_32.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        return new ChatChannelLinkStateController((Context) aLambdaS306S0300000_32.l0, (RoomContext) aLambdaS306S0300000_32.l2, (DataCenter) aLambdaS306S0300000_32.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        InteractivityContextInitHelper.LIZJ((RoomContext) aLambdaS306S0300000_32.l2, (InteractivityContext) aLambdaS306S0300000_32.l1, (CompositeDisposable) aLambdaS306S0300000_32.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        AbstractC1625090sHY abstractC1625090sHY;
        BottomRightCommonCardHandler bottomRightCommonCardHandler = (BottomRightCommonCardHandler) aLambdaS306S0300000_32.l2;
        C0AE9 c0ae9 = (C0AE9) aLambdaS306S0300000_32.l0;
        Pair pair = (Pair) aLambdaS306S0300000_32.l1;
        if (pair != null) {
            abstractC1625090sHY = (AbstractC1625090sHY) pair.getFirst();
        } else {
            abstractC1625090sHY = null;
        }
        bottomRightCommonCardHandler.LJIIJ(c0ae9, abstractC1625090sHY);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        C1599270rbu c1599270rbu = (C1599270rbu) aLambdaS306S0300000_32.l0;
        c1599270rbu.LJII = (CombinedTextRenderView) aLambdaS306S0300000_32.l2;
        if (c1599270rbu.LJI) {
            ((InterfaceC1598320raN) aLambdaS306S0300000_32.l1).LIZ(c1599270rbu);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        ((RenderRequest) aLambdaS306S0300000_32.l1).LIZ(new ALambdaS505S0200000_32((Canvas) aLambdaS306S0300000_32.l0, (CarnivalRenderEngineView) aLambdaS306S0300000_32.l2, 153));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        ((FrameLayout) aLambdaS306S0300000_32.l0).setAlpha(0.0f);
        ((DanmakuSectionProvider) aLambdaS306S0300000_32.l2).LJIIIZ = 0.0f;
        UtilityKotlinExtentionsKt.LJIJI((FrameLayout) aLambdaS306S0300000_32.l0);
        ((Function0) aLambdaS306S0300000_32.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        ((InterfaceC1595330rVY) aLambdaS306S0300000_32.l1).LIZJ(((PSPinWidget) aLambdaS306S0300000_32.l2).b, (HighlightItem) aLambdaS306S0300000_32.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        ((InterfaceC1595330rVY) aLambdaS306S0300000_32.l1).LIZIZ((HighlightItem) aLambdaS306S0300000_32.l0);
        ((PSPinWidget) aLambdaS306S0300000_32.l2).Ig();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        ((InterfaceC1595330rVY) aLambdaS306S0300000_32.l1).LIZLLL(((PSPinWidget) aLambdaS306S0300000_32.l2).b, (HighlightItem) aLambdaS306S0300000_32.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        PSTopContainer pSTopContainer = (PSTopContainer) aLambdaS306S0300000_32.l2;
        InterfaceC1597630rZG interfaceC1597630rZG = (InterfaceC1597630rZG) aLambdaS306S0300000_32.l1;
        ShowFinishType showFinishType = (ShowFinishType) ((C1592000rQB) aLambdaS306S0300000_32.l0).LIZ.LIZJ("finish_type");
        if (showFinishType == null) {
            showFinishType = ShowFinishType.NORMAL;
        }
        pSTopContainer.LJIILLIIL(interfaceC1597630rZG, showFinishType);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        ((TopRightCommonCardHandler) aLambdaS306S0300000_32.l2).LJIIIZ(((C1471830oIM) aLambdaS306S0300000_32.l1).LIZIZ, (CompositeDisposable) aLambdaS306S0300000_32.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        Editable text = ((RichEditText) aLambdaS306S0300000_32.l2).getText();
        if (text != null) {
            text.insert(((Ref.IntRef) aLambdaS306S0300000_32.l0).element, (SpannableString) aLambdaS306S0300000_32.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        InterfaceC1623880sFb interfaceC1623880sFb = (InterfaceC1623880sFb) aLambdaS306S0300000_32.l0;
        if (interfaceC1623880sFb != null) {
            interfaceC1623880sFb.LLJ(((C1625800sIh) aLambdaS306S0300000_32.l1).LIZIZ);
        }
        ((HideCardPs) aLambdaS306S0300000_32.l2).LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        ((CommonShortTouchWidget) aLambdaS306S0300000_32.l2).uh((ShortTouchRetrofitApi) aLambdaS306S0300000_32.l1, (C1626890sKS) aLambdaS306S0300000_32.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        UtilityKotlinExtentionsKt.LJIL((View) aLambdaS306S0300000_32.l1);
        AudienceMoreShareGuider audienceMoreShareGuider = (AudienceMoreShareGuider) aLambdaS306S0300000_32.l2;
        View view = (View) aLambdaS306S0300000_32.l0;
        audienceMoreShareGuider.getClass();
        AudienceMoreShareGuider.LIZ(255, view);
        AudienceMoreShareGuider audienceMoreShareGuider2 = (AudienceMoreShareGuider) aLambdaS306S0300000_32.l2;
        View view2 = (View) aLambdaS306S0300000_32.l1;
        audienceMoreShareGuider2.getClass();
        AudienceMoreShareGuider.LIZ(0, view2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        ViewTreeObserver viewTreeObserver = ((BizAdMsgPanelViewManager) aLambdaS306S0300000_32.l1).b.getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, ((BizAdMsgPanelViewManager) aLambdaS306S0300000_32.l1).k);
        }
        ((BizAdMsgPanelViewManager) aLambdaS306S0300000_32.l1).f = false;
        ((InterfaceC1597590rZC) aLambdaS306S0300000_32.l0).LJ((BizAdMsgPanelViewManager.BizAdMsgTopView) aLambdaS306S0300000_32.l2);
        ((BizAdMsgPanelViewManager) aLambdaS306S0300000_32.l1).LJIIIZ();
        ((BizAdMsgPanelViewManager) aLambdaS306S0300000_32.l1).LJIIIIZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        boolean zLJIIL = ChatChannelUtils.LJIIL(C04YG.LIZLLL(RoomContext.R9, (DataCenter) aLambdaS306S0300000_32.l1, 0L, 2), (DataCenter) aLambdaS306S0300000_32.l1);
        if (((AtomicBoolean) aLambdaS306S0300000_32.l2).get() != zLJIIL) {
            ((AtomicBoolean) aLambdaS306S0300000_32.l2).set(zLJIIL);
            ((Function1) aLambdaS306S0300000_32.l0).invoke(Boolean.valueOf(zLJIIL));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        boolean zLJIIL = ChatChannelUtils.LJIIL(C04YG.LIZLLL(RoomContext.R9, (DataCenter) aLambdaS306S0300000_32.l1, 0L, 2), (DataCenter) aLambdaS306S0300000_32.l1);
        if (((AtomicBoolean) aLambdaS306S0300000_32.l2).get() != zLJIIL) {
            ((AtomicBoolean) aLambdaS306S0300000_32.l2).set(zLJIIL);
            ((Function1) aLambdaS306S0300000_32.l0).invoke(Boolean.valueOf(zLJIIL));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        LikeEggPSTopView likeEggPSTopView = (LikeEggPSTopView) aLambdaS306S0300000_32.l2;
        Context context = (Context) aLambdaS306S0300000_32.l0;
        C268590AXu c268590AXu = (C268590AXu) aLambdaS306S0300000_32.l1;
        likeEggPSTopView.getClass();
        C1608240rqN c1608240rqN = LikeEggTemplatePreviewDialog.Companion;
        ALambdaS348S0300000_32 aLambdaS348S0300000_32 = new ALambdaS348S0300000_32(likeEggPSTopView, c268590AXu, context, 5);
        ALambdaS348S0300000_32 aLambdaS348S0300000_322 = new ALambdaS348S0300000_32(likeEggPSTopView, c268590AXu, context, 6);
        DataCenter dataCenter = likeEggPSTopView.LJIILIIL;
        c1608240rqN.getClass();
        C1608240rqN.LIZ(context, c268590AXu, aLambdaS348S0300000_32, aLambdaS348S0300000_322, 0, dataCenter);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        LikeEggManager likeEggManager = (LikeEggManager) aLambdaS306S0300000_32.l2;
        Context context = (Context) aLambdaS306S0300000_32.l0;
        Intrinsics.checkNotNull(context);
        C268590AXu c268590AXu = (C268590AXu) aLambdaS306S0300000_32.l1;
        likeEggManager.getClass();
        C1608240rqN c1608240rqN = LikeEggTemplatePreviewDialog.Companion;
        ALambdaS608S0200000_32 aLambdaS608S0200000_32 = new ALambdaS608S0200000_32(c268590AXu, likeEggManager, 63);
        ALambdaS608S0200000_32 aLambdaS608S0200000_322 = new ALambdaS608S0200000_32(c268590AXu, likeEggManager, 64);
        DataCenter dataCenter = likeEggManager.LIZIZ;
        c1608240rqN.getClass();
        C1608240rqN.LIZ(context, c268590AXu, aLambdaS608S0200000_32, aLambdaS608S0200000_322, 0, dataCenter);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        ((List) aLambdaS306S0300000_32.l1).remove(((Ref.ObjectRef) aLambdaS306S0300000_32.l0).element);
        C1601520rfX c1601520rfX = ((C1601510rfW) aLambdaS306S0300000_32.l2).LIZIZ;
        C1600910reY c1600910reY = (C1600910reY) ((Ref.ObjectRef) aLambdaS306S0300000_32.l0).element;
        int i = c1600910reY.LJFF;
        c1601520rfX.getClass();
        AbstractC1601710rfq abstractC1601710rfq = c1601520rfX.LIZIZ.get(i);
        Intrinsics.checkNotNull(abstractC1601710rfq, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.zdanmaku.layout.danmakuline.LiveRadiusDanmakuLine");
        ((C1601530rfY) abstractC1601710rfq).LJ.remove(c1600910reY);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        C1636950sag c1636950sag = (C1636950sag) aLambdaS306S0300000_32.l0;
        ParticipateStatus participateStatus = (ParticipateStatus) aLambdaS306S0300000_32.l1;
        c1636950sag.getClass();
        Intrinsics.checkNotNullParameter(participateStatus, "<set-?>");
        c1636950sag.LJ = participateStatus;
        C1233750i6M c1233750i6M = ((ParticipateSettingDialog) aLambdaS306S0300000_32.l2).viewModel;
        C1233750i6M c1233750i6M2 = null;
        if (c1233750i6M == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1233750i6M = null;
        }
        MutableLiveData<List<C1636950sag>> mutableLiveData = c1233750i6M.c;
        C1233750i6M c1233750i6M3 = ((ParticipateSettingDialog) aLambdaS306S0300000_32.l2).viewModel;
        if (c1233750i6M3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            c1233750i6M2 = c1233750i6M3;
        }
        mutableLiveData.setValue(c1233750i6M2.c.getValue());
        return Unit.INSTANCE;
    }

    public static final Object invoke$32(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        Object objLIZJ = ((RevRoomServiceImpl) aLambdaS306S0300000_32.l2).a.LIZ().LIZJ((C1936407bT) aLambdaS306S0300000_32.l1);
        if (objLIZJ == null) {
            if (!((RevRoomServiceImpl) aLambdaS306S0300000_32.l2).b.isLocalTest()) {
                return ((Function0) aLambdaS306S0300000_32.l0).invoke();
            }
            throw new IllegalStateException("Cannot resolve dependency");
        }
        return objLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        InterfaceC1623880sFb interfaceC1623880sFb = (InterfaceC1623880sFb) aLambdaS306S0300000_32.l1;
        if (interfaceC1623880sFb != null) {
            interfaceC1623880sFb.LLJJIII((AbstractC1625090sHY) aLambdaS306S0300000_32.l0);
        }
        InterfaceC1623880sFb interfaceC1623880sFb2 = (InterfaceC1623880sFb) aLambdaS306S0300000_32.l1;
        if (interfaceC1623880sFb2 != null) {
            interfaceC1623880sFb2.LLJI((AbstractC1625090sHY) aLambdaS306S0300000_32.l0);
        }
        InterfaceC1623880sFb interfaceC1623880sFb3 = (InterfaceC1623880sFb) aLambdaS306S0300000_32.l1;
        if (interfaceC1623880sFb3 != null) {
            interfaceC1623880sFb3.LLJJ((AbstractC1625090sHY) aLambdaS306S0300000_32.l0);
        }
        ((AttachContainerPs) aLambdaS306S0300000_32.l2).LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        AudienceMoreShareGuider audienceMoreShareGuider = (AudienceMoreShareGuider) aLambdaS306S0300000_32.l2;
        View view = (View) aLambdaS306S0300000_32.l0;
        audienceMoreShareGuider.getClass();
        AudienceMoreShareGuider.LIZ(0, view);
        AudienceMoreShareGuider audienceMoreShareGuider2 = (AudienceMoreShareGuider) aLambdaS306S0300000_32.l2;
        View view2 = (View) aLambdaS306S0300000_32.l1;
        audienceMoreShareGuider2.getClass();
        AudienceMoreShareGuider.LIZ(255, view2);
        AudienceMoreShareGuider audienceMoreShareGuider3 = (AudienceMoreShareGuider) aLambdaS306S0300000_32.l2;
        int i = audienceMoreShareGuider3.LJFF;
        if (i == -1) {
            PluginProperty<Long> pluginProperty = audienceMoreShareGuider3.LJII;
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, lValueOf);
        } else {
            audienceMoreShareGuider3.LIZLLL.getClass();
            if (i < 2) {
                ((AudienceMoreShareGuider) aLambdaS306S0300000_32.l2).LJFF++;
            } else {
                AudienceMoreShareGuider audienceMoreShareGuider4 = (AudienceMoreShareGuider) aLambdaS306S0300000_32.l2;
                int i2 = audienceMoreShareGuider4.LJFF;
                audienceMoreShareGuider4.LIZLLL.getClass();
                if (i2 == 2) {
                    ((AudienceMoreShareGuider) aLambdaS306S0300000_32.l2).LIZIZ();
                    ((AudienceMoreShareGuider) aLambdaS306S0300000_32.l2).LJFF = -1;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        BizAdMsgPanelViewManager bizAdMsgPanelViewManager = (BizAdMsgPanelViewManager) aLambdaS306S0300000_32.l1;
        bizAdMsgPanelViewManager.j = bizAdMsgPanelViewManager.b.getWidth();
        InterfaceC1773006qD interfaceC1773006qDLJIIJ = C1756906nc.LJIIJ();
        if (interfaceC1773006qDLJIIJ != null) {
            interfaceC1773006qDLJIIJ.LIZLLL("activity_ad_show", "comment_screen", ((BizAdMsgPanelViewManager.BizAdMsgTopView) aLambdaS306S0300000_32.l2).LJIILIIL, null);
        }
        ViewTreeObserver viewTreeObserver = ((BizAdMsgPanelViewManager) aLambdaS306S0300000_32.l1).b.getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, ((BizAdMsgPanelViewManager) aLambdaS306S0300000_32.l1).k);
        }
        RxUtilKt.LIZIZ(Observable.timer(((BizAdMsgPanelViewManager.BizAdMsgTopView) aLambdaS306S0300000_32.l2).LJIILIIL.displaySecond, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS255S0300000_32((BizAdMsgPanelViewManager) aLambdaS306S0300000_32.l1, (InterfaceC1597590rZC) aLambdaS306S0300000_32.l0, (BizAdMsgPanelViewManager.BizAdMsgTopView) aLambdaS306S0300000_32.l2, 23), 159)), ((BizAdMsgPanelViewManager) aLambdaS306S0300000_32.l1).e);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        Disposable disposable = ((NormalGiftCombViewV2) aLambdaS306S0300000_32.l2).F;
        if (disposable != null) {
            disposable.dispose();
        }
        ((NormalGiftCombViewV2) aLambdaS306S0300000_32.l2).LJJIJIIJIL(((SeriesTrayInfo) aLambdaS306S0300000_32.l1).getDuration() - CameraPositionSearchWaitTime.DEFAULT);
        View viewLJIILJJIL = ((NormalGiftCombViewV2) aLambdaS306S0300000_32.l2).LJIILJJIL(R.id.j0h);
        if (viewLJIILJJIL != null) {
            viewLJIILJJIL.setAlpha(0.1f);
        }
        GiftIconMaskView giftIconMaskView = (GiftIconMaskView) ((NormalGiftCombViewV2) aLambdaS306S0300000_32.l2).LJIILJJIL(R.id.j0h);
        if (giftIconMaskView != null) {
            giftIconMaskView.LIZ((Bitmap) aLambdaS306S0300000_32.l0);
        }
        ((NormalGiftCombViewV2) aLambdaS306S0300000_32.l2).LJJIJLIJ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1591810rPs roomDataContext2;
        IRoomContextService dataService = ((AbstractC1588580rKf) aLambdaS306S0300000_32.l2).getDataService();
        if (dataService != null && (roomDataContext2 = dataService.getRoomDataContext(((AbstractC1588580rKf) aLambdaS306S0300000_32.l2).dataCenter, 0L)) != null && roomDataContext2.x2()) {
            return new VSLiveShowMessageRepoManager((DataCenter) aLambdaS306S0300000_32.l0, (C1589640rMN) aLambdaS306S0300000_32.l1);
        }
        IRoomContextService dataService2 = ((AbstractC1588580rKf) aLambdaS306S0300000_32.l2).getDataService();
        if (dataService2 != null && (roomDataContext = dataService2.getRoomDataContext(((AbstractC1588580rKf) aLambdaS306S0300000_32.l2).dataCenter, 0L)) != null && roomDataContext.x0()) {
            return new VSFirstShowMessageRepoManager((DataCenter) aLambdaS306S0300000_32.l0, (C1589640rMN) aLambdaS306S0300000_32.l1);
        }
        return new NormalMessageRepoManager((DataCenter) aLambdaS306S0300000_32.l0, (C1589640rMN) aLambdaS306S0300000_32.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        int[] iArr = {0, 0};
        HorizontalScrollView horizontalScrollView = ((PortraitShortTermIndicatorWidget) aLambdaS306S0300000_32.l2).l;
        HorizontalScrollView horizontalScrollView2 = null;
        if (horizontalScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            horizontalScrollView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(horizontalScrollView, iArr);
        int i = iArr[0] + ((Rect) aLambdaS306S0300000_32.l1).left;
        HorizontalScrollView horizontalScrollView3 = ((PortraitShortTermIndicatorWidget) aLambdaS306S0300000_32.l2).l;
        if (horizontalScrollView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
        } else {
            horizontalScrollView2 = horizontalScrollView3;
        }
        int scrollX = i - horizontalScrollView2.getScrollX();
        int i2 = iArr[1];
        return new C1627600sLb(new C1627470sLO((C1627370sLE) aLambdaS306S0300000_32.l0, new Rect(scrollX, i2, ((Rect) aLambdaS306S0300000_32.l1).width() + scrollX, ((Rect) aLambdaS306S0300000_32.l1).height() + i2)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS306S0300000_32 aLambdaS306S0300000_32) {
        if (LiveConfigSettingKeysCollection$LIVE_TOOLBAR_CHECK_REMOVE_SAME_SLOT_OPEN.INSTANCE.getValue().booleanValue()) {
            Lazy lazy = ToolbarComponentCheckManager.LIZ;
            C1888507Lc c1888507Lc = (C1888507Lc) aLambdaS306S0300000_32.l1;
            Set<NewToolbarButtonConstants> setKeySet = ToolbarComponentCheckManager.LJ.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            Iterator<T> it = setKeySet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                NewToolbarButtonConstants newToolbarButtonConstants = (NewToolbarButtonConstants) it.next();
                if (newToolbarButtonConstants.LIZIZ == c1888507Lc.LJFF) {
                    ToolbarComponentCheckManager.LJ.remove(newToolbarButtonConstants);
                    break;
                }
            }
        }
        Lazy lazy2 = ToolbarComponentCheckManager.LIZ;
        C1888507Lc c1888507Lc2 = (C1888507Lc) aLambdaS306S0300000_32.l1;
        if ((!c1888507Lc2.LJIIJJI.LIZIZ || LiveInfraSettingKeys.LIVE_TOOLBAR_FIX_DOUBLE_CHECK_DELAY.getValue().booleanValue()) && ToolbarComponentCheckManager.LIZJ.contains(Integer.valueOf(c1888507Lc2.LIZ)) && ToolbarComponentCheckManager.LIZLLL.get(c1888507Lc2.LIZ) == null) {
            C1888507Lc c1888507Lc3 = (C1888507Lc) aLambdaS306S0300000_32.l1;
            Set<NewToolbarButtonConstants> setKeySet2 = ToolbarComponentCheckManager.LJ.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
            Iterator<T> it2 = setKeySet2.iterator();
            while (it2.hasNext()) {
                if (((NewToolbarButtonConstants) it2.next()).LIZIZ == c1888507Lc3.LJFF) {
                    ALogger.e("NewToolbarLog", "delayList same groupId is error");
                }
            }
            NewToolbarButtonConstants newToolbarButtonConstantsLIZ = C18536077r.LIZ(((C1888507Lc) aLambdaS306S0300000_32.l1).LIZ);
            if (newToolbarButtonConstantsLIZ != null) {
                final C1888507Lc c1888507Lc4 = (C1888507Lc) aLambdaS306S0300000_32.l1;
                final Function0 function0 = (Function0) aLambdaS306S0300000_32.l0;
                final Function1 function1 = (Function1) aLambdaS306S0300000_32.l2;
                ToolbarComponentCheckManager.LJ.put(newToolbarButtonConstantsLIZ, new Runnable() { // from class: X.0s7O
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Lazy lazy3 = ToolbarComponentCheckManager.LIZ;
                        ToolbarComponentCheckManager.LIZ(c1888507Lc4, function0, function1);
                    }
                });
                StringBuilder sb = StringBuilderCache.get();
                sb.append("put ");
                sb.append(newToolbarButtonConstantsLIZ.LIZJ);
                sb.append(" to delay list");
                ALogger.i("NewToolbarLog", StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(((C1888507Lc) aLambdaS306S0300000_32.l1).LIZ);
                sb2.append(" doubleCheck mapping constants error");
                ALogger.e("NewToolbarLog", StringBuilderCache.release(sb2));
            }
        } else {
            ToolbarComponentCheckManager.LIZ((C1888507Lc) aLambdaS306S0300000_32.l1, (Function0) aLambdaS306S0300000_32.l0, (Function1) aLambdaS306S0300000_32.l2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0083, code lost:
    
        if (r0 <= 100) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0085, code lost:
    
        r0 = com.bytedance.android.live.profit.privilege.model.ProfitCheckType.GENERAL_TASK;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0087, code lost:
    
        r2 = r0.getTypeName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x008c, code lost:
    
        r0 = com.bytedance.android.live.profit.privilege.model.ProfitCheckType.Unknown;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS306S0300000_32 r16) {
        /*
            r8 = r16
            java.lang.Object r0 = r8.l0
            com.bytedance.android.live.profit.privilege.ProfitCheckConfig r0 = (com.bytedance.android.live.profit.privilege.ProfitCheckConfig) r0
            java.util.List r1 = r0.getConfigs()
            java.lang.Object r7 = r8.l2
            com.bytedance.android.live.profit.profitCheck.ProfitCheckServiceImpl r7 = (com.bytedance.android.live.profit.profitCheck.ProfitCheckServiceImpl) r7
            java.lang.Object r6 = r8.l1
            java.util.Map r6 = (java.util.Map) r6
            java.util.ArrayList r5 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r5.<init>(r0)
            java.util.Iterator r16 = r1.iterator()
        L21:
            boolean r0 = r16.hasNext()
            if (r0 == 0) goto L8f
            java.lang.Object r3 = r16.next()
            X.09o6 r3 = (X.C2524309o6) r3
            X.0skL r9 = new X.0skL
            X.0i85 r4 = new X.0i85
            X.0skP r2 = com.bytedance.android.live.profit.privilege.model.ProfitCheckType.Companion
            long r0 = r3.b
            r2.getClass()
            com.bytedance.android.live.profit.privilege.model.ProfitCheckType[] r15 = com.bytedance.android.live.profit.privilege.model.ProfitCheckType.values()
            int r14 = r15.length
            r13 = 0
        L3e:
            if (r13 >= r14) goto L7f
            r12 = r15[r13]
            long r10 = r12.getIndex()
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 != 0) goto L7c
            java.lang.String r2 = r12.getTypeName()
            if (r2 == 0) goto L7f
        L50:
            long r0 = r3.b
            r4.<init>(r2, r0)
            X.0skO r2 = com.bytedance.android.live.profit.privilege.model.ReportType.Companion
            long r0 = r3.d
            r2.getClass()
            com.bytedance.android.live.profit.privilege.model.ReportType r11 = X.C1642970skO.LIZ(r0)
            long r2 = r3.c
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r2 = r2 * r0
            long r12 = X.C946800adX.LIZIZ()
            long r12 = r12 + r2
            java.util.Map r14 = r7.LIZLLL(r6)
            java.util.Map r15 = com.bytedance.android.live.profit.profitCheck.ProfitCheckServiceImpl.LIZ(r6)
            r10 = r4
            r9 = r9
            r9.<init>(r10, r11, r12, r14, r15)
            r5.add(r9)
            goto L21
        L7c:
            int r13 = r13 + 1
            goto L3e
        L7f:
            r10 = 100
            int r2 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r2 <= 0) goto L8c
            com.bytedance.android.live.profit.privilege.model.ProfitCheckType r0 = com.bytedance.android.live.profit.privilege.model.ProfitCheckType.GENERAL_TASK
        L87:
            java.lang.String r2 = r0.getTypeName()
            goto L50
        L8c:
            com.bytedance.android.live.profit.privilege.model.ProfitCheckType r0 = com.bytedance.android.live.profit.privilege.model.ProfitCheckType.Unknown
            goto L87
        L8f:
            java.lang.Object r0 = r8.l2
            com.bytedance.android.live.profit.profitCheck.ProfitCheckServiceImpl r0 = (com.bytedance.android.live.profit.profitCheck.ProfitCheckServiceImpl) r0
            java.util.List<X.0skL> r0 = r0.c
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            r0.addAll(r5)
            java.lang.Object r2 = r8.l2
            com.bytedance.android.live.profit.profitCheck.ProfitCheckServiceImpl r2 = (com.bytedance.android.live.profit.profitCheck.ProfitCheckServiceImpl) r2
            r2.getClass()
            kotlin.jvm.internal.ALambdaS863S0100000_32 r1 = new kotlin.jvm.internal.ALambdaS863S0100000_32
            r0 = 29
            r1.<init>(r2, r0)
            io.reactivex.subjects.PublishSubject<kotlin.jvm.functions.Function0<kotlin.Unit>> r0 = r2.e
            r0.onNext(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS306S0300000_32.invoke$6(kotlin.jvm.internal.ALambdaS306S0300000_32):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS306S0300000_32 aLambdaS306S0300000_32) throws Throwable {
        int iLJIILJJIL;
        int i;
        InterfaceC1620900sAn sceneState;
        InterfaceC1455860nsb value;
        Disposable disposableMO0;
        Disposable disposableRegisterExpBizListener;
        C1627380sLF c1627380sLF = (C1627380sLF) aLambdaS306S0300000_32.l2;
        Object obj = aLambdaS306S0300000_32.l1;
        int i2 = 0;
        if (!c1627380sLF.d && !c1627380sLF.c.containsKey(obj)) {
            final IconServiceImpl<?> iconServiceImpl = new IconServiceImpl<>((IIconModel) aLambdaS306S0300000_32.l0);
            ((C1627380sLF) aLambdaS306S0300000_32.l2).c.put(aLambdaS306S0300000_32.l1, iconServiceImpl);
            iconServiceImpl.d.subscribe(new AActionS415S0200000_32((C1627380sLF) aLambdaS306S0300000_32.l2, aLambdaS306S0300000_32.l1, 6));
            C1627380sLF c1627380sLF2 = (C1627380sLF) aLambdaS306S0300000_32.l2;
            Context context = c1627380sLF2.a;
            MiddlewareRoomContext dataContext = c1627380sLF2.b;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(dataContext, "dataContext");
            if (!iconServiceImpl.isDisposed()) {
                iconServiceImpl.b = context;
                iconServiceImpl.g = dataContext;
                ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class);
                if (iLiveExpMiddlewareService != null && (disposableRegisterExpBizListener = iLiveExpMiddlewareService.registerExpBizListener(new C1611130rv2(iconServiceImpl.a.LJIILJJIL()), new C06H6() { // from class: X.0sLI
                    @Override // X.C06H6, X.InterfaceC1620800sAd
                    public final boolean LIZ() {
                        iconServiceImpl.p = false;
                        return super.LIZ();
                    }

                    @Override // X.C06H6, X.InterfaceC1620800sAd
                    public final boolean LIZJ() {
                        iconServiceImpl.p = true;
                        return super.LIZJ();
                    }
                })) != null) {
                    RxUtilKt.LIZIZ(disposableRegisterExpBizListener, iconServiceImpl.e);
                }
                if (C1455840nsZ.LIZ() && (value = iconServiceImpl.getDataContext().dl1().getValue()) != null && (disposableMO0 = value.MO0(AnchorStrategy.StableMode, new InterfaceC1456010nsq() { // from class: X.0nsn
                    public final C1455970nsm a = new AbstractC1455930nsi() { // from class: X.0nsm
                    };

                    @Override // X.InterfaceC1456010nsq
                    public final void getPriority() {
                    }

                    @Override // X.InterfaceC1456010nsq
                    public final boolean onlyOnce() {
                        return true;
                    }

                    @Override // X.InterfaceC1456010nsq
                    public final AbstractC1455930nsi LJJII() {
                        return this.a;
                    }

                    @Override // X.InterfaceC1456010nsq
                    public final void h1() {
                        iconServiceImpl.p = false;
                    }

                    @Override // X.InterfaceC1456010nsq
                    public final List<TaskLevel> getLevels() {
                        TaskLevel.Companion.getClass();
                        return TaskLevel.aboveP2$delegate.getValue();
                    }

                    @Override // X.InterfaceC1456010nsq
                    public final boolean enable() {
                        return iconServiceImpl.getDataContext().vn1().getValue().booleanValue();
                    }

                    @Override // java.lang.Comparable
                    public final int compareTo(InterfaceC1456010nsq interfaceC1456010nsq) {
                        return C1455870nsc.LIZ(this, interfaceC1456010nsq);
                    }

                    @Override // X.InterfaceC1456010nsq
                    public final void E1(TaskLevel newLevel) {
                        Intrinsics.checkNotNullParameter(newLevel, "newLevel");
                        iconServiceImpl.p = true;
                    }
                })) != null) {
                    RxUtilKt.LIZIZ(disposableMO0, iconServiceImpl.e);
                }
                ILiveExpMiddlewareService iLiveExpMiddlewareService2 = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class);
                if (iLiveExpMiddlewareService2 != null && (sceneState = iLiveExpMiddlewareService2.getSceneState(null, new C1611130rv2(iconServiceImpl.a.LJIILJJIL()))) != null && sceneState.LIZ()) {
                    iconServiceImpl.p = true;
                }
                InterfaceC1627390sLG value2 = dataContext.Om1().getValue();
                if (value2 != null) {
                    iconServiceImpl.h = value2;
                    Disposable disposableSubscribe = value2.J70().subscribe(new AConsumerS119S0100000_32((Function1) new IconServiceImpl$initialize$1(iconServiceImpl), 115));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    iconServiceImpl.LJIJI(disposableSubscribe);
                    FrameLayout frameLayout = new FrameLayout(context);
                    iconServiceImpl.i = frameLayout;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.MarginLayoutParams(iconServiceImpl.a.getIconWidth(), iconServiceImpl.a.getIconHeight()));
                    FrameLayout frameLayout2 = iconServiceImpl.i;
                    if (frameLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        frameLayout2 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new ACListenerS40S0100000_2(iconServiceImpl, 555));
                    iconServiceImpl.f = true;
                    iconServiceImpl.a.LJIIL(iconServiceImpl);
                    InterfaceC1627390sLG interfaceC1627390sLG = iconServiceImpl.h;
                    if (interfaceC1627390sLG == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stiManager");
                        interfaceC1627390sLG = null;
                    }
                    if (interfaceC1627390sLG.gY() == null) {
                        InterfaceC1627390sLG interfaceC1627390sLG2 = iconServiceImpl.h;
                        if (interfaceC1627390sLG2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("stiManager");
                            interfaceC1627390sLG2 = null;
                        }
                        interfaceC1627390sLG2.yr(new C1627290sL6(dataContext));
                    }
                    if (!iconServiceImpl.j) {
                        iconServiceImpl.LIZ(null, iconServiceImpl.k);
                    }
                }
            }
            if (LIVE_ENABLE_SHORTTOUCH_TERM_STRATEGY.INSTANCE.getValue().booleanValue() && !TextUtils.isEmpty(((C1627380sLF) aLambdaS306S0300000_32.l2).e)) {
                String str = ((C1627380sLF) aLambdaS306S0300000_32.l2).e;
                IIconModel iIconModel = (IIconModel) aLambdaS306S0300000_32.l0;
                if (iIconModel != null) {
                    iLJIILJJIL = iIconModel.LJIILJJIL();
                } else {
                    iLJIILJJIL = 0;
                }
                ShortTermIndicatorConfig.TempStateStrategy.TempStateStrategyInfo tempStateStrategyInfoLJIILJJIL = iconServiceImpl.LJIILJJIL(str, iLJIILJJIL);
                if (tempStateStrategyInfoLJIILJJIL != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("strategyKey = ");
                    sb.append(((C1627380sLF) aLambdaS306S0300000_32.l2).e);
                    sb.append("strategyInfo = ");
                    ShortTermIndicatorConfig.TempStateType tempStateType = tempStateStrategyInfoLJIILJJIL.LIZ;
                    if (tempStateType != null) {
                        i = tempStateType.strategyType;
                    } else {
                        i = 0;
                    }
                    sb.append(i);
                    ALogger.i("ShortTermIconFramework", StringBuilderCache.release(sb));
                    ShortTermIndicatorConfig.TempStateType tempStateType2 = tempStateStrategyInfoLJIILJJIL.LIZ;
                    if (tempStateType2 != null) {
                        i2 = tempStateType2.strategyType;
                    }
                    iconServiceImpl.LJIILL(i2, tempStateStrategyInfoLJIILJJIL.LIZIZ * 1000);
                    ((C1627380sLF) aLambdaS306S0300000_32.l2).e = "";
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cacheStrategyKey = ");
                sb2.append(((C1627380sLF) aLambdaS306S0300000_32.l2).e);
                sb2.append(" strategyInfo == null");
                ALogger.i("ShortTermIconFramework", StringBuilderCache.release(sb2));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS306S0300000_32(C1627380sLF c1627380sLF, C1627380sLF c1627380sLF2, Object obj, IIconModel<?> iIconModel) {
        super(0);
        this.$t = iIconModel;
        this.l2 = c1627380sLF;
        this.l1 = c1627380sLF2;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS306S0300000_32(PortraitShortTermIndicatorWidget portraitShortTermIndicatorWidget, Rect rect, C1627370sLE c1627370sLE, int i) {
        super(0);
        this.$t = i;
        this.l2 = portraitShortTermIndicatorWidget;
        this.l1 = rect;
        this.l0 = c1627370sLE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS306S0300000_32(TopRightCommonCardHandler topRightCommonCardHandler, C1471830oIM c1471830oIM, CompositeDisposable compositeDisposable, int i) {
        super(0);
        this.$t = i;
        this.l2 = topRightCommonCardHandler;
        this.l1 = c1471830oIM;
        this.l0 = compositeDisposable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS306S0300000_32(NormalGiftCombViewV2 normalGiftCombViewV2, SeriesTrayInfo seriesTrayInfo, Bitmap bitmap, int i) {
        super(0);
        this.$t = i;
        this.l2 = normalGiftCombViewV2;
        this.l1 = seriesTrayInfo;
        this.l0 = bitmap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS306S0300000_32(RoomContext roomContext, InteractivityContext interactivityContext, CompositeDisposable compositeDisposable, int i) {
        super(0);
        this.$t = i;
        this.l2 = roomContext;
        this.l1 = interactivityContext;
        this.l0 = compositeDisposable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS306S0300000_32(CommonShortTouchWidget commonShortTouchWidget, ShortTouchRetrofitApi shortTouchRetrofitApi, C1626890sKS c1626890sKS, int i) {
        super(0);
        this.$t = i;
        this.l2 = commonShortTouchWidget;
        this.l1 = shortTouchRetrofitApi;
        this.l0 = c1626890sKS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS306S0300000_32(BottomRightCommonCardHandler bottomRightCommonCardHandler, C1471830oIM c1471830oIM, CompositeDisposable compositeDisposable, int i) {
        super(0);
        this.$t = i;
        this.l2 = bottomRightCommonCardHandler;
        this.l1 = c1471830oIM;
        this.l0 = compositeDisposable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS306S0300000_32(PSTopContainer pSTopContainer, InterfaceC1597630rZG interfaceC1597630rZG, C1592000rQB c1592000rQB, int i) {
        super(0);
        this.$t = i;
        this.l2 = pSTopContainer;
        this.l1 = interfaceC1597630rZG;
        this.l0 = c1592000rQB;
    }
}
