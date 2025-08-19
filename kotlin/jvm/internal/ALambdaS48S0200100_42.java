package kotlin.jvm.internal;

import X.C15YU;
import X.C20617115fC;
import X.C20619115fW;
import X.C20619315fY;
import X.C20622415g3;
import android.os.SystemClock;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.LiveFlashViewModel;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.android.shopping.infeed.data.repo.InFeedProductRepository;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes38.dex */
public class ALambdaS48S0200100_42 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS48S0200100_42 aLambdaS48S0200100_42, Object obj) {
        String strLIZ;
        String strLIZ2;
        C20619315fY c20619315fY = (C20619315fY) obj;
        String str = "";
        SystemClock.uptimeMillis();
        List<InFeedProductV2> listLIZ = c20619315fY.LIZ();
        if (listLIZ != null && !listLIZ.isEmpty()) {
            InFeedProductRepository inFeedProductRepository = (InFeedProductRepository) aLambdaS48S0200100_42.l1;
            C20619115fW c20619115fWLIZIZ = c20619315fY.LIZIZ();
            String strLIZJ = null;
            if (c20619115fWLIZIZ != null) {
                strLIZ = c20619115fWLIZIZ.LIZ();
            } else {
                strLIZ = null;
            }
            inFeedProductRepository.p = strLIZ;
            InFeedProductRepository inFeedProductRepository2 = (InFeedProductRepository) aLambdaS48S0200100_42.l1;
            C20619115fW c20619115fWLIZIZ2 = c20619315fY.LIZIZ();
            if (c20619115fWLIZIZ2 != null) {
                strLIZJ = c20619115fWLIZIZ2.LIZJ();
            }
            inFeedProductRepository2.q = strLIZJ;
            ((InFeedProductRepository) aLambdaS48S0200100_42.l1).LJJI(c20619315fY.LIZ(), c20619315fY.LIZIZ(), true);
            ((ArrayList) ((InFeedProductRepository) aLambdaS48S0200100_42.l1).j).clear();
            ((ArrayList) ((InFeedProductRepository) aLambdaS48S0200100_42.l1).j).addAll(0, c20619315fY.LIZ());
            InFeedProductRepository inFeedProductRepository3 = (InFeedProductRepository) aLambdaS48S0200100_42.l1;
            inFeedProductRepository3.z = true;
            try {
                Consumer<C20617115fC> consumer = inFeedProductRepository3.l;
                if (consumer != null) {
                    consumer.accept(new C20617115fC(true, false, inFeedProductRepository3.j, Boolean.TRUE));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf8.dat.rep3.InFeedProductRepository$loadProductPack$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                ECExceptionMonitor.ensureNotReachHere(message);
            }
            InFeedProductRepository inFeedProductRepository4 = (InFeedProductRepository) aLambdaS48S0200100_42.l1;
            C20622415g3 c20622415g3LIZJ = c20619315fY.LIZJ();
            if (c20622415g3LIZJ == null || (strLIZ2 = c20622415g3LIZJ.LIZ()) == null) {
                strLIZ2 = "";
            }
            inFeedProductRepository4.k = strLIZ2;
            try {
                InFeedProductRepository inFeedProductRepository5 = (InFeedProductRepository) aLambdaS48S0200100_42.l1;
                Consumer<String> consumer2 = inFeedProductRepository5.f7134m;
                if (consumer2 != null) {
                    consumer2.accept(inFeedProductRepository5.k);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.inf8.dat.rep3.InFeedProductRepository$loadProductPack$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                String message2 = e2.getMessage();
                if (message2 != null) {
                    str = message2;
                }
                ECExceptionMonitor.ensureNotReachHere(str);
            }
            ((Function1) aLambdaS48S0200100_42.l0).invoke(Boolean.TRUE);
        } else {
            ((Function1) aLambdaS48S0200100_42.l0).invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0227  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS48S0200100_42 r28, java.lang.Object r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 863
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS48S0200100_42.invoke$0(kotlin.jvm.internal.ALambdaS48S0200100_42, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS48S0200100_42) (LINE:67239939) kotlin.jvm.internal.ALambdaS48S0200100_42.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS48S0200100_42) (LINE:67239941) kotlin.jvm.internal.ALambdaS48S0200100_42.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS48S0200100_42, kotlin.jvm.internal.Lambda] */
    public ALambdaS48S0200100_42(long j, long j2, InFeedProductRepository inFeedProductRepository, Function1<? super Boolean, Unit> function1) {
        long j3;
        Object obj;
        lambda.$t = function1;
        lambda.j2 = j3;
        lambda.l1 = obj;
        lambda.l0 = inFeedProductRepository;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0200100_42(LiveFlashViewModel liveFlashViewModel, C15YU c15yu, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveFlashViewModel;
        this.l0 = c15yu;
        this.j2 = j;
    }
}
