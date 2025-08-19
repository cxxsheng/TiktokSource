package com.bytedance.locallife.aweme.groupon.container.api;

import X.C981620bXh;
import X.C981630bXi;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener;
import com.bytedance.locallife.aweme.groupon.container.api.NearbyC2HomepageScrollListener;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.ViewOffsetBehavior;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public abstract class NearbyC2HomepageScrollListener extends C981620bXh {
    public final ScrollType a;
    public AppBarLayout b;
    public AppBarStateChangeListener.State c;
    public final C981630bXi d;

    public void LLJJJIL(RecyclerView recyclerView, int i) {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ScrollType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ScrollType[] $VALUES;
        public static final ScrollType DIAMOND_SCROLL;
        public static final ScrollType FEED_SCROLL;
        public static final ScrollType PAGE_SCROLL;

        public static EnumEntries<ScrollType> getEntries() {
            return $ENTRIES;
        }

        public static ScrollType[] values() {
            return (ScrollType[]) $VALUES.clone();
        }

        static {
            ScrollType scrollType = new ScrollType("PAGE_SCROLL", 0);
            PAGE_SCROLL = scrollType;
            ScrollType scrollType2 = new ScrollType("DIAMOND_SCROLL", 1);
            DIAMOND_SCROLL = scrollType2;
            ScrollType scrollType3 = new ScrollType("FEED_SCROLL", 2);
            FEED_SCROLL = scrollType3;
            ScrollType[] scrollTypeArr = {scrollType, scrollType2, scrollType3};
            $VALUES = scrollTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(scrollTypeArr);
        }

        public static ScrollType valueOf(String str) {
            return (ScrollType) Enum.valueOf(ScrollType.class, str);
        }

        public ScrollType(String str, int i) {
        }
    }

    public void LLJJIJIL(AppBarStateChangeListener.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.c = state;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0bXi] */
    public NearbyC2HomepageScrollListener(ScrollType scrollType) {
        Intrinsics.checkNotNullParameter(scrollType, "scrollType");
        this.a = scrollType;
        this.c = AppBarStateChangeListener.State.IDLE;
        this.d = new AppBarStateChangeListener() { // from class: X.0bXi
            @Override // com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener, com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
                NearbyC2HomepageScrollListener nearbyC2HomepageScrollListener = this.b;
                nearbyC2HomepageScrollListener.b = appBarLayout;
                if (nearbyC2HomepageScrollListener.c != AppBarStateChangeListener.State.COLLAPSED || Math.abs(i) != Math.abs(appBarLayout.getTotalScrollRange())) {
                    nearbyC2HomepageScrollListener.LLJJJIL(null, Math.abs(i));
                }
                super.onOffsetChanged(appBarLayout, i);
            }

            @Override // com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener
            public final void LIZ(AppBarLayout appBarLayout, AppBarStateChangeListener.State state, int i) {
                Intrinsics.checkNotNullParameter(state, "state");
                NearbyC2HomepageScrollListener nearbyC2HomepageScrollListener = this.b;
                nearbyC2HomepageScrollListener.b = appBarLayout;
                nearbyC2HomepageScrollListener.LLJJIJIL(state);
            }
        };
    }

    @Override // X.C981620bXh, androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
    }

    @Override // X.C981620bXh, androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        ViewGroup.LayoutParams layoutParams;
        int topAndBottomOffset;
        ViewOffsetBehavior viewOffsetBehavior;
        CoordinatorLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (this.a == ScrollType.PAGE_SCROLL) {
            AppBarLayout appBarLayout = this.b;
            CoordinatorLayout.Behavior behavior = null;
            if (appBarLayout != null) {
                layoutParams = appBarLayout.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
                behavior = layoutParams2.getBehavior();
            }
            if ((behavior instanceof AppBarLayout.Behavior) && (viewOffsetBehavior = (ViewOffsetBehavior) behavior) != null) {
                topAndBottomOffset = viewOffsetBehavior.getTopAndBottomOffset();
            } else {
                topAndBottomOffset = 0;
            }
            LLJJJIL(recyclerView, Math.abs(topAndBottomOffset) + recyclerView.computeVerticalScrollOffset());
            return;
        }
        LLJJJIL(recyclerView, recyclerView.computeVerticalScrollOffset());
    }
}
