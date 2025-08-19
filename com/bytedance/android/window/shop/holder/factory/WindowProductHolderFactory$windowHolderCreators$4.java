package com.bytedance.android.window.shop.holder.factory;

import X.C0NOU;
import X.C596740NLx;
import X.C606080Nj9;
import X.C607190Nkw;
import android.content.Context;
import android.graphics.Rect;
import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.holder.presenter.WindowNoticeBannerItemPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowProductHolderFactory$windowHolderCreators$4 extends FunctionReferenceImpl implements Function2<Fragment, C606080Nj9, C596740NLx> {
    public WindowProductHolderFactory$windowHolderCreators$4(Object obj) {
        super(2, obj, WindowProductHolderFactory.class, "createBannerNoticeHolder", "createBannerNoticeHolder(Landroidx/fragment/app/Fragment;Lcom/bytedance/android/ec/window/base/common/typeddata/WindowTypedDataCache;)Lcom/bytedance/android/window/shop/holder/WindowProductNoticeBannerHolder;", 0);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0NLx] */
    @Override // kotlin.jvm.functions.Function2
    public final C596740NLx invoke(final Fragment p0, C606080Nj9 p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        return new C0NOU<C607190Nkw>(p0) { // from class: X.0NLx
            @Override // X.C0NL6
            public final boolean o2() {
                return true;
            }

            @Override // X.C0NL6
            public final Rect m2(int i) {
                return new Rect(0, 0, 0, 0);
            }

            @Override // X.C0NOU
            public final QIPresenter q2(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return new WindowNoticeBannerItemPresenter(fragment);
            }

            {
                Intrinsics.checkNotNullParameter(p0, "fragment");
                Context contextRequireContext = p0.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                AnonymousClass0407 anonymousClass0407 = new AnonymousClass0407(contextRequireContext);
                anonymousClass0407.setPadding(anonymousClass0407.getPaddingLeft(), C596250NKa.LIZ(16), anonymousClass0407.getPaddingRight(), C596250NKa.LIZ(12));
                super(p0, anonymousClass0407);
            }
        };
    }
}
