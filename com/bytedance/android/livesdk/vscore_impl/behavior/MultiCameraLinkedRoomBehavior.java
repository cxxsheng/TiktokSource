package com.bytedance.android.livesdk.vscore_impl.behavior;

import X.AbstractC1128204Mr;
import X.AnonymousClass0701;
import X.AnonymousClass0742;
import X.AnonymousClass0744;
import X.C06ZD;
import X.C078W;
import X.C07JV;
import X.C07JX;
import X.C07NN;
import X.C0XNL;
import X.C1883407Jd;
import X.C1883507Je;
import X.C1883707Jg;
import X.C1883907Ji;
import X.C1888507Lc;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702406ep;
import X.InterfaceC1784806s7;
import X.InterfaceC1876007Gh;
import X.InterfaceC1883307Jc;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.view.VSLinkedAvatarContainer;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.event.ConfigurationChangedEvent;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.MultiCameraLinkedRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.RoomKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS128S1100000_2;
import kotlin.jvm.internal.ALambdaS226S0300000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MultiCameraLinkedRoomBehavior implements C078W {
    public View a;
    public ViewGroup b;
    public TextView c;
    public HSImageView d;
    public ImageView e;
    public ViewGroup f;
    public ImageView g;
    public VSLinkedAvatarContainer h;
    public SimpleDraweeView i;
    public TextView j;
    public DataCenter k;
    public final CompositeDisposable l = new CompositeDisposable();

    /* renamed from: m, reason: collision with root package name */
    public boolean f6918m;

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        if (X.C1883507Je.LIZLLL(r10.k) != false) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 1070
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.behavior.MultiCameraLinkedRoomBehavior.LIZIZ():void");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, MultiCameraLinkedRoomBehavior.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void Fq(C1888507Lc c1888507Lc) {
        IRoom iRoomLJ;
        C07JV c07jvLJIJI;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJIL;
        if (c1888507Lc != null) {
            DataCenter dataCenter = this.k;
            if (dataCenter != null) {
                iRoomLJ = C1883907Ji.LJ(dataCenter);
            } else {
                iRoomLJ = null;
            }
            if (RoomKt.LIZ(iRoomLJ) && ((PadConfigUtils.LIZJ() && OrientationUtils.LJIIL()) || ((c07jvLJIJI = AnonymousClass0701.LJIJI(this.k, null)) != null && (interfaceC1162204ZtLJJIL = c07jvLJIJI.LJJIL()) != null && interfaceC1162204ZtLJJIL.getValue().booleanValue()))) {
                Object objProvideService = VSScopeUtil.INSTANCE.provideService(AnonymousClass0742.class);
                Intrinsics.checkNotNull(objProvideService);
                ((AnonymousClass0742) objProvideService).LIZ(this.d, c1888507Lc, Integer.valueOf(R.drawable.__res_0x7f08730e), new AnonymousClass0744(this));
            }
        }
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        this.l.clear();
    }

    public static void LIZ(MultiCameraLinkedRoomBehavior multiCameraLinkedRoomBehavior, View view) {
        Context context;
        IRoom iRoomLJ;
        String str;
        Map mapMutableMapOf;
        String simpleName = null;
        if (view != null) {
            multiCameraLinkedRoomBehavior.getClass();
            context = view.getContext();
        } else {
            context = null;
        }
        DataCenter dataCenter = multiCameraLinkedRoomBehavior.k;
        if (context != null && dataCenter != null && C07NN.LIZLLL(dataCenter).hg(PaidInteractEntry.CONTROL_ENTRY_MULTI_CAMERA_PANEL)) {
            VSScopeUtil vSScopeUtil = VSScopeUtil.INSTANCE;
            Object objProvideService = vSScopeUtil.provideService(InterfaceC1883307Jc.class);
            Intrinsics.checkNotNull(objProvideService);
            if (((InterfaceC1883307Jc) objProvideService).LIZ() && RoomKt.LIZ(C1883907Ji.LJ(dataCenter))) {
                ToastUtil.centerToast("连麦状态下不支持切换多机位");
            } else {
                C1883407Jd.LIZ(dataCenter);
                DataCenter dataCenter2 = multiCameraLinkedRoomBehavior.k;
                if (dataCenter2 != null) {
                    iRoomLJ = C1883907Ji.LJ(dataCenter2);
                } else {
                    iRoomLJ = null;
                }
                if (RoomKt.LIZ(iRoomLJ)) {
                    str = "livesdk_more_machine_icon_click";
                    mapMutableMapOf = new LinkedHashMap();
                } else {
                    str = "livesdk_relevant_live_icon_click";
                    mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("vs_icon_type", "only_relevant_live"));
                    Map<String, String> mapLIZ = C1883507Je.LIZ(multiCameraLinkedRoomBehavior.k);
                    if (mapLIZ != null) {
                        mapMutableMapOf.putAll(mapLIZ);
                    }
                }
                InterfaceC1702406ep<C06ZD> interfaceC1702406epLJIIJJI = AnonymousClass0701.LJIIJJI().LJIIJJI(multiCameraLinkedRoomBehavior.k);
                if (interfaceC1702406epLJIIJJI != null) {
                    interfaceC1702406epLJIIJJI.LIZ(new ALambdaS128S1100000_2(str, (String) mapMutableMapOf, (Map<String, String>) 3));
                }
                InterfaceC1876007Gh interfaceC1876007Gh = (InterfaceC1876007Gh) vSScopeUtil.provideService(InterfaceC1876007Gh.class);
                if (interfaceC1876007Gh != null) {
                    interfaceC1876007Gh.LIZ(context, dataCenter);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(multiCameraLinkedRoomBehavior.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.beh.MultiCameraLinkedRoomBehavior", "com_bytedance_android_livesdk_vscore_impl_behavior_MultiCameraLinkedRoomBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtLJJJJJL;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe;
        MultiCameraLinkedRoomContext multiCameraLinkedRoomContext;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtCl1;
        Observable<Integer> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        InterfaceC1616790s4A<Object> interfaceC1616790s4ABE;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.container);
        this.b = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl6);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c1b);
        this.d = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.__res_0x7f0a0021);
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s0o);
        this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oxb);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oxe);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ow__res_0x7f0a6371);
        this.i = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pbm);
        this.h = (VSLinkedAvatarContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oxa);
        this.k = dataCenter;
        LiveAccessibilityHelper.LIZIZ(view, C1883707Jg.LJI(C1883907Ji.LJ(dataCenter)), true);
        LiveAccessibilityHelper.LJIIJJI(this.c);
        LiveAccessibilityHelper.LJIIJJI(this.j);
        LIZIZ();
        InterfaceC1784806s7 interfaceC1784806s7LIZ = C07JX.LIZ(this.k);
        if (interfaceC1784806s7LIZ != null && (interfaceC1616790s4ABE = interfaceC1784806s7LIZ.bE()) != null && (publishSubjectOnEvent = interfaceC1616790s4ABE.onEvent()) != null && (disposableSubscribe3 = publishSubjectOnEvent.subscribe(new AConsumerS91S0100000_3(this, 558))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.l);
        }
        InterfaceC1784806s7 interfaceC1784806s7LIZ2 = C07JX.LIZ(this.k);
        if ((interfaceC1784806s7LIZ2 instanceof MultiCameraLinkedRoomContext) && (multiCameraLinkedRoomContext = (MultiCameraLinkedRoomContext) interfaceC1784806s7LIZ2) != null && (interfaceC1162204ZtCl1 = multiCameraLinkedRoomContext.cl1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtCl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 858), 557))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.l);
        }
        if (PadConfigUtils.LIZJ()) {
            RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(ConfigurationChangedEvent.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 859), 557)), this.l);
        }
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
        if (c07jvLJIJI != null && (interfaceC1162204ZtLJJJJJL = c07jvLJIJI.LJJJJJL()) != null && (observableOnValueChanged = interfaceC1162204ZtLJJJJJL.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS226S0300000_3(dataCenter, this, view, 21), 557))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.l);
        }
    }
}
