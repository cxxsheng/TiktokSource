package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.copilot;

import X.AbstractC1209070hSY;
import X.C0ZHD;
import X.C1146850fqC;
import X.C1200500hEj;
import X.C1204030hKQ;
import X.C1205890hNQ;
import X.C1207600hQB;
import X.C1207610hQC;
import X.C1207620hQD;
import X.C1208130hR2;
import X.C1208440hRX;
import X.C1209030hSU;
import X.C1209050hSW;
import X.C1209060hSX;
import X.C1209130hSe;
import X.C1209140hSf;
import X.C1209150hSg;
import X.C1209370hT2;
import X.C963880b55;
import X.InterfaceC1205450hMi;
import X.InterfaceC1208490hRc;
import X.InterfaceC1209200hSl;
import X.InterfaceC1209270hSs;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.MetaBox;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import com.ss.android.ugc.aweme.search.module.copilot.AiCopilotMode;
import com.ss.android.ugc.aweme.search.module.copilot.AiCopilotState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS236S1100000_26;
import kotlin.jvm.internal.ALambdaS55S1300000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchAiCopilotStateProvider implements InterfaceC1208490hRc<C1208440hRX> {
    public final Context LIZ;
    public final AiContainerScene LIZIZ;
    public final InterfaceC1205450hMi LIZJ;
    public final C0ZHD LIZLLL;
    public final AiCopilotMode LJ;
    public final Function1<String, String> LJFF;
    public final Function1<String, C1204030hKQ> LJI;
    public final Map<String, List<InterfaceC1209270hSs>> LJII;
    public final Map<String, InterfaceC1209200hSl> LJIIIIZZ;
    public final Lazy LJIIIZ;

    @Override // X.InterfaceC1208490hRc
    public final AiCopilotMode LIZJ() {
        return this.LJ;
    }

    @Override // X.InterfaceC1208490hRc
    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    public final C1208440hRX LIZIZ(String str) {
        InterfaceC1209200hSl interfaceC1209200hSl = (InterfaceC1209200hSl) ((LinkedHashMap) this.LJIIIIZZ).get(str);
        if (interfaceC1209200hSl != null) {
            return interfaceC1209200hSl.LIZJ();
        }
        return null;
    }

    @Override // X.InterfaceC1208490hRc
    public final void LIZLLL(String str, InterfaceC1209270hSs listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiCopilotStateProvider: removeStateChangeListener searchId=");
        sb.append(str);
        C1200500hEj.LJII("AiCopilotState", StringBuilderCache.release(sb));
        List list = (List) ((LinkedHashMap) this.LJII).get(str);
        if (list != null) {
            list.remove(listener);
        }
    }

    public final void LJIIIIZZ(C1209030hSU c1209030hSU, String str) {
        List<InterfaceC1209270hSs> list = (List) ((LinkedHashMap) this.LJII).get(str);
        if (list != null) {
            for (InterfaceC1209270hSs interfaceC1209270hSs : list) {
                if (interfaceC1209270hSs != null) {
                    interfaceC1209270hSs.o(c1209030hSU);
                }
            }
        }
    }

    public final void LJIIJ(String str, C1208440hRX c1208440hRX) {
        boolean z;
        C0ZHD c0zhd = this.LIZLLL;
        boolean z2 = true;
        if (c0zhd != null) {
            z = c0zhd.LIZIZ;
        } else {
            z = true;
        }
        c1208440hRX.LJ = z;
        if (c0zhd != null) {
            z2 = c0zhd.LIZJ;
        }
        c1208440hRX.LJFF = z2;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LJIIIIZZ;
        Object objLJFF = linkedHashMap.get(str);
        if (objLJFF == null) {
            objLJFF = LJFF(str, this.LIZIZ, c1208440hRX, new ALambdaS236S1100000_26(this, str, 1));
            linkedHashMap.put(str, objLJFF);
        }
        ((InterfaceC1209200hSl) objLJFF).LIZIZ(str, c1208440hRX);
    }

    public final Map<String, Object> LJII(C1209130hSe c1209130hSe, String str) {
        JSONObject jSONObject;
        ArrayList arrayList;
        List<C1209370hT2> list;
        boolean zAreEqual;
        C1209030hSU c1209030hSULIZ;
        InterfaceC1209200hSl interfaceC1209200hSl = (InterfaceC1209200hSl) ((LinkedHashMap) this.LJIIIIZZ).get(str);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (interfaceC1209200hSl != null && (c1209030hSULIZ = interfaceC1209200hSl.LIZ()) != null) {
            jSONObject = c1209030hSULIZ.LIZLLL;
        } else {
            jSONObject = null;
        }
        try {
            Pair[] pairArr = new Pair[3];
            if (c1209130hSe != null && (list = c1209130hSe.LIZIZ) != null) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    C1209370hT2 c1209370hT2 = (C1209370hT2) obj;
                    if (c1209370hT2 != null) {
                        zAreEqual = Intrinsics.areEqual(c1209370hT2.LJFF(), Boolean.FALSE);
                    } else {
                        zAreEqual = false;
                    }
                    if (zAreEqual) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            pairArr[0] = TuplesKt.to("generation_refs", arrayList);
            pairArr[1] = TuplesKt.to("is_new_frame", Boolean.TRUE);
            if (jSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
            Gson gson = C1146850fqC.LIZ;
            pairArr[2] = TuplesKt.to("log_data", C1207600hQB.LIZ(C1146850fqC.LIZ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, Map.class));
            return MapsKt__MapsKt.mutableMapOf(pairArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.mod.copilot.SearchAiCopilotStateProvider", "getUserDomainData", "java/lang/Exception", ProfileManager.VERSION);
            return new LinkedHashMap();
        }
    }

    @Override // X.InterfaceC1208490hRc
    public final void LIZ(String str, InterfaceC1209270hSs listener, boolean z) {
        InterfaceC1209200hSl interfaceC1209200hSl;
        C1209030hSU c1209030hSULIZ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiCopilotStateProvider: addStateChangeListener searchId=");
        sb.append(str);
        C1200500hEj.LJII("AiCopilotState", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LJII;
        Object arrayList = linkedHashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(str, arrayList);
        }
        ((List) arrayList).add(listener);
        if (z && (interfaceC1209200hSl = (InterfaceC1209200hSl) ((LinkedHashMap) this.LJIIIIZZ).get(str)) != null && (c1209030hSULIZ = interfaceC1209200hSl.LIZ()) != null) {
            listener.o(c1209030hSULIZ);
        }
    }

    @Override // X.InterfaceC1208490hRc
    public final C1209030hSU LJ(C1208440hRX c1208440hRX, String str, boolean z) {
        boolean z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiCopilotStateProvider: syncBindCopilotModel searchId=");
        sb.append(str);
        C1200500hEj.LJII("AiCopilotState", StringBuilderCache.release(sb));
        C0ZHD c0zhd = this.LIZLLL;
        boolean z3 = true;
        if (c0zhd != null) {
            z2 = c0zhd.LIZIZ;
        } else {
            z2 = true;
        }
        c1208440hRX.LJ = z2;
        if (c0zhd != null) {
            z3 = c0zhd.LIZJ;
        }
        c1208440hRX.LJFF = z3;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LJIIIIZZ;
        Object objLJFF = linkedHashMap.get(str);
        if (objLJFF == null) {
            objLJFF = LJFF(str, this.LIZIZ, c1208440hRX, new ALambdaS236S1100000_26(this, str, 0));
            linkedHashMap.put(str, objLJFF);
        }
        InterfaceC1209200hSl interfaceC1209200hSl = (InterfaceC1209200hSl) objLJFF;
        interfaceC1209200hSl.LIZIZ(str, c1208440hRX);
        C1209030hSU c1209030hSULIZ = interfaceC1209200hSl.LIZ();
        C1208440hRX c1208440hRXLIZJ = null;
        if (c1209030hSULIZ == null) {
            return null;
        }
        if (z) {
            InterfaceC1209200hSl interfaceC1209200hSl2 = (InterfaceC1209200hSl) ((LinkedHashMap) this.LJIIIIZZ).get(str);
            if (interfaceC1209200hSl2 != null) {
                c1208440hRXLIZJ = interfaceC1209200hSl2.LIZJ();
            }
            LJIIIZ(str, c1209030hSULIZ, c1208440hRXLIZJ);
        }
        return c1209030hSULIZ;
    }

    public final void LJIIIZ(String str, C1209030hSU c1209030hSU, C1208440hRX c1208440hRX) {
        C1209130hSe c1209130hSe;
        List<C1209370hT2> list;
        String strInvoke = null;
        if (c1208440hRX != null && (c1209130hSe = c1208440hRX.LIZLLL) != null && (list = c1209130hSe.LIZIZ) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                C1209370hT2 c1209370hT2 = (C1209370hT2) obj;
                if (c1209370hT2 != null && Intrinsics.areEqual(c1209370hT2.LJFF(), Boolean.FALSE)) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty() && c1209030hSU != null) {
                c1209030hSU.LJ = new ALambdaS55S1300000_26(this, str, c1208440hRX, c1209030hSU, 3);
            }
        }
        List<InterfaceC1209270hSs> list2 = (List) ((LinkedHashMap) this.LJII).get(str);
        if (list2 != null) {
            for (InterfaceC1209270hSs interfaceC1209270hSs : list2) {
                if (interfaceC1209270hSs != null) {
                    interfaceC1209270hSs.o(c1209030hSU);
                }
            }
        }
        if (str != null) {
            Map<String, List<InterfaceC1209270hSs>> map = this.LJII;
            Function1<String, String> function1 = this.LJFF;
            if (function1 != null) {
                strInvoke = function1.invoke(str);
            }
            List<InterfaceC1209270hSs> list3 = (List) ((LinkedHashMap) map).get(strInvoke);
            if (list3 != null) {
                for (InterfaceC1209270hSs interfaceC1209270hSs2 : list3) {
                    if (interfaceC1209270hSs2 != null) {
                        interfaceC1209270hSs2.o(c1209030hSU);
                    }
                }
            }
        }
    }

    public final AbstractC1209070hSY LJFF(String str, AiContainerScene aiContainerScene, C1208440hRX c1208440hRX, final Function2 function2) {
        boolean zAreEqual;
        boolean z;
        boolean z2;
        String strLJIIIZ;
        Function1<String, C1204030hKQ> function1;
        C1209140hSf c1209140hSfLIZ;
        C1208130hR2 c1208130hR2LIZ;
        C963880b55 c963880b55LIZLLL;
        C1207620hQD c1207620hQDLIZ;
        C1207610hQC c1207610hQCLJFF;
        C963880b55 c963880b55LIZLLL2;
        C1207620hQD c1207620hQDLIZ2;
        C1207610hQC c1207610hQCLJFF2;
        C1208130hR2 c1208130hR2LIZ2 = c1208440hRX.LIZ();
        if (c1208130hR2LIZ2 != null && (c963880b55LIZLLL2 = c1208130hR2LIZ2.LIZLLL()) != null && (c1207620hQDLIZ2 = c963880b55LIZLLL2.LIZ()) != null && (c1207610hQCLJFF2 = c1207620hQDLIZ2.LJFF()) != null) {
            zAreEqual = Intrinsics.areEqual(c1207610hQCLJFF2.LIZ(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual || ((c1208130hR2LIZ = c1208440hRX.LIZ()) != null && (c963880b55LIZLLL = c1208130hR2LIZ.LIZLLL()) != null && (c1207620hQDLIZ = c963880b55LIZLLL.LIZ()) != null && (c1207610hQCLJFF = c1207620hQDLIZ.LJFF()) != null && Intrinsics.areEqual(c1207610hQCLJFF.LIZJ(), Boolean.TRUE))) {
            z = true;
        } else {
            z = false;
        }
        c1208440hRX.LIZIZ = z;
        List<C1205890hNQ> listLIZIZ = c1208440hRX.LIZIZ();
        final C1204030hKQ c1204030hKQInvoke = null;
        if (listLIZIZ == null || ((listLIZIZ instanceof Collection) && listLIZIZ.isEmpty())) {
            z2 = false;
        } else {
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                C1209150hSg c1209150hSgLIZ = ((C1205890hNQ) it.next()).LIZ();
                if (c1209150hSgLIZ != null && (c1209140hSfLIZ = c1209150hSgLIZ.LIZ()) != null && c1209140hSfLIZ.LIZ() != null) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        }
        if (z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AiCopilotStateProvider: use staticTextCopilotHolder searchId=");
            sb.append(str);
            C1200500hEj.LJII("AiCopilotState", StringBuilderCache.release(sb));
            return new AbstractC1209070hSY(function2) { // from class: X.0hSa
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(function2);
                    Intrinsics.checkNotNullParameter(function2, "copilotListener");
                }

                @Override // X.InterfaceC1209200hSl
                public final void LIZIZ(String str2, C1208440hRX c1208440hRX2) {
                    Object next;
                    C1209150hSg c1209150hSgLIZ2;
                    C1209140hSf c1209140hSfLIZ2;
                    String strLIZ;
                    C1209140hSf c1209140hSfLIZ3;
                    this.LIZIZ = str2;
                    this.LIZJ = c1208440hRX2;
                    List<C1205890hNQ> listLIZIZ2 = c1208440hRX2.LIZIZ();
                    if (listLIZIZ2 != null) {
                        Iterator<T> it2 = listLIZIZ2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                C1209150hSg c1209150hSgLIZ3 = ((C1205890hNQ) next).LIZ();
                                if (c1209150hSgLIZ3 != null && (c1209140hSfLIZ3 = c1209150hSgLIZ3.LIZ()) != null && c1209140hSfLIZ3.LIZ() != null) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C1205890hNQ c1205890hNQ = (C1205890hNQ) next;
                        if (c1205890hNQ != null && (c1209150hSgLIZ2 = c1205890hNQ.LIZ()) != null && (c1209140hSfLIZ2 = c1209150hSgLIZ2.LIZ()) != null && (strLIZ = c1209140hSfLIZ2.LIZ()) != null) {
                            c1208440hRX2.LJ = false;
                            LJIIIIZZ(new C1209030hSU(strLIZ, AiCopilotState.FINISH, null, null, 60));
                            return;
                        }
                    }
                    LJIIIIZZ(new C1209030hSU("", AiCopilotState.HIDE, null, null, 60));
                }
            };
        }
        if (aiContainerScene == AiContainerScene.GENERAL) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("AiCopilotStateProvider: use generalTop1CopilotHolder searchId=");
            sb2.append(str);
            C1200500hEj.LJII("AiCopilotState", StringBuilderCache.release(sb2));
            if (str != null && str.length() != 0 && (function1 = this.LJI) != null) {
                c1204030hKQInvoke = function1.invoke(str);
            }
            final InterfaceC1205450hMi interfaceC1205450hMi = this.LIZJ;
            return new AbstractC1209070hSY(function2, interfaceC1205450hMi, c1204030hKQInvoke) { // from class: X.0hSV
                public final InterfaceC1205450hMi LJ;
                public final C1204030hKQ LJFF;

                /* JADX WARN: Code restructure failed: missing block: B:90:0x0044, code lost:
                
                    continue;
                 */
                @Override // X.InterfaceC1209200hSl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(java.lang.String r11, X.C1208440hRX r12) {
                    /*
                        Method dump skipped, instructions count: 276
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1209040hSV.LIZIZ(java.lang.String, X.0hRX):void");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(function2);
                    Intrinsics.checkNotNullParameter(function2, "copilotListener");
                    this.LJ = interfaceC1205450hMi;
                    this.LJFF = c1204030hKQInvoke;
                }
            };
        }
        if (z) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("AiCopilotStateProvider: use deepModeCopilotHolder searchId=");
            sb3.append(str);
            C1200500hEj.LJII("AiCopilotState", StringBuilderCache.release(sb3));
            final InterfaceC1205450hMi interfaceC1205450hMi2 = this.LIZJ;
            return new AbstractC1209070hSY(function2, interfaceC1205450hMi2) { // from class: X.0hSZ
                public final InterfaceC1205450hMi LJ;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(function2);
                    Intrinsics.checkNotNullParameter(function2, "copilotListener");
                    this.LJ = interfaceC1205450hMi2;
                }

                /* JADX WARN: Code restructure failed: missing block: B:56:0x0059, code lost:
                
                    continue;
                 */
                @Override // X.InterfaceC1209200hSl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(java.lang.String r10, X.C1208440hRX r11) {
                    /*
                        r9 = this;
                        r9.LIZIZ = r10
                        r9.LIZJ = r11
                        X.0hSf r2 = r9.LJ()
                        r5 = 1
                        if (r2 == 0) goto L1a
                        X.0hSe r0 = r11.LIZLLL
                        if (r0 != 0) goto L1a
                        X.0hSe r1 = new X.0hSe
                        java.util.List r0 = r2.LIZJ()
                        r1.<init>(r5, r0)
                        r11.LIZLLL = r1
                    L1a:
                        X.0hSU r0 = r9.LIZLLL
                        r1 = 0
                        if (r0 != 0) goto L4e
                        X.0hSU r2 = new X.0hSU
                        r0 = 2131851244(0x7f1177ec, float:1.9336073E38)
                        java.lang.String r3 = com.ss.android.ugc.aweme.search.utils.SearchTool.LJIIIIZZ(r0)
                        com.ss.android.ugc.aweme.search.module.copilot.AiCopilotState r4 = com.ss.android.ugc.aweme.search.module.copilot.AiCopilotState.DEEP_SEARCHING
                        r5 = 0
                        X.0hR2 r0 = r11.LIZ()
                        if (r0 == 0) goto L41
                        X.0b55 r0 = r0.LIZLLL()
                        if (r0 == 0) goto L41
                        java.lang.Boolean r1 = r0.LIZLLL()
                        java.lang.Boolean r0 = java.lang.Boolean.TRUE
                        boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    L41:
                        java.lang.Boolean r6 = java.lang.Boolean.valueOf(r1)
                        r7 = 28
                        r2.<init>(r3, r4, r5, r6, r7)
                        r9.LJIIIIZZ(r2)
                    L4d:
                        return
                    L4e:
                        java.util.List r0 = r11.LIZIZ()
                        r8 = 0
                        if (r0 == 0) goto La6
                        java.util.Iterator r7 = r0.iterator()
                    L59:
                        boolean r0 = r7.hasNext()
                        if (r0 == 0) goto La6
                        java.lang.Object r6 = r7.next()
                        r0 = r6
                        X.0hNQ r0 = (X.C1205890hNQ) r0
                        X.0hSg r0 = r0.LIZ()
                        if (r0 == 0) goto L59
                        java.util.List r0 = r0.LIZIZ()
                        if (r0 == 0) goto L59
                        java.util.Iterator r4 = r0.iterator()
                    L76:
                        boolean r0 = r4.hasNext()
                        if (r0 == 0) goto L59
                        java.lang.Object r3 = r4.next()
                        r2 = r3
                        X.0hT2 r2 = (X.C1209370hT2) r2
                        if (r2 == 0) goto L76
                        java.lang.Integer r0 = r2.LJ()
                        if (r0 == 0) goto L76
                        int r1 = r0.intValue()
                        r0 = 2
                        if (r1 != r0) goto L76
                        X.0G0g r0 = r2.LIZLLL()
                        if (r0 == 0) goto Lc6
                        java.lang.String r0 = r0.LIZ()
                    L9c:
                        boolean r0 = com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt.isNotNullOrEmpty(r0)
                        if (r0 == 0) goto L76
                        if (r3 == 0) goto L59
                        if (r6 != 0) goto Lb0
                    La6:
                        X.0hMi r0 = r9.LJ
                        if (r0 == 0) goto L4d
                        boolean r0 = r0.LIZLLL(r10)
                        if (r0 != r5) goto L4d
                    Lb0:
                        X.0hSU r1 = new X.0hSU
                        r0 = 2131851247(0x7f1177ef, float:1.933608E38)
                        java.lang.String r2 = com.ss.android.ugc.aweme.search.utils.SearchTool.LJIIIIZZ(r0)
                        com.ss.android.ugc.aweme.search.module.copilot.AiCopilotState r3 = com.ss.android.ugc.aweme.search.module.copilot.AiCopilotState.FINISH
                        r4 = 0
                        r6 = 60
                        r5 = r4
                        r1.<init>(r2, r3, r4, r5, r6)
                        r9.LJIIIIZZ(r1)
                        return
                    Lc6:
                        r0 = r8
                        goto L9c
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1209080hSZ.LIZIZ(java.lang.String, X.0hRX):void");
                }
            };
        }
        List<C1205890hNQ> listLIZIZ2 = c1208440hRX.LIZIZ();
        if (listLIZIZ2 != null) {
            Iterator<T> it2 = listLIZIZ2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                C1209150hSg c1209150hSgLIZ2 = ((C1205890hNQ) next).LIZ();
                if (c1209150hSgLIZ2 != null) {
                    strLJIIIZ = c1209150hSgLIZ2.LJIIIZ();
                } else {
                    strLJIIIZ = null;
                }
                if (Intrinsics.areEqual(strLJIIIZ, MetaBox.TYPE)) {
                    if (next != null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("AiCopilotStateProvider: use queryCopilotHolder searchId=");
                        sb4.append(str);
                        C1200500hEj.LJII("AiCopilotState", StringBuilderCache.release(sb4));
                        c1208440hRX.LIZIZ = false;
                        return new C1209060hSX(aiContainerScene, function2, this.LIZJ);
                    }
                }
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("AiCopilotStateProvider: use hideRefCountCopilotHolder searchId=");
        sb5.append(str);
        C1200500hEj.LJII("AiCopilotState", StringBuilderCache.release(sb5));
        c1208440hRX.LIZIZ = false;
        return new C1209050hSW(aiContainerScene, function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SearchAiCopilotStateProvider(Context context, AiContainerScene aiContainerScene, InterfaceC1205450hMi interfaceC1205450hMi, C0ZHD c0zhd, AiCopilotMode copilotMode, Function1<? super String, String> function1, Function1<? super String, C1204030hKQ> function12) {
        Intrinsics.checkNotNullParameter(aiContainerScene, "aiContainerScene");
        Intrinsics.checkNotNullParameter(copilotMode, "copilotMode");
        this.LIZ = context;
        this.LIZIZ = aiContainerScene;
        this.LIZJ = interfaceC1205450hMi;
        this.LIZLLL = c0zhd;
        this.LJ = copilotMode;
        this.LJFF = function1;
        this.LJI = function12;
        this.LJII = new LinkedHashMap();
        this.LJIIIIZZ = new LinkedHashMap();
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(391));
    }
}
