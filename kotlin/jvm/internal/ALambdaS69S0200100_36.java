package kotlin.jvm.internal;

import X.C1821510xOM;
import X.InterfaceC1821500xOL;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.floating.XrCallingFloatWindowController;
import com.bytedance.android.xr.floating.XrFloatingWindowParam;
import com.bytedance.android.xr.fusion.IXrPreviewUIEventCallback;
import com.bytedance.android.xr.fusion.view.XrCallingSceneDispatcher;
import com.bytedance.android.xr.fusion.view.XrFeedShareFloatWindowSceneDispatcher;
import com.bytedance.android.xr.fusion.view.XrVoipFloatWindowSceneDispatcher;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public class ALambdaS69S0200100_36 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS69S0200100_36 aLambdaS69S0200100_36) {
        InterfaceC1821500xOL interfaceC1821500xOLLJIJI = ((XrVoipFloatWindowSceneDispatcher) aLambdaS69S0200100_36.l1).LJIJI();
        if (interfaceC1821500xOLLJIJI != null) {
            interfaceC1821500xOLLJIJI.LIZ(aLambdaS69S0200100_36.j2, (CameraState) aLambdaS69S0200100_36.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS69S0200100_36 aLambdaS69S0200100_36) {
        ((ArrayList) ((XrFeedShareFloatWindowSceneDispatcher) aLambdaS69S0200100_36.l1).v).remove(Long.valueOf(aLambdaS69S0200100_36.j2));
        ((Function0) aLambdaS69S0200100_36.l0).invoke();
        XrFeedShareFloatWindowSceneDispatcher xrFeedShareFloatWindowSceneDispatcher = (XrFeedShareFloatWindowSceneDispatcher) aLambdaS69S0200100_36.l1;
        xrFeedShareFloatWindowSceneDispatcher.LJJI(xrFeedShareFloatWindowSceneDispatcher.c);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS69S0200100_36 aLambdaS69S0200100_36) {
        Object next;
        List<C1821510xOM> list = ((XrVoipFloatWindowSceneDispatcher) aLambdaS69S0200100_36.l1).c;
        long j = aLambdaS69S0200100_36.j2;
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1821510xOM) next).LIZ == j) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1821510xOM c1821510xOM = (C1821510xOM) next;
        if (c1821510xOM != null) {
            CameraState cameraState = (CameraState) aLambdaS69S0200100_36.l0;
            Intrinsics.checkNotNullParameter(cameraState, "<set-?>");
            c1821510xOM.LJFF = cameraState;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS69S0200100_36 aLambdaS69S0200100_36) {
        List<C1821510xOM> list = ((XrVoipFloatWindowSceneDispatcher) aLambdaS69S0200100_36.l1).c;
        long j = aLambdaS69S0200100_36.j2;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C1821510xOM) obj).LIZ == j) {
                arrayList.add(obj);
            }
        }
        ((XrVoipFloatWindowSceneDispatcher) aLambdaS69S0200100_36.l1).c.removeAll(arrayList);
        ((Function0) aLambdaS69S0200100_36.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS69S0200100_36 aLambdaS69S0200100_36) {
        List<C1821510xOM> list = ((XrCallingSceneDispatcher) aLambdaS69S0200100_36.l1).c;
        long j = aLambdaS69S0200100_36.j2;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C1821510xOM) obj).LIZ == j) {
                arrayList.add(obj);
            }
        }
        ((XrCallingSceneDispatcher) aLambdaS69S0200100_36.l1).c.removeAll(arrayList);
        ((XrCallingSceneDispatcher) aLambdaS69S0200100_36.l1).i.LIZ(false);
        ((Function0) aLambdaS69S0200100_36.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS69S0200100_36 aLambdaS69S0200100_36) {
        if (Intrinsics.areEqual(((XrVoipFloatWindowSceneDispatcher) aLambdaS69S0200100_36.l1).LJIJI(), ((XrVoipFloatWindowSceneDispatcher) aLambdaS69S0200100_36.l1).LJIJ())) {
            InterfaceC1821500xOL interfaceC1821500xOLLJIJI = ((XrVoipFloatWindowSceneDispatcher) aLambdaS69S0200100_36.l1).LJIJI();
            if (interfaceC1821500xOLLJIJI != null) {
                long j = aLambdaS69S0200100_36.j2;
                interfaceC1821500xOLLJIJI.LJIIL(j, AFLambdaS394S0000000_36.get$arr$(25), new ALambdaS69S0200100_36((XrVoipFloatWindowSceneDispatcher) aLambdaS69S0200100_36.l1, (XrVoipFloatWindowSceneDispatcher) aLambdaS69S0200100_36.l0, (Function0<Unit>) j, 4L));
            }
        } else {
            InterfaceC1821500xOL interfaceC1821500xOLLJIJI2 = ((XrVoipFloatWindowSceneDispatcher) aLambdaS69S0200100_36.l1).LJIJI();
            if (interfaceC1821500xOLLJIJI2 != null) {
                long j2 = aLambdaS69S0200100_36.j2;
                interfaceC1821500xOLLJIJI2.LJIIL(j2, AFLambdaS394S0000000_36.get$arr$(25), new ALambdaS69S0200100_36((XrVoipFloatWindowSceneDispatcher) aLambdaS69S0200100_36.l1, (XrVoipFloatWindowSceneDispatcher) aLambdaS69S0200100_36.l0, (Function0<Unit>) j2, 5L));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS69S0200100_36 aLambdaS69S0200100_36) {
        List<C1821510xOM> list = ((XrVoipFloatWindowSceneDispatcher) aLambdaS69S0200100_36.l1).c;
        long j = aLambdaS69S0200100_36.j2;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C1821510xOM) obj).LIZ == j) {
                arrayList.add(obj);
            }
        }
        ((XrVoipFloatWindowSceneDispatcher) aLambdaS69S0200100_36.l1).c.removeAll(arrayList);
        ((Function0) aLambdaS69S0200100_36.l0).invoke();
        if (((XrVoipFloatWindowSceneDispatcher) aLambdaS69S0200100_36.l1).c.size() == 1) {
            XrVoipFloatWindowSceneDispatcher xrVoipFloatWindowSceneDispatcher = (XrVoipFloatWindowSceneDispatcher) aLambdaS69S0200100_36.l1;
            xrVoipFloatWindowSceneDispatcher.LJIIJJI(xrVoipFloatWindowSceneDispatcher.c);
            if (((XrVoipFloatWindowSceneDispatcher) aLambdaS69S0200100_36.l1).c.get(0).LIZ == XrUserManager.LIZJ()) {
                XrFloatingWindowParam xrFloatingWindowParamLJFF = XrCallingFloatWindowController.LJFF(Boolean.FALSE, false, false, false, 46);
                Pair pair = new Pair(Integer.valueOf(xrFloatingWindowParamLJFF.getWindowWidth()), Integer.valueOf(xrFloatingWindowParamLJFF.getWindowHeight()));
                IXrPreviewUIEventCallback iXrPreviewUIEventCallback = ((XrVoipFloatWindowSceneDispatcher) aLambdaS69S0200100_36.l1).y;
                if (iXrPreviewUIEventCallback != null) {
                    iXrPreviewUIEventCallback.onPreviewUIEvent(IXrPreviewUIEventCallback.XrPreviewUIEvent.FLOAT_WINDOW_UPDATE_SIZE.getValue(), pair);
                }
            }
        } else if (((XrVoipFloatWindowSceneDispatcher) aLambdaS69S0200100_36.l1).c.size() == 2) {
            ((XrVoipFloatWindowSceneDispatcher) aLambdaS69S0200100_36.l1).LJIILL();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS69S0200100_36) (LINE:67239943) kotlin.jvm.internal.ALambdaS69S0200100_36.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS69S0200100_36(XrFeedShareFloatWindowSceneDispatcher xrFeedShareFloatWindowSceneDispatcher, XrFeedShareFloatWindowSceneDispatcher xrFeedShareFloatWindowSceneDispatcher2, long j, Function0<Unit> function0) {
        Object obj;
        super(0);
        this.$t = function0;
        this.l1 = xrFeedShareFloatWindowSceneDispatcher;
        this.j2 = xrFeedShareFloatWindowSceneDispatcher2;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS69S0200100_36) (LINE:67305479) kotlin.jvm.internal.ALambdaS69S0200100_36.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS69S0200100_36(XrVoipFloatWindowSceneDispatcher xrVoipFloatWindowSceneDispatcher, XrVoipFloatWindowSceneDispatcher xrVoipFloatWindowSceneDispatcher2, long j, Function0<Unit> function0) {
        Object obj;
        super(0);
        this.$t = function0;
        this.l1 = xrVoipFloatWindowSceneDispatcher;
        this.j2 = xrVoipFloatWindowSceneDispatcher2;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS69S0200100_36) (LINE:67371008) kotlin.jvm.internal.ALambdaS69S0200100_36.$t int, block:B:2:0x0000 */
    public ALambdaS69S0200100_36(XrCallingSceneDispatcher xrCallingSceneDispatcher, XrCallingSceneDispatcher xrCallingSceneDispatcher2, Function0<Unit> function0, long j) {
        int i;
        super(0);
        this.$t = i;
        this.l1 = xrCallingSceneDispatcher;
        this.l0 = xrCallingSceneDispatcher2;
        this.j2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0200100_36(XrVoipFloatWindowSceneDispatcher xrVoipFloatWindowSceneDispatcher, CameraState cameraState, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = xrVoipFloatWindowSceneDispatcher;
        this.l0 = cameraState;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0200100_36(XrVoipFloatWindowSceneDispatcher xrVoipFloatWindowSceneDispatcher, long j, CameraState cameraState, int i) {
        super(0);
        this.$t = i;
        this.l1 = xrVoipFloatWindowSceneDispatcher;
        this.j2 = j;
        this.l0 = cameraState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS69S0200100_36) (LINE:67567616) kotlin.jvm.internal.ALambdaS69S0200100_36.$t int, block:B:2:0x0000 */
    public ALambdaS69S0200100_36(XrVoipFloatWindowSceneDispatcher xrVoipFloatWindowSceneDispatcher, XrVoipFloatWindowSceneDispatcher xrVoipFloatWindowSceneDispatcher2, Function0<Unit> function0, long j) {
        int i;
        super(0);
        this.$t = i;
        this.l1 = xrVoipFloatWindowSceneDispatcher;
        this.l0 = xrVoipFloatWindowSceneDispatcher2;
        this.j2 = function0;
    }
}
