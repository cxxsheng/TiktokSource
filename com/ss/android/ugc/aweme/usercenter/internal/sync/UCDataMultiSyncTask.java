package com.ss.android.ugc.aweme.usercenter.internal.sync;

import X.C378670EmE;
import X.C379190En4;
import X.C379200En5;
import X.C379320EnH;
import X.C379650Eno;
import X.InterfaceC379550Ene;
import X.InterfaceC379560Enf;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.usercenter.internal.logic.TableUnifyStateManager;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.model.RequestSource;
import com.ss.android.ugc.aweme.utils.RelationLog;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class UCDataMultiSyncTask {
    public final RequestSource LIZ;
    public Function1<? super Boolean, Unit> LIZIZ;
    public final String LIZJ;
    public final List<C379320EnH> LIZLLL;

    /* JADX WARN: Can't wrap try/catch for region: R(12:27|(2:308|28)|306|29|304|30|39|(2:41|(2:43|44)(21:45|(1:47)(1:92)|48|(4:50|(1:52)(1:91)|(1:54)|(1:56))|57|(1:59)|60|(1:62)(1:90)|63|(3:65|(4:68|(5:317|70|(1:72)|73|331)(3:316|74|(1:326)(3:318|76|(3:320|86|(3:324|88|328)(3:323|89|327))(3:322|80|(1:329)(5:321|82|(1:84)|85|330))))|325|66)|315)|93|(4:96|(3:338|98|(3:336|100|(3:334|102|348)(1:347))(3:333|103|(1:345)(5:337|105|(1:107)|108|346)))(3:332|109|(1:343)(5:340|113|(1:117)|118|344))|341|94)|335|119|302|120|233|(8:235|(4:238|(1:356)(3:350|(1:241)(1:254)|(1:358)(15:352|245|(4:248|(3:362|250|367)(3:361|251|(3:363|253|366)(1:365))|364|246)|360|255|(5:258|(1:260)(1:263)|(3:369|262|372)(1:371)|370|256)|368|181|(1:183)|(1:185)(1:265)|(1:353)(11:209|(4:212|(3:374|214|377)(1:376)|375|210)|373|215|(4:218|(3:379|220|382)(1:381)|380|216)|378|221|(1:223)|(1:225)(1:229)|226|(1:354)(2:230|359))|188|189|(2:190|(2:192|(4:384|(1:198)(1:208)|(1:392)(9:387|202|(4:205|(3:395|207|398)(1:397)|396|203)|394|266|(4:269|(3:400|271|403)(1:402)|401|267)|399|121|(2:388|123)(2:180|393))|389)(2:390|389))(2:385|272))|(1:273)(6:126|(1:179)(2:128|(1:130)(1:178))|(2:135|(4:137|(1:139)(1:177)|(1:141)|(1:143)))|144|145|(1:147)(1:176))))|355|236)|349|264|189|(3:190|(0)(0)|389)|(0)|273)|274|145|(0)(0)))|148|(6:150|(7:152|(1:154)(1:174)|(1:173)(1:158)|(1:160)|161|(1:163)(1:172)|164)|175|161|(0)(0)|164)|165|(2:169|(1:171))) */
    /* JADX WARN: Can't wrap try/catch for region: R(21:45|(1:47)(1:92)|48|(4:50|(1:52)(1:91)|(1:54)|(1:56))|57|(1:59)|60|(1:62)(1:90)|63|(3:65|(4:68|(5:317|70|(1:72)|73|331)(3:316|74|(1:326)(3:318|76|(3:320|86|(3:324|88|328)(3:323|89|327))(3:322|80|(1:329)(5:321|82|(1:84)|85|330))))|325|66)|315)|93|(4:96|(3:338|98|(3:336|100|(3:334|102|348)(1:347))(3:333|103|(1:345)(5:337|105|(1:107)|108|346)))(3:332|109|(1:343)(5:340|113|(1:117)|118|344))|341|94)|335|119|302|120|233|(8:235|(4:238|(1:356)(3:350|(1:241)(1:254)|(1:358)(15:352|245|(4:248|(3:362|250|367)(3:361|251|(3:363|253|366)(1:365))|364|246)|360|255|(5:258|(1:260)(1:263)|(3:369|262|372)(1:371)|370|256)|368|181|(1:183)|(1:185)(1:265)|(1:353)(11:209|(4:212|(3:374|214|377)(1:376)|375|210)|373|215|(4:218|(3:379|220|382)(1:381)|380|216)|378|221|(1:223)|(1:225)(1:229)|226|(1:354)(2:230|359))|188|189|(2:190|(2:192|(4:384|(1:198)(1:208)|(1:392)(9:387|202|(4:205|(3:395|207|398)(1:397)|396|203)|394|266|(4:269|(3:400|271|403)(1:402)|401|267)|399|121|(2:388|123)(2:180|393))|389)(2:390|389))(2:385|272))|(1:273)(6:126|(1:179)(2:128|(1:130)(1:178))|(2:135|(4:137|(1:139)(1:177)|(1:141)|(1:143)))|144|145|(1:147)(1:176))))|355|236)|349|264|189|(3:190|(0)(0)|389)|(0)|273)|274|145|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(28:16|(2:19|17)|314|20|312|21|310|22|(2:24|277)|306|29|304|30|39|(0)|148|(0)|165|(3:167|169|(0))|12|(1:14)|278|(0)|294|(1:295)|411|298|299) */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x05c8, code lost:
    
        r0.LJFF("delete error, break loop");
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x06e1, code lost:
    
        r0.LJFF("update error, break loop");
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x06f0, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x06f1, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r10, "c.s.a.u.aw.use.in.sy.ucd", "dopagwr", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r5 = kotlin.ResultKt.createFailure(r10);
        kotlin.Result.m1866constructorimpl(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x013b, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x01b0, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x01b2, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x01b6, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:175:0x054d, B:152:0x04c7], limit reached: 407 */
    /* JADX WARN: Path cross not found for [B:235:0x0709, B:274:0x0806], limit reached: 407 */
    /* JADX WARN: Removed duplicated region for block: B:147:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0546 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0867  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x087c  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x08fc A[LOOP:14: B:295:0x08f6->B:297:0x08fc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:385:0x07fe A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01cf  */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r0v40, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v19, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v35, types: [com.bytedance.keva.Keva] */
    /* JADX WARN: Type inference failed for: r7v43, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v6, types: [T, java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:166:0x050e -> B:12:0x0085). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:168:0x0514 -> B:12:0x0085). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:170:0x0544 -> B:12:0x0085). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(kotlin.coroutines.Continuation<? super kotlin.Unit> r47) {
        /*
            Method dump skipped, instructions count: 2335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.usercenter.internal.sync.UCDataMultiSyncTask.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public UCDataMultiSyncTask(RequestSource requestSource) {
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        this.LIZ = requestSource;
        this.LIZJ = String.valueOf(hashCode());
        this.LIZLLL = new ArrayList();
    }

    public static boolean LIZLLL(Map map) {
        if (!map.isEmpty()) {
            Collection collectionValues = ((LinkedHashMap) map).values();
            if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
                return false;
            }
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                if (!((List) it.next()).isEmpty()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final void LJFF(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append(',');
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(str);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("multi_sync, ");
        sb2.append(msg);
        RelationLog.i("user_center_log", StringBuilderCache.release(sb2));
    }

    public static boolean LIZIZ(int i, Function0 function0) {
        boolean zBooleanValue;
        int i2 = 0;
        if (i < 0) {
            return false;
        }
        while (true) {
            zBooleanValue = ((Boolean) function0.invoke()).booleanValue();
            if (zBooleanValue || i2 == i) {
                break;
            }
            i2++;
        }
        return zBooleanValue;
    }

    public final void LJI(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finish, ret=");
        sb.append(z);
        sb.append(", ");
        sb.append(str);
        LJFF(StringBuilderCache.release(sb));
        Function1<? super Boolean, Unit> function1 = this.LIZIZ;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
    }

    public static void LJ(UCTable uCTable, InterfaceC379550Ene interfaceC379550Ene, boolean z) {
        if (uCTable.getConfig().LIZ) {
            InterfaceC379560Enf interfaceC379560EnfLJFF = interfaceC379550Ene.LJFF();
            if (!interfaceC379560EnfLJFF.isLoaded() || (interfaceC379560EnfLJFF.LIZLLL().isEmpty() && z)) {
                interfaceC379550Ene.LIZ("sync_multi");
            }
        }
    }

    public static void LIZ(UCTable table, InterfaceC379550Ene interfaceC379550Ene, List list, List list2) {
        C378670EmE.LJIIJ(table, true);
        LJ(table, interfaceC379550Ene, !list2.isEmpty());
        try {
            C379200En5 c379200En5LIZIZ = new C379190En4(table).LIZIZ(list, list2);
            if ((!c379200En5LIZIZ.LIZJ.isEmpty()) || (!c379200En5LIZIZ.LIZIZ.isEmpty())) {
                PublishSubject<C379650Eno> publishSubject = TableUnifyStateManager.LIZ;
                Intrinsics.checkNotNullParameter(table, "table");
                TableUnifyStateManager.LIZIZ.onNext(TuplesKt.to(table, c379200En5LIZIZ));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use.in.sy.ucd", "afwr", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
