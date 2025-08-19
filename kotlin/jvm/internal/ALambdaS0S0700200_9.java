package kotlin.jvm.internal;

import X.C0GHA;
import X.C0GJ4;
import X.C0GQE;
import X.C0GYJ;
import X.C0L4K;
import X.C425050Geq;
import X.C425060Ger;
import X.C425170Gf2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.pixelplastic.aigc.AigcRetryState;
import com.ss.android.ugc.aweme.pixelplastic.aigc.AigcTemplateCacheManager;
import com.ss.android.ugc.aweme.pixelplastic.aigc.AigcVideoTemplateBusinessKt;
import com.ss.android.ugc.aweme.pixelplastic.aigc.extension.AigcTemplateCommonExtensionKt;
import com.ss.android.ugc.aweme.pixelplastic.aigc.extension.AigcTemplateDownloadExtensionKt;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.template.TemplateMob;
import com.ss.ugc.aweme.pixelplastic.AigcSlotParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public class ALambdaS0S0700200_9 extends Lambda implements Function1 {
    public final int $t;
    public long j7;
    public long j8;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0700200_9 aLambdaS0S0700200_9, Object obj) {
        Object next;
        AigcProcessResponse response = (AigcProcessResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        AigcVideoTemplateBusinessKt.LIZLLL((C0GYJ) aLambdaS0S0700200_9.l6).put("server_duration", Long.valueOf(System.currentTimeMillis() - aLambdaS0S0700200_9.j7));
        ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aigcProcess request complete ");
        sb.append(response);
        ToolsLogUtil.i(aigcCore, StringBuilderCache.release(sb));
        Unit unit = null;
        TemplateMob.LJIIIIZZ(0, null);
        String str = "";
        if (((C0GYJ) aLambdaS0S0700200_9.l6).LIZ()) {
            AigcTemplateCacheManager.LIZIZ = true;
            Function2 function2 = (Function2) aLambdaS0S0700200_9.l2;
            if (function2 != null) {
                String strLJFF = ((C0GYJ) aLambdaS0S0700200_9.l6).LIZJ().LJFF();
                String taskIdImpl = response.getTaskIdImpl();
                if (taskIdImpl != null) {
                    str = taskIdImpl;
                }
                function2.invoke(response, new C0GQE(strLJFF, "", "", "", str, (C0GYJ) aLambdaS0S0700200_9.l6, (List) aLambdaS0S0700200_9.l0));
            }
        } else {
            List<C0GJ4> listLIZJ = AigcTemplateCommonExtensionKt.LIZJ(response, (List) aLambdaS0S0700200_9.l0);
            ArrayList arrayList = (ArrayList) listLIZJ;
            if (arrayList.size() < ((Ref.IntRef) aLambdaS0S0700200_9.l5).element) {
                TemplateMob.LJIIIIZZ(1, "parseAigcResult.size do not equal input size");
                C0GYJ c0gyj = (C0GYJ) aLambdaS0S0700200_9.l6;
                long j = aLambdaS0S0700200_9.j8;
                Function1 function1 = (Function1) aLambdaS0S0700200_9.l3;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("parseAigcResult.size do not equal input size, aigcRequestResourceList:");
                sb2.append(((List) aLambdaS0S0700200_9.l0).size());
                sb2.append(" result:");
                sb2.append(arrayList.size());
                String strRelease = StringBuilderCache.release(sb2);
                String statusMsgImpl = response.getStatusMsgImpl();
                if (statusMsgImpl != null) {
                    str = statusMsgImpl;
                }
                AigcVideoTemplateBusinessKt.LIZ(c0gyj, j, function1, strRelease, str, AigcRetryState.CAN_RETRY_AIGC_REQUEST.getValue());
            } else {
                if (!TemplateMob.LJ) {
                    try {
                        List list = (List) ((LinkedHashMap) TemplateMob.LIZ).get(TemplateMob.LIZIZ);
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (Intrinsics.areEqual(((C425170Gf2) next).LIZ, "generate_video")) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            C425170Gf2 c425170Gf2 = (C425170Gf2) next;
                            if (c425170Gf2 != null) {
                                C0L4K c0l4k = new C0L4K(null, null, 2047);
                                c0l4k.LIZ = "aigc_download";
                                c0l4k.LJ = -1;
                                c0l4k.LIZ(TemplateMob.LIZIZ);
                                c0l4k.LIZJ = System.currentTimeMillis();
                                c425170Gf2.LJI.put("aigc_download", c0l4k);
                                unit = Unit.INSTANCE;
                            }
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.TemplateMob", "mobStartDownloadAIResult", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                C0GYJ c0gyj2 = (C0GYJ) aLambdaS0S0700200_9.l6;
                AigcTemplateDownloadExtensionKt.LIZ(c0gyj2, listLIZJ, (C0GHA) aLambdaS0S0700200_9.l1, AigcVideoTemplateBusinessKt.LIZLLL(c0gyj2), null, new ALambdaS26S0200100_9((Function0) aLambdaS0S0700200_9.l4, (Function0<Unit>) aLambdaS0S0700200_9.l6, (C0GYJ) aLambdaS0S0700200_9.j8, 1L), new ALambdaS26S0200100_9((C0GYJ) aLambdaS0S0700200_9.l6, (C0GYJ) aLambdaS0S0700200_9.j8, (long) aLambdaS0S0700200_9.l3, (Function1<? super C425060Ger, Unit>) 2));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0733  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS0S0700200_9 r40, java.lang.Object r41) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1864
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S0700200_9.invoke$1(kotlin.jvm.internal.ALambdaS0S0700200_9, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0011: IPUT (r12 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S0700200_9) (LINE:167968785) kotlin.jvm.internal.ALambdaS0S0700200_9.l3 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS0S0700200_9) (LINE:167968771) kotlin.jvm.internal.ALambdaS0S0700200_9.j7 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S0700200_9) (LINE:167968773) kotlin.jvm.internal.ALambdaS0S0700200_9.l6 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS0S0700200_9, kotlin.jvm.internal.Lambda] */
    public ALambdaS0S0700200_9(long j, long j2, C0GYJ c0gyj, Function2<? super AigcProcessResponse, ? super C0GQE, Unit> function2, List<C425050Geq> list, Ref.IntRef intRef, C0GHA c0gha, long j3, Function1<? super C425060Ger, Unit> function1, Function0<Unit> function0) {
        long j4;
        Object obj;
        Object obj2;
        lambda.$t = function0;
        lambda.j7 = j4;
        lambda.l6 = obj;
        lambda.l2 = c0gyj;
        lambda.l0 = function2;
        lambda.l5 = list;
        lambda.l1 = intRef;
        lambda.j8 = c0gha;
        lambda.l3 = obj2;
        lambda.l4 = function1;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x000f: IPUT (r11 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S0700200_9) (LINE:168034319) kotlin.jvm.internal.ALambdaS0S0700200_9.l2 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS0S0700200_9) (LINE:168034307) kotlin.jvm.internal.ALambdaS0S0700200_9.j8 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S0700200_9) (LINE:168034309) kotlin.jvm.internal.ALambdaS0S0700200_9.l6 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS0S0700200_9, kotlin.jvm.internal.Lambda] */
    public ALambdaS0S0700200_9(long j, long j2, Ref.IntRef intRef, List<AigcSlotParams> list, C0GYJ c0gyj, C0GHA c0gha, long j3, Function1<? super C425060Ger, Unit> function1, Function2<? super AigcProcessResponse, ? super C0GQE, Unit> function2, Function0<Unit> function0) {
        long j4;
        Object obj;
        Object obj2;
        lambda.$t = function0;
        lambda.j8 = j4;
        lambda.l6 = obj;
        lambda.l5 = intRef;
        lambda.l4 = list;
        lambda.l0 = c0gyj;
        lambda.j7 = c0gha;
        lambda.l2 = obj2;
        lambda.l1 = function1;
        lambda.l3 = function2;
        ?? lambda = new Lambda(1);
    }
}
