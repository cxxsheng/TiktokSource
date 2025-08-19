package com.bytedance.ies.ugc.nunki.impl.schedule;

import X.AbstractC2371131Hl6;
import X.C20171013pR;
import X.C2371121Hl5;
import X.C818850VxY;
import X.InterfaceC20171513pW;
import X.InterfaceC2371191HlC;
import X.RunnableC2334061GHx;
import X.RunnableC2371161Hl9;
import Y.ARunnableS388S0100000_52;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.nunki.impl.schedule.executor.DelaySpreadManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class NunkiScheduleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NunkiScheduleType[] $VALUES;
    public static final NunkiScheduleType ASYNC;
    public static final NunkiScheduleType DEFAULT;
    public static final NunkiScheduleType DEGRADE;
    public static final NunkiScheduleType DELAY;
    public static final NunkiScheduleType DEMAND;
    public static final NunkiScheduleType SPARSE;
    public static final NunkiScheduleType UPGRADE;
    public int id;
    public InterfaceC20171513pW nunkiScheduler;
    public String type;

    public static EnumEntries<NunkiScheduleType> getEntries() {
        return $ENTRIES;
    }

    public final int getId() {
        return this.id;
    }

    public final InterfaceC20171513pW getNunkiScheduler() {
        return this.nunkiScheduler;
    }

    public final String getType() {
        return this.type;
    }

    public static NunkiScheduleType[] values() {
        return (NunkiScheduleType[]) $VALUES.clone();
    }

    static {
        NunkiScheduleType nunkiScheduleType = new NunkiScheduleType("DEFAULT", 0, 0, "DEFAULT", new InterfaceC20171513pW() { // from class: X.13pT
            @Override // X.InterfaceC20171513pW
            public final void LIZJ() {
            }

            @Override // X.InterfaceC20171513pW
            public final <R> void LIZIZ(String strategyKey, Function0<? extends R> originBlock, C20171013pR nunkiScheduleParam) {
                Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
                Intrinsics.checkNotNullParameter(originBlock, "originBlock");
                Intrinsics.checkNotNullParameter(nunkiScheduleParam, "nunkiScheduleParam");
                originBlock.invoke();
            }

            @Override // X.InterfaceC20171513pW
            public final <R> R LIZ(String strategyKey, Function0<? extends R> originBlock, Function0<? extends R> insteadBlock, C20171013pR nunkiScheduleParam) {
                Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
                Intrinsics.checkNotNullParameter(originBlock, "originBlock");
                Intrinsics.checkNotNullParameter(insteadBlock, "insteadBlock");
                Intrinsics.checkNotNullParameter(nunkiScheduleParam, "nunkiScheduleParam");
                return originBlock.invoke();
            }

            @Override // X.InterfaceC20171513pW
            public final <R> R LIZLLL(String strategyKey, Function0<? extends R> originBlock, R r, C20171013pR nunkiScheduleParam) {
                Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
                Intrinsics.checkNotNullParameter(originBlock, "originBlock");
                Intrinsics.checkNotNullParameter(nunkiScheduleParam, "nunkiScheduleParam");
                return originBlock.invoke();
            }
        });
        DEFAULT = nunkiScheduleType;
        NunkiScheduleType nunkiScheduleType2 = new NunkiScheduleType("DEGRADE", 1, 1, "DEGRADE", new InterfaceC20171513pW() { // from class: X.13pV
            @Override // X.InterfaceC20171513pW
            public final <R> void LIZIZ(String strategyKey, Function0<? extends R> originBlock, C20171013pR nunkiScheduleParam) {
                Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
                Intrinsics.checkNotNullParameter(originBlock, "originBlock");
                Intrinsics.checkNotNullParameter(nunkiScheduleParam, "nunkiScheduleParam");
            }

            @Override // X.InterfaceC20171513pW
            public final void LIZJ() {
            }

            @Override // X.InterfaceC20171513pW
            public final <R> R LIZLLL(String strategyKey, Function0<? extends R> originBlock, R r, C20171013pR nunkiScheduleParam) {
                Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
                Intrinsics.checkNotNullParameter(originBlock, "originBlock");
                Intrinsics.checkNotNullParameter(nunkiScheduleParam, "nunkiScheduleParam");
                return r;
            }

            @Override // X.InterfaceC20171513pW
            public final <R> R LIZ(String strategyKey, Function0<? extends R> originBlock, Function0<? extends R> insteadBlock, C20171013pR nunkiScheduleParam) {
                Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
                Intrinsics.checkNotNullParameter(originBlock, "originBlock");
                Intrinsics.checkNotNullParameter(insteadBlock, "insteadBlock");
                Intrinsics.checkNotNullParameter(nunkiScheduleParam, "nunkiScheduleParam");
                return insteadBlock.invoke();
            }
        });
        DEGRADE = nunkiScheduleType2;
        NunkiScheduleType nunkiScheduleType3 = new NunkiScheduleType("UPGRADE", 2, 2, "UPGRADE", new InterfaceC20171513pW() { // from class: X.13pT
            @Override // X.InterfaceC20171513pW
            public final void LIZJ() {
            }

            @Override // X.InterfaceC20171513pW
            public final <R> void LIZIZ(String strategyKey, Function0<? extends R> originBlock, C20171013pR nunkiScheduleParam) {
                Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
                Intrinsics.checkNotNullParameter(originBlock, "originBlock");
                Intrinsics.checkNotNullParameter(nunkiScheduleParam, "nunkiScheduleParam");
                originBlock.invoke();
            }

            @Override // X.InterfaceC20171513pW
            public final <R> R LIZ(String strategyKey, Function0<? extends R> originBlock, Function0<? extends R> insteadBlock, C20171013pR nunkiScheduleParam) {
                Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
                Intrinsics.checkNotNullParameter(originBlock, "originBlock");
                Intrinsics.checkNotNullParameter(insteadBlock, "insteadBlock");
                Intrinsics.checkNotNullParameter(nunkiScheduleParam, "nunkiScheduleParam");
                return originBlock.invoke();
            }

            @Override // X.InterfaceC20171513pW
            public final <R> R LIZLLL(String strategyKey, Function0<? extends R> originBlock, R r, C20171013pR nunkiScheduleParam) {
                Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
                Intrinsics.checkNotNullParameter(originBlock, "originBlock");
                Intrinsics.checkNotNullParameter(nunkiScheduleParam, "nunkiScheduleParam");
                return originBlock.invoke();
            }
        });
        UPGRADE = nunkiScheduleType3;
        NunkiScheduleType nunkiScheduleType4 = new NunkiScheduleType("DELAY", 3, 3, "DELAY", new InterfaceC20171513pW() { // from class: com.bytedance.ies.ugc.nunki.impl.schedule.scheduler.NunkiDelayScheduler
            public boolean LIZ;
            public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(194));
            public final InterfaceC2371191HlC LIZJ = C818850VxY.LIZ.LIZ().LIZ();

            @Override // X.InterfaceC20171513pW
            public final <R> R LIZ(String strategyKey, Function0<? extends R> originBlock, Function0<? extends R> insteadBlock, C20171013pR nunkiScheduleParam) {
                Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
                Intrinsics.checkNotNullParameter(originBlock, "originBlock");
                Intrinsics.checkNotNullParameter(insteadBlock, "insteadBlock");
                Intrinsics.checkNotNullParameter(nunkiScheduleParam, "nunkiScheduleParam");
                return null;
            }

            @Override // X.InterfaceC20171513pW
            public final <R> R LIZLLL(String strategyKey, Function0<? extends R> originBlock, R r, C20171013pR nunkiScheduleParam) {
                Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
                Intrinsics.checkNotNullParameter(originBlock, "originBlock");
                Intrinsics.checkNotNullParameter(nunkiScheduleParam, "nunkiScheduleParam");
                return r;
            }

            @Override // X.InterfaceC20171513pW
            public final void LIZJ() {
                if (this.LIZ) {
                    return;
                }
                if (this.LIZJ.LIZJ() == 1) {
                    C2371121Hl5 c2371121Hl5 = (C2371121Hl5) this.LIZIZ.getValue();
                    if (c2371121Hl5.LIZJ.compareAndSet(false, true) && !c2371121Hl5.LIZLLL) {
                        synchronized (c2371121Hl5.LJ) {
                            if (!c2371121Hl5.LIZLLL && c2371121Hl5.LIZIZ.size() > 0) {
                                long jLJII = c2371121Hl5.LJFF.LJII();
                                c2371121Hl5.LIZ.postDelayed(new ARunnableS388S0100000_52(c2371121Hl5, 11), jLJII);
                                c2371121Hl5.LIZLLL = true;
                            }
                        }
                    }
                } else {
                    AbstractC2371131Hl6 abstractC2371131Hl6 = (AbstractC2371131Hl6) DelaySpreadManager.LIZIZ.getValue();
                    if (abstractC2371131Hl6 != null) {
                        abstractC2371131Hl6.LIZ(C818850VxY.LIZ.LIZ().LIZ().LJII());
                    }
                    DelaySpreadManager.LIZ = true;
                }
                this.LIZ = true;
            }

            /* JADX WARN: Type inference failed for: r10v0, types: [X.0JZF] */
            /* JADX WARN: Type inference failed for: r8v1, types: [X.1DrH] */
            @Override // X.InterfaceC20171513pW
            public final <R> void LIZIZ(String strategyKey, final Function0<? extends R> originBlock, C20171013pR nunkiScheduleParam) {
                int i;
                Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
                Intrinsics.checkNotNullParameter(originBlock, "originBlock");
                Intrinsics.checkNotNullParameter(nunkiScheduleParam, "nunkiScheduleParam");
                long j = nunkiScheduleParam.LIZIZ;
                int i2 = -100;
                if (this.LIZJ.LIZJ() == 1) {
                    C2371121Hl5 c2371121Hl5 = (C2371121Hl5) this.LIZIZ.getValue();
                    ?? r8 = new Runnable() { // from class: X.1DrH
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            originBlock.invoke();
                        }
                    };
                    c2371121Hl5.getClass();
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    if (j > 0) {
                        jUptimeMillis += j;
                    }
                    if (!TextUtils.equals(strategyKey, "feed_module_bind") || !c2371121Hl5.LJFF.LIZIZ()) {
                        i2 = 0;
                    }
                    c2371121Hl5.LIZIZ.add(new RunnableC2371161Hl9(i2, jUptimeMillis, r8));
                    if (c2371121Hl5.LIZJ.get() && !c2371121Hl5.LIZLLL) {
                        synchronized (c2371121Hl5.LJ) {
                            if (!c2371121Hl5.LIZLLL && c2371121Hl5.LIZIZ.size() > 0) {
                                c2371121Hl5.LIZ.postDelayed(new ARunnableS388S0100000_52(c2371121Hl5, 11), 0L);
                                c2371121Hl5.LIZLLL = true;
                            }
                        }
                        return;
                    }
                    return;
                }
                boolean z = DelaySpreadManager.LIZ;
                if (TextUtils.equals(strategyKey, "feed_module_bind") && C818850VxY.LIZ.LIZ().LIZ().LIZIZ()) {
                    i = -100;
                } else {
                    i = 0;
                }
                AbstractC2371131Hl6 abstractC2371131Hl6 = (AbstractC2371131Hl6) DelaySpreadManager.LIZIZ.getValue();
                if (abstractC2371131Hl6 != null) {
                    try {
                        Result.m1866constructorimpl(Boolean.valueOf(abstractC2371131Hl6.LIZ.offer(new RunnableC2334061GHx(i, SystemClock.uptimeMillis(), new Runnable() { // from class: X.0JZF
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                originBlock.invoke();
                            }
                        }, strategyKey))));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.nun.im.sch4.exe.del16", "regdsstr3", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    if (DelaySpreadManager.LIZ && !abstractC2371131Hl6.LIZLLL) {
                        abstractC2371131Hl6.LIZ(0L);
                    }
                }
            }
        });
        DELAY = nunkiScheduleType4;
        NunkiScheduleType nunkiScheduleType5 = new NunkiScheduleType("ASYNC", 4, 4, "ASYNC", new InterfaceC20171513pW() { // from class: X.13pU
            public volatile TransmitHandler LIZ;

            @Override // X.InterfaceC20171513pW
            public final <R> R LIZ(String strategyKey, Function0<? extends R> originBlock, Function0<? extends R> insteadBlock, C20171013pR nunkiScheduleParam) {
                Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
                Intrinsics.checkNotNullParameter(originBlock, "originBlock");
                Intrinsics.checkNotNullParameter(insteadBlock, "insteadBlock");
                Intrinsics.checkNotNullParameter(nunkiScheduleParam, "nunkiScheduleParam");
                return null;
            }

            @Override // X.InterfaceC20171513pW
            public final void LIZJ() {
            }

            @Override // X.InterfaceC20171513pW
            public final <R> R LIZLLL(String strategyKey, Function0<? extends R> insteadBlock, R r, C20171013pR nunkiScheduleParam) {
                Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
                Intrinsics.checkNotNullParameter(insteadBlock, "insteadBlock");
                Intrinsics.checkNotNullParameter(nunkiScheduleParam, "nunkiScheduleParam");
                return r;
            }

            @Override // X.InterfaceC20171513pW
            public final <R> void LIZIZ(String strategyKey, final Function0<? extends R> originBlock, C20171013pR nunkiScheduleParam) {
                Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
                Intrinsics.checkNotNullParameter(originBlock, "originBlock");
                Intrinsics.checkNotNullParameter(nunkiScheduleParam, "nunkiScheduleParam");
                if (this.LIZ == null) {
                    synchronized (this) {
                        if (this.LIZ == null) {
                            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("NunkiAsyncThread");
                            ThreadMethodProxy.start(pthreadHandlerThreadV2);
                            TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                            QmiHandler.setName2(transmitHandler, "NunkiAsyncScheduler_obtainAsyncHandler_asyncHandler");
                            this.LIZ = transmitHandler;
                        }
                    }
                }
                TransmitHandler transmitHandler2 = this.LIZ;
                Intrinsics.checkNotNull(transmitHandler2);
                transmitHandler2.post(new Runnable() { // from class: X.13pY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        originBlock.invoke();
                    }
                });
            }
        });
        ASYNC = nunkiScheduleType5;
        NunkiScheduleType nunkiScheduleType6 = new NunkiScheduleType("SPARSE", 5, 5, "SPARSE", new InterfaceC20171513pW() { // from class: X.13pT
            @Override // X.InterfaceC20171513pW
            public final void LIZJ() {
            }

            @Override // X.InterfaceC20171513pW
            public final <R> void LIZIZ(String strategyKey, Function0<? extends R> originBlock, C20171013pR nunkiScheduleParam) {
                Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
                Intrinsics.checkNotNullParameter(originBlock, "originBlock");
                Intrinsics.checkNotNullParameter(nunkiScheduleParam, "nunkiScheduleParam");
                originBlock.invoke();
            }

            @Override // X.InterfaceC20171513pW
            public final <R> R LIZ(String strategyKey, Function0<? extends R> originBlock, Function0<? extends R> insteadBlock, C20171013pR nunkiScheduleParam) {
                Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
                Intrinsics.checkNotNullParameter(originBlock, "originBlock");
                Intrinsics.checkNotNullParameter(insteadBlock, "insteadBlock");
                Intrinsics.checkNotNullParameter(nunkiScheduleParam, "nunkiScheduleParam");
                return originBlock.invoke();
            }

            @Override // X.InterfaceC20171513pW
            public final <R> R LIZLLL(String strategyKey, Function0<? extends R> originBlock, R r, C20171013pR nunkiScheduleParam) {
                Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
                Intrinsics.checkNotNullParameter(originBlock, "originBlock");
                Intrinsics.checkNotNullParameter(nunkiScheduleParam, "nunkiScheduleParam");
                return originBlock.invoke();
            }
        });
        SPARSE = nunkiScheduleType6;
        NunkiScheduleType nunkiScheduleType7 = new NunkiScheduleType("DEMAND", 6, 6, "DEMAND", new InterfaceC20171513pW() { // from class: X.13pT
            @Override // X.InterfaceC20171513pW
            public final void LIZJ() {
            }

            @Override // X.InterfaceC20171513pW
            public final <R> void LIZIZ(String strategyKey, Function0<? extends R> originBlock, C20171013pR nunkiScheduleParam) {
                Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
                Intrinsics.checkNotNullParameter(originBlock, "originBlock");
                Intrinsics.checkNotNullParameter(nunkiScheduleParam, "nunkiScheduleParam");
                originBlock.invoke();
            }

            @Override // X.InterfaceC20171513pW
            public final <R> R LIZ(String strategyKey, Function0<? extends R> originBlock, Function0<? extends R> insteadBlock, C20171013pR nunkiScheduleParam) {
                Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
                Intrinsics.checkNotNullParameter(originBlock, "originBlock");
                Intrinsics.checkNotNullParameter(insteadBlock, "insteadBlock");
                Intrinsics.checkNotNullParameter(nunkiScheduleParam, "nunkiScheduleParam");
                return originBlock.invoke();
            }

            @Override // X.InterfaceC20171513pW
            public final <R> R LIZLLL(String strategyKey, Function0<? extends R> originBlock, R r, C20171013pR nunkiScheduleParam) {
                Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
                Intrinsics.checkNotNullParameter(originBlock, "originBlock");
                Intrinsics.checkNotNullParameter(nunkiScheduleParam, "nunkiScheduleParam");
                return originBlock.invoke();
            }
        });
        DEMAND = nunkiScheduleType7;
        NunkiScheduleType[] nunkiScheduleTypeArr = {nunkiScheduleType, nunkiScheduleType2, nunkiScheduleType3, nunkiScheduleType4, nunkiScheduleType5, nunkiScheduleType6, nunkiScheduleType7};
        $VALUES = nunkiScheduleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nunkiScheduleTypeArr);
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setNunkiScheduler(InterfaceC20171513pW interfaceC20171513pW) {
        Intrinsics.checkNotNullParameter(interfaceC20171513pW, "<set-?>");
        this.nunkiScheduler = interfaceC20171513pW;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public static NunkiScheduleType valueOf(String str) {
        return (NunkiScheduleType) Enum.valueOf(NunkiScheduleType.class, str);
    }

    public NunkiScheduleType(String str, int i, int i2, String str2, InterfaceC20171513pW interfaceC20171513pW) {
        this.id = i2;
        this.type = str2;
        this.nunkiScheduler = interfaceC20171513pW;
    }
}
