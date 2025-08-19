package com.bytedance.squirtle.security.route.api;

import X.C0IQT;
import X.C1235670i9S;
import X.C1235720i9X;
import X.C1235760i9b;
import X.C1236010iA0;
import X.C1238960iEl;
import android.app.Activity;
import android.content.Context;
import android.webkit.WebView;
import io.reactivex.Flowable;
import kotlin.Pair;

/* loaded from: classes21.dex */
public interface ITrafficShield {
    Flowable<C1235760i9b> LIZ();

    Pair<Boolean, C0IQT> LIZIZ(WebView webView, C1235720i9X c1235720i9X);

    void LIZJ(Context context, C1235670i9S c1235670i9S);

    boolean LIZLLL(String str, String str2, String str3, boolean z);

    void LJ(C1235720i9X c1235720i9X);

    void LJFF(C1238960iEl c1238960iEl);

    void LJI(C1236010iA0 c1236010iA0);

    boolean LJII(Activity activity, String str, String str2);

    void LJIIIIZZ(C1235670i9S c1235670i9S);

    void LJIIIZ(boolean z, boolean z2);

    void LJIIJ(int i, String str, boolean z);

    void LJIIJJI(boolean z, boolean z2);
}
