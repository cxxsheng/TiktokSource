package com.ss.android.ugc.aweme.detail.c2recommend;

import X.C0LMC;
import X.C1024360ced;
import X.C2207401BKt;
import android.view.View;
import com.ss.android.ugc.aweme.c2feed.exp.C2FeedSearchExp;
import com.ss.android.ugc.aweme.c2feed.exp.C2InnerRefreshSelectFix;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.ugc.aweme.FallCardStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class C2RecommendRelatedVideoDetailFragmentPanel extends C0LMC {
    public boolean C2;

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.C0LMC
    public final boolean a() {
        return super.a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2RecommendRelatedVideoDetailFragmentPanel(FeedParam params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.C2 = true;
    }

    @Override // X.C0LMC
    public final boolean LLLLLL(View view, View view2) {
        C2207401BKt c2207401BKt = C2FeedSearchExp.LIZ;
        if (((Boolean) C2FeedSearchExp.LIZLLL.getValue()).booleanValue()) {
            return false;
        }
        if (view != null) {
            view.setVisibility(8);
        }
        if (view2 != null) {
            view2.setVisibility(0);
            return true;
        }
        return true;
    }

    @Override // X.C0LMC, X.C0XH9
    public final void onRefreshResult(final List<Object> list, boolean z) throws NumberFormatException {
        IFeedViewHolder curViewHolder;
        Aweme aweme;
        FallCardStruct fallCardStruct;
        super.onRefreshResult(list, z);
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new Function0<Aweme>() { // from class: com.ss.android.ugc.aweme.detail.c2recommend.C2RecommendRelatedVideoDetailFragmentPanel$onRefreshResult$firstAweme$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Aweme invoke() {
                Object objFirstOrNull;
                List<Object> list2 = list;
                if (list2 == null || (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2)) == null || !(objFirstOrNull instanceof Aweme)) {
                    objFirstOrNull = null;
                }
                if (!(objFirstOrNull instanceof Aweme)) {
                    return null;
                }
                return (Aweme) objFirstOrNull;
            }
        });
        if (this.C2 && (list == null || list.isEmpty() || ((aweme = (Aweme) lazy.getValue()) != null && (fallCardStruct = aweme.fallCardStruct) != null && fallCardStruct.isTidy))) {
            showLoading();
        } else if (list != null && list.size() == 1 && ((Boolean) C2InnerRefreshSelectFix.LIZ.getValue()).booleanValue() && (curViewHolder = getCurViewHolder()) != null) {
            curViewHolder.onViewHolderSelected(0);
        }
        this.C2 = false;
    }
}
