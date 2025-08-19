package com.ss.android.ugc.aweme.im.format.chatroom.formatengine;

import X.AbstractC1707970uRE;
import X.C1707980uRF;
import X.C1707990uRG;
import X.C1708000uRH;
import X.C1708040uRL;
import X.C1711350uWg;
import X.InterfaceC1708010uRI;
import X.InterfaceC1728110uxi;
import Y.AConsumerS121S0100000_34;
import com.ss.android.ugc.aweme.im.abtest.ImFixLeakSetting;
import com.ss.android.ugc.aweme.im.format.chatroom.formatengine.FormatEngineServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.formatengine.task.EnterFormatTask;
import com.ss.android.ugc.aweme.im.format.chatroom.formatengine.task.PingFormatTask;
import com.ss.android.ugc.aweme.im.format.chatroom.formatengine.task.RoomState;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.utils.ConstValue$LeaveReason;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class FormatEngineServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] h;
    public C1708040uRL c;
    public final CopyOnWriteArrayList<InterfaceC1708010uRI> d;
    public final C1708000uRH e;
    public final ReadOnlyProperty f;
    public final C1707990uRG g;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        if (ImFixLeakSetting.LIZ()) {
            this.d.clear();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatEngineServiceLogic.class, "loggerService", "getLoggerService()Lcom/ss/android/ugc/aweme/im/format/log/FormatLoggerServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        h = new KProperty[]{propertyReference1Impl};
    }

    public final void LJIILLIIL(InterfaceC1708010uRI observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.d.add(observer);
    }

    public final void LJIJ(ConstValue$LeaveReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.e.LIZ(C1707980uRF.class, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("leave_reason", reason)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0uRG] */
    public FormatEngineServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.d = new CopyOnWriteArrayList<>();
        this.e = new C1708000uRH();
        this.f = getInjectionAware().LJI(this, FormatLoggerServiceLogic.class, null);
        this.g = new InterfaceC1708010uRI() { // from class: X.0uRG
            @Override // X.InterfaceC1708010uRI
            public final void LIZ() {
                FormatEngineServiceLogic formatEngineServiceLogic = this.a;
                FormatLoggerServiceLogic formatLoggerServiceLogic = (FormatLoggerServiceLogic) formatEngineServiceLogic.f.getValue(formatEngineServiceLogic, FormatEngineServiceLogic.h[0]);
                if (formatLoggerServiceLogic != null) {
                    formatLoggerServiceLogic.LIZ();
                }
                Iterator<InterfaceC1708010uRI> it = this.a.d.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
            }

            @Override // X.InterfaceC1708010uRI
            public final void LJII(FormatRoom formatRoom) {
                Intrinsics.checkNotNullParameter(formatRoom, "formatRoom");
                Iterator<InterfaceC1708010uRI> it = this.a.d.iterator();
                while (it.hasNext()) {
                    it.next().LJII(formatRoom);
                }
                FormatEngineServiceLogic formatEngineServiceLogic = this.a;
                FormatLoggerServiceLogic formatLoggerServiceLogic = (FormatLoggerServiceLogic) formatEngineServiceLogic.f.getValue(formatEngineServiceLogic, FormatEngineServiceLogic.h[0]);
                if (formatLoggerServiceLogic != null) {
                    formatLoggerServiceLogic.LJII(formatRoom);
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIZILJ(C1708040uRL roomSession, C1711350uWg c1711350uWg) {
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        this.c = roomSession;
        C1708000uRH c1708000uRH = this.e;
        int i = 0;
        AbstractC1707970uRE[] abstractC1707970uREArr = {new EnterFormatTask(this.g, roomSession, c1711350uWg), new AbstractC1707970uRE(this.g, roomSession) { // from class: X.0uRF
            public final InterfaceC1708010uRI LIZIZ;
            public final C1708040uRL LIZJ;

            @Override // X.AbstractC1707970uRE
            public final void LIZ(Map<String, ? extends Object> map) {
                Object obj;
                ConstValue$LeaveReason constValue$LeaveReason;
                FormatRoom formatRoom;
                String bizRoomId;
                Long longOrNull;
                CompositeDisposable compositeDisposable;
                RoomState roomState = null;
                if (map != null) {
                    obj = map.get("leave_reason");
                } else {
                    obj = null;
                }
                if ((obj instanceof ConstValue$LeaveReason) && (constValue$LeaveReason = (ConstValue$LeaveReason) obj) != null) {
                    C1708040uRL c1708040uRL = this.LIZJ;
                    if (c1708040uRL != null) {
                        roomState = c1708040uRL.LJI;
                    }
                    RoomState roomState2 = RoomState.STOPPED;
                    if (roomState == roomState2) {
                        return;
                    }
                    if (c1708040uRL != null) {
                        Intrinsics.checkNotNullParameter(roomState2, "<set-?>");
                        c1708040uRL.LJI = roomState2;
                    }
                    C1708040uRL c1708040uRL2 = this.LIZJ;
                    if (c1708040uRL2 != null && (compositeDisposable = (CompositeDisposable) c1708040uRL2.LJFF.getValue()) != null) {
                        compositeDisposable.clear();
                    }
                    this.LIZIZ.LIZ();
                    C1708040uRL c1708040uRL3 = this.LIZJ;
                    if (c1708040uRL3 != null && (formatRoom = c1708040uRL3.LJ) != null && (bizRoomId = formatRoom.getBizRoomId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(bizRoomId)) != null) {
                        Observable<C12MR> observableObserveOn = C1751770vZs.LIZ.leaveFormat(this.LIZJ.LIZIZ, longOrNull.longValue()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                        if (observableObserveOn != null) {
                            observableObserveOn.subscribe(new AConsumerS121S0100000_34(new ALambdaS507S0200000_34(this, constValue$LeaveReason, 90), 77), new AConsumerS121S0100000_34(new ALambdaS507S0200000_34(this, constValue$LeaveReason, 91), 77));
                        }
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(formatLifecycleDispatcher, "formatLifecycleDispatcher");
                this.LIZIZ = formatLifecycleDispatcher;
                this.LIZJ = roomSession;
            }
        }, new PingFormatTask(this.g, roomSession, c1711350uWg)};
        c1708000uRH.getClass();
        do {
            AbstractC1707970uRE abstractC1707970uRE = abstractC1707970uREArr[i];
            c1708000uRH.LIZ.put(abstractC1707970uRE.getClass(), abstractC1707970uRE);
            abstractC1707970uRE.LIZ = c1708000uRH;
            i++;
        } while (i < 3);
    }
}
