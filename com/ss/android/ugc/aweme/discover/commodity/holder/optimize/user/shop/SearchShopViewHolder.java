package com.ss.android.ugc.aweme.discover.commodity.holder.optimize.user.shop;

import X.AbstractC875590YGk;
import X.C0Y11;
import X.C0YG4;
import X.C0YN2;
import X.C1184560gp1;
import X.C239600pT;
import X.C875110YEo;
import X.C875150YEs;
import X.C875570YGi;
import X.C875580YGj;
import X.C875640YGp;
import X.C875670YGs;
import X.InterfaceC872300Y3t;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.CommodityJumpParams;
import com.ss.android.ugc.aweme.discover.model.EcomInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS150S1200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class SearchShopViewHolder extends AbstractC875590YGk implements Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> {
    public final FrameLayout A;
    public final FrameLayout B;
    public final FrameLayout C;
    public final View D;
    public final DuxTextView E;
    public final C875670YGs F;
    public final Lazy G;
    public final Lazy H;
    public final C875110YEo I;

    /* renamed from: J, reason: collision with root package name */
    public final C875580YGj f9387J;
    public final Lazy K;
    public final InterfaceC872300Y3t w;
    public final C0Y11 x;
    public final boolean y;
    public SearchUser z;

    /* JADX WARN: Removed duplicated region for block: B:185:0x05c9 A[Catch: Exception -> 0x05d0, TryCatch #0 {Exception -> 0x05d0, blocks: (B:183:0x0514, B:185:0x05c9, B:186:0x05cb), top: B:411:0x0514 }] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0aa9  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0ab6  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0b1f  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0b53  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0bb8  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0be6  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0c05  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0c1e  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0c20  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0c27  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0c3a  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0c3d  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0c56  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0c59  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void J2(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r25, com.ss.android.ugc.aweme.discover.model.SearchUser r26, int r27) {
        /*
            Method dump skipped, instructions count: 3187
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.optimize.user.shop.SearchShopViewHolder.J2(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity, com.ss.android.ugc.aweme.discover.model.SearchUser, int):void");
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        super.LJJII(param);
        getClass();
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Aweme liveInfo;
        String str;
        EcomInfo eComInfo;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        SearchUser searchUser = this.z;
        if (searchUser != null) {
            liveInfo = searchUser.getLiveInfo();
        } else {
            liveInfo = null;
        }
        SearchUser searchUser2 = this.z;
        if (searchUser2 != null && (eComInfo = searchUser2.getEComInfo()) != null && eComInfo.getShopType() == 4) {
            EcomInfo eComInfo2 = searchUser2.getEComInfo();
            if (eComInfo2 != null && eComInfo2.getUserIdentity() == 1) {
                str = "shop_card";
            } else {
                str = "window_card";
            }
        } else {
            str = "window_shop";
        }
        C0YG4.LJIIJ(liveInfo, "show", "live", true, 0L, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("doc_type_nature", str)), 80);
    }

    @Override // X.C0YJO
    public final void s2(SearchAggregateCommodity searchAggregateCommodity, int i) {
        SearchUser searchUser;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        AwemeRawAd awemeRawAd;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        List<SearchUser> users = searchAggregateCommodity.getUsers();
        if (users != null) {
            searchUser = (SearchUser) CollectionsKt___CollectionsKt.getOrNull(users, 0);
        } else {
            searchUser = null;
        }
        this.z = searchUser;
        if (searchUser != null) {
            this.itemView.setVisibility(0);
            J2(searchAggregateCommodity, searchUser, i);
        } else {
            this.itemView.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            if (this.y) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            if (i < 1) {
                int iDp2px = DuxUnitExtensionKt.dp2px(8);
                if (this.y) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                marginLayoutParams.setMargins(iDp2px, DuxUnitExtensionKt.dp2px(i3), DuxUnitExtensionKt.dp2px(8), DuxUnitExtensionKt.dp2px(i2));
            } else {
                marginLayoutParams.setMargins(DuxUnitExtensionKt.dp2px(8), DuxUnitExtensionKt.dp2px(0), DuxUnitExtensionKt.dp2px(8), DuxUnitExtensionKt.dp2px(i2));
            }
        }
        this.D.setVisibility(8);
        if (searchAggregateCommodity.getAwemeRawAd() != null && (awemeRawAd = searchAggregateCommodity.getAwemeRawAd()) != null && Intrinsics.areEqual(awemeRawAd.getShowAdLabel(), Boolean.TRUE)) {
            this.D.setVisibility(0);
            C0YN2.LJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.D, R.id.xt), 1, true, true, true, true);
            ViewGroup.LayoutParams layoutParams2 = this.itemView.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams2.setMargins(DuxUnitExtensionKt.dp2px(8), DuxUnitExtensionKt.dp2px(10), DuxUnitExtensionKt.dp2px(8), DuxUnitExtensionKt.dp2px(0));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.0YGs, kotlin.jvm.functions.Function2] */
    public SearchShopViewHolder(View itemView, a0 a0Var, InterfaceC872300Y3t provider, C0Y11 playVideoObserver, boolean z, Integer num, String str) {
        super(itemView, str);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(playVideoObserver, "playVideoObserver");
        this.w = provider;
        this.x = playVideoObserver;
        this.y = z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hte);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.A = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ei_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.B = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o3c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        FrameLayout frameLayout2 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.C = frameLayout2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.D = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r_n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.E = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        ?? r10 = new Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit>(this) { // from class: X.0YGs
            public static final /* synthetic */ int b = 0;
            public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> a;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.a = this;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Unit invoke(SearchAggregateCommodity searchAggregateCommodity, RecyclerView.ViewHolder viewHolder) {
                String str2;
                SearchAggregateCommodity searchAggregateCommodity2 = searchAggregateCommodity;
                Intrinsics.checkNotNullParameter(searchAggregateCommodity2, "searchAggregateCommodity");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                CommodityJumpParams commodityJumpParams = searchAggregateCommodity2.getCommodityJumpParams();
                if (commodityJumpParams == null) {
                    commodityJumpParams = new CommodityJumpParams();
                }
                searchAggregateCommodity2.setCommodityJumpParams(commodityJumpParams);
                if (searchAggregateCommodity2.getButtonType().length() > 0) {
                    String buttonType = searchAggregateCommodity2.getButtonType();
                    if (Intrinsics.areEqual(buttonType, "shop_window_avatar")) {
                        str2 = "others_photo";
                    } else if (Intrinsics.areEqual(buttonType, "shop_window_live_commodity_card")) {
                        str2 = "live_goods";
                    } else {
                        str2 = "live_cell";
                    }
                    commodityJumpParams.LJIIIIZZ(str2);
                }
                Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function2 = this.a;
                if (function2 != null) {
                    function2.invoke(searchAggregateCommodity2, viewHolder);
                }
                return Unit.INSTANCE;
            }
        };
        this.F = r10;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.G = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS852S0100000_21(this, 286));
        this.H = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS150S1200000_21(this, num, str, 15));
        int i = C875110YEo.A;
        C875110YEo c875110YEoLIZJ = C875150YEs.LIZJ(frameLayout2, provider, playVideoObserver, a0Var, r10, 12.0f, str);
        this.I = c875110YEoLIZJ;
        int screenWidth = (UIUtils.getScreenWidth(itemView.getContext()) - (itemView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070a10) * 2)) - (itemView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070a0f) * 2);
        C875640YGp c875640YGp = new C875640YGp();
        c875640YGp.LIZ = "shop_card";
        c875640YGp.LIZIZ = "shop_card";
        c875640YGp.LIZLLL = 0;
        c875640YGp.LIZJ = true;
        c875640YGp.LJFF = z;
        C875580YGj c875580YGjLIZJ = C875570YGi.LIZJ(frameLayout, screenWidth, c875640YGp);
        View view = c875580YGjLIZJ.LIZ;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        frameLayout.addView(c875580YGjLIZJ.LIZ);
        this.f9387J = c875580YGjLIZJ;
        this.K = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS319S0000000_21.get$arr$(199));
        if (num != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bu3).setBackgroundColor(C1184560gp1.LIZIZ(getContext(), R.color.BGPrimary, num.intValue(), false));
        }
        C0YN2.LJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bu3), 16, true, true, true, true);
        C0YN2.LJIIJ(c875580YGjLIZJ.LIZ, 10, true, true, true, true);
        c875110YEoLIZJ.w2().getLiveCore().setMute(C239600pT.LIZ());
    }
}
