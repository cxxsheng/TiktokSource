package com.ss.android.ugc.aweme.shortvideo.payment.presenter;

import X.C1389190m94;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.shortvideo.payment.PreviewTimeAdapter;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PreviewTimeConfigPresenter extends QFragmentPresenter {
    public final Lazy a;
    public final List<Integer> b;
    public final PreviewTimeAdapter c;

    public final C1389190m94 LLJJL() {
        return (C1389190m94) this.a.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewTimeConfigPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 408));
        this.b = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{15000, 20000, 25000, 30000});
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.c = new PreviewTimeAdapter(fragmentActivityRequireActivity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0086  */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r9) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.payment.presenter.PreviewTimeConfigPresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
