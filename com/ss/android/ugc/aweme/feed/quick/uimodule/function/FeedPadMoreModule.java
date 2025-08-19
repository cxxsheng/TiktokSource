package com.ss.android.ugc.aweme.feed.quick.uimodule.function;

import X.C816220VtJ;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedPadMoreModule extends FeedBasicModeModule {
    public static final AtomicLong c = new AtomicLong(1);
    public static final long d = C816220VtJ.LIZ();
    public static final long e = C816220VtJ.LIZ();
    public static final long f = C816220VtJ.LIZ();
    public static final long g = C816220VtJ.LIZ();
    public static final long h = C816220VtJ.LIZ();
    public static final long i = C816220VtJ.LIZ();
    public static final long j = C816220VtJ.LIZ();
    public static final long k = C816220VtJ.LIZ();
    public static final long l = C816220VtJ.LIZ();

    /* renamed from: m, reason: collision with root package name */
    public static final long f10061m = C816220VtJ.LIZ();
    public static final long n = C816220VtJ.LIZ();
    public static final long o = C816220VtJ.LIZ();
    public static final long p = C816220VtJ.LIZ();
    public final int a;
    public final Lazy b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedPadMoreModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return (QAsyncPresenter) this.b.getValue();
    }

    public FeedPadMoreModule(int i2) {
        super(R.id.rj3);
        this.a = i2;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(614));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (C816220VtJ.LIZIZ(d) && ComplianceServiceProvider.businessService().isGuestMode()) {
            return 8;
        }
        return C816220VtJ.LIZLLL(this.a, qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C816220VtJ.LIZJ(context, viewGroup);
    }
}
