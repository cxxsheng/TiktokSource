package com.ss.android.ugc.aweme.closefriends.relation;

import X.C113G;
import X.InterfaceC19383210lf;
import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public interface ICloseFriendsService {
    @Deprecated(message = "use observeCloseFriendsCompact")
    LiveData<List<String>> LIZ();

    int LIZIZ();

    String LIZJ();

    InterfaceC19383210lf LIZLLL(Fragment fragment, int i, C113G c113g);

    String LJ();

    void LJFF(String str, Function0 function0, boolean z);

    void LJI(LifecycleOwner lifecycleOwner, Function1<? super List<String>, Unit> function1);

    Observable LJII(int i, int i2, long j);

    DialogFragment LJIIIIZZ(FragmentManager fragmentManager, String str, String str2, Function0<Unit> function0, Function0<Unit> function02);

    void LJIIIZ(User user);

    boolean LJIIJ();

    void LJIIJJI();

    boolean LJIIL(FragmentManager fragmentManager);

    boolean LJIILIIL();

    void LJIILJJIL();

    void LJIILL(Context context, String str, String str2, String str3, String str4, boolean z);

    DialogFragment LJIILLIIL(FragmentManager fragmentManager, String str, CloseFriendsInviteDialogConfig closeFriendsInviteDialogConfig, Function0<Unit> function0);

    void LJIIZILJ(FragmentManager fragmentManager);

    boolean LJIJ();

    boolean isExperimentOn();
}
