package com.ss.android.ugc.aweme.socialnotice.view.diyview;

import X.C19437410uP;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.socialnotice.bean.FollowNotice;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FansExtraComponent {
    public final C19437410uP LIZ;
    public final Lazy LIZIZ;
    public FollowNotice LIZJ;
    public Function1<? super Integer, Boolean> LIZLLL;
    public View LJ;

    public FansExtraComponent(C19437410uP param, FragmentActivity activity, int i) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = param;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 797));
    }
}
