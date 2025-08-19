package com.ss.android.ugc.aweme.search.dynamic.business;

import X.C890890YqS;
import X.C893980YvR;
import android.content.Context;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.widget.SearchPlayerBottomExtraLayout;

/* loaded from: classes15.dex */
public interface ISearchDynamicHost {
    public static final C893980YvR LIZ = C893980YvR.LIZ;

    int LIZ(String str);

    void LIZIZ(String str, String str2);

    SearchPlayerBottomExtraLayout LIZJ(Context context);

    void LIZLLL(Throwable th);

    void LJ(String str, String str2);

    C890890YqS LJFF();

    String LJI(String str, String str2);

    void LJII();

    void LJIIIIZZ(Throwable th);

    boolean LJIIIZ(String str, String str2);

    void LJIIJ(Throwable th);

    Gson getGson();

    boolean isLocalTest();
}
