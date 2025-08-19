package kotlin.jvm.internal;

import X.C477710Iha;
import X.C477850Iho;
import X.C477860Ihp;
import X.InterfaceC475130IdQ;
import com.bytedance.bdp.app.miniapp.business.regulus.RegulusManager;
import com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.security.UnisusSecurityMaskResult;
import com.bytedance.unisus.uniservice.security.UnisusSecuritySearchResult;
import com.tt.miniapp.jsworker.JsWorker;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public class ALambdaS40S0300100_11 extends Lambda implements Function2 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS40S0300100_11 aLambdaS40S0300100_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        File file = (File) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (file == null) {
            return Chain.Companion.simple(null);
        }
        return ((JsWorker) aLambdaS40S0300100_11.l2).injectRegulusJs(FilesKt__FileReadWriteKt.readBytes(file)).map(new ALambdaS75S0200100_11((RegulusManager.Timing) aLambdaS40S0300100_11.l1, (C477710Iha) aLambdaS40S0300100_11.l0, aLambdaS40S0300100_11.j3, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS40S0300100_11 aLambdaS40S0300100_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            ArrayList arrayList = new ArrayList();
            List<String> list = (List) aLambdaS40S0300100_11.l1;
            SensitiveServiceImpl sensitiveServiceImpl = (SensitiveServiceImpl) aLambdaS40S0300100_11.l2;
            for (String str : list) {
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    ArrayList<UnisusSecuritySearchResult> arrayListDetectSensitiveWords = sensitiveServiceImpl.LJIIIIZZ().detectSensitiveWords(str);
                    if (true ^ arrayListDetectSensitiveWords.isEmpty()) {
                        arrayList.addAll(arrayListDetectSensitiveWords);
                    }
                }
            }
            ((InterfaceC475130IdQ) aLambdaS40S0300100_11.l0).LIZ(new C477860Ihp(arrayList, System.currentTimeMillis() - aLambdaS40S0300100_11.j3), null, true);
            ((SensitiveServiceImpl) aLambdaS40S0300100_11.l2).j = true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.sec.sen6.SensitiveServiceImpl$detectSensitiveWords$3", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            InterfaceC475130IdQ interfaceC475130IdQ = (InterfaceC475130IdQ) aLambdaS40S0300100_11.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fail: ");
            sb.append(e.getMessage());
            interfaceC475130IdQ.LIZ(null, StringBuilderCache.release(sb), false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS40S0300100_11 aLambdaS40S0300100_11, Object obj, Object obj2) {
        String maskedText;
        long matchedCount;
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            List<String> list = (List) aLambdaS40S0300100_11.l1;
            SensitiveServiceImpl sensitiveServiceImpl = (SensitiveServiceImpl) aLambdaS40S0300100_11.l2;
            for (String str : list) {
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    UnisusSecurityMaskResult unisusSecurityMaskResultDetectAndMaskSensitiveWords = sensitiveServiceImpl.LJIIIIZZ().detectAndMaskSensitiveWords(str);
                    if (unisusSecurityMaskResultDetectAndMaskSensitiveWords != null) {
                        maskedText = unisusSecurityMaskResultDetectAndMaskSensitiveWords.getMaskedText();
                    } else {
                        maskedText = null;
                    }
                    arrayList.add(maskedText);
                    if (unisusSecurityMaskResultDetectAndMaskSensitiveWords == null) {
                        matchedCount = 0;
                    } else {
                        matchedCount = unisusSecurityMaskResultDetectAndMaskSensitiveWords.getMatchedCount();
                    }
                    arrayList2.add(Long.valueOf(matchedCount));
                }
            }
            ((InterfaceC475130IdQ) aLambdaS40S0300100_11.l0).LIZ(new C477850Iho(arrayList, arrayList2, System.currentTimeMillis() - aLambdaS40S0300100_11.j3), null, true);
            ((SensitiveServiceImpl) aLambdaS40S0300100_11.l2).j = true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.sec.sen6.SensitiveServiceImpl$maskSensitiveWords$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            InterfaceC475130IdQ interfaceC475130IdQ = (InterfaceC475130IdQ) aLambdaS40S0300100_11.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fail: ");
            sb.append(e.getMessage());
            interfaceC475130IdQ.LIZ(null, StringBuilderCache.release(sb), false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS40S0300100_11) (LINE:84017161) kotlin.jvm.internal.ALambdaS40S0300100_11.l2 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS40S0300100_11(List list, List<String> list2, InterfaceC475130IdQ<C477860Ihp> interfaceC475130IdQ, long j, SensitiveServiceImpl sensitiveServiceImpl) {
        Object obj;
        super(2);
        this.$t = sensitiveServiceImpl;
        this.l1 = list;
        this.l0 = list2;
        this.j3 = interfaceC475130IdQ;
        this.l2 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0300100_11(JsWorker jsWorker, RegulusManager.Timing timing, C477710Iha c477710Iha, long j, int i) {
        super(2);
        this.$t = i;
        this.l2 = jsWorker;
        this.l1 = timing;
        this.l0 = c477710Iha;
        this.j3 = j;
    }
}
