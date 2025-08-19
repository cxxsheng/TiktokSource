package com.ss.android.ugc.aweme.contact.api;

import X.C0FGY;
import X.C0W3K;
import X.C105T;
import X.InterfaceC1021050cZI;
import X.InterfaceC1149710fuo;
import X.InterfaceC1161740gED;
import X.InterfaceC1682470tm6;
import X.InterfaceC192227102c;
import X.InterfaceC19333710dg;
import X.InterfaceC821080W2t;
import X.InterfaceC821240W3j;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public interface IContactService {
    InterfaceC19333710dg LIZ();

    C0W3K LIZIZ();

    InterfaceC821080W2t LIZLLL();

    InterfaceC1149710fuo LJ(Fragment fragment, String str, Function1<? super Triple<String, String, String>, Unit> function1, Function0<Unit> function0);

    void LJFF();

    RecyclerView.Adapter<RecyclerView.ViewHolder> LJI(C0FGY c0fgy, RecyclerView.Adapter<?> adapter);

    InterfaceC1021050cZI LJII();

    InterfaceC192227102c LJIIIIZZ();

    int LJIIIZ();

    boolean LJIIJ(Aweme aweme);

    InterfaceC1682470tm6 LJIIJJI();

    String LJIIL(String str);

    void LJIILIIL(int i);

    InterfaceC1161740gED LJIILJJIL();

    C105T getMobService();

    InterfaceC821240W3j getMonitorService();
}
