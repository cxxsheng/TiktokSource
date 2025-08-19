package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C1975207hj;
import X.C19Q2;
import X.C19QS;
import X.C19QW;
import X.C19QX;
import X.C19QZ;
import X.C21577819Px;
import X.C8198032b;
import android.content.Context;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedCommonPrioritySearchBarModule;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBarVisibilityOpt;
import com.ss.ugc.aweme.FeedComponentHideCtrl;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class FeedNormalSearchBarModule extends FeedBottomBaseModule {
    public static final C19Q2 e = new Object() { // from class: X.19Q2
    };
    public final C19QW d;

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final DisplayStatus LJIL() {
        return DisplayStatus.GUEST_STATE;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        return BottomBarName.RELATED_SEARCH.getNameValue();
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJ;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.19QW] */
    public FeedNormalSearchBarModule() {
        super(-1);
        this.d = new FeedSearchBaseBarPresenter() { // from class: X.19QW
            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            static {
                new Object() { // from class: X.19Q1
                };
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter
            public final SearchBarModel LJJZ(String str) {
                int i = C21578719Qg.LJ;
                return new C21578719Qg(this.z);
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter
            public final InterfaceC20352514dc LJJZZI(Aweme aweme) {
                C21578119Qa c21578119QaLIZJ = C21578319Qc.LIZJ(aweme);
                this.Q = c21578119QaLIZJ.LIZJ;
                return c21578119QaLIZJ.LIZ;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public QIPresenter presenter() {
        if (SearchBarVisibilityOpt.LIZIZ()) {
            return this.d;
        }
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(this.d);
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final List<String> LJIJJLI(QModel qModel) {
        return C8198032b.LIZ(qModel);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJIII(QModel qModel) {
        return LJJII();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d07f1);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        boolean z;
        boolean zIsShowRelatedSearchArea;
        boolean z2;
        FeedComponentHideCtrl feedComponentHideCtrl;
        boolean z3;
        boolean zIsShowRelatedSearchArea2;
        boolean z4;
        Pair pair;
        FeedComponentHideCtrl feedComponentHideCtrl2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        boolean z5 = true;
        if (SearchBarVisibilityOpt.LIZIZ()) {
            e.getClass();
            if (Intrinsics.areEqual("homepage_hot", eventType) && (feedComponentHideCtrl2 = aweme.feedComponentHideCtrl) != null && feedComponentHideCtrl2.hideSearch) {
                Boolean bool = Boolean.FALSE;
                FeedCommonPrioritySearchBarModule.Companion.VisibilitySideEffect.Companion.getClass();
                pair = TuplesKt.to(bool, FeedCommonPrioritySearchBarModule.Companion.VisibilitySideEffect.NON_EFFECT);
            } else {
                if (!CommonAdDataBaseUtils.LJJJJL(aweme) && !CommonAdDataBaseUtils.LJJJJLI(aweme)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                boolean zLIZ = C1975207hj.LIZ(aweme);
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    zIsShowRelatedSearchArea2 = awemeRawAdLIZIZ.isShowRelatedSearchArea();
                } else {
                    zIsShowRelatedSearchArea2 = false;
                }
                if (zLIZ && !z3 && !zIsShowRelatedSearchArea2) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                boolean zLJ = C19QX.LJ(SearchBarModel.SubClassType.NORMAL, aweme, eventType);
                boolean zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isAd: ");
                sb.append(zLIZ);
                sb.append(", isDouPlus: ");
                sb.append(z3);
                sb.append(",  teenModeOn: ");
                sb.append(zIsTeenModeON);
                sb.append(", moduleClass:");
                sb.append(C19Q2.class.getName());
                CrashlyticsWrapper.log("FeedNormalSearchBar", StringBuilderCache.release(sb));
                if (!z4 || !zLJ || zIsTeenModeON) {
                    z5 = false;
                }
                pair = TuplesKt.to(Boolean.valueOf(z5), SetsKt__SetsJVMKt.setOf(FeedCommonPrioritySearchBarModule.Companion.VisibilitySideEffect.MOB_TRENDING_MASK));
            }
            if (((Set) pair.getSecond()).contains(FeedCommonPrioritySearchBarModule.Companion.VisibilitySideEffect.MOB_TRENDING_MASK)) {
                SearchBarModel.SubClassType subClassType = SearchBarModel.SubClassType.COMMON;
                C19QZ c19qzLIZIZ = C19QX.LIZIZ(subClassType, aweme);
                SearchBarModel searchBarModelLIZ = C19QX.LIZ(subClassType, aweme, eventType, c19qzLIZIZ.LIZ);
                Lazy<LruCache<String, Boolean>> lazy = SearchBarModel.LIZJ;
                C19QS.LIZIZ(searchBarModelLIZ, aweme, eventType, C19QX.LIZJ(c19qzLIZIZ.LIZ, searchBarModelLIZ));
            }
            if (!((Boolean) pair.getFirst()).booleanValue()) {
                return 8;
            }
            return 0;
        }
        if (LJIJ() == QUIModuleBusinessScene.FEED && Intrinsics.areEqual("homepage_hot", eventType) && (feedComponentHideCtrl = aweme.feedComponentHideCtrl) != null && feedComponentHideCtrl.hideSearch) {
            return 8;
        }
        if (!CommonAdDataBaseUtils.LJJJJL(aweme) && !CommonAdDataBaseUtils.LJJJJLI(aweme)) {
            z = false;
        } else {
            z = true;
        }
        boolean zLIZ2 = C1975207hj.LIZ(aweme);
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 != null) {
            zIsShowRelatedSearchArea = awemeRawAdLIZIZ2.isShowRelatedSearchArea();
        } else {
            zIsShowRelatedSearchArea = false;
        }
        if (zLIZ2 && !z && !zIsShowRelatedSearchArea) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean zLJLZ = LJLZ(SearchBarModel.SubClassType.NORMAL, aweme, eventType);
        boolean zIsTeenModeON2 = ComplianceServiceProvider.teenModeService().isTeenModeON();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isAd: ");
        sb2.append(zLIZ2);
        sb2.append(", isDouPlus: ");
        sb2.append(z);
        sb2.append(",  teenModeOn: ");
        sb2.append(zIsTeenModeON2);
        sb2.append(", moduleClass:");
        sb2.append(getClass().getName());
        CrashlyticsWrapper.log("FeedNormalSearchBar", StringBuilderCache.release(sb2));
        if (!z2 || !zLJLZ || zIsTeenModeON2) {
            return 8;
        }
        return 0;
    }
}
