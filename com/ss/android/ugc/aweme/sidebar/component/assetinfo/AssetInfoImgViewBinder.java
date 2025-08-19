package com.ss.android.ugc.aweme.sidebar.component.assetinfo;

import X.C0WY6;
import X.C0WY7;
import X.C0XF0;
import X.C829200WXz;
import X.InterfaceC828850WWq;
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
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarWalletStyle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class AssetInfoImgViewBinder extends C0XF0<C0WY6, C829200WXz> {
    public final InterfaceC828850WWq b;
    public final Lazy c;

    public AssetInfoImgViewBinder(InterfaceC828850WWq methodBridge) {
        Intrinsics.checkNotNullParameter(methodBridge, "methodBridge");
        this.b = methodBridge;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 745));
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (HomeSideBarWalletStyle.LIZ() == 1) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d159b, parent, false);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d159a, parent, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C829200WXz(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C0WY6 c0wy6) {
        List<String> listEmptyList;
        C829200WXz p0 = (C829200WXz) viewHolder;
        C0WY6 p1 = c0wy6;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        p0.getClass();
        p0.e = p1;
        DuxTextView duxTextView = p0.a;
        if (duxTextView != null) {
            duxTextView.setText(p1.LJFF());
        }
        if (p1.LIZIZ() != null) {
            if (p0.f.b.isDarkMode()) {
                listEmptyList = p1.LIZIZ().LIZ();
            } else {
                listEmptyList = p1.LIZIZ().LIZIZ();
            }
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(listEmptyList));
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        C0WY7.LIZ(lightenImageRequestBuilderLoad, "AssetInfoImgViewBinder", p0.f.b.LIZ().LIZJ);
        lightenImageRequestBuilderLoad.into(p0.b);
        lightenImageRequestBuilderLoad.placeholder(((Number) p0.f.c.getValue()).intValue());
        lightenImageRequestBuilderLoad.display();
        DuxTextView duxTextView2 = p0.d;
        if (duxTextView2 != null) {
            duxTextView2.setText(p1.LJII());
        }
        if (!TextUtils.isEmpty(p1.LJII()) && HomeSideBarWalletStyle.LIZ() != 2) {
            DuxTextView duxTextView3 = p0.d;
            if (duxTextView3 != null) {
                duxTextView3.setVisibility(0);
            }
            ViewGroup.LayoutParams layoutParams = p0.itemView.getLayoutParams();
            layoutParams.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(p0.itemView, layoutParams);
            return;
        }
        DuxTextView duxTextView4 = p0.d;
        if (duxTextView4 != null) {
            duxTextView4.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams2 = p0.itemView.getLayoutParams();
        layoutParams2.height = DuxUnitExtensionKt.dp2px(54);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(p0.itemView, layoutParams2);
    }
}
