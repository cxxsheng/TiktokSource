package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import Y.AConsumerS139S0100000_52;
import android.os.Bundle;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class HotStartRefreshComponent extends AbsHotStartRefreshComponent {
    public boolean c;
    public long d = -1;
    public Disposable e;

    @Override // com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.AbsHotStartRefreshComponent
    public final String LJJIIJZLJL() {
        return "3";
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.AbsHotStartRefreshComponent
    public final void LJJIJ() {
        this.c = true;
    }

    @Override // X.C1B8J
    public final void LJIL() {
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.AbsHotStartRefreshComponent, X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJJIII(view, bundle);
        this.e = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 123), 15));
    }
}
