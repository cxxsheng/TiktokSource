package com.bytedance.ies.ugc.aweme.evil;

import X.C1511700pKf;
import X.C1868280ybn;
import X.C1868540ycD;
import X.C1868640ycN;
import X.C1868650ycO;
import X.C1868660ycP;
import X.C1868670ycQ;
import X.C1868680ycR;
import X.C1868710ycU;
import X.C1870720yfj;
import X.InterfaceC1868380ybx;
import X.InterfaceC1868700ycT;
import X.InterfaceC1868720ycV;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.evil.debug.api.IModulesCollectorService;
import com.bytedance.ies.ugc.aweme.evil.debug.devtool.module.method.Type;
import com.bytedance.ies.ugc.aweme.evil.lifecycle.Lifecycle;
import com.bytedance.ies.ugc.aweme.evil.tree.EvilStretchTree;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.yoga.YogaNode;
import com.facebook.yoga.YogaNodeFactory;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public abstract class Card implements InterfaceC1868720ycV, InterfaceC1868700ycT {
    public final Lazy LIZ;
    public boolean LIZIZ;
    public EvilStretchTree LIZJ;
    public final YogaNode LIZLLL;
    public final Map<String, Object> LJ;
    public final C1868670ycQ LJFF;
    public boolean LJI;
    public final C1868640ycN LJII;
    public IModulesCollectorService LJIIIIZZ;
    public final String LJIIIZ;
    public final C1868540ycD LJIIJ;
    public final C1868280ybn LJIIJJI;
    public final Map<Object, Object> LJIIL;
    public final InterfaceC1868380ybx LJIILIIL;
    public final Map<String, Object> LJIILJJIL;

    public enum RefreshFrom {
        LOAD,
        SET_STATE
    }

    public abstract void LIZIZ(C1868540ycD c1868540ycD, String str);

    public abstract Object LJFF(Continuation<? super Unit> continuation);

    public abstract Object LJII(Map<Object, ? extends Object> map, Continuation<? super Unit> continuation);

    public void LIZLLL() {
        LJIIIZ(new Card$destroyOther$1(this, null));
    }

    public final EvilStretchTree LJ() {
        EvilStretchTree evilStretchTree = this.LIZJ;
        if (evilStretchTree == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stretchTree");
        }
        return evilStretchTree;
    }

    public final boolean LJI() {
        Lifecycle.State state = this.LJFF.LIZIZ;
        if (state != null && state.isAtLeast(Lifecycle.State.LOADED)) {
            return true;
        }
        return false;
    }

    public final void finalize() {
        if (this.LJIIJ.LJIILL) {
            LIZLLL();
        } else {
            if (this.LJFF.LIZIZ == Lifecycle.State.INITIALIZED) {
                return;
            }
            LIZJ(Lifecycle.State.UNLOADED);
        }
    }

    public void LJIIJJI(Map<String, Object> lifeCycleData) {
        Intrinsics.checkNotNullParameter(lifeCycleData, "lifeCycleData");
        this.LJ.putAll(lifeCycleData);
    }

    public final void LIZJ(Lifecycle.State state) {
        if (this.LJIIJ.LJIILL) {
            return;
        }
        C1868670ycQ c1868670ycQ = this.LJFF;
        c1868670ycQ.getClass();
        Intrinsics.checkNotNullParameter(state, "state");
        c1868670ycQ.LIZIZ("setCurrentState");
        if (c1868670ycQ.LIZIZ != state) {
            c1868670ycQ.LIZIZ = state;
            if (!c1868670ycQ.LJ && c1868670ycQ.LIZLLL == 0) {
                c1868670ycQ.LJ = true;
                c1868670ycQ.LIZJ();
                c1868670ycQ.LJ = false;
                return;
            }
            c1868670ycQ.LJFF = true;
        }
    }

    public final <E> void LJIIIZ(Function1<? super Continuation<? super E>, ? extends Object> block) {
        InterfaceC1868380ybx interfaceC1868380ybx;
        Intrinsics.checkNotNullParameter(block, "block");
        if (this.LJIIJ.LJIJJ && (interfaceC1868380ybx = this.LJIILIIL) != null) {
            interfaceC1868380ybx.LIZ(new Card$runInLepusThreadWithGlobalScope$1(this, block, null), true);
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, CoroutineStart.UNDISPATCHED, new Card$runInLepusThreadWithGlobalScope$2(this, block, null), 1, null);
        }
    }

    public final Object LJIIIIZZ(Continuation continuation, Function1 function1) {
        InterfaceC1868380ybx interfaceC1868380ybx = this.LJIILIIL;
        if (interfaceC1868380ybx == null) {
            return function1.invoke(continuation);
        }
        return interfaceC1868380ybx.LIZIZ(continuation, function1);
    }

    @Override // X.InterfaceC1868700ycT
    public final void LIZ(InterfaceC1868720ycV source, Lifecycle.Event event) throws JSONException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C1868680ycR.LIZ[event.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        LIZIZ(this.LJIIJ, "onOffload()");
                        LIZLLL();
                        IModulesCollectorService iModulesCollectorService = this.LJIIIIZZ;
                        if (iModulesCollectorService != null) {
                            iModulesCollectorService.LIZIZ(new C1511700pKf(Type.Event, "onOffload", System.currentTimeMillis(), "--", "", ""));
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.LJI = false;
                C1868640ycN c1868640ycN = this.LJII;
                if (c1868640ycN.LIZ) {
                    c1868640ycN.LIZIZ = false;
                    LJIIJJI(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("isFirstCompleteShow", Boolean.FALSE)));
                }
                LJIIJJI(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("isFirstShow", Boolean.valueOf(this.LJI))));
                IModulesCollectorService iModulesCollectorService2 = this.LJIIIIZZ;
                if (iModulesCollectorService2 == null) {
                    return;
                }
                iModulesCollectorService2.LIZIZ(new C1511700pKf(Type.Event, "onHide", System.currentTimeMillis(), "--", "", ""));
                return;
            }
            LJIIJJI(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("isFirstShow", Boolean.valueOf(this.LJI))));
            IModulesCollectorService iModulesCollectorService3 = this.LJIIIIZZ;
            if (iModulesCollectorService3 == null) {
                return;
            }
            Type type = Type.Event;
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : ((LinkedHashMap) this.LJ).entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …             }.toString()");
            iModulesCollectorService3.LIZIZ(new C1511700pKf(type, "onShow", jCurrentTimeMillis, "--", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, ""));
            return;
        }
        LIZIZ(this.LJIIJ, "onLoad()");
        IModulesCollectorService iModulesCollectorService4 = this.LJIIIIZZ;
        if (iModulesCollectorService4 == null) {
            return;
        }
        iModulesCollectorService4.LIZIZ(new C1511700pKf(Type.Event, "onLoad", System.currentTimeMillis(), "--", "", ""));
    }

    public final void LJIIJ(int i, int i2, YogaNode yogaNode) {
        C1868540ycD c1868540ycD = this.LJIIJ;
        if (c1868540ycD.LIZLLL) {
            c1868540ycD.LIZLLL = false;
            try {
                C1870720yfj.LIZIZ(i, i2, this.LIZLLL, yogaNode);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.evi.Card", "tryLayout", "java/lang/Exception", ProfileManager.VERSION);
                this.LJIIJ.LIZLLL = true;
            }
        }
    }

    public Card(String uniqueID, C1868540ycD loadContext, C1868280ybn protoTree, Map<Object, Object> data, InterfaceC1868380ybx interfaceC1868380ybx, Map<String, ? extends Object> buildInMap) {
        InterfaceC1868720ycV interfaceC1868720ycV;
        boolean z;
        Lifecycle.Event event;
        Intrinsics.checkNotNullParameter(uniqueID, "uniqueID");
        Intrinsics.checkNotNullParameter(loadContext, "loadContext");
        Intrinsics.checkNotNullParameter(protoTree, "protoTree");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(buildInMap, "buildInMap");
        this.LJIIIZ = uniqueID;
        this.LJIIJ = loadContext;
        this.LJIIJJI = protoTree;
        this.LJIIL = data;
        this.LJIILIIL = interfaceC1868380ybx;
        this.LJIILJJIL = buildInMap;
        this.LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(133));
        this.LIZLLL = YogaNodeFactory.create();
        this.LJ = new LinkedHashMap();
        C1868670ycQ c1868670ycQ = new C1868670ycQ(this);
        c1868670ycQ.LIZIZ("addObserver");
        Lifecycle.State state = c1868670ycQ.LIZIZ;
        Lifecycle.State state2 = Lifecycle.State.UNLOADED;
        C1868650ycO c1868650ycO = new C1868650ycO(this, state != state2 ? Lifecycle.State.INITIALIZED : state2);
        if (c1868670ycQ.LIZ.LIZ(this, c1868650ycO) == null && (interfaceC1868720ycV = c1868670ycQ.LIZJ.get()) != null) {
            if (c1868670ycQ.LIZLLL == 0 && !c1868670ycQ.LJ) {
                z = false;
            } else {
                z = true;
            }
            Lifecycle.State stateLIZ = c1868670ycQ.LIZ(this);
            c1868670ycQ.LIZLLL++;
            while (c1868650ycO.LIZ.compareTo(stateLIZ) < 0 && c1868670ycQ.LIZ.contains(this)) {
                c1868670ycQ.LJI.add(c1868650ycO.LIZ);
                C1868710ycU c1868710ycU = Lifecycle.Event.Companion;
                Lifecycle.State state3 = c1868650ycO.LIZ;
                c1868710ycU.getClass();
                Intrinsics.checkNotNullParameter(state3, "state");
                int i = C1868660ycP.LIZIZ[state3.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        event = Lifecycle.Event.ON_SHOW;
                    } else {
                        throw new IllegalStateException("no event up from " + c1868650ycO.LIZ);
                    }
                } else {
                    event = Lifecycle.Event.ON_LOAD;
                }
                if (event != null) {
                    c1868650ycO.LIZ(interfaceC1868720ycV, event);
                    c1868670ycQ.LJI.remove(r1.size() - 1);
                    stateLIZ = c1868670ycQ.LIZ(this);
                } else {
                    throw new IllegalStateException("no event up from " + c1868650ycO.LIZ);
                }
            }
            if (!z) {
                c1868670ycQ.LIZJ();
            }
            c1868670ycQ.LIZLLL--;
        }
        this.LJFF = c1868670ycQ;
        this.LJI = true;
        this.LJII = new C1868640ycN();
    }
}
