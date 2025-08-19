package com.bytedance.android.livesdk.widgetdescriptor.delegate;

import X.C06AF;
import X.C06EU;
import X.C06EX;
import X.C06FI;
import X.C0A1C;
import X.C1481430oXq;
import X.C1528505rs;
import X.C1567205y7;
import X.C15831061q;
import X.C1621630sBy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1631406Kf;
import X.InterfaceC1632306Ko;
import X.InterfaceC1702406ep;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.api.IMessageType;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.room.api.IDiscoveryService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.event.FullDialogHoverEvent;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils;
import com.bytedance.android.livesdk.event.BarrageCleanScreenEvent;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes34.dex */
public final class Portrait5thDelegate extends ViewLayerDelegate<C1567205y7> implements InterfaceC1631406Kf, Observer<KVData>, OnMessageListener {

    /* renamed from: m, reason: collision with root package name */
    public C06EX f6966m;
    public C06EX n;
    public C06FI o;
    public C06EX p;
    public C06EX q;
    public IMessageManager s;

    /* renamed from: t, reason: collision with root package name */
    public Context f6967t;
    public final HashSet<C06FI> r = new HashSet<>();
    public final int u = 52;

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJII(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate, com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{ClearScreenEvent.class, BarrageCleanScreenEvent.class, FullDialogHoverEvent.class, C15831061q.class, C06EU.class});
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void onCreate() {
        IMessageManager value;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        super.onCreate();
        RoomContext roomContextLIZIZ = ((C1567205y7) LJFF()).LIZIZ();
        if (roomContextLIZIZ != null && (interfaceC1702406epLJIIL = roomContextLIZIZ.LJIIL()) != null) {
            value = interfaceC1702406epLJIIL.getValue();
        } else {
            value = null;
        }
        this.s = value;
        if (value != null) {
            value.addMessageListener(MessageType.ROOM_TOP_MESSAGE.getIntType(), this);
            value.addMessageListener(MessageType.REMIND.getIntType(), this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate, com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void onDestroy() {
        super.onDestroy();
        Iterator<C06FI> it = this.r.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        this.r.clear();
        DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJFF()).getDataCenter();
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        IMessageManager iMessageManager = this.s;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.s = null;
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    /* renamed from: com.bytedance.android.livesdk.widgetdescriptor.delegate.Portrait5thDelegate$onMessage$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayerDescriptor<C1567205y7>, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, Portrait5thDelegate.class, "loadElement", "loadElement(Lcom/bytedance/android/live/core/tetris/layer/core/descriptor/LayerDescriptor;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LayerDescriptor<C1567205y7> layerDescriptor) {
            invoke2(layerDescriptor);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(LayerDescriptor<C1567205y7> p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ViewLayerDelegate viewLayerDelegate = (ViewLayerDelegate) this.receiver;
            viewLayerDelegate.getClass();
            InterfaceC1632306Ko interfaceC1632306Ko = viewLayerDelegate.h;
            if (interfaceC1632306Ko == null) {
                Intrinsics.throwUninitializedPropertyAccessException("elementLoader");
                interfaceC1632306Ko = null;
            }
            interfaceC1632306Ko.Fi(p0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILIIL(ViewProxy viewProxy) {
        RoomContext roomContextLIZIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKn1;
        if (viewProxy != null) {
            this.r.add(new C06FI(viewProxy));
            if (VrUtils.LJIJJLI(((MiddlewareBaseLayerContext) LJFF()).getDataCenter()) && VrUtils.LJJI() && (roomContextLIZIZ = ((C1567205y7) LJFF()).LIZIZ()) != null && (interfaceC1162204ZtKn1 = roomContextLIZIZ.kn1()) != null && interfaceC1162204ZtKn1.getValue().booleanValue()) {
                ((C06EX) viewProxy).setVisibility(8);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        BaseLiveMessage baseLiveMessage;
        C1481430oXq c1481430oXq;
        Context context;
        C0A1C c0a1c;
        if ((iMessage instanceof BaseLiveMessage) && (baseLiveMessage = (BaseLiveMessage) iMessage) != null) {
            IMessageType messageType = baseLiveMessage.getMessageType();
            if (messageType == MessageType.ROOM_TOP_MESSAGE) {
                if ((baseLiveMessage instanceof C0A1C) && (c0a1c = (C0A1C) baseLiveMessage) != null) {
                    ((IDiscoveryService) ServiceManager.LJIIJ(IDiscoveryService.class)).handleRoomTopMsg(c0a1c, (C1567205y7) LJFF(), new AnonymousClass1(this));
                    return;
                }
                return;
            }
            if (messageType != MessageType.REMIND || !(baseLiveMessage instanceof C1481430oXq) || (c1481430oXq = (C1481430oXq) baseLiveMessage) == null || c1481430oXq.b != 11 || (context = this.f6967t) == null) {
                return;
            }
            ((IDiscoveryService) ServiceManager.LJIIJ(IDiscoveryService.class)).handleOfficialInspectorRemindMsg(context, (C1567205y7) LJFF(), c1481430oXq);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.bytedance.android.live.core.tetris.layer.LayerContext] */
    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof BarrageCleanScreenEvent) {
            if (C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())) {
                BarrageCleanScreenEvent barrageCleanScreenEvent = (BarrageCleanScreenEvent) event;
                if (C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())) {
                    TypeIntrinsics.asMutableCollection(this.r).remove(this.o);
                } else {
                    C06FI c06fi = this.o;
                    if (c06fi != null) {
                        this.r.add(c06fi);
                    }
                }
                Iterator<C06FI> it = this.r.iterator();
                while (it.hasNext()) {
                    it.next().onEvent(new ClearScreenEvent(barrageCleanScreenEvent.isClear()));
                }
                return;
            }
            return;
        }
        if (event instanceof ClearScreenEvent) {
            ClearScreenEvent clearScreenEvent = (ClearScreenEvent) event;
            if (C06AF.LIZ((MiddlewareBaseLayerContext) LJFF()) && ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).isInteractPlayRunning()) {
                TypeIntrinsics.asMutableCollection(this.r).remove(this.o);
            } else {
                C06FI c06fi2 = this.o;
                if (c06fi2 != null) {
                    this.r.add(c06fi2);
                }
            }
            Iterator<C06FI> it2 = this.r.iterator();
            while (it2.hasNext()) {
                it2.next().onEvent(clearScreenEvent);
            }
            return;
        }
        if (event instanceof FullDialogHoverEvent) {
            FullDialogHoverEvent fullDialogHoverEvent = (FullDialogHoverEvent) event;
            C06EX c06ex = this.f6966m;
            int i4 = 8;
            if (c06ex != null) {
                if (fullDialogHoverEvent.hovering) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                c06ex.setVisibility(i3);
            }
            C06EX c06ex2 = this.n;
            if (c06ex2 != null) {
                if (fullDialogHoverEvent.hovering) {
                    i2 = 8;
                } else {
                    i2 = 0;
                }
                c06ex2.setVisibility(i2);
            }
            C06EX c06ex3 = this.p;
            if (c06ex3 != null) {
                if (fullDialogHoverEvent.hovering) {
                    i = 8;
                } else {
                    i = 0;
                }
                c06ex3.setVisibility(i);
            }
            C06EX c06ex4 = this.q;
            if (c06ex4 != null) {
                if (!fullDialogHoverEvent.hovering) {
                    i4 = 0;
                }
                c06ex4.setVisibility(i4);
                return;
            }
            return;
        }
        if ((event instanceof C06EU) || !(event instanceof C15831061q)) {
            return;
        }
        ScreenUtils.supportFullScreen(LJFF().LIZ, C1621630sBy.LIZJ(this.u));
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJI(Element<?> element) {
        C06EX c06ex;
        C06EX c06ex2;
        Intrinsics.checkNotNullParameter(element, "element");
        ElementType elementType = element.e;
        if (Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getMediaToolbar())) {
            if (CleanScreenABUtils.enableNewClear(Boolean.valueOf(C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())))) {
                boolean z = ClearScreenUtils.LIZ;
                ClearScreenUtils.LJIILIIL(element, ClearScreenConst$AnimType.ALPHA, false, AFLambdaS355S0000000_3.get$arr$(599));
                return;
            } else {
                C06EX c06exLJII = element.LJII();
                this.n = c06exLJII;
                LJIILIIL(c06exLJII);
                return;
            }
        }
        if (Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getBroadcastToolbar())) {
            if (CleanScreenABUtils.enableNewClear(Boolean.valueOf(C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())))) {
                boolean z2 = ClearScreenUtils.LIZ;
                ClearScreenUtils.LJIILIIL(element, ClearScreenConst$AnimType.ALPHA, false, AFLambdaS355S0000000_3.get$arr$(600));
                return;
            } else {
                C06EX c06exLJII2 = element.LJII();
                if (c06exLJII2 != null) {
                    this.o = new C06FI(c06exLJII2);
                    return;
                }
                return;
            }
        }
        if (Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getToolbar())) {
            if (CleanScreenABUtils.enableNewClear(Boolean.valueOf(C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())))) {
                boolean z3 = ClearScreenUtils.LIZ;
                ClearScreenUtils.LJIILIIL(element, ClearScreenConst$AnimType.ALPHA, false, AFLambdaS355S0000000_3.get$arr$(601));
                return;
            } else {
                C06EX c06exLJII3 = element.LJII();
                this.f6966m = c06exLJII3;
                LJIILIIL(c06exLJII3);
                return;
            }
        }
        if (Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getComment())) {
            if (CleanScreenABUtils.enableNewClear(Boolean.valueOf(C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())))) {
                boolean z4 = ClearScreenUtils.LIZ;
                ClearScreenUtils.LJIILIIL(element, ClearScreenConst$AnimType.ALPHA, false, AFLambdaS355S0000000_3.get$arr$(602));
                return;
            }
            this.p = element.LJII();
            if (!C06AF.LIZ((MiddlewareBaseLayerContext) LJFF()) && (c06ex2 = this.p) != null) {
                HashSet<C06FI> hashSet = this.r;
                Intrinsics.checkNotNull(c06ex2);
                hashSet.add(new C06FI(c06ex2));
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getChannelLinkSingleTab())) {
            if (CleanScreenABUtils.enableNewClear(Boolean.valueOf(C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())))) {
                boolean z5 = ClearScreenUtils.LIZ;
                ClearScreenUtils.LJIILIIL(element, ClearScreenConst$AnimType.ALPHA, false, AFLambdaS355S0000000_3.get$arr$(603));
                return;
            }
            this.q = element.LJII();
            if (!C06AF.LIZ((MiddlewareBaseLayerContext) LJFF()) && (c06ex = this.q) != null) {
                this.r.add(new C06FI(c06ex));
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getRecordPublishProgress())) {
            if (CleanScreenABUtils.enableNewClear(Boolean.valueOf(C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())))) {
                boolean z6 = ClearScreenUtils.LIZ;
                ClearScreenUtils.LJIILIIL(element, ClearScreenConst$AnimType.ALPHA, false, AFLambdaS355S0000000_3.get$arr$(604));
                return;
            } else {
                LJIILIIL(element.LJII());
                return;
            }
        }
        if (Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getNewGoldTaskEntrance()) && CleanScreenABUtils.enableNewClear(Boolean.valueOf(C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())))) {
            boolean z7 = ClearScreenUtils.LIZ;
            ClearScreenUtils.LJIILIIL(element, ClearScreenConst$AnimType.ALPHA, false, AFLambdaS355S0000000_3.get$arr$(598));
        }
    }
}
