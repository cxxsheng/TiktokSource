package com.bytedance.android.shopping.store.home.presenter;

import X.C0NXQ;
import X.C337620D5h;
import X.InterfaceC602060Ncf;
import X.InterfaceC602070Ncg;
import Y.AObjectS152S0100000_14;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.store.common.floatelement.StoreCartEntryConfig;
import com.bytedance.android.shopping.store.home.entity.ECShopBrandHeaderModule;
import com.bytedance.android.shopping.store.home.entity.ECShopBrandModuleInfo;
import com.bytedance.android.shopping.store.home.view.LottieAnimationViewWithPlayCount;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS539S0200000_14;

/* loaded from: classes7.dex */
public final class ECShopFloatLiveIndicatorPresenter extends ECShopAbsFloatPresenter {
    public final Lazy g;

    @Override // com.bytedance.android.shopping.store.home.presenter.ECShopAbsFloatPresenter
    public final InterfaceC602060Ncf U() {
        return new InterfaceC602060Ncf() { // from class: X.0Nc4
            @Override // X.InterfaceC602060Ncf
            public final void onHidden() {
            }

            @Override // X.InterfaceC602060Ncf
            public final void LIZ() {
                String strLJIIIIZZ;
                ECShopBrandModuleInfo eCShopBrandModuleInfo;
                List<ECShopBrandHeaderModule> moduleList;
                Object next;
                C0NXQ value = this.LIZ.b0().f7288m.getValue();
                C600670NaQ liveInfo = null;
                if (value != null && (eCShopBrandModuleInfo = value.LJIILIIL) != null && (moduleList = eCShopBrandModuleInfo.getModuleList()) != null) {
                    Iterator<T> it = moduleList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((ECShopBrandHeaderModule) next).getModuleType() == 1) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    ECShopBrandHeaderModule eCShopBrandHeaderModule = (ECShopBrandHeaderModule) next;
                    if (eCShopBrandHeaderModule != null) {
                        liveInfo = eCShopBrandHeaderModule.getLiveInfo();
                    }
                }
                ECStoreViewModel eCStoreViewModelB0 = this.LIZ.b0();
                Pair<String, String>[] pairArr = new Pair[5];
                pairArr[0] = TuplesKt.to("enter_from_merge", "store_page");
                pairArr[1] = TuplesKt.to("enter_method", "brand_shop_mini_window");
                if (liveInfo == null || (strLJIIIIZZ = liveInfo.LJIIIIZZ()) == null) {
                    strLJIIIIZZ = "";
                }
                pairArr[2] = TuplesKt.to("room_id", strLJIIIIZZ);
                pairArr[3] = TuplesKt.to("pass_through_log_data", this.LIZ.b0().pl1());
                pairArr[4] = TuplesKt.to("btm_id", "a1.b6269.c4706.d3124");
                eCStoreViewModelB0.doEventAction("livesdk_live_show", pairArr);
            }

            /* JADX WARN: Removed duplicated region for block: B:108:0x033b  */
            /* JADX WARN: Removed duplicated region for block: B:85:0x0273  */
            @Override // X.InterfaceC602060Ncf
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onClick() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 895
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C601690Nc4.onClick():void");
            }
        };
    }

    @Override // com.bytedance.android.shopping.store.home.presenter.ECShopAbsFloatPresenter
    public final InterfaceC602070Ncg V() {
        return new InterfaceC602070Ncg() { // from class: X.0Nc6
            @Override // X.InterfaceC602070Ncg
            public final void LIZJ(LottieAnimationViewWithPlayCount lottieAnimationViewWithPlayCount) {
            }

            @Override // X.InterfaceC602070Ncg
            public final C602430NdG<StoreCartEntryConfig> LJ() {
                return null;
            }

            @Override // X.InterfaceC602070Ncg
            public final void LJFF(View view) {
            }

            @Override // X.InterfaceC602070Ncg
            public final C602430NdG<Pair<Integer, Integer>> LIZ() {
                return this.LIZ.b0().n4;
            }

            @Override // X.InterfaceC602070Ncg
            public final C602430NdG<Integer> LIZIZ() {
                return this.LIZ.b0().p4;
            }

            @Override // X.InterfaceC602070Ncg
            public final C602430NdG<Float> LIZLLL() {
                return this.LIZ.b0().C1;
            }
        };
    }

    public final ECStoreViewModel b0() {
        return (ECStoreViewModel) this.g.getValue();
    }

    @Override // com.bytedance.android.shopping.store.home.presenter.ECShopAbsFloatPresenter
    public final boolean T() {
        C0NXQ value;
        ECShopBrandModuleInfo eCShopBrandModuleInfo;
        List<ECShopBrandHeaderModule> moduleList;
        if (C337620D5h.LJ(b0().y1.getValue()) < 0.95f || (value = b0().f7288m.getValue()) == null || (eCShopBrandModuleInfo = value.LJIILIIL) == null || (moduleList = eCShopBrandModuleInfo.getModuleList()) == null) {
            return false;
        }
        for (Object obj : moduleList) {
            if (((ECShopBrandHeaderModule) obj).getModuleType() == 1) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public ECShopFloatLiveIndicatorPresenter(Fragment fragment) {
        super(fragment);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(fragment, this, 89));
    }

    @Override // com.bytedance.android.shopping.store.home.presenter.ECShopAbsFloatPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) getQuery().find(R.id.g5l).view();
        lottieAnimationView.setAnimation("ec_shop_live_indicator_icon.json");
        lottieAnimationView.playAnimation();
        super.onBind(qModel);
        b0().y1.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 49), false);
    }
}
