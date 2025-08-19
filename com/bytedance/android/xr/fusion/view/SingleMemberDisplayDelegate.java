package com.bytedance.android.xr.fusion.view;

import X.C1812040x95;
import X.C1815710xF0;
import X.C1821490xOK;
import X.C1821510xOM;
import X.C1821540xOP;
import X.C1821550xOQ;
import X.C1821610xOW;
import X.C1821660xOb;
import X.C1821760xOl;
import X.C1821830xOs;
import X.C1822000xP9;
import X.C1822360xPj;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.InterfaceC1821500xOL;
import X.InterfaceC1822100xPJ;
import X.RunnableC1822160xPP;
import X.ViewOnClickListenerC1274804s3;
import X.ViewOnClickListenerC1812500x9p;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.floatwindow.MovedFrameLayout;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.preview.AvCallPreviewConfig;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.fusion.view.SingleMemberDisplayDelegate;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.base.ab.XrUseSurfaceViewExp;
import com.bytedance.android.xr.xrsdk_api.business.IAvCallViewController$AvCallPreviewStyle;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xr.xrsdk_api.model.RecordState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS9S0100002_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class SingleMemberDisplayDelegate implements InterfaceC1822100xPJ, InterfaceC1821500xOL {
    public static final /* synthetic */ int w = 0;
    public final ViewGroup a;
    public final List<C1821510xOM> b;
    public final XrRoomInfo c;
    public final Function0<Boolean> d;
    public final View e;
    public final TextView f;
    public final MutableLiveData<IAvCallViewController$AvCallPreviewStyle> g;
    public IAvCallViewController$AvCallPreviewStyle h;
    public boolean i;
    public ViewOnClickListenerC1812500x9p j;
    public AvCallPreviewConfig.AvPreviewRegion k;
    public C1821610xOW l;

    /* renamed from: m, reason: collision with root package name */
    public C1821610xOW f7392m;
    public final C1821490xOK n;
    public long o;
    public final Lazy p;
    public final C1821550xOQ q;
    public final ViewOnClickListenerC1274804s3 r;
    public volatile boolean s;

    /* renamed from: t, reason: collision with root package name */
    public C1821830xOs f7393t;
    public C1821830xOs u;
    public final RunnableC1822160xPP v;

    @Override // X.InterfaceC1821500xOL
    public final void LIZJ(int i, long j) {
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJFF(C1821660xOb c1821660xOb) {
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJIIJ(boolean z) {
    }

    @Override // X.InterfaceC1822100xPJ
    public final boolean isAnimating() {
        return this.s;
    }

    static {
        new Object() { // from class: X.0xKY
        };
    }

    @Override // X.InterfaceC1822100xPJ
    public final boolean LIZLLL() {
        if (this.g.getValue() == IAvCallViewController$AvCallPreviewStyle.AVERAGE) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1821500xOL
    public final IAvCallViewController$AvCallPreviewStyle LJI() {
        return this.g.getValue();
    }

    public final C1821610xOW LJIJ() {
        if (this.i) {
            return this.f7392m;
        }
        return this.l;
    }

    public final float LJIJI() {
        if (this.d.invoke().booleanValue()) {
            return 0.3f;
        }
        return 0.24f;
    }

    public final float LJIJJ() {
        if (this.d.invoke().booleanValue()) {
            return 0.32f;
        }
        return 0.2383808f;
    }

    @Override // X.InterfaceC1822100xPJ
    public final void LJIILIIL(View host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.h = this.g.getValue();
    }

    public final C1821610xOW LJIILLIIL(View view) {
        if (Intrinsics.areEqual(view, this.l)) {
            return this.f7392m;
        }
        if (Intrinsics.areEqual(view, this.f7392m)) {
            return this.l;
        }
        if (this.i) {
            return this.l;
        }
        return this.f7392m;
    }

    public final void LJJI(boolean z) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setIsRemoteUpOrSmall ");
        sb.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] SingleMemberDisplayDelegate", StringBuilderCache.release(sb), 1);
        this.i = z;
    }

    public final void LJIILL(View view) {
        C1821610xOW c1821610xOWLJIILLIIL = LJIILLIIL(view);
        C1821610xOW c1821610xOWLJIJ = LJIJ();
        if (c1821610xOWLJIILLIIL != null && c1821610xOWLJIJ != null) {
            ViewCompat.setZ(c1821610xOWLJIILLIIL, -3.0f);
            View view2 = this.e;
            if (view2 != null) {
                ViewCompat.setZ(view2, -2.0f);
            }
            if (view == null) {
                view = c1821610xOWLJIJ;
            }
            ViewCompat.setZ(view, -1.0f);
        }
    }

    public final C1821830xOs LJIIZILJ(MovedFrameLayout movedFrameLayout) {
        if (Intrinsics.areEqual(movedFrameLayout, this.l)) {
            if (this.f7393t == null) {
                this.f7393t = new C1821830xOs(movedFrameLayout, this);
            }
            C1821830xOs c1821830xOs = this.f7393t;
            Intrinsics.checkNotNull(c1821830xOs);
            return c1821830xOs;
        }
        if (this.u == null) {
            this.u = new C1821830xOs(movedFrameLayout, this);
        }
        C1821830xOs c1821830xOs2 = this.u;
        Intrinsics.checkNotNull(c1821830xOs2);
        return c1821830xOs2;
    }

    public final void LJJ(IAvCallViewController$AvCallPreviewStyle iAvCallViewController$AvCallPreviewStyle) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAvCallPreviewStyle ");
        sb.append(iAvCallViewController$AvCallPreviewStyle);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] SingleMemberDisplayDelegate", StringBuilderCache.release(sb), 1);
        if (iAvCallViewController$AvCallPreviewStyle != null) {
            this.g.setValue(iAvCallViewController$AvCallPreviewStyle);
        }
    }

    @Override // X.InterfaceC1821500xOL
    public final synchronized void LJIIIIZZ(ViewOnClickListenerC1812500x9p viewOnClickListenerC1812500x9p) {
        boolean z;
        C1821610xOW c1821610xOWLJIILLIIL = LJIILLIIL(null);
        C1821610xOW c1821610xOWLJIJ = LJIJ();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setOnScreenClickListener succeed: ");
        if (c1821610xOWLJIILLIIL != null && c1821610xOWLJIJ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] SingleMemberDisplayDelegate", StringBuilderCache.release(sb), 1);
        this.j = viewOnClickListenerC1812500x9p;
        IAvCallViewController$AvCallPreviewStyle value = this.g.getValue();
        if (value != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("avCallPreviewStyleLiveData observe: ");
            sb2.append(this.g.getValue());
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] SingleMemberDisplayDelegate", StringBuilderCache.release(sb2), 1);
            if (value != IAvCallViewController$AvCallPreviewStyle.AVERAGE && !this.d.invoke().booleanValue()) {
                LJJIFFI(false);
            }
            int i = C1821760xOl.LIZ[value.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    if (c1821610xOWLJIILLIIL != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1821610xOWLJIILLIIL, viewOnClickListenerC1812500x9p);
                        c1821610xOWLJIILLIIL.setOnMoveGestureListener(LJIIZILJ(c1821610xOWLJIILLIIL));
                    }
                    if (c1821610xOWLJIJ != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1821610xOWLJIJ, viewOnClickListenerC1812500x9p);
                        c1821610xOWLJIJ.setOnMoveGestureListener(LJIIZILJ(c1821610xOWLJIJ));
                    }
                }
            } else {
                if (c1821610xOWLJIILLIIL != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1821610xOWLJIILLIIL, viewOnClickListenerC1812500x9p);
                }
                if (c1821610xOWLJIJ != null) {
                    c1821610xOWLJIJ.setOnMoveGestureListener(LJIIZILJ(c1821610xOWLJIJ));
                }
            }
        }
    }

    public final void LJJIFFI(boolean z) {
        boolean z2;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showAverageGuideText, show =");
        sb.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] SingleMemberDisplayDelegate", StringBuilderCache.release(sb), 1);
        TextView textView = this.f;
        if (textView != null && textView.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z == z2) {
            return;
        }
        XQContext xQContext = XQContext.INSTANCE;
        QmiHandler.removeCallbacks2(xQContext.getMainHandler(), this.v);
        if (z) {
            C1815710xF0 c1815710xF0 = C1815710xF0.LIZJ;
            int i = c1815710xF0.LIZJ("xr_sp_normal").getInt("xr_average_guide_show_count", 0);
            if (i <= 3) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("guideTextView, VISIBLE showCount = ");
                sb2.append(i);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] SingleMemberDisplayDelegate", StringBuilderCache.release(sb2), 1);
                TextView textView2 = this.f;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                Handler mainHandler = xQContext.getMainHandler();
                RunnableC1822160xPP runnableC1822160xPP = this.v;
                AvCallPreviewConfig.LIZ.getClass();
                mainHandler.postDelayed(runnableC1822160xPP, AvCallPreviewConfig.LJFF);
                c1815710xF0.LIZJ("xr_sp_normal").LIZ(Integer.valueOf(i + 1), "xr_average_guide_show_count");
                return;
            }
            return;
        }
        TextView textView3 = this.f;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        C1815710xF0.LIZJ.LIZJ("xr_sp_normal").LIZ(4, "xr_average_guide_show_count");
    }

    public static void LJIILJJIL(C1821610xOW c1821610xOW, C1821510xOM c1821510xOM) throws Resources.NotFoundException {
        boolean z;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addViewToContainer, multiCallerModel ");
        sb.append(c1821510xOM);
        boolean z2 = true;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] SingleMemberDisplayDelegate", StringBuilderCache.release(sb), 1);
        if (c1821510xOM.LJ == RecordState.IS_RECORDING) {
            z = true;
        } else {
            z = false;
        }
        if (c1821510xOM.LJFF != CameraState.CLOSE) {
            z2 = false;
        }
        c1821610xOW.LJIILJJIL(c1821510xOM, false, z, z2);
    }

    @Override // X.InterfaceC1821500xOL
    public final void LIZ(long j, CameraState status) throws Resources.NotFoundException {
        C1821510xOM currentModel;
        C1821610xOW c1821610xOW;
        boolean z;
        XrRoomInfo xrRoomInfo;
        Intrinsics.checkNotNullParameter(status, "status");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onParticipantCameraStateChanged uid: ");
        sb.append(j);
        sb.append(", status: ");
        sb.append(status);
        CameraState cameraState = null;
        boolean z2 = true;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] SingleMemberDisplayDelegate", StringBuilderCache.release(sb), 1);
        if (j == XrUserManager.LIZJ()) {
            C1821610xOW c1821610xOW2 = this.l;
            if (c1821610xOW2 != null) {
                c1821610xOW2.LJIILIIL(status);
            }
        } else {
            C1821610xOW c1821610xOW3 = this.f7392m;
            if (c1821610xOW3 != null && (currentModel = c1821610xOW3.getCurrentModel()) != null && j == currentModel.LIZ && (c1821610xOW = this.f7392m) != null) {
                c1821610xOW.LJIILIIL(status);
            }
        }
        if (j == XrUserManager.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        XrRoomInfo xrRoomInfo2 = this.c;
        if (((xrRoomInfo2 != null && xrRoomInfo2.LJJIJIIJI()) || ((xrRoomInfo = this.c) != null && xrRoomInfo.LJJII())) && z) {
            CameraState cameraState2 = CameraState.OPEN;
            if (status == cameraState2) {
                C1821610xOW c1821610xOW4 = this.l;
                if (c1821610xOW4 != null) {
                    C1822360xPj.LJI(c1821610xOW4);
                }
                C1821610xOW c1821610xOW5 = this.f7392m;
                if (c1821610xOW5 != null) {
                    C1822360xPj.LJFF(c1821610xOW5);
                }
                C1821610xOW c1821610xOW6 = this.l;
                if (c1821610xOW6 != null) {
                    C1821510xOM currentModel2 = c1821610xOW6.getCurrentModel();
                    if (currentModel2 == null || currentModel2.LJFF != cameraState2) {
                        z2 = false;
                    }
                    c1821610xOW6.LJIIJJI(Boolean.valueOf(z2));
                    return;
                }
                return;
            }
            C1821610xOW c1821610xOW7 = this.l;
            if (c1821610xOW7 != null) {
                C1822360xPj.LJFF(c1821610xOW7);
            }
            C1821610xOW c1821610xOW8 = this.f7392m;
            if (c1821610xOW8 != null) {
                C1822360xPj.LJI(c1821610xOW8);
            }
            C1821610xOW c1821610xOW9 = this.f7392m;
            if (c1821610xOW9 == null) {
                return;
            }
            C1821510xOM currentModel3 = c1821610xOW9.getCurrentModel();
            if (currentModel3 != null) {
                cameraState = currentModel3.LJFF;
            }
            if (cameraState != cameraState2) {
                z2 = false;
            }
            c1821610xOW9.LJIIJJI(Boolean.valueOf(z2));
        }
    }

    @Override // X.InterfaceC1821500xOL
    public final synchronized void LJIIIZ(List<C1821510xOM> memberList, Function0<Unit> initEnd) {
        XrRoomInfo xrRoomInfo;
        XrEvnModel xrEvnModel;
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        Intrinsics.checkNotNullParameter(initEnd, "initEnd");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initDisplayLayout, width = ");
        sb.append(this.a.getWidth());
        sb.append(", height = ");
        sb.append(this.a.getHeight());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] SingleMemberDisplayDelegate", StringBuilderCache.release(sb), 1);
        this.f7393t = null;
        this.u = null;
        LJIJJLI(memberList, initEnd);
        C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.view.SingleMemberDisplayDelegate$initDisplayLayout$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                SingleMemberDisplayDelegate singleMemberDisplayDelegate = this.this$0;
                singleMemberDisplayDelegate.g.observeForever(singleMemberDisplayDelegate.q);
                View view = this.this$0.e;
                if (view != null) {
                    view.setAlpha(0.0f);
                }
                return Unit.INSTANCE;
            }
        });
        View view = this.e;
        if (view != null) {
            view.setAlpha(0.0f);
        }
        if (XrUseSurfaceViewExp.LIZ() && (xrRoomInfo = this.c) != null && (xrEvnModel = xrRoomInfo.LJI) != null && xrEvnModel.isFromWindow() && !this.d.invoke().booleanValue()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("xr/switch, single member checkOnce ");
            sb2.append(this);
            IMLog.i(StringBuilderCache.release(sb2));
            this.n.LIZ();
        }
    }

    public final void LJIJJLI(List<C1821510xOM> list, Function0<Unit> function0) throws Resources.NotFoundException {
        C1821610xOW c1821610xOW;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "[xr_preview] SingleMemberDisplayDelegate", "layoutDisplayContainer", 1);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C1821510xOM c1821510xOM = list.get(i);
            View childAt = this.a.getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            if (childAt instanceof C1821610xOW) {
                C1821610xOW c1821610xOW2 = (C1821610xOW) childAt;
                if (c1821510xOM.LIZ == XrUserManager.LIZJ()) {
                    XrRoomInfo xrRoomInfo = this.c;
                    if (xrRoomInfo != null && !xrRoomInfo.LJJIIZI()) {
                        C1822360xPj.LJFF(c1821610xOW2);
                    } else {
                        C1822360xPj.LJI(c1821610xOW2);
                    }
                    this.l = c1821610xOW2;
                } else {
                    C1822360xPj.LJI(c1821610xOW2);
                    this.f7392m = c1821610xOW2;
                }
                LJIILJJIL(c1821610xOW2, list.get(i));
            }
        }
        if (this.i) {
            c1821610xOW = this.f7392m;
        } else {
            c1821610xOW = this.l;
        }
        LJIILL(c1821610xOW);
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            C1821510xOM c1821510xOM2 = list.get(i2);
            LJ(c1821510xOM2.LIZ, c1821510xOM2.LIZLLL, c1821510xOM2.LIZJ, false, false, null);
        }
        function0.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(java.lang.Long r9, com.bytedance.android.xr.xrsdk_api.model.CallerState r10) {
        /*
            r8 = this;
            com.bytedance.android.xr.log.XrRtcLogger r3 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            r2 = 4
            java.lang.String r1 = "[xr_preview] SingleMemberDisplayDelegate"
            java.lang.String r0 = "onFloatWindowShow"
            r6 = 0
            X.C1822560xQ3.LIZLLL(r3, r1, r0, r6, r2)
            X.0xOW r0 = r8.LJIJ()
            r7 = 1
            if (r0 == 0) goto L15
            r0.setFloatWindow(r7)
        L15:
            X.0xOW r0 = r8.LJIILLIIL(r6)
            if (r0 == 0) goto L1e
            r0.setFloatWindow(r7)
        L1e:
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r8.c
            r3 = 0
            if (r0 == 0) goto L65
            boolean r0 = r0.LJJIIZI()
            if (r0 != r7) goto L65
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r8.c
            int r0 = r0.LJIILJJIL()
            if (r0 == r7) goto L77
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r8.c
            java.util.List r0 = r0.LJIILL()
            if (r0 == 0) goto L65
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r0.iterator()
        L42:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L5f
            java.lang.Object r2 = r4.next()
            r1 = r2
            com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant r1 = (com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant) r1
            boolean r0 = r1.isOnTheCall()
            if (r0 != 0) goto L5b
            boolean r0 = r1.isAccepted()
            if (r0 == 0) goto L42
        L5b:
            r5.add(r2)
            goto L42
        L5f:
            int r0 = r5.size()
            if (r0 >= r7) goto L77
        L65:
            long r4 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            if (r9 == 0) goto L73
            long r1 = r9.longValue()
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 == 0) goto L8c
        L73:
            com.bytedance.android.xr.xrsdk_api.model.CallerState r0 = com.bytedance.android.xr.xrsdk_api.model.CallerState.ACCEPTED
            if (r10 != r0) goto L8c
        L77:
            kotlin.jvm.internal.ALambdaS867S0100000_36 r2 = new kotlin.jvm.internal.ALambdaS867S0100000_36
            r0 = 141(0x8d, float:1.98E-43)
            r2.<init>(r8, r0)
            androidx.lifecycle.MutableLiveData<com.bytedance.android.xr.xrsdk_api.business.IAvCallViewController$AvCallPreviewStyle> r0 = r8.g
            java.lang.Object r1 = r0.getValue()
            com.bytedance.android.xr.xrsdk_api.business.IAvCallViewController$AvCallPreviewStyle r0 = com.bytedance.android.xr.xrsdk_api.business.IAvCallViewController$AvCallPreviewStyle.AVERAGE
            if (r1 != r0) goto Ld9
            r8.LJJIII(r2, r3)
        L8b:
            return
        L8c:
            X.0xOW r1 = r8.LJIILLIIL(r6)
            r2 = 12
            if (r1 == 0) goto L9f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            float r0 = X.C1814110xCQ.LIZIZ(r0)
            r1.setCornerRadius(r0)
        L9f:
            X.0xOW r1 = r8.LJIJ()
            if (r1 == 0) goto Lb0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            float r0 = X.C1814110xCQ.LIZIZ(r0)
            r1.setCornerRadius(r0)
        Lb0:
            X.0xOW r0 = r8.f7392m
            if (r0 == 0) goto Lb7
            X.C1822360xPj.LJFF(r0)
        Lb7:
            android.widget.TextView r0 = r8.f
            if (r0 == 0) goto Lbe
            r0.setVisibility(r3)
        Lbe:
            android.widget.TextView r1 = r8.f
            if (r1 == 0) goto Lcf
            r0 = 60
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            float r0 = X.C1814110xCQ.LIZIZ(r0)
            r1.setTranslationY(r0)
        Lcf:
            android.widget.TextView r1 = r8.f
            if (r1 == 0) goto L8b
            java.lang.String r0 = "等待接听..."
            r1.setText(r0)
            return
        Ld9:
            r2.invoke()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.view.SingleMemberDisplayDelegate.LJIL(java.lang.Long, com.bytedance.android.xr.xrsdk_api.model.CallerState):void");
    }

    public final void LJJII(final Function0 function0, final boolean z) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerPreviewLayout, anim=");
        sb.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, "[xr_preview] SingleMemberDisplayDelegate", StringBuilderCache.release(sb), null, 4);
        C1821610xOW c1821610xOWLJIILLIIL = LJIILLIIL(null);
        if (c1821610xOWLJIILLIIL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1821610xOWLJIILLIIL, this.j);
        }
        ((C1822000xP9) this.p.getValue()).LIZ.o = System.currentTimeMillis();
        C1821610xOW c1821610xOW = this.f7392m;
        if (c1821610xOW != null) {
            C1822360xPj.LJI(c1821610xOW);
        }
        AvCallPreviewConfig.LIZ.getClass();
        if ((AvCallPreviewConfig.LIZ() || AvCallPreviewConfig.LIZJ || AvCallPreviewConfig.LIZLLL || this.g.getValue() == IAvCallViewController$AvCallPreviewStyle.AVERAGE) && !this.d.invoke().booleanValue()) {
            C1821610xOW c1821610xOWLJIILLIIL2 = LJIILLIIL(null);
            if (c1821610xOWLJIILLIIL2 != null) {
                TimonTransmit.android_view_View_post(c1821610xOWLJIILLIIL2, new Runnable() { // from class: X.0xOR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final SingleMemberDisplayDelegate singleMemberDisplayDelegate = this.a;
                        final boolean z2 = z;
                        final Function0<Unit> function02 = function0;
                        singleMemberDisplayDelegate.getClass();
                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("triggerAverageLayout, connect=");
                        sb2.append(z2);
                        sb2.append(", smallViewIsRemote=");
                        sb2.append(singleMemberDisplayDelegate.i);
                        sb2.append(", isRemoteUporSmall: ");
                        sb2.append(singleMemberDisplayDelegate.i);
                        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_preview] SingleMemberDisplayDelegate", StringBuilderCache.release(sb2), 1);
                        final RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                        final C1821610xOW c1821610xOW2 = singleMemberDisplayDelegate.l;
                        final C1821610xOW c1821610xOW3 = singleMemberDisplayDelegate.f7392m;
                        if (c1821610xOW2 != null && c1821610xOW3 != null) {
                            singleMemberDisplayDelegate.g.setValue(IAvCallViewController$AvCallPreviewStyle.AVERAGE);
                            singleMemberDisplayDelegate.k = AvCallPreviewConfig.AvPreviewRegion.REGION_TWO;
                            c1821610xOW2.setOnMoveGestureListener(singleMemberDisplayDelegate.LJIIZILJ(c1821610xOW2));
                            c1821610xOW3.setOnMoveGestureListener(singleMemberDisplayDelegate.LJIIZILJ(c1821610xOW3));
                            if (singleMemberDisplayDelegate.i) {
                                TimonTransmit.android_view_View_post(c1821610xOW3, new Runnable() { // from class: X.0xPS
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1821540xOP c1821540xOP = C1821540xOP.LIZ;
                                        C1821610xOW c1821610xOW4 = c1821610xOW3;
                                        RelativeLayout.LayoutParams layoutParams2 = layoutParams;
                                        int i = layoutParams2.width;
                                        int i2 = layoutParams2.height;
                                        c1821610xOW4.getWidth();
                                        float height = c1821610xOW3.getHeight();
                                        Function0<Unit> function03 = function02;
                                        c1821540xOP.getClass();
                                        C1821540xOP.LIZJ(c1821610xOW4, i, i2, false, height, true, function03);
                                    }
                                });
                                TimonTransmit.android_view_View_post(c1821610xOW2, new Runnable() { // from class: com.bytedance.android.xr.fusion.view.SingleMemberDisplayDelegate$triggerAverageLayout$2
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1821540xOP c1821540xOP = C1821540xOP.LIZ;
                                        C1821610xOW c1821610xOW4 = c1821610xOW2;
                                        RelativeLayout.LayoutParams layoutParams2 = layoutParams;
                                        int i = layoutParams2.width;
                                        int i2 = layoutParams2.height;
                                        boolean z3 = z2;
                                        c1821610xOW4.getWidth();
                                        float height = c1821610xOW2.getHeight();
                                        ALambdaS561S0200000_36 aLambdaS561S0200000_36 = new ALambdaS561S0200000_36(singleMemberDisplayDelegate, (SingleMemberDisplayDelegate) function02, (Function0<Unit>) 58);
                                        c1821540xOP.getClass();
                                        C1821540xOP.LIZJ(c1821610xOW4, i, i2, z3, height, false, aLambdaS561S0200000_36);
                                    }
                                });
                                View view = singleMemberDisplayDelegate.e;
                                if (view != null) {
                                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0xPQ
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C1821540xOP c1821540xOP = C1821540xOP.LIZ;
                                            View view2 = singleMemberDisplayDelegate.e;
                                            RelativeLayout.LayoutParams layoutParams2 = layoutParams;
                                            int i = layoutParams2.width;
                                            int i2 = layoutParams2.height;
                                            boolean z3 = z2;
                                            view2.getWidth();
                                            float height = singleMemberDisplayDelegate.e.getHeight();
                                            Function0<Unit> function03 = function02;
                                            c1821540xOP.getClass();
                                            C1821540xOP.LIZJ(view2, i, i2, z3, height, true, function03);
                                        }
                                    });
                                }
                            } else {
                                TimonTransmit.android_view_View_post(c1821610xOW3, new Runnable() { // from class: X.0xPT
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1821540xOP c1821540xOP = C1821540xOP.LIZ;
                                        C1821610xOW c1821610xOW4 = c1821610xOW3;
                                        RelativeLayout.LayoutParams layoutParams2 = layoutParams;
                                        int i = layoutParams2.width;
                                        int i2 = layoutParams2.height;
                                        c1821610xOW4.getWidth();
                                        float height = c1821610xOW3.getHeight();
                                        Function0<Unit> function03 = function02;
                                        c1821540xOP.getClass();
                                        C1821540xOP.LIZJ(c1821610xOW4, i, i2, false, height, false, function03);
                                    }
                                });
                                TimonTransmit.android_view_View_post(c1821610xOW2, new Runnable() { // from class: com.bytedance.android.xr.fusion.view.SingleMemberDisplayDelegate$triggerAverageLayout$5
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1821540xOP c1821540xOP = C1821540xOP.LIZ;
                                        C1821610xOW c1821610xOW4 = c1821610xOW2;
                                        RelativeLayout.LayoutParams layoutParams2 = layoutParams;
                                        int i = layoutParams2.width;
                                        int i2 = layoutParams2.height;
                                        boolean z3 = z2;
                                        c1821610xOW4.getWidth();
                                        float height = c1821610xOW2.getHeight();
                                        ALambdaS561S0200000_36 aLambdaS561S0200000_36 = new ALambdaS561S0200000_36(singleMemberDisplayDelegate, (SingleMemberDisplayDelegate) function02, (Function0<Unit>) 59);
                                        c1821540xOP.getClass();
                                        C1821540xOP.LIZJ(c1821610xOW4, i, i2, z3, height, true, aLambdaS561S0200000_36);
                                    }
                                });
                                View view2 = singleMemberDisplayDelegate.e;
                                if (view2 != null) {
                                    TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0xPR
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C1821540xOP c1821540xOP = C1821540xOP.LIZ;
                                            View view3 = singleMemberDisplayDelegate.e;
                                            RelativeLayout.LayoutParams layoutParams2 = layoutParams;
                                            int i = layoutParams2.width;
                                            int i2 = layoutParams2.height;
                                            boolean z3 = z2;
                                            view3.getWidth();
                                            float height = singleMemberDisplayDelegate.e.getHeight();
                                            Function0<Unit> function03 = function02;
                                            c1821540xOP.getClass();
                                            C1821540xOP.LIZJ(view3, i, i2, z3, height, true, function03);
                                        }
                                    });
                                }
                            }
                            singleMemberDisplayDelegate.LJIILL(null);
                            return;
                        }
                        if (function02 == null) {
                            return;
                        }
                        function02.invoke();
                    }
                });
                return;
            }
            return;
        }
        C1821610xOW c1821610xOWLJIILLIIL3 = LJIILLIIL(null);
        if (c1821610xOWLJIILLIIL3 == null) {
            return;
        }
        TimonTransmit.android_view_View_post(c1821610xOWLJIILLIIL3, new Runnable() { // from class: X.0xPO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJIII(function0, z);
            }
        });
    }

    public final void LJJIII(final Function0 function0, final boolean z) {
        final C1821610xOW c1821610xOW;
        C1821610xOW c1821610xOW2;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerTraditionalLayout, connect, isRemoteUpOrSmall=");
        sb.append(this.i);
        sb.append(" anim = ");
        sb.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] SingleMemberDisplayDelegate", StringBuilderCache.release(sb), 1);
        if (this.i) {
            c1821610xOW = this.f7392m;
            c1821610xOW2 = this.l;
        } else {
            c1821610xOW = this.l;
            c1821610xOW2 = this.f7392m;
        }
        if (this.l != null && this.f7392m != null) {
            this.g.setValue(IAvCallViewController$AvCallPreviewStyle.TRADITIONAL);
            if (c1821610xOW != null) {
                c1821610xOW.setOnMoveGestureListener(LJIIZILJ(c1821610xOW));
                AvCallPreviewConfig.LIZ.getClass();
                c1821610xOW.setCornerRadius(AvCallPreviewConfig.LJI);
                c1821610xOW.setVisibility(0);
                TimonTransmit.android_view_View_post(c1821610xOW, new Runnable() { // from class: com.bytedance.android.xr.fusion.view.SingleMemberDisplayDelegate$triggerTraditionalLayout$1$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SingleMemberDisplayDelegate singleMemberDisplayDelegate = this.a;
                        C1821610xOW c1821610xOW3 = c1821610xOW;
                        boolean z2 = z;
                        ALambdaS561S0200000_36 aLambdaS561S0200000_36 = new ALambdaS561S0200000_36((Function0) function0, (Function0<Unit>) singleMemberDisplayDelegate, (SingleMemberDisplayDelegate) 60);
                        singleMemberDisplayDelegate.getClass();
                        if (z2) {
                            C1821540xOP c1821540xOP = C1821540xOP.LIZ;
                            ViewOnClickListenerC1274804s3 viewOnClickListenerC1274804s3 = singleMemberDisplayDelegate.r;
                            Float fValueOf = Float.valueOf(singleMemberDisplayDelegate.LJIJI());
                            singleMemberDisplayDelegate.LJIJJ();
                            c1821540xOP.getClass();
                            C1821540xOP.LJ(c1821610xOW3, viewOnClickListenerC1274804s3, true, fValueOf, aLambdaS561S0200000_36);
                            return;
                        }
                        C1821540xOP c1821540xOP2 = C1821540xOP.LIZ;
                        ViewOnClickListenerC1274804s3 viewOnClickListenerC1274804s32 = singleMemberDisplayDelegate.r;
                        Float fValueOf2 = Float.valueOf(singleMemberDisplayDelegate.LJIJI());
                        singleMemberDisplayDelegate.LJIJJ();
                        AFLambdaS334S0000000_36 aFLambdaS334S0000000_36 = AFLambdaS334S0000000_36.get$arr$(140);
                        c1821540xOP2.getClass();
                        C1821540xOP.LJ(c1821610xOW3, viewOnClickListenerC1274804s32, false, fValueOf2, aFLambdaS334S0000000_36);
                    }
                });
                c1821610xOW.w = false;
                if (c1821610xOW.f3765t.invoke().booleanValue()) {
                    C1822360xPj.LJFF(c1821610xOW.LJIIIIZZ(R.id._1k__res_0x7f0ab384));
                } else {
                    C1822360xPj.LJI(c1821610xOW.LJIIIIZZ(R.id._1k__res_0x7f0ab384));
                }
                C1822360xPj.LJFF(c1821610xOW.LJIIIIZZ(R.id._1k__res_0x7f0ab385));
                c1821610xOW.LJIIIIZZ(R.id.bcv).setVisibility(8);
            }
            View view = this.e;
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0xP8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1821540xOP c1821540xOP = C1821540xOP.LIZ;
                        SingleMemberDisplayDelegate singleMemberDisplayDelegate = this.a;
                        View view2 = singleMemberDisplayDelegate.e;
                        Float fValueOf = Float.valueOf(singleMemberDisplayDelegate.LJIJI());
                        Float.valueOf(this.a.LJIJJ());
                        c1821540xOP.getClass();
                        C1821540xOP.LJ(view2, null, false, fValueOf, null);
                        this.a.e.setClickable(false);
                    }
                });
            }
            if (c1821610xOW2 != null) {
                C1821540xOP.LIZ.getClass();
                C1821540xOP.LIZIZ(c1821610xOW2, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, false);
            }
            LJIILL(c1821610xOW);
            if (!z) {
                if (c1821610xOW != null) {
                    TimonTransmit.android_view_View_post(c1821610xOW, new Runnable() { // from class: X.0JZy
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Function0<Unit> function02 = function0;
                            if (function02 != null) {
                                function02.invoke();
                            }
                        }
                    });
                    return;
                } else {
                    if (function0 == null) {
                        return;
                    }
                    function0.invoke();
                    return;
                }
            }
            return;
        }
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x024f  */
    @Override // X.InterfaceC1822100xPJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(final android.view.View r27, boolean r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 787
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.view.SingleMemberDisplayDelegate.LJII(android.view.View, boolean):void");
    }

    @Override // X.InterfaceC1821500xOL
    public final void LIZIZ(Integer num, C1821510xOM callerModel, Function0<Unit> animateDoneCallback) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(callerModel, "callerModel");
        Intrinsics.checkNotNullParameter(animateDoneCallback, "animateDoneCallback");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addMember callerModel: ");
        sb.append(callerModel);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] SingleMemberDisplayDelegate", StringBuilderCache.release(sb), 1);
        C1821610xOW c1821610xOW = this.f7392m;
        if (c1821610xOW != null) {
            LJIILJJIL(c1821610xOW, callerModel);
        }
        LJ(callerModel.LIZ, callerModel.LIZLLL, callerModel.LIZJ, true, true, animateDoneCallback);
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJIIL(long j, Function1 onRemoveView, Function0 animateDoneCallback) {
        C1821510xOM currentModel;
        Intrinsics.checkNotNullParameter(animateDoneCallback, "animateDoneCallback");
        Intrinsics.checkNotNullParameter(onRemoveView, "onRemoveView");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeMember ");
        sb.append(j);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] SingleMemberDisplayDelegate", StringBuilderCache.release(sb), 1);
        C1821610xOW c1821610xOW = this.l;
        C1821610xOW c1821610xOW2 = this.f7392m;
        if (c1821610xOW != null && c1821610xOW2 != null && (currentModel = c1821610xOW2.getCurrentModel()) != null && j == currentModel.LIZ) {
            C1821540xOP c1821540xOP = C1821540xOP.LIZ;
            AvCallPreviewConfig.LIZ.getClass();
            int i = AvCallPreviewConfig.LJII;
            int i2 = AvCallPreviewConfig.LJIIIIZZ;
            c1821540xOP.getClass();
            C1821540xOP.LIZIZ(c1821610xOW, i, i2, true);
            this.i = true;
            c1821610xOW.setOnMoveGestureListener(null);
            C1822360xPj.LJFF(c1821610xOW2);
            View view = this.e;
            if (view != null) {
                view.setAlpha(0.0f);
            }
            c1821610xOW2.setCurrentModel(null);
        }
        List<C1821510xOM> list = this.b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C1821510xOM) obj).LIZ == j) {
                arrayList.add(obj);
            }
        }
        this.b.removeAll(arrayList);
        animateDoneCallback.invoke();
    }

    @Override // X.InterfaceC1822100xPJ
    public final void LJIIJJI(View host, AvCallPreviewConfig.AvPreviewRegion region, float f, float f2) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(region, "region");
        ViewCompat.setZ(host, 0.0f);
        boolean z = this.i;
        if (this.k != region && !this.s) {
            if (z) {
                AvCallPreviewConfig.LIZ.getClass();
                i = AvCallPreviewConfig.LJIIIZ;
            } else {
                AvCallPreviewConfig.LIZ.getClass();
                i = AvCallPreviewConfig.LJII;
            }
            if (z) {
                AvCallPreviewConfig.LIZ.getClass();
                i2 = AvCallPreviewConfig.LJIIJ;
            } else {
                AvCallPreviewConfig.LIZ.getClass();
                i2 = AvCallPreviewConfig.LJII;
            }
            C1821610xOW c1821610xOWLJIILLIIL = LJIILLIIL(host);
            if (c1821610xOWLJIILLIIL == null) {
                return;
            }
            MovedFrameLayout movedFrameLayout = (MovedFrameLayout) host;
            IAvCallViewController$AvCallPreviewStyle value = this.g.getValue();
            IAvCallViewController$AvCallPreviewStyle iAvCallViewController$AvCallPreviewStyle = IAvCallViewController$AvCallPreviewStyle.TRADITIONAL;
            if (value == iAvCallViewController$AvCallPreviewStyle) {
                int i3 = C1821760xOl.LIZIZ[region.ordinal()];
                if (i3 != 1) {
                    if (i3 == 2) {
                        this.g.setValue(IAvCallViewController$AvCallPreviewStyle.TRANSITION);
                        C1821540xOP c1821540xOP = C1821540xOP.LIZ;
                        c1821610xOWLJIILLIIL.getWidth();
                        float height = c1821610xOWLJIILLIIL.getHeight();
                        c1821540xOP.getClass();
                        C1821540xOP.LIZJ(c1821610xOWLJIILLIIL, i, i2, true, height, true, null);
                        View view = this.e;
                        if (view != null) {
                            C1821540xOP.LJIIIIZZ(view, movedFrameLayout.getTranslationX(), movedFrameLayout.getTranslationY(), false, new ALambdaS867S0100000_36(view, 144));
                        }
                    }
                } else {
                    this.g.setValue(IAvCallViewController$AvCallPreviewStyle.TRANSITION);
                    C1821540xOP c1821540xOP2 = C1821540xOP.LIZ;
                    c1821610xOWLJIILLIIL.getWidth();
                    float height2 = c1821610xOWLJIILLIIL.getHeight();
                    c1821540xOP2.getClass();
                    C1821540xOP.LIZJ(c1821610xOWLJIILLIIL, i, i2, true, height2, false, null);
                    View view2 = this.e;
                    if (view2 != null) {
                        C1821540xOP.LJIIIIZZ(view2, movedFrameLayout.getTranslationX(), movedFrameLayout.getTranslationY(), true, new ALambdaS867S0100000_36(view2, 143));
                    }
                }
            } else {
                IAvCallViewController$AvCallPreviewStyle value2 = this.g.getValue();
                IAvCallViewController$AvCallPreviewStyle iAvCallViewController$AvCallPreviewStyle2 = IAvCallViewController$AvCallPreviewStyle.TRANSITION;
                if (value2 == iAvCallViewController$AvCallPreviewStyle2) {
                    int i4 = C1821760xOl.LIZIZ[region.ordinal()];
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 == 4) {
                                    this.g.setValue(iAvCallViewController$AvCallPreviewStyle);
                                    C1821540xOP.LIZ.getClass();
                                    C1821540xOP.LIZIZ(c1821610xOWLJIILLIIL, i, i2, true);
                                    View view3 = this.e;
                                    if (view3 != null) {
                                        C1821540xOP.LJII(view3, movedFrameLayout.getTranslationX() + (movedFrameLayout.getWidth() / 2.0f), movedFrameLayout.getTranslationY() + (movedFrameLayout.getHeight() / 2.0f));
                                    }
                                }
                            } else {
                                this.g.setValue(iAvCallViewController$AvCallPreviewStyle);
                                C1821540xOP.LIZ.getClass();
                                C1821540xOP.LIZIZ(c1821610xOWLJIILLIIL, i, i2, true);
                                View view4 = this.e;
                                if (view4 != null) {
                                    C1821540xOP.LJII(view4, movedFrameLayout.getTranslationX() + (movedFrameLayout.getWidth() / 2.0f), movedFrameLayout.getTranslationY() + (movedFrameLayout.getHeight() / 2.0f));
                                }
                            }
                        } else {
                            this.g.setValue(iAvCallViewController$AvCallPreviewStyle2);
                            C1821540xOP.LIZ.getClass();
                            C1821540xOP.LJI(c1821610xOWLJIILLIIL, true, true);
                            View view5 = this.e;
                            if (view5 != null) {
                                C1821540xOP.LJI(view5, false, false);
                            }
                        }
                    } else {
                        this.g.setValue(iAvCallViewController$AvCallPreviewStyle2);
                        C1821540xOP.LIZ.getClass();
                        C1821540xOP.LJI(c1821610xOWLJIILLIIL, true, false);
                        View view6 = this.e;
                        if (view6 != null) {
                            C1821540xOP.LJI(view6, false, true);
                        }
                    }
                } else {
                    int i5 = C1821760xOl.LIZIZ[region.ordinal()];
                    if (i5 != 1) {
                        if (i5 != 2) {
                            if (i5 != 3) {
                                if (i5 == 4) {
                                    this.s = true;
                                    this.g.setValue(iAvCallViewController$AvCallPreviewStyle2);
                                    C1821540xOP.LIZ.getClass();
                                    C1821540xOP.LIZIZ(c1821610xOWLJIILLIIL, i, i2, true);
                                    C1821540xOP.LIZ(movedFrameLayout, f, f2, new ALambdaS561S0200000_36(this, movedFrameLayout, 57), new ALambdaS9S0100002_36(this, f, f2, 0));
                                }
                            } else {
                                this.s = true;
                                this.g.setValue(iAvCallViewController$AvCallPreviewStyle2);
                                C1821540xOP.LIZ.getClass();
                                C1821540xOP.LIZIZ(c1821610xOWLJIILLIIL, i, i2, true);
                                C1821540xOP.LIZ(movedFrameLayout, f, f2, new ALambdaS561S0200000_36(this, movedFrameLayout, 56), new ALambdaS9S0100002_36(this, f, f2, 1));
                            }
                        } else {
                            C1821540xOP.LIZ.getClass();
                            C1821540xOP.LJI(c1821610xOWLJIILLIIL, true, true);
                            View view7 = this.e;
                            if (view7 != null) {
                                C1821540xOP.LJI(view7, false, false);
                            }
                        }
                    } else {
                        C1821540xOP.LIZ.getClass();
                        C1821540xOP.LJI(c1821610xOWLJIILLIIL, true, false);
                        View view8 = this.e;
                        if (view8 != null) {
                            C1821540xOP.LJI(view8, false, true);
                        }
                    }
                }
            }
            this.k = region;
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0xOQ] */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0xPP] */
    public SingleMemberDisplayDelegate(Context context, ViewGroup containerView, List<C1821510xOM> memberList, XrRoomInfo xrRoomInfo, Function0<Boolean> useFloatWindowStyle) {
        IAvCallViewController$AvCallPreviewStyle iAvCallViewController$AvCallPreviewStyle;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        Intrinsics.checkNotNullParameter(useFloatWindowStyle, "useFloatWindowStyle");
        this.a = containerView;
        this.b = memberList;
        this.c = xrRoomInfo;
        this.d = useFloatWindowStyle;
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.lqf);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.bgm);
        MutableLiveData<IAvCallViewController$AvCallPreviewStyle> mutableLiveData = new MutableLiveData<>();
        this.g = mutableLiveData;
        this.k = AvCallPreviewConfig.AvPreviewRegion.REGION_ONE;
        this.n = new C1821490xOK(containerView, this, xrRoomInfo);
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 140));
        this.q = new Observer() { // from class: X.0xOQ
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IAvCallViewController$AvCallPreviewStyle iAvCallViewController$AvCallPreviewStyle2 = (IAvCallViewController$AvCallPreviewStyle) obj;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("avCallPreviewStyleLiveData observe: ");
                sb.append(this.a.g.getValue());
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] SingleMemberDisplayDelegate", StringBuilderCache.release(sb), 1);
                if (iAvCallViewController$AvCallPreviewStyle2 != IAvCallViewController$AvCallPreviewStyle.INIT) {
                    if (iAvCallViewController$AvCallPreviewStyle2 != IAvCallViewController$AvCallPreviewStyle.AVERAGE && !this.a.d.invoke().booleanValue()) {
                        this.a.LJJIFFI(false);
                    }
                    C1821610xOW c1821610xOWLJIILLIIL = this.a.LJIILLIIL(null);
                    C1821610xOW c1821610xOWLJIJ = this.a.LJIJ();
                    if (iAvCallViewController$AvCallPreviewStyle2 != null) {
                        int i = C1821920xP1.LIZ[iAvCallViewController$AvCallPreviewStyle2.ordinal()];
                        if (i != 1) {
                            if (i == 2) {
                                if (c1821610xOWLJIILLIIL != null) {
                                    SingleMemberDisplayDelegate singleMemberDisplayDelegate = this.a;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1821610xOWLJIILLIIL, singleMemberDisplayDelegate.j);
                                    c1821610xOWLJIILLIIL.setOnMoveGestureListener(singleMemberDisplayDelegate.LJIIZILJ(c1821610xOWLJIILLIIL));
                                }
                                if (c1821610xOWLJIJ != null) {
                                    SingleMemberDisplayDelegate singleMemberDisplayDelegate2 = this.a;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1821610xOWLJIJ, singleMemberDisplayDelegate2.j);
                                    c1821610xOWLJIJ.setOnMoveGestureListener(singleMemberDisplayDelegate2.LJIIZILJ(c1821610xOWLJIJ));
                                    return;
                                }
                                return;
                            }
                        } else {
                            if (c1821610xOWLJIILLIIL != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1821610xOWLJIILLIIL, this.a.j);
                            }
                            if (c1821610xOWLJIJ == null) {
                                return;
                            }
                            c1821610xOWLJIJ.setOnMoveGestureListener(this.a.LJIIZILJ(c1821610xOWLJIJ));
                            return;
                        }
                    }
                    this.a.getClass();
                }
            }
        };
        mutableLiveData.postValue(IAvCallViewController$AvCallPreviewStyle.INIT);
        AvCallPreviewConfig.LIZ.getClass();
        AvCallPreviewConfig.LIZJ = false;
        AvCallPreviewConfig.LIZLLL = false;
        if (AvCallPreviewConfig.LIZ()) {
            iAvCallViewController$AvCallPreviewStyle = IAvCallViewController$AvCallPreviewStyle.AVERAGE;
        } else {
            iAvCallViewController$AvCallPreviewStyle = IAvCallViewController$AvCallPreviewStyle.TRADITIONAL;
        }
        this.h = iAvCallViewController$AvCallPreviewStyle;
        this.r = C1812040x95.LIZ(new SingleMemberDisplayDelegate$onMainScreenAndSmallChange$1(this));
        this.v = new Runnable() { // from class: X.0xPP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TextView textView = this.a.f;
                if (textView != null) {
                    textView.setVisibility(8);
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0050  */
    @Override // X.InterfaceC1821500xOL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(long r7, com.bytedance.android.xr.xrsdk_api.model.CallerState r9, X.C1828450xZY r10, boolean r11, boolean r12, kotlin.jvm.functions.Function0<kotlin.Unit> r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.view.SingleMemberDisplayDelegate.LJ(long, com.bytedance.android.xr.xrsdk_api.model.CallerState, X.0xZY, boolean, boolean, kotlin.jvm.functions.Function0):void");
    }
}
