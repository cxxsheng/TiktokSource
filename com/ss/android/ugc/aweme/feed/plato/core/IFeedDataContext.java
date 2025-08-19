package com.ss.android.ugc.aweme.feed.plato.core;

import X.C083V;
import X.InterfaceC1021000cZD;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* loaded from: classes28.dex */
public interface IFeedDataContext {
    C083V LIZ(DeleteParams deleteParams, String str);

    Aweme LIZIZ(int i);

    boolean LIZJ();

    int LIZLLL();

    InsertResult LJ(int i, String str, List list);

    boolean LJFF(String str, Aweme aweme, int i);

    void LJI(Aweme aweme, String str, boolean z);

    void LJII(InterfaceC1021000cZD interfaceC1021000cZD);

    boolean LJIIIIZZ(int i, String str, List list);

    ReplaceResult LJIIIZ(int i, int i2, String str, List list);

    C083V LJIIJ(String str, String str2);

    InsertResult LJIIJJI(String str, Aweme aweme, int i);

    ReplaceResult LJIIL(int i, int i2, String str, boolean z, List list);

    C083V LJIILIIL(String str, String str2);

    ReplaceResult LJIILJJIL(String str, Aweme aweme, int i);

    InsertResult LJIILL(String str, Aweme aweme, int i);

    int getAwemePosition(String str);

    Aweme getCurrentItem();

    int getCurrentPosition();

    Aweme getItem(int i);

    int getItemCount();

    boolean hasMore();

    List<Aweme> v3();
}
