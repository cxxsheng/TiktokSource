package kotlin.jvm.internal;

import X.C052F;
import X.C06KR;
import X.C06O6;
import X.C06OO;
import X.C1128804Mx;
import X.C1128904My;
import X.C1161304Zk;
import X.C1627510sLS;
import X.C1640506Ns;
import X.C183Q;
import X.C18510076r;
import X.InterfaceC1144304Sw;
import X.InterfaceC1580710r7y;
import X.InterfaceC1583400rCJ;
import X.InterfaceC18559078o;
import X.InterfaceC272500AfN;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.draggablecomponent.DraggableComponentServiceWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.LandscapeRootViewChangeManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$InteractType;
import com.bytedance.android.livesdk.chatroom.event.ToolbarClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.ShortTermStateDynamicShowFramework;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.community.clearscreen.SessionClearScreenBusiness;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.PaidLiveCompositeWidget;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeSpiltControllerWidget;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeVisibilityControllerWidget;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityService;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.RoomChatChannelCreator;
import com.bytedance.android.livesdk.landscape.ILandscapeSpiltManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.toolbarservice.api.IToolbarService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes34.dex */
public class ALambdaS278S0300000_3 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS278S0300000_3 aLambdaS278S0300000_3) {
        View mView;
        DraggableComponentServiceWidget draggableComponentServiceWidget = (DraggableComponentServiceWidget) aLambdaS278S0300000_3.l2;
        C06O6 c06o6 = (C06O6) aLambdaS278S0300000_3.l1;
        if (c06o6 != null) {
            mView = c06o6.getMView();
        } else {
            mView = null;
        }
        C052F c052f = (C052F) aLambdaS278S0300000_3.l0;
        draggableComponentServiceWidget.getClass();
        if (mView != null) {
            mView.setTag(c052f);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS278S0300000_3 aLambdaS278S0300000_3) {
        IToolbarService iToolbarService = (IToolbarService) ServiceManager.getService(IToolbarService.class);
        if (iToolbarService != null) {
            return iToolbarService.initTbContext((Context) aLambdaS278S0300000_3.l0, (RoomContext) aLambdaS278S0300000_3.l2, (DataCenter) aLambdaS278S0300000_3.l1);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS278S0300000_3 aLambdaS278S0300000_3) {
        InterfaceC18559078o interfaceC18559078o = (InterfaceC18559078o) aLambdaS278S0300000_3.l1;
        C1640506Ns c1640506Ns = new C1640506Ns((RoomContext) aLambdaS278S0300000_3.l0);
        DataCenter dataCenter = ((PaidLiveCompositeWidget) aLambdaS278S0300000_3.l2).dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        return interfaceC18559078o.createPaidLiveTicketSaleManager(c1640506Ns, dataCenter);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS278S0300000_3 aLambdaS278S0300000_3) {
        return new ShortTermStateDynamicShowFramework((Context) aLambdaS278S0300000_3.l0, (MiddlewareRoomContext) aLambdaS278S0300000_3.l2, (DataCenter) aLambdaS278S0300000_3.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS278S0300000_3 aLambdaS278S0300000_3) {
        Object objCreateInteractivityContext = ((IInteractivityService) ServiceManager.LJIIJ(IInteractivityService.class)).createInteractivityContext((Context) aLambdaS278S0300000_3.l0, (RoomContext) aLambdaS278S0300000_3.l2, (DataCenter) aLambdaS278S0300000_3.l1);
        Intrinsics.checkNotNullParameter(objCreateInteractivityContext, "<this>");
        C1627510sLS c1627510sLS = (C1627510sLS) objCreateInteractivityContext;
        C183Q.LIZ(InterfaceC1580710r7y.class, c1627510sLS);
        C183Q.LIZ(InterfaceC1583400rCJ.class, c1627510sLS);
        Intrinsics.checkNotNull(objCreateInteractivityContext, "null cannot be cast to non-null type androidx.lifecycle.ViewModel");
        return (ViewModel) objCreateInteractivityContext;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS278S0300000_3 aLambdaS278S0300000_3) {
        RoomChatChannelCreator roomChatChannelCreator = new RoomChatChannelCreator((RoomContext) aLambdaS278S0300000_3.l2, (DataCenter) aLambdaS278S0300000_3.l1, (Context) aLambdaS278S0300000_3.l0);
        roomChatChannelCreator.LIZLLL(((RoomContext) aLambdaS278S0300000_3.l2).getRoom().getValue());
        return roomChatChannelCreator;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS278S0300000_3 aLambdaS278S0300000_3) {
        LandscapeRootViewChangeManager landscapeRootViewChangeManager = ((LandscapeSpiltControllerWidget) aLambdaS278S0300000_3.l2).b.get();
        if (landscapeRootViewChangeManager != null) {
            landscapeRootViewChangeManager.LJIILLIIL = true;
        }
        ((View) aLambdaS278S0300000_3.l1).setTranslationX(0.0f);
        ((C06OO) aLambdaS278S0300000_3.l0).LIZIZ(ILandscapeSpiltManager.State.HIDE_ANIMATING);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS278S0300000_3 aLambdaS278S0300000_3) {
        LandscapeRootViewChangeManager landscapeRootViewChangeManager;
        InterfaceC1144304Sw<LandscapeRootViewChangeManager> interfaceC1144304Sw = ((LandscapeVisibilityControllerWidget) aLambdaS278S0300000_3.l2).c;
        if (interfaceC1144304Sw != null && (landscapeRootViewChangeManager = interfaceC1144304Sw.get()) != null) {
            landscapeRootViewChangeManager.LJIILLIIL = true;
        }
        ((View) aLambdaS278S0300000_3.l1).setTranslationX(0.0f);
        ((C06OO) aLambdaS278S0300000_3.l0).LIZIZ(ILandscapeSpiltManager.State.HIDE_ANIMATING);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS278S0300000_3 aLambdaS278S0300000_3) {
        Object objCreateInteractivityContextForPreview = ((IInteractivityService) ServiceManager.LJIIJ(IInteractivityService.class)).createInteractivityContextForPreview((Context) aLambdaS278S0300000_3.l0, (RoomContext) aLambdaS278S0300000_3.l2, (DataCenter) aLambdaS278S0300000_3.l1);
        Intrinsics.checkNotNullParameter(objCreateInteractivityContextForPreview, "<this>");
        C1627510sLS c1627510sLS = (C1627510sLS) objCreateInteractivityContextForPreview;
        C183Q.LIZ(InterfaceC1580710r7y.class, c1627510sLS);
        C183Q.LIZ(InterfaceC1583400rCJ.class, c1627510sLS);
        Intrinsics.checkNotNull(objCreateInteractivityContextForPreview, "null cannot be cast to non-null type androidx.lifecycle.ViewModel");
        return (ViewModel) objCreateInteractivityContextForPreview;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS278S0300000_3 aLambdaS278S0300000_3) {
        boolean z;
        boolean z2;
        C1128904My c1128904My;
        C1128804Mx c1128804Mx = (C1128804Mx) aLambdaS278S0300000_3.l1;
        Integer num = null;
        if ((c1128804Mx instanceof C1128904My) && (c1128904My = (C1128904My) c1128804Mx) != null) {
            num = c1128904My.LIZ;
        }
        SessionClearScreenBusiness sessionClearScreenBusiness = (SessionClearScreenBusiness) aLambdaS278S0300000_3.l2;
        C1161304Zk mLiveSessionContext = (C1161304Zk) aLambdaS278S0300000_3.l0;
        sessionClearScreenBusiness.getClass();
        Intrinsics.checkNotNullParameter(mLiveSessionContext, "mLiveSessionContext");
        if (num != null) {
            if (num.intValue() == 1) {
                if (sessionClearScreenBusiness.c.booleanValue()) {
                    int iLIZ = C18510076r.LIZ(((InterfaceC272500AfN) mLiveSessionContext.LIZ(InterfaceC272500AfN.class)).getCurrentFragment());
                    if (iLIZ != 0 && iLIZ != ClearScreenConst$InteractType.SCROLL_CLEAR.getId()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    boolean zLIZIZ = C18510076r.LIZIZ(((InterfaceC272500AfN) mLiveSessionContext.LIZ(InterfaceC272500AfN.class)).getCurrentFragment());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("enter cleanScreen, clear mode=");
                    sb.append(iLIZ);
                    sb.append(" isClearBySlide=");
                    sb.append(zLIZIZ);
                    ALogger.i("ScrollClear", StringBuilderCache.release(sb));
                    if (z2) {
                        C18510076r.LIZLLL(true, ((InterfaceC272500AfN) mLiveSessionContext.LIZ(InterfaceC272500AfN.class)).getCurrentFragment());
                        ALogger.i("ScrollClear", "enter cleanScreen, post event");
                        RxBus rxBusLIZJ = RxBus.LIZJ();
                        ToolbarClearScreenEvent toolbarClearScreenEvent = new ToolbarClearScreenEvent(true, true);
                        ToolbarClearScreenEvent.Source source = ToolbarClearScreenEvent.Source.SlideRoom;
                        Intrinsics.checkNotNullParameter(source, "<set-?>");
                        toolbarClearScreenEvent.LIZJ = source;
                        rxBusLIZJ.LIZ(toolbarClearScreenEvent);
                    }
                }
                RxBus.LIZJ().LIZ(new C06KR(true, 2));
            }
            if (num.intValue() == 0) {
                if (C18510076r.LIZ(((InterfaceC272500AfN) mLiveSessionContext.LIZ(InterfaceC272500AfN.class)).getCurrentFragment()) == ClearScreenConst$InteractType.SCROLL_CLEAR.getId()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean zLIZIZ2 = C18510076r.LIZIZ(((InterfaceC272500AfN) mLiveSessionContext.LIZ(InterfaceC272500AfN.class)).getCurrentFragment());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("exit cleanScreen, isClearBySlide=");
                sb2.append(zLIZIZ2);
                sb2.append(" supportMode=");
                sb2.append(z);
                ALogger.i("ScrollClear", StringBuilderCache.release(sb2));
                if (sessionClearScreenBusiness.c.booleanValue() && (zLIZIZ2 || z)) {
                    ALogger.i("ScrollClear", "exit cleanScreen, post event");
                    RxBus rxBusLIZJ2 = RxBus.LIZJ();
                    ToolbarClearScreenEvent toolbarClearScreenEvent2 = new ToolbarClearScreenEvent(false, true);
                    ToolbarClearScreenEvent.Source source2 = ToolbarClearScreenEvent.Source.SlideRoom;
                    Intrinsics.checkNotNullParameter(source2, "<set-?>");
                    toolbarClearScreenEvent2.LIZJ = source2;
                    rxBusLIZJ2.LIZ(toolbarClearScreenEvent2);
                }
                RxBus.LIZJ().LIZ(new C06KR(false, 2));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS278S0300000_3(DraggableComponentServiceWidget draggableComponentServiceWidget, C06O6 c06o6, C052F c052f, int i) {
        super(0);
        this.$t = i;
        this.l2 = draggableComponentServiceWidget;
        this.l1 = c06o6;
        this.l0 = c052f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS278S0300000_3(InterfaceC18559078o interfaceC18559078o, RoomContext roomContext, PaidLiveCompositeWidget paidLiveCompositeWidget, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC18559078o;
        this.l0 = roomContext;
        this.l2 = paidLiveCompositeWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS278S0300000_3(Context context, MiddlewareRoomContext middlewareRoomContext, DataCenter dataCenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l2 = middlewareRoomContext;
        this.l1 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS278S0300000_3(RoomContext roomContext, DataCenter dataCenter, Context context, int i) {
        super(0);
        this.$t = i;
        this.l2 = roomContext;
        this.l1 = dataCenter;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS278S0300000_3(Context context, RoomContext roomContext, DataCenter dataCenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l2 = roomContext;
        this.l1 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS278S0300000_3(C1128804Mx c1128804Mx, SessionClearScreenBusiness sessionClearScreenBusiness, C1161304Zk c1161304Zk, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1128804Mx;
        this.l2 = sessionClearScreenBusiness;
        this.l0 = c1161304Zk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS278S0300000_3(LandscapeVisibilityControllerWidget landscapeVisibilityControllerWidget, View view, C06OO c06oo, int i) {
        super(0);
        this.$t = i;
        this.l2 = landscapeVisibilityControllerWidget;
        this.l1 = view;
        this.l0 = c06oo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS278S0300000_3(LandscapeSpiltControllerWidget landscapeSpiltControllerWidget, View view, C06OO c06oo, int i) {
        super(0);
        this.$t = i;
        this.l2 = landscapeSpiltControllerWidget;
        this.l1 = view;
        this.l0 = c06oo;
    }
}
