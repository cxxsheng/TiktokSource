package com.bytedance.android.livesdk.widgetdescriptor.delegate;

import X.AnonymousClass0606;
import X.AnonymousClass0639;
import X.C04YG;
import X.C06AF;
import X.C06BO;
import X.C06EL;
import X.C06EV;
import X.C06EX;
import X.C06FI;
import X.C06WE;
import X.C078C;
import X.C07NN;
import X.C1526305rW;
import X.C1528505rs;
import X.C1539540q3Z;
import X.C1567205y7;
import X.C1567305y8;
import X.C15874063h;
import X.C1612306Cw;
import X.C1614606Dt;
import X.C1618406Ff;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1631406Kf;
import Y.AObjectS143S0100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.element.container.ContainerElement;
import com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy;
import com.bytedance.android.live.core.tetris.template.loader.TemplateLoader;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType;
import com.bytedance.android.livesdk.chatroom.event.AnchorSilenceEvent;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils;
import com.bytedance.android.livesdk.config.LIVE_ANCHOR_APM_MONITOR_V2;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.event.BarrageCleanScreenEvent;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class Portrait2ndDelegate extends ViewLayerDelegate<C1567305y8> implements InterfaceC1631406Kf {

    /* renamed from: m, reason: collision with root package name */
    public C06EX f6963m;
    public C06EX n;
    public C06EX o;
    public C06EX p;
    public final HashSet<C06FI> q = new HashSet<>();
    public final List<ViewProxy> r = new ArrayList();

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
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C1526305rW.class, C06EV.class, AnchorSilenceEvent.class, BarrageCleanScreenEvent.class});
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate, com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void onDestroy() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl1;
        super.onDestroy();
        Iterator<C06FI> it = this.q.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        this.q.clear();
        AnonymousClass0606.LIZ.clear();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtDl1 = roomContextLIZLLL.Dl1()) != null) {
            interfaceC1162204ZtDl1.setValue(Boolean.FALSE);
        }
        if (!CleanScreenABUtils.useNewReset() && CleanScreenABUtils.enableNewClear(Boolean.valueOf(C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())))) {
            C06WE.LJIIJ();
        }
        ALogger.i("ScrollClear", "ClearScreenManager Destroy");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void onCreate() {
        super.onCreate();
        if (C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())) {
            MutableLiveData<AnonymousClass0639> mutableLiveData = ((C15874063h) getViewModel(C15874063h.class)).a;
            ViewProxy viewProxy = LJIIJJI();
            Intrinsics.checkNotNullParameter(viewProxy, "viewProxy");
            mutableLiveData.observe(this, new AObjectS143S0100000_3(viewProxy, 140));
            return;
        }
        if (!CleanScreenABUtils.enableNewClear(Boolean.valueOf(C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())))) {
            MutableLiveData<AnonymousClass0639> mutableLiveData2 = ((C15874063h) getViewModel(C15874063h.class)).a;
            ViewProxy viewProxy2 = LJIIJJI();
            Intrinsics.checkNotNullParameter(viewProxy2, "viewProxy");
            mutableLiveData2.observe(this, new AObjectS143S0100000_3(viewProxy2, 140));
            return;
        }
        if (CleanScreenABUtils.enableNewClear(Boolean.valueOf(C06AF.LIZ((MiddlewareBaseLayerContext) LJFF()))) && C07NN.LIZLLL(((MiddlewareBaseLayerContext) LJFF()).getDataCenter()).ch() && CleanScreenABUtils.enableIntroduceCard()) {
            boolean z = ClearScreenUtils.LIZ;
            ClearScreenUtils.LJIIJJI(3, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getPaidLiveTicketForTempWatch());
        }
        if (ClearScreenUtils.LIZ) {
            return;
        }
        ClearScreenUtils.LIZ = true;
        ((C15874063h) getViewModel(C15874063h.class)).a.observe(this, new Observer<AnonymousClass0639>() { // from class: X.06WF
            /* JADX WARN: Removed duplicated region for block: B:101:0x01f0  */
            /* JADX WARN: Removed duplicated region for block: B:159:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00c3  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x00cc  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x00da  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00e0 A[PHI: r15
              0x00e0: PHI (r15v2 com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType) = 
              (r15v0 com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType)
              (r15v3 com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType)
             binds: [B:30:0x00b1, B:28:0x00ad] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:48:0x00ed  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x0104  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x0112  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x013d  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x0151  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x015c  */
            /* JADX WARN: Removed duplicated region for block: B:97:0x01df  */
            @Override // androidx.lifecycle.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onChanged(java.lang.Object r19) {
                /*
                    Method dump skipped, instructions count: 629
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C06WF.onChanged(java.lang.Object):void");
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void beforeElementAdded(Element<?> element) {
        DataCenter dataCenter;
        Intrinsics.checkNotNullParameter(element, "element");
        MiddlewareBaseLayerContext middlewareBaseLayerContext = (MiddlewareBaseLayerContext) LJFF();
        if (middlewareBaseLayerContext != null && (dataCenter = middlewareBaseLayerContext.getDataCenter()) != null) {
            dataCenter.lambda$put$1("data_component_show_state", new C1618406Ff("state_hide", element.e.getTag(), element, 8));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = 0;
        if (event instanceof C1526305rW) {
            C06EX c06ex = this.f6963m;
            if (c06ex != null) {
                if (!((C1526305rW) event).LIZ) {
                    i = 8;
                }
                c06ex.setVisibility(i);
                return;
            }
            return;
        }
        if (event instanceof C06EV) {
            if (((C06EV) event).LIZ) {
                i = 4;
            }
            C06EX c06ex2 = this.n;
            if (c06ex2 != null) {
                c06ex2.setVisibility(i);
            }
            Iterator it = ((ArrayList) this.r).iterator();
            while (it.hasNext()) {
                ViewProxy viewProxy = (ViewProxy) it.next();
                if (viewProxy != null) {
                    viewProxy.setVisibility(i);
                }
            }
            return;
        }
        if (event instanceof AnchorSilenceEvent) {
            AnchorSilenceEvent anchorSilenceEvent = (AnchorSilenceEvent) event;
            if (LIVE_ANCHOR_APM_MONITOR_V2.INSTANCE.getValue().booleanValue()) {
                return;
            }
            if (anchorSilenceEvent.isSilence()) {
                C06EX c06ex3 = this.o;
                if (c06ex3 != null) {
                    c06ex3.setVisibility(0);
                }
                C06EX c06ex4 = this.p;
                if (c06ex4 == null) {
                    return;
                }
                c06ex4.LIZIZ(0, 0, C1539540q3Z.LIZ(67.0f), 0);
                return;
            }
            C06EX c06ex5 = this.p;
            if (c06ex5 != null) {
                c06ex5.LIZIZ(0, 0, C1539540q3Z.LIZ(12.0f), 0);
            }
            C06EX c06ex6 = this.o;
            if (c06ex6 == null) {
                return;
            }
            c06ex6.setVisibility(4);
            return;
        }
        if (!(event instanceof BarrageCleanScreenEvent) || !C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())) {
            return;
        }
        Iterator<C06FI> it2 = this.q.iterator();
        while (it2.hasNext()) {
            it2.next().onEvent(new ClearScreenEvent(((BarrageCleanScreenEvent) event).isClear()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJI(Element<?> element) {
        C06EX c06exLJII;
        String tag;
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl1;
        C078C value;
        List<String> listHc;
        String[] value2;
        C06EX c06exLJII2;
        Intrinsics.checkNotNullParameter(element, "element");
        if (!Intrinsics.areEqual(element.e, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getDragPlayerWidget()) && ((!Intrinsics.areEqual(element.e, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getChannelPageContainer()) || !C06BO.LIZ((C1567305y8) LJFF())) && (((value2 = C1614606Dt.LIZ.getValue()) == null || !ArraysKt___ArraysKt.contains(value2, element.e.getTag())) && (c06exLJII2 = element.LJII()) != null))) {
            this.q.add(new C06FI(c06exLJII2));
        }
        if (CleanScreenABUtils.enableNewClear(Boolean.valueOf(C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())))) {
            if (Intrinsics.areEqual(element.e, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getDragPlayerWidget())) {
                return;
            }
            if ((Intrinsics.areEqual(element.e, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getPortraitPublicScreen()) || Intrinsics.areEqual(element.e, C1612306Cw.LJIILJJIL) || Intrinsics.areEqual(element.e, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getChannelPageContainer())) && C06BO.LIZ((C1567305y8) LJFF())) {
                return;
            }
            if (element instanceof ContainerElement) {
                TemplateLoader<LayerContext> templateLoaderLJIIJJI = ((ContainerElement) element).LJIIJJI();
                if ((templateLoaderLJIIJJI instanceof TemplateLoader) && templateLoaderLJIIJJI != null) {
                    tag = templateLoaderLJIIJJI.LIZ(LJFF());
                } else {
                    tag = null;
                }
            } else {
                tag = element.e.getTag();
            }
            RoomContext roomContextLIZIZ = ((C1567205y7) LJFF()).LIZIZ();
            if (roomContextLIZIZ != null && (interfaceC1162704ZyIl1 = roomContextLIZIZ.Il1()) != null && (value = interfaceC1162704ZyIl1.getValue()) != null && (listHc = value.hc()) != null && CollectionsKt___CollectionsKt.contains(listHc, tag)) {
                boolean z = ClearScreenUtils.LIZ;
                ClearScreenUtils.LJIIJJI(2, element.e);
            }
            boolean z2 = ClearScreenUtils.LIZ;
            ClearScreenUtils.LJIILIIL(element, ClearScreenConst$AnimType.TRANS, false, new ALambdaS476S0200000_3(this, (Portrait2ndDelegate) element, (Element<?>) 148));
        }
        ElementType elementType = element.e;
        ContainerType containerType = C1612306Cw.LJII;
        if (!Intrinsics.areEqual(elementType, containerType) && !Intrinsics.areEqual(elementType, C1612306Cw.LJIIIIZZ) && !Intrinsics.areEqual(elementType, C1612306Cw.LJIIIZ) && !Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getPortraitShortTermOperation())) {
            if (Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getPrivateDebugInfoWidget())) {
                this.n = element.LJII();
            } else if (Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getAnchorSilenceStatus())) {
                C06EX c06exLJII3 = element.LJII();
                this.o = c06exLJII3;
                if (c06exLJII3 != null) {
                    c06exLJII3.setVisibility(4);
                }
            } else if (Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getNetSpeedMonitor())) {
                C06EX c06exLJII4 = element.LJII();
                this.p = c06exLJII4;
                ((ArrayList) this.r).add(c06exLJII4);
            } else if (Intrinsics.areEqual(elementType, C1612306Cw.LJ) || Intrinsics.areEqual(elementType, C1612306Cw.LJFF) || Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getPortraitRow2ndDiscovery()) || Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getAnchorPortraitRow2nd())) {
                ((ArrayList) this.r).add(element.LJII());
            }
        } else {
            C06EX c06exLJII5 = element.LJII();
            this.f6963m = c06exLJII5;
            if (c06exLJII5 != null) {
                AnonymousClass0606.LIZ.add(c06exLJII5);
            }
            ((ArrayList) this.r).add(element.LJII());
            if (Intrinsics.areEqual(element.e, containerType) && new SSettingKey<Boolean>() { // from class: X.06EM
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue().booleanValue() && (c06exLJII = element.LJII()) != null) {
                TimonTransmit.android_view_View_post(c06exLJII.LIZ, new C06EL(new ALambdaS528S0200000_3(this, (Portrait2ndDelegate) element, (Element<?>) 36)));
            }
        }
        DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJFF()).getDataCenter();
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_component_show_state", new C1618406Ff("state_show", element.e.getTag(), (Element) null, 12));
        }
    }
}
