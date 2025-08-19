package com.ss.android.ugc.aweme.detail.extensions;

import X.C0LMC;
import X.C1351240l9r;
import X.InterfaceC1659530tB6;
import X.InterfaceC565710M0o;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.detail.extensions.data.IDetailDataContext;
import com.ss.android.ugc.aweme.detail.ui.DetailFragment;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.ALambdaS844S0100000_13;

/* loaded from: classes6.dex */
public class DetailFeedContext implements IDetailFeedContext<FeedParam> {
    public InterfaceC1659530tB6 a;
    public FeedParam b;
    public FragmentActivity c;
    public DetailFragment d;
    public C0LMC e;
    public C1351240l9r f;
    public QUIManager g;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 167));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 162));

    @Override // com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext
    public final InterfaceC1659530tB6 getFeedContextNullable() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext
    public final InterfaceC565710M0o LIZIZ() {
        return (InterfaceC565710M0o) this.h.getValue();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext
    public final FeedParam LJJIL() {
        FeedParam feedParam = this.b;
        if (feedParam != null) {
            return feedParam;
        }
        throw new RuntimeException("feedParam is null !!");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext
    public final IDetailDataContext dataContext() {
        return (IDetailDataContext) this.i.getValue();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext
    public final FragmentActivity getActivity() {
        FragmentActivity fragmentActivity = this.c;
        if (fragmentActivity != null) {
            return fragmentActivity;
        }
        throw new RuntimeException("activity is null !!");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext
    public final InterfaceC1659530tB6 getFeedContext() {
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
        if (interfaceC1659530tB6 != null) {
            return interfaceC1659530tB6;
        }
        throw new NotImplementedError(null, 1, null);
    }
}
