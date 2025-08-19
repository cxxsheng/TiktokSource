package com.bytedance.android.livesdk.widgetdescriptor.delegate;

import X.C04YG;
import X.C06AF;
import X.C06D6;
import X.C06EX;
import X.C06FI;
import X.C06XK;
import X.C1528505rs;
import X.C1567205y7;
import X.C1567305y8;
import X.C1576205zZ;
import X.C1614706Du;
import X.C1614806Dv;
import X.C1621630sBy;
import X.C1718006hL;
import X.C668970Q5s;
import X.InterfaceC1162204Zt;
import X.InterfaceC1631406Kf;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.event.KtvRoomEvent;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS21S0500000_3;
import kotlin.jvm.internal.ALambdaS84S0400000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class Portrait6thDelegate extends ViewLayerDelegate<C1567305y8> implements InterfaceC1631406Kf {

    /* renamed from: m, reason: collision with root package name */
    public C06EX f6968m;
    public final HashSet<C06FI> n = new HashSet<>();
    public final CompositeDisposable o = new CompositeDisposable();
    public final Lazy p = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(408));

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
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{ClearScreenEvent.class, KtvRoomEvent.class});
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate, com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void onDestroy() {
        super.onDestroy();
        Iterator<C06FI> it = this.n.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        this.n.clear();
        this.o.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILJJIL(ViewProxy viewProxy) {
        RoomContext roomContextLIZIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKn1;
        Object value = this.p.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if ((!((Boolean) value).booleanValue() || C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())) && viewProxy != null) {
            this.n.add(new C06FI(viewProxy));
            if (VrUtils.LJIJJLI(((MiddlewareBaseLayerContext) LJFF()).getDataCenter()) && VrUtils.LJJI() && (roomContextLIZIZ = ((C1567205y7) LJFF()).LIZIZ()) != null && (interfaceC1162204ZtKn1 = roomContextLIZIZ.kn1()) != null && interfaceC1162204ZtKn1.getValue().booleanValue()) {
                ((C06EX) viewProxy).setVisibility(8);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        int i;
        ViewPropertyAnimator viewPropertyAnimatorLIZ;
        ViewPropertyAnimator viewPropertyAnimatorX;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator viewPropertyAnimatorLIZ2;
        ViewPropertyAnimator viewPropertyAnimatorX2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator interpolator2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof ClearScreenEvent) {
            Iterator<C06FI> it = this.n.iterator();
            while (it.hasNext()) {
                it.next().onEvent((ClearScreenEvent) event);
            }
            if (((ClearScreenEvent) event).cleared) {
                C06EX c06ex = this.f6968m;
                if (c06ex != null && (viewPropertyAnimatorLIZ2 = c06ex.LIZ()) != null && (viewPropertyAnimatorX2 = viewPropertyAnimatorLIZ2.x(LJIIJJI().getWidth())) != null && (duration2 = viewPropertyAnimatorX2.setDuration(200L)) != null && (interpolator2 = duration2.setInterpolator(new C1576205zZ())) != null) {
                    interpolator2.start();
                    return;
                }
                return;
            }
            C06EX c06ex2 = this.f6968m;
            if (c06ex2 != null && (viewPropertyAnimatorLIZ = c06ex2.LIZ()) != null && (viewPropertyAnimatorX = viewPropertyAnimatorLIZ.x(0.0f)) != null && (duration = viewPropertyAnimatorX.setDuration(200L)) != null && (interpolator = duration.setInterpolator(new C1576205zZ())) != null) {
                interpolator.start();
                return;
            }
            return;
        }
        if ((event instanceof KtvRoomEvent) && C668970Q5s.LJJIZ()) {
            int iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070dbe);
            if (((KtvRoomEvent) event).isOpen()) {
                i = R.dimen.__res_0x7f070b58;
            } else {
                i = R.dimen.__res_0x7f070dbb;
            }
            int iLJIIIIZZ2 = C1621630sBy.LJIIIIZZ(i);
            ElementConstraint elementConstraint = new ElementConstraint(-2.0f, -2.0f);
            ElementConstraint.Side side = ElementConstraint.Side.RIGHT;
            elementConstraint.LJ(side, side, UtilityKotlinExtentionsKt.LJIIJJI(iLJIIIIZZ));
            ElementConstraint.Side side2 = ElementConstraint.Side.BOTTOM;
            elementConstraint.LJ(side2, side2, UtilityKotlinExtentionsKt.LJIIJJI(iLJIIIIZZ2));
            try {
                LJIIIZ(((C1567305y8) LJFF()).getElementList().getRightExternalCardPlaceHolder(), elementConstraint);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.wid1.del.por7", "oe", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJI(Element<?> element) {
        Widget widget;
        ViewGroup viewGroup;
        C1718006hL c1718006hLProvideContext;
        InterfaceC1162204Zt<Long> cameraId;
        Observable<Long> observableOnValueChanged;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        Disposable disposableLIZ;
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        Intrinsics.checkNotNullParameter(element, "element");
        ElementType elementType = element.e;
        if (Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getRightExternalCardPlaceHolder())) {
            LJIILL(element, false);
            LJIILJJIL(element.LJII());
            DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJFF()).getDataCenter();
            C04YG c04yg = RoomContext.R9;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, dataCenter, 0L, 2);
            if (roomContextLIZLLL != null && roomContextLIZLLL.LLFZ() && (widget = (Widget) element.LJFF(Widget.class)) != null && (viewGroup = widget.containerView) != null && dataCenter != null) {
                IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
                if (iVSPlayerService != null && (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(dataCenter)) != null) {
                    c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(dataCenter);
                } else {
                    c1718006hLProvideContext = null;
                }
                if (c1718006hLProvideContext != null && (interfaceC1162204ZtQl1 = c1718006hLProvideContext.ql1()) != null && (disposableLIZ = DataContextExtensionKt.LIZ(interfaceC1162204ZtQl1, new ALambdaS84S0400000_3(viewGroup, dataCenter, roomContextLIZLLL, this, 3))) != null) {
                    RxUtilKt.LIZIZ(disposableLIZ, this.o);
                }
                RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, dataCenter, 0L, 2);
                if (roomContextLIZLLL2 != null && (cameraId = roomContextLIZLLL2.getCameraId()) != null && (observableOnValueChanged = cameraId.onValueChanged()) != null) {
                    observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS21S0500000_3(c1718006hLProvideContext, viewGroup, dataCenter, roomContextLIZLLL, this, 1), 632));
                    return;
                }
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getMsgWindowCard()) && !Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getTopRightWindowCard())) {
            if (!Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getMsgWindowCard())) {
                ((MiddlewareBaseLayerContext) LJFF()).getElementList().getClass();
                if (!Intrinsics.areEqual(elementType, MiddlewareBaseLayerContext.MiddlewareElements.LLJJLIIIJLLLLLLLZ)) {
                    if (Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getLinkmicSubtitle())) {
                        LJIILL(element, true);
                        LJIILJJIL(element.LJII());
                        return;
                    }
                    if (Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getHighlight())) {
                        this.f6968m = element.LJII();
                        return;
                    }
                    if (Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getMsgWindowCard()) || Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getTopRightWindowCard())) {
                        return;
                    }
                    if (!Intrinsics.areEqual(elementType, C06D6.LIZIZ) && !Intrinsics.areEqual(elementType, C06D6.LIZJ) && !Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getPortraitRightBottomBanner())) {
                        if (!Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getNewGoldTaskEntrance()) && !Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getAnimationLayerWidget()) && !Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getChannelLinkFloatWindow())) {
                            return;
                        }
                        LJIILL(element, false);
                        return;
                    }
                    if (!CleanScreenABUtils.enableNewClear(Boolean.valueOf(C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())))) {
                        return;
                    }
                    boolean z = ClearScreenUtils.LIZ;
                    ClearScreenUtils.LJIILIIL(element, ClearScreenConst$AnimType.TRANS, false, AFLambdaS355S0000000_3.get$arr$(606));
                    return;
                }
            }
            LJIILL(element, false);
            LJIILJJIL(element.LJII());
            return;
        }
        LJIILL(element, false);
        LJIILJJIL(element.LJII());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILL(Element<?> element, boolean z) {
        Intrinsics.checkNotNullParameter(element, "element");
        if (CleanScreenABUtils.enableNewClear(Boolean.valueOf(C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())))) {
            boolean z2 = ClearScreenUtils.LIZ;
            ClearScreenUtils.LJIILIIL(element, ClearScreenConst$AnimType.ALPHA, z, AFLambdaS355S0000000_3.get$arr$(605));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LJIILIIL(DataCenter dataCenter, RoomContext roomContext, Portrait6thDelegate portrait6thDelegate, boolean z, View view) {
        C06XK c06xkProvideVSPlayerViewControlService;
        boolean z2;
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService != null) {
            c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(dataCenter);
        } else {
            c06xkProvideVSPlayerViewControlService = null;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && roomContextLIZLLL.LLJJIJIIJIL()) {
            z2 = true;
        } else {
            z2 = false;
        }
        view.setTranslationY(0.0f);
        if (z && z2) {
            int iLJIIIZ = C1614806Dv.LIZLLL + ((int) UtilityKotlinExtentionsKt.LJIIIZ(roomContext.P));
            portrait6thDelegate.LJIIIZ(((MiddlewareBaseLayerContext) portrait6thDelegate.LJFF()).getElementList().getRightExternalCardPlaceHolder(), C1614706Du.LIZ((C1567205y7) portrait6thDelegate.LJFF()));
            if (c06xkProvideVSPlayerViewControlService != null) {
                PlayerViewControl.KEY key = PlayerViewControl.KEY.RightCard;
                PlayerViewControl.Type type = PlayerViewControl.Type.BOTTOM;
                c06xkProvideVSPlayerViewControlService.LIZLLL(C1621630sBy.LJJIJ(iLJIIIZ) - roomContext.P, view, null, key, PlayerViewControl.Style.ATTACH, type, false, false, false);
                if (!c06xkProvideVSPlayerViewControlService.getVisibilityStatus()) {
                    c06xkProvideVSPlayerViewControlService.LIZ(PlayerViewControl.KEY.RightCard, false);
                    return;
                }
                return;
            }
            return;
        }
        if (c06xkProvideVSPlayerViewControlService != null) {
            c06xkProvideVSPlayerViewControlService.LJ(PlayerViewControl.KEY.RightCard);
        }
        ElementType rightExternalCardPlaceHolder = ((MiddlewareBaseLayerContext) portrait6thDelegate.LJFF()).getElementList().getRightExternalCardPlaceHolder();
        int i = C1614806Dv.LIZLLL;
        portrait6thDelegate.LJIIIZ(rightExternalCardPlaceHolder, C1614706Du.LIZ((C1567205y7) portrait6thDelegate.LJFF()));
        view.setTranslationY(0.0f);
    }
}
