package com.bytedance.android.shopping.store.product.presenter.aggregate;

import X.AbstractC605080NhX;
import X.C604540Ngf;
import X.C604550Ngg;
import X.InterfaceC605120Nhb;
import X.InterfaceC605310Nhu;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECLiveStoreProductCardGroupPresenter extends AbstractC605080NhX {
    public final Lazy j;
    public final C604550Ngg k;
    public final C604540Ngf l;

    @Override // X.AbstractC605080NhX
    public final InterfaceC605310Nhu LLJLIL() {
        return this.l;
    }

    @Override // X.AbstractC605080NhX
    public final InterfaceC605120Nhb LLJLILLLLZIIL() {
        return this.k;
    }

    public final ShopAggregatePageProductViewModel LLJZ() {
        return (ShopAggregatePageProductViewModel) this.j.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Ngf] */
    public ECLiveStoreProductCardGroupPresenter(final Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 497));
        this.k = new C604550Ngg(this);
        this.l = new InterfaceC605310Nhu() { // from class: X.0Ngf
            @Override // X.InterfaceC605310Nhu
            public final void LIZ(View tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LIZIZ(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LIZJ(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LIZLLL(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJFF(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJIIIZ(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJ(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
                if (this.LIZ.LLJZ().Zk1().isPreview()) {
                    return;
                }
                JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(this.LIZ.LLJZ().Zk1().getEntranceInfo());
                if (jSONObjectLJIJI != null) {
                    jSONObjectLJIJI.optString("live_guide_store");
                }
                if (!this.LIZ.LLJZ().i.contains(item.a)) {
                    this.LIZ.LLJZ().clearEventParams();
                    ShopAggregatePageProductViewModel shopAggregatePageProductViewModelLLJZ = this.LIZ.LLJZ();
                    Map<String, String> mapLIZLLL = C604860NhB.LIZLLL(item);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("a1.b80255.c52347.d97673_i");
                    sb.append(item.w);
                    BtmItemBuilder btmItemBuilder = new BtmItemBuilder(StringBuilderCache.release(sb), null);
                    btmItemBuilder.withPageFinder(PageFinder.via(fragment));
                    shopAggregatePageProductViewModelLLJZ.doEventAction("livesdk_show_store_product", mapLIZLLL, TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI"), TuplesKt.to("author_id", this.LIZ.LLJZ().Zk1().getStoreAccountParam().getUserId()), TuplesKt.to("entrance_location", "livestore"), TuplesKt.to("store_source_page", this.LIZ.LLJZ().Zk1().getStoreSourcePage()), TuplesKt.to("store_source_method", this.LIZ.LLJZ().Zk1().getStoreSourceMethod()), TuplesKt.to("store_group_type", "live"), TuplesKt.to("source_page", "store_page"), TuplesKt.to("ecom_entrance_form", "livestore"), TuplesKt.to("store_type", "shop"), TuplesKt.to("entrance_info", this.LIZ.LLJZ().Zk1().getEntranceInfo()), TuplesKt.to("btm_id", btmItemBuilder.obtainEventBtmParams()), TuplesKt.to("bst_group_type", "live"));
                }
                this.LIZ.LLJZ().i.add(item.a);
            }

            /* JADX WARN: Removed duplicated region for block: B:70:0x02e9 A[PHI: r10
              0x02e9: PHI (r10v22 java.lang.String) = (r10v21 java.lang.String), (r10v23 java.lang.String) binds: [B:67:0x02b5, B:69:0x02e7] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC605310Nhu
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIIIIZZ(com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO r64) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1329
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C604540Ngf.LJIIIIZZ(com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO):void");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJI(StoreV2ProductItemVO item, int i) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJII(C597200NNr c597200NNr, Map map, List list, List list2) {
                C605510NiE.LIZ(c597200NNr, map, list, list2);
            }
        };
    }
}
