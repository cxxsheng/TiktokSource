package com.bytedance.android.shopping.store.home.presenter;

import X.AbstractC603220NeX;
import X.C0NS2;
import X.C598100NRd;
import X.C598120NRf;
import X.InterfaceC603750NfO;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.LiveUtil;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class AbsECShopPresenter extends QPresenter {
    public final Fragment a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 374));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(402));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 373));

    public final boolean e0() {
        return d0().i;
    }

    public final boolean T() {
        if (V() && !e0()) {
            return true;
        }
        return false;
    }

    public final boolean U() {
        if (W() && !e0()) {
            return true;
        }
        return false;
    }

    public final boolean W() {
        return d0().al1();
    }

    public final SharedPrefHelper c0() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SharedPrefHelper) value;
    }

    public final ECStoreViewModel d0() {
        return (ECStoreViewModel) this.b.getValue();
    }

    public final LifecycleOwner i0() {
        Fragment fragment = this.a;
        if (fragment == null) {
            return ECQuickUtilKt.lifecycleOwnerSafe(getQContext());
        }
        return fragment;
    }

    public final boolean isFullScreen() {
        return d0().isFullScreen();
    }

    public final boolean V() {
        if ((W() || d0().cl1()) && !e0()) {
            return true;
        }
        return false;
    }

    @Deprecated(message = "不建议使用，videoInfo赋值晚，可能会出现取不到值")
    public final boolean X() {
        if (d0().bl1() && !d0().Dl1()) {
            return true;
        }
        return false;
    }

    public final void a0() {
        Fragment fragment = this.a;
        if (fragment instanceof AbstractC603220NeX) {
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.bytedance.android.shopping.store.tabkit.TabKitFragment");
            ((AbstractC603220NeX) fragment).finish();
        }
    }

    public final DialogFragment b0() {
        Fragment parentFragment;
        Fragment fragment = this.a;
        if (fragment instanceof InterfaceC603750NfO) {
            if (fragment != null) {
                parentFragment = fragment.getParentFragment();
            } else {
                parentFragment = null;
            }
            if (!(parentFragment instanceof DialogFragment)) {
                return null;
            }
            return (DialogFragment) parentFragment;
        }
        if (!(fragment instanceof DialogFragment)) {
            return null;
        }
        return (DialogFragment) fragment;
    }

    public final Pair<Integer, Integer> Z() {
        Pair<Integer, Integer> value = d0().n4.getValue();
        if (value == null) {
            return C0NS2.LIZ(d0().f, d0().p.getValue());
        }
        return value;
    }

    public final boolean k0() {
        IEShoppingHostService iEShoppingHostService;
        if (e0() || !LiveUtil.INSTANCE.isLivePluginInstalled() || !Intrinsics.areEqual(d0().f7289t.getValue(), Boolean.FALSE) || (iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class)) == null || !Intrinsics.areEqual(iEShoppingHostService.hasLivePlayingMute(), Boolean.FALSE)) {
            return false;
        }
        return true;
    }

    public final boolean m0() {
        Pair<Integer, Integer> pair = d0().o4;
        if (pair == null || pair.getFirst().intValue() == Z().getFirst().intValue()) {
            return false;
        }
        return true;
    }

    public final boolean n0() {
        Pair<Integer, Integer> pair = d0().o4;
        if (pair == null || pair.getSecond().intValue() == Z().getSecond().intValue()) {
            return false;
        }
        return true;
    }

    public final boolean Y() {
        List<C598120NRf> listEmptyList;
        List<C598120NRf> list;
        int iIntValue;
        C598100NRd value = d0().p.getValue();
        if (value != null && (list = value.LIZIZ) != null && (iIntValue = Z().getFirst().intValue()) >= 0 && iIntValue < list.size()) {
            C598120NRf c598120NRf = list.get(iIntValue);
            List<C598120NRf> list2 = c598120NRf.LIZIZ;
            if (list2 != null && !list2.isEmpty()) {
                listEmptyList = c598120NRf.LIZIZ;
                Intrinsics.checkNotNull(listEmptyList);
            } else {
                listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(c598120NRf);
            }
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listEmptyList.size() <= 1) {
            return false;
        }
        return true;
    }

    public final boolean f0() {
        C598120NRf c598120NRf;
        C598120NRf c598120NRf2;
        ECStoreViewModel eCStoreViewModelD0;
        C598120NRf c598120NRf3;
        C598120NRf c598120NRf4;
        List<C598120NRf> list;
        ECStoreViewModel eCStoreViewModelD02;
        C598120NRf c598120NRf5;
        List<C598120NRf> list2;
        C598120NRf c598120NRf6 = d0().W;
        if ((c598120NRf6 != null && c598120NRf6.LJFF() && (eCStoreViewModelD02 = d0()) != null && (c598120NRf5 = eCStoreViewModelD02.W) != null && (list2 = c598120NRf5.LIZIZ) != null && list2.size() > 1) || ((c598120NRf = d0().W) != null && (c598120NRf2 = c598120NRf.LIZ) != null && c598120NRf2.LJFF() && (eCStoreViewModelD0 = d0()) != null && (c598120NRf3 = eCStoreViewModelD0.W) != null && (c598120NRf4 = c598120NRf3.LIZ) != null && (list = c598120NRf4.LIZIZ) != null && list.size() > 1)) {
            return true;
        }
        return false;
    }

    public AbsECShopPresenter(Fragment fragment) {
        this.a = fragment;
    }
}
