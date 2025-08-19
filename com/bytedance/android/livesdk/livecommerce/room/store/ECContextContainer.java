package com.bytedance.android.livesdk.livecommerce.room.store;

import X.C183P;
import X.C2346411GmK;
import X.C2346551GmY;
import X.C951570alE;
import X.InterfaceC1162304Zu;
import X.InterfaceC1702506eq;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes48.dex */
public final class ECContextContainer {
    public static final /* synthetic */ int LIZIZ = 0;
    public Pair<C2346411GmK, ? extends Disposable> LIZ;

    static {
        new C2346551GmY();
    }

    public final void LIZ(C2346411GmK ecContext) {
        Intrinsics.checkNotNullParameter(ecContext, "ecContext");
        this.LIZ = C183P.LIZ(new ALambdaS882S0100000_51(ecContext, 134));
    }

    public final void LIZIZ(ECRoomState state) {
        C2346411GmK first;
        Intrinsics.checkNotNullParameter(state, "state");
        Pair<C2346411GmK, ? extends Disposable> pair = this.LIZ;
        if (pair != null && (first = pair.getFirst()) != null) {
            C951570alE c951570alE = first.c;
            KProperty<?>[] kPropertyArr = C2346411GmK.G;
            ((InterfaceC1702506eq) c951570alE.LIZ(first, kPropertyArr[0])).LIZLLL(Boolean.valueOf(state.isAnchor()));
            first.pl1().LIZLLL(state.getRoomId());
            ((InterfaceC1162304Zu) first.e.LIZ(first, kPropertyArr[2])).setValue(Boolean.valueOf(state.isPortrait()));
            first.Zk1().LIZLLL(state.getRoomAnchorId());
            first.al1().LIZLLL(state.getRoomAnchorSecId());
            ((InterfaceC1162304Zu) first.h.LIZ(first, kPropertyArr[5])).setValue(Boolean.valueOf(state.isLogin()));
            ((InterfaceC1162304Zu) first.i.LIZ(first, kPropertyArr[6])).setValue(Integer.valueOf(state.getStreamType()));
            ((InterfaceC1162304Zu) first.j.LIZ(first, kPropertyArr[7])).setValue(state.getReportParams());
            first.gl1().setValue(state.getEnterRoomParams());
            first.ol1().LIZLLL(Integer.valueOf(state.getLiveSdkVersion()));
            first.vl1().setValue(Boolean.valueOf(state.isKtv()));
            first.ul1().setValue(Boolean.valueOf(state.isInInteractionGame()));
            first.il1().setValue(state.getExtra());
            ((InterfaceC1162304Zu) first.f4923t.LIZ(first, kPropertyArr[17])).setValue(Boolean.valueOf(state.isReplayOpen()));
        }
    }
}
