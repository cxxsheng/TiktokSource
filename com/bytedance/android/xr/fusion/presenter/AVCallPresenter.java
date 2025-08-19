package com.bytedance.android.xr.fusion.presenter;

import X.AbstractC1816050xFY;
import X.C1813570xBY;
import X.C1814390xCs;
import X.C1814770xDU;
import X.C1814820xDZ;
import X.C1817500xHt;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.InterfaceC1814730xDQ;
import X.InterfaceC1814740xDR;
import X.InterfaceC1814760xDT;
import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.floatwindow.RoundKornerFrameLayout;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xr.group.room.RoomRole;
import com.bytedance.android.xr.group.room.UpdateAction;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS180S0101000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes31.dex */
public final class AVCallPresenter extends AbstractC1816050xFY<InterfaceC1814730xDQ> implements InterfaceC1814760xDT {
    public static final /* synthetic */ int o = 0;
    public final InterfaceC1814730xDQ i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7391m;
    public boolean n;

    @Override // X.AbstractC1816050xFY, com.bytedance.android.xr.mvp.presenter.impl.AbsBaseAVCallPresenter, X.AbstractC1816060xFZ, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.xr.mvp.presenter.impl.AbsBaseAVCallPresenter
    public final InterfaceC1814730xDQ LJIIIIZZ() {
        return this.i;
    }

    static {
        new Object() { // from class: X.0xDS
        };
    }

    @Override // com.bytedance.android.xr.mvp.presenter.impl.AbsBaseAVCallPresenter
    public final C1814820xDZ LJIIIZ() {
        return C1814770xDU.f3758Y.h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AVCallPresenter(AvCallViewDelegate view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.i = view;
    }

    @Override // X.InterfaceC1818240xJ5
    public final void LIZ(int i) {
        C1822620xQ9.LIZLLL(new ALambdaS180S0101000_36(this, i, 4));
    }

    @Override // X.InterfaceC1818240xJ5
    public final void LIZLLL(boolean z) {
        this.j = z;
        InterfaceC1814730xDQ interfaceC1814730xDQ = (InterfaceC1814730xDQ) this.a;
        if (interfaceC1814730xDQ != null) {
            interfaceC1814730xDQ.LIZLLL(z);
        }
    }

    @Override // X.AbstractC1816050xFY, com.bytedance.android.xr.mvp.presenter.impl.AbsBaseAVCallPresenter, X.InterfaceC1818240xJ5
    public final void LJ(boolean z) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showRecordState: isRecord: ");
        sb.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "FusionAVCallPresenter", StringBuilderCache.release(sb), 1);
        InterfaceC1814730xDQ interfaceC1814730xDQ = this.i;
        if (interfaceC1814730xDQ != null) {
            interfaceC1814730xDQ.LJ(z);
        }
    }

    @Override // com.bytedance.android.xr.mvp.presenter.impl.AbsBaseAVCallPresenter, X.InterfaceC1818240xJ5
    public final void LJFF(UpdateAction updateAction, long j) {
        Intrinsics.checkNotNullParameter(updateAction, "updateAction");
        InterfaceC1814740xDR interfaceC1814740xDR = (InterfaceC1814740xDR) this.a;
        if (interfaceC1814740xDR != null) {
            interfaceC1814740xDR.LJFF(updateAction, j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILL(X.C1811500x8D r17, com.bytedance.android.xr.fusion.AvCallViewDelegate r18) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.presenter.AVCallPresenter.LJIILL(X.0x8D, com.bytedance.android.xr.fusion.AvCallViewDelegate):boolean");
    }

    @Override // com.bytedance.android.xr.mvp.presenter.impl.AbsBaseAVCallPresenter, X.InterfaceC1818240xJ5
    public final void LJJI(int i, int i2, Boolean bool, boolean z) throws JSONException {
        String callId;
        RoomRole roomRole;
        String string;
        ServerRoom serverRoom;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        XrEvnModel xrEvnModel3;
        XrEvnModel xrEvnModel4;
        InterfaceC1814730xDQ interfaceC1814730xDQ;
        String callId2;
        String string2;
        ServerRoom serverRoom2;
        if (!((Boolean) RtcConfig.LJIIJ.getValue()).booleanValue()) {
            return;
        }
        if (bool != null) {
            this.k = bool.booleanValue();
        }
        if (this.k) {
            this.f7391m = false;
            this.n = false;
            InterfaceC1814730xDQ interfaceC1814730xDQ2 = this.i;
            if (interfaceC1814730xDQ2 != null) {
                interfaceC1814730xDQ2.LJIJ(false, true);
                return;
            }
            return;
        }
        String str = "caller";
        ServerRoom serverRoom3 = null;
        String str2 = "";
        if (z) {
            if (3 <= i) {
                if (i < 7) {
                    if (this.f7391m) {
                        this.f7391m = false;
                    }
                    if (!this.n) {
                        String str3 = C1817500xHt.LIZ;
                        XrRoomInfo xrRoomInfo = this.e;
                        if (xrRoomInfo == null || (serverRoom2 = xrRoomInfo.LIZJ) == null || (callId2 = serverRoom2.getCallId()) == null) {
                            callId2 = "";
                        }
                        XrRoomInfo xrRoomInfo2 = this.e;
                        if (xrRoomInfo2 == null || !xrRoomInfo2.LJJIIZ()) {
                            str = "callee";
                        }
                        XrRoomInfo xrRoomInfo3 = this.e;
                        if (xrRoomInfo3 != null) {
                            serverRoom3 = xrRoomInfo3.LIZJ;
                        }
                        Long lLIZ = C1813570xBY.LIZ(serverRoom3);
                        if (lLIZ == null || (string2 = lLIZ.toString()) == null) {
                            string2 = "";
                        }
                        C1817500xHt.LJIIZILJ(callId2, str, C1814390xCs.LIZ(this.e), string2);
                    }
                    InterfaceC1814730xDQ interfaceC1814730xDQ3 = this.i;
                    if (interfaceC1814730xDQ3 != null) {
                        interfaceC1814730xDQ3.LJIJ(true, false);
                    }
                    this.n = true;
                    if (1 <= i) {
                        this.n = false;
                    }
                }
            } else if (1 <= i && i < 3) {
                this.n = false;
            }
        } else if (3 <= i2) {
            if (i2 < 7) {
                if (!this.l) {
                    this.l = true;
                } else if (!this.n) {
                    if (!this.f7391m) {
                        String str4 = C1817500xHt.LIZ;
                        XrRoomInfo xrRoomInfo4 = this.e;
                        if (xrRoomInfo4 == null || (serverRoom = xrRoomInfo4.LIZJ) == null || (callId = serverRoom.getCallId()) == null) {
                            callId = "";
                        }
                        XrRoomInfo xrRoomInfo5 = this.e;
                        if (xrRoomInfo5 != null) {
                            roomRole = xrRoomInfo5.LIZ;
                        } else {
                            roomRole = null;
                        }
                        if (roomRole != RoomRole.CALLER) {
                            str = "callee";
                        }
                        if (xrRoomInfo5 != null) {
                            serverRoom3 = xrRoomInfo5.LIZJ;
                        }
                        Long lLIZ2 = C1813570xBY.LIZ(serverRoom3);
                        if (lLIZ2 != null && (string = lLIZ2.toString()) != null) {
                            str2 = string;
                        }
                        C1817500xHt.LJIIZILJ(callId, str, C1814390xCs.LIZ(this.e), str2);
                    }
                    InterfaceC1814730xDQ interfaceC1814730xDQ4 = this.i;
                    if (interfaceC1814730xDQ4 != null) {
                        interfaceC1814730xDQ4.LJIJ(false, false);
                    }
                    this.f7391m = true;
                }
                if (1 <= i2) {
                    this.l = false;
                    this.f7391m = false;
                }
            }
        } else if (1 <= i2 && i2 < 3) {
            this.l = false;
            this.f7391m = false;
        }
        if (!this.f7391m && !this.n && (interfaceC1814730xDQ = this.i) != null) {
            interfaceC1814730xDQ.LJIJ(false, true);
        }
        if (z) {
            XrRoomInfo xrRoomInfo6 = this.e;
            if (xrRoomInfo6 != null && (xrEvnModel4 = xrRoomInfo6.LJI) != null) {
                xrEvnModel4.setSelfUp(i);
            }
            XrRoomInfo xrRoomInfo7 = this.e;
            if (xrRoomInfo7 != null && (xrEvnModel3 = xrRoomInfo7.LJI) != null) {
                xrEvnModel3.setSelfDown(i2);
                return;
            }
            return;
        }
        XrRoomInfo xrRoomInfo8 = this.e;
        if (xrRoomInfo8 != null && (xrEvnModel2 = xrRoomInfo8.LJI) != null) {
            xrEvnModel2.setOtherUp(i);
        }
        XrRoomInfo xrRoomInfo9 = this.e;
        if (xrRoomInfo9 == null || (xrEvnModel = xrRoomInfo9.LJI) == null) {
            return;
        }
        xrEvnModel.setOtherDown(i2);
    }

    public final void LJIILLIIL(Activity activity, String clickFrom, boolean z, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        if (this.j) {
            return;
        }
        C1814770xDU.f3758Y.LJJIJIIJIL(activity, clickFrom, z, str, bool);
    }

    public final void LJIILJJIL(XrAvCallActivity activity, boolean z, RoundKornerFrameLayout view, boolean z2, boolean z3, boolean z4, Function0 animFinish) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(animFinish, "animFinish");
        C1814770xDU.f3758Y.LJJIII(activity, z, view, false, z2, z3, z4, new ALambdaS867S0100000_36(animFinish, (Function0<Unit>) 134));
    }
}
