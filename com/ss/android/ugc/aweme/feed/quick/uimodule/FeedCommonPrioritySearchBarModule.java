package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C1701650uH2;
import X.C1975207hj;
import X.C19QQ;
import X.C19QS;
import X.C19QX;
import X.C19QY;
import X.C19QZ;
import X.C21578319Qc;
import X.C21579119Qk;
import X.C8198032b;
import X.InterfaceC1659530tB6;
import android.app.Activity;
import android.content.Context;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchGuideBarService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.bottombar.impl.SearchGuideBarServiceImpl;
import com.ss.android.ugc.aweme.feed.experiment.FeedSearchBarPuredDismissAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.CommonPrioritySearchBarModel;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAppBannerClientFrequencyExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBarVisibilityOpt;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBottomBarShowSwitchAB;
import com.ss.android.ugc.aweme.search.model.GuideBarClientFrequencyManager;
import com.ss.ugc.aweme.FeedComponentHideCtrl;
import com.ss.ugc.aweme.SuggestWords;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class FeedCommonPrioritySearchBarModule extends FeedBottomBaseModule {
    public static final /* synthetic */ int h = 0;
    public final C19QY d;
    public int e;
    public String f;
    public boolean g;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedCommonPrioritySearchBarModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final DisplayStatus LJIL() {
        return DisplayStatus.GUEST_STATE;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        return BottomBarName.RELATED_SEARCH.getNameValue();
    }

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class VisibilitySideEffect {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ VisibilitySideEffect[] $VALUES;
            public static final C19QQ Companion;
            public static final VisibilitySideEffect EMPTY;
            public static final VisibilitySideEffect MOB_TRENDING_MASK;
            public static final Set<VisibilitySideEffect> NON_EFFECT;
            public static final VisibilitySideEffect PURE_DISMISS;
            public static final VisibilitySideEffect TRENDING_WORD_SHOW_FAIL;

            public static EnumEntries<VisibilitySideEffect> getEntries() {
                return $ENTRIES;
            }

            public static VisibilitySideEffect[] values() {
                return (VisibilitySideEffect[]) $VALUES.clone();
            }

            /* JADX WARN: Type inference failed for: r0v7, types: [X.19QQ] */
            static {
                VisibilitySideEffect visibilitySideEffect = new VisibilitySideEffect("EMPTY", 0);
                EMPTY = visibilitySideEffect;
                VisibilitySideEffect visibilitySideEffect2 = new VisibilitySideEffect("PURE_DISMISS", 1);
                PURE_DISMISS = visibilitySideEffect2;
                VisibilitySideEffect visibilitySideEffect3 = new VisibilitySideEffect("TRENDING_WORD_SHOW_FAIL", 2);
                TRENDING_WORD_SHOW_FAIL = visibilitySideEffect3;
                VisibilitySideEffect visibilitySideEffect4 = new VisibilitySideEffect("MOB_TRENDING_MASK", 3);
                MOB_TRENDING_MASK = visibilitySideEffect4;
                VisibilitySideEffect[] visibilitySideEffectArr = {visibilitySideEffect, visibilitySideEffect2, visibilitySideEffect3, visibilitySideEffect4};
                $VALUES = visibilitySideEffectArr;
                $ENTRIES = EnumEntriesKt.enumEntries(visibilitySideEffectArr);
                Companion = new Object() { // from class: X.19QQ
                };
                NON_EFFECT = SetsKt__SetsKt.emptySet();
            }

            public static VisibilitySideEffect valueOf(String str) {
                return (VisibilitySideEffect) Enum.valueOf(VisibilitySideEffect.class, str);
            }

            public VisibilitySideEffect(String str, int i) {
            }
        }

        public static boolean LIZLLL(VideoItemParams model) {
            Activity activityP;
            Pair pairLIZJ;
            Intrinsics.checkNotNullParameter(model, "model");
            Aweme aweme = model.getAweme();
            if (aweme == null) {
                Boolean bool = Boolean.FALSE;
                VisibilitySideEffect.Companion.getClass();
                pairLIZJ = TuplesKt.to(bool, VisibilitySideEffect.NON_EFFECT);
            } else {
                String eventType = model.getEventType();
                if (eventType == null) {
                    Boolean bool2 = Boolean.FALSE;
                    VisibilitySideEffect.Companion.getClass();
                    pairLIZJ = TuplesKt.to(bool2, VisibilitySideEffect.NON_EFFECT);
                } else {
                    InterfaceC1659530tB6 interfaceC1659530tB6 = model.mFeedContext;
                    if (interfaceC1659530tB6 != null) {
                        activityP = interfaceC1659530tB6.getActivityP();
                    } else {
                        activityP = null;
                    }
                    pairLIZJ = LIZJ(activityP, aweme, model, eventType);
                }
            }
            return ((Boolean) pairLIZJ.getFirst()).booleanValue();
        }

        public static Pair LIZ(Aweme aweme, String str) {
            SuggestWords suggestWords;
            FeedComponentHideCtrl feedComponentHideCtrl;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            BottomBarInfo bottomBarInfoLIZIZ = C21578319Qc.LIZIZ(aweme);
            if (bottomBarInfoLIZIZ != null && 3 == bottomBarInfoLIZIZ.viewType) {
                if (Intrinsics.areEqual("homepage_hot", str) && (feedComponentHideCtrl = aweme.feedComponentHideCtrl) != null && feedComponentHideCtrl.hideSearch) {
                    Boolean bool = Boolean.TRUE;
                    VisibilitySideEffect.Companion.getClass();
                    return TuplesKt.to(bool, VisibilitySideEffect.NON_EFFECT);
                }
                if (SearchBottomBarShowSwitchAB.LIZ() && Intrinsics.areEqual("general_search", str) && (suggestWords = aweme.getSuggestWords()) != null && suggestWords.disableDisplayBarInner == 1) {
                    Boolean bool2 = Boolean.TRUE;
                    VisibilitySideEffect.Companion.getClass();
                    return TuplesKt.to(bool2, VisibilitySideEffect.NON_EFFECT);
                }
                Boolean bool3 = Boolean.FALSE;
                VisibilitySideEffect.Companion.getClass();
                return TuplesKt.to(bool3, VisibilitySideEffect.NON_EFFECT);
            }
            Boolean bool4 = Boolean.TRUE;
            VisibilitySideEffect.Companion.getClass();
            return TuplesKt.to(bool4, VisibilitySideEffect.NON_EFFECT);
        }

        public static Pair LIZIZ(Context context, Aweme aweme, String eventType) {
            Activity activity;
            ISearchGuideBarService iSearchGuideBarServiceLIZIZ;
            boolean zLIZ;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            if (!((Boolean) SearchAppBannerClientFrequencyExperiment.LIZ.getValue()).booleanValue()) {
                Boolean bool = Boolean.TRUE;
                VisibilitySideEffect.Companion.getClass();
                return TuplesKt.to(bool, VisibilitySideEffect.NON_EFFECT);
            }
            if (!Intrinsics.areEqual(eventType, "general_search") && !Intrinsics.areEqual(eventType, "search_result")) {
                Boolean bool2 = Boolean.TRUE;
                VisibilitySideEffect.Companion.getClass();
                return TuplesKt.to(bool2, VisibilitySideEffect.NON_EFFECT);
            }
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                String aid = aweme.getAid();
                if (aid == null) {
                    Boolean bool3 = Boolean.TRUE;
                    VisibilitySideEffect.Companion.getClass();
                    return TuplesKt.to(bool3, VisibilitySideEffect.NON_EFFECT);
                }
                int iLIZ = C21578319Qc.LIZ(aweme);
                Lazy lazy = GuideBarClientFrequencyManager.LIZ;
                boolean z = false;
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchGuideBarService.class, false);
                if (serviceFromMap != null) {
                    iSearchGuideBarServiceLIZIZ = (ISearchGuideBarService) serviceFromMap;
                } else {
                    iSearchGuideBarServiceLIZIZ = SearchGuideBarServiceImpl.LIZIZ();
                }
                if (iSearchGuideBarServiceLIZIZ != null) {
                    zLIZ = iSearchGuideBarServiceLIZIZ.LIZ(activity, aweme);
                } else {
                    zLIZ = false;
                }
                boolean zLIZ2 = GuideBarClientFrequencyManager.LIZ(iLIZ, aid, true);
                if (zLIZ && zLIZ2) {
                    z = true;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("interceptRelateSearchBar: SearchBar final show =");
                boolean z2 = true ^ z;
                sb.append(z2);
                StringBuilderCache.release(sb);
                Boolean boolValueOf = Boolean.valueOf(z2);
                VisibilitySideEffect.Companion.getClass();
                return TuplesKt.to(boolValueOf, VisibilitySideEffect.NON_EFFECT);
            }
            Boolean bool4 = Boolean.TRUE;
            VisibilitySideEffect.Companion.getClass();
            return TuplesKt.to(bool4, VisibilitySideEffect.NON_EFFECT);
        }

        public static Pair LIZJ(Context context, Aweme aweme, VideoItemParams params, String eventType) {
            boolean z;
            boolean zIsShowRelatedSearchArea;
            boolean z2;
            Pair pair;
            BottomBarInfo bottomBarInfoLIZIZ;
            String string;
            List<BottomBarInfo> list;
            Object objFirstOrNull;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Intrinsics.checkNotNullParameter(params, "params");
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            boolean z3 = true;
            if (FeedSearchBarPuredDismissAB.LIZ(aweme, Boolean.FALSE) && (bottomBarInfoLIZIZ = C21578319Qc.LIZIZ(aweme)) != null && 3 == bottomBarInfoLIZIZ.viewType) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("visibility: 命中底 bar 纯净模式, 且是搜索底 bar, param:");
                Aweme aweme2 = params.getAweme();
                if (aweme2 != null && (list = aweme2.commonBarInfo) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list)) != null) {
                    string = objFirstOrNull.toString();
                } else {
                    string = null;
                }
                sb.append(string);
                StringBuilderCache.release(sb);
                linkedHashSet.add(VisibilitySideEffect.PURE_DISMISS);
                return TuplesKt.to(Boolean.TRUE, linkedHashSet);
            }
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Pair pairLIZ = LIZ(aweme, eventType);
            linkedHashSet2.addAll((Collection) pairLIZ.getSecond());
            if (((Boolean) pairLIZ.getFirst()).booleanValue()) {
                pair = TuplesKt.to(Boolean.FALSE, linkedHashSet2);
            } else {
                LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                if (!CommonAdDataBaseUtils.LJJJJL(aweme) && !CommonAdDataBaseUtils.LJJJJLI(aweme)) {
                    z = false;
                } else {
                    z = true;
                }
                boolean zLIZ = C1975207hj.LIZ(aweme);
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    zIsShowRelatedSearchArea = awemeRawAdLIZIZ.isShowRelatedSearchArea();
                } else {
                    zIsShowRelatedSearchArea = false;
                }
                if (zLIZ && !z && !zIsShowRelatedSearchArea) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean zLJ = C19QX.LJ(SearchBarModel.SubClassType.COMMON, aweme, eventType);
                linkedHashSet3.add(VisibilitySideEffect.MOB_TRENDING_MASK);
                boolean zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("isAd: ");
                sb2.append(zLIZ);
                sb2.append(", isDouPlus: ");
                sb2.append(z);
                sb2.append(",  teenModeOn: ");
                sb2.append(zIsTeenModeON);
                sb2.append(", moduleClass:");
                sb2.append(Companion.class.getName());
                CrashlyticsWrapper.log("FeedCommonSearchBar", StringBuilderCache.release(sb2));
                if (!z2 || !zLJ || zIsTeenModeON) {
                    z3 = false;
                }
                Pair pair2 = TuplesKt.to(Boolean.valueOf(z3), linkedHashSet3);
                linkedHashSet2.addAll((Collection) pair2.getSecond());
                if (!((Boolean) pair2.getFirst()).booleanValue()) {
                    pair = TuplesKt.to(Boolean.FALSE, linkedHashSet2);
                } else {
                    Pair pairLIZIZ = LIZIZ(context, aweme, eventType);
                    linkedHashSet2.addAll((Collection) pairLIZIZ.getSecond());
                    if (!((Boolean) pairLIZIZ.getFirst()).booleanValue()) {
                        pair = TuplesKt.to(Boolean.FALSE, linkedHashSet2);
                    } else {
                        pair = TuplesKt.to(Boolean.TRUE, linkedHashSet2);
                    }
                }
            }
            linkedHashSet.addAll((Collection) pair.getSecond());
            if (!((Boolean) pair.getFirst()).booleanValue()) {
                linkedHashSet.add(VisibilitySideEffect.TRENDING_WORD_SHOW_FAIL);
            }
            return TuplesKt.to(pair.getFirst(), linkedHashSet);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.19QY] */
    public FeedCommonPrioritySearchBarModule() {
        super(-1);
        this.d = new FeedSearchBaseBarPresenter() { // from class: X.19QY
            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter
            public final SearchBarModel LJJZ(String str) {
                Lazy<LruCache<String, CommonPrioritySearchBarModel>> lazy = CommonPrioritySearchBarModel.LJFF;
                return C21578619Qf.LIZ(LJJIJLIJ(), this.z, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter
            public final InterfaceC20352514dc LJJZZI(Aweme aweme) {
                C21578219Qb c21578219QbLIZLLL = C21578319Qc.LIZLLL(aweme);
                this.Q = c21578219QbLIZLLL.LIZJ;
                return c21578219QbLIZLLL.LIZ;
            }
        };
        this.e = 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        if (SearchBarVisibilityOpt.LIZIZ()) {
            return this.d;
        }
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(this.d);
        return qGroupPresenter;
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        BottomBarInfo bottomBarInfoLIZIZ = C21578319Qc.LIZIZ(LJJIJLIJ());
        if (bottomBarInfoLIZIZ != null) {
            return bottomBarInfoLIZIZ.priority;
        }
        return Integer.MIN_VALUE;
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
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (FeedSearchBarPuredDismissAB.LIZ(null, Boolean.TRUE)) {
            View view = new View(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(0, 0));
            return view;
        }
        View view2 = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d07f1);
        Intrinsics.checkNotNullExpressionValue(view2, "getView(...)");
        return view2;
    }

    public final int LJJIJIL(Aweme aweme, String eventType) {
        boolean z;
        boolean zIsShowRelatedSearchArea;
        boolean z2;
        if (!((Boolean) Companion.LIZ(aweme, eventType).getFirst()).booleanValue()) {
            if (!CommonAdDataBaseUtils.LJJJJL(aweme) && !CommonAdDataBaseUtils.LJJJJLI(aweme)) {
                z = false;
            } else {
                z = true;
            }
            boolean zLIZ = C1975207hj.LIZ(aweme);
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                zIsShowRelatedSearchArea = awemeRawAdLIZIZ.isShowRelatedSearchArea();
            } else {
                zIsShowRelatedSearchArea = false;
            }
            if (zLIZ && !z && !zIsShowRelatedSearchArea) {
                z2 = false;
            } else {
                z2 = true;
            }
            boolean zLJLZ = LJLZ(SearchBarModel.SubClassType.COMMON, aweme, eventType);
            this.g = true;
            boolean zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isAd: ");
            sb.append(zLIZ);
            sb.append(", isDouPlus: ");
            sb.append(z);
            sb.append(",  teenModeOn: ");
            sb.append(zIsTeenModeON);
            sb.append(", moduleClass:");
            sb.append(getClass().getName());
            CrashlyticsWrapper.log("FeedCommonSearchBar", StringBuilderCache.release(sb));
            if (z2 && zLJLZ && !zIsTeenModeON && ((Boolean) Companion.LIZIZ(this.b, aweme, eventType).getFirst()).booleanValue()) {
                return 0;
            }
        }
        if (!this.g) {
            LJLZ(SearchBarModel.SubClassType.COMMON, aweme, eventType);
            this.g = true;
        }
        C19QY c19qy = this.d;
        c19qy.getClass();
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C21579119Qk.LIZ(c19qy.C, c19qy.s, c19qy.Q, aweme, eventType);
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        BottomBarInfo bottomBarInfoLIZIZ;
        List<BottomBarInfo> list;
        Object objFirstOrNull;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        if (SearchBarVisibilityOpt.LIZIZ()) {
            if (C1701650uH2.LIZ) {
                if (Intrinsics.areEqual(this.f, aweme.getAid())) {
                    return this.e;
                }
                this.e = LJJIJL(this, aweme, eventType, params);
                this.f = aweme.getAid();
                return this.e;
            }
            this.f = aweme.getAid();
            return LJJIJL(this, aweme, eventType, params);
        }
        if (FeedSearchBarPuredDismissAB.LIZ(aweme, Boolean.FALSE) && (bottomBarInfoLIZIZ = C21578319Qc.LIZIZ(aweme)) != null && 3 == bottomBarInfoLIZIZ.viewType) {
            Aweme aweme2 = params.getAweme();
            if (aweme2 != null && (list = aweme2.commonBarInfo) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list)) != null) {
                objFirstOrNull.toString();
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("related_search_bar_pure_show", Boolean.TRUE);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("related_search_bar_opt", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.uimodule.FeedCommonPrioritySearchBarModule", "com.ss.android.ugc.aweme.feed.quick.uimodule.FeedCommonPrioritySearchBarModule", "visibility", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;)I", "0");
            return 0;
        }
        if (!Intrinsics.areEqual(this.f, aweme.getAid())) {
            this.g = false;
        }
        if (C1701650uH2.LIZ) {
            if (Intrinsics.areEqual(this.f, aweme.getAid())) {
                return this.e;
            }
            this.e = LJJIJIL(aweme, eventType);
            this.f = aweme.getAid();
            return this.e;
        }
        this.f = aweme.getAid();
        return LJJIJIL(aweme, eventType);
    }

    public static final int LJJIJL(FeedCommonPrioritySearchBarModule feedCommonPrioritySearchBarModule, Aweme aweme, String str, VideoItemParams videoItemParams) {
        BottomBarInfo bottomBarInfoLIZIZ;
        String string;
        List<BottomBarInfo> list;
        Object objFirstOrNull;
        Pair pairLIZJ = Companion.LIZJ(feedCommonPrioritySearchBarModule.b, aweme, videoItemParams, str);
        boolean zBooleanValue = ((Boolean) pairLIZJ.getFirst()).booleanValue();
        Set set = (Set) pairLIZJ.getSecond();
        if (set.contains(Companion.VisibilitySideEffect.PURE_DISMISS) && (bottomBarInfoLIZIZ = C21578319Qc.LIZIZ(aweme)) != null && 3 == bottomBarInfoLIZIZ.viewType) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("visibility: 命中底 bar 纯净模式, 且是搜索底 bar, param:");
            Aweme aweme2 = videoItemParams.getAweme();
            if (aweme2 != null && (list = aweme2.commonBarInfo) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list)) != null) {
                string = objFirstOrNull.toString();
            } else {
                string = null;
            }
            sb.append(string);
            StringBuilderCache.release(sb);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("related_search_bar_pure_show", Boolean.TRUE);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("related_search_bar_opt", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.uimodule.FeedCommonPrioritySearchBarModule", "com.ss.android.ugc.aweme.feed.quick.uimodule.FeedCommonPrioritySearchBarModule", "visibility$newRealVisibility", "(Lcom/ss/android/ugc/aweme/feed/quick/uimodule/FeedCommonPrioritySearchBarModule;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;)I", ProfileManager.VERSION);
        }
        SearchBarModel.SubClassType subClassType = SearchBarModel.SubClassType.COMMON;
        C19QZ c19qzLIZIZ = C19QX.LIZIZ(subClassType, aweme);
        SearchBarModel searchBarModelLIZ = C19QX.LIZ(subClassType, aweme, str, c19qzLIZIZ.LIZ);
        if (set.contains(Companion.VisibilitySideEffect.TRENDING_WORD_SHOW_FAIL)) {
            C21579119Qk.LIZ(searchBarModelLIZ, C19QX.LIZJ(c19qzLIZIZ.LIZ, searchBarModelLIZ), c19qzLIZIZ.LIZJ, aweme, str);
        }
        if (set.contains(Companion.VisibilitySideEffect.MOB_TRENDING_MASK)) {
            Lazy<LruCache<String, Boolean>> lazy = SearchBarModel.LIZJ;
            C19QS.LIZIZ(searchBarModelLIZ, aweme, str, C19QX.LIZJ(c19qzLIZIZ.LIZ, searchBarModelLIZ));
        }
        if (zBooleanValue) {
            return 0;
        }
        return 8;
    }
}
