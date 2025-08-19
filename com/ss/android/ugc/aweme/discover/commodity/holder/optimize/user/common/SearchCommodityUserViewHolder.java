package com.ss.android.ugc.aweme.discover.commodity.holder.optimize.user.common;

import X.AbstractC875590YGk;
import X.C0Y11;
import X.C0YAG;
import X.C0YG4;
import X.C0YN2;
import X.C1184560gp1;
import X.C875530YGe;
import X.C875640YGp;
import X.C875680YGt;
import X.InterfaceC872300Y3t;
import X.InterfaceC872890Y6a;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.EcomInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS197S1100000_21;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchCommodityUserViewHolder extends AbstractC875590YGk implements InterfaceC872890Y6a {
    public static final /* synthetic */ int N = 0;
    public final Integer A;
    public final FrameLayout B;
    public final ViewGroup C;
    public final View D;
    public final FrameLayout E;
    public final View F;
    public final C875680YGt G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f9386J;
    public final Lazy K;
    public SearchUser L;
    public final Lazy M;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> w;
    public final a0 x;
    public final InterfaceC872300Y3t y;
    public final C0Y11 z;

    @Override // X.C0YJO, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder
    public final ScrollStateObserver m2() {
        return ((C0YAG) this.M.getValue()).h;
    }

    public final C875640YGp L2() {
        int i;
        EcomInfo eComInfo;
        EcomInfo eComInfo2;
        C875640YGp c875640YGp = new C875640YGp();
        c875640YGp.LIZ = K2(this.L);
        c875640YGp.LIZIZ = K2(this.L);
        SearchUser searchUser = this.L;
        if (searchUser != null && (eComInfo2 = searchUser.getEComInfo()) != null && eComInfo2.getShopType() == 4) {
            i = 1;
        } else {
            i = 0;
        }
        c875640YGp.LIZLLL = i ^ 1;
        SearchUser searchUser2 = this.L;
        if (searchUser2 != null && (eComInfo = searchUser2.getEComInfo()) != null) {
            eComInfo.getUserIdentity();
        }
        c875640YGp.LJ = C875530YGe.LIZ(this.L);
        return c875640YGp;
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        super.LJJII(param);
        this.G.b = param;
    }

    public static String J2(SearchUser searchUser) {
        EcomInfo eComInfo;
        if (searchUser != null && (eComInfo = searchUser.getEComInfo()) != null && eComInfo.getShopType() == 4) {
            EcomInfo eComInfo2 = searchUser.getEComInfo();
            if (eComInfo2 != null && eComInfo2.getUserIdentity() == 1) {
                return "shop_card";
            }
            return "window_card";
        }
        return "window_shop";
    }

    public static String K2(SearchUser searchUser) {
        EcomInfo eComInfo;
        if (searchUser != null && (eComInfo = searchUser.getEComInfo()) != null && eComInfo.getShopType() == 4) {
            EcomInfo eComInfo2 = searchUser.getEComInfo();
            if (eComInfo2 != null && eComInfo2.getUserIdentity() == 1) {
                return "shop_card";
            }
            return "window_card";
        }
        return "user_product_card";
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Aweme liveInfo;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        SearchUser searchUser = this.L;
        if (searchUser != null) {
            liveInfo = searchUser.getLiveInfo();
        } else {
            liveInfo = null;
        }
        C0YG4.LJIIJ(liveInfo, "show", "live", true, 0L, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("doc_type_nature", J2(this.L))), 80);
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x0473  */
    @Override // X.C0YJO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s2(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r20, int r21) {
        /*
            Method dump skipped, instructions count: 1542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.optimize.user.common.SearchCommodityUserViewHolder.s2(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SearchCommodityUserViewHolder(View itemView, Function2<? super SearchAggregateCommodity, ? super RecyclerView.ViewHolder, Unit> function2, a0 a0Var, InterfaceC872300Y3t provider, C0Y11 playVideoObserver, Integer num, String str) {
        super(itemView, str);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(playVideoObserver, "playVideoObserver");
        this.w = function2;
        this.x = a0Var;
        this.y = provider;
        this.z = playVideoObserver;
        this.A = num;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hte);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.B = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o3c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.C = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.D = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ei_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.E = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.F = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.G = new C875680YGt(function2);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.H = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS852S0100000_21(this, 284));
        this.I = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS197S1100000_21(this, str, 10));
        this.f9386J = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS852S0100000_21(this, 283));
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(this, itemView, 31));
        this.M = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS197S1100000_21(this, str, 9));
        C0YN2.LJIIJ(itemView, 16, true, true, false, false);
        if (num != null) {
            int iIntValue = num.intValue();
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundColor(C1184560gp1.LIZIZ(getContext(), R.color.__res_0x7f0600f2, iIntValue, false));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bu3).setBackgroundColor(C1184560gp1.LIZIZ(getContext(), R.color.BGPrimary, iIntValue, false));
        }
    }
}
