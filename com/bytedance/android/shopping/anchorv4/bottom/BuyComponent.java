package com.bytedance.android.shopping.anchorv4.bottom;

import X.C01PF;
import X.C0D0C;
import X.C332270Cta;
import X.C336090Czk;
import X.InterfaceC327280ClX;
import android.app.Activity;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.model.BuyNowPreloadParams;
import com.bytedance.android.ec.model.BuyNowServiceTag;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolderKt;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import com.bytedance.android.shopping.verify.AuthUtils;
import kotlin.jvm.internal.ALambdaS328S0300000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BuyComponent {
    public final AnchorV4VM LIZ;
    public final View LIZIZ;
    public final RecyclerView LIZJ;
    public final SkuMeta LIZLLL;
    public final BuyMeta LJ;
    public final C0D0C LJFF;
    public final C01PF LJI;
    public final InterfaceC327280ClX LJII;
    public final IChainMonitor LJIIIIZZ;

    public final boolean LIZIZ() {
        AnchorV4Adapter anchorV4Adapter;
        SlcContext slcContext;
        SkuMeta skuMeta = this.LIZLLL;
        if (skuMeta != null) {
            C0D0C c0d0c = this.LJFF;
            IAction schemaSkuAction = skuMeta.getSchemaSkuAction(false, c0d0c.LJFF, c0d0c.LJI);
            if (schemaSkuAction != null) {
                RecyclerView recyclerView = this.LIZJ;
                RecyclerView.Adapter adapter = null;
                if (recyclerView != null) {
                    adapter = recyclerView.getAdapter();
                }
                if ((adapter instanceof AnchorV4Adapter) && (anchorV4Adapter = (AnchorV4Adapter) adapter) != null && (slcContext = anchorV4Adapter.I) != null) {
                    SlcBaseViewHolderKt.handleAction(slcContext, null, schemaSkuAction, this.LIZIZ, null);
                    return true;
                }
            }
        }
        return false;
    }

    public final void LIZ(BuyMeta buyMeta, boolean z) {
        boolean zLIZ;
        BuyNowPreloadParams buyNowPreloadParams;
        if (buyMeta.getUseNativeBuy()) {
            zLIZ = C336090Czk.LIZ;
        } else {
            zLIZ = C336090Czk.LIZ();
        }
        if (buyMeta.getUseNativeBuy()) {
            buyNowPreloadParams = new BuyNowPreloadParams(true, buyMeta.getShopCover(), buyMeta.getShopName(), null, buyMeta.getGoodTitleTags(), buyMeta.getGoodTitle(), null, null, new BuyNowServiceTag(buyMeta.getSubtitle(), buyMeta.getIcon(), buyMeta.getSubTitleTextColor()));
        } else {
            buyNowPreloadParams = null;
        }
        if (zLIZ && !z) {
            AuthUtils authUtils = AuthUtils.LIZ;
            C332270Cta c332270Cta = C332270Cta.LIZ;
            View view = this.LIZIZ;
            c332270Cta.getClass();
            Activity activityLIZIZ = C332270Cta.LIZIZ(view);
            long promotionSource = buyMeta.getPromotionSource();
            ALambdaS328S0300000_7 aLambdaS328S0300000_7 = new ALambdaS328S0300000_7(this, buyMeta, buyNowPreloadParams, 2);
            authUtils.getClass();
            AuthUtils.LIZ(activityLIZIZ, promotionSource, null, aLambdaS328S0300000_7);
            return;
        }
        if (LIZIZ()) {
            return;
        }
        new BuyHelper().LIZLLL(this.LIZ, buyMeta, this.LJFF, this.LJI, buyNowPreloadParams, this.LJII, null, this.LJIIIIZZ);
    }

    public BuyComponent(AnchorV4VM anchorV4VM, View theView, RecyclerView recyclerView, SkuMeta skuMeta, BuyMeta buyMeta, C0D0C buyNativeParam, C01PF buyTrackParam, InterfaceC327280ClX interfaceC327280ClX, IChainMonitor iChainMonitor) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Intrinsics.checkNotNullParameter(theView, "theView");
        Intrinsics.checkNotNullParameter(buyMeta, "buyMeta");
        Intrinsics.checkNotNullParameter(buyNativeParam, "buyNativeParam");
        Intrinsics.checkNotNullParameter(buyTrackParam, "buyTrackParam");
        this.LIZ = anchorV4VM;
        this.LIZIZ = theView;
        this.LIZJ = recyclerView;
        this.LIZLLL = skuMeta;
        this.LJ = buyMeta;
        this.LJFF = buyNativeParam;
        this.LJI = buyTrackParam;
        this.LJII = interfaceC327280ClX;
        this.LJIIIIZZ = iChainMonitor;
    }
}
