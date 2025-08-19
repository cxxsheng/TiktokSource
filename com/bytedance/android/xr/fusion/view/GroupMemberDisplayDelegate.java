package com.bytedance.android.xr.fusion.view;

import X.C1821510xOM;
import X.C1821610xOW;
import X.C1821660xOb;
import X.C1822130xPM;
import X.C1822140xPN;
import X.C1822360xPj;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.C1824700xTV;
import X.C1828450xZY;
import X.InterfaceC1818620xJh;
import X.InterfaceC1821500xOL;
import X.ViewOnClickListenerC1812500x9p;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.ab.XrClearInnerPush;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.business.IAvCallViewController$AvCallPreviewStyle;
import com.bytedance.android.xr.xrsdk_api.model.CallerState;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xr.xrsdk_api.model.RecordState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.zoom.XrPageZoomLargeExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS155S0400000_36;
import kotlin.jvm.internal.ALambdaS15S0400100_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class GroupMemberDisplayDelegate implements InterfaceC1821500xOL {
    public static final /* synthetic */ int h = 0;
    public final FrameLayout a;
    public final List<C1821510xOM> b;
    public final XrRoomInfo c;
    public volatile boolean d;
    public boolean e;
    public ViewOnClickListenerC1812500x9p f;
    public Runnable g;

    @Override // X.InterfaceC1821500xOL
    public final void LJFF(C1821660xOb c1821660xOb) {
    }

    @Override // X.InterfaceC1821500xOL
    public final IAvCallViewController$AvCallPreviewStyle LJI() {
        return null;
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJIIJ(boolean z) {
    }

    public final void LJIILLIIL() {
        Handler handler;
        Runnable runnable = this.g;
        if (runnable != null && (handler = this.a.getHandler()) != null) {
            QmiHandler.removeCallbacks2(handler, runnable);
        }
    }

    public final void LIZLLL() {
        final C1821610xOW c1821610xOW;
        C1821510xOM currentModel;
        this.e = true;
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            View viewLJIILIIL = LJIILIIL(i);
            if ((viewLJIILIIL instanceof C1821610xOW) && (c1821610xOW = (C1821610xOW) viewLJIILIIL) != null && (currentModel = c1821610xOW.getCurrentModel()) != null) {
                if (currentModel.LJFF == CameraState.OPEN) {
                    c1821610xOW.LJIIIIZZ(R.id.bcv).setVisibility(0);
                    XrUserManager.LJI(currentModel.LIZ, currentModel.LIZIZ, new InterfaceC1818620xJh() { // from class: com.bytedance.android.xr.group.commonpreview.CallingMemberInfoDisplayView$updateChatRoomSmallAvatar$1$1
                        @Override // X.InterfaceC1818620xJh
                        public final void onFail(String str) {
                        }

                        @Override // X.InterfaceC1818620xJh
                        public final void LIZ(C1824700xTV user) {
                            Intrinsics.checkNotNullParameter(user, "user");
                            C1822620xQ9.LIZLLL(new ALambdaS561S0200000_36(c1821610xOW, user, 65));
                        }
                    });
                } else {
                    c1821610xOW.LJIIIIZZ(R.id.bcv).setVisibility(8);
                }
            }
        }
    }

    public final void LJIIZILJ() throws Resources.NotFoundException {
        boolean z;
        long jLIZJ;
        View viewLJIILIIL;
        Object next;
        boolean z2;
        ServerRoom serverRoom;
        Long fromImUid;
        View viewLJIILIIL2;
        Object next2;
        boolean z3;
        XrRoomInfo xrRoomInfo;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "[xr_preview] GroupMemberDisplayDelegate", "showIncomingPage", null, 4);
        this.d = true;
        int size = this.b.size();
        XrRoomInfo xrRoomInfo2 = this.c;
        int i = 0;
        if (xrRoomInfo2 != null && !xrRoomInfo2.LJJIJL()) {
            z = true;
        } else {
            z = false;
        }
        if (z || (XrClearInnerPush.LIZJ && (xrRoomInfo = this.c) != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo.LJIIIZ()) != null && !xrCollectDeviceManagerLJIIIZ.LIZLLL())) {
            XrRoomInfo xrRoomInfo3 = this.c;
            if (xrRoomInfo3 != null && (serverRoom = xrRoomInfo3.LIZJ) != null && (fromImUid = serverRoom.getFromImUid()) != null) {
                jLIZJ = fromImUid.longValue();
            } else {
                jLIZJ = XrUserManager.LIZJ();
            }
            int i2 = 0;
            for (Object obj : this.b) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (((C1821510xOM) obj).LIZ == jLIZJ && (viewLJIILIIL = LJIILIIL(i2)) != null && (viewLJIILIIL instanceof C1821610xOW)) {
                    C1821610xOW c1821610xOW = (C1821610xOW) viewLJIILIIL;
                    c1821610xOW.setVisibility(i);
                    Iterator<T> it = this.b.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((C1821510xOM) next).LIZ == jLIZJ) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C1821510xOM c1821510xOM = (C1821510xOM) next;
                    if (c1821510xOM != null) {
                        if (size > 2 && (size != 3 || i2 != 2)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!XrPageZoomLargeExp.LIZ()) {
                            z2 = false;
                        }
                        LJII(c1821610xOW, z2, c1821510xOM);
                    }
                }
                i2 = i3;
                i = 0;
            }
            return;
        }
        int i4 = 0;
        for (Object obj2 : this.b) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (((C1821510xOM) obj2).LIZ == XrUserManager.LIZJ() && (viewLJIILIIL2 = LJIILIIL(i4)) != null && (viewLJIILIIL2 instanceof C1821610xOW)) {
                C1821610xOW c1821610xOW2 = (C1821610xOW) viewLJIILIIL2;
                c1821610xOW2.setVisibility(0);
                Iterator<T> it2 = this.b.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (((C1821510xOM) next2).LIZ == XrUserManager.LIZJ()) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                C1821510xOM c1821510xOM2 = (C1821510xOM) next2;
                if (c1821510xOM2 != null) {
                    if (size > 2 && (size != 3 || i4 != 2)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!XrPageZoomLargeExp.LIZ()) {
                        z3 = false;
                    }
                    LJII(c1821610xOW2, z3, c1821510xOM2);
                }
            }
            i4 = i5;
        }
    }

    public final View LJIILIIL(int i) {
        View childAt = this.a.getChildAt(i);
        if (childAt == null) {
            return this.a;
        }
        return childAt;
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJIIIIZZ(ViewOnClickListenerC1812500x9p viewOnClickListenerC1812500x9p) {
        int childCount = this.a.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewLJIILIIL = LJIILIIL(i);
            if ((viewLJIILIIL instanceof C1821610xOW) && viewLJIILIIL != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJIILIIL, viewOnClickListenerC1812500x9p);
            }
        }
        this.f = viewOnClickListenerC1812500x9p;
    }

    public final C1821610xOW LJIILJJIL(long j) {
        C1821610xOW c1821610xOW;
        C1821510xOM currentModel;
        int childCount = this.a.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewLJIILIIL = LJIILIIL(i);
            if ((viewLJIILIIL instanceof C1821610xOW) && (currentModel = (c1821610xOW = (C1821610xOW) viewLJIILIIL).getCurrentModel()) != null && currentModel.LIZ == j) {
                return c1821610xOW;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003b A[Catch: all -> 0x0067, TryCatch #0 {, blocks: (B:4:0x0003, B:5:0x0005, B:7:0x003b, B:9:0x0041, B:18:0x0050, B:20:0x005f, B:21:0x0062), top: B:27:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LJIILL(java.util.List<X.C1821510xOM> r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            if (r7 != 0) goto L5
            java.util.List<X.0xOM> r7 = r6.b     // Catch: java.lang.Throwable -> L67
        L5:
            com.bytedance.android.xr.log.XrRtcLogger r4 = com.bytedance.android.xr.log.XrRtcLogger.LIZ     // Catch: java.lang.Throwable -> L67
            java.lang.String r3 = "[xr_preview] GroupMemberDisplayDelegate"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L67
            java.lang.String r0 = "refreshContainer, childCount = "
            r1.append(r0)     // Catch: java.lang.Throwable -> L67
            android.widget.FrameLayout r0 = r6.a     // Catch: java.lang.Throwable -> L67
            int r0 = r0.getChildCount()     // Catch: java.lang.Throwable -> L67
            r1.append(r0)     // Catch: java.lang.Throwable -> L67
            java.lang.String r0 = ", refreshMemberList.size = "
            r1.append(r0)     // Catch: java.lang.Throwable -> L67
            int r0 = r7.size()     // Catch: java.lang.Throwable -> L67
            r1.append(r0)     // Catch: java.lang.Throwable -> L67
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L67
            r1 = 1
            r0 = 0
            X.C1822560xQ3.LIZLLL(r4, r0, r3, r2, r1)     // Catch: java.lang.Throwable -> L67
            int r5 = r7.size()     // Catch: java.lang.Throwable -> L67
            int r4 = r7.size()     // Catch: java.lang.Throwable -> L67
            r3 = 0
        L39:
            if (r3 >= r4) goto L65
            android.view.View r2 = r6.LJIILIIL(r3)     // Catch: java.lang.Throwable -> L67
            if (r2 == 0) goto L62
            boolean r0 = r2 instanceof X.C1821610xOW     // Catch: java.lang.Throwable -> L67
            if (r0 == 0) goto L62
            r1 = 2
            if (r5 <= r1) goto L4f
            r0 = 3
            if (r5 != r0) goto L4d
            if (r3 == r1) goto L4f
        L4d:
            r1 = 1
            goto L50
        L4f:
            r1 = 0
        L50:
            X.0xOW r2 = (X.C1821610xOW) r2     // Catch: java.lang.Throwable -> L67
            java.lang.Object r0 = r7.get(r3)     // Catch: java.lang.Throwable -> L67
            X.0xOM r0 = (X.C1821510xOM) r0     // Catch: java.lang.Throwable -> L67
            LJII(r2, r1, r0)     // Catch: java.lang.Throwable -> L67
            boolean r0 = r6.e     // Catch: java.lang.Throwable -> L67
            if (r0 == 0) goto L62
            r6.LIZLLL()     // Catch: java.lang.Throwable -> L67
        L62:
            int r3 = r3 + 1
            goto L39
        L65:
            monitor-exit(r6)
            return
        L67:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.view.GroupMemberDisplayDelegate.LJIILL(java.util.List):void");
    }

    @Override // X.InterfaceC1821500xOL
    public final void LIZJ(int i, long j) {
        LJIILJJIL(j);
    }

    @Override // X.InterfaceC1821500xOL
    public final void LIZ(long j, CameraState status) throws Resources.NotFoundException {
        Object next;
        XrRoomInfo xrRoomInfo;
        long jLIZJ;
        View viewLJIILIIL;
        Object next2;
        boolean z;
        Long fromImUid;
        Object next3;
        boolean z2;
        XrRoomInfo xrRoomInfo2;
        Intrinsics.checkNotNullParameter(status, "status");
        if (this.d && (xrRoomInfo2 = this.c) != null && xrRoomInfo2.LJJIIZI()) {
            LJIIIZ(this.b, new IFusionMemberDisplayDelegate$initDisplayLayout$1());
        }
        C1821610xOW c1821610xOWLJIILJJIL = LJIILJJIL(j);
        if (c1821610xOWLJIILJJIL != null) {
            c1821610xOWLJIILJJIL.LJIILIIL(status);
        } else {
            Iterator<T> it = this.b.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C1821510xOM) next).LIZ == j) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1821510xOM c1821510xOM = (C1821510xOM) next;
            if (c1821510xOM != null) {
                c1821510xOM.LJFF = status;
            }
        }
        if (j == XrUserManager.LIZJ()) {
            XrRoomInfo xrRoomInfo3 = this.c;
            if ((xrRoomInfo3 != null && xrRoomInfo3.LJJII()) || ((xrRoomInfo = this.c) != null && xrRoomInfo.LJJIJIIJI())) {
                int size = this.b.size();
                if (status == CameraState.OPEN) {
                    int i = 0;
                    for (Object obj : this.b) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (((C1821510xOM) obj).LIZ == j) {
                            View viewLJIILIIL2 = LJIILIIL(i);
                            if (viewLJIILIIL2 instanceof C1821610xOW) {
                                Iterator<T> it2 = this.b.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        next3 = it2.next();
                                        if (((C1821510xOM) next3).LIZ == j) {
                                            break;
                                        }
                                    } else {
                                        next3 = null;
                                        break;
                                    }
                                }
                                C1821510xOM c1821510xOM2 = (C1821510xOM) next3;
                                if (c1821510xOM2 != null) {
                                    if (size > 2 && (size != 3 || i != 2)) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    C1821610xOW c1821610xOW = (C1821610xOW) viewLJIILIIL2;
                                    if (!XrPageZoomLargeExp.LIZ()) {
                                        z2 = false;
                                    }
                                    LJII(c1821610xOW, z2, c1821510xOM2);
                                    c1821610xOW.LJIIJJI(Boolean.TRUE);
                                    c1821610xOW.LJIIJ();
                                    C1822360xPj.LJI(viewLJIILIIL2);
                                }
                            }
                        } else if (this.c.LJJIJIIJI()) {
                            View viewLJIILIIL3 = LJIILIIL(i);
                            if (viewLJIILIIL3 instanceof C1821610xOW) {
                                C1822360xPj.LJFF(viewLJIILIIL3);
                            }
                        }
                        i = i2;
                    }
                    return;
                }
                ServerRoom serverRoom = this.c.LIZJ;
                if (serverRoom != null && (fromImUid = serverRoom.getFromImUid()) != null) {
                    jLIZJ = fromImUid.longValue();
                } else {
                    jLIZJ = XrUserManager.LIZJ();
                }
                int i3 = 0;
                for (Object obj2 : this.b) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (((C1821510xOM) obj2).LIZ == jLIZJ) {
                        View viewLJIILIIL4 = LJIILIIL(i3);
                        if (viewLJIILIIL4 instanceof C1821610xOW) {
                            Iterator<T> it3 = this.b.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next2 = it3.next();
                                    if (((C1821510xOM) next2).LIZ == jLIZJ) {
                                        break;
                                    }
                                } else {
                                    next2 = null;
                                    break;
                                }
                            }
                            C1821510xOM c1821510xOM3 = (C1821510xOM) next2;
                            if (c1821510xOM3 != null) {
                                if (size > 2 && (size != 3 || i3 != 2)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                C1821610xOW c1821610xOW2 = (C1821610xOW) viewLJIILIIL4;
                                if (!XrPageZoomLargeExp.LIZ()) {
                                    z = false;
                                }
                                LJII(c1821610xOW2, z, c1821510xOM3);
                                c1821610xOW2.LJIIJJI(Boolean.FALSE);
                                C1822360xPj.LJI(viewLJIILIIL4);
                            }
                        }
                    } else if (this.c.LJJIJIIJI() && (viewLJIILIIL = LJIILIIL(i3)) != null && (viewLJIILIIL instanceof C1821610xOW)) {
                        C1822360xPj.LJFF(viewLJIILIIL);
                    }
                    i3 = i4;
                }
            }
        }
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJIIIZ(List<C1821510xOM> memberList, final Function0<Unit> initEnd) {
        XrRoomInfo xrRoomInfo;
        boolean z;
        boolean z2;
        boolean z3;
        Handler handler;
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        Intrinsics.checkNotNullParameter(initEnd, "initEnd");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initDisplayLayout, width = ");
        sb.append(this.a.getWidth());
        sb.append(", height = ");
        sb.append(this.a.getHeight());
        sb.append(", memberList: ");
        sb.append(memberList.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] GroupMemberDisplayDelegate", StringBuilderCache.release(sb), 1);
        synchronized (this) {
            XrRoomInfo xrRoomInfo2 = this.c;
            if ((xrRoomInfo2 != null && xrRoomInfo2.LJJIIZI()) || ((xrRoomInfo = this.c) != null && xrRoomInfo.LJJ())) {
                z = true;
            } else {
                z = false;
            }
            XrRoomInfo xrRoomInfo3 = this.c;
            if (xrRoomInfo3 != null && xrRoomInfo3.LJJIFFI()) {
                z2 = true;
            } else {
                z2 = false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("layoutDisplayContainer, memberList.size = ");
            sb2.append(memberList.size());
            sb2.append(", onCall = ");
            sb2.append(z);
            sb2.append(", isCallee: ");
            sb2.append(z2);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] GroupMemberDisplayDelegate", StringBuilderCache.release(sb2), 1);
            if (!z && z2) {
                LJIIZILJ();
                initEnd.invoke();
            } else {
                if (this.d) {
                    int i = 0;
                    for (Object obj : memberList) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (((C1821510xOM) obj).LIZ == XrUserManager.LIZJ()) {
                            View viewLJIILIIL = LJIILIIL(i);
                            if (viewLJIILIIL instanceof C1821610xOW) {
                                ((C1821610xOW) viewLJIILIIL).setVisibility(8);
                            }
                        }
                        i = i2;
                    }
                    Iterator<View> it = new C1822130xPM(this.a).iterator();
                    while (true) {
                        C1822140xPN c1822140xPN = (C1822140xPN) it;
                        if (!c1822140xPN.hasNext()) {
                            break;
                        }
                        View view = (View) c1822140xPN.next();
                        if (view instanceof C1821610xOW) {
                            ((C1821610xOW) view).setVisibility(8);
                        }
                    }
                }
                this.d = false;
                final int size = memberList.size();
                Runnable runnable = this.g;
                if (runnable != null && (handler = this.a.getHandler()) != null) {
                    QmiHandler.removeCallbacks2(handler, runnable);
                }
                Runnable runnable2 = new Runnable() { // from class: X.0xOn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int width = this.a.a.getWidth();
                        int height = this.a.a.getHeight();
                        switch (size) {
                            case 1:
                                this.a.LJIILIIL(0).setVisibility(0);
                                break;
                            case 2:
                                View viewLJIILIIL2 = this.a.LJIILIIL(0);
                                View viewLJIILIIL3 = this.a.LJIILIIL(1);
                                viewLJIILIIL2.setVisibility(0);
                                viewLJIILIIL3.setVisibility(0);
                                viewLJIILIIL2.setScaleY(0.5f);
                                viewLJIILIIL3.setScaleY(0.5f);
                                float f = 4;
                                viewLJIILIIL2.setTranslationY(((-height) * 1.0f) / f);
                                viewLJIILIIL3.setTranslationY((height * 1.0f) / f);
                                break;
                            case 3:
                                View viewLJIILIIL4 = this.a.LJIILIIL(0);
                                View viewLJIILIIL5 = this.a.LJIILIIL(1);
                                View viewLJIILIIL6 = this.a.LJIILIIL(2);
                                viewLJIILIIL4.setVisibility(0);
                                viewLJIILIIL5.setVisibility(0);
                                viewLJIILIIL6.setVisibility(0);
                                viewLJIILIIL4.setScaleY(0.5f);
                                viewLJIILIIL5.setScaleY(0.5f);
                                viewLJIILIIL6.setScaleY(0.5f);
                                viewLJIILIIL4.setScaleX(0.5f);
                                viewLJIILIIL5.setScaleX(0.5f);
                                float f2 = 4;
                                float f3 = ((-height) * 1.0f) / f2;
                                viewLJIILIIL4.setTranslationY(f3);
                                viewLJIILIIL5.setTranslationY(f3);
                                viewLJIILIIL6.setTranslationY((height * 1.0f) / f2);
                                viewLJIILIIL4.setTranslationX(((-width) * 1.0f) / f2);
                                viewLJIILIIL5.setTranslationX((width * 1.0f) / f2);
                                break;
                            case 4:
                                View viewLJIILIIL7 = this.a.LJIILIIL(0);
                                View viewLJIILIIL8 = this.a.LJIILIIL(1);
                                View viewLJIILIIL9 = this.a.LJIILIIL(2);
                                View viewLJIILIIL10 = this.a.LJIILIIL(3);
                                viewLJIILIIL7.setVisibility(0);
                                viewLJIILIIL8.setVisibility(0);
                                viewLJIILIIL9.setVisibility(0);
                                viewLJIILIIL10.setVisibility(0);
                                viewLJIILIIL7.setScaleY(0.5f);
                                viewLJIILIIL8.setScaleY(0.5f);
                                viewLJIILIIL9.setScaleY(0.5f);
                                viewLJIILIIL10.setScaleY(0.5f);
                                viewLJIILIIL7.setScaleX(0.5f);
                                viewLJIILIIL8.setScaleX(0.5f);
                                viewLJIILIIL9.setScaleX(0.5f);
                                viewLJIILIIL10.setScaleX(0.5f);
                                float f4 = 4;
                                float f5 = ((-height) * 1.0f) / f4;
                                viewLJIILIIL7.setTranslationY(f5);
                                viewLJIILIIL8.setTranslationY(f5);
                                float f6 = (height * 1.0f) / f4;
                                viewLJIILIIL9.setTranslationY(f6);
                                viewLJIILIIL10.setTranslationY(f6);
                                float f7 = ((-width) * 1.0f) / f4;
                                viewLJIILIIL7.setTranslationX(f7);
                                float f8 = (width * 1.0f) / f4;
                                viewLJIILIIL8.setTranslationX(f8);
                                viewLJIILIIL9.setTranslationX(f7);
                                viewLJIILIIL10.setTranslationX(f8);
                                break;
                            case 5:
                                View viewLJIILIIL11 = this.a.LJIILIIL(0);
                                View viewLJIILIIL12 = this.a.LJIILIIL(1);
                                View viewLJIILIIL13 = this.a.LJIILIIL(2);
                                View viewLJIILIIL14 = this.a.LJIILIIL(3);
                                View viewLJIILIIL15 = this.a.LJIILIIL(4);
                                viewLJIILIIL11.setVisibility(0);
                                viewLJIILIIL12.setVisibility(0);
                                viewLJIILIIL13.setVisibility(0);
                                viewLJIILIIL14.setVisibility(0);
                                viewLJIILIIL15.setVisibility(0);
                                viewLJIILIIL11.setScaleY(0.33333334f);
                                viewLJIILIIL12.setScaleY(0.33333334f);
                                viewLJIILIIL13.setScaleY(0.33333334f);
                                viewLJIILIIL14.setScaleY(0.33333334f);
                                viewLJIILIIL15.setScaleY(0.33333334f);
                                viewLJIILIIL11.setScaleX(0.5f);
                                viewLJIILIIL12.setScaleX(0.5f);
                                viewLJIILIIL13.setScaleX(0.5f);
                                viewLJIILIIL14.setScaleX(0.5f);
                                viewLJIILIIL15.setScaleX(1.0f);
                                float f9 = 3;
                                float f10 = ((-height) * 1.0f) / f9;
                                viewLJIILIIL11.setTranslationY(f10);
                                viewLJIILIIL12.setTranslationY(f10);
                                viewLJIILIIL13.setTranslationY(0.0f);
                                viewLJIILIIL14.setTranslationY(0.0f);
                                viewLJIILIIL15.setTranslationY((height * 1.0f) / f9);
                                float f11 = 4;
                                float f12 = ((-width) * 1.0f) / f11;
                                viewLJIILIIL11.setTranslationX(f12);
                                float f13 = (width * 1.0f) / f11;
                                viewLJIILIIL12.setTranslationX(f13);
                                viewLJIILIIL13.setTranslationX(f12);
                                viewLJIILIIL14.setTranslationX(f13);
                                viewLJIILIIL15.setTranslationX(0.0f);
                                break;
                            case 6:
                                View viewLJIILIIL16 = this.a.LJIILIIL(0);
                                View viewLJIILIIL17 = this.a.LJIILIIL(1);
                                View viewLJIILIIL18 = this.a.LJIILIIL(2);
                                View viewLJIILIIL19 = this.a.LJIILIIL(3);
                                View viewLJIILIIL20 = this.a.LJIILIIL(4);
                                View viewLJIILIIL21 = this.a.LJIILIIL(5);
                                viewLJIILIIL16.setVisibility(0);
                                viewLJIILIIL17.setVisibility(0);
                                viewLJIILIIL18.setVisibility(0);
                                viewLJIILIIL19.setVisibility(0);
                                viewLJIILIIL20.setVisibility(0);
                                viewLJIILIIL21.setVisibility(0);
                                viewLJIILIIL16.setScaleY(0.33333334f);
                                viewLJIILIIL17.setScaleY(0.33333334f);
                                viewLJIILIIL18.setScaleY(0.33333334f);
                                viewLJIILIIL19.setScaleY(0.33333334f);
                                viewLJIILIIL20.setScaleY(0.33333334f);
                                viewLJIILIIL21.setScaleY(0.33333334f);
                                viewLJIILIIL16.setScaleX(0.5f);
                                viewLJIILIIL17.setScaleX(0.5f);
                                viewLJIILIIL18.setScaleX(0.5f);
                                viewLJIILIIL19.setScaleX(0.5f);
                                viewLJIILIIL20.setScaleX(0.5f);
                                viewLJIILIIL21.setScaleX(0.5f);
                                float f14 = 3;
                                float f15 = ((-height) * 1.0f) / f14;
                                viewLJIILIIL16.setTranslationY(f15);
                                viewLJIILIIL17.setTranslationY(f15);
                                viewLJIILIIL18.setTranslationY(0.0f);
                                viewLJIILIIL19.setTranslationY(0.0f);
                                float f16 = (height * 1.0f) / f14;
                                viewLJIILIIL20.setTranslationY(f16);
                                viewLJIILIIL21.setTranslationY(f16);
                                float f17 = 4;
                                float f18 = ((-width) * 1.0f) / f17;
                                viewLJIILIIL16.setTranslationX(f18);
                                float f19 = (width * 1.0f) / f17;
                                viewLJIILIIL17.setTranslationX(f19);
                                viewLJIILIIL18.setTranslationX(f18);
                                viewLJIILIIL19.setTranslationX(f19);
                                viewLJIILIIL20.setTranslationX(f18);
                                viewLJIILIIL21.setTranslationX(f19);
                                break;
                        }
                        Function0<Unit> function0 = initEnd;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                };
                this.g = runnable2;
                TimonTransmit.android_view_View_post(this.a, runnable2);
                int size2 = memberList.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    View viewLJIILIIL2 = LJIILIIL(i3);
                    if (viewLJIILIIL2 instanceof C1821610xOW) {
                        if (size > 2 && (size != 3 || i3 != 2)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        LJII((C1821610xOW) viewLJIILIIL2, z3, memberList.get(i3));
                    }
                }
            }
        }
    }

    public static void LJII(C1821610xOW c1821610xOW, boolean z, C1821510xOM c1821510xOM) throws Resources.NotFoundException {
        boolean z2;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addViewToContainer, multiCallerModel ");
        sb.append(c1821510xOM);
        boolean z3 = true;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] GroupMemberDisplayDelegate", StringBuilderCache.release(sb), 1);
        if (c1821510xOM.LJ == RecordState.IS_RECORDING) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (c1821510xOM.LJFF != CameraState.CLOSE) {
            z3 = false;
        }
        c1821610xOW.LJIILJJIL(c1821510xOM, z, z2, z3);
    }

    @Override // X.InterfaceC1821500xOL
    public final void LIZIZ(Integer num, C1821510xOM callerModel, Function0<Unit> animateDoneCallback) {
        Intrinsics.checkNotNullParameter(callerModel, "callerModel");
        Intrinsics.checkNotNullParameter(animateDoneCallback, "animateDoneCallback");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addMember, callerModel = ");
        sb.append(callerModel);
        sb.append(", memberList: ");
        sb.append(this.b.size());
        sb.append(", isShowIncomingPage = ");
        sb.append(this.d);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] GroupMemberDisplayDelegate", StringBuilderCache.release(sb), 1);
        if (this.d) {
            animateDoneCallback.invoke();
            return;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = this.a.getWidth();
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = this.a.getHeight();
        ALambdaS155S0400000_36 aLambdaS155S0400000_36 = new ALambdaS155S0400000_36(this, (GroupMemberDisplayDelegate) intRef2, intRef, (Ref.IntRef) animateDoneCallback, (Function0<Unit>) 4);
        if (intRef2.element == 0 && intRef.element == 0) {
            animateDoneCallback.invoke();
        } else {
            aLambdaS155S0400000_36.invoke();
        }
        ViewOnClickListenerC1812500x9p viewOnClickListenerC1812500x9p = this.f;
        if (viewOnClickListenerC1812500x9p != null) {
            LJIIIIZZ(viewOnClickListenerC1812500x9p);
        }
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJIIL(long j, Function1 onRemoveView, Function0 animateDoneCallback) {
        Intrinsics.checkNotNullParameter(animateDoneCallback, "animateDoneCallback");
        Intrinsics.checkNotNullParameter(onRemoveView, "onRemoveView");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeMember, imuid = ");
        sb.append(j);
        sb.append(", size = ");
        sb.append(this.b.size());
        sb.append(", isShowIncomingPage= ");
        sb.append(this.d);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] GroupMemberDisplayDelegate", StringBuilderCache.release(sb), 1);
        if (this.d) {
            animateDoneCallback.invoke();
            return;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = this.a.getWidth();
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = this.a.getHeight();
        ALambdaS15S0400100_36 aLambdaS15S0400100_36 = new ALambdaS15S0400100_36(this, (GroupMemberDisplayDelegate) intRef2, intRef, (Ref.IntRef) animateDoneCallback, (Function0<Unit>) j, 0L);
        if (intRef.element <= 0 && intRef2.element <= 0) {
            animateDoneCallback.invoke();
        } else {
            aLambdaS15S0400100_36.invoke();
        }
        ViewOnClickListenerC1812500x9p viewOnClickListenerC1812500x9p = this.f;
        if (viewOnClickListenerC1812500x9p != null) {
            LJIIIIZZ(viewOnClickListenerC1812500x9p);
        }
    }

    public GroupMemberDisplayDelegate(Context context, FrameLayout containerView, List<C1821510xOM> memberList, XrRoomInfo xrRoomInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        this.a = containerView;
        this.b = memberList;
        this.c = xrRoomInfo;
    }

    public static void LJIIJJI(final MemberInfoDisplayView memberInfoDisplayView, int i, int i2, boolean z) {
        int i3 = i;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("findAndAttachGroupMemberContainer isAttachContainer1: ");
        sb.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] GroupMemberDisplayDelegate", StringBuilderCache.release(sb), 1);
        if (memberInfoDisplayView != null && memberInfoDisplayView.getWidth() != 0 && memberInfoDisplayView.getHeight() != 0) {
            Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
            final float scaleX = memberInfoDisplayView.getScaleX();
            final float scaleY = memberInfoDisplayView.getScaleY();
            final float translationX = memberInfoDisplayView.getTranslationX();
            final float translationY = memberInfoDisplayView.getTranslationY();
            final float cornerRadius = memberInfoDisplayView.getCornerRadius();
            if (z) {
                i3 = -i3;
            }
            float f = 4;
            final float f2 = (i3 * 1.0f) / f;
            final float f3 = ((-i2) * 1.0f) / f;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startAnim origin: [width = ");
            sb2.append(scaleX);
            sb2.append(", height = ");
            sb2.append(scaleY);
            sb2.append(", transX = ");
            sb2.append(translationX);
            sb2.append(", transY = ");
            sb2.append(translationY);
            sb2.append("], target: [width = ");
            sb2.append(0.5f);
            sb2.append(", height = ");
            sb2.append(0.5f);
            sb2.append(", transX = ");
            sb2.append(f2);
            sb2.append(", tranY = ");
            sb2.append(f3);
            sb2.append(']');
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] GroupMemberDisplayDelegate", StringBuilderCache.release(sb2), 1);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setInterpolator(interpolatorCreate);
            valueAnimatorOfFloat.setDuration(280L);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0xP4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue = ((Float) animatedValue).floatValue();
                    MemberInfoDisplayView memberInfoDisplayView2 = memberInfoDisplayView;
                    float f4 = translationX;
                    memberInfoDisplayView2.setTranslationX(f4 + ((f2 - f4) * fFloatValue));
                    MemberInfoDisplayView memberInfoDisplayView3 = memberInfoDisplayView;
                    float f5 = translationY;
                    memberInfoDisplayView3.setTranslationY(f5 + ((f3 - f5) * fFloatValue));
                    MemberInfoDisplayView memberInfoDisplayView4 = memberInfoDisplayView;
                    float f6 = scaleX;
                    memberInfoDisplayView4.setScaleX(f6 + ((0.5f - f6) * fFloatValue));
                    MemberInfoDisplayView memberInfoDisplayView5 = memberInfoDisplayView;
                    float f7 = scaleY;
                    memberInfoDisplayView5.setScaleY(f7 + ((0.5f - f7) * fFloatValue));
                    MemberInfoDisplayView memberInfoDisplayView6 = memberInfoDisplayView;
                    float f8 = cornerRadius;
                    memberInfoDisplayView6.setCornerRadius(f8 + ((0.0f - f8) * fFloatValue));
                }
            });
            valueAnimatorOfFloat.start();
        }
    }

    @Override // X.InterfaceC1821500xOL
    public final synchronized void LJ(long j, CallerState status, C1828450xZY c1828450xZY, boolean z, boolean z2, Function0<Unit> function0) {
        Object next;
        XrRoomInfo xrRoomInfo;
        Intrinsics.checkNotNullParameter(status, "status");
        if (this.d && (xrRoomInfo = this.c) != null && xrRoomInfo.LJJIIZI()) {
            LJIIIZ(this.b, new IFusionMemberDisplayDelegate$initDisplayLayout$1());
        }
        C1821610xOW c1821610xOWLJIILJJIL = LJIILJJIL(j);
        if (c1821610xOWLJIILJJIL != null) {
            c1821610xOWLJIILJJIL.LJIILL(status, c1828450xZY);
        } else {
            Iterator<T> it = this.b.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C1821510xOM) next).LIZ == j) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1821510xOM c1821510xOM = (C1821510xOM) next;
            if (c1821510xOM != null && (status != c1821510xOM.LIZLLL || !Intrinsics.areEqual(c1828450xZY, c1821510xOM.LIZJ))) {
                if (status.compareTo(c1821510xOM.LIZLLL) > 0) {
                    c1821510xOM.LIZLLL = status;
                }
                if (c1828450xZY != null) {
                    c1821510xOM.LIZJ = c1828450xZY;
                }
            }
        }
    }
}
