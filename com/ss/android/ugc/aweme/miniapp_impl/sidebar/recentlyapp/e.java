package com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp;

import X.C0XF0;
import X.C0XGO;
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
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.utils.HomeSideBarImgHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS243S0300000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class e extends C0XF0<C0XGO, b> {
    public final InterfaceC829820Wa9 b;
    public final boolean c;
    public final a d;
    public final HomeSideBarImgHelper e;
    public final Lazy f;

    public interface a {
        void LIZ(C0XGO c0xgo, int i);

        void LIZJ(View view);
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d15b1, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new b(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public final class b extends RecyclerView.ViewHolder {
        public final DuxTextView a;
        public final DuxTextView b;
        public final DuxTextView c;
        public final SmartImageView d;
        public final View e;
        public final /* synthetic */ e f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e eVar, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.f = eVar;
            DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_title);
            this.a = duxTextView;
            DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_desc);
            this.b = duxTextView2;
            DuxTextView duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_button);
            this.c = duxTextView3;
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_icon);
            this.d = smartImageView;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kzi);
            this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            InterfaceC849980XFx largeModeManager = HomeSideBarServiceProxy.INSTANCE.getLargeModeManager();
            if (largeModeManager != null) {
                C850000XFz c850000XFzLJII = largeModeManager.LJII();
                largeModeManager.LIZ(duxTextView, c850000XFzLJII.LIZIZ());
                largeModeManager.LIZ(duxTextView2, c850000XFzLJII.LIZIZ());
                largeModeManager.LIZ(duxTextView3, c850000XFzLJII.LIZIZ());
                largeModeManager.LJI(c850000XFzLJII.LIZ(), smartImageView);
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c850000XFzLJII.LIZ() + 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c850000XFzLJII.LIZ() + 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
            }
        }
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C0XGO c0xgo) {
        int i;
        b holder = (b) viewHolder;
        C0XGO bean = c0xgo;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(bean, "bean");
        holder.getClass();
        Context context = holder.a.getContext();
        if (holder.f.c) {
            i = R.color.__res_0x7f060e04;
        } else {
            i = R.color.__res_0x7f060e05;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.a.getContext(), R.color.__res_0x7f060e16);
        holder.a.setText(bean.LIZIZ());
        holder.b.setText(bean.LJ());
        holder.c.setText(bean.LIZJ());
        holder.a.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        holder.b.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        holder.c.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) bean.LJI());
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.callerId(holder.toString());
        lightenImageRequestBuilderLoad.into(holder.d);
        lightenImageRequestBuilderLoad.placeholder(((Number) holder.f.f.getValue()).intValue());
        String strLJI = bean.LJI();
        if (strLJI == null) {
            strLJI = "";
        }
        lightenImageRequestBuilderLoad.LJJJJJ = new c(strLJI, "homepage_expand");
        HomeSideBarImgHelper homeSideBarImgHelper = holder.f.e;
        Intrinsics.checkNotNull(lightenImageRequestBuilderLoad);
        homeSideBarImgHelper.getClass();
        homeSideBarImgHelper.LIZ(lightenImageRequestBuilderLoad, null);
        C1258404pP.LIZJ(holder.c, new ALambdaS243S0300000_20(holder.f, bean, holder, 15));
        a aVar = this.d;
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        aVar.LIZJ(itemView);
    }

    public e(InterfaceC829820Wa9 interfaceC829820Wa9, boolean z, l callbackBridge) {
        Intrinsics.checkNotNullParameter(callbackBridge, "callbackBridge");
        this.b = interfaceC829820Wa9;
        this.c = z;
        this.d = callbackBridge;
        this.e = new HomeSideBarImgHelper(interfaceC829820Wa9, callbackBridge.LIZ);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 508));
    }
}
