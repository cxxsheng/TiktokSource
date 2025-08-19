package com.ss.android.ugc.aweme.plugin.trace;

import X.AbstractC2318991FjC;
import X.AbstractC2319761FkR;
import X.AnonymousClass0874;
import X.C01RJ;
import X.C2319751FkQ;
import X.C2319781FkT;
import X.C2319811FkW;
import X.C2320001Fkp;
import X.C2320021Fkr;
import X.InterfaceC2318981FjB;
import X.InterfaceC2320041Fkt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.ugc.aweme.plugin.common.trace.PluginTraceService;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PluginStateRegistry implements InterfaceC2320041Fkt {
    public static final PluginStateRegistry LIZ;
    public static final ConcurrentHashMap<String, C2319751FkQ> LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes46.dex */
    public static final class Phase {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Phase[] $VALUES;
        public static final Phase DOWNLOAD;
        public static final Phase FETCH;
        public static final Phase INSTALL;
        public static final Phase LOAD;
        public static final Phase PENDING;
        public final String typeName;

        public static EnumEntries<Phase> getEntries() {
            return $ENTRIES;
        }

        public final String getTypeName() {
            return this.typeName;
        }

        public static Phase[] values() {
            return (Phase[]) $VALUES.clone();
        }

        static {
            Phase phase = new Phase("PENDING", 0, "pending");
            PENDING = phase;
            Phase phase2 = new Phase("FETCH", 1, "fetch");
            FETCH = phase2;
            Phase phase3 = new Phase("DOWNLOAD", 2, "download");
            DOWNLOAD = phase3;
            Phase phase4 = new Phase("INSTALL", 3, "install");
            INSTALL = phase4;
            Phase phase5 = new Phase("LOAD", 4, TrackLoadSettingsAtom.TYPE);
            LOAD = phase5;
            Phase[] phaseArr = {phase, phase2, phase3, phase4, phase5};
            $VALUES = phaseArr;
            $ENTRIES = EnumEntriesKt.enumEntries(phaseArr);
        }

        public static Phase valueOf(String str) {
            return (Phase) Enum.valueOf(Phase.class, str);
        }

        public Phase(String str, int i, String str2) {
            this.typeName = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PhaseState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PhaseState[] $VALUES;
        public static final PhaseState FAILED;
        public static final PhaseState START;
        public static final PhaseState SUCCESS;
        public final int order;

        public static EnumEntries<PhaseState> getEntries() {
            return $ENTRIES;
        }

        public final int getOrder() {
            return this.order;
        }

        public static PhaseState[] values() {
            return (PhaseState[]) $VALUES.clone();
        }

        static {
            PhaseState phaseState = new PhaseState("START", 0, 0);
            START = phaseState;
            PhaseState phaseState2 = new PhaseState("SUCCESS", 1, 1);
            SUCCESS = phaseState2;
            PhaseState phaseState3 = new PhaseState("FAILED", 2, 1);
            FAILED = phaseState3;
            PhaseState[] phaseStateArr = {phaseState, phaseState2, phaseState3};
            $VALUES = phaseStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(phaseStateArr);
        }

        public static PhaseState valueOf(String str) {
            return (PhaseState) Enum.valueOf(PhaseState.class, str);
        }

        public PhaseState(String str, int i, int i2) {
            this.order = i2;
        }
    }

    static {
        PluginStateRegistry pluginStateRegistry = new PluginStateRegistry();
        LIZ = pluginStateRegistry;
        LIZIZ = new ConcurrentHashMap<>();
        if (C01RJ.LIZIZ()) {
            ((CopyOnWriteArrayList) C2320021Fkr.LIZ().LIZIZ).add(pluginStateRegistry);
        }
    }

    public static C2319751FkQ LIZIZ(String str) {
        C2319751FkQ c2319751FkQPutIfAbsent;
        ConcurrentHashMap<String, C2319751FkQ> concurrentHashMap = LIZIZ;
        C2319751FkQ c2319751FkQ = concurrentHashMap.get(str);
        if (c2319751FkQ == null && (c2319751FkQPutIfAbsent = concurrentHashMap.putIfAbsent(str, (c2319751FkQ = new C2319751FkQ(str)))) != null) {
            c2319751FkQ = c2319751FkQPutIfAbsent;
        }
        return c2319751FkQ;
    }

    public static void LIZJ(String plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        try {
            if (C01RJ.LIZIZ()) {
                C2319751FkQ c2319751FkQLIZIZ = LIZIZ(plugin);
                C2319781FkT c2319781FkT = C2319751FkQ.LJII;
                c2319751FkQLIZIZ.LIZLLL(101, 0, null, null, null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.tra2.PluginStateRegistry", "onPluginFetched", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC2320041Fkt
    public final void LIZ(C2320001Fkp c2320001Fkp) {
        try {
            if (!C01RJ.LIZIZ() || c2320001Fkp == null) {
                return;
            }
            String str = c2320001Fkp.LIZ;
            Intrinsics.checkNotNullExpressionValue(str, "getPackageName(...)");
            LIZIZ(str).LIZLLL(c2320001Fkp.LIZJ, c2320001Fkp.LIZIZ, null, null, Long.valueOf(c2320001Fkp.LIZLLL));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.tra2.PluginStateRegistry", "osta1cha1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1FjT] */
    public static void LIZLLL(InterfaceC2318981FjB recorder, final String plugin, Phase targetPhase, final boolean z) {
        boolean z2;
        boolean z3;
        C2319751FkQ c2319751FkQPutIfAbsent;
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        Intrinsics.checkNotNullParameter(targetPhase, "targetPhase");
        if (C01RJ.LIZIZ()) {
            PluginTraceService.TraceRecorder recorder2 = recorder.LIZJ(new AbstractC2318991FjC<AbstractC2319761FkR>(plugin, z) { // from class: X.1FjT

                @SerializedName("plugin")
                @Expose
                public final String LIZJ;

                @SerializedName("immediately")
                @Expose
                public final boolean LIZLLL;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("plugin_state_change", "plugin_state_change");
                    Intrinsics.checkNotNullParameter(plugin, "plugin");
                    this.LIZJ = plugin;
                    this.LIZLLL = z;
                }
            }, Boolean.FALSE);
            ConcurrentHashMap<String, C2319751FkQ> concurrentHashMap = LIZIZ;
            C2319751FkQ c2319751FkQ = concurrentHashMap.get(plugin);
            if (c2319751FkQ == null && (c2319751FkQPutIfAbsent = concurrentHashMap.putIfAbsent(plugin, (c2319751FkQ = new C2319751FkQ(plugin)))) != null) {
                c2319751FkQ = c2319751FkQPutIfAbsent;
            }
            C2319751FkQ c2319751FkQ2 = c2319751FkQ;
            C2319781FkT c2319781FkT = new C2319781FkT(targetPhase, PhaseState.SUCCESS);
            Intrinsics.checkNotNullParameter(recorder2, "recorder");
            try {
                C2319781FkT c2319781FkT2 = c2319751FkQ2.LIZIZ;
                C2319781FkT c2319781FkT3 = C2319751FkQ.LJIIIZ;
                if (c2319781FkT2.LIZ(c2319781FkT3) <= 0 && z) {
                    String plugin2 = c2319751FkQ2.LIZ;
                    Intrinsics.checkNotNullParameter(plugin2, "plugin");
                    LinkedList<String> linkedList = AnonymousClass0874.LIZ;
                    linkedList.remove(plugin2);
                    linkedList.push(plugin2);
                }
                boolean z4 = false;
                if (c2319751FkQ2.LIZIZ.LIZ(c2319781FkT) >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (c2319751FkQ2.LIZIZ.LIZ(c2319781FkT3) <= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                recorder2.LIZIZ(new C2319811FkW("request"), false);
                AbstractC2319761FkR abstractC2319761FkRLIZIZ = c2319751FkQ2.LIZIZ(c2319751FkQ2.LIZIZ);
                if (!z2 && z3) {
                    z4 = true;
                }
                recorder2.LIZIZ(abstractC2319761FkRLIZIZ, z4);
                if (!z2) {
                    c2319751FkQ2.LIZJ.put(recorder2, c2319781FkT);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.tra2.PluginStateRegistry$PluginLifeCycle", "registerRequest", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void onPluginReportEvent(int i, String packageName, int i2, int i3, long j) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            if (C01RJ.LIZIZ()) {
                C2319751FkQ c2319751FkQLIZIZ = LIZIZ(packageName);
                Integer numValueOf = Integer.valueOf(i2);
                Long lValueOf = Long.valueOf(j);
                C2319781FkT c2319781FkT = C2319751FkQ.LJII;
                c2319751FkQLIZIZ.LIZLLL(i, i3, numValueOf, lValueOf, null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.tra2.PluginStateRegistry", "onPluginReportEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
