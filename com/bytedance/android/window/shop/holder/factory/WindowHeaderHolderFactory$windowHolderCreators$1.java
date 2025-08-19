package com.bytedance.android.window.shop.holder.factory;

import X.C0NOU;
import X.C596160NJr;
import X.C606080Nj9;
import X.C609740Np3;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.window.shop.holder.presenter.WindowHeaderFollowAboutPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowHeaderHolderFactory$windowHolderCreators$1 extends FunctionReferenceImpl implements Function2<Fragment, C606080Nj9, C596160NJr> {
    public WindowHeaderHolderFactory$windowHolderCreators$1(Object obj) {
        super(2, obj, WindowHeaderHolderFactory.class, "createAuthorInfoHolder", "createAuthorInfoHolder(Landroidx/fragment/app/Fragment;Lcom/bytedance/android/ec/window/base/common/typeddata/WindowTypedDataCache;)Lcom/bytedance/android/window/shop/holder/WindowHeaderAuthorInfoHolder;", 0);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0NJr] */
    @Override // kotlin.jvm.functions.Function2
    public final C596160NJr invoke(final Fragment p0, C606080Nj9 p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        return new C0NOU<C609740Np3>(p0) { // from class: X.0NJr
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(p0, "fragment");
                ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
                Context contextRequireContext = p0.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                super(p0, companion.get(contextRequireContext).getView(R.layout.__res_0x7f0d0f09, new FrameLayout(p0.requireContext()), true));
            }

            @Override // X.C0NOU
            public final QIPresenter q2(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                QGroupPresenter qGroupPresenter = new QGroupPresenter();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                ViewOnClickListenerC609690Noy viewOnClickListenerC609690Noy = new ViewOnClickListenerC609690Noy(fragment, linkedHashSet);
                WindowHeaderFollowAboutPresenter windowHeaderFollowAboutPresenter = new WindowHeaderFollowAboutPresenter(fragment);
                linkedHashSet.add(viewOnClickListenerC609690Noy);
                linkedHashSet.add(windowHeaderFollowAboutPresenter);
                qGroupPresenter.add(viewOnClickListenerC609690Noy);
                qGroupPresenter.add(windowHeaderFollowAboutPresenter);
                qGroupPresenter.add(new C596050NJg());
                return qGroupPresenter;
            }
        };
    }
}
