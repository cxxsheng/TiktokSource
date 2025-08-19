package com.ss.android.ugc.aweme.mate.obd.service;

import X.C118V;
import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes33.dex */
public interface IMateObdService {
    void LIZ(Context context, C118V c118v);

    void LIZIZ();

    boolean LIZJ(FragmentManager fragmentManager, String str, String str2);

    DialogFragment LIZLLL(Fragment fragment, Function0<Unit> function0, Function0<Unit> function02);

    boolean LJ();

    boolean LJFF();

    boolean LJI();

    boolean LJII();

    boolean LJIIIIZZ(Fragment fragment, Function0 function0);

    Observable<Boolean> LJIIIZ();

    boolean LJIIJ();

    boolean isObdRunningInFamiliarTab();
}
