package com.bytedance.libcore.perfdataconsumer;

import X.C0ITO;
import X.C1273100j7p;
import X.C1274580jAD;
import X.C1274860jAf;
import X.InterfaceC1273880j95;
import X.RunnableC1274190j9a;
import Y.ARunnableS155S0000000_27;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.libcore.context.SAppContext;
import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.libcore.network.IFileApi;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.squareup.wire.Message;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ProbePerfDataConsumer extends C1274580jAD implements InterfaceC1273880j95 {
    public static final ProbePerfDataConsumer LIZIZ = new ProbePerfDataConsumer();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
    public static final CopyOnWriteArrayList<Triple<Long, PerfInfoType, Message<?, ?>>> LIZLLL = new CopyOnWriteArrayList<>();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(204));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(203));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(201));

    @Override // X.C1274580jAD, X.InterfaceC1273570j8a
    public final void init() {
        ((C1274860jAf) LJFF.getValue()).init();
    }

    @Override // X.C1274580jAD
    public final void LJ() {
        this.LIZ = false;
        QmiHandler.removeCallbacks2(C0ITO.LIZ.LIZ(), (RunnableC1274190j9a) LJI.getValue());
        LIZLLL.clear();
    }

    public final void LJFF() {
        if (!this.LIZ || LIZLLL.size() == 0) {
            return;
        }
        C0ITO.LIZ.LIZ().post(new ARunnableS155S0000000_27(73));
    }

    @Override // X.C1274580jAD, X.InterfaceC1273540j8X
    public final void start() {
        if (this.LIZ) {
            return;
        }
        this.LIZ = true;
        C0ITO.LIZ.LIZ().postDelayed((RunnableC1274190j9a) LJI.getValue(), 180000L);
    }

    @Override // X.InterfaceC1273880j95
    public final void LIZ(long j, PerfInfoType dataType, Message<?, ?> message) {
        Object json;
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.LIZ && ((List) LJ.getValue()).contains(Integer.valueOf(dataType.getValue()))) {
            if (SAppContext.LIZ.isDebug()) {
                try {
                    IFileApi.LIZ.getClass();
                    json = IFileApi.Companion.LIZLLL.toJson(message);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lib.per34.pro159", "orec1d", "java/lang/Exception", ProfileManager.VERSION);
                    C1273100j7p.LIZIZ(Intrinsics.stringPlus("ProbePerfDataConsumer receive data,ERROR: ", e), "Scalpel");
                    json = Unit.INSTANCE;
                }
                C1273100j7p.LIZ("[ProbePerfDataConsumer receive data],[Type-" + dataType + "],[Data-" + json + ']', "Scalpel");
            }
            CopyOnWriteArrayList<Triple<Long, PerfInfoType, Message<?, ?>>> copyOnWriteArrayList = LIZLLL;
            copyOnWriteArrayList.add(new Triple<>(Long.valueOf(j), dataType, message));
            if (copyOnWriteArrayList.size() >= ((Number) LIZJ.getValue()).intValue()) {
                LJFF();
            }
        }
    }
}
