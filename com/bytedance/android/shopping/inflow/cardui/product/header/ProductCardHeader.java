package com.bytedance.android.shopping.inflow.cardui.product.header;

import X.C0XNL;
import X.C1886380z4z;
import X.C342370DNo;
import X.C344330DVc;
import X.InterfaceC342360DNn;
import X.InterfaceC344340DVd;
import X.RunnableC342340DNl;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS3S0100000_7;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.ProductImageActivityStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.utils.RecyclerViewExtensionKt;
import com.bytedance.android.shopping.inflow.cardui.product.header.animation.BannerIndicatorAnimator;
import com.bytedance.android.shopping.inflow.cardui.product.header.indicator.ProductCardDotIndicator;
import com.bytedance.android.shopping.inflow.cardui.product.header.indicator.ProductCardProgressIndicator;
import com.bytedance.android.shopping.inflow.cardui.product.header.layoutmanager.SmoothScrollLayoutManager;
import com.bytedance.android.shopping.widget.banner.PrimeHorizontalRecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductCardHeader extends FrameLayout {
    public static final /* synthetic */ int n = 0;
    public final PrimeHorizontalRecyclerView a;
    public final ProductCardDotIndicator b;
    public final FrameLayout c;
    public final ProductCardProgressIndicator d;
    public final BannerIndicatorAnimator e;
    public final C342370DNo f;
    public final C344330DVc g;
    public RunnableC342340DNl h;
    public boolean i;
    public final OrientationHelper j;
    public int k;
    public InterfaceC342360DNn l;

    /* renamed from: m, reason: collision with root package name */
    public View.OnClickListener f7141m;

    public final PrimeHorizontalRecyclerView getRecyclerView() {
        return this.a;
    }

    public final int getItemCount() {
        return ((ArrayList) this.f.a).size();
    }

    public final void LIZJ() {
        if (this.d.getVisibility() == 0 && !this.i && this.k < getItemCount()) {
            this.e.LIZIZ();
        }
    }

    public final void LIZLLL() {
        BannerIndicatorAnimator bannerIndicatorAnimator = this.e;
        bannerIndicatorAnimator.LIZ().removeAllUpdateListeners();
        bannerIndicatorAnimator.LIZ().removeAllListeners();
        bannerIndicatorAnimator.LIZ().cancel();
    }

    public final int getCurrentSelected() {
        View viewFindCenterView;
        OrientationHelper orientationHelper = this.j;
        int position = 0;
        if (orientationHelper == null || (viewFindCenterView = RecyclerViewExtensionKt.findCenterView(this.a, orientationHelper, null)) == null) {
            return 0;
        }
        RecyclerView.LayoutManager layoutManager = this.a.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && layoutManager != null) {
            position = layoutManager.getPosition(viewFindCenterView);
        }
        if (position >= ((ArrayList) this.f.a).size()) {
            return ((ArrayList) this.f.a).size() - 1;
        }
        return position;
    }

    public final void setRecycledPool(RecyclerView.RecycledViewPool recycledPool) {
        Intrinsics.checkNotNullParameter(recycledPool, "recycledPool");
        this.a.setItemViewCacheSize(0);
        this.a.setRecycledViewPool(recycledPool);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.cardui.pro14.he.ProductCardHeader", "com_bytedance_android_shopping_inflow_cardui_product_header_ProductCardHeader_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    public final void LJ(float f, boolean z) {
        if (this.d.getVisibility() == 0) {
            this.d.LIZJ(f);
            if (z) {
                int i = this.k + 1;
                if (i < this.f.getItemCount() - 1) {
                    this.h = new RunnableC342340DNl(this);
                    this.a.smoothScrollToPosition(i);
                } else {
                    this.i = true;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductCardHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new BannerIndicatorAnimator(this);
        C342370DNo c342370DNo = new C342370DNo();
        this.f = c342370DNo;
        C344330DVc c344330DVc = new C344330DVc();
        this.g = c344330DVc;
        ASListenerS3S0100000_7 aSListenerS3S0100000_7 = new ASListenerS3S0100000_7(this, 42);
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 4654);
        FrameLayout.inflate(context, R.layout.__res_0x7f0d34e3, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rgo);
        PrimeHorizontalRecyclerView primeHorizontalRecyclerView = (PrimeHorizontalRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        primeHorizontalRecyclerView.setLayoutManager(new SmoothScrollLayoutManager(context));
        primeHorizontalRecyclerView.setAdapter(c342370DNo);
        c344330DVc.attachToRecyclerView(primeHorizontalRecyclerView);
        primeHorizontalRecyclerView.addOnScrollListener(aSListenerS3S0100000_7);
        this.j = OrientationHelper.createOrientationHelper(primeHorizontalRecyclerView.getLayoutManager(), 0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        this.a = primeHorizontalRecyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lqk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ProductCardDotIndicator productCardDotIndicator = (ProductCardDotIndicator) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = productCardDotIndicator;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gdu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.c = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ivj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ProductCardProgressIndicator productCardProgressIndicator = (ProductCardProgressIndicator) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.d = productCardProgressIndicator;
        c342370DNo.c = aCListenerS40S0100000_2;
        if (ECSettingKeys.getMALL_PRODUCT_INFLOW_INDICATOR_STYLE()) {
            productCardDotIndicator.setVisibility(8);
        } else {
            frameLayout.setVisibility(8);
            productCardProgressIndicator.setVisibility(8);
        }
    }

    public final void LIZIZ(InterfaceC342360DNn selectListener, View.OnClickListener imageClickListener, InterfaceC344340DVd overScrollListener) {
        Intrinsics.checkNotNullParameter(selectListener, "selectListener");
        Intrinsics.checkNotNullParameter(imageClickListener, "imageClickListener");
        Intrinsics.checkNotNullParameter(overScrollListener, "overScrollListener");
        this.l = selectListener;
        this.f7141m = imageClickListener;
        this.g.LIZ = overScrollListener;
    }

    public final void LIZ(PromotionProductStruct product, int i, boolean z, C1886380z4z c1886380z4z) {
        List<ECUrlModel> images;
        int size;
        ProductImageActivityStruct imageActivity;
        Intrinsics.checkNotNullParameter(product, "product");
        this.i = z;
        this.k = i;
        PromotionProductBaseStruct baseInfo = product.getBaseInfo();
        ECUrlModel detailFrame = null;
        if (baseInfo != null) {
            images = baseInfo.getImages();
        } else {
            images = null;
        }
        PromotionProductBaseStruct baseInfo2 = product.getBaseInfo();
        if (baseInfo2 != null && (imageActivity = baseInfo2.getImageActivity()) != null) {
            detailFrame = imageActivity.getDetailFrame();
        }
        if (c1886380z4z != null) {
            C342370DNo c342370DNo = this.f;
            c342370DNo.getClass();
            c342370DNo.d = c1886380z4z;
        }
        C342370DNo c342370DNo2 = this.f;
        c342370DNo2.b = detailFrame;
        ((ArrayList) c342370DNo2.a).clear();
        if (images != null) {
            ((ArrayList) c342370DNo2.a).addAll(images);
        }
        c342370DNo2.notifyDataSetChanged();
        if (images != null) {
            size = images.size();
        } else {
            size = 0;
        }
        this.a.scrollToPosition(i);
        if (this.b.getVisibility() == 0) {
            this.b.setup(size);
            this.b.LIZ(i, size);
        }
        if (this.d.getVisibility() == 0) {
            this.d.setup(size);
            if (i == size - 1) {
                this.d.setFillCurrent(true);
                this.i = true;
            } else {
                this.d.setFillCurrent(false);
                this.i = false;
            }
            this.d.LIZIZ(0.0f, i);
        }
    }
}
