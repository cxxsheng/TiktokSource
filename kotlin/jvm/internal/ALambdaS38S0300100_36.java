package kotlin.jvm.internal;

import X.C1821510xOM;
import X.C1828450xZY;
import X.ViewOnClickListenerC1812500x9p;
import com.bytedance.android.xr.fusion.view.IFusionMemberDisplayDelegate$initDisplayLayout$1;
import com.bytedance.android.xr.fusion.view.SingleMemberDisplayDelegate;
import com.bytedance.android.xr.fusion.view.XrCallingSceneDispatcher;
import com.bytedance.android.xr.fusion.view.XrVoipFloatWindowSceneDispatcher;
import com.bytedance.android.xr.xrsdk_api.business.IAvCallViewController$AvCallPreviewStyle;
import com.bytedance.android.xr.xrsdk_api.model.CallerState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public class ALambdaS38S0300100_36 extends Lambda implements Function0 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS38S0300100_36 aLambdaS38S0300100_36) {
        Function0 function0 = (Function0) aLambdaS38S0300100_36.l0;
        if (function0 != null) {
            function0.invoke();
        }
        if (((SingleMemberDisplayDelegate) aLambdaS38S0300100_36.l2).d.invoke().booleanValue()) {
            ((SingleMemberDisplayDelegate) aLambdaS38S0300100_36.l2).LJIL(Long.valueOf(aLambdaS38S0300100_36.j3), (CallerState) aLambdaS38S0300100_36.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS38S0300100_36 aLambdaS38S0300100_36) {
        Object next;
        List<C1821510xOM> list = ((XrVoipFloatWindowSceneDispatcher) aLambdaS38S0300100_36.l2).c;
        long j = aLambdaS38S0300100_36.j3;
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
            CallerState callerState = (CallerState) aLambdaS38S0300100_36.l0;
            Intrinsics.checkNotNullParameter(callerState, "<set-?>");
            c1821510xOM.LIZLLL = callerState;
            c1821510xOM.LIZJ = (C1828450xZY) aLambdaS38S0300100_36.l1;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS38S0300100_36 aLambdaS38S0300100_36) {
        List<C1821510xOM> list = ((XrCallingSceneDispatcher) aLambdaS38S0300100_36.l1).c;
        long j = aLambdaS38S0300100_36.j3;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C1821510xOM) obj).LIZ == j) {
                arrayList.add(obj);
            }
        }
        ((XrCallingSceneDispatcher) aLambdaS38S0300100_36.l1).c.removeAll(arrayList);
        SingleMemberDisplayDelegate singleMemberDisplayDelegate = ((XrCallingSceneDispatcher.XrMemberPreviewDelegateHolder) aLambdaS38S0300100_36.l2).LIZJ;
        if (singleMemberDisplayDelegate != null) {
            singleMemberDisplayDelegate.LJJ(IAvCallViewController$AvCallPreviewStyle.AVERAGE);
        }
        SingleMemberDisplayDelegate singleMemberDisplayDelegate2 = ((XrCallingSceneDispatcher.XrMemberPreviewDelegateHolder) aLambdaS38S0300100_36.l2).LIZJ;
        if (singleMemberDisplayDelegate2 != null) {
            singleMemberDisplayDelegate2.LJIIIZ(((XrCallingSceneDispatcher) aLambdaS38S0300100_36.l1).c, new IFusionMemberDisplayDelegate$initDisplayLayout$1());
        }
        SingleMemberDisplayDelegate singleMemberDisplayDelegate3 = ((XrCallingSceneDispatcher.XrMemberPreviewDelegateHolder) aLambdaS38S0300100_36.l2).LIZJ;
        if (singleMemberDisplayDelegate3 != null) {
            singleMemberDisplayDelegate3.LJIIIIZZ((ViewOnClickListenerC1812500x9p) ((XrCallingSceneDispatcher) aLambdaS38S0300100_36.l1).j.getValue());
        }
        ((Function0) aLambdaS38S0300100_36.l0).invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0000: IPUT (r8 I:int), (r2 I:kotlin.jvm.internal.ALambdaS38S0300100_36) (LINE:84017152) kotlin.jvm.internal.ALambdaS38S0300100_36.$t int, block:B:2:0x0000 */
    public ALambdaS38S0300100_36(XrCallingSceneDispatcher xrCallingSceneDispatcher, XrCallingSceneDispatcher xrCallingSceneDispatcher2, XrCallingSceneDispatcher.XrMemberPreviewDelegateHolder xrMemberPreviewDelegateHolder, Function0<Unit> function0, long j) {
        int i;
        super(0);
        this.$t = i;
        this.l1 = xrCallingSceneDispatcher;
        this.l2 = xrCallingSceneDispatcher2;
        this.l0 = xrMemberPreviewDelegateHolder;
        this.j3 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS38S0300100_36) (LINE:84082697) kotlin.jvm.internal.ALambdaS38S0300100_36.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS38S0300100_36(Function0 function0, Function0<Unit> function02, SingleMemberDisplayDelegate singleMemberDisplayDelegate, long j, CallerState callerState) {
        Object obj;
        super(0);
        this.$t = callerState;
        this.l0 = function0;
        this.l2 = function02;
        this.j3 = singleMemberDisplayDelegate;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0300100_36(XrVoipFloatWindowSceneDispatcher xrVoipFloatWindowSceneDispatcher, CallerState callerState, C1828450xZY c1828450xZY, long j, int i) {
        super(0);
        this.$t = i;
        this.l2 = xrVoipFloatWindowSceneDispatcher;
        this.l0 = callerState;
        this.l1 = c1828450xZY;
        this.j3 = j;
    }
}
