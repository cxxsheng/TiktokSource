package com.ss.android.ugc.aweme.payload;

import X.AnonymousClass1342;
import X.AnonymousClass1373;
import X.C0TXP;
import X.C1373080lj5;
import X.C137I;
import X.C199997136y;
import X.C20038713Ly;
import X.C2274291DtI;
import X.InterfaceC1013140cMX;
import X.InterfaceC1279060jHR;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.ml.ab.SmartPerfLevelConfig;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PayloadComponent extends LogicComponent<C0TXP> implements C0TXP, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy c;
    public C20038713Ly d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "PayloadComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        if (this.d != null && ((Boolean) EnableRefreshPayload.LIZ.getValue()).booleanValue()) {
            AnonymousClass1373.LIZLLL(this.d);
        }
        super.onDestroy();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.137I, X.13Ly] */
    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C199997136y.LIZJ(C2274291DtI.LJFF(this));
        if (((Boolean) EnableRefreshPayload.LIZ.getValue()).booleanValue()) {
            ?? r0 = new C137I() { // from class: X.13Ly
                @Override // X.C137I
                public final void LIZIZ(C987680bhT profile) {
                    Intrinsics.checkNotNullParameter(profile, "profile");
                }
            };
            this.d = r0;
            AnonymousClass1373.LIZJ(r0);
            SmartPerfLevelConfig smartPerfLevelConfigLIZ = AnonymousClass1342.LIZ();
            if (smartPerfLevelConfigLIZ != null && smartPerfLevelConfigLIZ.allowUpdateSource("edit_init")) {
                C199997136y.LJ("edit_init");
            }
        }
    }

    public PayloadComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(804));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(803));
    }

    @Override // X.C0TXP
    public final float CP0(PayloadType level) {
        InterfaceC1013140cMX interfaceC1013140cMXLIZIZ;
        InterfaceC1013140cMX interfaceC1013140cMXLIZIZ2;
        InterfaceC1013140cMX interfaceC1013140cMXLIZIZ3;
        Intrinsics.checkNotNullParameter(level, "level");
        int i = C1373080lj5.LIZ[level.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    InterfaceC1279060jHR interfaceC1279060jHRLIZ = AnonymousClass1373.LIZ();
                    if (interfaceC1279060jHRLIZ == null || (interfaceC1013140cMXLIZIZ3 = interfaceC1279060jHRLIZ.LIZIZ()) == null) {
                        return 0.0f;
                    }
                    return interfaceC1013140cMXLIZIZ3.LIZ();
                }
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC1279060jHR interfaceC1279060jHRLIZ2 = AnonymousClass1373.LIZ();
            if (interfaceC1279060jHRLIZ2 == null || (interfaceC1013140cMXLIZIZ2 = interfaceC1279060jHRLIZ2.LIZIZ()) == null) {
                return 0.0f;
            }
            return interfaceC1013140cMXLIZIZ2.LIZIZ();
        }
        InterfaceC1279060jHR interfaceC1279060jHRLIZ3 = AnonymousClass1373.LIZ();
        if (interfaceC1279060jHRLIZ3 == null || (interfaceC1013140cMXLIZIZ = interfaceC1279060jHRLIZ3.LIZIZ()) == null) {
            return 0.0f;
        }
        return interfaceC1013140cMXLIZIZ.LIZJ();
    }

    @Override // X.C0TXP
    public final void gK0(final String scene, final PayloadType type) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(type, "type");
        final float fS0 = s0(type, Preference.PREF_MAIN);
        CreativeMonitorExperiment.LJII("check_payload", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.payload.PayloadComponent$mobPayload$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, scene);
                creativeMobEvent.appendParam("value", Float.valueOf(fS0));
                creativeMobEvent.appendParam("type", type.name());
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.C0TXP
    public final PayloadLevel op(final PayloadType type, final Preference pref) {
        final PayloadLevel payloadLevel;
        final String str = "save_draft";
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(pref, "pref");
        if (!((Boolean) EnableDynamicPayload.LIZ.getValue()).booleanValue()) {
            return PayloadLevel.LEVEL_NONE;
        }
        final float fS0 = s0(type, pref);
        if (fS0 == 0.0f) {
            payloadLevel = PayloadLevel.LEVEL_NONE;
        } else if (fS0 < ((Number) this.b.getValue()).intValue()) {
            payloadLevel = PayloadLevel.LEVEL_LOW;
        } else if (fS0 > ((Number) this.c.getValue()).intValue()) {
            payloadLevel = PayloadLevel.LEVEL_HIGH;
        } else {
            payloadLevel = PayloadLevel.LEVEL_MIDDLE;
        }
        CreativeMonitorExperiment.LJII("get_payload_level", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.payload.PayloadComponent$getPayloadLevel$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, str);
                creativeMobEvent.appendParam("value", Float.valueOf(fS0));
                creativeMobEvent.appendParam("level", payloadLevel.name());
                creativeMobEvent.appendParam("type", type.name());
                creativeMobEvent.appendParam("pref", pref.name());
                return Unit.INSTANCE;
            }
        });
        return payloadLevel;
    }

    public final float s0(PayloadType type, Preference pref) {
        InterfaceC1013140cMX interfaceC1013140cMXLIZ;
        InterfaceC1013140cMX interfaceC1013140cMXLIZ2;
        InterfaceC1013140cMX interfaceC1013140cMXLIZ3;
        InterfaceC1013140cMX interfaceC1013140cMXLIZJ;
        InterfaceC1013140cMX interfaceC1013140cMXLIZJ2;
        InterfaceC1013140cMX interfaceC1013140cMXLIZJ3;
        InterfaceC1013140cMX interfaceC1013140cMXLIZLLL;
        InterfaceC1013140cMX interfaceC1013140cMXLIZLLL2;
        InterfaceC1013140cMX interfaceC1013140cMXLIZLLL3;
        InterfaceC1013140cMX memory;
        InterfaceC1013140cMX memory2;
        InterfaceC1013140cMX memory3;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(pref, "pref");
        int i = C1373080lj5.LIZIZ[pref.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            int i2 = C1373080lj5.LIZ[type.ordinal()];
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    if (i2 == 3) {
                                        InterfaceC1279060jHR interfaceC1279060jHRLIZ = AnonymousClass1373.LIZ();
                                        if (interfaceC1279060jHRLIZ == null || (memory3 = interfaceC1279060jHRLIZ.getMemory()) == null) {
                                            return 0.0f;
                                        }
                                        return memory3.LIZ();
                                    }
                                    throw new NoWhenBranchMatchedException();
                                }
                                InterfaceC1279060jHR interfaceC1279060jHRLIZ2 = AnonymousClass1373.LIZ();
                                if (interfaceC1279060jHRLIZ2 == null || (memory2 = interfaceC1279060jHRLIZ2.getMemory()) == null) {
                                    return 0.0f;
                                }
                                return memory2.LIZIZ();
                            }
                            InterfaceC1279060jHR interfaceC1279060jHRLIZ3 = AnonymousClass1373.LIZ();
                            if (interfaceC1279060jHRLIZ3 == null || (memory = interfaceC1279060jHRLIZ3.getMemory()) == null) {
                                return 0.0f;
                            }
                            return memory.LIZJ();
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    int i3 = C1373080lj5.LIZ[type.ordinal()];
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 == 3) {
                                InterfaceC1279060jHR interfaceC1279060jHRLIZ4 = AnonymousClass1373.LIZ();
                                if (interfaceC1279060jHRLIZ4 == null || (interfaceC1013140cMXLIZLLL3 = interfaceC1279060jHRLIZ4.LIZLLL()) == null) {
                                    return 0.0f;
                                }
                                return interfaceC1013140cMXLIZLLL3.LIZ();
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        InterfaceC1279060jHR interfaceC1279060jHRLIZ5 = AnonymousClass1373.LIZ();
                        if (interfaceC1279060jHRLIZ5 == null || (interfaceC1013140cMXLIZLLL2 = interfaceC1279060jHRLIZ5.LIZLLL()) == null) {
                            return 0.0f;
                        }
                        return interfaceC1013140cMXLIZLLL2.LIZIZ();
                    }
                    InterfaceC1279060jHR interfaceC1279060jHRLIZ6 = AnonymousClass1373.LIZ();
                    if (interfaceC1279060jHRLIZ6 == null || (interfaceC1013140cMXLIZLLL = interfaceC1279060jHRLIZ6.LIZLLL()) == null) {
                        return 0.0f;
                    }
                    return interfaceC1013140cMXLIZLLL.LIZJ();
                }
                int i4 = C1373080lj5.LIZ[type.ordinal()];
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 == 3) {
                            InterfaceC1279060jHR interfaceC1279060jHRLIZ7 = AnonymousClass1373.LIZ();
                            if (interfaceC1279060jHRLIZ7 == null || (interfaceC1013140cMXLIZJ3 = interfaceC1279060jHRLIZ7.LIZJ()) == null) {
                                return 0.0f;
                            }
                            return interfaceC1013140cMXLIZJ3.LIZ();
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    InterfaceC1279060jHR interfaceC1279060jHRLIZ8 = AnonymousClass1373.LIZ();
                    if (interfaceC1279060jHRLIZ8 == null || (interfaceC1013140cMXLIZJ2 = interfaceC1279060jHRLIZ8.LIZJ()) == null) {
                        return 0.0f;
                    }
                    return interfaceC1013140cMXLIZJ2.LIZIZ();
                }
                InterfaceC1279060jHR interfaceC1279060jHRLIZ9 = AnonymousClass1373.LIZ();
                if (interfaceC1279060jHRLIZ9 == null || (interfaceC1013140cMXLIZJ = interfaceC1279060jHRLIZ9.LIZJ()) == null) {
                    return 0.0f;
                }
                return interfaceC1013140cMXLIZJ.LIZJ();
            }
            int i5 = C1373080lj5.LIZ[type.ordinal()];
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 == 3) {
                        InterfaceC1279060jHR interfaceC1279060jHRLIZ10 = AnonymousClass1373.LIZ();
                        if (interfaceC1279060jHRLIZ10 == null || (interfaceC1013140cMXLIZ3 = interfaceC1279060jHRLIZ10.LIZ()) == null) {
                            return 0.0f;
                        }
                        return interfaceC1013140cMXLIZ3.LIZ();
                    }
                    throw new NoWhenBranchMatchedException();
                }
                InterfaceC1279060jHR interfaceC1279060jHRLIZ11 = AnonymousClass1373.LIZ();
                if (interfaceC1279060jHRLIZ11 == null || (interfaceC1013140cMXLIZ2 = interfaceC1279060jHRLIZ11.LIZ()) == null) {
                    return 0.0f;
                }
                return interfaceC1013140cMXLIZ2.LIZIZ();
            }
            InterfaceC1279060jHR interfaceC1279060jHRLIZ12 = AnonymousClass1373.LIZ();
            if (interfaceC1279060jHRLIZ12 == null || (interfaceC1013140cMXLIZ = interfaceC1279060jHRLIZ12.LIZ()) == null) {
                return 0.0f;
            }
            return interfaceC1013140cMXLIZ.LIZJ();
        }
        return CP0(type);
    }
}
