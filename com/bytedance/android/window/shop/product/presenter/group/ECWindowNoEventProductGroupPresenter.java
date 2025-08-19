package com.bytedance.android.window.shop.product.presenter.group;

import X.InterfaceC608690NnM;
import X.InterfaceC609110No2;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.window.base.product.holder.WindowLayoutTypes;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.android.window.shop.widget.product.WindowFollowCouponTagView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowNoEventProductGroupPresenter extends ECWindowProductCardGroupPresenterBase {
    public final WindowLayoutType s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7350t;

    @Override // com.bytedance.android.window.shop.product.presenter.group.ECWindowProductCardGroupPresenterBase, X.AbstractC609130No4
    public final InterfaceC609110No2 LLJL() {
        return new InterfaceC609110No2() { // from class: X.0NnX
            @Override // X.InterfaceC609110No2
            public final void LIZIZ(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LJI(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LIZ(View tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }

            @Override // X.InterfaceC609110No2
            public final void LIZJ(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LIZLLL(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LJ(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LJFF(WindowFollowCouponTagView tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }

            @Override // X.InterfaceC609110No2
            public final void LJII(C608970Nno item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LJIIIIZZ(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LJIIIZ(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }
        };
    }

    @Override // com.bytedance.android.window.shop.product.presenter.group.ECWindowProductCardGroupPresenterBase, X.AbstractC609130No4
    public final InterfaceC608690NnM LLJLIL() {
        return new InterfaceC608690NnM() { // from class: X.0NnH
            @Override // X.InterfaceC608690NnM
            public final String LIZ() {
                return null;
            }

            @Override // X.InterfaceC608690NnM
            public final Function1<Integer, Unit> LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC608690NnM
            public final String LIZJ() {
                return null;
            }

            @Override // X.InterfaceC608690NnM
            public final Function3<String, String, Long, Unit> LIZLLL() {
                return null;
            }

            @Override // X.InterfaceC608690NnM
            public final C612570Ntc LJFF() {
                return null;
            }

            @Override // X.InterfaceC608690NnM
            public final void LJI() {
            }

            @Override // X.InterfaceC608690NnM
            public final boolean isClickable() {
                return false;
            }

            @Override // X.InterfaceC608690NnM
            public final C1886380z4z LJII() {
                C1886380z4z.LJII.getClass();
                return C612440NtP.LJ("ec_window_home_product_card");
            }

            @Override // X.InterfaceC608690NnM
            public final WindowLayoutTypes LJ() {
                int i;
                WindowLayoutType windowLayoutType = this.LIZ.s;
                if (windowLayoutType != null && (i = C608630NnG.LIZ[windowLayoutType.ordinal()]) != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            return WindowLayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return WindowLayoutTypes.RECYCLER_VIEW_ITEM_SINGLE;
                }
                return WindowLayoutTypes.RECYCLER_VIEW_ITEM_SINGLE;
            }
        };
    }

    @Override // com.bytedance.android.window.shop.product.presenter.group.ECWindowProductCardGroupPresenterBase
    public final BaseWindowTabViewModel LLLFF() {
        return (BaseWindowTabViewModel) this.f7350t.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowNoEventProductGroupPresenter(Fragment fragment, WindowLayoutType windowLayoutType) {
        super(fragment, windowLayoutType, null);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.s = windowLayoutType;
        this.f7350t = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(this, fragment, 136));
    }
}
