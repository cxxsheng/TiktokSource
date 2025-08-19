package com.ss.android.ugc.aweme.feed.bottombtn.framework.strategy;

import X.C19LG;
import Y.ACallableS431S0100000_44;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS219S1100000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedBottomBtnStrategy extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final C19LG a;
    public final Lazy b;

    public FeedBottomBtnStrategy(String pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.a = new C19LG(pageType);
        this.b = FeedDescExternalKt.LIZLLL(new ALambdaS875S0100000_44(this, 289));
    }

    public final void Yk1(String btnName) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
        Task.callInBackground(new ACallableS431S0100000_44((Function0) new ALambdaS219S1100000_44(btnName, this, 0), 3));
    }

    public final void Zk1(String btnName) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
        Task.callInBackground(new ACallableS431S0100000_44((Function0) new ALambdaS219S1100000_44(btnName, this, 1), 3));
    }
}
