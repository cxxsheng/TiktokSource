package com.bytedance.android.shopping.store.hybridproduct.presenter;

import X.C602980Ne9;
import X.C602990NeA;
import X.C605970Niy;
import Y.ACListenerS0S1200000_2;
import Y.ACListenerS29S1100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.font.ECFontHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.recommend.widget.FixedItemSizeLinearLayout;
import com.bytedance.android.shopping.store.recommend.widget.PriceTagView;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopDymallRecommendPresenter extends QFragmentPresenter {
    public final CardView a;
    public final Lazy b;
    public LinearLayout c;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        StoreV2ProductItemVO storeV2ProductItemVO;
        String firstUrl;
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.bytedance.android.shopping.store.recommend.vo.DymallRecommendVO");
        C602990NeA c602990NeA = (C602990NeA) qModel;
        LinearLayout linearLayout = (LinearLayout) getQuery().find(R.id.g02).view();
        this.c = linearLayout;
        String str = c602990NeA.c;
        if (str != null) {
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llEnterDyMall");
                linearLayout = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS29S1100000_2(this, str, 8));
        }
        String str2 = c602990NeA.d;
        if (str2 != null) {
            LinearLayout linearLayout2 = this.c;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llEnterDyMall");
                linearLayout2 = null;
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.gy4)).setText(str2);
        }
        CardView cardView = this.a;
        GenericDraweeView genericDraweeView = (GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cardView, R.id.x8b);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cardView, R.id.g84);
        ECUrlModel eCUrlModel = c602990NeA.f;
        boolean z = true;
        if (eCUrlModel != null && (firstUrl = eCUrlModel.getFirstUrl()) != null && firstUrl.length() > 0) {
            Intrinsics.checkNotNull(genericDraweeView);
            ExtensionsKt.visible(genericDraweeView);
            ECUrlModel eCUrlModel2 = c602990NeA.f;
            Intrinsics.checkNotNull(eCUrlModel2);
            ImageHelper.LIZIZ(genericDraweeView, eCUrlModel2, null, null, null, null, null);
            Intrinsics.checkNotNull(textView);
            ExtensionsKt.gone(textView);
        } else {
            String str3 = c602990NeA.a;
            if (str3 != null && str3.length() > 0) {
                textView.setText(c602990NeA.a);
                Intrinsics.checkNotNull(textView);
                ExtensionsKt.visible(textView);
                Intrinsics.checkNotNull(genericDraweeView);
                ExtensionsKt.gone(genericDraweeView);
            }
        }
        String str4 = c602990NeA.e;
        if (str4 != null) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cardView, R.id.g85)).setText(str4);
        }
        ECUrlModel eCUrlModel3 = c602990NeA.g;
        if (eCUrlModel3 != null) {
            GenericDraweeView genericDraweeView2 = (GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cardView, R.id.x8a);
            Intrinsics.checkNotNull(genericDraweeView2);
            ImageHelper.LIZIZ(genericDraweeView2, eCUrlModel3, null, null, null, null, null);
        }
        List<? extends StoreV2ProductItemVO> list = c602990NeA.b;
        if (list != null && !list.isEmpty()) {
            z = false;
        }
        if (!z) {
            List<? extends StoreV2ProductItemVO> list2 = c602990NeA.b;
            Intrinsics.checkNotNull(list2);
            int size = list2.size();
            FixedItemSizeLinearLayout fixedItemSizeLinearLayout = (FixedItemSizeLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cardView, R.id.g_c_res_0x7f0a32b1);
            fixedItemSizeLinearLayout.setItemCount(size);
            List<? extends StoreV2ProductItemVO> list3 = c602990NeA.b;
            Intrinsics.checkNotNull(list3);
            int size2 = list3.size();
            for (int i = 0; i < size2; i++) {
                List<? extends StoreV2ProductItemVO> list4 = c602990NeA.b;
                if (list4 != null) {
                    storeV2ProductItemVO = list4.get(i);
                } else {
                    storeV2ProductItemVO = null;
                }
                Intrinsics.checkNotNull(fixedItemSizeLinearLayout);
                View viewInflate = LayoutInflater.from(fixedItemSizeLinearLayout.getContext()).inflate(R.layout.__res_0x7f0d0eb5, (ViewGroup) null);
                GenericDraweeView genericDraweeView3 = (GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.g_u_res_0x7f0a32c3);
                PriceTagView priceTagView = (PriceTagView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.g_t_res_0x7f0a32c2);
                if (storeV2ProductItemVO != null) {
                    String str5 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) storeV2ProductItemVO.f);
                    if (str5 != null) {
                        ECFrescoHelper.bindImage(genericDraweeView3, str5, genericDraweeView3.getWidth(), genericDraweeView3.getHeight());
                    }
                    priceTagView.setVisibility(0);
                    priceTagView.setPrice(storeV2ProductItemVO.j);
                    ECFontHelper.LIZ.getClass();
                    priceTagView.setTypeface(ECFontHelper.LIZIZ("DouyinNumberABC", 400, false));
                }
                fixedItemSizeLinearLayout.addView(viewInflate);
                Intrinsics.checkNotNull(viewInflate);
                String str6 = c602990NeA.c;
                if (str6 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS0S1200000_2(this, storeV2ProductItemVO, str6, 8));
                }
                if (storeV2ProductItemVO != null) {
                    storeV2ProductItemVO.w = i;
                    BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b6269.c9472.d5346", Boolean.FALSE);
                    btmItemBuilder.withPageFinder(PageFinder.via(getFragment()));
                    C602980Ne9 c602980Ne9 = (C602980Ne9) this.b.getValue();
                    c602980Ne9.getClass();
                    c602980Ne9.LIZIZ(storeV2ProductItemVO, "show_product", btmItemBuilder);
                }
            }
        }
        BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder("a1.b6269.c9472.d0825", Boolean.FALSE);
        btmItemBuilder2.withPageFinder(PageFinder.via(getFragment()));
        C602980Ne9 c602980Ne92 = (C602980Ne9) this.b.getValue();
        c602980Ne92.getClass();
        c602980Ne92.LIZ("show_order_entrance", false, "", btmItemBuilder2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopDymallRecommendPresenter(Fragment fragment, CardView rootView) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 450));
    }

    public final void LLJJL(String str, StoreV2ProductItemVO storeV2ProductItemVO) {
        String str2;
        String str3;
        String str4;
        if (storeV2ProductItemVO == null) {
            str2 = "a1.b6269.c9472.d0825";
        } else {
            str2 = "a1.b6269.c9472.d5346";
        }
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str2, null);
        btmItemBuilder.withPageFinder(PageFinder.via(getFragment()));
        if (storeV2ProductItemVO != null && (str4 = storeV2ProductItemVO.p) != null) {
            str = str4;
        }
        PageFinder pageFinderVia = PageFinder.via(getFragment());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        String strLIZ = C605970Niy.LIZ(null, pageFinderVia, str, str2);
        if (strLIZ == null) {
            return;
        }
        if (storeV2ProductItemVO != null) {
            C602980Ne9 c602980Ne9 = (C602980Ne9) this.b.getValue();
            c602980Ne9.getClass();
            c602980Ne9.LIZIZ(storeV2ProductItemVO, "click_product", btmItemBuilder);
        }
        ECRouterService eCRouterService = ECRouterService.INSTANCE;
        QContext qContext = getQContext();
        FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
        if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
            fragmentActivityFindFragmentActivity = qContext.activity();
        }
        eCRouterService.openSchema(fragmentActivityFindFragmentActivity, strLIZ);
        C602980Ne9 c602980Ne92 = (C602980Ne9) this.b.getValue();
        if (storeV2ProductItemVO == null) {
            str3 = "102";
        } else {
            str3 = "101";
        }
        c602980Ne92.getClass();
        c602980Ne92.LIZ("click_order_entrance", true, str3, btmItemBuilder);
    }
}
