package com.ss.android.ugc.aweme.profile.clonex;

import X.C11B1;
import X.C11B3;
import X.C1AVR;
import X.C1AVS;
import X.InterfaceC19407610pb;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.File;
import kotlin.jvm.functions.Function0;

/* loaded from: classes42.dex */
public interface ICloneXService {
    boolean LIZ();

    void LIZIZ();

    boolean LIZJ(User user, C11B1 c11b1);

    InterfaceC19407610pb LIZLLL();

    boolean LJ(User user, C11B3 c11b3);

    LiveData<C1AVR> LJFF();

    boolean LJI();

    IInterceptor LJII();

    boolean LJIIIIZZ(User user);

    C1AVR LJIIIZ();

    UrlModel LJIIJ(User user, C11B1 c11b1);

    File LJIIJJI(User user, C11B3 c11b3);

    boolean LJIIL(User user);

    void LJIILIIL();

    boolean LJIILJJIL();

    C1AVR LJIILL(User user);

    void LJIILLIIL(C1AVS c1avs, boolean z);

    DialogFragment LJIIZILJ(User user, FragmentActivity fragmentActivity, Function0 function0);
}
