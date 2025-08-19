package com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.presenter;

import X.C21629419e5;
import X.InterfaceC1659530tB6;
import X.InterfaceC2238708j8;
import X.InterfaceC928600aAB;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.ForwardSupportedFullFeedPagerAdapter;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FullProductFlowPageAdapter extends ForwardSupportedFullFeedPagerAdapter {
    public final Map<Integer, Boolean> Q;
    public final HashMap<Integer, View> R;
    public final Lazy S;

    public final float LJJLJLI() {
        return ((Number) this.S.getValue()).floatValue();
    }

    public final View LJJLL(int i) {
        return this.R.get(Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.ForwardSupportedFullFeedPagerAdapter, com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter, androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
        return super.getItemPosition(any);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1EYU, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) throws IllegalAccessException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(container, "container");
        Object objInstantiateItem = super.instantiateItem(container, i);
        Intrinsics.checkNotNullExpressionValue(objInstantiateItem, "instantiateItem(...)");
        View view = (View) objInstantiateItem;
        if (i == 0 || i != 1) {
            view.setTranslationY(0.0f);
        } else {
            view.setTranslationY(-LJJLJLI());
        }
        this.R.put(Integer.valueOf(i), objInstantiateItem);
        StringBuilder sb = StringBuilderCache.get();
        sb.append((char) 31532);
        sb.append(i);
        sb.append("个：");
        view.setTag(StringBuilderCache.release(sb));
        return objInstantiateItem;
    }

    @Override // X.C1EYU, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        super.destroyItem(container, i, object);
        this.R.remove(Integer.valueOf(i));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullProductFlowPageAdapter(Context context, LayoutInflater inflater, InterfaceC2238708j8<C21629419e5> listener, InterfaceC1659530tB6 feedContext, Fragment fragment, View.OnTouchListener tapTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB iHandlePlay) {
        super(context, inflater, listener, feedContext, fragment, tapTouchListener, baseFeedPageParams, iHandlePlay);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tapTouchListener, "tapTouchListener");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(iHandlePlay, "iHandlePlay");
        Boolean bool = Boolean.FALSE;
        this.Q = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(0, bool), TuplesKt.to(1, bool), TuplesKt.to(2, bool));
        this.R = new HashMap<>();
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(feedContext, 92));
    }
}
