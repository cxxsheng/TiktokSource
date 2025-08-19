package kotlin.jvm.internal;

import X.C1375760lnP;
import X.C1375770lnQ;
import X.C1375890lnc;
import X.C1375900lnd;
import X.C714460RtZ;
import X.C817760Vvn;
import X.InterfaceC1375750lnO;
import X.InterfaceC1375780lnR;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.aigc.exception.AigcException;
import com.ss.android.ugc.aweme.shortvideo.aigc.manager.AigcEcgMonitor;
import com.ss.android.ugc.aweme.tools.infini.erase.logic.SplitResultManager;
import com.ss.android.ugc.aweme.tools.infini.erase.logic.UploadSourceManager;
import com.ss.android.ugc.aweme.tools.infini.erase.utils.EraseMobUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeoutException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS7S1300100_29 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S1300100_29 aLambdaS7S1300100_29, Object obj) {
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS7S1300100_29.j4;
        HashMap perfInfo = (HashMap) aLambdaS7S1300100_29.l1;
        Intrinsics.checkNotNullParameter(perfInfo, "perfInfo");
        perfInfo.put("split_dag_cost", Long.valueOf(jCurrentTimeMillis));
        ((HashMap) ((SplitResultManager) aLambdaS7S1300100_29.l3).LIZJ.getValue()).remove(((C1375770lnQ) aLambdaS7S1300100_29.l2).LIZIZ);
        HashMap extra = C1375890lnc.LIZ((HashMap) aLambdaS7S1300100_29.l1);
        C1375900lnd c1375900lndLIZ = C1375900lnd.LIZ((C1375900lnd) obj, ((C1375770lnQ) aLambdaS7S1300100_29.l2).LIZIZ, false, extra, 11);
        SplitResultManager splitResultManager = (SplitResultManager) aLambdaS7S1300100_29.l3;
        ((HashMap) splitResultManager.LJ.getValue()).put(((C1375770lnQ) aLambdaS7S1300100_29.l2).LIZIZ, c1375900lndLIZ);
        SplitResultManager splitResultManager2 = (SplitResultManager) aLambdaS7S1300100_29.l3;
        String str = ((C1375770lnQ) aLambdaS7S1300100_29.l2).LIZIZ;
        ArrayList<InterfaceC1375780lnR> arrayList = splitResultManager2.LIZIZ().get(str);
        if (arrayList != null) {
            Iterator<InterfaceC1375780lnR> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().LJLLILLLL(str, c1375900lndLIZ);
            }
        }
        splitResultManager2.LIZIZ().remove(str);
        AigcEcgMonitor.LIZLLL(jCurrentTimeMillis, "tool_performance_erase_split_result", aLambdaS7S1300100_29.s0, extra, false);
        C1375770lnQ c1375770lnQ = (C1375770lnQ) aLambdaS7S1300100_29.l2;
        String creationId = c1375770lnQ.LIZ;
        boolean z = c1375770lnQ.LIZLLL;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        EraseMobUtils.LJIIL(creationId, "success", jCurrentTimeMillis, z, extra, 0, "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS7S1300100_29 aLambdaS7S1300100_29, Object obj) {
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS7S1300100_29.j4;
        HashMap perfInfo = (HashMap) aLambdaS7S1300100_29.l1;
        Intrinsics.checkNotNullParameter(perfInfo, "perfInfo");
        perfInfo.put("upload_source_dag_cost", Long.valueOf(jCurrentTimeMillis));
        ((HashMap) ((UploadSourceManager) aLambdaS7S1300100_29.l3).LIZJ.getValue()).remove(((C1375760lnP) aLambdaS7S1300100_29.l2).LIZIZ());
        HashMap mapLIZ = C1375890lnc.LIZ((HashMap) aLambdaS7S1300100_29.l1);
        C714460RtZ c714460RtZLIZ = C714460RtZ.LIZ((C714460RtZ) obj, false, mapLIZ, 15);
        UploadSourceManager uploadSourceManager = (UploadSourceManager) aLambdaS7S1300100_29.l3;
        ((HashMap) uploadSourceManager.LJ.getValue()).put(((C1375760lnP) aLambdaS7S1300100_29.l2).LIZIZ(), c714460RtZLIZ);
        UploadSourceManager uploadSourceManager2 = (UploadSourceManager) aLambdaS7S1300100_29.l3;
        String strLIZIZ = ((C1375760lnP) aLambdaS7S1300100_29.l2).LIZIZ();
        ArrayList<InterfaceC1375750lnO> arrayList = uploadSourceManager2.LIZIZ().get(strLIZIZ);
        if (arrayList != null) {
            Iterator<InterfaceC1375750lnO> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onSuccess();
            }
        }
        uploadSourceManager2.LIZIZ().remove(strLIZIZ);
        AigcEcgMonitor.LIZLLL(jCurrentTimeMillis, "tool_performance_erase_upload_source", aLambdaS7S1300100_29.s0, mapLIZ, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS7S1300100_29 aLambdaS7S1300100_29, Object obj) {
        Throwable th = (Throwable) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS7S1300100_29.j4;
        HashMap perfInfo = (HashMap) aLambdaS7S1300100_29.l1;
        Intrinsics.checkNotNullParameter(perfInfo, "perfInfo");
        perfInfo.put("upload_source_dag_cost", Long.valueOf(jCurrentTimeMillis));
        ((HashMap) ((UploadSourceManager) aLambdaS7S1300100_29.l3).LIZJ.getValue()).remove(((C1375760lnP) aLambdaS7S1300100_29.l2).LIZIZ());
        UploadSourceManager uploadSourceManager = (UploadSourceManager) aLambdaS7S1300100_29.l3;
        String strLIZIZ = ((C1375760lnP) aLambdaS7S1300100_29.l2).LIZIZ();
        th.getMessage();
        ArrayList<InterfaceC1375750lnO> arrayList = uploadSourceManager.LIZIZ().get(strLIZIZ);
        if (arrayList != null) {
            Iterator<InterfaceC1375750lnO> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onError();
            }
        }
        uploadSourceManager.LIZIZ().remove(strLIZIZ);
        AigcEcgMonitor.LIZ("tool_performance_erase_upload_source", aLambdaS7S1300100_29.s0, jCurrentTimeMillis, -1, String.valueOf(th.getMessage()), true, C1375890lnc.LIZ((HashMap) aLambdaS7S1300100_29.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S1300100_29 aLambdaS7S1300100_29, Object obj) {
        Throwable th = (Throwable) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS7S1300100_29.j4;
        HashMap perfInfo = (HashMap) aLambdaS7S1300100_29.l1;
        Intrinsics.checkNotNullParameter(perfInfo, "perfInfo");
        perfInfo.put("split_dag_cost", Long.valueOf(jCurrentTimeMillis));
        ((HashMap) ((SplitResultManager) aLambdaS7S1300100_29.l3).LIZJ.getValue()).remove(((C1375770lnQ) aLambdaS7S1300100_29.l2).LIZIZ);
        int i = -1;
        if (th instanceof TimeoutException) {
            SplitResultManager splitResultManager = (SplitResultManager) aLambdaS7S1300100_29.l3;
            String str = ((C1375770lnQ) aLambdaS7S1300100_29.l2).LIZIZ;
            ArrayList<InterfaceC1375780lnR> arrayList = splitResultManager.LIZIZ().get(str);
            if (arrayList != null) {
                Iterator<InterfaceC1375780lnR> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().LJLLI(str);
                }
            }
            splitResultManager.LIZIZ().remove(str);
        } else if (th instanceof AigcException) {
            AigcException aigcException = (AigcException) th;
            int errorCode = aigcException.getErrorCode();
            if (aigcException.getErrorCode() != -10001 && aigcException.getErrorCode() != -10002) {
                if (aigcException.getErrorCode() == -10003) {
                    SplitResultManager splitResultManager2 = (SplitResultManager) aLambdaS7S1300100_29.l3;
                    String str2 = ((C1375770lnQ) aLambdaS7S1300100_29.l2).LIZIZ;
                    int errorCode2 = aigcException.getErrorCode();
                    String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1186a8);
                    Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                    splitResultManager2.LIZJ(errorCode2, str2, strLJFF);
                } else {
                    SplitResultManager splitResultManager3 = (SplitResultManager) aLambdaS7S1300100_29.l3;
                    String str3 = ((C1375770lnQ) aLambdaS7S1300100_29.l2).LIZIZ;
                    String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f1186a5);
                    Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
                    splitResultManager3.LIZJ(-1, str3, strLJFF2);
                }
            } else {
                SplitResultManager splitResultManager4 = (SplitResultManager) aLambdaS7S1300100_29.l3;
                String str4 = ((C1375770lnQ) aLambdaS7S1300100_29.l2).LIZIZ;
                int errorCode3 = aigcException.getErrorCode();
                String strLJFF3 = C817760Vvn.LJFF(R.string.__res_0x7f1186a9);
                Intrinsics.checkNotNullExpressionValue(strLJFF3, "getString(...)");
                splitResultManager4.LIZJ(errorCode3, str4, strLJFF3);
            }
            i = errorCode;
        } else {
            SplitResultManager splitResultManager5 = (SplitResultManager) aLambdaS7S1300100_29.l3;
            String str5 = ((C1375770lnQ) aLambdaS7S1300100_29.l2).LIZIZ;
            String strLJFF4 = C817760Vvn.LJFF(R.string.__res_0x7f1186a5);
            Intrinsics.checkNotNullExpressionValue(strLJFF4, "getString(...)");
            splitResultManager5.LIZJ(-1, str5, strLJFF4);
        }
        String message = th.getMessage();
        if (message == null) {
            message = "unknown";
        }
        HashMap extra = C1375890lnc.LIZ((HashMap) aLambdaS7S1300100_29.l1);
        AigcEcgMonitor.LIZ("tool_performance_erase_split_result", aLambdaS7S1300100_29.s0, jCurrentTimeMillis, Integer.valueOf(i), message, false, extra);
        C1375770lnQ c1375770lnQ = (C1375770lnQ) aLambdaS7S1300100_29.l2;
        String creationId = c1375770lnQ.LIZ;
        boolean z = c1375770lnQ.LIZLLL;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        EraseMobUtils.LJIIL(creationId, "failed", jCurrentTimeMillis, z, extra, i, message);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS7S1300100_29) (LINE:100859907) kotlin.jvm.internal.ALambdaS7S1300100_29.j4 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS7S1300100_29) (LINE:100859909) kotlin.jvm.internal.ALambdaS7S1300100_29.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS7S1300100_29, kotlin.jvm.internal.Lambda] */
    public ALambdaS7S1300100_29(long j, long j2, HashMap<String, Object> map, UploadSourceManager uploadSourceManager, C1375760lnP c1375760lnP, String str) {
        long j3;
        Object obj;
        lambda.$t = str;
        lambda.j4 = j3;
        lambda.l1 = obj;
        lambda.l3 = map;
        lambda.l2 = uploadSourceManager;
        lambda.s0 = c1375760lnP;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS7S1300100_29) (LINE:100925443) kotlin.jvm.internal.ALambdaS7S1300100_29.j4 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS7S1300100_29) (LINE:100925445) kotlin.jvm.internal.ALambdaS7S1300100_29.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS7S1300100_29, kotlin.jvm.internal.Lambda] */
    public ALambdaS7S1300100_29(long j, long j2, HashMap<String, Object> map, SplitResultManager splitResultManager, C1375770lnQ c1375770lnQ, String str) {
        long j3;
        Object obj;
        lambda.$t = str;
        lambda.j4 = j3;
        lambda.l1 = obj;
        lambda.l3 = map;
        lambda.l2 = splitResultManager;
        lambda.s0 = c1375770lnQ;
        ?? lambda = new Lambda(1);
    }
}
