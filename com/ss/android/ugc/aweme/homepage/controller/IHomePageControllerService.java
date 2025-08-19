package com.ss.android.ugc.aweme.homepage.controller;

import X.C0XX2;
import X.C0XX8;
import X.C0XXG;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* loaded from: classes14.dex */
public interface IHomePageControllerService {
    int LIZ(boolean z);

    View LIZIZ(C0XXG<C0XX8> c0xxg, boolean z, int i);

    <T> C0XXG<T> LIZJ(String str, C0XX2 c0xx2);

    void LIZLLL(C0XXG<C0XX8> c0xxg, boolean z, String str);

    boolean LJ();

    <T> C0XXG<T> LJFF(String str, C0XX2 c0xx2);

    boolean LJI();

    void LJII(FragmentActivity fragmentActivity, Observer<Boolean> observer);

    <T> C0XXG<T> LJIIIIZZ(String str, C0XX2 c0xx2);

    boolean LJIIIZ();

    void LJIIJ(FragmentActivity fragmentActivity, Observer<Boolean> observer);

    boolean LJIIJJI();
}
