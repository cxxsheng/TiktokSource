package com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom;

import X.AbstractC1443570nYm;
import X.AnonymousClass0701;
import X.C04YE;
import X.C07JV;
import X.C07JX;
import X.C07JZ;
import X.C07NN;
import X.C1528505rs;
import X.C1610470rty;
import X.C1699506eM;
import X.C1883907Ji;
import X.C1963307fo;
import X.C274780Aj3;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import X.InterfaceC1631406Kf;
import X.InterfaceC1702406ep;
import X.InterfaceC1784806s7;
import X.InterfaceC1883307Jc;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.VSOptimizeUtils;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdk.vs.model.VSRoomLog;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.TouchEventFrameLayout;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomKt;
import com.bytedance.android.livesdkapi.model.VSOptimizeConfig;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PortraitHorizontalLinkedCameraTetris extends LiveTetris implements Observer<KVData>, InterfaceC1631406Kf {
    public ViewGroup o;
    public TouchEventFrameLayout p;
    public View q;
    public VideoViewParams r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public WidgetElement f6919t;
    public WidgetElement u;
    public ManyAnimator.Controller v;
    public ManyAnimator.Controller w;
    public final CompositeDisposable x = new CompositeDisposable();
    public Disposable y;

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsJVMKt.listOf(MultiCameraPanelEvent.class);
    }

    public final C07JV LJJJJI() {
        return AnonymousClass0701.LJIJI(getDataCenter(), null);
    }

    public final DataCenter getDataCenter() {
        return ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHa;
        super.onDestroy();
        C07JV c07jvLJJJJI = LJJJJI();
        if (c07jvLJJJJI != null && (interfaceC1162204ZtHa = c07jvLJJJJI.Ha()) != null) {
            interfaceC1162204ZtHa.setValue(Boolean.FALSE);
        }
        DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        this.x.clear();
        this.s = false;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        IRoom iRoomLJ;
        InterfaceC1616790s4A<Object> interfaceC1616790s4ABE;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        if (((VSOptimizeConfig) VSOptimizeUtils.LIZ.getValue()).getMultiCamera()) {
            DataCenter dataCenter = getDataCenter();
            IRoom iRoomLJ2 = null;
            if (dataCenter != null) {
                iRoomLJ = C1883907Ji.LJ(dataCenter);
            } else {
                iRoomLJ = null;
            }
            if (!RoomKt.LIZ(iRoomLJ)) {
                DataCenter dataCenter2 = getDataCenter();
                if (dataCenter2 != null) {
                    iRoomLJ2 = C1883907Ji.LJ(dataCenter2);
                }
                if (!C1883907Ji.LIZIZ(iRoomLJ2)) {
                    InterfaceC1784806s7 interfaceC1784806s7LIZ = C07JX.LIZ(getDataCenter());
                    if (interfaceC1784806s7LIZ != null && (interfaceC1616790s4ABE = interfaceC1784806s7LIZ.bE()) != null && (publishSubjectOnEvent = interfaceC1616790s4ABE.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS91S0100000_3(this, 565))) != null) {
                        RxUtilKt.LIZIZ(disposableSubscribe, this.x);
                        return;
                    }
                    return;
                }
            }
            LJJJJIZL(true);
            return;
        }
        LJJJJIZL(true);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.04YE, X.07JY] */
    public final void LJJJIL() {
        Observable<AbstractC1443570nYm<?>> observableOnValueChanged;
        Disposable disposableSubscribe;
        Object value;
        ?? r4 = new C04YE() { // from class: X.07JY
            /* JADX WARN: Removed duplicated region for block: B:39:0x00e6  */
            @Override // X.C04YE, io.reactivex.functions.Consumer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void accept(java.lang.Object r14) {
                /*
                    r13 = this;
                    com.bytedance.android.livesdkapi.depend.model.live.IRoom r14 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r14
                    com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.PortraitHorizontalLinkedCameraTetris r2 = r13.a
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r14)
                    r2.getClass()
                    int r1 = X.C1883107Ja.LIZ(r14)
                    r0 = 2
                    r5 = 0
                    r7 = 0
                    if (r1 == r0) goto Lf2
                    boolean r1 = X.C1883707Jg.LJIIIZ(r14)
                    boolean r0 = com.bytedance.android.livesdkapi.depend.model.live.RoomKt.LIZ(r14)
                    if (r1 != 0) goto L1f
                    if (r0 == 0) goto Lf2
                L1f:
                    com.bytedance.ies.sdk.widgets.DataCenter r0 = r2.getDataCenter()
                    if (r0 == 0) goto Lf2
                    com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = X.C1883907Ji.LJ(r0)
                    if (r0 == 0) goto Lf2
                    long r0 = r0.getId()
                    java.lang.Long r0 = java.lang.Long.valueOf(r0)
                    java.lang.String r9 = r0.toString()
                    if (r9 == 0) goto Lf2
                    com.bytedance.android.livesdk.sharedpref.PluginProperty<com.bytedance.android.livesdk.model.MultiCameraUIConfig> r0 = com.bytedance.android.live.commonui.LivePluginProperties.LIVE_VS_PAID_CAMERA_UI_SHOW_CONFIG
                    java.lang.Object r8 = r0.LIZ()
                    com.bytedance.android.livesdk.model.MultiCameraUIConfig r8 = (com.bytedance.android.livesdk.model.MultiCameraUIConfig) r8
                    if (r8 == 0) goto Lf2
                    java.util.HashMap r6 = r8.getPanelAutoShowMap()
                    if (r6 == 0) goto Lf2
                    long r11 = java.lang.System.currentTimeMillis()
                    java.util.Set r0 = r6.entrySet()
                    java.util.Iterator r10 = r0.iterator()
                L55:
                    boolean r0 = r10.hasNext()
                    if (r0 == 0) goto L78
                    java.lang.Object r0 = r10.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Number r0 = (java.lang.Number) r0
                    long r0 = r0.longValue()
                    long r3 = r11 - r0
                    r1 = 604800000(0x240c8400, double:2.988109026E-315)
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 <= 0) goto L55
                    r10.remove()
                    goto L55
                L78:
                    boolean r0 = r6.containsKey(r9)
                    if (r0 == 0) goto L8a
                    com.bytedance.android.livesdk.sharedpref.PluginProperty<com.bytedance.android.livesdk.model.MultiCameraUIConfig> r0 = com.bytedance.android.live.commonui.LivePluginProperties.LIVE_VS_PAID_CAMERA_UI_SHOW_CONFIG
                    r8.setPanelAutoShowMap(r6)
                    r0.getClass()
                    X.C289910BHu.LJ(r0, r8)
                    return
                L8a:
                    java.lang.Long r0 = java.lang.Long.valueOf(r11)
                    r6.put(r9, r0)
                    com.bytedance.android.livesdk.sharedpref.PluginProperty<com.bytedance.android.livesdk.model.MultiCameraUIConfig> r0 = com.bytedance.android.live.commonui.LivePluginProperties.LIVE_VS_PAID_CAMERA_UI_SHOW_CONFIG
                    r8.setPanelAutoShowMap(r6)
                    r0.getClass()
                    X.C289910BHu.LJ(r0, r8)
                    com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.PortraitHorizontalLinkedCameraTetris r0 = r13.a
                    r0.LJJJJJ(r7)
                    com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.PortraitHorizontalLinkedCameraTetris r4 = r13.a
                    com.bytedance.ies.sdk.widgets.DataCenter r0 = r4.getDataCenter()
                    r1 = 5
                    if (r0 == 0) goto Lef
                    com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = X.C1883907Ji.LJ(r0)
                    if (r0 == 0) goto Lef
                    com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo r0 = X.C1883907Ji.LIZ(r0)
                    if (r0 == 0) goto Lef
                    com.bytedance.android.livesdkapi.depend.model.live.matchroom.MultiCameraBasicInfo r0 = r0.multiCameraBasicInfo
                    if (r0 == 0) goto Lef
                    int r0 = r0.getDefaultDisplayDuration()
                    if (r0 > 0) goto Lf0
                Lc0:
                    long r1 = (long) r1
                    java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
                    io.reactivex.Observable r1 = io.reactivex.Observable.timer(r1, r0)
                    X.0sbg r0 = com.bytedance.android.live.core.utils.rxutils.RxUtil.LIZ
                    X.0aal r0 = new X.0aal
                    r0.<init>()
                    io.reactivex.Observable r3 = r1.compose(r0)
                    kotlin.jvm.internal.ALambdaS887S0100000_3 r2 = new kotlin.jvm.internal.ALambdaS887S0100000_3
                    r0 = 878(0x36e, float:1.23E-42)
                    r2.<init>(r4, r0)
                    Y.AConsumerS91S0100000_3 r1 = new Y.AConsumerS91S0100000_3
                    r0 = 566(0x236, float:7.93E-43)
                    r1.<init>(r2, r0)
                    io.reactivex.disposables.Disposable r1 = r3.subscribe(r1)
                    if (r1 == 0) goto Lec
                    io.reactivex.disposables.CompositeDisposable r0 = r4.x
                    com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LIZIZ(r1, r0)
                    r5 = r1
                Lec:
                    r4.y = r5
                    return
                Lef:
                    r0 = 5
                Lf0:
                    r1 = r0
                    goto Lc0
                Lf2:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C07JY.accept(java.lang.Object):void");
            }
        };
        C07JV c07jvLJJJJI = LJJJJI();
        if (c07jvLJJJJI != null) {
            InterfaceC1162704Zy<?> interfaceC1162704ZyLIZJ = c07jvLJJJJI.LIZJ();
            Object obj = null;
            if (interfaceC1162704ZyLIZJ != null && (value = interfaceC1162704ZyLIZJ.getValue()) != null) {
                if (value instanceof IRoom) {
                    obj = value;
                }
                r4.accept(obj);
            } else {
                InterfaceC1162704Zy<?> interfaceC1162704ZyLIZJ2 = c07jvLJJJJI.LIZJ();
                if (interfaceC1162704ZyLIZJ2 == null || (observableOnValueChanged = interfaceC1162704ZyLIZJ2.onValueChanged()) == null || (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS886S0100000_2((C04YE) r4, (C04YE<Room>) 150), 566))) == null) {
                    return;
                }
                RxUtilKt.LIZIZ(disposableSubscribe, this.x);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d4363);
        this.o = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.z2u);
        this.p = (TouchEventFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.o2i);
        this.q = viewLIZJ;
        return viewLIZJ;
    }

    public final void LJJJJJL(VideoViewParams videoViewParams) {
        ViewGroup.LayoutParams layoutParams;
        if (Intrinsics.areEqual(this.r, videoViewParams)) {
            return;
        }
        this.r = videoViewParams;
        if (videoViewParams != null) {
            View view = this.q;
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                layoutParams.width = -1;
                layoutParams.height = -1;
            }
            ViewGroup viewGroup = this.o;
            if (viewGroup != null) {
                LayoutParamExtensionsKt.LJIIJ(viewGroup, videoViewParams.b + videoViewParams.c);
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -1882223254 && key.equals("live_render_view_params")) {
            LJJJJJL((VideoViewParams) kVData.getData(null));
        }
    }

    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof MultiCameraPanelEvent) {
            int i = C07JZ.LIZ[((MultiCameraPanelEvent) event).LIZ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    LJJJJ(true);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            LJJJJJ(true);
        }
    }

    public final void LJJJJ(boolean z) {
        String str;
        ManyAnimator.Controller controller;
        IRoom iRoomLJ;
        Disposable disposable;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHa;
        TouchEventFrameLayout touchEventFrameLayout = this.p;
        if (touchEventFrameLayout == null) {
            return;
        }
        C07JV c07jvLJJJJI = LJJJJI();
        if (c07jvLJJJJI != null && (interfaceC1162204ZtHa = c07jvLJJJJI.Ha()) != null && !interfaceC1162204ZtHa.getValue().booleanValue()) {
            return;
        }
        Disposable disposable2 = this.y;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.y) != null) {
            disposable.dispose();
        }
        HashMap map = new HashMap();
        DataCenter dataCenter = getDataCenter();
        if (dataCenter != null && (iRoomLJ = C1883907Ji.LJ(dataCenter)) != null) {
            map.putAll(VSRoomLog.LJJIL.buildVSRoomLog(iRoomLJ).LIZIZ());
        }
        if (z) {
            str = "manual";
        } else {
            str = "auto";
        }
        map.put("action_type", str);
        AnonymousClass0701.LJIIJJI().sendLog("livesdk_relevant_live_panel_close", map, C274780Aj3.class, Room.class);
        ALambdaS476S0200000_3 aLambdaS476S0200000_3 = new ALambdaS476S0200000_3(touchEventFrameLayout, this, 118);
        ManyAnimator.Companion.getClass();
        ManyAnimator.Controller controllerLIZIZ = C1963307fo.LIZIZ(aLambdaS476S0200000_3, C1610470rty.LIZ());
        this.w = controllerLIZIZ;
        if (controllerLIZIZ.LIZIZ()) {
            return;
        }
        ManyAnimator.Controller controller2 = this.v;
        if (controller2 != null && controller2.LIZIZ() && (controller = this.v) != null) {
            controller.LIZ();
        }
        ManyAnimator.Controller controller3 = this.w;
        if (controller3 != null) {
            controller3.LIZJ();
        }
    }

    public final void LJJJJIZL(boolean z) {
        InterfaceC1702406ep<Unit> interfaceC1702406epLJJIJIIJI;
        Maybe<AbstractC1443570nYm<Unit>> maybeLIZIZ;
        Disposable disposableSubscribe;
        InterfaceC1702406ep<Unit> interfaceC1702406epLJJIJIIJI2;
        C07JV c07jvLJJJJI;
        InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyLJII;
        Disposable disposableLIZIZ;
        VideoViewParams videoViewParams;
        if (this.s) {
            return;
        }
        DataCenter dataCenter = getDataCenter();
        if (dataCenter != null && (videoViewParams = (VideoViewParams) dataCenter.get("live_render_view_params", (String) null)) != null) {
            LJJJJJL(videoViewParams);
        }
        DataCenter dataCenter2 = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        if (dataCenter2 != null) {
            dataCenter2.observe("live_render_view_params", this);
        }
        View view = this.q;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIJI(view);
        }
        if (PadConfigUtils.LIZJ() && (c07jvLJJJJI = LJJJJI()) != null && (interfaceC1162704ZyLJII = c07jvLJJJJI.LJII()) != null && (disposableLIZIZ = DataContextExtensionKt.LIZIZ(interfaceC1162704ZyLJII, new ALambdaS887S0100000_3(this, 875))) != null) {
            RxUtilKt.LIZIZ(disposableLIZIZ, this.x);
        }
        if (z) {
            C07JV c07jvLJJJJI2 = LJJJJI();
            if (c07jvLJJJJI2 != null && (interfaceC1702406epLJJIJIIJI2 = c07jvLJJJJI2.LJJIJIIJI()) != null && interfaceC1702406epLJJIJIIJI2.hasValue()) {
                LJJJIL();
            } else {
                C07JV c07jvLJJJJI3 = LJJJJI();
                if (c07jvLJJJJI3 != null && (interfaceC1702406epLJJIJIIJI = c07jvLJJJJI3.LJJIJIIJI()) != null && (maybeLIZIZ = interfaceC1702406epLJJIJIIJI.LIZIZ()) != null && (disposableSubscribe = maybeLIZIZ.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 876), 566))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.x);
                }
            }
        }
        this.s = true;
    }

    public final void LJJJJJ(boolean z) {
        WidgetElement widgetElementLJJIL;
        ManyAnimator.Controller controller;
        IRoom iRoomLJ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHa;
        C07NN.LIZLLL(getDataCenter());
        PaidInteractEntry paidInteractEntry = PaidInteractEntry.CONTROL_ENTRY_COMMENT;
        C07JV c07jvLJJJJI = LJJJJI();
        if (c07jvLJJJJI != null && (interfaceC1162204ZtHa = c07jvLJJJJI.Ha()) != null && interfaceC1162204ZtHa.getValue().booleanValue()) {
            return;
        }
        Object objProvideService = VSScopeUtil.INSTANCE.provideService(InterfaceC1883307Jc.class);
        Intrinsics.checkNotNull(objProvideService);
        WidgetElement widgetElementLJJIL2 = null;
        if (((InterfaceC1883307Jc) objProvideService).LIZ()) {
            DataCenter dataCenter = getDataCenter();
            if (dataCenter != null) {
                iRoomLJ = C1883907Ji.LJ(dataCenter);
            } else {
                iRoomLJ = null;
            }
            if (RoomKt.LIZ(iRoomLJ)) {
                ToastUtil.centerToast("连麦状态下不支持切换多机位");
                return;
            }
        }
        View view = this.q;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIL(view);
        }
        TouchEventFrameLayout touchEventFrameLayout = this.p;
        if (touchEventFrameLayout != null) {
            widgetElementLJJIL = LJJIL(touchEventFrameLayout, PortraitHorizontalLinkedCameraPanel.class, false, false, new Object[]{Boolean.valueOf(z)});
        } else {
            widgetElementLJJIL = null;
        }
        this.f6919t = widgetElementLJJIL;
        ViewGroup viewGroup = this.o;
        if (viewGroup != null) {
            widgetElementLJJIL2 = LJJIL(viewGroup, MultiCameraLinkedRoomTopWidget.class, false, false, null);
        }
        this.u = widgetElementLJJIL2;
        LiveAccessibilityHelper.LJIIJJI(this.p);
        LiveAccessibilityHelper.LJIIJJI(this.o);
        TouchEventFrameLayout touchEventFrameLayout2 = this.p;
        if (touchEventFrameLayout2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(touchEventFrameLayout2);
        }
        if (this.v == null) {
            TouchEventFrameLayout touchEventFrameLayout3 = this.p;
            if (touchEventFrameLayout3 == null) {
                return;
            }
            ALambdaS476S0200000_3 aLambdaS476S0200000_3 = new ALambdaS476S0200000_3(touchEventFrameLayout3, this, 120);
            ManyAnimator.Companion.getClass();
            this.v = C1963307fo.LIZIZ(aLambdaS476S0200000_3, C1610470rty.LIZ());
        }
        ManyAnimator.Controller controller2 = this.v;
        if (controller2 != null && controller2.LIZIZ()) {
            return;
        }
        ManyAnimator.Controller controller3 = this.w;
        if (controller3 != null && controller3.LIZIZ() && (controller = this.w) != null) {
            controller.LIZ();
        }
        ManyAnimator.Controller controller4 = this.v;
        if (controller4 != null) {
            controller4.LIZJ();
        }
    }
}
