package kouter.init;

import X.C0F28;
import X.C0FYH;
import X.C0FYQ;
import X.C389480F8t;
import X.C389540F8z;
import Y.AObjectS17S0000000_8;
import Y.AObjectS185S0200000_8;
import Y.AObjectS299S0100000_8;
import Y.AObjectS326S0200000_8;
import Y.AObjectS81S0101000_8;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import com.bytedance.kmp.krouter.KRoutePage;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.page.LiveTabOperationPage;
import com.bytedance.kmp.play_feedback.service.IPlayerFeedbackKmpService;
import com.bytedance.kmp.play_feedback.ui.error_select.ErrorVideoSelectDetailListKt;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.SubScribeManagerPageEnterParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.json.Json;

/* loaded from: classes54.dex */
public final class KRouterInitialization {
    public static final int $stable = 0;
    public static final KRouterInitialization INSTANCE = new KRouterInitialization();

    public final void init() {
        System.out.println((Object) "KRouterInit JVM, : execute kRouter registry");
        C0FYH.LIZ("/kmp/play_feedback/error_video_select", new C0FYQ() { // from class: X.0FYN
            @Override // X.C0FYQ
            public final C0FA2 newInstance() {
                return new KRoutePage() { // from class: X.0F28
                    @Override // com.bytedance.kmp.krouter.KRoutePage
                    public final C0F32 LJIIIZ() {
                        C0F32 c0f32 = new C0F32();
                        c0f32.LIZIZ.LIZ = true;
                        return c0f32;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.C0FA2
                    public final void LIZ(C0F5S c0f5s, int i) {
                        int i2;
                        Float fValueOf;
                        C386750EzG c386750EzG;
                        float f;
                        int i3;
                        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-607245934);
                        if ((i & 6) == 0) {
                            if (composerImplLJIJJLI.LJIIJJI(this)) {
                                i3 = 4;
                            } else {
                                i3 = 2;
                            }
                            i2 = i3 | i;
                        } else {
                            i2 = i;
                        }
                        if ((i2 & 3) == 2 && composerImplLJIJJLI.LJIIZILJ()) {
                            composerImplLJIJJLI.LJIJ();
                        } else {
                            composerImplLJIJJLI.LJIILJJIL(2136910476);
                            Object objLJII = composerImplLJIJJLI.LJII();
                            C0F5S.LIZ.getClass();
                            C0F5Y c0f5y = C0F5X.LIZIZ;
                            if (objLJII == c0f5y) {
                                Boolean bool = Boolean.FALSE;
                                C388910F6o.LJIILIIL();
                                objLJII = C388910F6o.LJ(bool, C385960Exz.LIZ);
                                composerImplLJIJJLI.LJIILIIL(objLJII);
                            }
                            AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) objLJII;
                            composerImplLJIJJLI.LJJJJ(false);
                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            composerImplLJIJJLI.LJIILJJIL(2136912504);
                            Object objLJII2 = composerImplLJIJJLI.LJII();
                            T t2 = objLJII2;
                            if (objLJII2 == c0f5y) {
                                C1ILX c1ilx = new C1ILX();
                                composerImplLJIJJLI.LJIILIIL(c1ilx);
                                t2 = c1ilx;
                            }
                            composerImplLJIJJLI.LJJJJ(false);
                            objectRef.element = t2;
                            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                            composerImplLJIJJLI.LJIILJJIL(2136914778);
                            Object objLJII3 = composerImplLJIJJLI.LJII();
                            T t3 = objLJII3;
                            if (objLJII3 == c0f5y) {
                                SnapshotStateList snapshotStateList = new SnapshotStateList();
                                composerImplLJIJJLI.LJIILIIL(snapshotStateList);
                                t3 = snapshotStateList;
                            }
                            composerImplLJIJJLI.LJJJJ(false);
                            objectRef2.element = t3;
                            C387180Ezx c387180Ezx = InterfaceC387190Ezy.LIZ;
                            InterfaceC387190Ezy interfaceC387190EzyLIZIZ = C0F1W.LIZIZ(c387180Ezx, C0FB9.LIZLLL(4294177780L), C0F40.LIZ);
                            IPlayerFeedbackKmpService iPlayerFeedbackKmpService = C384570Evk.LIZ;
                            if (iPlayerFeedbackKmpService != null) {
                                fValueOf = Float.valueOf(iPlayerFeedbackKmpService.getStatusBarHeight());
                            } else {
                                fValueOf = null;
                            }
                            composerImplLJIJJLI.LJIILJJIL(2136921554);
                            if (fValueOf == null) {
                                c386750EzG = null;
                            } else {
                                float fFloatValue = fValueOf.floatValue();
                                composerImplLJIJJLI.LJIILJJIL(1979348350);
                                float density = fFloatValue / ((InterfaceC371120Ea3) composerImplLJIJJLI.LJIILLIIL(CompositionLocalsKt.LJ)).getDensity();
                                composerImplLJIJJLI.LJJJJ(false);
                                c386750EzG = new C386750EzG(density);
                            }
                            composerImplLJIJJLI.LJJJJ(false);
                            if (c386750EzG != null) {
                                f = c386750EzG.a;
                            } else {
                                f = 0;
                            }
                            InterfaceC387190Ezy interfaceC387190EzyLIZJ = C0F3W.LIZJ(PaddingKt.LJII(interfaceC387190EzyLIZIZ, 0.0f, f, 0.0f, 0.0f, 13));
                            composerImplLJIJJLI.LJIILJJIL(-483455358);
                            C0F3L c0f3l = C0F3B.LIZJ;
                            C0F24.LIZ.getClass();
                            C0F1R c0f1r = C0F1O.LJIIL;
                            C0FH2 c0fh2LIZ = C388650F5o.LIZ(c0f3l, c0f1r, composerImplLJIJJLI);
                            composerImplLJIJJLI.LJIILJJIL(-1323940314);
                            int iLIZ = C0F5V.LIZ(composerImplLJIJJLI);
                            C0FRQ c0frqLJJIZ = composerImplLJIJJLI.LJJIZ();
                            ComposeUiNode.LJFF.getClass();
                            Function0<ComposeUiNode> function0 = ComposeUiNode.Companion.LIZIZ;
                            ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(interfaceC387190EzyLIZJ);
                            if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                                composerImplLJIJJLI.LJIIJ();
                                if (composerImplLJIJJLI.LJJJI) {
                                    composerImplLJIJJLI.LJIIIIZZ(function0);
                                } else {
                                    composerImplLJIJJLI.LJFF();
                                }
                                Function2<ComposeUiNode, C0FH2, Unit> function2 = ComposeUiNode.Companion.LJ;
                                C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZ, function2);
                                Function2<ComposeUiNode, C0FKW, Unit> function22 = ComposeUiNode.Companion.LIZLLL;
                                C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ, function22);
                                Function2<ComposeUiNode, Integer, Unit> function23 = ComposeUiNode.Companion.LJFF;
                                if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ))) {
                                    composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ));
                                    composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ), function23);
                                }
                                composableLambdaImplLIZ.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                                composerImplLJIJJLI.LJIILJJIL(2058660585);
                                composerImplLJIJJLI.LJIILJJIL(-1449388316);
                                Object objLJII4 = composerImplLJIJJLI.LJII();
                                if (objLJII4 == c0f5y) {
                                    objLJII4 = new AObjectS17S0000000_8(4);
                                    composerImplLJIJJLI.LJIILIIL(objLJII4);
                                }
                                composerImplLJIJJLI.LJJJJ(false);
                                C0F2A.LIZ(null, "选择异常视频", (Function0) objLJII4, composerImplLJIJJLI, 432, 1);
                                InterfaceC387190Ezy interfaceC387190EzyLIZJ2 = C0F3W.LIZJ(c387180Ezx);
                                composerImplLJIJJLI.LJIILJJIL(-483455358);
                                C0FH2 c0fh2LIZ2 = C388650F5o.LIZ(c0f3l, c0f1r, composerImplLJIJJLI);
                                composerImplLJIJJLI.LJIILJJIL(-1323940314);
                                int iLIZ2 = C0F5V.LIZ(composerImplLJIJJLI);
                                C0FRQ c0frqLJJIZ2 = composerImplLJIJJLI.LJJIZ();
                                ComposableLambdaImpl composableLambdaImplLIZ2 = C0F4W.LIZ(interfaceC387190EzyLIZJ2);
                                if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                                    composerImplLJIJJLI.LJIIJ();
                                    if (composerImplLJIJJLI.LJJJI) {
                                        composerImplLJIJJLI.LJIIIIZZ(function0);
                                    } else {
                                        composerImplLJIJJLI.LJFF();
                                    }
                                    C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZ2, function2);
                                    C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ2, function22);
                                    if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ2))) {
                                        composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ2));
                                        composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ2), function23);
                                    }
                                    composableLambdaImplLIZ2.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                                    composerImplLJIJJLI.LJIILJJIL(2058660585);
                                    InterfaceC387190Ezy interfaceC387190EzyLJ = C0F3W.LJ(C0F3W.LIZLLL(PaddingKt.LJII(c387180Ezx, 16, 0.0f, 0.0f, 0.0f, 14)), 44);
                                    C0F3E c0f3e = C0F3B.LJ;
                                    composerImplLJIJJLI.LJIILJJIL(-483455358);
                                    C0FH2 c0fh2LIZ3 = C388650F5o.LIZ(c0f3e, c0f1r, composerImplLJIJJLI);
                                    composerImplLJIJJLI.LJIILJJIL(-1323940314);
                                    int iLIZ3 = C0F5V.LIZ(composerImplLJIJJLI);
                                    C0FRQ c0frqLJJIZ3 = composerImplLJIJJLI.LJJIZ();
                                    ComposableLambdaImpl composableLambdaImplLIZ3 = C0F4W.LIZ(interfaceC387190EzyLJ);
                                    if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                                        composerImplLJIJJLI.LJIIJ();
                                        if (composerImplLJIJJLI.LJJJI) {
                                            composerImplLJIJJLI.LJIIIIZZ(function0);
                                        } else {
                                            composerImplLJIJJLI.LJFF();
                                        }
                                        C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZ3, function2);
                                        C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ3, function22);
                                        if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ3))) {
                                            composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ3));
                                            composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ3), function23);
                                        }
                                        composableLambdaImplLIZ3.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                                        composerImplLJIJJLI.LJIILJJIL(2058660585);
                                        TextKt.LIZ("今天", null, C0FB9.LIZLLL(4279638051L), C0FIE.LIZJ(15), null, C387540F1h.c, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerImplLJIJJLI, 200070, 0, 131026);
                                        composerImplLJIJJLI.LJJJJ(false);
                                        composerImplLJIJJLI.LJJJJ(true);
                                        composerImplLJIJJLI.LJJJJ(false);
                                        composerImplLJIJJLI.LJJJJ(false);
                                        ErrorVideoSelectDetailListKt.LIZ(C388720F5v.LIZ.LIZ(c387180Ezx, true), new AObjectS299S0100000_8(objectRef2, 11), new AObjectS185S0200000_8(objectRef, anonymousClass0974, 1), composerImplLJIJJLI, 0, 0);
                                        C0F2B.LIZ(c387180Ezx, "确定", ((Boolean) anonymousClass0974.getValue()).booleanValue(), new AObjectS326S0200000_8(objectRef2, objectRef, 2), composerImplLJIJJLI, 54, 0);
                                        composerImplLJIJJLI.LJJJJ(false);
                                        composerImplLJIJJLI.LJJJJ(true);
                                        composerImplLJIJJLI.LJJJJ(false);
                                        composerImplLJIJJLI.LJJJJ(false);
                                        composerImplLJIJJLI.LJJJJ(false);
                                        composerImplLJIJJLI.LJJJJ(true);
                                        composerImplLJIJJLI.LJJJJ(false);
                                        composerImplLJIJJLI.LJJJJ(false);
                                    } else {
                                        C0F5V.LIZIZ();
                                        throw null;
                                    }
                                } else {
                                    C0F5V.LIZIZ();
                                    throw null;
                                }
                            } else {
                                C0F5V.LIZIZ();
                                throw null;
                            }
                        }
                        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
                        if (c1iovLJJJJJL != null) {
                            c1iovLJJJJJL.LIZLLL = new AObjectS81S0101000_8(this, i, 0);
                        }
                    }
                };
            }
        }, Reflection.getOrCreateKotlinClass(C0F28.class));
        C0FYH.LIZ("/webcast/live_tab/operation_page", new C0FYQ() { // from class: X.0FYK
            @Override // X.C0FYQ
            public final C0FA2 newInstance() {
                return new LiveTabOperationPage();
            }
        }, Reflection.getOrCreateKotlinClass(LiveTabOperationPage.class));
        C0FYH.LIZ("aweme://common/subscribe/manage/detail", new C0FYQ() { // from class: X.0FYL
            @Override // X.C0FYQ
            public final C0FA2 newInstance() {
                return new KRoutePage() { // from class: X.0F8z
                    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(61));

                    @Override // X.C0FA2
                    public final void LIZJ() {
                    }

                    @Override // X.C0FA2
                    public final void LIZ(C0F5S c0f5s, int i) {
                        int i2;
                        int i3;
                        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(188603215);
                        if ((i & 6) == 0) {
                            if (composerImplLJIJJLI.LIZLLL(this)) {
                                i3 = 4;
                            } else {
                                i3 = 2;
                            }
                            i2 = i3 | i;
                        } else {
                            i2 = i;
                        }
                        if ((i2 & 3) == 2 && composerImplLJIJJLI.LJIIZILJ()) {
                            composerImplLJIJJLI.LJIJ();
                        } else {
                            C0F6N.LIZ(0, composerImplLJIJJLI, (String) this.LIZIZ.getValue());
                        }
                        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
                        if (c1iovLJJJJJL != null) {
                            c1iovLJJJJJL.LIZLLL = new AObjectS81S0101000_8(this, i, 11);
                        }
                    }
                };
            }
        }, Reflection.getOrCreateKotlinClass(C389540F8z.class));
        C0FYH.LIZ("aweme://common/subscribe/manage", new C0FYQ() { // from class: X.0FYM
            @Override // X.C0FYQ
            public final C0FA2 newInstance() {
                return new KRoutePage() { // from class: X.0F8t
                    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(62));

                    @Override // X.C0FA2
                    public final void LIZIZ() {
                    }

                    @Override // X.C0FA2
                    public final void LIZJ() {
                    }

                    @Override // X.C0FA2
                    public final void LIZLLL() {
                    }

                    @Override // X.C0FA2
                    public final void LJ() {
                    }

                    @Override // X.C0FA2
                    public final void LJI() {
                    }

                    @Override // X.C0FA2
                    public final void LJII() {
                    }

                    @Override // com.bytedance.kmp.krouter.KRoutePage
                    public final C0F32 LJIIIZ() {
                        C0F32 c0f32 = new C0F32();
                        c0f32.LIZIZ.LIZ = true;
                        return c0f32;
                    }

                    @Override // X.C0FA2
                    public final void LIZ(C0F5S c0f5s, int i) {
                        int i2;
                        int i3;
                        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(635881393);
                        if ((i & 6) == 0) {
                            if (composerImplLJIJJLI.LIZLLL(this)) {
                                i3 = 4;
                            } else {
                                i3 = 2;
                            }
                            i2 = i3 | i;
                        } else {
                            i2 = i;
                        }
                        if ((i2 & 3) == 2 && composerImplLJIJJLI.LJIIZILJ()) {
                            composerImplLJIJJLI.LJIJ();
                        } else {
                            Json.Default r2 = Json.Default;
                            String str = (String) this.LIZIZ.getValue();
                            r2.getSerializersModule();
                            C0F6N.LIZIZ((SubScribeManagerPageEnterParam) r2.decodeFromString(SubScribeManagerPageEnterParam.Companion.serializer(), str), composerImplLJIJJLI, 0);
                        }
                        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
                        if (c1iovLJJJJJL != null) {
                            c1iovLJJJJJL.LIZLLL = new AObjectS81S0101000_8(this, i, 12);
                        }
                    }
                };
            }
        }, Reflection.getOrCreateKotlinClass(C389480F8t.class));
    }
}
