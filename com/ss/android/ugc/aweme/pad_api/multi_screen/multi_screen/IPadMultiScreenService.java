package com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen;

import X.C0XZ0;
import X.C0XZ2;
import X.C1681970tlI;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes44.dex */
public interface IPadMultiScreenService {
    boolean LIZ();

    boolean LIZIZ(FragmentActivity fragmentActivity);

    boolean LIZJ(FragmentActivity fragmentActivity, boolean z, String str, Function0<Unit> function0);

    boolean LIZLLL(int i, int i2);

    boolean LJ();

    void LJFF(String str);

    boolean LJI(Fragment fragment);

    String LJII(Context context);

    MutableLiveData<Float> LJIIIIZZ(FragmentActivity fragmentActivity);

    String LJIIIZ();

    boolean LJIIJ(Context context);

    boolean LJIIJJI();

    Fragment LJIIL(FragmentActivity fragmentActivity);

    boolean LJIILIIL(FragmentActivity fragmentActivity, BasePandaFragment basePandaFragment);

    void LJIILJJIL(FragmentActivity fragmentActivity);

    boolean LJIILL(FragmentActivity fragmentActivity, String str);

    void LJIILLIIL();

    MutableLiveData<Integer> LJIIZILJ(FragmentActivity fragmentActivity);

    void LJIJ(String str);

    void LJIJI(FragmentActivity fragmentActivity);

    boolean LJIJJ(FragmentActivity fragmentActivity);

    boolean LJIJJLI(FragmentActivity fragmentActivity, boolean z);

    MutableLiveData<C0XZ0> LJIL(FragmentActivity fragmentActivity);

    boolean LJJ(FragmentActivity fragmentActivity);

    LiveData<C0XZ2> LJJI(FragmentActivity fragmentActivity);

    boolean LJJIFFI();

    void LJJII(FragmentTransaction fragmentTransaction);

    MutableLiveData<C1681970tlI> LJJIII(FragmentActivity fragmentActivity);

    boolean LJJIIJ(FragmentActivity fragmentActivity);

    boolean LJJIIJZLJL(FragmentActivity fragmentActivity);

    boolean LJJIIZ(FragmentActivity fragmentActivity);

    String LJJIIZI(FragmentActivity fragmentActivity);

    boolean LJJIJ(FragmentActivity fragmentActivity, String str, int i, Function0<? extends Fragment> function0);

    boolean LJJIJIIJI(FragmentActivity fragmentActivity);

    boolean LJJIJIIJIL(FragmentActivity fragmentActivity, String str);

    boolean isMultiSplitScreenOpen(FragmentActivity fragmentActivity);
}
