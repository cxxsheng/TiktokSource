package com.ss.android.ugc.aweme.search.cachalot.factory;

import X.AbstractC878530YRs;
import X.C0ZB3;
import X.C0ZB6;
import X.C899580ZAr;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.SearchCloudTabConfigSettings;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.search.abtest.experiment.MergeSearchCommonCardExperiment;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.monitor.CachalotEvent;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class SearchCorrectCardFactory extends AbstractC878530YRs<QueryCorrectInfo> {
    public static volatile SearchCorrectCardFactory LIZJ;
    public final String LIZIZ = "2000";

    public static SearchCorrectCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (SearchCorrectCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchCorrectCardFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LIZIZ;
    }

    /* loaded from: classes15.dex */
    public static final class CachalotCardImpl extends AbstractCachalotCard<QueryCorrectInfo> {
        public final ViewGroup e;
        public final Lazy f;
        public final Lazy g;

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public final View getView() {
            return (View) this.f.getValue();
        }

        @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public final void onAttachedToWindow() {
            StaggeredGridLayoutManager.LayoutParams layoutParams;
            super.onAttachedToWindow();
            if (this.e.getPaddingTop() > 0) {
                ViewGroup viewGroup = this.e;
                viewGroup.setPadding(viewGroup.getPaddingLeft(), 0, this.e.getPaddingRight(), this.e.getPaddingBottom());
            }
            ViewGroup.LayoutParams layoutParams2 = ((View) this.f.getValue()).getLayoutParams();
            if ((layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams2) != null) {
                layoutParams.setFullSpan(true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CachalotCardImpl(ViewGroup parent, CachalotContext context) {
            super(context);
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(context, "context");
            this.e = parent;
            this.f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS852S0100000_21(context, 867));
            this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 866));
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public final void onBindData(Object obj, JSONObject jSONObject) {
            ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenter;
            QueryCorrectInfo queryCorrectInfo = (QueryCorrectInfo) obj;
            if (queryCorrectInfo != null && jSONObject != null) {
                String str = (String) getContext().LJ(String.class, "search_keyword");
                if (str != null) {
                    C0ZB6 c0zb6 = (C0ZB6) this.g.getValue();
                    if (c0zb6 != null) {
                        c0zb6.LIZ((C0ZB3) this.f.getValue(), queryCorrectInfo, str);
                    }
                    if (queryCorrectInfo.getCorrectedLevel() == 2 && (iSearchKeywordContract$IKeywordPresenter = (ISearchKeywordContract$IKeywordPresenter) getContext().LIZLLL(ISearchKeywordContract$IKeywordPresenter.class)) != null) {
                        String correctedKeyword = queryCorrectInfo.getCorrectedKeyword();
                        if (correctedKeyword == null) {
                            correctedKeyword = "";
                        }
                        iSearchKeywordContract$IKeywordPresenter.LIZ(new C899580ZAr(str, correctedKeyword, null, 4));
                        return;
                    }
                    return;
                }
                ((C0ZB3) this.f.getValue()).LJ(queryCorrectInfo, jSONObject);
            }
        }
    }

    /* loaded from: classes15.dex */
    public static final class CachalotCardImplV1 extends SearchCommonCard<QueryCorrectInfo> {
        public final Lazy A;
        public final Lazy B;
        public final ViewGroup z;

        @Override // com.ss.ugc.android.cachalot.api.IContainerGetter
        public final Object getContainer() {
            return this;
        }

        @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard
        /* renamed from: LJLJJL, reason: merged with bridge method [inline-methods] */
        public final C0ZB3 LJJLIIJ() {
            return (C0ZB3) this.A.getValue();
        }

        @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public final void onAttachedToWindow() {
            StaggeredGridLayoutManager.LayoutParams layoutParams;
            super.onAttachedToWindow();
            if (this.z.getPaddingTop() > 0) {
                ViewGroup viewGroup = this.z;
                viewGroup.setPadding(viewGroup.getPaddingLeft(), 0, this.z.getPaddingRight(), this.z.getPaddingBottom());
            }
            ViewGroup.LayoutParams layoutParams2 = LJJLIIJ().getLayoutParams();
            if ((layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams2) != null) {
                layoutParams.setFullSpan(true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CachalotCardImplV1(ViewGroup parent, CachalotContext context) {
            super(parent, context);
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(context, "context");
            this.z = parent;
            this.A = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS852S0100000_21(context, 869));
            this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 868));
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public final void onBindData(Object obj, JSONObject jSONObject) {
            ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenter;
            QueryCorrectInfo queryCorrectInfo = (QueryCorrectInfo) obj;
            if (queryCorrectInfo != null && jSONObject != null) {
                String str = (String) getContext().LJ(String.class, "search_keyword");
                String str2 = "";
                if (str != null && !queryCorrectInfo.useOriginQuery) {
                    C0ZB6 c0zb6 = (C0ZB6) this.B.getValue();
                    if (c0zb6 != null) {
                        c0zb6.LIZ(LJJLIIJ(), queryCorrectInfo, str);
                    }
                    if (queryCorrectInfo.getCorrectedLevel() == 2 && (iSearchKeywordContract$IKeywordPresenter = (ISearchKeywordContract$IKeywordPresenter) getContext().LIZLLL(ISearchKeywordContract$IKeywordPresenter.class)) != null) {
                        String correctedKeyword = queryCorrectInfo.getCorrectedKeyword();
                        if (correctedKeyword != null) {
                            str2 = correctedKeyword;
                        }
                        iSearchKeywordContract$IKeywordPresenter.LIZ(new C899580ZAr(str, str2, null, 4));
                        return;
                    }
                    return;
                }
                if (queryCorrectInfo.useOriginQuery) {
                    C0ZB3 c0zb3LJJLIIJ = LJJLIIJ();
                    String originQuery = queryCorrectInfo.getOriginQuery();
                    if (originQuery != null) {
                        str2 = originQuery;
                    }
                    c0zb3LJJLIIJ.LIZ(queryCorrectInfo, str2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0zb3LJJLIIJ.getContext(), R.color.TextPrimary), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0zb3LJJLIIJ.getContext(), R.color.__res_0x7f0601f2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0zb3LJJLIIJ.getContext(), R.color.__res_0x7f0601f2));
                    return;
                }
                LJJLIIJ().LJ(queryCorrectInfo, jSONObject);
            }
        }

        @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, X.AbstractC887460Ykv, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public final void onBindFinish(CachalotEvent cachalotEvent, FeedStructModel model, Object obj) {
            QueryCorrectInfo queryCorrectInfo = (QueryCorrectInfo) obj;
            Intrinsics.checkNotNullParameter(cachalotEvent, "cachalotEvent");
            Intrinsics.checkNotNullParameter(model, "model");
            super.onBindFinish(cachalotEvent, model, queryCorrectInfo);
            if (queryCorrectInfo != null) {
                if (!queryCorrectInfo.isShouldShowDividerLine()) {
                    LJJLIIJ().LJII(false);
                    if (queryCorrectInfo == null) {
                        return;
                    }
                }
                String backgroundColor = queryCorrectInfo.getBackgroundColor();
                if (backgroundColor != null) {
                    LJJLIIJ().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(backgroundColor));
                }
            }
        }
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (MergeSearchCommonCardExperiment.LIZIZ && SearchCloudTabConfigSettings.LIZLLL(cachalotContext)) {
            return new CachalotCardImplV1(parent, cachalotContext);
        }
        return new CachalotCardImpl(parent, cachalotContext);
    }
}
