package com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp;

import X.C0WY7;
import X.C0XF0;
import X.C0XGS;
import X.C1258404pP;
import X.C850000XFz;
import X.InterfaceC829820Wa9;
import X.InterfaceC849980XFx;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyUseAppsComponent;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.utils.HomeSideBarImgHelper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class RecentlyAppViewBinder extends C0XF0<C0XGS, ViewHolder> {
    public final InterfaceC829820Wa9 b;
    public final boolean c;
    public final com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.a d;
    public final Lazy e;

    public static final class a {
    }

    @Override // X.C0XF0
    public final void LJFF(RecyclerView.ViewHolder viewHolder) {
        ViewHolder holder = (ViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.g.LIZIZ();
    }

    public static int LJII(boolean z) {
        float fLIZLLL;
        HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
        InterfaceC849980XFx largeModeManager = homeSideBarServiceProxy.getLargeModeManager();
        Intrinsics.checkNotNull(largeModeManager);
        C850000XFz c850000XFzLJII = largeModeManager.LJII();
        if (homeSideBarServiceProxy.useNewStyle()) {
            fLIZLLL = c850000XFzLJII.LIZLLL() + 8;
        } else {
            fLIZLLL = 49.0f;
        }
        float fLJII = c850000XFzLJII.LJII() + 5;
        float fLJI = c850000XFzLJII.LJI() + 8.5f;
        float f = fLIZLLL + fLJII;
        if (z) {
            f += fLJI;
        }
        return MathKt__MathJVMKt.roundToInt(f);
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (HomeSideBarServiceProxy.INSTANCE.useNewStyle()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d15af, parent, false);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
            layoutParams.height = DuxUnitExtensionKt.dp2px(LJII(false));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d15ae, parent, false);
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
            layoutParams2.height = DuxUnitExtensionKt.dp2px(LJII(false));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams2);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new ViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public final class ViewHolder extends RecyclerView.ViewHolder {
        public final SmartImageView a;
        public final DuxTextView b;
        public final DuxTextView c;
        public final DuxBadgeView d;
        public final View e;
        public C0XGS f;
        public final HomeSideBarImgHelper g;
        public final /* synthetic */ RecentlyAppViewBinder h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(RecentlyAppViewBinder recentlyAppViewBinder, View itemView) {
            int i;
            int i2;
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.h = recentlyAppViewBinder;
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.an7);
            this.a = smartImageView;
            DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.osw);
            this.b = duxTextView;
            DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vmj);
            this.c = duxTextView2;
            DuxBadgeView duxBadgeView = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1rb_res_0x7f0ab47c);
            this.d = duxBadgeView;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bgg);
            this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.g = new HomeSideBarImgHelper(recentlyAppViewBinder.b, recentlyAppViewBinder.d.getLifeCycleOwner());
            C1258404pP.LIZJ(itemView, new ALambdaS493S0200000_20(recentlyAppViewBinder, this, 64));
            Context context = duxTextView.getContext();
            if (recentlyAppViewBinder.c) {
                i = R.color.__res_0x7f060e04;
            } else {
                i = R.color.__res_0x7f060e05;
            }
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
            if (duxTextView2 != null) {
                Context context2 = duxTextView2.getContext();
                if (recentlyAppViewBinder.c) {
                    i2 = R.color.__res_0x7f060e22;
                } else {
                    i2 = R.color.__res_0x7f060e23;
                }
                duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, i2));
            }
            HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
            if (homeSideBarServiceProxy.useNewStyle() && recentlyAppViewBinder.d.LIZIZ() > 0) {
                int iDp2px = DuxUnitExtensionKt.dp2px(recentlyAppViewBinder.d.LIZIZ() - 4);
                duxTextView.setMaxWidth(iDp2px);
                if (duxTextView2 != null) {
                    duxTextView2.setMaxWidth(iDp2px);
                }
            }
            duxBadgeView.setMode(3);
            InterfaceC849980XFx largeModeManager = homeSideBarServiceProxy.getLargeModeManager();
            if (largeModeManager != null) {
                C850000XFz c850000XFzLJII = largeModeManager.LJII();
                largeModeManager.LIZ(duxTextView, c850000XFzLJII.LJII());
                largeModeManager.LIZ(duxTextView2, c850000XFzLJII.LJI());
                largeModeManager.LIZLLL(duxBadgeView);
                duxBadgeView.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c850000XFzLJII.LJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                largeModeManager.LJI(c850000XFzLJII.LIZLLL(), smartImageView);
                RoundingParams roundingParams = smartImageView.getHierarchy().getRoundingParams();
                if (roundingParams != null) {
                    roundingParams.setCornersRadius(TypedValue.applyDimension(1, c850000XFzLJII.LIZJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    smartImageView.getHierarchy().setRoundingParams(roundingParams);
                }
                largeModeManager.LJFF(c850000XFzLJII.LIZJ(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
        }
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C0XGS c0xgs) {
        ViewHolder holder = (ViewHolder) viewHolder;
        C0XGS appBean = c0xgs;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(appBean, "appBean");
        holder.getClass();
        holder.f = appBean;
        holder.b.setText(appBean.LIZIZ());
        DuxTextView duxTextView = holder.c;
        if (duxTextView != null) {
            duxTextView.setText(appBean.LJI());
        }
        if (HomeSideBarServiceProxy.INSTANCE.useNewStyle()) {
            if (StringUtilsKt.isNonNullOrEmpty(appBean.LJI())) {
                ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
                holder.h.getClass();
                layoutParams.height = DuxUnitExtensionKt.dp2px(LJII(true));
            } else {
                ViewGroup.LayoutParams layoutParams2 = holder.itemView.getLayoutParams();
                holder.h.getClass();
                layoutParams2.height = DuxUnitExtensionKt.dp2px(LJII(false));
            }
        } else {
            ViewGroup.LayoutParams layoutParams3 = holder.itemView.getLayoutParams();
            holder.h.getClass();
            layoutParams3.height = DuxUnitExtensionKt.dp2px(LJII(false));
        }
        holder.d.setText(appBean.LIZJ());
        if (StringUtilsKt.isNonNullOrEmpty(appBean.LIZJ())) {
            holder.d.setVisibility(0);
            ThreadUtils.runOnUiThread(new d(holder.h, holder));
        } else {
            holder.d.hide();
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) appBean.LIZLLL());
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        C0WY7.LIZ(lightenImageRequestBuilderLoad, "RecentlyAppViewBinder", holder.h.d.LIZ().LIZJ);
        lightenImageRequestBuilderLoad.into(holder.a);
        lightenImageRequestBuilderLoad.placeholder(((Number) holder.h.e.getValue()).intValue());
        String strLIZLLL = appBean.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        lightenImageRequestBuilderLoad.LJJJJJ = new c(strLIZLLL, "sidebar_card");
        HomeSideBarImgHelper homeSideBarImgHelper = holder.g;
        Intrinsics.checkNotNull(lightenImageRequestBuilderLoad);
        homeSideBarImgHelper.getClass();
        homeSideBarImgHelper.LIZ(lightenImageRequestBuilderLoad, null);
        this.d.LJ(appBean);
        com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.a aVar = this.d;
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        aVar.LIZJ(itemView);
    }

    public RecentlyAppViewBinder(InterfaceC829820Wa9 interfaceC829820Wa9, boolean z, RecentlyUseAppsComponent.l bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.b = interfaceC829820Wa9;
        this.c = z;
        this.d = bridge;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 507));
    }
}
