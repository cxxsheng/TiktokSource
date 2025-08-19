package com.ss.android.ugc.aweme.homepage.api;

import X.C2307651FEi;
import Y.AObjectS163S0100000_25;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.List;

/* loaded from: classes42.dex */
public interface IHomeTabService {
    boolean A7();

    String LIZIZ();

    List<String> LIZJ();

    C2307651FEi LIZLLL(String str);

    void LJ(Runnable runnable);

    void LJFF(String str, boolean z, boolean z2);

    void LJI(Fragment fragment, AObjectS163S0100000_25 aObjectS163S0100000_25);

    String LJII(Fragment fragment);

    boolean LJIIIIZZ(String str);

    void LJIIIZ(FragmentActivity fragmentActivity, String str);

    boolean LJIIJ(String str, String str2);

    void LJIIJJI(Fragment fragment, boolean z);

    String LJIIL();

    void LJIILIIL(Runnable runnable);

    Class<?> LJIILJJIL(Context context, String str);

    void LJIILL(Boolean bool, String str);

    boolean LJIILLIIL(String str);

    String LJIIZILJ(String str, boolean z);

    int LJIJ(String str);

    int LJIJI(String str);

    boolean LJIJJ(String str);

    String LJIJJLI(String str);

    boolean LJIL();

    void LJJ(LifecycleOwner lifecycleOwner, Observer<Boolean> observer);

    String LJJI(String str);

    String LJJIFFI(String str);

    String LJJII(String str);

    void LJJIII();

    boolean LJJIIJ(String str);

    Fragment getFragment(Context context, String str, String str2);

    String getTabId(int i);

    int getTabPosition(String str);
}
