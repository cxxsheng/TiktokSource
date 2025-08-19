package com.bytedance.android.window.shop.product.presenter.hotsale;

import X.AbstractC609130No4;
import X.C607620Nld;
import X.C608530Nn6;
import X.InterfaceC608690NnM;
import X.InterfaceC609110No2;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.window.base.product.holder.WindowLayoutTypes;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowHotsaleRecommendPCGPresenter extends AbstractC609130No4 {
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final ECWindowHotsaleRecommendPCGPresenter$behaviorAdapter$1 l;

    /* renamed from: m, reason: collision with root package name */
    public final C608530Nn6 f7353m;

    @Override // X.AbstractC609130No4
    public final InterfaceC609110No2 LLJL() {
        return this.l;
    }

    @Override // X.AbstractC609130No4
    public final InterfaceC608690NnM LLJLIL() {
        return this.f7353m;
    }

    public final ECWindowViewModel LLJZ() {
        return (ECWindowViewModel) this.i.getValue();
    }

    @Override // X.AbstractC609130No4
    public final QModel LLJLLL(QModel qModel) {
        C607620Nld c607620Nld;
        if (!(qModel instanceof C607620Nld) || (c607620Nld = (C607620Nld) qModel) == null) {
            return null;
        }
        return c607620Nld.j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Nn6] */
    public ECWindowHotsaleRecommendPCGPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 811));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 812));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 810));
        this.l = new ECWindowHotsaleRecommendPCGPresenter$behaviorAdapter$1(this);
        this.f7353m = new InterfaceC608690NnM() { // from class: X.0Nn6
            @Override // X.InterfaceC608690NnM
            public final Function1<Integer, Unit> LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC608690NnM
            public final Function3<String, String, Long, Unit> LIZLLL() {
                return null;
            }

            @Override // X.InterfaceC608690NnM
            public final void LJI() {
            }

            @Override // X.InterfaceC608690NnM
            public final boolean isClickable() {
                return true;
            }

            @Override // X.InterfaceC608690NnM
            public final WindowLayoutTypes LJ() {
                return WindowLayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE;
            }

            @Override // X.InterfaceC608690NnM
            public final String LIZ() {
                return this.LIZ.LLJZ().i.getSecAuthorId();
            }

            @Override // X.InterfaceC608690NnM
            public final String LIZJ() {
                return this.LIZ.LLJZ().i.getAuthorId();
            }

            @Override // X.InterfaceC608690NnM
            public final C612570Ntc LJFF() {
                return this.LIZ.LLJZ().s;
            }

            @Override // X.InterfaceC608690NnM
            public final C1886380z4z LJII() {
                C1886380z4z.LJII.getClass();
                return C612440NtP.LJ("ec_window_hotsale_recommend_card");
            }
        };
    }
}
