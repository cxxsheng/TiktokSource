package com.bytedance.android.shopping.store.tabkit.mixframe.impl;

import X.C0NJ7;
import X.C0NKE;
import X.C0NKI;
import X.C0NKO;
import X.C0NL9;
import X.C0NLB;
import X.C596120NJn;
import X.C603250Nea;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowRefreshPresenter;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStorePresenter;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStoreSearchPresenter;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStoreViewModel;
import com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECTabKitMixFrameFollowImpl implements C0NLB {
    public final Fragment LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Map<String, String> LJ;

    @Override // X.C0NLB
    public final void destroy() {
    }

    public final C603250Nea LIZJ() {
        return (C603250Nea) this.LIZLLL.getValue();
    }

    public final C0NKE LIZLLL() {
        return (C0NKE) this.LIZJ.getValue();
    }

    @Override // X.C0NLB
    public final View LIZ() {
        View viewInflate = LayoutInflater.from(this.LIZIZ.requireContext()).inflate(R.layout.__res_0x7f0d0e8b, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0139  */
    @Override // X.C0NLB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void init() {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.tabkit.mixframe.impl.ECTabKitMixFrameFollowImpl.init():void");
    }

    @Override // X.C0NLB
    public final void onHide(boolean z) {
        C0NL9 c0nl9;
        if (z && (c0nl9 = LIZLLL().n) != null) {
            c0nl9.LIZIZ();
        }
    }

    public ECTabKitMixFrameFollowImpl(Fragment fragment) throws JSONException {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZIZ = fragment;
        C0NKI.LIZ();
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 544));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 543));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("entrance_location", "106");
        this.LJ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pass_through_api", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
    }

    @Override // X.C0NLB
    public final List<QIPresenter> LIZIZ(View rootView) {
        boolean z;
        TabKitRouterParams tabKitRouterParamsHl1;
        Integer pageModal;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        C603250Nea c603250NeaLIZJ = LIZJ();
        if (c603250NeaLIZJ != null && (tabKitRouterParamsHl1 = c603250NeaLIZJ.hl1()) != null && (pageModal = tabKitRouterParamsHl1.getPageModal()) != null && pageModal.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BaseFollowStorePresenter(C0NKE.class, this.LIZIZ));
        arrayList.add(new C596120NJn(C0NKE.class, this.LIZIZ));
        arrayList.add(new C0NKO(C0NKE.class, this.LIZIZ));
        arrayList.add(new C0NJ7(C0NKE.class, this.LIZIZ));
        arrayList.add(new BaseFollowStoreSearchPresenter(this.LIZIZ, C0NKE.class, false));
        arrayList.add(new BaseFollowRefreshPresenter(this.LIZIZ, C0NKE.class, !z));
        return arrayList;
    }

    @Override // X.C0NLB
    public final void onShow(boolean z) {
        if (z) {
            C0NL9 c0nl9 = LIZLLL().n;
            if (c0nl9 != null) {
                c0nl9.LIZJ = Long.valueOf(System.currentTimeMillis());
            }
            BaseFollowStoreViewModel.el1(LIZLLL(), LoadStatus.Initialize, this.LIZIZ.getContext(), true, null, 8);
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            Fragment fragment = this.LIZIZ;
            PageShowParams pageShowParams = new PageShowParams();
            pageShowParams.setReuse(true);
            btmSDK.onPageShow(fragment, (Boolean) null, pageShowParams);
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("", Boolean.FALSE);
            btmItemBuilder.withBtmPage(this.LIZIZ);
            LIZLLL().doEventAction("xtab_follow_page_show", TuplesKt.to("entrance_location", "follow_shop_page"), TuplesKt.to("previous_page", String.valueOf(((LinkedHashMap) LIZLLL().k).get("previous_page"))), TuplesKt.to("btm_id", btmSDK.obtainEventBtmParams(btmItemBuilder.build())));
        }
    }
}
