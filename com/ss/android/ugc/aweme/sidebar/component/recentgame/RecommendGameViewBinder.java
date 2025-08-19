package com.ss.android.ugc.aweme.sidebar.component.recentgame;

import X.C0XE8;
import X.C0XEY;
import X.C0XEZ;
import X.C0XF0;
import X.C1258404pP;
import X.InterfaceC829820Wa9;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarUiStyle;
import com.ss.android.ugc.aweme.sidebar.utils.HomeSideBarImgHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS243S0300000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class RecommendGameViewBinder extends C0XF0<C0XEY, ViewHolder> {
    public final InterfaceC829820Wa9 b;
    public final boolean c;
    public final C0XEZ d;
    public final Lazy e;

    @Override // X.C0XF0
    public final void LJFF(RecyclerView.ViewHolder viewHolder) {
        ViewHolder holder = (ViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.e.LIZIZ();
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (HomeSideBarUiStyle.LIZ()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d15b3, parent, false);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
            layoutParams.height = DuxUnitExtensionKt.dp2px(90);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d15b2, parent, false);
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
            layoutParams2.height = DuxUnitExtensionKt.dp2px(81);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams2);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new ViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public final class ViewHolder extends RecyclerView.ViewHolder {
        public final SmartImageView a;
        public final DuxTextView b;
        public final DuxTextView c;
        public C0XEY d;
        public final HomeSideBarImgHelper e;
        public final /* synthetic */ RecommendGameViewBinder f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(RecommendGameViewBinder recommendGameViewBinder, View itemView) {
            int i;
            int i2;
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.f = recommendGameViewBinder;
            this.a = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.an7);
            DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.osw);
            this.b = duxTextView;
            DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uvg);
            this.c = duxTextView2;
            this.e = new HomeSideBarImgHelper(recommendGameViewBinder.b, recommendGameViewBinder.d.getLifeCycleOwner());
            C1258404pP.LIZJ(itemView, new ALambdaS243S0300000_20(this, recommendGameViewBinder, itemView, 22));
            Context context = itemView.getContext();
            if (recommendGameViewBinder.c) {
                i = R.color.__res_0x7f060e04;
            } else {
                i = R.color.__res_0x7f060e05;
            }
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
            Context context2 = itemView.getContext();
            if (recommendGameViewBinder.c) {
                i2 = R.color.__res_0x7f060e22;
            } else {
                i2 = R.color.__res_0x7f060e23;
            }
            duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, i2));
            if (HomeSideBarUiStyle.LIZ() && recommendGameViewBinder.d.LIZ() > 0) {
                duxTextView.setMaxWidth((int) (DuxUnitExtensionKt.dp2px(recommendGameViewBinder.d.LIZ()) * 0.8369565f));
                duxTextView2.setMaxWidth((int) (DuxUnitExtensionKt.dp2px(recommendGameViewBinder.d.LIZ()) * 0.8369565f));
            }
        }
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C0XEY c0xey) {
        int iDp2px;
        ViewHolder holder = (ViewHolder) viewHolder;
        C0XEY appBean = c0xey;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(appBean, "appBean");
        holder.getClass();
        holder.d = appBean;
        holder.b.setText(appBean.LIZIZ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(": appBean.subTitle = ");
        String strLIZLLL = appBean.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "asd";
        }
        sb.append(strLIZLLL);
        StringBuilderCache.release(sb);
        if (!TextUtils.isEmpty(appBean.LIZLLL())) {
            DuxTextView duxTextView = holder.c;
            String strLIZLLL2 = appBean.LIZLLL();
            Intrinsics.checkNotNull(strLIZLLL2);
            duxTextView.setText(strLIZLLL2);
            holder.c.setVisibility(0);
            if (HomeSideBarUiStyle.LIZ()) {
                iDp2px = DuxUnitExtensionKt.dp2px(90);
            } else {
                iDp2px = DuxUnitExtensionKt.dp2px(81);
            }
        } else {
            holder.c.setVisibility(8);
            if (HomeSideBarUiStyle.LIZ()) {
                iDp2px = DuxUnitExtensionKt.dp2px(74);
            } else {
                iDp2px = DuxUnitExtensionKt.dp2px(67);
            }
        }
        View view = holder.itemView;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = iDp2px;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) appBean.LIZJ());
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.callerId(holder.toString());
        lightenImageRequestBuilderLoad.into(holder.a);
        lightenImageRequestBuilderLoad.placeholder(((Number) holder.f.e.getValue()).intValue());
        HomeSideBarImgHelper homeSideBarImgHelper = holder.e;
        Intrinsics.checkNotNull(lightenImageRequestBuilderLoad);
        homeSideBarImgHelper.getClass();
        homeSideBarImgHelper.LIZ(lightenImageRequestBuilderLoad, null);
    }

    public RecommendGameViewBinder(InterfaceC829820Wa9 interfaceC829820Wa9, boolean z, C0XE8 bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.b = interfaceC829820Wa9;
        this.c = z;
        this.d = bridge;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 762));
    }
}
