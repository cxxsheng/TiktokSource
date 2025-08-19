package com.ss.android.ugc.aweme.discover.commodity.holder.optimize;

import X.AbstractViewOnClickListenerC876530YKa;
import X.C0BNZ;
import X.C0Y11;
import X.C0YK4;
import X.C0YLI;
import X.C0YMF;
import X.C0Z8X;
import X.C10838045p;
import X.C875470YFy;
import X.C877210YMq;
import X.C878160YQh;
import X.C895310Yxa;
import X.InterfaceC871950Y2k;
import X.InterfaceC872300Y3t;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.alading.video.SearchVideoItemDelegate;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.mob.ISearchCommodityMobHelper;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.GradientColor;
import com.ss.android.ugc.aweme.discover.model.InformationBackgroundColor;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchShopWindowControlInfo;
import com.ss.android.ugc.aweme.discover.model.ShoppingCart;
import com.ss.android.ugc.aweme.discover.model.ThemeGradientColor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS150S1200000_21;
import kotlin.jvm.internal.ALambdaS197S1100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes15.dex */
public class SearchLiveCommodityDoubleViewHolder extends BaseSearchLiveCommodityViewHolder {
    public static final /* synthetic */ int Q = 0;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> L;
    public final Integer M;
    public final ViewGroup N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f9382O;
    public final Lazy P;

    static {
        new C0YLI();
    }

    public void N2() {
    }

    public Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> O2() {
        return this.L;
    }

    public final void M2(SearchAggregateCommodity searchAggregateCommodity) {
        ConstraintLayout.LayoutParams layoutParams;
        float imageRatio;
        ViewGroup viewGroup = this.N;
        ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
        if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
            layoutParams = (ConstraintLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        float imageRatio2 = 1.0f;
        if (layoutParams != null) {
            Commodity commodity = searchAggregateCommodity.getCommodity();
            if (commodity != null) {
                imageRatio = commodity.getImageRatio();
            } else {
                imageRatio = 1.0f;
            }
            layoutParams.dimensionRatio = String.valueOf(imageRatio);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams2);
        Context topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            topActivity = AppContextManager.INSTANCE.getApplicationContext();
        }
        int screenWidth = (ScreenUtils.getScreenWidth(topActivity) / 2) - (ECDensityUtil.INSTANCE.getDp(Float.valueOf(8.0f)) * 2);
        Integer numValueOf = Integer.valueOf(screenWidth);
        float f = screenWidth;
        Commodity commodity2 = searchAggregateCommodity.getCommodity();
        if (commodity2 != null) {
            imageRatio2 = commodity2.getImageRatio();
        }
        this.y = new Pair<>(numValueOf, Integer.valueOf((int) (f * imageRatio2)));
    }

    public final void P2(SearchAggregateCommodity searchAggregateCommodity) throws JSONException {
        String str;
        User author;
        C878160YQh c878160YQhLIZ;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        I2();
        w2().getLiveCore().LJJIJ(true);
        String jumpDestination = null;
        ISearchCommodityMobHelper.DefaultImpls.mobClick$default(D2(), null, "cover", null, 5, null);
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null && (c878160YQhLIZ = iSearchBusinessServiceLIZIZ.LIZ()) != null) {
            c878160YQhLIZ.LIZ(LJJJIL());
        }
        searchAggregateCommodity.setButtonType("click_optimize_live");
        Long lValueOf = null;
        if (!searchAggregateCommodity.isJumpToProductDetail()) {
            SearchShopWindowControlInfo controlInfo = searchAggregateCommodity.getControlInfo();
            if (controlInfo != null) {
                jumpDestination = controlInfo.getJumpDestination();
            }
            if (!Intrinsics.areEqual(jumpDestination, "product_detail")) {
                searchAggregateCommodity.setBtmSourceToken(z2(getPosition(), searchAggregateCommodity));
                Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function2O2 = O2();
                if (function2O2 != null) {
                    function2O2.invoke(searchAggregateCommodity, this);
                    return;
                }
                return;
            }
        }
        String strZ2 = z2(getPosition(), searchAggregateCommodity);
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService != null) {
            FragmentActivity fragmentActivityI2 = i2();
            InnerContextEntity.InnerFloatExtra innerFloatExtra = new InnerContextEntity.InnerFloatExtra();
            innerFloatExtra.setRequestPage("ecom_product_detail");
            Aweme aweme = searchAggregateCommodity.getAweme();
            if (aweme != null && (author = aweme.getAuthor()) != null) {
                lValueOf = Long.valueOf(author.roomId);
            }
            innerFloatExtra.setEnterRoomId(lValueOf);
            innerFloatExtra.setMobParams(new HashMap<>());
            iLiveVideoFloatWindowService.startShowFloatInNextLifecycle(fragmentActivityI2, innerFloatExtra);
        }
        Context context = getContext();
        if (Intrinsics.areEqual(searchAggregateCommodity.getLevel(), "nature_result")) {
            str = "ec_result";
        } else {
            str = "ec_recommend";
        }
        C0YK4.LJ(context, searchAggregateCommodity, str, LJJJIL(), x2(searchAggregateCommodity), "live_cell", strZ2);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchLiveCommodityViewHolder, X.InterfaceC877010YLw
    public void LJLZ(String type, int i, final SearchAggregateCommodity searchAggregateCommodity) throws JSONException, NumberFormatException {
        String startColor;
        String endColor;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup viewGroup;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup viewGroup2;
        InformationBackgroundColor informationBackgroundColor;
        ThemeGradientColor gradientColor;
        GradientColor dark;
        InformationBackgroundColor informationBackgroundColor2;
        ThemeGradientColor gradientColor2;
        GradientColor dark2;
        InformationBackgroundColor informationBackgroundColor3;
        ThemeGradientColor gradientColor3;
        GradientColor light;
        InformationBackgroundColor informationBackgroundColor4;
        ThemeGradientColor gradientColor4;
        GradientColor light2;
        ShoppingCart shoppingCart;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        Intrinsics.checkNotNullParameter(type, "type");
        M2(searchAggregateCommodity);
        super.LJLZ(type, i, searchAggregateCommodity);
        ((CommodityContentRecommendListener) this.f9382O.getValue()).LJIIL(searchAggregateCommodity, this.D);
        Commodity commodity = searchAggregateCommodity.getCommodity();
        if (commodity != null && (shoppingCart = commodity.getShoppingCart()) != null) {
            shoppingCart.setBtmId("c6098.d97903");
        }
        C875470YFy c875470YFy = C0BNZ.g;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c875470YFy.getClass();
        C875470YFy.LIZIZ(itemView, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lvk);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.biy);
        Commodity commodity2 = searchAggregateCommodity.getCommodity();
        ViewGroup.LayoutParams layoutParams2 = null;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        layoutParams2 = null;
        if (commodity2 != null && (informationBackgroundColor4 = commodity2.getInformationBackgroundColor()) != null && (gradientColor4 = informationBackgroundColor4.getGradientColor()) != null && (light2 = gradientColor4.getLight()) != null) {
            startColor = light2.getStartColor();
        } else {
            startColor = null;
        }
        Commodity commodity3 = searchAggregateCommodity.getCommodity();
        if (commodity3 != null && (informationBackgroundColor3 = commodity3.getInformationBackgroundColor()) != null && (gradientColor3 = informationBackgroundColor3.getGradientColor()) != null && (light = gradientColor3.getLight()) != null) {
            endColor = light.getEndColor();
        } else {
            endColor = null;
        }
        if (C0Z8X.LIZ(getContext())) {
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ != null && !ecommerceServiceLIZIZ.LJJIIZ(getContext())) {
                Commodity commodity4 = searchAggregateCommodity.getCommodity();
                if (commodity4 != null && (informationBackgroundColor2 = commodity4.getInformationBackgroundColor()) != null && (gradientColor2 = informationBackgroundColor2.getGradientColor()) != null && (dark2 = gradientColor2.getDark()) != null) {
                    startColor = dark2.getStartColor();
                } else {
                    startColor = null;
                }
                Commodity commodity5 = searchAggregateCommodity.getCommodity();
                if (commodity5 != null && (informationBackgroundColor = commodity5.getInformationBackgroundColor()) != null && (gradientColor = informationBackgroundColor.getGradientColor()) != null && (dark = gradientColor.getDark()) != null) {
                    endColor = dark.getEndColor();
                } else {
                    endColor = null;
                }
            }
        }
        if (startColor != null && StringUtilsKt.isNonNullOrEmpty(startColor)) {
            z = true;
        } else {
            z = false;
        }
        if (z && endColor != null && StringUtilsKt.isNonNullOrEmpty(endColor)) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
            C0YMF c0ymf = (C0YMF) this.P.getValue();
            if (c0ymf != null && (viewGroup2 = c0ymf.LIZ) != null) {
                layoutParams = viewGroup2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            }
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.setMarginStart((int) UIUtils.dip2Px(getContext(), 8.0f));
                marginLayoutParams2.setMarginEnd((int) UIUtils.dip2Px(getContext(), 8.0f));
            }
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(startColor), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(endColor)});
            gradientDrawable.setShape(0);
            gradientDrawable.setGradientType(0);
            float fDip2Px = UIUtils.dip2Px(getContext(), 8.0f);
            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, fDip2Px, fDip2Px, fDip2Px, fDip2Px});
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
            }
        } else {
            C0YMF c0ymf2 = (C0YMF) this.P.getValue();
            if (c0ymf2 != null && (viewGroup = c0ymf2.LIZ) != null) {
                layoutParams2 = viewGroup.getLayoutParams();
            }
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.setMarginStart((int) UIUtils.dip2Px(getContext(), 4.0f));
                marginLayoutParams.setMarginEnd((int) UIUtils.dip2Px(getContext(), 4.0f));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
        }
        ((C0YMF) this.P.getValue()).LIZ.setVisibility(0);
        ((C0YMF) this.P.getValue()).LIZ(searchAggregateCommodity, LJJJIL(), true, this.M);
        M2(searchAggregateCommodity);
        SearchVideoItemDelegate searchVideoItemDelegate = this.r;
        if (searchVideoItemDelegate != null) {
            searchVideoItemDelegate.LJJLL(new InterfaceC871950Y2k() { // from class: X.0YKS
                @Override // X.InterfaceC871950Y2k
                public final void LIZ() {
                }

                @Override // X.InterfaceC871950Y2k
                public final void LIZJ() throws JSONException {
                    this.a.P2(searchAggregateCommodity);
                }

                @Override // X.InterfaceC871950Y2k
                public final void LIZIZ(C0Y88 param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }
            });
        }
        View itemView2 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView2, new AbstractViewOnClickListenerC876530YKa() { // from class: X.0YKd
            @Override // X.AbstractViewOnClickListenerC876530YKa
            public final void LIZ() throws JSONException {
                this.b.P2(searchAggregateCommodity);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SearchLiveCommodityDoubleViewHolder(View itemView, Function2<? super SearchAggregateCommodity, ? super RecyclerView.ViewHolder, Unit> function2, InterfaceC872300Y3t provider, C0Y11 playVideoObserver, a0 a0Var, Fragment fragment, Integer num, Boolean bool, String str) {
        super(itemView, function2, provider, playVideoObserver, a0Var, fragment, bool, str);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(playVideoObserver, "playVideoObserver");
        this.L = function2;
        this.M = num;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4f__res_0x7f0ac5a7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.N = viewGroup;
        this.f9382O = LazyKt__LazyJVMKt.lazy(new ALambdaS197S1100000_21(this, str, 4));
        this.P = LazyKt__LazyJVMKt.lazy(new ALambdaS150S1200000_21(itemView, this, str, 6));
        viewGroup.setOutlineProvider(new C10838045p((int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 8.0f)));
        viewGroup.setClipToOutline(true);
        this.G = true;
    }

    public /* synthetic */ SearchLiveCommodityDoubleViewHolder(View view, Function2 function2, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, Fragment fragment, Integer num, Boolean bool, String str, int i) {
        this(view, function2, interfaceC872300Y3t, c0y11, a0Var, (i & 32) != 0 ? null : fragment, (i & 64) != 0 ? null : num, (i & 128) != 0 ? Boolean.FALSE : bool, (i & 256) == 0 ? str : null);
    }
}
