package com.ss.android.ugc.aweme.commerce.sdk.assistant.monitor;

import X.C14QC;
import X.C2324321Frn;
import X.C2325451Ftc;
import X.C2325661Ftx;
import X.C2325721Fu3;
import X.C2325931FuO;
import X.InterfaceC2325731Fu4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class AssistantStreamRequestListenerManager implements InterfaceC2325731Fu4 {
    public static final AssistantStreamRequestListenerManager LIZ = new AssistantStreamRequestListenerManager();
    public static final CopyOnWriteArrayList<InterfaceC2325731Fu4> LIZIZ;
    public static final Lazy LIZJ;

    @Override // X.InterfaceC2325731Fu4
    public final void LIZJ() {
        Iterator<InterfaceC2325731Fu4> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
    }

    @Override // X.InterfaceC2325731Fu4
    public final void LJ() {
        Iterator<InterfaceC2325731Fu4> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJ();
        }
    }

    @Override // X.InterfaceC2325731Fu4
    public final void LJFF() {
        Iterator<InterfaceC2325731Fu4> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJFF();
        }
    }

    @Override // X.InterfaceC2325731Fu4
    public final void LJIIIIZZ() {
        Iterator<InterfaceC2325731Fu4> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC2325731Fu4
    public final void LJIILLIIL() {
        Iterator<InterfaceC2325731Fu4> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIILLIIL();
        }
    }

    static {
        CopyOnWriteArrayList<InterfaceC2325731Fu4> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        LIZIZ = copyOnWriteArrayList;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(730));
        copyOnWriteArrayList.add(new C2325721Fu3() { // from class: X.1Ftr
            public static String LIZLLL = "";
            public static int LJ;
            public static boolean LJFF;
            public static long LJI;
            public static boolean LJII;

            @Override // X.C14YN, X.InterfaceC2325731Fu4
            public final void LJIILLIIL() {
                C2325971FuS.LJFF(LIZLLL, "timing_response_delay_end");
            }

            public static void LJIJI() {
                if (!LJII) {
                    LJII = true;
                    C2325971FuS.LJFF(LIZLLL, "timing_first_token_waiting_end");
                }
            }

            public static void LJIJ() {
                if (!LJFF) {
                    C2325971FuS.LJFF(LIZLLL, "timing_text_waiting_start");
                }
                if (LJ <= 0) {
                    C2325971FuS.LJFF(LIZLLL, "timing_card_output_start");
                    C2325971FuS.LJFF(LIZLLL, "timing_card_waiting_end");
                }
                C2325971FuS.LJFF(LIZLLL, "timing_card_output_end");
                LJ++;
                LJI = System.currentTimeMillis();
            }

            @Override // X.InterfaceC2325731Fu4
            public final void LJIIIIZZ() {
                String strLIZ = C2325971FuS.LIZ("ec_perf_duration_shopping_guide_output");
                LIZLLL = strLIZ;
                C2325971FuS.LJFF(strLIZ, "timing_start");
                C2325971FuS.LJFF(LIZLLL, "timing_response_delay_start");
                C2325971FuS.LJFF(LIZLLL, "timing_text_waiting_start");
                C2325971FuS.LJFF(LIZLLL, "timing_card_waiting_start");
                C2325971FuS.LJFF(LIZLLL, "timing_card_waiting_end");
                C2325971FuS.LJFF(LIZLLL, "timing_first_token_waiting_start");
            }

            @Override // X.C14YN, X.InterfaceC2325731Fu4
            public final void LIZJ() {
                C2325971FuS.LJ(LJI, LIZLLL, "timing_last_data_output_start");
                C2325971FuS.LJFF(LIZLLL, "timing_last_data_output_end");
                C2325971FuS.LJFF(LIZLLL, "timing_end");
                C2325971FuS.LIZJ(Integer.valueOf(LJ), LIZLLL, "card_num");
                LJIIZILJ(LIZLLL);
                C2325971FuS.LIZLLL(LIZLLL);
                this.LIZIZ = "";
                this.LIZ = new JSONObject();
                LIZLLL = "";
                LJI = 0L;
                LJFF = false;
                LJ = 0;
                LJII = false;
            }

            @Override // X.C14YN, X.InterfaceC2325731Fu4
            public final void LIZIZ(List<C2324321Frn> cardList) {
                Intrinsics.checkNotNullParameter(cardList, "cardList");
                LJIJI();
                LJIJ();
            }

            @Override // X.C14YN, X.InterfaceC2325731Fu4
            public final void LJIIIZ(List<C2324321Frn> cardList) {
                Intrinsics.checkNotNullParameter(cardList, "cardList");
                LJIJI();
            }

            @Override // X.C14YN, X.InterfaceC2325731Fu4
            public final void LJIIJJI(Object data) {
                Intrinsics.checkNotNullParameter(data, "data");
                LJIJI();
                LJIJ();
            }

            @Override // X.InterfaceC2325731Fu4
            public final void LJIIL(String str) {
                if (str != null && str.length() > 0) {
                    C2325971FuS.LIZJ(str, LIZLLL, "intent_type");
                }
            }

            @Override // X.C14YN, X.InterfaceC2325731Fu4
            public final void LJIILJJIL(C14QC data) {
                Intrinsics.checkNotNullParameter(data, "data");
                LJIJI();
                LJIJ();
            }

            @Override // X.C14YN, X.InterfaceC2325731Fu4
            public final void LIZ(List<C2324321Frn> cardList) {
                Intrinsics.checkNotNullParameter(cardList, "cardList");
                C2325971FuS.LJFF(LIZLLL, "timing_card_output_end");
                LJI = System.currentTimeMillis();
            }

            @Override // X.C14YN, X.InterfaceC2325731Fu4
            public final void LIZLLL(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                if (LJ <= 0) {
                    C2325971FuS.LJFF(LIZLLL, "timing_card_waiting_start");
                }
                if (!LJFF) {
                    C2325971FuS.LJFF(LIZLLL, "timing_text_output_start");
                    C2325971FuS.LJFF(LIZLLL, "timing_text_waiting_end");
                }
                C2325971FuS.LJFF(LIZLLL, "timing_text_output_end");
                LJI = System.currentTimeMillis();
                LJFF = true;
            }

            @Override // X.C14YN, X.InterfaceC2325731Fu4
            public final void LJI(Object data) {
                Intrinsics.checkNotNullParameter(data, "data");
                LJIJI();
                LJ++;
                C2325971FuS.LJ(LJI, LIZLLL, "timing_try_asking_waiting_start");
                C2325971FuS.LJFF(LIZLLL, "timing_try_asking_waiting_end");
                LJI = System.currentTimeMillis();
            }
        });
        copyOnWriteArrayList.add(C2325451Ftc.LIZJ);
        copyOnWriteArrayList.add(C2325931FuO.LIZJ);
        copyOnWriteArrayList.add(C2325661Ftx.LIZJ);
    }

    @Override // X.InterfaceC2325731Fu4
    public final void LIZLLL(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Iterator<InterfaceC2325731Fu4> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(text);
        }
    }

    @Override // X.InterfaceC2325731Fu4
    public final void LJI(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator<InterfaceC2325731Fu4> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJI(data);
        }
    }

    @Override // X.InterfaceC2325731Fu4
    public final void LJII(int i) {
        Iterator<InterfaceC2325731Fu4> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJII(i);
        }
    }

    @Override // X.InterfaceC2325731Fu4
    public final void LJIIJ(int i) {
        Iterator<InterfaceC2325731Fu4> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIJ(i);
        }
    }

    @Override // X.InterfaceC2325731Fu4
    public final void LJIIJJI(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator<InterfaceC2325731Fu4> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIJJI(data);
        }
    }

    @Override // X.InterfaceC2325731Fu4
    public final void LJIIL(String str) {
        Iterator<InterfaceC2325731Fu4> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIL(str);
        }
    }

    @Override // X.InterfaceC2325731Fu4
    public final void LJIILIIL(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator<InterfaceC2325731Fu4> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIILIIL(params);
        }
    }

    @Override // X.InterfaceC2325731Fu4
    public final void LJIILJJIL(C14QC data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator<InterfaceC2325731Fu4> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIILJJIL(data);
        }
    }

    @Override // X.InterfaceC2325731Fu4
    public final void LJIILL(String str) {
        Iterator<InterfaceC2325731Fu4> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIILL(str);
        }
    }

    @Override // X.InterfaceC2325731Fu4
    public final void LIZ(List<C2324321Frn> cardList) {
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        if (cardList.isEmpty()) {
            return;
        }
        Iterator<InterfaceC2325731Fu4> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(cardList);
        }
    }

    @Override // X.InterfaceC2325731Fu4
    public final void LJIIIZ(List<C2324321Frn> cardList) {
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        if (((ArrayList) cardList).isEmpty()) {
            return;
        }
        Iterator<InterfaceC2325731Fu4> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIIZ(cardList);
        }
    }

    @Override // X.InterfaceC2325731Fu4
    public final void LIZIZ(List<C2324321Frn> cardList) {
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        if (cardList.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : cardList) {
            if (((List) LIZJ.getValue()).contains(Integer.valueOf(((C2324321Frn) obj).LIZIZ))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : cardList) {
            if (!arrayList.contains(obj2)) {
                arrayList2.add(obj2);
            }
        }
        if (!arrayList.isEmpty()) {
            LJIIIZ(arrayList);
        }
        if (!arrayList2.isEmpty()) {
            Iterator<InterfaceC2325731Fu4> it = LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(arrayList2);
            }
        }
    }
}
