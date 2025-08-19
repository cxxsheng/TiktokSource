package com.ss.android.ugc.aweme.privacy;

import X.C14R0;
import X.C1D8Q;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PrivateUrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes44.dex */
public interface IPartlySeeService {
    boolean LIZJ(Aweme aweme);

    void LIZLLL(C14R0 c14r0);

    void LJ(Aweme aweme, int i, Function0<Unit> function0);

    void LJFF(Aweme aweme, List<? extends User> list, int i, Function0<Unit> function0);

    void LJI(C1D8Q c1d8q);

    boolean LJII(Aweme aweme);

    boolean LJIIIIZZ();

    void LJIIIZ(Aweme aweme, PrivateUrlModel privateUrlModel);
}
