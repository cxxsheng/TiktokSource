package kotlin.jvm.internal;

import X.AbstractC1625090sHY;
import X.C06EP;
import X.C06EX;
import X.C06NX;
import X.C078V;
import X.C07CR;
import X.C07HW;
import X.C07YC;
import X.C07YP;
import X.C1486650ogG;
import X.C1563105xS;
import X.C1566805y3;
import X.C1621630sBy;
import X.C1624910sHG;
import X.C1624930sHI;
import X.C1627510sLS;
import X.C1633606Lb;
import X.C1756906nc;
import X.C1806106vY;
import X.C183P;
import X.C18561078q;
import X.C18562078r;
import X.C1881607Il;
import X.C1888507Lc;
import X.C1888707Le;
import X.C1936007bP;
import X.C1936707bW;
import X.C1954007eJ;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1721506hu;
import X.InterfaceC1725406iX;
import X.InterfaceC18563078s;
import X.InterfaceC1879207Hn;
import X.InterfaceC1935507bK;
import X.InterfaceC1936107bQ;
import X.InterfaceC308780Bwn;
import Y.AConsumerS91S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.base.model.PanelWidget;
import com.bytedance.android.live.base.model.morepanel.AreaPattern;
import com.bytedance.android.live.base.model.morepanel.ColumnElement;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.BubblePosition;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.room.api.draggablecomponent.IDraggableComponentService;
import com.bytedance.android.live.room.api.experience.service.ILiveExpOptService;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.VSDataContext;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.ReplayCommentPresenter;
import com.bytedance.android.livesdk.chatroom.roommanage.LiveRoomManageAppLogger;
import com.bytedance.android.livesdk.chatroom.tetris.portrait.PortraitRightBottomBannerTetris;
import com.bytedance.android.livesdk.chatroom.ui.LiveProfileManageViewPager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelDynamicControllerViewModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.ui.PanelComposer;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.core.element.ElementType;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ogc.OgcVSWebActivityBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.chatroom.viewmodule.welfare.right.WelfareProjectBottomRightCardWidget;
import com.bytedance.android.livesdk.chatroom.vs_inject_api.model.SendReplayTextEvent;
import com.bytedance.android.livesdk.chatroom.widget.unionlive.UnionGuestBottomNoticeDialog;
import com.bytedance.android.livesdk.dislike.action.OptionAction;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService;
import com.bytedance.android.livesdk.interactivity.api.IRoomChannelService;
import com.bytedance.android.livesdk.interactivity.comment.mention.MentionListSearchingView;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.room.placeholder.widget.RightCardPlaceHolder;
import com.bytedance.android.livesdk.room.placeholder.widget.TopRightRow4thPlaceHolder;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.strategy.DynamicStrategyRoomObserver;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene;
import com.bytedance.android.livesdk.widget.VisibilityFrameLayout;
import com.bytedance.android.livesdk.widget.roundcorner.RoundCornerLinearlayout;
import com.bytedance.android.livesdk.widgetdescriptor.delegate.Portrait2ndDelegate;
import com.bytedance.android.livesdk.widgetdescriptor.template.utils.TemplateDataOperator;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.model.broadcast.CommonBubble;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessInject;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.double_column.ui.DoubleColumnContainer;
import com.ss.android.ugc.aweme.story.shootvideo.edit.title.EditAtLoadingView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class ALambdaS528S0200000_3 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS528S0200000_3(InterfaceC1721506hu interfaceC1721506hu, RightCardPlaceHolder rightCardPlaceHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1721506hu;
        this.l1 = rightCardPlaceHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS528S0200000_3(Context context, AbsAudienceToolbarButtonMoreDialog absAudienceToolbarButtonMoreDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = absAudienceToolbarButtonMoreDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS528S0200000_3(Context context, MentionListSearchingView mentionListSearchingView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = mentionListSearchingView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS528S0200000_3(Context context, DoubleColumnContainer doubleColumnContainer, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = doubleColumnContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS528S0200000_3(Context context, EditAtLoadingView editAtLoadingView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = editAtLoadingView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS528S0200000_3(View view, TextView textView, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS528S0200000_3(User user, LiveProfileManageViewPager.ProfileManageViewAdapter profileManageViewAdapter, int i) {
        super(0);
        this.$t = i;
        this.l1 = user;
        this.l0 = profileManageViewAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS528S0200000_3(HSImageView hSImageView, Ref.IntRef intRef, int i) {
        super(0);
        this.$t = i;
        this.l1 = hSImageView;
        this.l0 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS528S0200000_3(ExtendedToolbarButton extendedToolbarButton, C078V c078v, int i) {
        super(0);
        this.$t = i;
        this.l0 = extendedToolbarButton;
        this.l1 = c078v;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS528S0200000_3(OgcVSWebActivityBehavior ogcVSWebActivityBehavior, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = ogcVSWebActivityBehavior;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS528S0200000_3(IconBubbleCommand iconBubbleCommand, View view, int i) {
        super(0);
        this.$t = i;
        this.l0 = iconBubbleCommand;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS528S0200000_3(OptionAction optionAction, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = optionAction;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS528S0200000_3(IDynamicStrategyService iDynamicStrategyService, DataCenter dataCenter, int i) {
        super(0);
        this.$t = i;
        this.l1 = iDynamicStrategyService;
        this.l0 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS528S0200000_3(IPaidScope iPaidScope, PaidRoomScene paidRoomScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = iPaidScope;
        this.l1 = paidRoomScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS528S0200000_3(Room room, TemplateDataOperator templateDataOperator, int i) {
        super(0);
        this.$t = i;
        this.l0 = room;
        this.l1 = templateDataOperator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS528S0200000_3(DataCenter dataCenter, InterfaceC1936107bQ interfaceC1936107bQ, int i) {
        super(0);
        this.$t = i;
        this.l0 = dataCenter;
        this.l1 = interfaceC1936107bQ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS528S0200000_3(DataCenter dataCenter, RoomContext roomContext, int i) {
        super(0);
        this.$t = i;
        this.l0 = dataCenter;
        this.l1 = roomContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS528S0200000_3(DataCenter dataCenter, CommonRoomContext commonRoomContext, int i) {
        super(0);
        this.$t = i;
        this.l0 = dataCenter;
        this.l1 = commonRoomContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS528S0200000_3(List list, List<CommonBubble> list2, RecyclerView.ViewHolder viewHolder) {
        super(0);
        this.$t = viewHolder;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS528S0200000_3(List list, List<ToolbarComponentData> list2, ArrayList<C1888507Lc> arrayList) {
        super(0);
        this.$t = arrayList;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS528S0200000_3(Ref.ObjectRef objectRef, Ref.ObjectRef<HSImageView> objectRef2, C1936707bW c1936707bW) {
        super(0);
        this.$t = c1936707bW;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS528S0200000_3(Ref.ObjectRef objectRef, Ref.ObjectRef<Disposable> objectRef2, Ref.ObjectRef<Dialog> objectRef3) {
        super(0);
        this.$t = objectRef3;
        this.l1 = objectRef;
        this.l0 = objectRef2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        ((ReplayCommentPresenter) aLambdaS528S0200000_3.l1).LJII((SendReplayTextEvent) aLambdaS528S0200000_3.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        ((OgcVSWebActivityBehavior) aLambdaS528S0200000_3.l1).onClick((View) aLambdaS528S0200000_3.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        OptionAction optionAction = (OptionAction) aLambdaS528S0200000_3.l1;
        if (optionAction != null) {
            optionAction.LIZIZ((View) aLambdaS528S0200000_3.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        return View.inflate((Context) aLambdaS528S0200000_3.l0, R.layout.__res_0x7f0d3c5e, (MentionListSearchingView) aLambdaS528S0200000_3.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        return new C1633606Lb((Room) aLambdaS528S0200000_3.l0, ((TemplateDataOperator) aLambdaS528S0200000_3.l1).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        return new C1633606Lb((Room) aLambdaS528S0200000_3.l0, ((TemplateDataOperator) aLambdaS528S0200000_3.l1).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        return View.inflate((Context) aLambdaS528S0200000_3.l0, R.layout.__res_0x7f0d1f5e, (EditAtLoadingView) aLambdaS528S0200000_3.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        return ((IDynamicStrategyService) aLambdaS528S0200000_3.l1).createLiveRoomStrategyContext((DataCenter) aLambdaS528S0200000_3.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        IMsgWindowService iMsgWindowService = (IMsgWindowService) ServiceManager.getService(IMsgWindowService.class);
        if (iMsgWindowService != null) {
            return iMsgWindowService.initCardContext((DataCenter) aLambdaS528S0200000_3.l0, (RoomContext) aLambdaS528S0200000_3.l1);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        IDraggableComponentService iDraggableComponentService = (IDraggableComponentService) ServiceManager.getService(IDraggableComponentService.class);
        if (iDraggableComponentService != null) {
            return iDraggableComponentService.initContext((DataCenter) aLambdaS528S0200000_3.l0, (RoomContext) aLambdaS528S0200000_3.l1);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        IScreenRotateService iScreenRotateService = (IScreenRotateService) ServiceManager.getService(IScreenRotateService.class);
        if (iScreenRotateService != null) {
            return iScreenRotateService.initRotateContext((DataCenter) aLambdaS528S0200000_3.l0, (RoomContext) aLambdaS528S0200000_3.l1);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        ILiveExpOptService iLiveExpOptService = (ILiveExpOptService) ServiceManager.getService(ILiveExpOptService.class);
        if (iLiveExpOptService != null) {
            return iLiveExpOptService.initRoomExpContext((DataCenter) aLambdaS528S0200000_3.l0, (RoomContext) aLambdaS528S0200000_3.l1);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        HSImageView hSImageView = (HSImageView) aLambdaS528S0200000_3.l1;
        if (hSImageView != null) {
            hSImageView.setActualImageResource(((Ref.IntRef) aLambdaS528S0200000_3.l0).element);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        return Boolean.valueOf(C1806106vY.LIZ.LIZLLL((ExtendedToolbarButton) aLambdaS528S0200000_3.l0, (C078V) aLambdaS528S0200000_3.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(((UnionGuestBottomNoticeDialog) aLambdaS528S0200000_3.l1).getMContext(), (String) ((Map.Entry) aLambdaS528S0200000_3.l0).getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        return ((IRoomChannelService) ServiceManager.LJIIJ(IRoomChannelService.class)).createChatChannelLinkServiceManager((RoomContext) aLambdaS528S0200000_3.l1, (Context) aLambdaS528S0200000_3.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        IMsgWindowService iMsgWindowService = (IMsgWindowService) ServiceManager.getService(IMsgWindowService.class);
        if (iMsgWindowService != null) {
            return iMsgWindowService.initCardContext((DataCenter) aLambdaS528S0200000_3.l0, (CommonRoomContext) aLambdaS528S0200000_3.l1);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        FragmentActivity activityContext = ((IPaidScope) aLambdaS528S0200000_3.l0).getPaidScopeDataProvider().getActivityContext();
        final PaidRoomScene paidRoomScene = (PaidRoomScene) aLambdaS528S0200000_3.l1;
        return new GestureDetector(activityContext, new GestureDetector.SimpleOnGestureListener() { // from class: X.07Uf
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return paidRoomScene.LJJLIIIIJ(e);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        Context context = (Context) aLambdaS528S0200000_3.l0;
        final DoubleColumnContainer doubleColumnContainer = (DoubleColumnContainer) aLambdaS528S0200000_3.l1;
        return new ScaleGestureDetector(context, new ScaleGestureDetector.OnScaleGestureListener() { // from class: X.06Zg
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScaleBegin(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final void onScaleEnd(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScale(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                Function1<? super Float, Boolean> function1 = doubleColumnContainer.a;
                if (function1 != null) {
                    return function1.invoke(Float.valueOf(detector.getScaleFactor())).booleanValue();
                }
                return false;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        ((View) aLambdaS528S0200000_3.l1).setAlpha(0.0f);
        ((View) aLambdaS528S0200000_3.l0).setAlpha(1.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        List<CommonBubble> list = (List) aLambdaS528S0200000_3.l1;
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) aLambdaS528S0200000_3.l0;
        for (CommonBubble commonBubble : list) {
            Context context = viewHolder.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            View itemView = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            C1954007eJ.LJ(context, itemView, commonBubble, "create_page", BubblePosition.Top);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        List<CommonBubble> list = (List) aLambdaS528S0200000_3.l1;
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) aLambdaS528S0200000_3.l0;
        for (CommonBubble commonBubble : list) {
            Context context = viewHolder.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            View itemView = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            C1954007eJ.LJ(context, itemView, commonBubble, "create_page", BubblePosition.Top);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        DynamicStrategyRoomObserver dynamicStrategyRoomObserver = new DynamicStrategyRoomObserver(DataCenterExtensionsKt.room((DataCenter) aLambdaS528S0200000_3.l0).getId(), ((RoomContext) aLambdaS528S0200000_3.l1).Cl1().getValue());
        dynamicStrategyRoomObserver.Yk1();
        return dynamicStrategyRoomObserver;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        DataCenter dataCenter;
        AbstractC1625090sHY abstractC1625090sHY = ((PortraitRightBottomBannerTetris) aLambdaS528S0200000_3.l1).f6333J;
        if (abstractC1625090sHY != null) {
            abstractC1625090sHY.show();
        }
        PortraitRightBottomBannerTetris portraitRightBottomBannerTetris = (PortraitRightBottomBannerTetris) aLambdaS528S0200000_3.l1;
        portraitRightBottomBannerTetris.E = portraitRightBottomBannerTetris.LJJIL((VisibilityFrameLayout) aLambdaS528S0200000_3.l0, WelfareProjectBottomRightCardWidget.class, false, false, null);
        if (!C07YC.LIZJ() && (dataCenter = ((PortraitRightBottomBannerTetris) aLambdaS528S0200000_3.l1).A) != null) {
            dataCenter.lambda$put$1("data_live_welfare_component_show", Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS528S0200000_3.l1).element;
        if (disposable != null) {
            disposable.dispose();
        }
        ((Ref.ObjectRef) aLambdaS528S0200000_3.l1).element = null;
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aLambdaS528S0200000_3.l0).element;
        if (dialog != null) {
            dialog.dismiss();
        }
        ((Ref.ObjectRef) aLambdaS528S0200000_3.l0).element = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        int iLJ = C1621630sBy.LJ(R.color.__res_0x7f061e87);
        final PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(iLJ, PorterDuff.Mode.SRC_ATOP);
        final View view = (View) aLambdaS528S0200000_3.l0;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.07C3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view2 = view;
                    if (view2 instanceof ImageView) {
                        Drawable drawable = ((ImageView) view2).getDrawable();
                        if (drawable != null) {
                            drawable.setColorFilter(porterDuffColorFilter);
                            return;
                        }
                        return;
                    }
                    Drawable background = view2.getBackground();
                    if (background == null) {
                        return;
                    }
                    background.setColorFilter(porterDuffColorFilter);
                }
            });
        }
        TextView textView = (TextView) aLambdaS528S0200000_3.l1;
        if (textView != null) {
            textView.setTextColor(iLJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        List<ToolbarComponentData> list = (List) aLambdaS528S0200000_3.l1;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (ToolbarComponentData toolbarComponentData : list) {
                Intrinsics.checkNotNullParameter(toolbarComponentData, "<this>");
                arrayList.add(C1888707Le.LIZ(toolbarComponentData));
            }
            ((ArrayList) aLambdaS528S0200000_3.l0).addAll(arrayList);
        }
        return (ArrayList) aLambdaS528S0200000_3.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        List<IToolbarComponentData> list = (List) aLambdaS528S0200000_3.l1;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (IToolbarComponentData iToolbarComponentData : list) {
                Intrinsics.checkNotNullParameter(iToolbarComponentData, "<this>");
                arrayList.add(C1888707Le.LIZ(iToolbarComponentData));
            }
            ((ArrayList) aLambdaS528S0200000_3.l0).addAll(arrayList);
        }
        return (ArrayList) aLambdaS528S0200000_3.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        String str;
        Map<String, String> map = ((IconBubbleCommand) aLambdaS528S0200000_3.l0).LJIIIIZZ;
        if (map != null) {
            str = map.get(PushMessageHelper.MESSAGE_TYPE);
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "room_grouppk")) {
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).clickLinkRoomFightIcon(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("request_page", "bubble")));
        } else {
            ((View) aLambdaS528S0200000_3.l1).performClick();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        DataCenter dataCenter;
        int bottom;
        MiddlewareBaseLayerContext middlewareBaseLayerContext = (MiddlewareBaseLayerContext) ((Portrait2ndDelegate) aLambdaS528S0200000_3.l1).LJFF();
        if (middlewareBaseLayerContext != null && (dataCenter = middlewareBaseLayerContext.getDataCenter()) != null) {
            C06EP c06ep = new C06EP();
            Element element = (Element) aLambdaS528S0200000_3.l0;
            c06ep.LIZ = Boolean.TRUE;
            C06EX c06exLJII = element.LJII();
            if (c06exLJII != null) {
                bottom = c06exLJII.LIZ.getBottom();
            } else {
                bottom = 0;
            }
            c06ep.LIZIZ = bottom;
            dataCenter.lambda$put$1("cmd_portrait_row_3_load", c06ep);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        String str;
        Map<String, String> map = ((IconBubbleCommand) aLambdaS528S0200000_3.l0).LJIIIIZZ;
        if (map != null) {
            str = map.get(PushMessageHelper.MESSAGE_TYPE);
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "room_grouppk")) {
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).clickLinkRoomFightIcon(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("request_page", "bubble")));
        } else {
            ((View) aLambdaS528S0200000_3.l1).performClick();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        String str;
        Map<String, String> map = ((IconBubbleCommand) aLambdaS528S0200000_3.l0).LJIIIIZZ;
        if (map != null) {
            str = map.get(PushMessageHelper.MESSAGE_TYPE);
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "room_grouppk")) {
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).clickLinkRoomFightIcon(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("request_page", "bubble")));
        } else {
            ((View) aLambdaS528S0200000_3.l1).performClick();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        String str;
        Map<String, String> map = ((IconBubbleCommand) aLambdaS528S0200000_3.l0).LJIIIIZZ;
        if (map != null) {
            str = map.get(PushMessageHelper.MESSAGE_TYPE);
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "room_grouppk")) {
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).clickLinkRoomFightIcon(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("request_page", "bubble")));
        } else {
            ((View) aLambdaS528S0200000_3.l1).performClick();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        C1566805y3 c1566805y3 = VSDataContext.f6253m;
        DataCenter dataCenter = (DataCenter) aLambdaS528S0200000_3.l0;
        c1566805y3.getClass();
        VSDataContext vSDataContextLIZIZ = C1566805y3.LIZIZ(dataCenter);
        if (vSDataContextLIZIZ != null) {
            ((InterfaceC1936107bQ) aLambdaS528S0200000_3.l1).LIZ().LIZIZ(C1936007bP.LIZIZ, vSDataContextLIZIZ);
        }
        InterfaceC1725406iX interfaceC1725406iXLIZLLL = C1756906nc.LIZLLL((DataCenter) aLambdaS528S0200000_3.l0);
        if (interfaceC1725406iXLIZLLL != null) {
            ((InterfaceC1936107bQ) aLambdaS528S0200000_3.l1).LIZ().LIZIZ(C1936007bP.LIZJ, interfaceC1725406iXLIZLLL);
        }
        InterfaceC1936107bQ interfaceC1936107bQ = (InterfaceC1936107bQ) aLambdaS528S0200000_3.l1;
        Intrinsics.checkNotNullParameter(interfaceC1936107bQ, "<this>");
        InterfaceC1935507bK interfaceC1935507bK = (InterfaceC1935507bK) C1486650ogG.LIZ(interfaceC1936107bQ, InterfaceC1935507bK.class);
        if (interfaceC1935507bK != null) {
            interfaceC1935507bK.pk1();
        }
        C1563105xS.LIZ((InterfaceC1936107bQ) aLambdaS528S0200000_3.l1).vC0();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        C07HW c07hw;
        InterfaceC1879207Hn interfaceC1879207Hn;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(Reflection.getOrCreateKotlinClass(C07HW.class));
        if ((c1627510sLSLJFF instanceof C07HW) && (c07hw = (C07HW) c1627510sLSLJFF) != null) {
            User user = (User) aLambdaS528S0200000_3.l1;
            LiveProfileManageViewPager.ProfileManageViewAdapter profileManageViewAdapter = (LiveProfileManageViewPager.ProfileManageViewAdapter) aLambdaS528S0200000_3.l0;
            for (C1881607Il c1881607Il : (Iterable) ((InterfaceC1162304Zu) c07hw.d.LIZ(c07hw, C07HW.h[2])).getValue()) {
                if (Intrinsics.areEqual(c1881607Il.LIZ.getIdStr(), user.getIdStr())) {
                    c07hw.al1().setValue(c1881607Il);
                    InterfaceC1162204Zt<List<LiveRoomPermission>> interfaceC1162204ZtBl1 = c07hw.bl1();
                    LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJII;
                    interfaceC1162204ZtBl1.setValue(LiveRoomPermission.Companion.LIZIZ(-1, c1881607Il.LJI));
                    KeyEvent.Callback callbackLJJ = profileManageViewAdapter.LJJ();
                    if ((callbackLJJ instanceof InterfaceC1879207Hn) && (interfaceC1879207Hn = (InterfaceC1879207Hn) callbackLJJ) != null) {
                        interfaceC1879207Hn.onPageSelected();
                    }
                    LiveRoomManageAppLogger.LJII();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        boolean z;
        AreaPattern areaPatternZW;
        List<ColumnElement> columnElements;
        Context context = (Context) aLambdaS528S0200000_3.l0;
        DataCenter mDataCenter = ((AbsAudienceToolbarButtonMoreDialog) aLambdaS528S0200000_3.l1).getMDataCenter();
        C07CR c07cr = new C07CR(context, mDataCenter);
        InterfaceC18563078s interfaceC18563078s = (InterfaceC18563078s) MorePanelDynamicControllerViewModel.w.getInstance(mDataCenter);
        if (mDataCenter != null && !DataCenterExtensionsKt.isAnchor(mDataCenter, false)) {
            z = true;
        } else {
            z = false;
        }
        if (!z || !DataCenterExtensionsKt.isPortrait(mDataCenter, true) || !C18561078q.LIZ.contains(C18562078r.LIZ.getValue()) || interfaceC18563078s == null || (areaPatternZW = interfaceC18563078s.ZW()) == null || (columnElements = areaPatternZW.getColumnElements()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = columnElements.iterator();
        while (it.hasNext()) {
            List<Integer> widgetIds = ((ColumnElement) it.next()).getWidgetIds();
            if (widgetIds == null) {
                widgetIds = CollectionsKt__CollectionsKt.emptyList();
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, widgetIds);
        }
        if (!(!arrayList.isEmpty())) {
            return null;
        }
        final DataCenter dataCenter = c07cr.LIZ;
        return new PanelComposer(dataCenter) { // from class: X.07DO
            /* JADX WARN: Type inference failed for: r1v0, types: [X.07DN] */
            @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.ui.PanelComposer
            public final C07DN LJ() {
                return new C07C2<C1867707Dc>(this.LIZ) { // from class: X.07DN
                    public final DataCenter LIZ;
                    public List<ColumnElement> LIZIZ;
                    public final List<Integer> LIZJ;

                    @Override // X.C07C2
                    public final List<Integer> LIZJ() {
                        List<ColumnElement> listLIZLLL = LIZLLL();
                        if (listLIZLLL != null) {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator<T> it2 = listLIZLLL.iterator();
                            while (it2.hasNext()) {
                                List<Integer> widgetIds2 = ((ColumnElement) it2.next()).getWidgetIds();
                                if (widgetIds2 == null) {
                                    widgetIds2 = CollectionsKt__CollectionsKt.emptyList();
                                }
                                CollectionsKt__MutableCollectionsKt.addAll(arrayList2, widgetIds2);
                            }
                            return arrayList2;
                        }
                        return CollectionsKt__CollectionsKt.emptyList();
                    }

                    public final List<ColumnElement> LIZLLL() {
                        AreaPattern areaPatternZW2;
                        List<ColumnElement> columnElements2;
                        List mutableList;
                        List<ColumnElement> list = this.LIZIZ;
                        List<ColumnElement> list2 = list;
                        if (list == null) {
                            InterfaceC18563078s interfaceC18563078s2 = (InterfaceC18563078s) MorePanelDynamicControllerViewModel.w.getInstance(this.LIZ);
                            if (interfaceC18563078s2 != null && (areaPatternZW2 = interfaceC18563078s2.ZW()) != null && (columnElements2 = areaPatternZW2.getColumnElements()) != null) {
                                boolean zIsPortrait = true;
                                if ((!columnElements2.isEmpty()) && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) columnElements2)) != null) {
                                    boolean zIsAnchor = DataCenterExtensionsKt.isAnchor(this.LIZ, false);
                                    DataCenter dataCenter2 = this.LIZ;
                                    if (dataCenter2 != null) {
                                        zIsPortrait = DataCenterExtensionsKt.isPortrait(dataCenter2, true);
                                    }
                                    if (!C04TP.LIZ(zIsAnchor, zIsPortrait)) {
                                        ColumnElement columnElement = new ColumnElement();
                                        columnElement.setType(Integer.valueOf(ElementType.Toolbar.getId()));
                                        mutableList.add(0, columnElement);
                                    }
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Object obj : mutableList) {
                                        if (CollectionsKt___CollectionsKt.contains(this.LIZJ, ((ColumnElement) obj).getType())) {
                                            arrayList2.add(obj);
                                        }
                                    }
                                    boolean zIsMutableList = TypeIntrinsics.isMutableList(arrayList2);
                                    List<ColumnElement> mutableList2 = arrayList2;
                                    if (!zIsMutableList) {
                                        mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                                    }
                                    this.LIZIZ = mutableList2;
                                    list2 = mutableList2;
                                }
                            }
                            return null;
                        }
                        return list2;
                    }

                    {
                        this.LIZ = dataCenter;
                        ElementType[] elementTypeArrValues = ElementType.values();
                        ArrayList arrayList2 = new ArrayList(elementTypeArrValues.length);
                        for (ElementType elementType : elementTypeArrValues) {
                            arrayList2.add(Integer.valueOf(elementType.getId()));
                        }
                        this.LIZJ = arrayList2;
                    }

                    @Override // X.C07C2
                    public final List<InterfaceC1822606yD> LIZIZ(List<? extends InterfaceC1822606yD> originButtons) {
                        ArrayList<InterfaceC1867507Da<Object>> arrayList2;
                        Intrinsics.checkNotNullParameter(originButtons, "originButtons");
                        C1867707Dc c1867707DcLIZ = LIZ(originButtons);
                        if (c1867707DcLIZ != null && (arrayList2 = c1867707DcLIZ.LIZ) != null) {
                            ArrayList arrayList3 = new ArrayList();
                            Iterator<InterfaceC1867507Da<Object>> it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                CollectionsKt__MutableCollectionsKt.addAll(arrayList3, it2.next().getChildren());
                            }
                            List listFilterIsInstance = CollectionsKt___CollectionsJvmKt.filterIsInstance(arrayList3, InterfaceC1825806yj.class);
                            if (listFilterIsInstance != null) {
                                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterIsInstance, 10));
                                Iterator it3 = listFilterIsInstance.iterator();
                                while (it3.hasNext()) {
                                    arrayList4.add(((InterfaceC1825806yj) it3.next()).getButton());
                                }
                                return arrayList4;
                            }
                        }
                        return CollectionsKt__CollectionsKt.emptyList();
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:104:0x0263  */
                    /* JADX WARN: Removed duplicated region for block: B:146:0x026e A[SYNTHETIC] */
                    /* JADX WARN: Type inference failed for: r2v11 */
                    /* JADX WARN: Type inference failed for: r2v12 */
                    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Iterable] */
                    /* JADX WARN: Type inference failed for: r2v14, types: [java.util.List] */
                    /* JADX WARN: Type inference failed for: r2v15, types: [java.util.ArrayList] */
                    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Iterable, java.util.Collection] */
                    /* JADX WARN: Type inference failed for: r4v13, types: [java.util.ArrayList] */
                    /* JADX WARN: Type inference failed for: r4v4 */
                    /* JADX WARN: Type inference failed for: r4v5 */
                    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.Collection] */
                    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.List] */
                    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.List] */
                    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.ArrayList] */
                    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Iterable, java.util.List] */
                    @Override // X.C07C2
                    /* renamed from: LJ, reason: merged with bridge method [inline-methods] */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final X.C1867707Dc LIZ(java.util.List<? extends X.InterfaceC1822606yD> r22) {
                        /*
                            Method dump skipped, instructions count: 795
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C07DN.LIZ(java.util.List):X.07Dc");
                    }
                };
            }

            @Override // X.InterfaceC1864807Bz
            public final int LIZ() {
                boolean zIsPortrait = true;
                boolean zIsAnchor = DataCenterExtensionsKt.isAnchor(this.LIZ, false);
                DataCenter dataCenter2 = this.LIZ;
                if (dataCenter2 != null) {
                    zIsPortrait = DataCenterExtensionsKt.isPortrait(dataCenter2, true);
                }
                if (C04TP.LIZ(zIsAnchor, zIsPortrait)) {
                    return R.layout.__res_0x7f0d3a2f;
                }
                return R.layout.__res_0x7f0d3a2e;
            }

            @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.ui.PanelComposer, X.InterfaceC1864807Bz
            public final void LIZJ(InterfaceC1822806yF session) {
                Intrinsics.checkNotNullParameter(session, "session");
                super.LIZJ(session);
                if (PadConfigUtils.LIZJ()) {
                    int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(10);
                    RoundCornerLinearlayout roundCornerLinearlayout = (RoundCornerLinearlayout) session.LIZIZ(R.id.o2i);
                    if (roundCornerLinearlayout != null) {
                        roundCornerLinearlayout.updateRadius(iLJIIJ, iLJIIJ, iLJIIJ, iLJIIJ);
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        MorePanelDynamicControllerViewModel morePanelDynamicControllerViewModel = (MorePanelDynamicControllerViewModel) aLambdaS528S0200000_3.l1;
        List<PanelWidget> list = (List) aLambdaS528S0200000_3.l0;
        morePanelDynamicControllerViewModel.getClass();
        StringBuilder sb = new StringBuilder("fetch res:");
        for (PanelWidget panelWidget : list) {
            StringBuilder sb2 = StringBuilderCache.get();
            String str = panelWidget.name;
            if (str == null) {
                str = "";
            }
            sb2.append(str);
            sb2.append(' ');
            sb.append(StringBuilderCache.release(sb2));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        DraweeController controller = ((DraweeView) ((Ref.ObjectRef) aLambdaS528S0200000_3.l0).element).getController();
        if (controller == null || controller.getAnimatable() == null) {
            ((View) ((Ref.ObjectRef) aLambdaS528S0200000_3.l0).element).getLayoutParams().height = (int) UIUtils.dip2Px(C1621630sBy.LJI(), 36.0f);
            ((View) ((Ref.ObjectRef) aLambdaS528S0200000_3.l0).element).getLayoutParams().width = (int) UIUtils.dip2Px(C1621630sBy.LJI(), 36.0f);
            ((View) ((Ref.ObjectRef) aLambdaS528S0200000_3.l0).element).requestLayout();
        }
        ((C1936707bW) aLambdaS528S0200000_3.l1).b.getView().setAlpha(0.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        C06NX c06nxCardBuilder;
        C1624930sHI c1624930sHILIZ;
        IMsgWindowService iMsgWindowService = (IMsgWindowService) ServiceManager.getService(IMsgWindowService.class);
        if (iMsgWindowService != null && (c06nxCardBuilder = iMsgWindowService.cardBuilder()) != null && (c1624930sHILIZ = c06nxCardBuilder.LIZ(new ALambdaS505S0200000_32((TopRightRow4thPlaceHolder) aLambdaS528S0200000_3.l1, (InterfaceC1721506hu) aLambdaS528S0200000_3.l0, 258))) != null) {
            C1624910sHG c1624910sHGLIZIZ = c1624930sHILIZ.LIZIZ();
            InterfaceC1721506hu interfaceC1721506hu = (InterfaceC1721506hu) aLambdaS528S0200000_3.l0;
            TopRightRow4thPlaceHolder topRightRow4thPlaceHolder = (TopRightRow4thPlaceHolder) aLambdaS528S0200000_3.l1;
            if (interfaceC1721506hu instanceof C07YP) {
                RxUtilKt.LIZIZ(c1624910sHGLIZIZ.LJIIJJI().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS505S0200000_32(topRightRow4thPlaceHolder, interfaceC1721506hu, 259), 547)), topRightRow4thPlaceHolder.d);
                RxUtilKt.LIZIZ(c1624910sHGLIZIZ.LJIIJ().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(interfaceC1721506hu, 844), 547)), topRightRow4thPlaceHolder.d);
            }
            return c1624910sHGLIZIZ;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        String str;
        Map<String, String> map = ((IconBubbleCommand) aLambdaS528S0200000_3.l0).LJIIIIZZ;
        String str2 = null;
        if (map != null) {
            str = map.get(PushMessageHelper.MESSAGE_TYPE);
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "grouppk")) {
            InterfaceC308780Bwn interfaceC308780BwnTeamFightService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).teamFightService();
            if (interfaceC308780BwnTeamFightService != null) {
                interfaceC308780BwnTeamFightService.LLJLLIL("bubble");
            }
        } else {
            Map<String, String> map2 = ((IconBubbleCommand) aLambdaS528S0200000_3.l0).LJIIIIZZ;
            if (map2 != null) {
                str2 = map2.get(PushMessageHelper.MESSAGE_TYPE);
            }
            if (Intrinsics.areEqual(str2, "room_grouppk")) {
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).clickLinkRoomFightIcon(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("request_page", "bubble")));
            } else {
                ((View) aLambdaS528S0200000_3.l1).performClick();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS528S0200000_3 aLambdaS528S0200000_3) {
        C06NX c06nxCardBuilder;
        C1624930sHI c1624930sHILIZ;
        ILivePreviewBusinessInject iLivePreviewBusinessInject;
        ILivePreviewBusinessBridge bridge;
        InterfaceC1721506hu interfaceC1721506hu = (InterfaceC1721506hu) aLambdaS528S0200000_3.l0;
        C1624910sHG c1624910sHGLIZIZ = null;
        if ((interfaceC1721506hu instanceof ILivePreviewBusinessInject) && (iLivePreviewBusinessInject = (ILivePreviewBusinessInject) interfaceC1721506hu) != null && (bridge = ((RightCardPlaceHolder) aLambdaS528S0200000_3.l1).getBridge()) != null) {
            iLivePreviewBusinessInject.onBindBridge(bridge);
        }
        IMsgWindowService iMsgWindowService = (IMsgWindowService) ServiceManager.getService(IMsgWindowService.class);
        if (iMsgWindowService != null && (c06nxCardBuilder = iMsgWindowService.cardBuilder()) != null && (c1624930sHILIZ = c06nxCardBuilder.LIZ(new ALambdaS505S0200000_32((RightCardPlaceHolder) aLambdaS528S0200000_3.l1, (InterfaceC1721506hu) aLambdaS528S0200000_3.l0, 255))) != null) {
            c1624910sHGLIZIZ = c1624930sHILIZ.LIZIZ();
            InterfaceC1721506hu interfaceC1721506hu2 = (InterfaceC1721506hu) aLambdaS528S0200000_3.l0;
            RightCardPlaceHolder rightCardPlaceHolder = (RightCardPlaceHolder) aLambdaS528S0200000_3.l1;
            if (interfaceC1721506hu2 instanceof C07YP) {
                RxUtilKt.LIZIZ(c1624910sHGLIZIZ.LJIIJJI().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS505S0200000_32(rightCardPlaceHolder, interfaceC1721506hu2, 256), 546)), rightCardPlaceHolder.compositeDisposable);
                RxUtilKt.LIZIZ(c1624910sHGLIZIZ.LJIIJ().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(interfaceC1721506hu2, 843), 546)), rightCardPlaceHolder.compositeDisposable);
            }
        }
        return c1624910sHGLIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS528S0200000_3(MorePanelDynamicControllerViewModel morePanelDynamicControllerViewModel, MorePanelDynamicControllerViewModel morePanelDynamicControllerViewModel2, List<PanelWidget> list) {
        super(0);
        this.$t = list;
        this.l1 = morePanelDynamicControllerViewModel;
        this.l0 = morePanelDynamicControllerViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS528S0200000_3(ReplayCommentPresenter replayCommentPresenter, SendReplayTextEvent sendReplayTextEvent, int i) {
        super(0);
        this.$t = i;
        this.l1 = replayCommentPresenter;
        this.l0 = sendReplayTextEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS528S0200000_3(RoomContext roomContext, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = roomContext;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS528S0200000_3(UnionGuestBottomNoticeDialog unionGuestBottomNoticeDialog, UnionGuestBottomNoticeDialog unionGuestBottomNoticeDialog2, Map.Entry<String, String> entry) {
        super(0);
        this.$t = entry;
        this.l1 = unionGuestBottomNoticeDialog;
        this.l0 = unionGuestBottomNoticeDialog2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS528S0200000_3(View view, Object obj, Object obj2) {
        super(0);
        this.$t = obj2;
        this.l1 = view;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS528S0200000_3(TopRightRow4thPlaceHolder topRightRow4thPlaceHolder, InterfaceC1721506hu interfaceC1721506hu, int i) {
        super(0);
        this.$t = i;
        this.l1 = topRightRow4thPlaceHolder;
        this.l0 = interfaceC1721506hu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS528S0200000_3(PortraitRightBottomBannerTetris portraitRightBottomBannerTetris, VisibilityFrameLayout visibilityFrameLayout, int i) {
        super(0);
        this.$t = i;
        this.l1 = portraitRightBottomBannerTetris;
        this.l0 = visibilityFrameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS528S0200000_3(Portrait2ndDelegate portrait2ndDelegate, Portrait2ndDelegate portrait2ndDelegate2, Element<?> element) {
        super(0);
        this.$t = element;
        this.l1 = portrait2ndDelegate;
        this.l0 = portrait2ndDelegate2;
    }
}
