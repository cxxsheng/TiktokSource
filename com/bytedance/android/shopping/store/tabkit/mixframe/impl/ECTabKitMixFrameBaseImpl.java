package com.bytedance.android.shopping.store.tabkit.mixframe.impl;

import X.C0NLA;
import X.C0NLB;
import X.C603250Nea;
import X.C603290Nee;
import X.C603390Neo;
import X.C620302Ni;
import X.InterfaceC603750NfO;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.shopping.store.tabkit.TabKitTabFragment;
import com.bytedance.android.shopping.store.tabkit.mixframe.MixFrameViewModel;
import com.bytedance.android.shopping.store.tabkit.mixframe.presenter.ECTabKitMixEnginePresenter;
import com.bytedance.android.shopping.store.tabkit.mixframe.presenter.ECTabKitMixFrameStatusPresenter;
import com.bytedance.android.shopping.store.tabkit.mixframe.presenter.ECTabKitMixRefreshPresenter;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFramePref;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class ECTabKitMixFrameBaseImpl implements C0NLB {
    public final Fragment LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    @Override // X.C0NLB
    public final void destroy() {
    }

    @Override // X.C0NLB
    public final void onHide(boolean z) {
    }

    @Override // X.C0NLB
    public final void onShow(boolean z) {
    }

    public final C603250Nea LIZLLL() {
        return (C603250Nea) this.LIZLLL.getValue();
    }

    @Override // X.C0NLB
    public final View LIZ() {
        View viewInflate = LayoutInflater.from(this.LIZIZ.requireContext()).inflate(R.layout.__res_0x7f0d0e8a, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // X.C0NLB
    public final void init() {
        Map<String, Object> mapEmptyMap;
        boolean z = true;
        if (!StringsKt__StringsKt.isBlank(LIZLLL().hl1().getBtmAB())) {
            BtmSDKWrapper.INSTANCE.registerBtmPageOnCreate(this.LIZIZ, LIZLLL().hl1().getBtmAB(), LIZLLL().hl1().getSourceBtmToken());
        }
        Bundle arguments = this.LIZIZ.getArguments();
        if (arguments == null) {
            return;
        }
        int i = arguments.getInt("tab_id");
        String string = arguments.getString("tab_api_url");
        String string2 = arguments.getString("tab_api_params");
        if (string2 == null || (mapEmptyMap = C620302Ni.LIZLLL(string2)) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        List<String> apiParamsKeyList = LIZLLL().hl1().getApiParamsKeyList();
        Integer numFl1 = LIZLLL().fl1();
        if (numFl1 == null || i != numFl1.intValue()) {
            z = false;
        }
        ((MixFrameViewModel) this.LIZJ.getValue()).Zk1(string, MapsKt__MapsKt.toMutableMap(mapEmptyMap), apiParamsKeyList, i, z, LIZLLL().D);
        C603290Nee c603290Nee = ((MixFrameViewModel) this.LIZJ.getValue()).f7283m;
        if (c603290Nee != null) {
            TabkitFramePref.recordTime$default(c603290Nee.LIZJ(i), "t_tab_init", null, 2, null);
        }
    }

    public static Fragment LIZJ(Fragment fragment) {
        Fragment fragmentRequireParentFragment = fragment.requireParentFragment();
        Intrinsics.checkNotNullExpressionValue(fragmentRequireParentFragment, "requireParentFragment(...)");
        if (!(fragmentRequireParentFragment instanceof InterfaceC603750NfO)) {
            return LIZJ(fragmentRequireParentFragment);
        }
        return fragmentRequireParentFragment;
    }

    public ECTabKitMixFrameBaseImpl(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZIZ = fragment;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 542));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 541));
    }

    @Override // X.C0NLB
    public final List<QIPresenter> LIZIZ(View rootView) {
        TabKitTabFragment tabKitTabFragment;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Fragment fragment = this.LIZIZ;
        C603390Neo c603390NeoVV = null;
        if ((fragment instanceof C0NLA) && (tabKitTabFragment = (TabKitTabFragment) fragment) != null) {
            c603390NeoVV = tabKitTabFragment.vV();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ECTabKitMixEnginePresenter(this.LIZIZ, c603390NeoVV));
        arrayList.add(new ECTabKitMixRefreshPresenter(this.LIZIZ));
        arrayList.add(new ECTabKitMixFrameStatusPresenter(this.LIZIZ));
        return arrayList;
    }
}
