package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.presenter;

import X.AbstractC1023460cdB;
import X.AbstractC888220Ym9;
import X.C0Y1F;
import X.C0YOB;
import X.C1181130gjU;
import X.C1184410gom;
import X.C21629519e6;
import X.C862600Xlv;
import X.C863560XnT;
import X.C863720Xnj;
import X.C880790YaA;
import X.C881450YbE;
import X.InterfaceC867750XuE;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.ug.Log;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.detail.model.VideoViewLocation;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchInnerReRankModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardPressPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.exp.StaggerAutoPlayBugFix;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.search.abtest.experiment.VideoSearchCardRevisionMobFix;
import com.ss.android.ugc.aweme.search.abtest.experiment.VideoSearchCardRevisionVideo;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.AutoPlayConfig;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixSearchReRankExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MultiColumnInnerReRankExperiment;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.CloseInnerRerankInDeconstruct;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class StaggerPressTapPresenter extends SearchCardPressPresenter {

    /* renamed from: t, reason: collision with root package name */
    public final C863560XnT f9468t;
    public ItemMobParam u;
    public MultiColumnViewModel v;
    public C880790YaA w;

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardPressPresenter
    public final String getEnterFrom() {
        String str;
        ItemMobParam itemMobParam = this.u;
        if (itemMobParam == null || (str = itemMobParam.LJII) == null) {
            return "general_search";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardPressPresenter
    public final String e0() {
        String str;
        ItemMobParam itemMobParam = this.u;
        String str2 = null;
        if (itemMobParam != null) {
            str = itemMobParam.LJIIJ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "general")) {
            Log.d("VideoSearchDoubleVideoCard", "StaggerPressTapPresenter.getVideoFrom: FROM_SEARCH_MIX ");
            return "from_search_mix";
        }
        ItemMobParam itemMobParam2 = this.u;
        if (itemMobParam2 != null) {
            str2 = itemMobParam2.LJIIJ;
        }
        if (Intrinsics.areEqual(str2, UGCMonitor.TYPE_VIDEO)) {
            Log.d("VideoSearchDoubleVideoCard", "StaggerPressTapPresenter.getVideoFrom: FROM_SEARCH ");
            return "from_search";
        }
        Log.d("VideoSearchDoubleVideoCard", "StaggerPressTapPresenter.getVideoFrom: else FROM_SEARCH_MIX ");
        return "from_search_mix";
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardPressPresenter
    public final void f0() {
        C863720Xnj c863720Xnj;
        AutoPlayConfig autoPlayConfigLIZ;
        C863560XnT c863560XnT;
        SearchCardStaggerModel searchCardStaggerModel;
        SearchCardStaggerModel searchCardStaggerModel2 = this.i;
        if (searchCardStaggerModel2 != null && (c863720Xnj = searchCardStaggerModel2.V) != null && (autoPlayConfigLIZ = c863720Xnj.LIZ()) != null && !autoPlayConfigLIZ.needPartPlay() && (c863560XnT = this.f9468t) != null && c863560XnT.LIZIZ && (searchCardStaggerModel = this.i) != null) {
            searchCardStaggerModel.G = true;
        }
        super.f0();
    }

    public final String m0() {
        Aweme aweme;
        String aid;
        ItemMobParam itemMobParamLIZJ;
        Function1<? super Aweme, String> function1;
        SearchCardStaggerModel searchCardStaggerModel = this.i;
        Aweme aweme2 = null;
        if (searchCardStaggerModel != null && (itemMobParamLIZJ = searchCardStaggerModel.LIZJ()) != null && (function1 = itemMobParamLIZJ.LJIL) != null) {
            SearchCardStaggerModel searchCardStaggerModel2 = this.i;
            if (searchCardStaggerModel2 != null) {
                aweme2 = searchCardStaggerModel2.f8617m;
            }
            String strInvoke = function1.invoke(aweme2);
            if (strInvoke != null && strInvoke.length() != 0) {
                return strInvoke;
            }
        }
        SearchCardStaggerModel searchCardStaggerModel3 = this.i;
        if (searchCardStaggerModel3 == null || (aweme = searchCardStaggerModel3.f8617m) == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardPressPresenter
    public final boolean i0() {
        Aweme aweme;
        String str;
        SearchCardStaggerModel searchCardStaggerModel = this.i;
        if (searchCardStaggerModel != null && searchCardStaggerModel.e) {
            return false;
        }
        if (CloseInnerRerankInDeconstruct.LIZ() && (getQContext().context() instanceof InterfaceC867750XuE)) {
            return false;
        }
        Aweme aweme2 = null;
        if (VideoSearchCardRevisionVideo.LIZ()) {
            ItemMobParam itemMobParam = this.u;
            if (itemMobParam != null) {
                str = itemMobParam.LJIIJ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
                C1181130gjU.LIZJ("VideoSearchDoubleVideoCard", "StaggerPressTapPresenter.isSupportInnerReRank false,becuase VideoSearchCardRevisionVideo enable and tab is VIDEO");
                return false;
            }
        }
        if (MultiColumnInnerReRankExperiment.LIZ()) {
            SearchCardStaggerModel searchCardStaggerModel2 = this.i;
            if (searchCardStaggerModel2 != null) {
                aweme = searchCardStaggerModel2.f8617m;
            } else {
                aweme = null;
            }
            if (C0Y1F.LJ(aweme)) {
                return true;
            }
        }
        if (MixSearchReRankExperiment.LIZ()) {
            SearchCardStaggerModel searchCardStaggerModel3 = this.i;
            if (searchCardStaggerModel3 != null) {
                aweme2 = searchCardStaggerModel3.f8617m;
            }
            if (C0Y1F.LJFF(aweme2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardPressPresenter
    public final AbstractC1023460cdB<?, ?> c0() {
        SearchCardStaggerModel searchCardStaggerModel;
        ItemMobParam itemMobParamLIZJ;
        AwemeRawAd awemeRawAdLIZIZ;
        Integer numValueOf;
        HashSet<String> hashSet;
        HashMap<String, Integer> map;
        String aid;
        Aweme aweme;
        Aweme aweme2;
        int searchPosition;
        Aweme aweme3;
        Function0<Integer> function0;
        int iIntValue;
        Function0<Integer> function02;
        int searchPosition2;
        Aweme aweme4;
        String aid2;
        Aweme aweme5;
        ItemMobParam itemMobParamLIZJ2;
        ItemMobParam itemMobParamLIZJ3;
        Aweme aweme6;
        AbstractC1023460cdB<?, ?> abstractC1023460cdBC0 = super.c0();
        if (i0()) {
            SearchInnerReRankModel searchInnerReRankModel = new SearchInnerReRankModel();
            SearchCardStaggerModel searchCardStaggerModel2 = this.i;
            HashSet<String> hashSet2 = null;
            if (searchCardStaggerModel2 != null && (aweme6 = searchCardStaggerModel2.f8617m) != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme6);
            } else {
                awemeRawAdLIZIZ = null;
            }
            SearchCardStaggerModel searchCardStaggerModel3 = this.i;
            if (searchCardStaggerModel3 != null && searchCardStaggerModel3.f8617m != null && awemeRawAdLIZIZ == null && searchCardStaggerModel3 != null && (itemMobParamLIZJ3 = searchCardStaggerModel3.LIZJ()) != null) {
                itemMobParamLIZJ3.LJIL(AFLambdaS378S0000000_20.get$arr$(88));
            }
            SearchCardStaggerModel searchCardStaggerModel4 = this.i;
            if (searchCardStaggerModel4 != null && (itemMobParamLIZJ2 = searchCardStaggerModel4.LIZJ()) != null) {
                numValueOf = Integer.valueOf(itemMobParamLIZJ2.LJIIZILJ);
            } else {
                numValueOf = null;
            }
            MultiColumnViewModel multiColumnViewModel = this.v;
            if (multiColumnViewModel != null) {
                hashSet = multiColumnViewModel.d;
                map = multiColumnViewModel.e;
            } else {
                hashSet = null;
                map = null;
            }
            if (abstractC1023460cdBC0 instanceof C0YOB) {
                C0YOB c0yob = (C0YOB) abstractC1023460cdBC0;
                SearchCardStaggerModel searchCardStaggerModel5 = this.i;
                if (searchCardStaggerModel5 != null && (aweme5 = searchCardStaggerModel5.f8617m) != null) {
                    aid2 = aweme5.getAid();
                } else {
                    aid2 = null;
                }
                searchInnerReRankModel.LJLIIL(c0yob, hashSet, map, aid2, numValueOf, "2");
            } else if (abstractC1023460cdBC0 instanceof AbstractC888220Ym9) {
                AbstractC888220Ym9<?> abstractC888220Ym9 = (AbstractC888220Ym9) abstractC1023460cdBC0;
                SearchCardStaggerModel searchCardStaggerModel6 = this.i;
                if (searchCardStaggerModel6 != null && (aweme2 = searchCardStaggerModel6.f8617m) != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                SearchCardStaggerModel searchCardStaggerModel7 = this.i;
                if (searchCardStaggerModel7 != null) {
                    aweme = searchCardStaggerModel7.f8617m;
                } else {
                    aweme = null;
                }
                searchInnerReRankModel.LJLIIIL(abstractC888220Ym9, hashSet, map, aid, aweme, numValueOf, "2");
            }
            int iIntValue2 = -1;
            if (SearchIterationCodeSettings.LIZIZ("fix_quick_double_column_card_rerank")) {
                if (abstractC1023460cdBC0 instanceof SearchInnerReRankModel) {
                    SearchInnerReRankModel searchInnerReRankModel2 = (SearchInnerReRankModel) abstractC1023460cdBC0;
                    String strM0 = m0();
                    MultiColumnViewModel multiColumnViewModel2 = this.v;
                    if (multiColumnViewModel2 != null) {
                        hashSet2 = multiColumnViewModel2.d;
                    }
                    SearchCardStaggerModel searchCardStaggerModel8 = this.i;
                    if (searchCardStaggerModel8 != null && (aweme4 = searchCardStaggerModel8.f8617m) != null) {
                        searchPosition2 = aweme4.getSearchPosition();
                    } else {
                        searchPosition2 = -1;
                    }
                    searchInnerReRankModel2.LJLIL(strM0, hashSet2, searchPosition2);
                }
            } else {
                String strM02 = m0();
                MultiColumnViewModel multiColumnViewModel3 = this.v;
                if (multiColumnViewModel3 != null) {
                    hashSet2 = multiColumnViewModel3.d;
                }
                SearchCardStaggerModel searchCardStaggerModel9 = this.i;
                if (searchCardStaggerModel9 != null && (aweme3 = searchCardStaggerModel9.f8617m) != null) {
                    searchPosition = aweme3.getSearchPosition();
                } else {
                    searchPosition = -1;
                }
                searchInnerReRankModel.LJLIL(strM02, hashSet2, searchPosition);
            }
            C880790YaA c880790YaA = this.w;
            if (c880790YaA != null) {
                SearchCardStaggerModel searchCardStaggerModel10 = this.i;
                if (searchCardStaggerModel10 != null && (function02 = searchCardStaggerModel10.f9459Y) != null) {
                    iIntValue = function02.invoke().intValue();
                } else {
                    iIntValue = -1;
                }
                c880790YaA.Yk1(iIntValue);
            }
            C880790YaA c880790YaA2 = this.w;
            if (c880790YaA2 != null) {
                SearchCardStaggerModel searchCardStaggerModel11 = this.i;
                if (searchCardStaggerModel11 != null && (function0 = searchCardStaggerModel11.f9459Y) != null) {
                    iIntValue2 = function0.invoke().intValue();
                }
                c880790YaA2.Yk1(iIntValue2);
            }
            return searchInnerReRankModel;
        }
        if (((Boolean) VideoSearchCardRevisionMobFix.LIZ.getValue()).booleanValue() && (searchCardStaggerModel = this.i) != null && (itemMobParamLIZJ = searchCardStaggerModel.LIZJ()) != null) {
            itemMobParamLIZJ.LJIL(AFLambdaS362S0000000_9.get$arr$(98));
        }
        return abstractC1023460cdBC0;
    }

    public StaggerPressTapPresenter(C863560XnT c863560XnT) {
        this.f9468t = c863560XnT;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardPressPresenter, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter
    public final void Y(SearchCardStaggerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        super.Y(model);
        if (getQContext().context() instanceof FragmentActivity) {
            Context context = getQContext().context();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.v = (MultiColumnViewModel) ViewModelProviders.of((FragmentActivity) context).get(MultiColumnViewModel.class);
            Context context2 = getQContext().context();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.w = (C880790YaA) ViewModelProviders.of((FragmentActivity) context2).get(C880790YaA.class);
        }
        View view = getView();
        if (view != null) {
            this.u = C1184410gom.LIZ(view);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardPressPresenter
    public final void k0(AbstractC1023460cdB<?, ?> abstractC1023460cdB, Bundle bundle) {
        Aweme aweme;
        VideoViewLocation videoViewLocationLIZ;
        Aweme aweme2;
        int i;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (abstractC1023460cdB instanceof SearchInnerReRankModel) {
            bundle.putString("column_type", "dual");
        }
        Bundle bundle2 = null;
        if (StaggerAutoPlayBugFix.LIZ()) {
            SearchCardStaggerModel searchCardStaggerModel = this.i;
            if (searchCardStaggerModel != null) {
                aweme2 = searchCardStaggerModel.f8617m;
            } else {
                aweme2 = null;
            }
            if (C21629519e6.LJJJIL(aweme2)) {
                SearchCardStaggerModel searchCardStaggerModel2 = this.i;
                if (searchCardStaggerModel2 != null) {
                    i = searchCardStaggerModel2.y;
                } else {
                    i = 0;
                }
                bundle.putInt("photos_position", i);
            }
        }
        LongPressLayout longPressLayoutD0 = d0();
        if (longPressLayoutD0 != null) {
            SearchCardStaggerModel searchCardStaggerModel3 = this.i;
            if (searchCardStaggerModel3 != null && (aweme = searchCardStaggerModel3.f8617m) != null && (videoViewLocationLIZ = C881450YbE.LIZ(longPressLayoutD0, aweme, false)) != null) {
                bundle.putSerializable("video_view_location", videoViewLocationLIZ);
            } else {
                bundle2 = ActivityOptionsCompat.LIZ(longPressLayoutD0, longPressLayoutD0.getWidth(), longPressLayoutD0.getHeight()).toBundle();
            }
            C862600Xlv c862600XlvT = T();
            if (c862600XlvT != null) {
                c862600XlvT.e = bundle2;
            }
        }
    }
}
