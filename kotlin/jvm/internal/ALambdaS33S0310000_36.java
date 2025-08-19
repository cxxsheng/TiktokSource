package kotlin.jvm.internal;

import X.C1822620xQ9;
import X.C1824690xTU;
import X.C1827020xXF;
import X.C1827040xXH;
import X.InterfaceC1838390xpa;
import X.InterfaceC288860BDt;
import com.bytedance.android.xferrari.network.INetworkCallBack;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.android.xferrari.network.utils.XQExceptionMonitor;
import com.bytedance.android.xferrari.network.utils.XQNetException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class ALambdaS33S0310000_36 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS33S0310000_36 aLambdaS33S0310000_36, Object obj) {
        ((InterfaceC288860BDt) aLambdaS33S0310000_36.l2).LIZJ((Effect) aLambdaS33S0310000_36.l1, !aLambdaS33S0310000_36.z3);
        CompletionBlock.DefaultImpls.onSuccess$default((CompletionBlock) aLambdaS33S0310000_36.l0, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1838390xpa.class), null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS33S0310000_36 aLambdaS33S0310000_36, Object obj) {
        ResultData resultData;
        int err_no;
        C1827040xXH c1827040xXH = (C1827040xXH) obj;
        int i = c1827040xXH.LIZ;
        if (i != 200) {
            Lazy lazy = XQNetworkUtils.LIZ;
            XQNetworkUtils.LIZ((INetworkCallBack) aLambdaS33S0310000_36.l0, C1827020xXF.LIZ(i), c1827040xXH.LIZIZ, aLambdaS33S0310000_36.z3);
            ((BehaviorSubject) aLambdaS33S0310000_36.l1).onNext(Boolean.FALSE);
        } else {
            try {
                Lazy lazy2 = XQNetworkUtils.LIZ;
                Intrinsics.checkNotNull(c1827040xXH);
                Object objLJI = XQNetworkUtils.LJI(c1827040xXH, (INetworkCallBack) aLambdaS33S0310000_36.l0, (Type) aLambdaS33S0310000_36.l2);
                if ((objLJI instanceof ResultData) && (err_no = (resultData = (ResultData) objLJI).getErr_no()) != 0) {
                    XQNetworkUtils.LIZ((INetworkCallBack) aLambdaS33S0310000_36.l0, new C1824690xTU(resultData.getErr_no(), resultData.getMessage(), resultData.getErr_tips(), 0, null, null, 56), c1827040xXH.LIZIZ, aLambdaS33S0310000_36.z3);
                    XQNetworkUtils.LJIIIIZZ(err_no, resultData.getSchema());
                } else {
                    INetworkCallBack iNetworkCallBack = (INetworkCallBack) aLambdaS33S0310000_36.l0;
                    List<XQNameValuePair> list = c1827040xXH.LIZIZ;
                    if (aLambdaS33S0310000_36.z3) {
                        C1822620xQ9.LIZLLL(new ALambdaS310S0300000_36(iNetworkCallBack, (INetworkCallBack<Object>) objLJI, list, (List<? extends XQNameValuePair>) 2));
                    } else {
                        iNetworkCallBack.onSuccess(objLJI, list);
                    }
                    ((BehaviorSubject) aLambdaS33S0310000_36.l1).onNext(Boolean.TRUE);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.xf.n.XQNetworkUtils$executePost$4$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C1824690xTU c1824690xTULIZJ = C1827020xXF.LIZJ(th);
                Lazy lazy3 = XQNetworkUtils.LIZ;
                XQNetworkUtils.LIZ((INetworkCallBack) aLambdaS33S0310000_36.l0, c1824690xTULIZJ, c1827040xXH.LIZIZ, aLambdaS33S0310000_36.z3);
                XQExceptionMonitor.LIZIZ(c1824690xTULIZJ.LIZIZ, new XQNetException(th));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS33S0310000_36(InterfaceC288860BDt interfaceC288860BDt, InterfaceC288860BDt interfaceC288860BDt2, Effect effect, boolean z, CompletionBlock<InterfaceC1838390xpa> completionBlock) {
        super(1);
        this.$t = completionBlock;
        this.l2 = interfaceC288860BDt;
        this.l1 = interfaceC288860BDt2;
        this.z3 = effect;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS33S0310000_36(INetworkCallBack iNetworkCallBack, INetworkCallBack<Object> iNetworkCallBack2, boolean z, BehaviorSubject<Boolean> behaviorSubject, Type type) {
        super(1);
        this.$t = type;
        this.l0 = iNetworkCallBack;
        this.z3 = iNetworkCallBack2;
        this.l1 = z;
        this.l2 = behaviorSubject;
    }
}
