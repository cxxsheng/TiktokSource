package kotlin.jvm.internal;

import X.AbstractC1597450rYy;
import X.AbstractC1621970sCW;
import X.AbstractC1622330sD6;
import X.AbstractC1622490sDM;
import X.AbstractC1622700sDh;
import X.AbstractC1622940sE5;
import X.AbstractC1625090sHY;
import X.C06XN;
import X.C078W;
import X.C0AE9;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1407505Wc;
import X.C1577430r2g;
import X.C1578600r4Z;
import X.C1578920r55;
import X.C1589080rLT;
import X.C1592000rQB;
import X.C1597880rZf;
import X.C1604150rjm;
import X.C1604560rkR;
import X.C1605760rmN;
import X.C1611370rvQ;
import X.C1620950sAs;
import X.C1620960sAt;
import X.C1621210sBI;
import X.C1621570sBs;
import X.C1621880sCN;
import X.C1621980sCX;
import X.C1622070sCg;
import X.C1622230sCw;
import X.C1622240sCx;
import X.C1622630sDa;
import X.C1622640sDb;
import X.C1622650sDc;
import X.C1622920sE3;
import X.C1623230sEY;
import X.C1623620sFB;
import X.C1624130sG0;
import X.C1624980sHN;
import X.C1625060sHV;
import X.C1625220sHl;
import X.C1625580sIL;
import X.C1625800sIh;
import X.C1625820sIj;
import X.C1625910sIs;
import X.C1627500sLR;
import X.C1649700svF;
import X.C18536077r;
import X.C1888507Lc;
import X.C1GEZ;
import X.C20924216nd;
import X.C20936016pX;
import X.C658270Pl8;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1577450r2i;
import X.InterfaceC1579360r5n;
import X.InterfaceC1585630rFu;
import X.InterfaceC1591810rPs;
import X.InterfaceC1595330rVY;
import X.InterfaceC1597590rZC;
import X.InterfaceC1611180rv7;
import X.InterfaceC1617040s4Z;
import X.InterfaceC1620800sAd;
import X.InterfaceC1620880sAl;
import X.InterfaceC1621200sBH;
import X.InterfaceC1621890sCO;
import X.InterfaceC1621950sCU;
import X.InterfaceC1622790sDq;
import X.InterfaceC1622810sDs;
import X.InterfaceC1622870sDy;
import X.InterfaceC1625290sHs;
import X.InterfaceC1625660sIT;
import X.InterfaceC1626180sJJ;
import X.InterfaceC1627490sLQ;
import X.InterfaceC1627970sMC;
import X.InterfaceC1645700son;
import X.InterfaceC20867216eR;
import X.InterfaceC21118017dn;
import X.InterfaceC21118217dp;
import Y.AConsumerS119S0100000_32;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.push.LiveCommonPushMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.helper.LiveShareHelper;
import com.bytedance.android.live.messagewindow.business.card.BottomRightCommonCard;
import com.bytedance.android.live.messagewindow.framework.handler.BottomRightCommonCardHandler;
import com.bytedance.android.live.messagewindow.framework.schedule.CardActionScheduler;
import com.bytedance.android.live.messagewindow.framework.schedule.action.card.CardAction;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.room.api.messagewindow.lifecycle.ICardLifecycle$State;
import com.bytedance.android.live.room.api.messagewindow.schedule.ScheduleParams;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_TOOLBAR_CHECK_REMOVE_SAME_SLOT_OPEN;
import com.bytedance.android.livesdk.arch.intercept.InterceptType;
import com.bytedance.android.livesdk.arch.plugin.biz.BehaviorPlugin;
import com.bytedance.android.livesdk.arch.plugin.biz.PreloadContentPlugin;
import com.bytedance.android.livesdk.arch.plugin.handler.BehaviorPluginHandler;
import com.bytedance.android.livesdk.arch.task.CheckShowTask;
import com.bytedance.android.livesdk.arch.task.TaskFailureException;
import com.bytedance.android.livesdk.arch.task.TaskResult;
import com.bytedance.android.livesdk.arch.task.TbTaskFlower;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.IconServiceImpl;
import com.bytedance.android.livesdk.chatroom.publicscreen.GamePublicScreenPlugin;
import com.bytedance.android.livesdk.chatroom.publicscreen.VideoSharePublicScreenPlugin;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ToolbarQuickLoader;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.p009new.ToolbarOperateManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.model.SettingNormalModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.AudienceMoreShareGuider;
import com.bytedance.android.livesdk.chatroom.vs_impl.message.BizAdMsgPanelViewManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IScrollPageNameInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftTopicDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ScrollGuideStatus;
import com.bytedance.android.livesdk.interactivity.InteractivityContext;
import com.bytedance.android.livesdk.interactivity.InteractivityContextInitHelper;
import com.bytedance.android.livesdk.interactivity.api.IDiggService;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenPluginService;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenService;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.InteractionInfoResult;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageType;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.DanmakuSectionProvider;
import com.bytedance.android.livesdk.interactivity.imagerecognition.ImageRecognitionTask;
import com.bytedance.android.livesdk.interactivity.pin.container.v2.PSPinWidget;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rank.award.RankListAwardService;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.utils.AnAnimator;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.vs.model.MatchShareParam;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.android.livesdkapi.depend.model.match.CollectionItem;
import com.bytedance.android.livesdkapi.depend.model.match.CollectionResponseDataSingle;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public class ALambdaS255S0300000_32 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS255S0300000_32(InterfaceC1595330rVY interfaceC1595330rVY, PSPinWidget pSPinWidget, HighlightItem highlightItem, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC1595330rVY;
        this.l2 = pSPinWidget;
        this.l0 = highlightItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS255S0300000_32(C1604150rjm c1604150rjm, ViewGroup viewGroup, BaseEnterUserMessage baseEnterUserMessage, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1604150rjm;
        this.l2 = viewGroup;
        this.l1 = baseEnterUserMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS255S0300000_32(InterfaceC1611180rv7 interfaceC1611180rv7, InterfaceC1611180rv7 interfaceC1611180rv72, InterfaceC1620800sAd interfaceC1620800sAd, Ref.ObjectRef<Function0<Unit>> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l2 = interfaceC1611180rv7;
        this.l1 = interfaceC1611180rv72;
        this.l0 = interfaceC1620800sAd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS255S0300000_32(C1621210sBI c1621210sBI, SettingNormalModel settingNormalModel, InterfaceC1621200sBH interfaceC1621200sBH, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1621210sBI;
        this.l2 = settingNormalModel;
        this.l0 = interfaceC1621200sBH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS255S0300000_32(AbstractC1622330sD6 abstractC1622330sD6, PreloadContentPlugin preloadContentPlugin, C1888507Lc c1888507Lc, int i) {
        super(1);
        this.$t = i;
        this.l1 = abstractC1622330sD6;
        this.l2 = preloadContentPlugin;
        this.l0 = c1888507Lc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS255S0300000_32(View view, AudienceMoreShareGuider audienceMoreShareGuider, View view2, int i) {
        super(1);
        this.$t = i;
        this.l1 = view;
        this.l2 = audienceMoreShareGuider;
        this.l0 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS255S0300000_32(FrameLayout frameLayout, FrameLayout frameLayout2, DanmakuSectionProvider danmakuSectionProvider, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l0 = frameLayout;
        this.l2 = frameLayout2;
        this.l1 = danmakuSectionProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS255S0300000_32(FragmentActivity fragmentActivity, FragmentActivity fragmentActivity2, MatchShareParam matchShareParam, HashMap<String, String> map) {
        super(1);
        this.$t = map;
        this.l0 = fragmentActivity;
        this.l2 = fragmentActivity2;
        this.l1 = matchShareParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS255S0300000_32(BottomRightCommonCard bottomRightCommonCard, Integer num, Integer num2, int i) {
        super(1);
        this.$t = i;
        this.l2 = bottomRightCommonCard;
        this.l1 = num;
        this.l0 = num2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS255S0300000_32(BottomRightCommonCardHandler bottomRightCommonCardHandler, BottomRightCommonCardHandler bottomRightCommonCardHandler2, C0AE9 c0ae9, Pair<? extends AbstractC1625090sHY, ? extends InterfaceC1626180sJJ> pair) {
        super(1);
        this.$t = pair;
        this.l2 = bottomRightCommonCardHandler;
        this.l0 = bottomRightCommonCardHandler2;
        this.l1 = c0ae9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS255S0300000_32(CardActionScheduler cardActionScheduler, C1625820sIj c1625820sIj, CardAction cardAction, int i) {
        super(1);
        this.$t = i;
        this.l2 = cardActionScheduler;
        this.l1 = c1625820sIj;
        this.l0 = cardAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS255S0300000_32(BehaviorPluginHandler behaviorPluginHandler, AbstractC1622490sDM abstractC1622490sDM, AbstractC1622330sD6 abstractC1622330sD6, int i) {
        super(1);
        this.$t = i;
        this.l2 = behaviorPluginHandler;
        this.l0 = abstractC1622490sDM;
        this.l1 = abstractC1622330sD6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS255S0300000_32(CheckShowTask checkShowTask, InterfaceC1622790sDq interfaceC1622790sDq, InterfaceC1622870sDy interfaceC1622870sDy, int i) {
        super(1);
        this.$t = i;
        this.l2 = checkShowTask;
        this.l0 = interfaceC1622790sDq;
        this.l1 = interfaceC1622870sDy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS255S0300000_32(TbTaskFlower tbTaskFlower, TbTaskFlower tbTaskFlower2, InterfaceC1622870sDy interfaceC1622870sDy, List<? extends InterfaceC1622810sDs> list) {
        super(1);
        this.$t = list;
        this.l2 = tbTaskFlower;
        this.l0 = tbTaskFlower2;
        this.l1 = interfaceC1622870sDy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS255S0300000_32(RoomContext roomContext, C1578600r4Z c1578600r4Z, DataCenter dataCenter, int i) {
        super(1);
        this.$t = i;
        this.l1 = roomContext;
        this.l2 = c1578600r4Z;
        this.l0 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS255S0300000_32(RoomContext roomContext, DataCenter dataCenter, Context context, int i) {
        super(1);
        this.$t = i;
        this.l2 = roomContext;
        this.l1 = dataCenter;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS255S0300000_32(AbsShortTermIndicatorWidget absShortTermIndicatorWidget, AbsShortTermIndicatorWidget absShortTermIndicatorWidget2, View view, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = absShortTermIndicatorWidget;
        this.l1 = absShortTermIndicatorWidget2;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS255S0300000_32(IconServiceImpl iconServiceImpl, IconServiceImpl<Object> iconServiceImpl2, Function1<? super Long, String> function1, Object obj) {
        super(1);
        this.$t = obj;
        this.l2 = iconServiceImpl;
        this.l1 = iconServiceImpl2;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS255S0300000_32(SettingNormalModel settingNormalModel, C1621210sBI c1621210sBI, InterfaceC1621200sBH interfaceC1621200sBH, int i) {
        super(1);
        this.$t = i;
        this.l2 = settingNormalModel;
        this.l1 = c1621210sBI;
        this.l0 = interfaceC1621200sBH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS255S0300000_32(AudienceMoreShareGuider audienceMoreShareGuider, View view, View view2, int i) {
        super(1);
        this.$t = i;
        this.l2 = audienceMoreShareGuider;
        this.l1 = view;
        this.l0 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS255S0300000_32(InteractivityContext interactivityContext, RoomContext roomContext, DataCenter dataCenter, int i) {
        super(1);
        this.$t = i;
        this.l1 = interactivityContext;
        this.l2 = roomContext;
        this.l0 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS255S0300000_32(RankListAwardService rankListAwardService, RankListAwardService rankListAwardService2, Function1<? super List<C1GEZ>, Unit> function1, C1605760rmN c1605760rmN) {
        super(1);
        this.$t = c1605760rmN;
        this.l2 = rankListAwardService;
        this.l0 = rankListAwardService2;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS255S0300000_32(DataCenter dataCenter, NewToolbarButtonConstants newToolbarButtonConstants, ToolbarComponentCheckInterface toolbarComponentCheckInterface, int i) {
        super(1);
        this.$t = i;
        this.l0 = dataCenter;
        this.l2 = newToolbarButtonConstants;
        this.l1 = toolbarComponentCheckInterface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS255S0300000_32(Integer num, C1624980sHN c1624980sHN, Integer num2, int i) {
        super(1);
        this.$t = i;
        this.l0 = num;
        this.l2 = c1624980sHN;
        this.l1 = num2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS255S0300000_32(Function0 function0, Function0<Unit> function02, C1597880rZf c1597880rZf, InterfaceC1597590rZC interfaceC1597590rZC) {
        super(1);
        this.$t = interfaceC1597590rZC;
        this.l1 = function0;
        this.l2 = function02;
        this.l0 = c1597880rZf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS255S0300000_32(Function2 function2, Function2<? super Long, ? super Integer, ? extends IGift> function22, C1649700svF c1649700svF, Function1<? super IGift, Boolean> function1) {
        super(1);
        this.$t = function1;
        this.l2 = function2;
        this.l1 = function22;
        this.l0 = c1649700svF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS255S0300000_32(Ref.LongRef longRef, ImageRecognitionTask imageRecognitionTask, Ref.LongRef longRef2, int i) {
        super(1);
        this.$t = i;
        this.l0 = longRef;
        this.l2 = imageRecognitionTask;
        this.l1 = longRef2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) throws TaskFailureException {
        TaskResult taskResult = (TaskResult) obj;
        TbTaskFlower tbTaskFlower = (TbTaskFlower) aLambdaS255S0300000_32.l2;
        Intrinsics.checkNotNull(taskResult);
        tbTaskFlower.LIZJ(taskResult, (InterfaceC1622870sDy) aLambdaS255S0300000_32.l0, (InterfaceC1622810sDs) CollectionsKt___CollectionsKt.last((List) aLambdaS255S0300000_32.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbsShortTermIndicatorWidget) aLambdaS255S0300000_32.l2).Lg().LIZLLL((View) aLambdaS255S0300000_32.l1);
        ((Function0) aLambdaS255S0300000_32.l0).invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        InteractivityContextInitHelper.LIZ((InteractionInfoResult) ((C941030aUE) obj).data, (InteractivityContext) aLambdaS255S0300000_32.l1, (RoomContext) aLambdaS255S0300000_32.l2, (DataCenter) aLambdaS255S0300000_32.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.play(new ALambdaS255S0300000_32((FrameLayout) aLambdaS255S0300000_32.l0, (FrameLayout) aLambdaS255S0300000_32.l2, (DanmakuSectionProvider) aLambdaS255S0300000_32.l1, (Function0<Unit>) 28));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.play(new ALambdaS255S0300000_32((C1597880rZf) aLambdaS255S0300000_32.l2, (C1597880rZf) aLambdaS255S0300000_32.l0, (InterfaceC1597590rZC) aLambdaS255S0300000_32.l1, (Function0<Unit>) 34));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        InterfaceC1625290sHs it = (InterfaceC1625290sHs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((CardActionScheduler) aLambdaS255S0300000_32.l2).Zk1((C1625820sIj) aLambdaS255S0300000_32.l1, (CardAction) aLambdaS255S0300000_32.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        CollectionItem collectionItem;
        CollectionResponseDataSingle collectionResponseDataSingle;
        C941030aUE c941030aUE = (C941030aUE) obj;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS255S0300000_32.l0;
        MatchShareParam matchShareParam = (MatchShareParam) aLambdaS255S0300000_32.l2;
        if (c941030aUE == null || (collectionResponseDataSingle = (CollectionResponseDataSingle) c941030aUE.data) == null || (collectionItem = collectionResponseDataSingle.getCollectionItem()) == null) {
            collectionItem = new CollectionItem();
        }
        LiveShareHelper.LIZ(fragmentActivity, matchShareParam, collectionItem, (HashMap) aLambdaS255S0300000_32.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        C1623230sEY it = (C1623230sEY) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        NewToolbarButtonConstants toolbarButton = (NewToolbarButtonConstants) aLambdaS255S0300000_32.l2;
        ToolbarComponentCheckInterface service = (ToolbarComponentCheckInterface) aLambdaS255S0300000_32.l1;
        it.getClass();
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        Intrinsics.checkNotNullParameter(service, "service");
        it.LIZIZ.put(toolbarButton.getId(), service);
        Runnable runnableRemove = it.LIZJ.remove(toolbarButton);
        if (runnableRemove != null) {
            runnableRemove.run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        ((AudienceMoreShareGuider) aLambdaS255S0300000_32.l2).LIZLLL.getClass();
        play.setDuration(3 * 1000);
        play.intValues(new int[]{0, 255}, null, new ALambdaS348S0300000_32((AudienceMoreShareGuider) aLambdaS255S0300000_32.l2, (View) aLambdaS255S0300000_32.l1, (View) aLambdaS255S0300000_32.l0, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        ((BizAdMsgPanelViewManager) aLambdaS255S0300000_32.l1).LJII().LIZJ(new ALambdaS306S0300000_32((BizAdMsgPanelViewManager) aLambdaS255S0300000_32.l1, (InterfaceC1597590rZC) aLambdaS255S0300000_32.l0, (BizAdMsgPanelViewManager.BizAdMsgTopView) aLambdaS255S0300000_32.l2, 13), true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        return (Boolean) ((Function1) aLambdaS255S0300000_32.l0).invoke(((Function2) aLambdaS255S0300000_32.l2).invoke(Long.valueOf(((Number) obj).longValue()), Integer.valueOf(((C1649700svF) aLambdaS255S0300000_32.l1).LIZ)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        AbstractC1625090sHY abstractC1625090sHY;
        if (((ICardLifecycle$State) obj) == ICardLifecycle$State.Destroyed) {
            BottomRightCommonCardHandler bottomRightCommonCardHandler = (BottomRightCommonCardHandler) aLambdaS255S0300000_32.l2;
            C0AE9 c0ae9 = (C0AE9) aLambdaS255S0300000_32.l0;
            Pair pair = (Pair) aLambdaS255S0300000_32.l1;
            if (pair != null) {
                abstractC1625090sHY = (AbstractC1625090sHY) pair.getFirst();
            } else {
                abstractC1625090sHY = null;
            }
            bottomRightCommonCardHandler.LJIIJ(c0ae9, abstractC1625090sHY);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.contains("{click_area}")) {
            C1604150rjm c1604150rjm = (C1604150rjm) aLambdaS255S0300000_32.l0;
            ViewGroup viewGroup = (ViewGroup) aLambdaS255S0300000_32.l2;
            BaseEnterUserMessage baseEnterUserMessage = (BaseEnterUserMessage) aLambdaS255S0300000_32.l1;
            View.OnClickListener onClickListener = c1604150rjm.LIZJ;
            if (onClickListener != null) {
                onClickListener.onClick(viewGroup);
            }
            C1604560rkR.LJFF(baseEnterUserMessage);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        C1589080rLT createFastHighlightComp = (C1589080rLT) obj;
        Intrinsics.checkNotNullParameter(createFastHighlightComp, "$this$createFastHighlightComp");
        ALambdaS863S0100000_32 aLambdaS863S0100000_32 = new ALambdaS863S0100000_32((InterfaceC1595330rVY) aLambdaS255S0300000_32.l1, 290);
        createFastHighlightComp.getClass();
        createFastHighlightComp.LJ = aLambdaS863S0100000_32;
        createFastHighlightComp.LJFF = new ALambdaS255S0300000_32((InterfaceC1595330rVY) aLambdaS255S0300000_32.l1, (PSPinWidget) aLambdaS255S0300000_32.l2, (HighlightItem) aLambdaS255S0300000_32.l0, 32);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.together(new ALambdaS505S0200000_32((C1597880rZf) aLambdaS255S0300000_32.l2, (InterfaceC1597590rZC) aLambdaS255S0300000_32.l0, 227));
        quickAnimate.setOnEnd((Function0) aLambdaS255S0300000_32.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        DuxTextView duxTextView = ((C1621570sBs) aLambdaS255S0300000_32.l2).d;
        if (duxTextView != null) {
            LiveCommonPushMessage.Countdown countdown = (LiveCommonPushMessage.Countdown) aLambdaS255S0300000_32.l0;
            String str = ((LiveCommonPushMessage) aLambdaS255S0300000_32.l1).i;
            countdown.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('(');
            sb.append(jLongValue);
            sb.append("s)");
            duxTextView.setText(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, kotlin.jvm.internal.ALambdaS863S0100000_32] */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        InterfaceC1620880sAl it = (InterfaceC1620880sAl) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Disposable disposableRegisterExpBizListener = it.registerExpBizListener((InterfaceC1611180rv7) aLambdaS255S0300000_32.l2, (InterfaceC1620800sAd) aLambdaS255S0300000_32.l1);
        ((Ref.ObjectRef) aLambdaS255S0300000_32.l0).element = new ALambdaS863S0100000_32(disposableRegisterExpBizListener, 53);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        Long l = (Long) obj;
        ((IconServiceImpl) aLambdaS255S0300000_32.l2).s = l;
        long jRoundToLong = MathKt__MathJVMKt.roundToLong(l.longValue() / 1000);
        InterfaceC1627490sLQ interfaceC1627490sLQ = ((IconServiceImpl) aLambdaS255S0300000_32.l2).f6275m;
        if (interfaceC1627490sLQ instanceof InterfaceC1627970sMC) {
            ((InterfaceC1627970sMC) interfaceC1627490sLQ).setLabel((String) ((Function1) aLambdaS255S0300000_32.l1).invoke(Long.valueOf(Math.max(jRoundToLong, 0L))));
        }
        if (C1407505Wc.LIZ.getValue().booleanValue()) {
            int iLJIILJJIL = ((IconServiceImpl) aLambdaS255S0300000_32.l2).a.LJIILJJIL();
            FrameLayout frameLayout = ((IconServiceImpl) aLambdaS255S0300000_32.l2).i;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                frameLayout = null;
            }
            C1627500sLR.LIZ(iLJIILJJIL, frameLayout, jRoundToLong);
        }
        if (l.longValue() == 0) {
            Object obj2 = aLambdaS255S0300000_32.l0;
            if (obj2 != null) {
                ((IconServiceImpl) aLambdaS255S0300000_32.l2).LJII(obj2);
            } else {
                ((IconServiceImpl) aLambdaS255S0300000_32.l2).LIZIZ(true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        InterfaceC1591810rPs roomDataContext;
        IPublicScreenService iPublicScreenService;
        InterfaceC1585630rFu it = (InterfaceC1585630rFu) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RoomContext roomContext = (RoomContext) aLambdaS255S0300000_32.l2;
        DataCenter dataCenter = (DataCenter) aLambdaS255S0300000_32.l1;
        Context context = (Context) aLambdaS255S0300000_32.l0;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(roomContext)) != null && (iPublicScreenService = (IPublicScreenService) ServiceManager.getService(IPublicScreenService.class)) != null) {
            iPublicScreenService.loadPubicScreenPlugins(it, dataCenter, roomDataContext, context);
        }
        IDiggService iDiggService = (IDiggService) ServiceManager.getService(IDiggService.class);
        if (iDiggService != null) {
            iDiggService.loadInPublicScreenContext(it, roomContext, dataCenter);
        }
        IPublicScreenPluginService iPublicScreenPluginService = (IPublicScreenPluginService) ServiceManager.getService(IPublicScreenPluginService.class);
        if (iPublicScreenPluginService != null) {
            iPublicScreenPluginService.loadInPublicScreenContext(it, roomContext, dataCenter);
        }
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        it.OD0(new GamePublicScreenPlugin(dataCenter, roomContext));
        if (new SSettingKey<Boolean>() { // from class: X.0Op9
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            it.OD0(new VideoSharePublicScreenPlugin(dataCenter, roomContext));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        InterfaceC1617040s4Z interfaceC1617040s4Z;
        C1888507Lc model = (C1888507Lc) obj;
        Intrinsics.checkNotNullParameter(model, "model");
        ((ToolbarOperateManager) aLambdaS255S0300000_32.l2).LJFF.add(model);
        C1888507Lc c1888507Lc = (C1888507Lc) aLambdaS255S0300000_32.l0;
        c1888507Lc.LJIIL = false;
        ((ToolbarOperateManager) aLambdaS255S0300000_32.l2).LIZIZ(c1888507Lc);
        if (!((ToolbarOperateManager) aLambdaS255S0300000_32.l2).LJFF((C1888507Lc) aLambdaS255S0300000_32.l0) && (interfaceC1617040s4Z = ((ToolbarOperateManager) aLambdaS255S0300000_32.l2).LIZJ) != null) {
            interfaceC1617040s4Z.cL0(((C1888507Lc) aLambdaS255S0300000_32.l0).LIZ);
        }
        InterfaceC1577450r2i interfaceC1577450r2i = (InterfaceC1577450r2i) aLambdaS255S0300000_32.l1;
        if (interfaceC1577450r2i != null) {
            ((C1577430r2g) interfaceC1577450r2i).LIZ(model);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        C1621210sBI c1621210sBI = (C1621210sBI) aLambdaS255S0300000_32.l1;
        RxUtilKt.LIZIZ(c1621210sBI.LJFF.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(c1621210sBI, 214), 142)), ((SettingNormalModel) aLambdaS255S0300000_32.l2).LJI);
        RxUtilKt.LIZIZ(C1620950sAs.LJIIJJI.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32((C1621210sBI) aLambdaS255S0300000_32.l1, 215), 142)), ((SettingNormalModel) aLambdaS255S0300000_32.l2).LJI);
        RxUtilKt.LIZIZ(((C1621210sBI) aLambdaS255S0300000_32.l1).LJIIIZ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32((InterfaceC1621200sBH) aLambdaS255S0300000_32.l0, 216), 142)), ((SettingNormalModel) aLambdaS255S0300000_32.l2).LJI);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        ((CompositeDisposable) ((Ref.ObjectRef) aLambdaS255S0300000_32.l0).element).clear();
        RxUtilKt.LIZIZ(C1620950sAs.LJII.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32((C1621210sBI) aLambdaS255S0300000_32.l1, (C1620960sAt) aLambdaS255S0300000_32.l2, 75), 143)), (CompositeDisposable) ((Ref.ObjectRef) aLambdaS255S0300000_32.l0).element);
        RxUtilKt.LIZIZ(((C1621210sBI) aLambdaS255S0300000_32.l1).LJFF.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32((C1620960sAt) aLambdaS255S0300000_32.l2, 218), 143)), (CompositeDisposable) ((Ref.ObjectRef) aLambdaS255S0300000_32.l0).element);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        ((CompositeDisposable) ((Ref.ObjectRef) aLambdaS255S0300000_32.l0).element).clear();
        RxUtilKt.LIZIZ(C1620950sAs.LJFF.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32((C1621210sBI) aLambdaS255S0300000_32.l1, (C1620960sAt) aLambdaS255S0300000_32.l2, 77), 143)), (CompositeDisposable) ((Ref.ObjectRef) aLambdaS255S0300000_32.l0).element);
        RxUtilKt.LIZIZ(((C1621210sBI) aLambdaS255S0300000_32.l1).LJFF.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32((C1620960sAt) aLambdaS255S0300000_32.l2, 219), 143)), (CompositeDisposable) ((Ref.ObjectRef) aLambdaS255S0300000_32.l0).element);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS255S0300000_32 r2, java.lang.Object r3) {
        /*
            X.0sG0 r3 = (X.C1624130sG0) r3
            java.lang.String r0 = "$this$margin"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.Object r0 = r2.l0
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L53
            int r0 = r0.intValue()
            int r0 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIJ(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = X.C1625060sHV.LIZ(r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L53
        L29:
            r3.LIZIZ = r1
            java.lang.Object r0 = r2.l1
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L42
            int r0 = r0.intValue()
            int r0 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIJ(r0)
        L39:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.LIZ = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L42:
            java.lang.Object r0 = r2.l2
            X.0sHN r0 = (X.C1624980sHN) r0
            kotlin.Lazy r0 = r0.E
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            goto L39
        L53:
            java.lang.Object r0 = r2.l2
            X.0sHN r0 = (X.C1624980sHN) r0
            kotlin.Lazy r0 = r0.D
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS255S0300000_32.invoke$2(kotlin.jvm.internal.ALambdaS255S0300000_32, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ArrayList arrayList = (ArrayList) ((SettingNormalModel) aLambdaS255S0300000_32.l2).LJ;
            if (!arrayList.contains((C1621210sBI) aLambdaS255S0300000_32.l1)) {
                arrayList.add((C1621210sBI) aLambdaS255S0300000_32.l1);
            }
        } else {
            ((ArrayList) ((SettingNormalModel) aLambdaS255S0300000_32.l2).LJ).remove((C1621210sBI) aLambdaS255S0300000_32.l1);
            if (((Boolean) ((C1621210sBI) aLambdaS255S0300000_32.l1).LJFF.c).booleanValue()) {
                ((C1621210sBI) aLambdaS255S0300000_32.l1).LJ.LIZJ(Boolean.FALSE);
            }
        }
        ((InterfaceC1621200sBH) aLambdaS255S0300000_32.l0).Mz(-1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.setOnStart(new ALambdaS306S0300000_32((View) aLambdaS255S0300000_32.l1, (AudienceMoreShareGuider) aLambdaS255S0300000_32.l2, (View) aLambdaS255S0300000_32.l0, 11));
        quickAnimate.setOnEnd(new ALambdaS306S0300000_32((AudienceMoreShareGuider) aLambdaS255S0300000_32.l2, (View) aLambdaS255S0300000_32.l0, (View) aLambdaS255S0300000_32.l1, 12));
        quickAnimate.play(new ALambdaS255S0300000_32((AudienceMoreShareGuider) aLambdaS255S0300000_32.l2, (View) aLambdaS255S0300000_32.l1, (View) aLambdaS255S0300000_32.l0, 21));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        PublicScreenAreaPageType publicScreenAreaPageType;
        InterfaceC1162204Zt<C1578920r55> state;
        C1578920r55 value;
        Integer num = (Integer) obj;
        Intrinsics.checkNotNull(num);
        boolean z = false;
        if (!OrientationUtils.LJ(num.intValue())) {
            InterfaceC1579360r5n interfaceC1579360r5nLJIIIIZZ = ChatChannelUtils.LJIIIIZZ((RoomContext) aLambdaS255S0300000_32.l1);
            if (interfaceC1579360r5nLJIIIIZZ != null && (state = interfaceC1579360r5nLJIIIIZZ.getState()) != null && (value = state.getValue()) != null) {
                publicScreenAreaPageType = value.LIZ;
            } else {
                publicScreenAreaPageType = null;
            }
            if (publicScreenAreaPageType == PublicScreenAreaPageType.ChatChannel) {
                z = true;
            }
            C1578600r4Z c1578600r4Z = (C1578600r4Z) aLambdaS255S0300000_32.l2;
            DataCenter dataCenter = (DataCenter) aLambdaS255S0300000_32.l0;
            c1578600r4Z.getClass();
            C1578600r4Z.LIZ(dataCenter, z);
        } else {
            C1578600r4Z c1578600r4Z2 = (C1578600r4Z) aLambdaS255S0300000_32.l2;
            DataCenter dataCenter2 = (DataCenter) aLambdaS255S0300000_32.l0;
            c1578600r4Z2.getClass();
            C1578600r4Z.LIZ(dataCenter2, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.setTargets(CollectionsKt__CollectionsJVMKt.listOf((FrameLayout) aLambdaS255S0300000_32.l0));
        play.setDuration(250L);
        DanmakuSectionProvider danmakuSectionProvider = (DanmakuSectionProvider) aLambdaS255S0300000_32.l2;
        play.translationY(new float[]{0.0f, danmakuSectionProvider.LJIIIIZZ}, new ALambdaS916S0100000_32(danmakuSectionProvider, 694));
        play.alpha(new float[]{1.0f, 0.0f}, null);
        play.setOnStart(new ALambdaS557S0200000_32((FrameLayout) aLambdaS255S0300000_32.l0, (DanmakuSectionProvider) aLambdaS255S0300000_32.l2, 44));
        play.setOnEnd(new ALambdaS306S0300000_32((FrameLayout) aLambdaS255S0300000_32.l0, (FrameLayout) aLambdaS255S0300000_32.l2, (DanmakuSectionProvider) aLambdaS255S0300000_32.l1, (Function0<Unit>) 22));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        C1592000rQB lifecycle = (C1592000rQB) obj;
        Intrinsics.checkNotNullParameter(lifecycle, "$this$lifecycle");
        lifecycle.LIZIZ = new ALambdaS306S0300000_32((InterfaceC1595330rVY) aLambdaS255S0300000_32.l1, (PSPinWidget) aLambdaS255S0300000_32.l2, (HighlightItem) aLambdaS255S0300000_32.l0, 23);
        lifecycle.LIZJ = new ALambdaS306S0300000_32((InterfaceC1595330rVY) aLambdaS255S0300000_32.l1, (HighlightItem) aLambdaS255S0300000_32.l0, (PSPinWidget) aLambdaS255S0300000_32.l2, 24);
        lifecycle.LIZLLL = new ALambdaS306S0300000_32((InterfaceC1595330rVY) aLambdaS255S0300000_32.l1, (PSPinWidget) aLambdaS255S0300000_32.l2, (HighlightItem) aLambdaS255S0300000_32.l0, 25);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.setTargets(CollectionsKt__CollectionsJVMKt.listOf((C1597880rZf) aLambdaS255S0300000_32.l2));
        play.translationX(new float[]{((InterfaceC1597590rZC) aLambdaS255S0300000_32.l0).getRoot().getMeasuredWidth(), 0.0f}, null);
        play.setDuration(500L);
        play.setInterpolator(new AccelerateInterpolator());
        play.setOnEnd((Function0) aLambdaS255S0300000_32.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        Bitmap bitmap = (Bitmap) ((AbstractC1597450rYy) obj).LIZIZ();
        if (bitmap == null) {
            ((Function1) aLambdaS255S0300000_32.l0).invoke(null);
        } else {
            ((Function1) aLambdaS255S0300000_32.l0).invoke(CollectionsKt__CollectionsJVMKt.listOf(new C1GEZ("{default_image}", 1, ((C1605760rmN) aLambdaS255S0300000_32.l1).LIZIZ().LIZ, ((C1605760rmN) aLambdaS255S0300000_32.l1).LIZIZ().LIZIZ, null, null, 0, bitmap, ReportExperiment.MASK_REPORT)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        C1625820sIj execute = (C1625820sIj) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        C1625910sIs c1625910sIs = C1625910sIs.LIZIZ;
        execute.getClass();
        Intrinsics.checkNotNullParameter(c1625910sIs, "<set-?>");
        execute.LIZ = c1625910sIs;
        ScheduleParams.Enqueue enqueue = ScheduleParams.Enqueue.Immediately;
        Intrinsics.checkNotNullParameter(enqueue, "<set-?>");
        execute.LIZIZ = enqueue;
        execute.LIZJ = ((C1623620sFB) aLambdaS255S0300000_32.l2).LIZ;
        execute.LJFF = ((C1625580sIL) ((InterfaceC1625660sIT) aLambdaS255S0300000_32.l0)).LIZ;
        execute.LIZLLL = new C1625220sHl(((C1625800sIh) aLambdaS255S0300000_32.l1).LIZIZ.b.toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        AbstractC1622940sE5 abstractC1622940sE5 = (AbstractC1622940sE5) obj;
        CheckShowTask checkShowTask = (CheckShowTask) aLambdaS255S0300000_32.l2;
        InterfaceC1622790sDq interfaceC1622790sDq = (InterfaceC1622790sDq) aLambdaS255S0300000_32.l0;
        Intrinsics.checkNotNull(abstractC1622940sE5);
        InterfaceC1622870sDy interfaceC1622870sDy = (InterfaceC1622870sDy) aLambdaS255S0300000_32.l1;
        checkShowTask.getClass();
        if (interfaceC1622790sDq.getIdentity() == InterceptType.BizCheck) {
            checkShowTask.LJIIIIZZ = abstractC1622940sE5.LIZ;
        }
        if (abstractC1622940sE5.LIZ) {
            int i = checkShowTask.LJII + 1;
            checkShowTask.LJII = i;
            int i2 = checkShowTask.LJI;
            if (i > i2) {
                checkShowTask.LIZIZ("重复执行拦截逻辑次数太多，避免栈溢出，中断展示", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("maxInterceptCounts", Integer.valueOf(i2))), null);
            } else {
                AbstractC1622700sDh.LJII("业务条件满足，继续展示", null);
                checkShowTask.LJFF(interfaceC1622870sDy);
            }
        } else if (abstractC1622940sE5 instanceof C1622920sE3) {
            C1622920sE3 c1622920sE3 = (C1622920sE3) abstractC1622940sE5;
            checkShowTask.LIZIZ("业务条件不满足，中断展示", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("biz_msg", String.valueOf(c1622920sE3.LIZIZ))), c1622920sE3.LIZJ);
        } else {
            checkShowTask.LIZIZ("业务条件不满足，中断展示", null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        Integer num;
        Integer numValueOf;
        int i;
        InterfaceC1591810rPs roomDataContext;
        C1624130sG0 margin = (C1624130sG0) obj;
        Intrinsics.checkNotNullParameter(margin, "$this$margin");
        BottomRightCommonCard bottomRightCommonCard = (BottomRightCommonCard) aLambdaS255S0300000_32.l2;
        bottomRightCommonCard.getClass();
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        int iIntValue = 0;
        if (iRoomContextService == null || (roomDataContext = iRoomContextService.getRoomDataContext(bottomRightCommonCard.n, 0L)) == null || !roomDataContext.jb() || !Intrinsics.areEqual(bottomRightCommonCard.LJJJJI(), Boolean.FALSE)) {
            iIntValue = ((Number) ((BottomRightCommonCard) aLambdaS255S0300000_32.l2).B.getValue()).intValue();
        }
        Integer numValueOf2 = null;
        if (!C06XN.LIZ.getValue().LIZ() ? (num = (Integer) aLambdaS255S0300000_32.l0) != null : (num = (Integer) aLambdaS255S0300000_32.l1) != null) {
            numValueOf = Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(num.intValue()));
        } else {
            numValueOf = null;
        }
        if (PadConfigUtils.LIZ()) {
            i = ((BottomRightCommonCard) aLambdaS255S0300000_32.l2).r;
        } else {
            i = ((BottomRightCommonCard) aLambdaS255S0300000_32.l2).s;
        }
        if (C1625060sHV.LIZ((Integer) aLambdaS255S0300000_32.l1)) {
            numValueOf = Integer.valueOf(iIntValue);
        }
        margin.LIZIZ = numValueOf;
        if (C1625060sHV.LIZ((Integer) aLambdaS255S0300000_32.l0)) {
            numValueOf2 = Integer.valueOf(i);
        } else {
            Integer num2 = (Integer) aLambdaS255S0300000_32.l0;
            if (num2 != null) {
                numValueOf2 = Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(num2.intValue()));
            }
        }
        margin.LIZJ = numValueOf2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        final C1623230sEY it = (C1623230sEY) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final C1888507Lc model = (C1888507Lc) aLambdaS255S0300000_32.l1;
        final Function0<Unit> loadButton = (Function0) aLambdaS255S0300000_32.l0;
        final Function1<? super String, Unit> stopLoadCallback = (Function1) aLambdaS255S0300000_32.l2;
        it.getClass();
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(loadButton, "loadButton");
        Intrinsics.checkNotNullParameter(stopLoadCallback, "stopLoadCallback");
        if (LiveConfigSettingKeysCollection$LIVE_TOOLBAR_CHECK_REMOVE_SAME_SLOT_OPEN.INSTANCE.getValue().booleanValue()) {
            Set<NewToolbarButtonConstants> setKeySet = it.LIZJ.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            Iterator<T> it2 = setKeySet.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                NewToolbarButtonConstants newToolbarButtonConstants = (NewToolbarButtonConstants) it2.next();
                if (newToolbarButtonConstants.LIZIZ == model.LJFF) {
                    it.LIZJ.remove(newToolbarButtonConstants);
                    break;
                }
            }
        }
        if ((!model.LJIIJJI.LIZIZ || LiveInfraSettingKeys.LIVE_TOOLBAR_FIX_DOUBLE_CHECK_DELAY.getValue().booleanValue()) && it.LIZ.contains(Integer.valueOf(model.LIZ)) && it.LIZIZ.get(model.LIZ) == null) {
            Set<NewToolbarButtonConstants> setKeySet2 = it.LIZJ.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
            Iterator<T> it3 = setKeySet2.iterator();
            while (it3.hasNext()) {
                if (((NewToolbarButtonConstants) it3.next()).LIZIZ == model.LJFF) {
                    ALogger.e(it.LIZLLL, "delayList same groupId is error");
                }
            }
            NewToolbarButtonConstants newToolbarButtonConstantsLIZ = C18536077r.LIZ(model.LIZ);
            if (newToolbarButtonConstantsLIZ != null) {
                it.LIZJ.put(newToolbarButtonConstantsLIZ, new Runnable() { // from class: X.0sEe
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        it.LIZ(model, loadButton, stopLoadCallback);
                    }
                });
                String str = it.LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("put ");
                sb.append(newToolbarButtonConstantsLIZ.LIZJ);
                sb.append(" to delay list");
                ALogger.i(str, StringBuilderCache.release(sb));
            } else {
                String str2 = it.LIZLLL;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(model.LIZ);
                sb2.append(" doubleCheck mapping constants error");
                ALogger.e(str2, StringBuilderCache.release(sb2));
            }
        } else {
            it.LIZ(model, loadButton, stopLoadCallback);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        IScrollPageNameInfo iScrollPageNameInfo;
        InterfaceC21118017dn mutateExternal = (InterfaceC21118017dn) obj;
        Intrinsics.checkNotNullParameter(mutateExternal, "$this$mutateExternal");
        if (((ScrollGuideStatus) aLambdaS255S0300000_32.l1) == ScrollGuideStatus.SHOW && (iScrollPageNameInfo = (IScrollPageNameInfo) aLambdaS255S0300000_32.l0) != null) {
            GiftTopicDataStore giftTopicDataStore = (GiftTopicDataStore) aLambdaS255S0300000_32.l2;
            long j = giftTopicDataStore.y;
            String name = iScrollPageNameInfo.getName();
            C1148580fsz c1148580fsz = new C1148580fsz();
            C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
            c1148680ft9.LIZ("tab_name", giftTopicDataStore.f.A1((int) j));
            c1148680ft9.LIZ("sub_tab_name", name);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
            new C20924216nd(c1611370rvQYP0);
            ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_discover_tab_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        GiftTopicDataStore giftTopicDataStore2 = (GiftTopicDataStore) aLambdaS255S0300000_32.l2;
        ReadOnlyProperty readOnlyProperty = giftTopicDataStore2.f6484t;
        KProperty<?>[] kPropertyArr = GiftTopicDataStore.z;
        mutateExternal.LIZ((InterfaceC21118217dp) readOnlyProperty.getValue(giftTopicDataStore2, kPropertyArr[9]), (IScrollPageNameInfo) aLambdaS255S0300000_32.l0);
        GiftTopicDataStore giftTopicDataStore3 = (GiftTopicDataStore) aLambdaS255S0300000_32.l2;
        mutateExternal.LIZ((InterfaceC21118217dp) giftTopicDataStore3.s.getValue(giftTopicDataStore3, kPropertyArr[8]), (ScrollGuideStatus) aLambdaS255S0300000_32.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        ViewGroup viewGroup;
        InterfaceC1621950sCU it = (InterfaceC1621950sCU) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View viewLIZLLL = it.LIZLLL((AbstractC1622330sD6) aLambdaS255S0300000_32.l1);
        if (viewLIZLLL != null && (viewLIZLLL instanceof ViewGroup) && (viewGroup = (ViewGroup) viewLIZLLL) != null) {
            PreloadContentPlugin preloadContentPlugin = (PreloadContentPlugin) aLambdaS255S0300000_32.l2;
            C1888507Lc c1888507Lc = (C1888507Lc) aLambdaS255S0300000_32.l0;
            preloadContentPlugin.LIZIZ = viewGroup;
            View viewLIZ = ToolbarQuickLoader.LIZ(viewGroup, c1888507Lc);
            if (viewLIZ != null) {
                InterfaceC1621890sCO.LIZ.getClass();
                InterfaceC1621890sCO interfaceC1621890sCOLIZ = C1621880sCN.LIZ();
                if (interfaceC1621890sCOLIZ != null) {
                    String strLIZIZ = c1888507Lc.LIZIZ();
                    strLIZIZ.toString();
                    Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("comp", strLIZIZ));
                    SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                    simpleAlogArgsBuilder.LIZJ("不等业务二次确认结果返回，先预加载toolbar view");
                    if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                        for (Map.Entry entry : mapMapOf.entrySet()) {
                            simpleAlogArgsBuilder.LIZ(String.valueOf(entry.getValue()), (String) entry.getKey());
                        }
                    }
                    interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
                    C1622230sCw c1622230sCw = new C1622230sCw("不等业务二次确认结果返回，先预加载toolbar view");
                    if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                        for (Map.Entry entry2 : mapMapOf.entrySet()) {
                            c1622230sCw.LIZ(String.valueOf(entry2.getValue()), (String) entry2.getKey());
                        }
                    }
                    interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(c1622230sCw));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new View.OnClickListener() { // from class: X.04kA
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1225904kA.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1225904kA viewOnClickListenerC1225904kA, View view) {
                        String simpleName;
                        viewOnClickListenerC1225904kA.getClass();
                        ToastUtil.centerToast("资源加载中,请稍后点击~");
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1225904kA.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.arc.plu.biz.PreloadContentPlugin$preloadView$1$2$2", "com_bytedance_android_livesdk_arch_plugin_biz_PreloadContentPlugin$preloadView$1$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS255S0300000_32 aLambdaS255S0300000_32, Object obj) {
        boolean z;
        Integer numValueOf;
        ToolbarMatchInterface toolbarMatchInterface;
        Integer numValueOf2;
        Integer numValueOf3;
        String strLIZIZ;
        BehaviorPlugin it = (BehaviorPlugin) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BehaviorPluginHandler behaviorPluginHandler = (BehaviorPluginHandler) aLambdaS255S0300000_32.l2;
        AbstractC1622490sDM abstractC1622490sDM = (AbstractC1622490sDM) aLambdaS255S0300000_32.l0;
        AbstractC1622330sD6 abstractC1622330sD6 = (AbstractC1622330sD6) aLambdaS255S0300000_32.l1;
        behaviorPluginHandler.getClass();
        C1622070sCg c1622070sCg = (C1622070sCg) abstractC1622330sD6;
        AbstractC1621970sCW abstractC1621970sCWLJIILL = c1622070sCg.LJIILL();
        boolean zAreEqual = Intrinsics.areEqual(abstractC1621970sCWLJIILL, C1621980sCX.LIZJ);
        ToolbarMatchInterface toolbarMatchInterface2 = c1622070sCg.LJI;
        if (toolbarMatchInterface2 != null && toolbarMatchInterface2.LJFF()) {
            z = true;
        } else {
            z = false;
        }
        if (it.LIZIZ == null && (numValueOf3 = Integer.valueOf(c1622070sCg.LJI.getComponentId())) != null) {
            numValueOf3.intValue();
            C078W c078w = behaviorPluginHandler.LJI(abstractC1621970sCWLJIILL).get(numValueOf3.intValue());
            if (c078w != null) {
                it.LIZIZ = c078w;
                InterfaceC1621890sCO.LIZ.getClass();
                InterfaceC1621890sCO interfaceC1621890sCOLIZ = C1621880sCN.LIZ();
                Pair[] pairArr = new Pair[3];
                ToolbarMatchInterface toolbarMatchInterface3 = c1622070sCg.LJI;
                if (toolbarMatchInterface3 != null) {
                    strLIZIZ = toolbarMatchInterface3.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                pairArr[0] = TuplesKt.to("comp", strLIZIZ);
                pairArr[1] = TuplesKt.to("container", abstractC1621970sCWLJIILL.LIZ);
                pairArr[2] = TuplesKt.to("behavior", c078w.toString());
                Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                if (interfaceC1621890sCOLIZ != null) {
                    SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                    simpleAlogArgsBuilder.LIZJ("bindExitBehavior");
                    if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                        for (Map.Entry entry : mapMapOf.entrySet()) {
                            simpleAlogArgsBuilder.LIZ(String.valueOf(entry.getValue()), (String) entry.getKey());
                        }
                    }
                    interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
                    C1622230sCw c1622230sCw = new C1622230sCw("bindExitBehavior");
                    if (mapMapOf != null && (true ^ mapMapOf.isEmpty())) {
                        for (Map.Entry entry2 : mapMapOf.entrySet()) {
                            c1622230sCw.LIZ(String.valueOf(entry2.getValue()), (String) entry2.getKey());
                        }
                    }
                    interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(c1622230sCw));
                }
            }
        }
        if (abstractC1622490sDM instanceof C1622630sDa) {
            C078W c078wLIZIZ = it.LIZIZ(zAreEqual, z, c1622070sCg);
            if (c078wLIZIZ != null && (toolbarMatchInterface = c1622070sCg.LJI) != null && (numValueOf2 = Integer.valueOf(toolbarMatchInterface.getComponentId())) != null) {
                behaviorPluginHandler.LJI(abstractC1621970sCWLJIILL).put(numValueOf2.intValue(), c078wLIZIZ);
            }
        } else if (abstractC1622490sDM instanceof C1622640sDb) {
            it.LIZLLL(zAreEqual, z, c1622070sCg);
            ToolbarMatchInterface toolbarMatchInterface4 = c1622070sCg.LJI;
            if (toolbarMatchInterface4 != null && (numValueOf = Integer.valueOf(toolbarMatchInterface4.getComponentId())) != null) {
                behaviorPluginHandler.LJI(abstractC1621970sCWLJIILL).remove(numValueOf.intValue());
            }
        } else if (abstractC1622490sDM instanceof C1622650sDc) {
            it.LJ(zAreEqual, c1622070sCg);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02f5  */
    /* JADX WARN: Type inference failed for: r10v7, types: [X.0sGw, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.0sGu, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$31(kotlin.jvm.internal.ALambdaS255S0300000_32 r32, java.lang.Object r33) {
        /*
            Method dump skipped, instructions count: 1092
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS255S0300000_32.invoke$31(kotlin.jvm.internal.ALambdaS255S0300000_32, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS255S0300000_32(C1888507Lc c1888507Lc, C1888507Lc c1888507Lc2, Function0<Unit> function0, Function1<? super String, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = c1888507Lc;
        this.l0 = c1888507Lc2;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS255S0300000_32(BizAdMsgPanelViewManager bizAdMsgPanelViewManager, InterfaceC1597590rZC interfaceC1597590rZC, BizAdMsgPanelViewManager.BizAdMsgTopView bizAdMsgTopView, int i) {
        super(1);
        this.$t = i;
        this.l1 = bizAdMsgPanelViewManager;
        this.l0 = interfaceC1597590rZC;
        this.l2 = bizAdMsgTopView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS255S0300000_32(ScrollGuideStatus scrollGuideStatus, IScrollPageNameInfo iScrollPageNameInfo, GiftTopicDataStore giftTopicDataStore, int i) {
        super(1);
        this.$t = i;
        this.l1 = scrollGuideStatus;
        this.l0 = iScrollPageNameInfo;
        this.l2 = giftTopicDataStore;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS255S0300000_32(Ref.ObjectRef objectRef, Ref.ObjectRef<CompositeDisposable> objectRef2, C1621210sBI c1621210sBI, C1620960sAt c1620960sAt) {
        super(1);
        this.$t = c1620960sAt;
        this.l0 = objectRef;
        this.l1 = objectRef2;
        this.l2 = c1621210sBI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS255S0300000_32(C1623620sFB c1623620sFB, InterfaceC1625660sIT interfaceC1625660sIT, C1625800sIh c1625800sIh, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1623620sFB;
        this.l0 = interfaceC1625660sIT;
        this.l1 = c1625800sIh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS255S0300000_32(C1621570sBs c1621570sBs, LiveCommonPushMessage.Countdown countdown, LiveCommonPushMessage liveCommonPushMessage, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1621570sBs;
        this.l0 = countdown;
        this.l1 = liveCommonPushMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS255S0300000_32(C1597880rZf c1597880rZf, C1597880rZf c1597880rZf2, InterfaceC1597590rZC interfaceC1597590rZC, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = c1597880rZf;
        this.l0 = c1597880rZf2;
        this.l1 = interfaceC1597590rZC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS255S0300000_32(ToolbarOperateManager toolbarOperateManager, C1888507Lc c1888507Lc, InterfaceC1577450r2i interfaceC1577450r2i, int i) {
        super(1);
        this.$t = i;
        this.l2 = toolbarOperateManager;
        this.l0 = c1888507Lc;
        this.l1 = interfaceC1577450r2i;
    }
}
