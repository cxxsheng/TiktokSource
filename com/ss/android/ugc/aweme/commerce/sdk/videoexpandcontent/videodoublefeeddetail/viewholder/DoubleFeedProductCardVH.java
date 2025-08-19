package com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.viewholder;

import X.C1027220cjF;
import X.C1EEM;
import Y.ASListenerS3S0100000_7;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedAdapter;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.CommonCard;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.VideoDoubleFeedParam;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.DoubleFeedProductCardView;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.DoubleFeedProductFeedbackView;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DoubleFeedProductCardVH extends JediSimpleViewHolder<CommonCard> {
    public final ViewGroup a;
    public final RecyclerView b;
    public final DoubleFeedAdapter c;
    public final DoubleFeedViewModel d;
    public final CompositeDisposable e;
    public final Set<String> f;
    public Promotion g;
    public CommonCard h;
    public final Function0<Unit> i;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder, com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
    public final void attachToWindow() {
        String productId;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        super.attachToWindow();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("product_card");
        Promotion promotion = this.g;
        if (promotion != null && (promotionInfo = promotion.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        sb.append(productId);
        String strRelease = StringBuilderCache.release(sb);
        if (!this.f.contains(strRelease)) {
            this.f.add(strRelease);
            C1EEM.LJ(this.a.getContext(), "show_similar_card", String.valueOf(getAdapterPosition()), this.d, this.h);
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(CommonCard commonCard) {
        String mCurMonitorId;
        DoubleFeedProductCardView doubleFeedProductCardView;
        CommonCard item = commonCard;
        Intrinsics.checkNotNullParameter(item, "item");
        this.h = item;
        this.g = item.getProductCardInfo();
        View view = this.itemView;
        String mCurMonitorId2 = null;
        if ((view instanceof DoubleFeedProductCardView) && (doubleFeedProductCardView = (DoubleFeedProductCardView) view) != null) {
            doubleFeedProductCardView.LIZIZ(item, this.d, Integer.valueOf(getAdapterPosition()), this.b, this.c, this.i, this.e);
        }
        if (this.d.l) {
            ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
            VideoDoubleFeedParam videoDoubleFeedParam = this.d.d;
            if (videoDoubleFeedParam != null) {
                mCurMonitorId = videoDoubleFeedParam.getMCurMonitorId();
            } else {
                mCurMonitorId = null;
            }
            iCommerceServiceLIZIZ.startOrStopMetricDurationMonitor(false, mCurMonitorId, "duration");
            ICommerceService iCommerceServiceLIZIZ2 = C1027220cjF.LIZIZ();
            VideoDoubleFeedParam videoDoubleFeedParam2 = this.d.d;
            if (videoDoubleFeedParam2 != null) {
                mCurMonitorId2 = videoDoubleFeedParam2.getMCurMonitorId();
            }
            iCommerceServiceLIZIZ2.reportAndRemoveDurationMonitor(mCurMonitorId2);
            C1EEM.LIZIZ(this.d.d);
            this.d.l = false;
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(CommonCard item, int i, List list) {
        DoubleFeedProductCardView doubleFeedProductCardView;
        DoubleFeedProductFeedbackView doubleFeedProductFeedbackView;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        if (list != null && list.contains(1)) {
            View view = this.itemView;
            if ((view instanceof DoubleFeedProductCardView) && (doubleFeedProductCardView = (DoubleFeedProductCardView) view) != null && (doubleFeedProductFeedbackView = doubleFeedProductCardView.n) != null) {
                doubleFeedProductFeedbackView.LIZIZ(doubleFeedProductCardView, false);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DoubleFeedProductCardVH(ViewGroup viewGroup, RecyclerView recyclerView, DoubleFeedAdapter adapter, DoubleFeedViewModel doubleFeedVM, CompositeDisposable composite, Set<String> watchList) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(doubleFeedVM, "doubleFeedVM");
        Intrinsics.checkNotNullParameter(composite, "composite");
        Intrinsics.checkNotNullParameter(watchList, "watchList");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(new DoubleFeedProductCardView(context));
        this.a = viewGroup;
        this.b = recyclerView;
        this.c = adapter;
        this.d = doubleFeedVM;
        this.e = composite;
        this.f = watchList;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new ASListenerS3S0100000_7(this, 39));
        }
        this.i = new ALambdaS838S0100000_7(this, 1069);
    }
}
