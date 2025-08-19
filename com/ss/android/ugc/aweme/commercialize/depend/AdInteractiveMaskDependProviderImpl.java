package com.ss.android.ugc.aweme.commercialize.depend;

import X.C03OJ;
import X.C03OK;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AdInteractiveMaskDependProviderImpl implements com.ss.android.ugc.aweme.ad.feed.IDependProvider {
    public static AdInteractiveMaskDependProviderImpl LIZIZ() {
        return new AdInteractiveMaskDependProviderImpl();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.03OJ] */
    @Override // com.ss.android.ugc.aweme.ad.feed.IDependProvider
    public final C03OJ LIZ() {
        return new C03OK() { // from class: X.03OJ
            @Override // X.C03OK
            public final void LIZ(FragmentActivity fragmentActivity, final Function1<? super String, Unit> onPageSelected) {
                Intrinsics.checkNotNullParameter(onPageSelected, "onPageSelected");
                if (fragmentActivity == null) {
                    return;
                }
                AbstractC21647719h2.w.getClass();
                AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
                abstractC21647719h2LIZ.Cl1(fragmentActivity, new Observer() { // from class: X.01g2
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        onPageSelected.invoke(((Integer) obj).toString());
                    }
                });
                abstractC21647719h2LIZ.ql1(fragmentActivity, new Observer() { // from class: X.01WO
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        Function1<String, Unit> function1 = onPageSelected;
                        Intrinsics.checkNotNull(obj);
                        function1.invoke(obj);
                    }
                });
            }
        };
    }
}
