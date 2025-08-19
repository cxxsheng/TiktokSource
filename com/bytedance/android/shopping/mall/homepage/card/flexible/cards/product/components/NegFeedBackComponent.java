package com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components;

import X.C0N1N;
import X.C0N1P;
import X.C590980Mzt;
import X.C591310N1a;
import X.C591410N1k;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedbackView;
import com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent;
import com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItem;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class NegFeedBackComponent extends BaseComponent {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final C0N1P LJIIIIZZ;
    public View LJIIIZ;
    public Companion.ProductNegFeedBackData LJIIJ;

    public static final class Companion {

        public static final class ProductNegFeedBackData {
            public final String sceneId;
            public final BaseViewHolder viewHolder;

            private Object[] getObjects() {
                return new Object[]{this.viewHolder, this.sceneId};
            }

            public final ProductNegFeedBackData copy(BaseViewHolder viewHolder, String sceneId) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(sceneId, "sceneId");
                return new ProductNegFeedBackData(viewHolder, sceneId);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof ProductNegFeedBackData) {
                    return CheckNpe.checkEqual(((ProductNegFeedBackData) obj).getObjects(), getObjects());
                }
                return false;
            }

            public int hashCode() {
                return Objects.hash(getObjects());
            }

            public String toString() {
                return CheckNpe.toStringFormat("NegFeedBackComponent$Companion$ProductNegFeedBackData:%s,%s", getObjects());
            }

            public final String getSceneId() {
                return this.sceneId;
            }

            public final BaseViewHolder getViewHolder() {
                return this.viewHolder;
            }

            public ProductNegFeedBackData(BaseViewHolder viewHolder, String sceneId) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(sceneId, "sceneId");
                this.viewHolder = viewHolder;
                this.sceneId = sceneId;
            }
        }
    }

    @Override // X.C0N1O
    public final boolean LIZIZ() {
        return false;
    }

    @Override // com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent, X.C0N1O
    public final void LJ() {
    }

    @Override // X.C0N1O
    public final void LJFF() {
    }

    @Override // X.C0N1O
    public final String getComponentName() {
        return "FeedBack";
    }

    @Override // X.C0N1O
    public final View getView() {
        View view = this.LJIIIZ;
        if (view == null) {
            return null;
        }
        return view;
    }

    public NegFeedBackComponent(C0N1N c0n1n) {
        super(c0n1n);
        this.LJIIIIZZ = c0n1n;
    }

    @Override // com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent, X.C0N1O
    public final void updateData(Object obj) {
        super.updateData(obj);
        if ((obj instanceof Companion.ProductNegFeedBackData) && obj != null) {
            this.LJIIJ = (Companion.ProductNegFeedBackData) obj;
        }
    }

    @Override // X.C0N1O
    public final boolean LIZLLL(C590980Mzt event) {
        Companion.ProductNegFeedBackData productNegFeedBackData;
        ViewParent parent;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ(), "show_feed_back") && (productNegFeedBackData = this.LJIIJ) != null) {
            View view = this.LJIIIZ;
            ViewGroup viewGroup = null;
            if (view != null) {
                parent = view.getParent();
            } else {
                parent = null;
            }
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            }
            if (view != null && viewGroup != null) {
                FeedbackView feedbackView = new FeedbackView(view.getContext());
                int iIndexOfChild = viewGroup.indexOfChild(view);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(viewGroup, view);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
                layoutParams.width = -1;
                layoutParams.height = -1;
                viewGroup.addView(feedbackView, iIndexOfChild, layoutParams);
                BaseViewHolder viewHolder = productNegFeedBackData.getViewHolder();
                String strLIZJ = this.LJIIIIZZ.LIZJ();
                Schema schemaLJJIZ = this.LJIIIIZZ.LJJIZ();
                this.LJIIIIZZ.LIZ();
                new C591310N1a(viewHolder, feedbackView, strLIZJ, schemaLJJIZ, new ALambdaS951S0100000_14(this, 34), new ALambdaS898S0100000_14(this, 256)).LJ(new C591410N1k(productNegFeedBackData.getSceneId()));
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // X.C0N1O
    public final View LIZJ(ViewGroup parent, LayoutItem layoutItem) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutItem, "layoutItem");
        View view = new View(parent.getContext());
        BaseComponentParams params = layoutItem.getParams();
        if (params != null) {
            LJIIIZ(parent, view, params, layoutItem.getId());
        }
        this.LJIIIZ = view;
        return view;
    }
}
