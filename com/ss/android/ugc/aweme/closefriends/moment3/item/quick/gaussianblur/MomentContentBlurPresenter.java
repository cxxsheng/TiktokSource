package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.gaussianblur;

import X.C508150Jpa;
import X.C968603jl;
import X.C969203jr;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentContentBlurPresenter extends MomentSyncPresenter {
    public final List<Integer> n;
    public final List<View> o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentContentBlurPresenter(List<Integer> contentViewIdList) {
        super(0);
        Intrinsics.checkNotNullParameter(contentViewIdList, "contentViewIdList");
        this.n = contentViewIdList;
        this.o = new ArrayList();
    }

    public final void a0(boolean z) {
        for (View view : this.o) {
            if (view != null) {
                view.setEnabled(z);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Iterator<T> it = this.n.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            ((ArrayList) this.o).add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, iIntValue));
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        QArchLiveData<C969203jr> qArchLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C968603jl c968603jl = this.a.LIZJ;
        if (c968603jl != null && (qArchLiveData = c968603jl.e) != null) {
            qArchLiveData.observe(fragment, new C508150Jpa(new ALambdaS913S0100000_29(this, 204)), true);
        }
    }

    public final void Z(float f, long j) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        for (View view : this.o) {
            if (j > 0) {
                if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(f)) != null) {
                    viewPropertyAnimatorAlpha.setDuration(j);
                }
            } else if (view != null) {
                view.setAlpha(f);
            }
        }
    }
}
