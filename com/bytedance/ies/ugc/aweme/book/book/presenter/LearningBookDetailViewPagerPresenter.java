package com.bytedance.ies.ugc.aweme.book.book.presenter;

import X.C03IO;
import X.C10ET;
import X.C10EV;
import X.InterfaceC19256010Ex;
import android.app.Dialog;
import android.content.res.Resources;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.ies.uikit.viewpager.SSViewPager;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LearningBookDetailViewPagerPresenter extends LearningBookDetailBasePresenter implements InterfaceC19256010Ex {
    public final Dialog e;
    public SSViewPager f;

    @Override // X.C10FX
    public final void X() {
        a0().f7601m.observe(getFragment(), new C03IO(new ALambdaS922S0100000_38(this, 44)));
    }

    @Override // X.C10FX
    public final void W() throws Resources.NotFoundException {
        this.f = (SSViewPager) getQuery().find(R.id.okz).view();
        C10ET c10et = new C10ET(getFragment().getChildFragmentManager(), this.e, a0());
        SSViewPager sSViewPager = this.f;
        if (sSViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            sSViewPager = null;
        }
        sSViewPager.setAdapter(c10et);
    }

    public LearningBookDetailViewPagerPresenter(Dialog dialog) {
        this.e = dialog;
    }

    @Override // X.InterfaceC19256010Ex
    public final void l2(int i) {
        SSViewPager sSViewPager = this.f;
        SSViewPager sSViewPager2 = null;
        if (sSViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            sSViewPager = null;
        }
        if (sSViewPager.getAdapter() instanceof C10ET) {
            SSViewPager sSViewPager3 = this.f;
            if (sSViewPager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            } else {
                sSViewPager2 = sSViewPager3;
            }
            PagerAdapter adapter = sSViewPager2.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.book.book.adapter.LearningBookDetailAdapter");
            Iterator it = ((LinkedHashMap) ((C10ET) adapter).c).values().iterator();
            while (it.hasNext()) {
                ((C10EV) it.next()).l2(i);
            }
        }
    }
}
