package com.ss.android.ugc.aweme.teen.commonfeed.quick.viewmodel;

import X.C1309880k59;
import X.C1309970k5I;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class TeenSharedVideoStateVM extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public final Lazy a = UiExtKt.LJJI(AFLambdaS326S0000000_28.get$arr$(563));
    public C1309880k59 b;
    public boolean c;
    public Aweme d;

    public final C1309970k5I Yk1() {
        return (C1309970k5I) this.a.getValue();
    }

    public final void Zk1(C1309880k59 c1309880k59) {
        boolean z;
        if (!this.c) {
            if (c1309880k59 != null) {
                z = c1309880k59.LJIIJ;
            } else {
                z = false;
            }
            this.c = z;
        }
        this.b = c1309880k59;
    }
}
