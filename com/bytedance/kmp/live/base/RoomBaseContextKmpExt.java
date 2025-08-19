package com.bytedance.kmp.live.base;

import X.C1130304Nm;
import X.C970930bGS;
import X.C970950bGU;
import X.C970960bGV;
import X.InterfaceC1780606rR;
import X.InterfaceC390510FCs;
import X.InterfaceC969610bEK;
import Y.AActionS571S0100000_3;
import android.view.View;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.live.room.discovery.DiscoveryContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes34.dex */
public final class RoomBaseContextKmpExt {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Pair<Object, Disposable> LIZ() {
        AFLambdaS299S0000000_3 factory = AFLambdaS299S0000000_3.get$arr$(412);
        Intrinsics.checkNotNullParameter(factory, "factory");
        C970930bGS c970930bGS = (C970930bGS) factory.invoke();
        Disposable disposableLIZ = Disposables.LIZ(new AActionS571S0100000_3(new ALambdaS834S0100000_3(c970930bGS, (C970930bGS) 509), 22));
        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(action)");
        return TuplesKt.to(c970930bGS, disposableLIZ);
    }

    public static void LIZIZ(long j, IMessageManager messageManager) {
        InterfaceC1780606rR interfaceC1780606rR;
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        if (C1130304Nm.LIZ.getValue().booleanValue()) {
            C970950bGU c970950bGU = RoomBaseContext.g;
            String strValueOf = String.valueOf(j);
            c970950bGU.getClass();
            RoomBaseContext roomBaseContextLIZ = C970950bGU.LIZ(strValueOf);
            if (roomBaseContextLIZ != null && (interfaceC1780606rR = (InterfaceC1780606rR) roomBaseContextLIZ.f.LIZ(roomBaseContextLIZ, RoomBaseContext.h[3])) != null) {
                interfaceC1780606rR.LIZJ(new ALambdaS854S0100000_23(messageManager, 25));
            }
        }
    }

    @JvmStatic
    public static final void LIZLLL(long j, Object obj) {
        RoomBaseContext roomBaseContext;
        Object objCreateFailure;
        if ((obj instanceof RoomBaseContext) && (roomBaseContext = (RoomBaseContext) obj) != null) {
            String roomId = String.valueOf(j);
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            C970960bGV.LIZ(roomBaseContext, Reflection.getOrCreateKotlinClass(RoomBaseContext.class).getSimpleName());
            try {
                if (roomId.length() > 0 && !Intrinsics.areEqual(roomId, "0")) {
                    C970960bGV.LIZ(roomBaseContext, roomId);
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.km.l.ba.RoomBaseContext", "shareByRoomId", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1869exceptionOrNullimpl(objCreateFailure);
        }
    }

    public static void LIZJ(Room room, View tetrisView, CompositeDisposable cd) {
        String string;
        InterfaceC390510FCs<DiscoveryContext> interfaceC390510FCsYk1;
        DiscoveryContext value;
        InterfaceC969610bEK interfaceC969610bEK;
        InterfaceC390510FCs<DiscoveryContext> interfaceC390510FCsYk12;
        Intrinsics.checkNotNullParameter(tetrisView, "tetrisView");
        Intrinsics.checkNotNullParameter(cd, "cd");
        C970950bGU c970950bGU = RoomBaseContext.g;
        Long lValueOf = null;
        if (room != null) {
            string = Long.valueOf(room.getId()).toString();
        } else {
            string = null;
        }
        c970950bGU.getClass();
        RoomBaseContext roomBaseContextLIZ = C970950bGU.LIZ(string);
        if (roomBaseContextLIZ != null && (interfaceC390510FCsYk12 = roomBaseContextLIZ.Yk1()) != null) {
            interfaceC390510FCsYk12.LIZJ(AFLambdaS299S0000000_3.get$arr$(413));
        }
        if (room != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        }
        RoomBaseContext roomBaseContextLIZ2 = C970950bGU.LIZ(String.valueOf(lValueOf));
        if (roomBaseContextLIZ2 != null && (interfaceC390510FCsYk1 = roomBaseContextLIZ2.Yk1()) != null && (value = interfaceC390510FCsYk1.getValue()) != null && (interfaceC969610bEK = (InterfaceC969610bEK) value.d.LIZ(value, DiscoveryContext.e[1])) != null) {
            interfaceC969610bEK.LIZ(Boolean.TRUE, new ALambdaS885S0100000_1(tetrisView, 34));
        }
    }
}
