package com.bytedance.android.livesdk.tetris;

import X.AbstractC1587160rIN;
import X.C04YE;
import X.C04YG;
import X.C061G;
import X.C06TQ;
import X.C06XK;
import X.C06YQ;
import X.C07NN;
import X.C1408700meX;
import X.C1483980obx;
import X.C1528505rs;
import X.C1529205rz;
import X.C1559205wp;
import X.C1576100r0X;
import X.C1577850r3M;
import X.C1577860r3N;
import X.C1578920r55;
import X.C1586470rHG;
import X.C1586500rHJ;
import X.C1587120rIJ;
import X.C1587200rIR;
import X.C1587230rIU;
import X.C1587240rIV;
import X.C1587250rIW;
import X.C1587260rIX;
import X.C1587270rIY;
import X.C1587290rIa;
import X.C1587360rIh;
import X.C1587380rIj;
import X.C1590600rNv;
import X.C1590860rOL;
import X.C1591910rQ2;
import X.C1593530rSe;
import X.C1614140rzt;
import X.C1621630sBy;
import X.C1674706aM;
import X.C1699506eM;
import X.C1718006hL;
import X.C1808606vx;
import X.C279220AqD;
import X.C928320a9j;
import X.C944720aaB;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1575530qzc;
import X.InterfaceC1576150r0c;
import X.InterfaceC1578940r57;
import X.InterfaceC1578950r58;
import X.InterfaceC1578960r59;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579360r5n;
import X.InterfaceC1580410r7U;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1586480rHH;
import X.InterfaceC1587210rIS;
import X.InterfaceC1587280rIZ;
import X.InterfaceC1591810rPs;
import X.InterfaceC1593290rSG;
import X.InterfaceC1593430rSU;
import X.InterfaceC1631406Kf;
import X.InterfaceC1668106Yi;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC834780Wi9;
import Y.AConsumerS119S0100000_32;
import Y.AUListenerS216S0100000_32;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Message;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.event.OpenCommentPanelEvent;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.tetris.utils.TetrisOptABHelper;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PUBLIC_SCREEN_INTERCEPTOR_VIEW;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveBottomRightCardShowEvent;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.chatroom.widget.touchtrans.IMotionEventViewGroupParent;
import com.bytedance.android.livesdk.config.LIVE_WELFARE_CONFIG;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.event.ISendCommentEvent;
import com.bytedance.android.livesdk.event.SendTextEvent;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityService;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenService;
import com.bytedance.android.livesdk.interactivity.api.IQuickCommentService;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.api.commentcontrol.utils.CommentControlSwitchHelper;
import com.bytedance.android.livesdk.interactivity.api.ext.DataContextExtKt;
import com.bytedance.android.livesdk.interactivity.api.monitor.PublicScreenTraceMonitor;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.ui.PublicScreenTextMessageFrameLayout;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.TextMessageTracer;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageChangeSource;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageType;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPagerLayout;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.tetris.MoveDownMaskManager;
import com.bytedance.android.livesdk.tetris.PublicScreenTetrominoV2;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.widget.PublicScreenEdgeTransparentView;
import com.bytedance.android.livesdk.widget.opt.MeasureOptFrameLayout;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.common.jato.views.JatoOptFrameLayout;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes27.dex */
public final class PublicScreenTetrominoV2 extends LiveTetris implements Observer<KVData>, InterfaceC1631406Kf, WeakHandler.IHandler, InterfaceC834780Wi9, InterfaceC1668106Yi, InterfaceC1587210rIS {
    public WidgetElement A;
    public C1590860rOL B;
    public int C;
    public InterfaceC1578950r58 D;
    public final List<Disposable> E = new ArrayList();
    public final WeakHandler F;
    public boolean G;
    public final HashMap<String, Float> H;
    public final HashMap<String, Float> I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f6912J;
    public int K;
    public Float L;
    public boolean M;
    public final Boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final Map<PublicScreenAreaPageType, InterfaceC1580410r7U> f6913O;
    public final CompositeDisposable P;
    public boolean Q;
    public final boolean R;
    public final C1587200rIR S;
    public final Boolean T;
    public final C1587120rIJ U;
    public MoveDownMaskManager V;
    public int W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f6914X;
    public DataCenter o;
    public RoomContext p;
    public C1586500rHJ q;
    public InterfaceC1587280rIZ r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public PublicScreenEdgeTransparentView f6915t;
    public FrameLayout u;
    public PublicScreenAreaPagerLayout v;
    public InterfaceC1593430rSU w;
    public IVSPlayerService x;
    public FrameLayout y;
    public C1586470rHG z;

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris
    public final boolean recyclable() {
        return TetrisOptABHelper.INSTANCE.enableRecyclable();
    }

    @Override // X.InterfaceC834780Wi9
    public final boolean LJIJJLI() {
        if (this.R) {
            C1587200rIR c1587200rIR = this.S;
            if (c1587200rIR != null) {
                return c1587200rIR.b;
            }
            return false;
        }
        return this.f6912J;
    }

    public final InterfaceC1579360r5n LJJJJ() {
        RoomContext roomContext = this.p;
        if (roomContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataContext");
            roomContext = null;
        }
        return ChatChannelUtils.LJIIIIZZ(roomContext);
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C1587250rIW.class, C1559205wp.class, C1587230rIU.class, C1587240rIV.class});
    }

    @Override // X.InterfaceC1587210rIS
    public final boolean LIZLLL() {
        PublicScreenAreaPageType publicScreenAreaPageType;
        InterfaceC1162204Zt<C1578920r55> state;
        C1578920r55 value;
        InterfaceC1579360r5n interfaceC1579360r5nLJJJJ = LJJJJ();
        if (interfaceC1579360r5nLJJJJ != null && (state = interfaceC1579360r5nLJJJJ.getState()) != null && (value = state.getValue()) != null) {
            publicScreenAreaPageType = value.LIZ;
        } else {
            publicScreenAreaPageType = null;
        }
        if (publicScreenAreaPageType == PublicScreenAreaPageType.PublicScreen) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1587210rIS
    public final boolean LJIIZILJ() {
        PublicScreenAreaPagerLayout publicScreenAreaPagerLayout = this.v;
        if (publicScreenAreaPagerLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publicScreenAreaPager");
            publicScreenAreaPagerLayout = null;
        }
        if (publicScreenAreaPagerLayout.getPageCount() >= 2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1587210rIS
    public final boolean Ja() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIn1;
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.o;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter = null;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtIn1 = roomContextLIZLLL.In1()) != null) {
            return interfaceC1162204ZtIn1.getValue().booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC1587210rIS
    public final boolean isAnchor() {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.o;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter = null;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null) {
            return interfaceC1702306eoIsAnchor.getValue().booleanValue();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1587210rIS
    public final boolean LJIILIIL() {
        IQuickCommentService iQuickCommentService;
        PropertyOwner propertyOwnerJX;
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.o;
        DataCenter dataCenter2 = null;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter = null;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, dataCenter, 0L, 2);
        if (roomContextLIZLLL == null || (iQuickCommentService = (IQuickCommentService) ServiceManager.getService(IQuickCommentService.class)) == null) {
            return false;
        }
        DataCenter dataCenter3 = this.o;
        if (dataCenter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
        } else {
            dataCenter2 = dataCenter3;
        }
        InterfaceC1575530qzc quickCommentService = iQuickCommentService.getQuickCommentService(roomContextLIZLLL, dataCenter2);
        if (quickCommentService == null || (propertyOwnerJX = quickCommentService.jX()) == null) {
            return false;
        }
        int iIntValue = ((Number) propertyOwnerJX.c).intValue();
        InterfaceC1576150r0c.LIZ.getClass();
        if (iIntValue == 0) {
            return false;
        }
        return true;
    }

    public final boolean LJJJJLI() {
        IVSPlayerService iVSPlayerService;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        RoomContext roomContext = this.p;
        DataCenter dataCenter = null;
        if (roomContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataContext");
            roomContext = null;
        }
        if (!roomContext.LLFZ() || (iVSPlayerService = this.x) == null) {
            return false;
        }
        DataCenter dataCenter2 = this.o;
        if (dataCenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter2 = null;
        }
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(dataCenter2);
        if (iPlayerProgressServiceProvideVSProgressService == null) {
            return false;
        }
        DataCenter dataCenter3 = this.o;
        if (dataCenter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
        } else {
            dataCenter = dataCenter3;
        }
        C1718006hL c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(dataCenter);
        if (c1718006hLProvideContext == null || (interfaceC1162204ZtQl1 = c1718006hLProvideContext.ql1()) == null || !interfaceC1162204ZtQl1.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0065  */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0rIJ] */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0rIH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PublicScreenTetrominoV2() {
        /*
            r4 = this;
            r4.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r4.E = r0
            com.bytedance.android.livesdkapi.depend.handler.WeakHandler r1 = new com.bytedance.android.livesdkapi.depend.handler.WeakHandler
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            r1.<init>(r0, r4)
            java.lang.String r0 = "PublicScreenTetrominoV2_<init>_mainHandler"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r1, r0)
            com.bytedance.android.livesdkapi.depend.handler.WeakHandler r1 = (com.bytedance.android.livesdkapi.depend.handler.WeakHandler) r1
            r4.F = r1
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r4.H = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r4.I = r0
            X.0825 r0 = new com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean>() { // from class: X.0825
                static {
                    /*
                        X.0825 r0 = new X.0825
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0825) X.0825.LIZ X.0825
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass0825.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        java.lang.String r2 = "键盘弹起时公屏高度逻辑优化"
                        java.lang.Boolean r1 = java.lang.Boolean.TRUE
                        java.lang.String r0 = "live_keyboard_ps_height_opt_enable"
                        r3.<init>(r0, r2, r1, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass0825.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r4.N = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r4.f6913O = r0
            io.reactivex.disposables.CompositeDisposable r0 = new io.reactivex.disposables.CompositeDisposable
            r0.<init>()
            r4.P = r0
            X.0Ahx r3 = X.C274100Ahx.LIZ
            java.lang.Object r0 = r3.getValue()
            java.lang.String r2 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            X.0AlY r0 = (X.C276330AlY) r0
            boolean r0 = r0.LIZ()
            r1 = 0
            if (r0 != 0) goto L65
            java.lang.Object r0 = r3.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            X.0AlY r0 = (X.C276330AlY) r0
            boolean r0 = r0.LJ()
            if (r0 == 0) goto L6c
        L65:
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZ()
            if (r0 != 0) goto L6c
            r1 = 1
        L6c:
            r4.R = r1
            if (r1 == 0) goto L8e
            X.0rIR r0 = new X.0rIR
            r0.<init>(r4)
        L75:
            r4.S = r0
            X.0Aix r0 = X.C274720Aix.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r4.T = r0
            X.0rIH r1 = new X.0rIH
            r1.<init>()
            X.0rIJ r0 = new X.0rIJ
            r0.<init>(r1)
            r4.U = r0
            return
        L8e:
            r0 = 0
            goto L75
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.tetris.PublicScreenTetrominoV2.<init>():void");
    }

    public final void LJJJIL() {
        C06XK c06xkProvideVSPlayerViewControlService;
        Integer value;
        IVSPlayerService iVSPlayerService = this.x;
        if (iVSPlayerService != null) {
            DataCenter dataCenter = this.o;
            if (dataCenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter = null;
            }
            c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(dataCenter);
        } else {
            c06xkProvideVSPlayerViewControlService = null;
        }
        if (!PadConfigUtils.LIZJ() && LJJJJLI()) {
            RoomContext roomContext = this.p;
            if (roomContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataContext");
                roomContext = null;
            }
            if (roomContext.LLJJIJIIJIL()) {
                PublicScreenEdgeTransparentView publicScreenEdgeTransparentView = this.f6915t;
                if (publicScreenEdgeTransparentView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
                    publicScreenEdgeTransparentView = null;
                }
                if (publicScreenEdgeTransparentView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    if (c06xkProvideVSPlayerViewControlService != null) {
                        PlayerViewControl.KEY key = PlayerViewControl.KEY.TextMessage;
                        PublicScreenEdgeTransparentView publicScreenEdgeTransparentView2 = this.f6915t;
                        if (publicScreenEdgeTransparentView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
                            publicScreenEdgeTransparentView2 = null;
                        }
                        c06xkProvideVSPlayerViewControlService.LIZIZ(new C06YQ(0.0f, publicScreenEdgeTransparentView2, null, key, PlayerViewControl.Style.HIDE, PlayerViewControl.Type.ALPHA, false, false, true));
                        c06xkProvideVSPlayerViewControlService.setVisibilityStatus(true);
                        return;
                    }
                    return;
                }
            }
        }
        if (c06xkProvideVSPlayerViewControlService == null) {
            return;
        }
        NextLiveData<Integer> nextLiveDataLJI = c06xkProvideVSPlayerViewControlService.LJI(PlayerViewControl.KEY.TextMessage);
        if (nextLiveDataLJI != null && (value = nextLiveDataLJI.getValue()) != null && value.intValue() == 1) {
            c06xkProvideVSPlayerViewControlService.LIZ(PlayerViewControl.KEY.TextMessage, false);
        } else {
            c06xkProvideVSPlayerViewControlService.LJII(PlayerViewControl.KEY.TextMessage);
        }
        c06xkProvideVSPlayerViewControlService.LJ(PlayerViewControl.KEY.TextMessage);
    }

    public final void LJJJJL() {
        int i;
        float fFloatValue;
        float fFloatValue2;
        Iterator<String> it = this.H.keySet().iterator();
        float f = 0.0f;
        float f2 = 0.0f;
        while (it.hasNext()) {
            Float f3 = this.H.get(it.next());
            if (f3 != null) {
                fFloatValue2 = f3.floatValue();
            } else {
                fFloatValue2 = 0.0f;
            }
            f2 += fFloatValue2;
        }
        Iterator<String> it2 = this.I.keySet().iterator();
        float f4 = 0.0f;
        while (it2.hasNext()) {
            Float f5 = this.I.get(it2.next());
            if (f5 != null) {
                fFloatValue = f5.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            f4 += fFloatValue;
        }
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        PublicScreenEdgeTransparentView publicScreenEdgeTransparentView = null;
        if (f2 <= 0.0f) {
            PublicScreenEdgeTransparentView publicScreenEdgeTransparentView2 = this.f6915t;
            if (publicScreenEdgeTransparentView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
            } else {
                publicScreenEdgeTransparentView = publicScreenEdgeTransparentView2;
            }
            publicScreenEdgeTransparentView.LIZJ(0.0f, 0.0f, 0);
            return;
        }
        if (new SettingKey<Boolean>() { // from class: X.080f
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && (i = this.C) > 0) {
            f2 += i;
        }
        float fLIZJ = C1621630sBy.LIZJ(15.0f) / f2;
        if (fLIZJ <= 0.0f || fLIZJ >= 1.0f) {
            fLIZJ = 0.1f;
        }
        PublicScreenEdgeTransparentView publicScreenEdgeTransparentView3 = this.f6915t;
        if (publicScreenEdgeTransparentView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
        } else {
            publicScreenEdgeTransparentView = publicScreenEdgeTransparentView3;
        }
        publicScreenEdgeTransparentView.i = new int[]{-1, -1, 0};
        publicScreenEdgeTransparentView.j = new float[]{0.0f, 1.0f - fLIZJ, 1.0f};
        if (f4 > 0.0f) {
            f = f4;
        }
        publicScreenEdgeTransparentView.LIZJ(f2, f, 1);
        publicScreenEdgeTransparentView.LIZLLL();
        publicScreenEdgeTransparentView.invalidate();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        WeakReference<IMotionEventViewGroupParent> weakReference;
        IMotionEventViewGroupParent iMotionEventViewGroupParent;
        super.onDestroy();
        Iterator it = ((ArrayList) this.E).iterator();
        while (it.hasNext()) {
            Disposable disposable = (Disposable) it.next();
            if (!disposable.isDisposed()) {
                disposable.dispose();
            }
        }
        ((ArrayList) this.E).clear();
        this.P.clear();
        this.Q = false;
        C1587200rIR c1587200rIR = this.S;
        View view = null;
        if (c1587200rIR != null && (weakReference = C279220AqD.LIZ().LIZ.get("key_live_room_vp_container")) != null && (iMotionEventViewGroupParent = weakReference.get()) != null) {
            iMotionEventViewGroupParent.unregisterDispatchTouchEventListener(c1587200rIR);
        }
        if (!this.G) {
            return;
        }
        this.G = false;
        InterfaceC1587280rIZ interfaceC1587280rIZ = this.r;
        if (interfaceC1587280rIZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textMessageAdjuster");
            interfaceC1587280rIZ = null;
        }
        interfaceC1587280rIZ.unloadModel();
        this.A = null;
        this.B = null;
        C1591910rQ2.LIZ.remove("WelfareCardShow");
        PublicScreenEdgeTransparentView publicScreenEdgeTransparentView = this.f6915t;
        if (publicScreenEdgeTransparentView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
            publicScreenEdgeTransparentView = null;
        }
        publicScreenEdgeTransparentView.setPublicScreenTouchInterceptor(null);
        PublicScreenAreaPagerLayout publicScreenAreaPagerLayout = this.v;
        if (publicScreenAreaPagerLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publicScreenAreaPager");
            publicScreenAreaPagerLayout = null;
        }
        publicScreenAreaPagerLayout.setSwitchListener(null);
        View view2 = this.s;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerView");
        } else {
            view = view2;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.szs);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        MoveDownMaskManager moveDownMaskManager = this.V;
        if (moveDownMaskManager != null) {
            moveDownMaskManager.a.removeObserver(moveDownMaskManager);
            QmiHandler.removeMessages2(moveDownMaskManager.b, 1003);
            QmiHandler.removeCallbacks2(moveDownMaskManager.b, moveDownMaskManager.l);
            QmiHandler.removeCallbacks2(moveDownMaskManager.b, moveDownMaskManager.j);
        }
    }

    /* JADX WARN: Type inference failed for: r0v83, types: [X.0rHJ] */
    /* JADX WARN: Type inference failed for: r1v15, types: [X.04YE, X.0rII] */
    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        InterfaceC1591810rPs roomDataContext;
        int iLJIIIIZZ;
        WeakReference<IMotionEventViewGroupParent> weakReference;
        IMotionEventViewGroupParent iMotionEventViewGroupParent;
        InterfaceC1162204Zt interfaceC1162204Zt;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt interfaceC1162204Zt2;
        Observable observableOnValueChanged2;
        Disposable disposableSubscribe2;
        InterfaceC1162204Zt<C1578920r55> state;
        C1578920r55 value;
        InterfaceC1579360r5n interfaceC1579360r5nLJJJJ;
        Disposable disposableLIZ;
        PublicScreenTextMessageFrameLayout publicScreenTextMessageFrameLayout;
        PublicScreenTextMessageFrameLayout publicScreenTextMessageFrameLayout2;
        InterfaceC1162204Zt<C1578920r55> state2;
        Observable<C1578920r55> observableOnValueChanged3;
        Disposable disposableSubscribe3;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        Observable<Boolean> observableOnValueChanged4;
        Disposable disposableSubscribe4;
        Observable<Integer> observableOnValueChanged5;
        Observable<Integer> observableObserveOn;
        Disposable disposableSubscribe5;
        InterfaceC1162704Zy<ViewGroup> interfaceC1162704ZyTi1;
        DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, dataCenter, 0L, 2);
        if (dataCenter != null && roomContextLIZLLL != null) {
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            RoomContext roomContext = null;
            if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(roomContextLIZLLL)) != null) {
                this.o = dataCenter;
                this.p = roomContextLIZLLL;
                if (PublicScreenABHelper.LJJIJL) {
                    this.V = new MoveDownMaskManager(dataCenter, this.F);
                }
                RoomContext roomContext2 = this.p;
                if (roomContext2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataContext");
                    roomContext2 = null;
                }
                InterfaceC1583400rCJ interfaceC1583400rCJLIZJ = C1674706aM.LIZJ(roomContext2);
                if (interfaceC1583400rCJLIZJ != null && (interfaceC1162704ZyTi1 = interfaceC1583400rCJLIZJ.Ti1()) != null) {
                    FrameLayout frameLayout = this.u;
                    if (frameLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("hotMessageContainer");
                        frameLayout = null;
                    }
                    interfaceC1162704ZyTi1.setValue(frameLayout);
                }
                IPublicScreenService iPublicScreenService = (IPublicScreenService) ServiceManager.LJIIJ(IPublicScreenService.class);
                DataCenter dataCenter2 = this.o;
                if (dataCenter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                    dataCenter2 = null;
                }
                InterfaceC1593430rSU interfaceC1593430rSUCreateIInteractUIDelegate = iPublicScreenService.createIInteractUIDelegate(roomDataContext, dataCenter2);
                this.w = interfaceC1593430rSUCreateIInteractUIDelegate;
                if (interfaceC1593430rSUCreateIInteractUIDelegate == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("page");
                    interfaceC1593430rSUCreateIInteractUIDelegate = null;
                }
                InterfaceC1162204Zt<Integer> interfaceC1162204ZtSM = interfaceC1593430rSUCreateIInteractUIDelegate.sM();
                if (interfaceC1162204ZtSM != null && (observableOnValueChanged5 = interfaceC1162204ZtSM.onValueChanged()) != null && (observableObserveOn = observableOnValueChanged5.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe5 = observableObserveOn.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 962), 426))) != null) {
                    ((ArrayList) this.E).add(disposableSubscribe5);
                }
                RoomContext roomContext3 = this.p;
                if (roomContext3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataContext");
                    roomContext3 = null;
                }
                if (roomContext3.On1().getValue().booleanValue()) {
                    LJ(C1587290rIa.LIZIZ, true);
                }
                DataCenter dataCenter3 = this.o;
                if (dataCenter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                    dataCenter3 = null;
                }
                dataCenter3.observe("cmd_live_request_text_message_height_change", this, true);
                dataCenter3.observe("data_paid_live_ticket_card_show", this);
                dataCenter3.observe("data_feedback_bottom_right_card_show", this);
                dataCenter3.observe("data_live_welfare_component_show", this);
                dataCenter3.observe("data_audience_talk_room_match_screen", this);
                dataCenter3.observe("data_common_talk_room_match_screen", this);
                dataCenter3.observe("data_adjust_public_screen_for_subtitle", this);
                dataCenter3.observe("data_live_bottom_right_card_show", this);
                dataCenter3.observe("cmd_live_audio_room_request_text_message_height_change", this);
                dataCenter3.observe("cmd_multi_state_change", this);
                dataCenter3.observe("cmd_multi_room_pk_state_change", this, true);
                dataCenter3.observe("data_transparent_mask_size", this);
                dataCenter3.observe("data_transparent_mask_vertical_start", this);
                dataCenter3.observe("cmd_anchor_audio_fold_screen", this);
                dataCenter3.observe("data_common_casting_show", this);
                dataCenter3.observe("data_enter_room_guide_anim_finish", this);
                dataCenter3.observe("cmd_change_interactivity_component_visibility", this);
                this.x = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
                DataCenter dataCenter4 = this.o;
                if (dataCenter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                    dataCenter4 = null;
                }
                Boolean bool = Boolean.FALSE;
                Boolean bool2 = (Boolean) ((Pair) dataCenter4.get("data_broadcast_stream_size_adjusted", (String) Pair.create(bool, bool))).second;
                if (bool2.booleanValue()) {
                    iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070dac);
                } else if (PadConfigUtils.LIZJ() && !bool2.booleanValue()) {
                    iLJIIIIZZ = C1621630sBy.LJIIIIZZ(C1808606vx.LIZ(bool2)) + C1621630sBy.LIZJ(12.0f);
                } else {
                    iLJIIIIZZ = C1621630sBy.LJIIIIZZ(C1808606vx.LIZ(bool2));
                }
                PublicScreenEdgeTransparentView publicScreenEdgeTransparentView = this.f6915t;
                if (publicScreenEdgeTransparentView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
                    publicScreenEdgeTransparentView = null;
                }
                LayoutParamExtensionsKt.LJIIJJI(publicScreenEdgeTransparentView, iLJIIIIZZ);
                LJJJIL();
                IVSPlayerService iVSPlayerService = this.x;
                if (iVSPlayerService != null) {
                    DataCenter dataCenter5 = this.o;
                    if (dataCenter5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                        dataCenter5 = null;
                    }
                    IPlayerProgressService iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(dataCenter5);
                    if (iPlayerProgressServiceProvideVSProgressService != null) {
                        DataCenter dataCenter6 = this.o;
                        if (dataCenter6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                            dataCenter6 = null;
                        }
                        C1718006hL c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(dataCenter6);
                        if (c1718006hLProvideContext != null && (interfaceC1162204ZtQl1 = c1718006hLProvideContext.ql1()) != null && (observableOnValueChanged4 = interfaceC1162204ZtQl1.onValueChanged()) != null && (disposableSubscribe4 = observableOnValueChanged4.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 963), 426))) != null) {
                            ((ArrayList) this.E).add(disposableSubscribe4);
                        }
                    }
                }
                ?? r1 = new C04YE() { // from class: X.0rII
                    @Override // X.C04YE, io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        PublicScreenTetrominoV2 publicScreenTetrominoV2;
                        IVSPlayerService iVSPlayerService2;
                        if (PadConfigUtils.LIZJ() && this.a.LJJJJLI() && (iVSPlayerService2 = (publicScreenTetrominoV2 = this.a).x) != null) {
                            DataCenter dataCenter7 = publicScreenTetrominoV2.o;
                            PublicScreenEdgeTransparentView publicScreenEdgeTransparentView2 = null;
                            if (dataCenter7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                                dataCenter7 = null;
                            }
                            C06XK c06xkProvideVSPlayerViewControlService = iVSPlayerService2.provideVSPlayerViewControlService(dataCenter7);
                            if (c06xkProvideVSPlayerViewControlService != null) {
                                PublicScreenTetrominoV2 publicScreenTetrominoV22 = this.a;
                                PlayerViewControl.KEY key = PlayerViewControl.KEY.TextMessage;
                                PublicScreenEdgeTransparentView publicScreenEdgeTransparentView3 = publicScreenTetrominoV22.f6915t;
                                if (publicScreenEdgeTransparentView3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
                                } else {
                                    publicScreenEdgeTransparentView2 = publicScreenEdgeTransparentView3;
                                }
                                c06xkProvideVSPlayerViewControlService.LIZIZ(new C06YQ(0.0f, publicScreenEdgeTransparentView2, publicScreenTetrominoV22, key, PlayerViewControl.Style.HIDE, PlayerViewControl.Type.ALPHA, true, false, true));
                            }
                        }
                    }
                };
                RoomContext roomContext4 = this.p;
                if (roomContext4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataContext");
                    roomContext4 = null;
                }
                Room value2 = roomContext4.getInteractionDataPrepared().getValue();
                if (value2 != null) {
                    r1.accept(value2);
                } else {
                    RoomContext roomContext5 = this.p;
                    if (roomContext5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dataContext");
                        roomContext5 = null;
                    }
                    roomContext5.getInteractionDataPrepared().onValueChanged().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS886S0100000_2((C04YE) r1, (C04YE<Room>) 149), 426));
                }
                LJJJI(C1577860r3N.class, new PublicScreenTetrominoV2$initEvent$1(this));
                LJJJI(C1587360rIh.class, new PublicScreenTetrominoV2$initEvent$2(this));
                LJJJI(C1483980obx.class, new PublicScreenTetrominoV2$initEvent$3(this));
                LJJJI(ISendCommentEvent.class, new PublicScreenTetrominoV2$initEvent$4(this));
                LJJJI(OpenCommentPanelEvent.class, new PublicScreenTetrominoV2$initEvent$5(this));
                LJJJI(C1587250rIW.class, new PublicScreenTetrominoV2$initEvent$6(this));
                if (PadConfigUtils.LIZJ()) {
                    RoomContext roomContext6 = this.p;
                    if (roomContext6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dataContext");
                        roomContext6 = null;
                    }
                    Disposable disposableSubscribe6 = roomContext6.mm1().onValueChanged().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 961), 426));
                    if (disposableSubscribe6 != null) {
                        ((ArrayList) this.E).add(disposableSubscribe6);
                    }
                }
                this.G = true;
                this.q = new InterfaceC1593290rSG() { // from class: X.0rHJ
                    public C1593310rSI LIZ;

                    @Override // X.InterfaceC1593290rSG
                    public final int LIZ() {
                        PublicScreenEdgeTransparentView publicScreenEdgeTransparentView2 = this.LIZIZ.f6915t;
                        if (publicScreenEdgeTransparentView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
                            publicScreenEdgeTransparentView2 = null;
                        }
                        ViewGroup.LayoutParams layoutParams = publicScreenEdgeTransparentView2.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        return ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                    }

                    @Override // X.InterfaceC1593290rSG
                    public final int LIZJ() {
                        PublicScreenEdgeTransparentView publicScreenEdgeTransparentView2 = this.LIZIZ.f6915t;
                        if (publicScreenEdgeTransparentView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
                            publicScreenEdgeTransparentView2 = null;
                        }
                        ViewGroup.LayoutParams layoutParams = publicScreenEdgeTransparentView2.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        return ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                    }

                    @Override // X.InterfaceC1593290rSG
                    public final void LJ() {
                        PublicScreenEdgeTransparentView publicScreenEdgeTransparentView2 = this.LIZIZ.f6915t;
                        PublicScreenEdgeTransparentView publicScreenEdgeTransparentView3 = null;
                        if (publicScreenEdgeTransparentView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
                            publicScreenEdgeTransparentView2 = null;
                        }
                        ViewGroup.LayoutParams layoutParams = publicScreenEdgeTransparentView2.getLayoutParams();
                        PublicScreenEdgeTransparentView publicScreenEdgeTransparentView4 = this.LIZIZ.f6915t;
                        if (publicScreenEdgeTransparentView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
                        } else {
                            publicScreenEdgeTransparentView3 = publicScreenEdgeTransparentView4;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(publicScreenEdgeTransparentView3, layoutParams);
                    }

                    @Override // X.InterfaceC1593290rSG
                    public final int getBottomMargin() {
                        PublicScreenEdgeTransparentView publicScreenEdgeTransparentView2 = this.LIZIZ.f6915t;
                        if (publicScreenEdgeTransparentView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
                            publicScreenEdgeTransparentView2 = null;
                        }
                        ViewGroup.LayoutParams layoutParams = publicScreenEdgeTransparentView2.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        return ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                    }

                    @Override // X.InterfaceC1593290rSG
                    public final int getHeight() {
                        C1593310rSI c1593310rSI = this.LIZ;
                        if (c1593310rSI != null) {
                            return c1593310rSI.LIZ;
                        }
                        PublicScreenEdgeTransparentView publicScreenEdgeTransparentView2 = this.LIZIZ.f6915t;
                        if (publicScreenEdgeTransparentView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
                            publicScreenEdgeTransparentView2 = null;
                        }
                        return publicScreenEdgeTransparentView2.getLayoutParams().height;
                    }

                    @Override // X.InterfaceC1593290rSG
                    public final int getWidth() {
                        PublicScreenEdgeTransparentView publicScreenEdgeTransparentView2 = this.LIZIZ.f6915t;
                        if (publicScreenEdgeTransparentView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
                            publicScreenEdgeTransparentView2 = null;
                        }
                        return publicScreenEdgeTransparentView2.getLayoutParams().width;
                    }

                    @Override // X.InterfaceC1593290rSG
                    public final void LIZIZ(int i) {
                        PublicScreenEdgeTransparentView publicScreenEdgeTransparentView2 = this.LIZIZ.f6915t;
                        if (publicScreenEdgeTransparentView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
                            publicScreenEdgeTransparentView2 = null;
                        }
                        ViewGroup.LayoutParams layoutParams = publicScreenEdgeTransparentView2.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i;
                    }

                    @Override // X.InterfaceC1593290rSG
                    public final void LJFF(int i) {
                        PublicScreenEdgeTransparentView publicScreenEdgeTransparentView2 = this.LIZIZ.f6915t;
                        if (publicScreenEdgeTransparentView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
                            publicScreenEdgeTransparentView2 = null;
                        }
                        ViewGroup.LayoutParams layoutParams = publicScreenEdgeTransparentView2.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i;
                    }

                    @Override // X.InterfaceC1593290rSG
                    public final void LJII(int i) {
                        PublicScreenEdgeTransparentView publicScreenEdgeTransparentView2 = this.LIZIZ.f6915t;
                        if (publicScreenEdgeTransparentView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
                            publicScreenEdgeTransparentView2 = null;
                        }
                        ViewGroup.LayoutParams layoutParams = publicScreenEdgeTransparentView2.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i;
                    }

                    @Override // X.InterfaceC1593290rSG
                    public final void setWidth(int i) {
                        PublicScreenEdgeTransparentView publicScreenEdgeTransparentView2 = this.LIZIZ.f6915t;
                        if (publicScreenEdgeTransparentView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
                            publicScreenEdgeTransparentView2 = null;
                        }
                        publicScreenEdgeTransparentView2.getLayoutParams().width = i;
                    }

                    @Override // X.InterfaceC1593290rSG
                    public final void LJI(int i) {
                        PublicScreenTetrominoV2 publicScreenTetrominoV2 = this.LIZIZ;
                        if (publicScreenTetrominoV2.K != i) {
                            publicScreenTetrominoV2.K = i;
                            MoveDownMaskManager moveDownMaskManager = publicScreenTetrominoV2.V;
                            if (moveDownMaskManager != null && moveDownMaskManager.c != i) {
                                moveDownMaskManager.c = i;
                                moveDownMaskManager.LIZJ(MoveDownMaskManager.UpdateSource.MaxMaskLengthChange);
                            }
                            DataCenter dataCenter7 = this.LIZIZ.o;
                            if (dataCenter7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                                dataCenter7 = null;
                            }
                            dataCenter7.lambda$put$1("DATA_PUBLIC_SCREEN_OVERLAPPING_HEIGHT", Integer.valueOf(i));
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:35:0x00fb  */
                    @Override // X.InterfaceC1593290rSG
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZLLL(X.C1593310rSI r8) {
                        /*
                            Method dump skipped, instructions count: 269
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1586500rHJ.LIZLLL(X.0rSI):void");
                    }
                };
                IInteractivityService iInteractivityService = (IInteractivityService) ServiceManager.LJIIJ(IInteractivityService.class);
                DataCenter dataCenter7 = this.o;
                if (dataCenter7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                    dataCenter7 = null;
                }
                RoomContext roomContext7 = this.p;
                if (roomContext7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataContext");
                    roomContext7 = null;
                }
                InterfaceC1593430rSU interfaceC1593430rSU = this.w;
                if (interfaceC1593430rSU == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("page");
                    interfaceC1593430rSU = null;
                }
                C1586500rHJ c1586500rHJ = this.q;
                if (c1586500rHJ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publicScreenContainer");
                    c1586500rHJ = null;
                }
                InterfaceC1587280rIZ interfaceC1587280rIZCreatePublicScreenAdjuster = iInteractivityService.createPublicScreenAdjuster(dataCenter7, roomContext7, interfaceC1593430rSU, c1586500rHJ);
                this.r = interfaceC1587280rIZCreatePublicScreenAdjuster;
                if (interfaceC1587280rIZCreatePublicScreenAdjuster == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textMessageAdjuster");
                    interfaceC1587280rIZCreatePublicScreenAdjuster = null;
                }
                DataCenter dataCenter8 = this.o;
                if (dataCenter8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                    dataCenter8 = null;
                }
                interfaceC1587280rIZCreatePublicScreenAdjuster.LJJJJJ(dataCenter8);
                PublicScreenEdgeTransparentView publicScreenEdgeTransparentView2 = this.f6915t;
                if (publicScreenEdgeTransparentView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
                    publicScreenEdgeTransparentView2 = null;
                }
                ViewGroup.LayoutParams layoutParams = publicScreenEdgeTransparentView2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                ((RelativeLayout.LayoutParams) layoutParams).addRule(12);
                PublicScreenAreaPagerLayout publicScreenAreaPagerLayout = this.v;
                if (publicScreenAreaPagerLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publicScreenAreaPager");
                    publicScreenAreaPagerLayout = null;
                }
                publicScreenAreaPagerLayout.setEnableSmoothScroll(false);
                PublicScreenAreaPagerLayout publicScreenAreaPagerLayout2 = this.v;
                if (publicScreenAreaPagerLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publicScreenAreaPager");
                    publicScreenAreaPagerLayout2 = null;
                }
                publicScreenAreaPagerLayout2.setPagerTabVisible(false);
                PublicScreenAreaPagerLayout publicScreenAreaPagerLayout3 = this.v;
                if (publicScreenAreaPagerLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publicScreenAreaPager");
                    publicScreenAreaPagerLayout3 = null;
                }
                InterfaceC1586480rHH interfaceC1586480rHH = new InterfaceC1586480rHH() { // from class: X.0rIM
                    @Override // X.InterfaceC1586480rHH
                    public final LiveTetris LIZ() {
                        return this.LIZ;
                    }

                    @Override // X.InterfaceC1586480rHH
                    public final DataCenter getDataCenter() {
                        DataCenter dataCenter9 = this.LIZ.o;
                        if (dataCenter9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                            return null;
                        }
                        return dataCenter9;
                    }

                    @Override // X.InterfaceC1586480rHH
                    public final Context getActivity() {
                        View view = this.LIZ.s;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("containerView");
                            view = null;
                        }
                        Context context = view.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        return context;
                    }
                };
                publicScreenAreaPagerLayout3.getClass();
                publicScreenAreaPagerLayout3.c = interfaceC1586480rHH;
                C1586470rHG c1586470rHG = new C1586470rHG();
                this.z = c1586470rHG;
                PublicScreenAreaPagerLayout publicScreenAreaPagerLayout4 = this.v;
                if (publicScreenAreaPagerLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publicScreenAreaPager");
                    publicScreenAreaPagerLayout4 = null;
                }
                publicScreenAreaPagerLayout4.LJII(c1586470rHG);
                PublicScreenAreaPagerLayout publicScreenAreaPagerLayout5 = this.v;
                if (publicScreenAreaPagerLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publicScreenAreaPager");
                    publicScreenAreaPagerLayout5 = null;
                }
                publicScreenAreaPagerLayout5.setSwitchListener(new InterfaceC1578940r57() { // from class: X.0r7R
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:13:0x002c A[PHI: r0
                      0x002c: PHI (r0v36 X.0r5V) = (r0v9 X.0r5V), (r0v41 X.0r5V) binds: [B:47:0x00dc, B:12:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // X.InterfaceC1578940r57
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(X.InterfaceC1578960r59 r7) {
                        /*
                            r6 = this;
                            java.lang.String r0 = "currentPage"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                            com.bytedance.android.livesdk.tetris.PublicScreenTetrominoV2 r0 = r6.LIZ
                            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r0.p
                            java.lang.String r1 = "dataContext"
                            r3 = 0
                            if (r0 != 0) goto L12
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                            r0 = r3
                        L12:
                            X.0r5D r0 = com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils.LIZIZ(r0)
                            if (r0 == 0) goto Lc8
                            com.bytedance.android.live.core.arch.mvvm.PropertyOwner r0 = r0.x3()
                            if (r0 == 0) goto Lc8
                            T r0 = r0.c
                            X.0nYm r0 = (X.AbstractC1443570nYm) r0
                            if (r0 == 0) goto Lc8
                            java.lang.Object r0 = X.C1579790r6U.LIZIZ(r0)
                            X.0r5V r0 = (X.InterfaceC1579180r5V) r0
                            if (r0 == 0) goto Lc8
                        L2c:
                            long r1 = r0.getChannelId()
                        L30:
                            com.bytedance.android.livesdk.tetris.PublicScreenTetrominoV2 r0 = r6.LIZ
                            X.0r5n r5 = r0.LJJJJ()
                            if (r5 == 0) goto L41
                            com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageType r4 = r7.getPageType()
                            com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageChangeSource r0 = com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageChangeSource.Manual
                            r5.DQ(r4, r1, r0)
                        L41:
                            java.lang.Boolean r0 = X.C1917407Wf.LJFF
                            boolean r0 = r0.booleanValue()
                            if (r0 == 0) goto L7f
                            com.bytedance.android.livesdk.tetris.PublicScreenTetrominoV2 r0 = r6.LIZ
                            boolean r0 = r0.isAnchor()
                            if (r0 == 0) goto L7f
                            com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageType r1 = r7.getPageType()
                            com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageType r0 = com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageType.ChatChannel
                            if (r1 != r0) goto Lba
                            com.bytedance.android.livesdk.tetris.PublicScreenTetrominoV2 r0 = r6.LIZ
                            boolean r0 = r0.Q
                            if (r0 != 0) goto L72
                            X.078V r2 = X.C1673506aA.LJFF()
                            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r1 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.CHANNEL_COMMENT
                            X.06vA r0 = new X.06vA
                            r0.<init>()
                            r2.LIZJ(r0, r1)
                            com.bytedance.android.livesdk.tetris.PublicScreenTetrominoV2 r1 = r6.LIZ
                            r0 = 1
                            r1.Q = r0
                        L72:
                            X.078V r1 = X.C1673506aA.LJFF()
                            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.CHANNEL_COMMENT
                            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton r0 = r0.extended()
                            r1.LIZ(r0)
                        L7f:
                            com.bytedance.android.livesdk.tetris.PublicScreenTetrominoV2 r0 = r6.LIZ
                            com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPagerLayout r0 = r0.v
                            java.lang.String r1 = "publicScreenAreaPager"
                            if (r0 != 0) goto L8b
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                            r0 = r3
                        L8b:
                            android.content.Context r0 = r0.getContext()
                            boolean r0 = com.bytedance.android.livesdk.LiveAccessibilityHelper.LJIIIZ(r0)
                            if (r0 == 0) goto Lb7
                            java.lang.String r2 = r7.LLLZI()
                            if (r2 == 0) goto Lb7
                            com.bytedance.android.livesdk.tetris.PublicScreenTetrominoV2 r0 = r6.LIZ
                            com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPagerLayout r0 = r0.v
                            if (r0 != 0) goto Lb8
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                        La4:
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "已切换"
                            r1.append(r0)
                            r1.append(r2)
                            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                            com.bytedance.android.livesdk.LiveAccessibilityHelper.LJFF(r3, r0)
                        Lb7:
                            return
                        Lb8:
                            r3 = r0
                            goto La4
                        Lba:
                            X.078V r1 = X.C1673506aA.LJFF()
                            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.CHANNEL_COMMENT
                            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton r0 = r0.extended()
                            r1.LJ(r0)
                            goto L7f
                        Lc8:
                            com.bytedance.android.livesdk.tetris.PublicScreenTetrominoV2 r0 = r6.LIZ
                            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r0.p
                            if (r0 != 0) goto Ld2
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                            r0 = r3
                        Ld2:
                            X.0r5D r0 = com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils.LIZIZ(r0)
                            if (r0 == 0) goto Le0
                            X.0r5V r0 = r0.IR()
                            if (r0 == 0) goto Le0
                            goto L2c
                        Le0:
                            r1 = 0
                            goto L30
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1580380r7R.LIZ(X.0r59):void");
                    }
                });
                InterfaceC1579360r5n interfaceC1579360r5nLJJJJ2 = LJJJJ();
                if (interfaceC1579360r5nLJJJJ2 != null && (state2 = interfaceC1579360r5nLJJJJ2.getState()) != null && (observableOnValueChanged3 = state2.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged3.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 968), 426))) != null) {
                    ((ArrayList) this.E).add(disposableSubscribe3);
                }
                if (this.T.booleanValue()) {
                    if (LiveConfigSettingKeysCollection$LIVE_PUBLIC_SCREEN_INTERCEPTOR_VIEW.INSTANCE.getValue().booleanValue()) {
                        C1586470rHG c1586470rHG2 = this.z;
                        if (c1586470rHG2 != null) {
                            FrameLayout frameLayout2 = c1586470rHG2.LIZJ;
                            if ((frameLayout2 instanceof PublicScreenTextMessageFrameLayout) && (publicScreenTextMessageFrameLayout2 = (PublicScreenTextMessageFrameLayout) frameLayout2) != null) {
                                publicScreenTextMessageFrameLayout2.setPublicScreenTouchInterceptorCache(this);
                            }
                        }
                    } else {
                        C1586470rHG c1586470rHG3 = this.z;
                        if (c1586470rHG3 != null) {
                            FrameLayout frameLayout3 = c1586470rHG3.LIZJ;
                            if ((frameLayout3 instanceof PublicScreenTextMessageFrameLayout) && (publicScreenTextMessageFrameLayout = (PublicScreenTextMessageFrameLayout) frameLayout3) != null) {
                                publicScreenTextMessageFrameLayout.setPublicScreenTouchInterceptor(this);
                            }
                        }
                    }
                } else {
                    PublicScreenEdgeTransparentView publicScreenEdgeTransparentView3 = this.f6915t;
                    if (publicScreenEdgeTransparentView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
                        publicScreenEdgeTransparentView3 = null;
                    }
                    publicScreenEdgeTransparentView3.setPublicScreenTouchInterceptor(this);
                }
                RoomContext roomContext8 = this.p;
                if (roomContext8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataContext");
                    roomContext8 = null;
                }
                InterfaceC1702406ep<InterfaceC1579000r5D> interfaceC1702406epLJIILL = ChatChannelUtils.LJIILL(roomContext8);
                if (interfaceC1702406epLJIILL != null && (disposableLIZ = DataContextExtKt.LIZ(interfaceC1702406epLJIILL, new ALambdaS916S0100000_32(this, 967))) != null) {
                    ((ArrayList) this.E).add(disposableLIZ);
                }
                InterfaceC1579360r5n interfaceC1579360r5nLJJJJ3 = LJJJJ();
                if (interfaceC1579360r5nLJJJJ3 != null && (state = interfaceC1579360r5nLJJJJ3.getState()) != null && (value = state.getValue()) != null && !LJJJJJ(value) && (interfaceC1579360r5nLJJJJ = LJJJJ()) != null) {
                    interfaceC1579360r5nLJJJJ.Ge1(PublicScreenAreaPageChangeSource.PageInvalid);
                }
                if (C06TQ.LIZ().booleanValue()) {
                    DataCenter dataCenter9 = this.o;
                    if (dataCenter9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                        dataCenter9 = null;
                    }
                    if (!DataCenterExtensionsKt.isAnchor(dataCenter9, false) && !LIVE_WELFARE_CONFIG.INSTANCE.getValue().isWelfareCardBottomRight()) {
                        this.A = null;
                        FrameLayout frameLayout4 = this.y;
                        if (frameLayout4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("welfareProjectCardContainer");
                            frameLayout4 = null;
                        }
                        this.B = new C1590860rOL(frameLayout4, new ALambdaS863S0100000_32(this, 371), new ALambdaS863S0100000_32(this, 372));
                    }
                }
                Boolean value3 = new SettingKey<Boolean>() { // from class: X.080B
                    {
                        Boolean bool3 = Boolean.FALSE;
                    }
                }.getValue();
                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                if (value3.booleanValue()) {
                    this.F.post(new Runnable() { // from class: X.0rIO
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC1587280rIZ interfaceC1587280rIZ = this.a.r;
                            if (interfaceC1587280rIZ == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("textMessageAdjuster");
                                interfaceC1587280rIZ = null;
                            }
                            interfaceC1587280rIZ.LJIJJ();
                        }
                    });
                } else {
                    InterfaceC1587280rIZ interfaceC1587280rIZ = this.r;
                    if (interfaceC1587280rIZ == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("textMessageAdjuster");
                        interfaceC1587280rIZ = null;
                    }
                    interfaceC1587280rIZ.LJIJJ();
                }
                C1587380rIj.LIZ.LIZJ("change wh by attach tetris");
                C1593530rSe.A.getClass();
                C1593530rSe c1593530rSeLIZ = C061G.LIZ();
                if (c1593530rSeLIZ != null && (interfaceC1162204Zt2 = (InterfaceC1162204Zt) c1593530rSeLIZ.r.LIZ(c1593530rSeLIZ, C1593530rSe.B[16])) != null && (observableOnValueChanged2 = interfaceC1162204Zt2.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 964), 426))) != null) {
                    ((ArrayList) this.E).add(disposableSubscribe2);
                }
                C1593530rSe c1593530rSeLIZ2 = C061G.LIZ();
                if (c1593530rSeLIZ2 != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) c1593530rSeLIZ2.s.LIZ(c1593530rSeLIZ2, C1593530rSe.B[17])) != null && (observableOnValueChanged = interfaceC1162204Zt.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 965), 426))) != null) {
                    ((ArrayList) this.E).add(disposableSubscribe);
                }
                C1587200rIR c1587200rIR = this.S;
                if (c1587200rIR != null && (weakReference = C279220AqD.LIZ().LIZ.get("key_live_room_vp_container")) != null && (iMotionEventViewGroupParent = weakReference.get()) != null) {
                    iMotionEventViewGroupParent.registerDispatchTouchEventListener(c1587200rIR);
                }
                RoomContext roomContext9 = this.p;
                if (roomContext9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataContext");
                    roomContext9 = null;
                }
                if (roomContext9.isAnchor().getValue().booleanValue() && C1408700meX.LIZ.getValue().booleanValue()) {
                    PluginProperty<Long> pluginProperty = CommentControlSwitchHelper.LIZ;
                    RoomContext roomContext10 = this.p;
                    if (roomContext10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dataContext");
                    } else {
                        roomContext = roomContext10;
                    }
                    CommentControlSwitchHelper.LIZIZ(roomContext.getRoom().getValue().getRoomId());
                    return;
                }
                return;
            }
            TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on error!!! , attach to layer get datacenter : ");
            sb.append(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
            sb.append(", data context: ");
            sb.append(C04YG.LIZLLL(c04yg, dataCenter, 0L, 2));
            TextMessageTracer.LJJIFFI(StringBuilderCache.release(sb));
            return;
        }
        TextMessageTracer textMessageTracer2 = TextMessageTracer.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("on error!!! , attach to layer get datacenter : ");
        sb2.append(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
        sb2.append(", data context: ");
        sb2.append(C04YG.LIZLLL(c04yg, dataCenter, 0L, 2));
        TextMessageTracer.LJJIFFI(StringBuilderCache.release(sb2));
    }

    public final void LJJJJI(final String str) {
        this.F.post(new Runnable() { // from class: X.0rIK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1587280rIZ interfaceC1587280rIZ = null;
                PublicScreenTraceMonitor.LJFF(str, Boolean.FALSE, Boolean.TRUE, PublicScreenTraceMonitor.AdjustStep.REQUEST, null);
                InterfaceC1587280rIZ interfaceC1587280rIZ2 = this.r;
                if (interfaceC1587280rIZ2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textMessageAdjuster");
                } else {
                    interfaceC1587280rIZ = interfaceC1587280rIZ2;
                }
                interfaceC1587280rIZ.LJJJIL();
            }
        });
    }

    public final void LJJJJIZL(final String str) {
        this.F.post(new Runnable() { // from class: X.0rIL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1587280rIZ interfaceC1587280rIZ = null;
                PublicScreenTraceMonitor.LJFF(str, Boolean.TRUE, Boolean.FALSE, PublicScreenTraceMonitor.AdjustStep.REQUEST, null);
                InterfaceC1587280rIZ interfaceC1587280rIZ2 = this.r;
                if (interfaceC1587280rIZ2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textMessageAdjuster");
                } else {
                    interfaceC1587280rIZ = interfaceC1587280rIZ2;
                }
                interfaceC1587280rIZ.LJJJI();
            }
        });
    }

    public final void onOpenCommentPanelEvent(OpenCommentPanelEvent openCommentPanelEvent) {
        InterfaceC1579360r5n interfaceC1579360r5nLJJJJ = LJJJJ();
        if (interfaceC1579360r5nLJJJJ != null) {
            interfaceC1579360r5nLJJJJ.DQ(PublicScreenAreaPageType.PublicScreen, 0L, PublicScreenAreaPageChangeSource.PublicScreenComment);
        }
    }

    @Override // X.InterfaceC1587210rIS
    public final void LJIJ(boolean z) {
        if (this.T.booleanValue()) {
            PublicScreenAreaPagerLayout publicScreenAreaPagerLayout = this.v;
            if (publicScreenAreaPagerLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publicScreenAreaPager");
                publicScreenAreaPagerLayout = null;
            }
            publicScreenAreaPagerLayout.setEnableOnTouchEvent(z);
        }
    }

    public final void onChangeTextMessageVisEvent(C1577860r3N c1577860r3N) {
        C1577850r3M c1577850r3MLIZIZ = c1577860r3N.LIZIZ(AbstractC1587160rIN.class);
        if (c1577850r3MLIZIZ == null) {
            return;
        }
        LJ(c1577850r3MLIZIZ.LIZ, c1577850r3MLIZIZ.LIZIZ);
    }

    public final void onMaskVerticalStartEvent(C1587240rIV c1587240rIV) {
        this.I.put(c1587240rIV.LIZIZ, Float.valueOf(c1587240rIV.LIZ));
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        LJJJJL();
    }

    public final boolean LJJJJJ(C1578920r55 c1578920r55) throws Resources.NotFoundException {
        PublicScreenAreaPagerLayout publicScreenAreaPagerLayout = this.v;
        PublicScreenAreaPagerLayout publicScreenAreaPagerLayout2 = null;
        if (publicScreenAreaPagerLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publicScreenAreaPager");
            publicScreenAreaPagerLayout = null;
        }
        if (publicScreenAreaPagerLayout.LJIIIIZZ(c1578920r55.LIZ)) {
            PublicScreenAreaPagerLayout publicScreenAreaPagerLayout3 = this.v;
            if (publicScreenAreaPagerLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publicScreenAreaPager");
            } else {
                publicScreenAreaPagerLayout2 = publicScreenAreaPagerLayout3;
            }
            publicScreenAreaPagerLayout2.LJIIJ(c1578920r55.LIZ, c1578920r55.LIZJ);
            LJJJJIZL("SwitchPSPage");
            return true;
        }
        return false;
    }

    public final void onDialogExpandEvent(C1587360rIh c1587360rIh) {
        if (this.G && c1587360rIh != null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.setInterpolator(new AccelerateInterpolator());
            valueAnimatorOfInt.addUpdateListener(new AUListenerS216S0100000_32(this, 20));
            valueAnimatorOfInt.start();
            RxBus.LIZJ().LIZ(new C1529205rz());
        }
    }

    public final void onSendCommentEvent(ISendCommentEvent iSendCommentEvent) {
        InterfaceC1579360r5n interfaceC1579360r5nLJJJJ;
        if (iSendCommentEvent instanceof SendTextEvent) {
            HashMap<String, List<String>> map = C1576100r0X.LIZ;
            SendTextEvent sendTextEvent = (SendTextEvent) iSendCommentEvent;
            if ((C1576100r0X.LIZLLL(sendTextEvent) || C1576100r0X.LJ(sendTextEvent)) && (interfaceC1579360r5nLJJJJ = LJJJJ()) != null) {
                interfaceC1579360r5nLJJJJ.DQ(PublicScreenAreaPageType.PublicScreen, 0L, PublicScreenAreaPageChangeSource.PublicScreenComment);
            }
        }
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtRl1;
        Intrinsics.checkNotNullParameter(key, "key");
        if (!PadConfigUtils.LIZJ() || !LJJJJLI()) {
            return false;
        }
        RoomContext roomContext = this.p;
        DataCenter dataCenter = null;
        if (roomContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataContext");
            roomContext = null;
        }
        if (roomContext.mm1().getValue() != PadOrientation.LANDSCAPE && !OrientationUtils.LJIIL()) {
            RoomContext roomContext2 = this.p;
            if (roomContext2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataContext");
                roomContext2 = null;
            }
            if (!roomContext2.LLJJIJIIJIL()) {
                return false;
            }
        }
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.LJIIJ(IVSPlayerService.class);
        DataCenter dataCenter2 = this.o;
        if (dataCenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter2 = null;
        }
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(dataCenter2);
        if (iPlayerProgressServiceProvideVSProgressService == null) {
            return false;
        }
        DataCenter dataCenter3 = this.o;
        if (dataCenter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
        } else {
            dataCenter = dataCenter3;
        }
        C1718006hL c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(dataCenter);
        if (c1718006hLProvideContext == null || (interfaceC1162204ZtRl1 = c1718006hLProvideContext.rl1()) == null || interfaceC1162204ZtRl1.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Float f;
        if (!this.G || message == null) {
            return;
        }
        int i = message.what;
        InterfaceC1587280rIZ interfaceC1587280rIZ = null;
        if (i == 1001) {
            InterfaceC1587280rIZ interfaceC1587280rIZ2 = this.r;
            if (interfaceC1587280rIZ2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textMessageAdjuster");
            } else {
                interfaceC1587280rIZ = interfaceC1587280rIZ2;
            }
            interfaceC1587280rIZ.LJJJIL();
            return;
        }
        if (i == 1002) {
            InterfaceC1587280rIZ interfaceC1587280rIZ3 = this.r;
            if (interfaceC1587280rIZ3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textMessageAdjuster");
            } else {
                interfaceC1587280rIZ = interfaceC1587280rIZ3;
            }
            interfaceC1587280rIZ.LJJJI();
            return;
        }
        if (i != 1003) {
            return;
        }
        Object obj = message.obj;
        if (!(obj instanceof Float) || (f = (Float) obj) == null) {
            return;
        }
        onMaskSizeEvent(new C1587230rIU(f.floatValue(), "gift_tray_enter_anim_move_down"));
    }

    public final void onMaskSizeEvent(C1587230rIU c1587230rIU) {
        this.H.put(c1587230rIU.LIZIZ, Float.valueOf(c1587230rIU.LIZ));
        if (Intrinsics.areEqual("key_gift_tray_widget", c1587230rIU.LIZIZ)) {
            PublicScreenTraceMonitor publicScreenTraceMonitor = PublicScreenTraceMonitor.LIZ;
            float f = c1587230rIU.LIZ;
            C1590600rNv c1590600rNv = PublicScreenTraceMonitor.LIZIZ;
            if (c1590600rNv.LJIIIIZZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(PublicScreenTraceMonitor.LIZLLL.format(Long.valueOf(System.currentTimeMillis())));
                sb.append("~length is");
                sb.append(f);
                PublicScreenTraceMonitor.LIZJ().add(StringBuilderCache.release(sb));
                if (PublicScreenTraceMonitor.LIZJ().size() > c1590600rNv.LJII) {
                    PublicScreenTraceMonitor.LIZJ().poll();
                }
            }
        }
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        LJJJJL();
    }

    public final void onWelfareProjectCardLoadEvent(C1483980obx c1483980obx) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWelfareProjectCardLoadEvent: ");
        sb.append(c1483980obx.LIZ);
        C06TQ.LIZIZ(StringBuilderCache.release(sb));
        if (c1483980obx.LIZ && this.A == null) {
            DataCenter dataCenter = this.o;
            if (dataCenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter = null;
            }
            if (!C07NN.LIZLLL(dataCenter).Dg(PaidSceneEnum.PAID_ROOM, null)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onWelfareProjectCardLoadEvent return due to paid live no right : ");
                sb2.append(c1483980obx.LIZ);
                C06TQ.LIZIZ(StringBuilderCache.release(sb2));
                return;
            }
            C1590860rOL c1590860rOL = this.B;
            if (c1590860rOL != null) {
                c1590860rOL.LIZIZ(c1483980obx.LIZIZ, c1483980obx.LIZLLL, c1483980obx.LIZJ);
                return;
            }
            return;
        }
        C1590860rOL c1590860rOL2 = this.B;
        if (c1590860rOL2 != null) {
            c1590860rOL2.LIZ(c1483980obx.LIZIZ, c1483980obx.LIZLLL, c1483980obx.LIZJ);
        }
    }

    @Override // X.InterfaceC834780Wi9
    public final boolean LIZIZ(MotionEvent ev) {
        int i;
        WindowManager windowManager;
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean z = false;
        if (this.R) {
            C1587200rIR c1587200rIR = this.S;
            if (c1587200rIR == null) {
                return false;
            }
            return c1587200rIR.LIZIZ(ev);
        }
        C1587260rIX c1587260rIX = new SSettingKey<C1587270rIY>() { // from class: X.0rIX
            {
                new C1587270rIY();
                new C1587270rIY();
            }
        };
        if (!c1587260rIX.getValue().LIZJ) {
            this.f6912J = false;
            return false;
        }
        DataCenter dataCenter = this.o;
        PublicScreenEdgeTransparentView publicScreenEdgeTransparentView = null;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter = null;
        }
        if (!DataCenterExtensionsKt.room(dataCenter).isMediaRoom()) {
            this.f6912J = false;
            return false;
        }
        InterfaceC1593430rSU interfaceC1593430rSU = this.w;
        if (interfaceC1593430rSU == null) {
            Intrinsics.throwUninitializedPropertyAccessException("page");
            interfaceC1593430rSU = null;
        }
        if (interfaceC1593430rSU.isBannerContainerVisible()) {
            this.f6912J = false;
            return false;
        }
        DataCenter dataCenter2 = this.o;
        if (dataCenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter2 = null;
        }
        Object obj = dataCenter2.get("data_promotion_right_card_container_show", (String) null);
        if (!(obj instanceof Boolean)) {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            this.f6912J = false;
            return false;
        }
        if (ev.getAction() == 0) {
            PublicScreenEdgeTransparentView publicScreenEdgeTransparentView2 = this.f6915t;
            if (publicScreenEdgeTransparentView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
                publicScreenEdgeTransparentView2 = null;
            }
            Context context = publicScreenEdgeTransparentView2.getContext();
            int[] iArr = {0, 0};
            if (context != null && (windowManager = (WindowManager) context.getApplicationContext().getSystemService("window")) != null && windowManager.getDefaultDisplay() != null) {
                Point point = new Point();
                windowManager.getDefaultDisplay().getSize(point);
                iArr[0] = point.x;
                iArr[1] = point.y;
            }
            if (iArr[0] < 720) {
                i = c1587260rIX.getValue().LIZIZ;
            } else {
                i = c1587260rIX.getValue().LIZ;
            }
            float x = ev.getX();
            PublicScreenEdgeTransparentView publicScreenEdgeTransparentView3 = this.f6915t;
            if (publicScreenEdgeTransparentView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
            } else {
                publicScreenEdgeTransparentView = publicScreenEdgeTransparentView3;
            }
            if (x > publicScreenEdgeTransparentView.getWidth() - UtilityKotlinExtentionsKt.LJIIJ(i)) {
                z = true;
            }
            this.f6912J = z;
        }
        return z;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtJl1;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d4198);
        this.s = viewLIZJ;
        if (viewLIZJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerView");
            viewLIZJ = null;
        }
        if (viewLIZJ instanceof MeasureOptFrameLayout) {
            View view = this.s;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerView");
                view = null;
            }
            ((JatoOptFrameLayout) view).setHasFixSize(true);
        }
        View view2 = this.s;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.qs__res_0x7f0a6f60);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        PublicScreenEdgeTransparentView publicScreenEdgeTransparentView = (PublicScreenEdgeTransparentView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f6915t = publicScreenEdgeTransparentView;
        if (publicScreenEdgeTransparentView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
            publicScreenEdgeTransparentView = null;
        }
        if (new SSettingKey<Boolean>() { // from class: X.0OqQ
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            ViewGroup viewGroup = (ViewGroup) publicScreenEdgeTransparentView.getParent();
            if (viewGroup != null) {
                boolValueOf = Boolean.valueOf(viewGroup.getClipChildren());
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                viewGroup.setClipChildren(true);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("public screen parent=");
                sb.append(viewGroup);
                sb.append("clipChildren=true");
                ALogger.i("DirtyRegion", StringBuilderCache.release(sb));
            }
        }
        View view3 = this.s;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerView");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.u4__res_0x7f0a8a6e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.v = (PublicScreenAreaPagerLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view4 = this.s;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerView");
            view4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.kr__res_0x7f0a4948);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.u = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (recyclable()) {
            View view5 = this.s;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerView");
                view5 = null;
            }
            UtilityKotlinExtentionsKt.LJIL(view5);
            PublicScreenAreaPagerLayout publicScreenAreaPagerLayout = this.v;
            if (publicScreenAreaPagerLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publicScreenAreaPager");
                publicScreenAreaPagerLayout = null;
            }
            Iterator it = ((ArrayList) publicScreenAreaPagerLayout.b).iterator();
            while (it.hasNext()) {
                InterfaceC1578960r59 interfaceC1578960r59 = (InterfaceC1578960r59) it.next();
                InterfaceC1586480rHH interfaceC1586480rHH = publicScreenAreaPagerLayout.c;
                if (interfaceC1586480rHH != null) {
                    interfaceC1578960r59.LLLZIL(interfaceC1586480rHH);
                }
            }
            publicScreenAreaPagerLayout.c = null;
            ((ArrayList) publicScreenAreaPagerLayout.b).clear();
            ((ArrayList) publicScreenAreaPagerLayout.a).clear();
            publicScreenAreaPagerLayout.f.notifyDataSetChanged();
            publicScreenAreaPagerLayout.d = true;
            publicScreenAreaPagerLayout.e = true;
            publicScreenAreaPagerLayout.g = null;
            publicScreenAreaPagerLayout.h = null;
            PublicScreenEdgeTransparentView publicScreenEdgeTransparentView2 = this.f6915t;
            if (publicScreenEdgeTransparentView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
                publicScreenEdgeTransparentView2 = null;
            }
            publicScreenEdgeTransparentView2.reset();
            PublicScreenEdgeTransparentView publicScreenEdgeTransparentView3 = this.f6915t;
            if (publicScreenEdgeTransparentView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
                publicScreenEdgeTransparentView3 = null;
            }
            UtilityKotlinExtentionsKt.LJIL(publicScreenEdgeTransparentView3);
        }
        View view6 = this.s;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerView");
            view6 = null;
        }
        InterfaceC1578950r58 interfaceC1578950r58 = (InterfaceC1578950r58) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.szs);
        this.D = interfaceC1578950r58;
        if (interfaceC1578950r58 != null) {
            PublicScreenAreaPagerLayout publicScreenAreaPagerLayout2 = this.v;
            if (publicScreenAreaPagerLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publicScreenAreaPager");
                publicScreenAreaPagerLayout2 = null;
            }
            publicScreenAreaPagerLayout2.getClass();
            publicScreenAreaPagerLayout2.g = interfaceC1578950r58;
            interfaceC1578950r58.LIZ(publicScreenAreaPagerLayout2);
            publicScreenAreaPagerLayout2.LJIIJJI();
        }
        View view7 = this.s;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerView");
            view7 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._4_l_res_0x7f0aca9a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.y = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (PadConfigUtils.LIZJ()) {
            PublicScreenEdgeTransparentView publicScreenEdgeTransparentView4 = this.f6915t;
            if (publicScreenEdgeTransparentView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
                publicScreenEdgeTransparentView4 = null;
            }
            LayoutParamExtensionsKt.LJIIL(publicScreenEdgeTransparentView4, (int) C1621630sBy.LIZIZ(20.0f));
        }
        C1593530rSe.A.getClass();
        C1593530rSe c1593530rSeLIZ = C061G.LIZ();
        if (c1593530rSeLIZ != null && (interfaceC1162204ZtJl1 = c1593530rSeLIZ.jl1()) != null && (observableOnValueChanged = interfaceC1162204ZtJl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 959), 426))) != null) {
            ((ArrayList) this.E).add(disposableSubscribe);
        }
        View view8 = this.s;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerView");
            return null;
        }
        return view8;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C1587230rIU c1587230rIU;
        boolean zBooleanValue;
        C1577850r3M c1577850r3MLIZIZ;
        C1587240rIV c1587240rIV;
        KVData kVData = (KVData) obj;
        if (kVData != null && this.G) {
            String key = kVData.getKey();
            Object obj2 = null;
            switch (key.hashCode()) {
                case -1800928965:
                    if (!key.equals("cmd_live_audio_room_request_text_message_height_change")) {
                        return;
                    }
                    Object data = kVData.getData();
                    if (data instanceof C1587250rIW) {
                        obj2 = data;
                    }
                    final C1587250rIW c1587250rIW = (C1587250rIW) obj2;
                    if (c1587250rIW == null) {
                        return;
                    }
                    this.F.post(new Runnable() { // from class: X.0rIP
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            this.a.onEvent(c1587250rIW);
                        }
                    });
                    return;
                case -1595752242:
                    if (!key.equals("data_paid_live_ticket_card_show")) {
                        return;
                    }
                    break;
                case -1324001014:
                    if (!key.equals("data_transparent_mask_vertical_start") || (c1587240rIV = (C1587240rIV) kVData.getData()) == null) {
                        return;
                    }
                    onMaskVerticalStartEvent(c1587240rIV);
                    return;
                case -1091008631:
                    if (!key.equals("cmd_multi_state_change")) {
                        return;
                    }
                    LJJJJIZL("cmd_multi_state_change");
                    return;
                case -826138222:
                    if (!key.equals("cmd_change_interactivity_component_visibility")) {
                        return;
                    }
                    Object data2 = kVData.getData();
                    if (data2 instanceof C1577860r3N) {
                        obj2 = data2;
                    }
                    C1577860r3N c1577860r3N = (C1577860r3N) obj2;
                    if (c1577860r3N == null || (c1577850r3MLIZIZ = c1577860r3N.LIZIZ(AbstractC1587160rIN.class)) == null) {
                        return;
                    }
                    LJ(c1577850r3MLIZIZ.LIZ, c1577850r3MLIZIZ.LIZIZ);
                    return;
                case -576232170:
                    if (!key.equals("data_enter_room_guide_anim_finish")) {
                        return;
                    }
                    Object data3 = kVData.getData();
                    if (data3 instanceof Boolean) {
                        obj2 = data3;
                    }
                    Boolean bool = (Boolean) obj2;
                    if (bool == null || !bool.booleanValue()) {
                        return;
                    }
                    LJ(C1587290rIa.LIZIZ, false);
                    return;
                case -560334778:
                    if (!key.equals("data_adjust_public_screen_for_subtitle")) {
                        return;
                    }
                    Object data4 = kVData.getData();
                    if (data4 instanceof Integer) {
                        obj2 = data4;
                    }
                    Integer num = (Integer) obj2;
                    if (num == null) {
                        return;
                    }
                    num.intValue();
                    LJJJJI("data_adjust_public_screen_for_subtitle");
                    return;
                case -96741143:
                    if (!key.equals("cmd_multi_room_pk_state_change")) {
                        return;
                    }
                    Object data5 = kVData.getData();
                    if (data5 instanceof Boolean) {
                        obj2 = data5;
                    }
                    Boolean bool2 = (Boolean) obj2;
                    if (bool2 == null || (zBooleanValue = bool2.booleanValue()) == this.M) {
                        return;
                    }
                    this.M = zBooleanValue;
                    LJJJJI("cmd_multi_room_pk_state_change");
                    return;
                case -48633795:
                    if (!key.equals("data_audience_talk_room_match_screen")) {
                        return;
                    }
                    Object data6 = kVData.getData();
                    if (data6 instanceof Boolean) {
                        obj2 = data6;
                    }
                    Boolean bool3 = (Boolean) obj2;
                    if (bool3 == null) {
                        return;
                    }
                    bool3.booleanValue();
                    LJJJJIZL("data_audience_talk_room_match_screen");
                    return;
                case 379572154:
                    if (!key.equals("data_feedback_bottom_right_card_show")) {
                        return;
                    }
                    break;
                case 938990556:
                    if (!key.equals("cmd_live_request_text_message_height_change")) {
                        return;
                    }
                    Object data7 = kVData.getData();
                    if (data7 instanceof Integer) {
                        obj2 = data7;
                    }
                    Integer num2 = (Integer) obj2;
                    if (num2 == null) {
                        return;
                    }
                    num2.intValue();
                    this.F.post(new Runnable() { // from class: X.0rIT
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJJJJI("cmd_live_request_text_message_height_change");
                        }
                    });
                    return;
                case 973116214:
                    if (!key.equals("data_common_talk_room_match_screen")) {
                        return;
                    }
                    Object data8 = kVData.getData();
                    if (data8 instanceof Integer) {
                        obj2 = data8;
                    }
                    Integer num3 = (Integer) obj2;
                    if (num3 == null) {
                        return;
                    }
                    num3.intValue();
                    LJJJJIZL("data_common_talk_room_match_screen");
                    return;
                case 1051563996:
                    if (!key.equals("cmd_anchor_audio_fold_screen")) {
                        return;
                    }
                    LJJJJI("cmd_anchor_audio_fold_screen");
                    return;
                case 1182621496:
                    if (!key.equals("data_common_casting_show")) {
                        return;
                    }
                    Object data9 = kVData.getData();
                    if (data9 instanceof Boolean) {
                        obj2 = data9;
                    }
                    Boolean bool4 = (Boolean) obj2;
                    if (bool4 == null) {
                        return;
                    }
                    bool4.booleanValue();
                    LJJJJIZL("data_common_casting_show");
                    return;
                case 1489572850:
                    if (!key.equals("data_transparent_mask_size") || (c1587230rIU = (C1587230rIU) kVData.getData()) == null) {
                        return;
                    }
                    onMaskSizeEvent(c1587230rIU);
                    return;
                case 2035962867:
                    if (!key.equals("data_live_bottom_right_card_show")) {
                        return;
                    }
                    Object data10 = kVData.getData();
                    if (!(data10 instanceof LiveBottomRightCardShowEvent) || data10 == null) {
                        return;
                    }
                    LJJJJIZL("data_live_bottom_right_card_show");
                    return;
                case 2147375792:
                    if (!key.equals("data_live_welfare_component_show")) {
                        return;
                    }
                    Object data11 = kVData.getData();
                    if (data11 instanceof Boolean) {
                        obj2 = data11;
                    }
                    Boolean bool5 = (Boolean) obj2;
                    if (bool5 == null) {
                        return;
                    }
                    bool5.booleanValue();
                    LJJJJIZL("data_live_welfare_component_show");
                    return;
                default:
                    return;
            }
            Object data12 = kVData.getData();
            if (data12 instanceof Boolean) {
                obj2 = data12;
            }
            Boolean bool6 = (Boolean) obj2;
            if (bool6 == null) {
                return;
            }
            bool6.booleanValue();
            LJJJJIZL("data_paid_live_ticket_card_show");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0133  */
    @Override // X.InterfaceC1631406Kf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onEvent(X.C1528505rs r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1005
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.tetris.PublicScreenTetrominoV2.onEvent(X.05rs):void");
    }

    public final void LJJJJJL(int i, String cause) throws JSONException {
        PublicScreenEdgeTransparentView publicScreenEdgeTransparentView = this.f6915t;
        PublicScreenEdgeTransparentView publicScreenEdgeTransparentView2 = null;
        if (publicScreenEdgeTransparentView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
            publicScreenEdgeTransparentView = null;
        }
        ViewGroup.LayoutParams layoutParams = publicScreenEdgeTransparentView.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        layoutParams.height = i;
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        int i2 = layoutParams.width;
        Intrinsics.checkNotNullParameter(cause, "cause");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("widget size state changed, cause by: ");
        sb.append(cause);
        sb.append(",  w: ");
        sb.append(i2);
        sb.append(" , h : ");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        Spm.Companion.getClass();
        Spm spmLIZ = C1614140rzt.LIZ("a100.a100.a149.a999");
        spmLIZ.addArg("info", strRelease);
        C928320a9j.LIZ(spmLIZ, "TextMessageTracer");
        if (i == 0) {
            C944720aaB c944720aaB = new C944720aaB("ttlive_text_message_height_zero_error", LiveTracingMonitor.EventModule.TEXT_MESSAGE);
            c944720aaB.LIZJ("component_load");
            c944720aaB.LIZLLL("");
            c944720aaB.LIZ().LIZ();
        }
        PublicScreenEdgeTransparentView publicScreenEdgeTransparentView3 = this.f6915t;
        if (publicScreenEdgeTransparentView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
        } else {
            publicScreenEdgeTransparentView2 = publicScreenEdgeTransparentView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(publicScreenEdgeTransparentView2, layoutParams);
    }
}
