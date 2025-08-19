package com.ss.ugc.aweme.visitor.api;

import X.C1032020cqz;
import X.C1328290kYq;
import X.C780370Uca;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public interface VisitorModeApi {
    QIPresenter LIZ();

    boolean LIZIZ(Fragment fragment);

    void LIZJ(LifecycleOwner lifecycleOwner, C780370Uca c780370Uca, Function1<? super Throwable, Unit> function1);

    Fragment LIZLLL();

    boolean LJ();

    void LJFF(Fragment fragment, C1032020cqz c1032020cqz, Function1 function1);

    void LJI(C1328290kYq c1328290kYq, Function0<? extends List<? extends Aweme>> function0);

    void LJII(C1328290kYq c1328290kYq, Aweme aweme, Function0<Unit> function0);

    Class<?> LJIIIIZZ();

    boolean isEnable();
}
